FROM server_ip:5000/common/openjdk8-tini:v1
ADD ct-detect-backstage.jar ct-detect-backstage.jar
COPY agent /usr/local/agent
COPY template /data/template
COPY lib /data/lib
#COPY lib/linux /usr/lib
CMD java $JAVA_OPTS skywalking-expr -Djava.library.path=/data/lib/linux -Dfile.encoding=UTF8 -Duser.timezone=GMT+8 -Djava.security.egd=file:/dev/./urandom -jar ct-detect-backstage.jar
