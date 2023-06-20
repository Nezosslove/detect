FROM server_ip:5000/common/ubuntu20-tini:v5
ADD ct-detect-backstage.jar ct-detect-backstage.jar
COPY agent /usr/local/agent
COPY template /data/template
# 海康sdk相关配置
COPY linux-x86-64 /linux-x86-64
COPY linux-x86-64/libhpr.so /usr/local/lib
# openjdk8-tini:v1镜像没有/etc/ld.so.conf文件，使用ubuntu20-tini:v5
RUN echo "/usr/local/lib" >> /etc/ld.so.conf
CMD java $JAVA_OPTS -Dfile.encoding=UTF8 -Duser.timezone=GMT+8 -Djava.security.egd=file:/dev/./urandom -jar ct-detect-backstage.jar
