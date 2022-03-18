FROM server_ip:5000/common/openjdk8-tini:v1
ADD ct-detect-gateway.jar ct-detect-gateway.jar
COPY agent /usr/local/agent
RUN cp /usr/local/agent/optional-plugins/apm-spring-cloud-gateway-3.x-plugin-8.7.0.jar /usr/local/agent/plugins && cp /usr/local/agent/optional-plugins/apm-spring-webflux-5.x-plugin-8.5.0.jar /usr/local/agent/plugins
CMD java $JAVA_OPTS skywalking-expr -Dfile.encoding=UTF8 -Duser.timezone=GMT+8 -Djava.security.egd=file:/dev/./urandom -jar ct-detect-gateway.jar
