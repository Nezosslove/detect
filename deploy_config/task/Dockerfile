FROM server_ip:5000/common/openjdk8-tini:v1
ADD ct-detect-task.jar ct-detect-task.jar
CMD java $JAVA_OPTS -Dfile.encoding=UTF8 -Duser.timezone=GMT+8 -Djava.security.egd=file:/dev/./urandom -jar ct-detect-task.jar