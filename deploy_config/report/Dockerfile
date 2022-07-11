FROM server_ip:5000/common/openjdk8-tini:v1
ADD ct-detect-report.war ct-detect-report.war
COPY agent /usr/local/agent
CMD java $JAVA_OPTS skywalking-expr -Dfile.encoding=UTF8 -Duser.timezone=GMT+8 -Djava.security.egd=file:/dev/./urandom -jar ct-detect-report.war
