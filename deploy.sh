#!/bin/shName
# 创建软连接
#ln -sf /bin/bash /bin/sh
# 调用的方法名称
method=$1
# registry的url地址
registryURL=$2
# 镜像标签
tag=$3
# 环境变量
envVal=$4
# 需要部署的系统数组
if [ "$5" = "all" ];then
    systemList=$(ls deploy_config)
elif [ ! "$5" ];then
    echo "systemList部署系统参数为空，默认部署所有系统"
    systemList=$(ls deploy_config)
else
    systemList=$5
    systemList=(${systemList//,/ })
fi
if [ ! "$4" ];then
    echo "========环境变量参数envVal缺失,(值为test或prod) ========"
    exit 8
fi
echo "================="
echo "打印第1个参数是method名称: $method"
echo "================="
echo "打印第2个参数是registry的url地址: $registryURL"
echo "================="
echo "打印第3个参数是系统标签: $tag"
echo "================="
echo "打印第4个参数是环境变量: $envVal"
echo "================="
echo "打印第5个参数是需要部署的系统数组: $5"
for name in ${systemList[@]};do  
    echo "系统名称：" $name
done
echo "=================="
systemAll=$(ls deploy_config)
echo "所有的系统名称：$systemAll"
echo "=================="

# maven打包函数
mavenBuild(){
    mvn $MAVEN_CLI_OPTS package -B | tee -a build.log
    result=$(tail -1000 build.log | grep 'BUILD FAILURE')
    echo "========result========"
    tail -1000 build.log | grep 'does not exist'
    echo "========result========"
    echo "========result的值是：$result========"
    # 判断是否存在该系统
    if [ "$result" != "" ];then
        echo "========maven build失败，请检查错误========"
        exit 8
    fi
    # 循环遍历
    for name in ${systemList[@]};do
	    cp -R agent deploy_config/${name}/
        cd $(ls | grep $name | awk 'NR==1{print $1}')
        cp target/*.jar ../deploy_config/${name}
        cp target/*.war ../deploy_config/${name}
        cd ..
    done
    echo "maven打包完毕"
}

# 镜像打包函数
dockerBuild(){
    # 循环遍历
    for name in ${systemList[@]};do
        result=$(echo $systemAll | grep $name)
        # 判断是否存在该系统
        if [ "$result" != "" ];then
            cd deploy_config/${name}
            sed -i "s/server_ip/$registryURL/" Dockerfile
            sed -i "s#skywalking-expr#-javaagent:/usr/local/agent/skywalking-agent.jar -Dskywalking.agent.service_name=detect_$envVal::$name -Dskywalking.collector.backend_service=192.1.80.37:11800#" Dockerfile
            echo "=================="
            ls
            echo "正在构建镜像：$registryURL:5000/ct-detect/ct-detect-${name}:${tag}"
            docker build -t $registryURL:5000/ct-detect/ct-detect-${name}:${tag} . | tee -a build.log
            result=$(tail -5 build.log | grep 'Successfully built')
            # 判断是否存在该系统
            if [ "$result" = "" ];then
                echo "========docker build失败，请检查错误========"
                exit 8
            fi
            docker push $registryURL:5000/ct-detect/ct-detect-${name}:${tag}
            cd ../..
            echo "=================="
        else
           echo "项目$name不存在，请检查是否写错了"
        fi
    done
    echo "镜像打包完毕"
}

# 项目部署函数
deploy(){
    # 循环遍历
    for name in ${systemList[@]};do
        result=$(echo $systemAll | grep $name)
        # 判断是否存在该系统
        if [ "$result" != "" ];then
            echo "========项目$name正在部署========"
            cd deploy_config/${name}
            sed -i "s/IMAGE_TAG/$tag/" deployment.yml
            sed -i "s/server_ip/$registryURL/" deployment.yml
            kubectl apply -f deployment.yml --record=true
            cd ../..
        else
           echo "项目$name不存在，请检查是否写错了"
        fi
    done
    echo "项目部署完毕"
}

# maven打包
echo "============准备执行方法==========="

if [ $method = "mavenBuild" ];then
    echo "执行mavenBuild方法"
    mavenBuild
# 镜像构建
elif [ $method = "dockerBuild" ];then
    echo "执行dockerBuild方法"
    dockerBuild
# 部署项目
elif [ $method = "deploy" ];then
    echo "执行deploy方法"
    deploy
else
    echo "不执行任何操作"
fi
