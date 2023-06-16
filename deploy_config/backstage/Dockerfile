FROM server_ip:5000/common/ubuntu20-tini:v5
ADD ct-detect-backstage.jar ct-detect-backstage.jar
COPY agent /usr/local/agent
COPY template /data/template
COPY linux-x86-64 /linux-x86-64
CMD java $JAVA_OPTS -Dfile.encoding=UTF8 -Duser.timezone=GMT+8 -Djava.security.egd=file:/dev/./urandom -jar ct-detect-backstage.jar
