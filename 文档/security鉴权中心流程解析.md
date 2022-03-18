# security认证中心流程解析

security版本: 5.2.2

## 入口

spring security认证的入口文件是**org.springframework.security.oauth2.provider.endpoint**，请求url为**"/oauth/token"**,即所谓的登录接口。

![](http://192.1.80.37:9100/markdownimage/file-e9e83580ddf1434f8e1b3b556100c94e.png)

## 登录接口

### grant_type

登录接口一共有3个固定参数**grant_type**、**client_id**、**client_secret**，**grant_type**表示的是认证的方式，不同的认证方式在后台的处理方式都是不同的，oauth2登录的本质其实就是通过一些必要的数据信息找到用户，并生成token返回给前台。例如，当**grant_type**为**password**时，前端传入的参数还要提供**username**和**password**，当**grant_type**为**refresh_token**时，前端只需要提供一个刷新令牌即可。

![](http://192.1.80.37:9100/markdownimage/file-8aef32eb2d2f4cccbaf690c9dcb5dd5c.png)

![](http://192.1.80.37:9100/markdownimage/file-d61813b6af9544dcbece83946757411c.png)

### client_id与client_secret

client_id与client_secret主要用于区分不同客户端的登录，比如，认证方式都为**password**的情况下，pc浏览器端的认证token的超时时间通常时比较短的，在30min至60min左右，但是如果是移动端的认证token的超时时间就会比较久了，通常在一周或半个月左右，刷新令牌的超时时间相比较也会更加久。

## TokenGranter

在了解完登录接口后，我们再来解析认证流程。前面都是对上面三个参数的校验，重点看第132行代码，它是认证流程的第一步

```
OAuth2AccessToken token = getTokenGranter().grant(tokenRequest.getGrantType(), tokenRequest);
```

首先它会先获取一个tokenGranter，默认情况下，它拿到的对象是org.springframework.security.oauth2.provider.CompositeTokenGranter，这个类其实不做任何处理，只是做一个转发，它在内部有一个TokenGranter的对象集合，根据grant_type的匹配情况，从对象集合中返回一个对应的TokenGranter进行处理，下图为**CompositeTokenGranter**。

![](http://192.1.80.37:9100/markdownimage/file-38f889cd1caa463b85ce46061e5f1e38.png)

下图为spring security自己实现的用于刷新令牌的tokenGranter，它首先定义了一个值为**refresh_token**静态常量**GRANT_TYPE**，然后上面的**CompositeTokenGranter**首先会调用TokenGranter的**grant()**方法进行匹配，这个方法在继承的AbstractTokenGranter类中

![](http://192.1.80.37:9100/markdownimage/file-73fe1d800d0e4b8fb3e2f221a56b6a49.png)

![](http://192.1.80.37:9100/markdownimage/file-f84d53cd394d44b1af5dacbf138a5624.png)

上图中你可以看到**RefreshTokenGranter**的逻辑是比较简单的，只要匹配到了，就会直接调用重写后的**getAccessToken()**方法，方法很简单，获取请求中的刷新令牌，直接丢入tokenService中生成新的令牌。但是正常的帐号密码登录还有一个验证的过程，即校验帐号是否存在，密码是否匹配。下面再以spring security实现的另一个**ResourceOwnerPasswordTokenGranter**为例，这个即是传统的帐号密码登录方式了。

![](http://192.1.80.37:9100/markdownimage/file-e4e4f72c315e4e74b9b4542195f3036c.png)

它首先会去拿请求参数中的帐号名与密码，接着在下面的try{...}catch块中有这样一行代码

```
userAuth = authenticationManager.authenticate(userAuth);
```

这行代码就是进行帐号密码校验的关键了。

在默认情况下，它的实现对象是**org.springframework.security.authentication.ProviderManager**，进去后你会发现，它的代码结构和作用和上面的**CompositeTokenGranter**类十分相似，都是做一个匹配，然后再交给具体的**AuthenticationProvider**处理。

![](http://zilie-blog.oss-cn-beijing.aliyuncs.com/img/YN2FYCXGSTF8KUM.png)

## AuthenticationProvider

下面我们就来讲一下继**TokenGranter**之后的下一层**AuthenticationProvider**，这一层主要用于对不同的认证方式进行处理，不同的认证方式处理的方式自然也不同，比如账号密码只需要到数据库查询，然后匹配密码即可，而如果是手机号验证码认证则需要不同的逻辑，毕竟验证码具有时效，不一定存储在关系型数据库中，再比如手机二维码扫码登录，逻辑就更不一样了。这里还是以上面的账号密码登录的方式为例。首先，它还是会通过匹配判断究竟要使用哪个**AuthenticationProvider**。

```
for (AuthenticationProvider provider : getProviders()) {
			if (!provider.supports(toTest)) {
				continue;
			}
			...
```

AuthenticationProvider中有一个方法**supports()**，它就是用于判断的方法。

![](http://192.1.80.37:9100/markdownimage/file-d650be5b4a594cd5bcb7917382b6e292.png)

这里通过判断认证信息的类是否为**UsernamePasswordAuthenticationToken**来决定是否使用当前的**AuthenticationProvider**，而**authentication**的实例化则是在TokenGranter中完成的。下图是**AbstractTokenGranter**的部分代码，在它调用的**getAccessToken()**方法中我们可以看到，在画红线处，它还调用了另一个方法**getOAuth2Authentication(client, tokenRequest)**。

![](http://192.1.80.37:9100/markdownimage/file-56424463bf4a44338326aa293de095c7.png)

下图为**ResourceOwnerPasswordTokenGranter**的**getOAuth2Authentication**方法。这里就可以很清晰的看到**authentication**的实例化了。

![](http://192.1.80.37:9100/markdownimage/file-d9efaf18c9f141a583816ca598ba9ad5.png)

匹配完成后，就进入**authenticate()**校验方法开始校验，下图为**org.springframework.security.authentication.dao.AbstractUserDetailsAuthenticationProvider**的**authenticate()**方法，首先**retrieveUser()**方法用于去不同的数据源据查询用户数据。**additionalAuthenticationChecks()**方法则是对用户密码进行匹配校验。

![](http://192.1.80.37:9100/markdownimage/file-a8eb925bfaea402f8e2270ab0e5093a4.png)

![](http://192.1.80.37:9100/markdownimage/file-395dc79258c8431ea1773979ae6506d2.png)

![](http://192.1.80.37:9100/markdownimage/file-6be0c16136e44ea6bf2d49a0e641b4df.png)

## UserDetailsService

UserDetailsService主要用于根据请求的信息查询对应的用户数据，不做匹配校验的处理，内部逻辑是由自己根据需求自由实现的。它只有一个方法**loadUserByUsername(String username)**。

![](http://192.1.80.37:9100/markdownimage/file-71403561c9cc49ee87c3db9455184bee.png)

至此认证流程算走完了一半。总结一下，当认证请求进来，首先通过**grant_type**判断使用哪个**TokenGranter**，接着通过认证信息对象**authentication**的类来判断使用哪一个**AuthenticationProvider**对认证信息进行查询校验匹配，匹配失败则会抛出异常，通过则继续往下生成token(下面将会讲到)。

# 认证成功的情况

## tokenService

在认证成功（即未抛异常）的情况下，认证流程就会走到最后一步，生成token。下图为**AbstractTokenGranter**类中的方法，可以看到，它调用了另一个对象**tokenServices**来生成token。

![](http://192.1.80.37:9100/markdownimage/file-89eb0a6c3bd243129ec35fe9925c2e5e.png)

在默认情况下，tokenServices的实现对象的类为**org.springframework.security.oauth2.provider.token.DefaultTokenServices**，为什么会叫DefaultTokenServices而不叫DefaultTokenService呢，因为它实现了多个接口。而生成token只是用到了它实现的**AuthorizationServerTokenServices**的**createAccessToken()**方法。首先，根据认证信息和前面创建的**refreshToken**创建**accessToken**，再通过调用**tokenStore**将token存储起来(通常存储在redis中，也可以存储在别的数据库中，如h2、mysql等)。

![](http://192.1.80.37:9100/markdownimage/file-3a722c5320bd43e4aa74a95618d3a3fe.png)

![](http://192.1.80.37:9100/markdownimage/file-4b3dcade155742fda4e2586ce740e1d4.png)

## tokenStore

主要用于token的存取等，这里以**org.springframework.security.oauth2.provider.token.store.redis.RedisTokenStore**为例。下图即为将生成的token及相关信息序列化后存入redis中。其他的方法就不再过多讲述，可自行查看源码。TokenStore还有其他的实现类，可以自行查看源码分析。

![](http://192.1.80.37:9100/markdownimage/file-e61a9f72328348989ad1405c5624699d.png)

其他的实现类

![](http://192.1.80.37:9100/markdownimage/file-0c95af3b6bdc4c989be41d1c79e23576.png)

存入redis后，整体流程就走完了，生成的token就可以返回给客户端了。

# 认证失败的情况

当出现认证失败的情况时，如账号密码不匹配或者令牌过期等，spring security即会抛出异常，在**TokenEnpoint**类入口文件中有一段专门处理异常的方法。它会统一处理**OAuth2Exception**类的异常，即认证过程中抛出的异常都会被它捕获并统一处理后返回给客户端。

![](http://192.1.80.37:9100/markdownimage/file-6e88096fb0674ca4857e8d9f41126035.png)

# 配置及拓展

下面这三个注解其实都是为了对上面的认证流程的各个步骤进行配置以及开启认证流程。

## @EnableWebSecurity

主要用于配置安全认证策略。也可以开启debug调试模式

## @EnableAuthorizationServer

认证服务的配置

## @EnableResourceServer

资源服务的配置

## 拓展TokenGranter

我们以新增一个手机号验证码登录的方式为例，进行拓展。

首先在**@EnableAuthorizationServer**注解的类中添加一个登陆方式

![](http://192.1.80.37:9100/markdownimage/file-a4614cf817164354a32a4c7fafaa14bd.png)

假设客户端已经输入手机号并获得了验证码，而验证码存储在redis中，时效3min。

首先第一步是添加一个手机验证码登录方式的TokenGranter。

![](http://192.1.80.37:9100/markdownimage/file-93bc09a6cb7e4e93bf2c6e6fd1a654f9.png)

自定义一个**AuthenticationToken**类是很简单的，只需要继承**org.springframework.security.authentication.AbstractAuthenticationToken**即可。

![](http://192.1.80.37:9100/markdownimage/file-4510a7de9d8e4495ad5b280b82018671.png)

关于为何一定要自定义一个**AuthenticationToken**类，在我前面的流程解析中有讲到，下一步就是进入**AuthenticationProvider**中，至于用哪一个**AuthenticationProvider**来处理，需要通过**AuthenticationToken**的类进行判断。

## 拓展AuthenticationProvider

自定义一个**AuthenticationProvider**类来处理手机验证码登陆的处理逻辑。

![](http://192.1.80.37:9100/markdownimage/file-5e061019390d4a8bbb7765cf30c38a7d.png)

记住这里的调用顺序，首先**TokenGranter**会调用**AuthenticationProvider**的**authenticate()**方法，这个方法在所继承的父类中，它首先会去调用retrieveUser()方法去查询数据库获取用户信息，接着调用**additionalAuthenticationChecks()**方法进行判断验证码是否匹配，如果匹配成功，即没有异常抛出，则进入**createSuccessAuthentication()**方法创建一个已认证的令牌，然后交由最后一步的tokenServices进行token的生成及存储。

## 拓展userDetailService

这个就很简单了，直接通过手机号码查询数据库即可。

![](http://192.1.80.37:9100/markdownimage/file-4fe7276b28a1450cbc9b3fd1f0b6821d.png)

## 自定义认证异常处理

在默认情况下，认证失败返回的数据是下面这样的数据结构。

![](http://192.1.80.37:9100/markdownimage/file-f952600eef5941bd9a947a31d0256295.png)

![](http://192.1.80.37:9100/markdownimage/file-4855a5c32e62405aaf1e6f0e2bf4f42a.png)

而原本统一的格式应该是下面这样的格式

```
{
    code: 200,
    msg: 'ok',
    data: {...}
}
```

为了统一数据封装的格式，我们就需要自定义一个**WebResponseExceptionTranslator**接口的实现类。

首先创建一个继承**OAuth2Exception**类的**CustomOAuth2Exception**类。

![](http://192.1.80.37:9100/markdownimage/file-f81c2b0428f94dfca5e7e5c45e0d09a9.png)

接着创建一个异常的序列化类**CustomOAuth2ExceptionSerializer**，用于重新封装序列化异常信息。

![](http://192.1.80.37:9100/markdownimage/file-85367096f99740f8882e05f925ad86f7.png)

在之前的自定义OauthException异常中添加刚才的序列化类。

![](http://192.1.80.37:9100/markdownimage/file-11a4d7f8b3a64bfb8e7fbe1a8623fb7a.png)

最后创建一个实现**WebResponseExceptionTranslator**接口的异常信息转换类**CustomExceptionTranslator**。

![](http://192.1.80.37:9100/markdownimage/file-76b51f59d7c0454b89979d8af67182df.png)

## token数据再封装

默认情况下，返回的token的数据信息是下面这样的。

![](http://192.1.80.37:9100/markdownimage/file-213f9156c9b54efebf33e5fdadf4d2de.png)

正如在自定义异常那节讲得一样，这不是我们需要的格式，但是**/oauth/token**接口的数据格式已经被写死，且spring security无法通过配置进行自定义修改。

![](http://192.1.80.37:9100/markdownimage/file-01e21e534ed14bcf84fc56efdf4a4ee4.png)

这个时候我们只能通过配置AOP切面来修改返回的token数据。创建一个**AuthTokenAspect**类，打上注解**@Aspect**和**@Component**注解即可。

![](http://192.1.80.37:9100/markdownimage/file-ebf2f2697c4b4a45a06cb1b1d3742035.png)

## 配置及测试

在**@EnableAuthorizationServer**注解所在类中添加自定义的**TokenGranter**。

![](http://192.1.80.37:9100/markdownimage/file-c69c2d905f4743a6827c7b57b2ab7857.png)

![](http://192.1.80.37:9100/markdownimage/file-387e78fdf6aa4f2bacd139c6fada94a4.png)

在@EnableWebSecurity注解所在类中添加自定义的**authenticationProvider**。

![](http://192.1.80.37:9100/markdownimage/file-274ec57301c84991bace80f4ef0e9888.png)

启动项目，使用postman进行测试。

正常的登录请求，可以看到数据格式是自己自定义的。token数据格式的封装除了使用aop，也可以在spring cloud gateway网关处添加一个过滤器进行专门独立的处理。

![](http://192.1.80.37:9100/markdownimage/file-ad0cdc44185740308ded85c4b7aa6d85.png)

认证失败后的自定义异常。

![](http://192.1.80.37:9100/markdownimage/file-88321576e8114f518d708c149497cb88.png)

# 其他小知识

## 注销token

我在前面有说过，TokenService有实现很多的接口，其中有一个接口**org.springframework.security.oauth2.provider.token.ConsumerTokenServices**，里面只有一个方法**revokeToken()**，这个就是用来注销token的。

![](http://192.1.80.37:9100/markdownimage/file-b8775bcbae7c4c2b9ad2992611b5d756.png)

这样就很简单了，我们只需要写一个接口调用这个方法即可。

![](http://192.1.80.37:9100/markdownimage/file-df31ca08091e45888df80a2e4cda7172.png)

当然，像登出接口，本质上也是一个资源，所以认证服务也是一个资源服务，需要在**@EnableResourceServer**注解所在类中添加资源权限。

![](http://192.1.80.37:9100/markdownimage/file-56f8d496e4a14baba4d6876872d30dc5.png)

## debug模式

在**@EnableWebSecurity**注解所在类中重写**init()方法**，**web.debug(true)**即可。然后重启，尝试请求，就可以看到一些相关的信息了。

![](http://192.1.80.37:9100/markdownimage/file-153cc605687d46dd95d05770198304da.png)

![](http://192.1.80.37:9100/markdownimage/file-82a44639e49d45f4a98551349315b187.png)

当然，如果你访问的是资源而不是登录认证请求，走的过滤器链又不同。

![](http://192.1.80.37:9100/markdownimage/file-a2055eb6673344cc962754c44e2372d7.png)

其实**ClientCredentialsToeknEndpointFilter**、**OAuth2AuthenticationProcessingFilter**、**FilterSecurityInterceptor**这三个过滤器的部分功能是重叠了的。具体的我就不作讲解了，有空自己去看源码。

