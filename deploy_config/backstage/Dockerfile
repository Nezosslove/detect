FROM 192.1.80.36:5000/common/chenyfxy/cyf_web:latest
#FROM server_ip:5000/common/openjdk8-tini:v1
ADD ct-detect-backstage.jar ct-detect-backstage.jar
COPY agent /usr/local/agent
COPY template /data/template
ENTRYPOINT exec java $JAVA_OPTS -Dfile.encoding=UTF8 -Duser.timezone=GMT+8 -Djava.security.egd=file:/dev/./urandom -jar ct-detect-backstage.jar
