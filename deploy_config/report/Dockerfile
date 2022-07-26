FROM server_ip:5000/common/myjdk:1.0.0
ADD ct-detect-report.war ct-detect-report.war
COPY agent /usr/local/agent
ADD src/main/webapp/WEB-INF/reportFiles /data/report
CMD java $JAVA_OPTS skywalking-expr -Dfile.encoding=UTF8 -Duser.timezone=GMT+8 -Djava.security.egd=file:/dev/./urandom -jar ct-detect-report.war
