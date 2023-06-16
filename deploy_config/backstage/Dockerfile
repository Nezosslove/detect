FROM openjdk:8u111-jdk-alpine
#FROM server_ip:5000/common/openjdk8-tini:v1
ADD ct-detect-backstage.jar ct-detect-backstage.jar
COPY agent /usr/local/agent
COPY template /data/template
COPY linux-x86-64 /usr/lib
COPY linux-x86-64 /lib
COPY linux-x86-64 /linux-x86-64
RUN chmod 777 -R /linux-x86-64
ENTRYPOINT exec java $JAVA_OPTS -Djava.library.path=/usr/lib -Dfile.encoding=UTF8 -Duser.timezone=GMT+8 -Djava.security.egd=file:/dev/./urandom -jar ct-detect-backstage.jar
