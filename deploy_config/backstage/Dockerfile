FROM server_ip:5000/common/openjdk8-tini:v1
ADD ct-detect-backstage.jar ct-detect-backstage.jar
ENV TZ 'Asia/Shanghai'
ENV LANG en_US.UTF-8
ENV LANGUAGE en_US:en
ENV LC_ALL en_US.UTF-8

COPY agent /usr/local/agent
COPY template /data/template
COPY linux-x86-64 /linux-x86-64
CMD java $JAVA_OPTS -Dfile.encoding=UTF8 -Duser.timezone=GMT+8 -Djava.security.egd=file:/dev/./urandom -jar ct-detect-backstage.jar
