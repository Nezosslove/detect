FROM server_ip:5000/common/openjdk8-tini:v1
ADD ct-detect-backstage.jar ct-detect-backstage.jar
COPY agent /usr/local/agent
COPY template /data/template
COPY lib /usr/lib
RUN chmod -R 777 /usr/lib/linux
COPY lib /lib
CMD java $JAVA_OPTS skywalking-expr -Dfile.encoding=UTF8 -Duser.timezone=GMT+8 -Djava.security.egd=file:/dev/./urandom -jar ct-detect-backstage.jar
