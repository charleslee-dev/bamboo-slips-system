FROM registry.cn-hangzhou.aliyuncs.com/charleslee/lee-centos:base
MAINTAINER "Charles Lee"
WORKDIR /usr/local/

ENV NG_VERSION nginx-1.21.0
ENV JDK_VERSION jdk-8u201-linux-x64
ENV REDIS_VERSION redis-7.0.11

RUN yum -y install epel-release wget gcc gcc-c++ glibc make autoconf openssl openssl-devel pcre-devel libxslt-devel gd-devel GeoIP GeoIP-devel GeoIP-data && yum clean all
RUN wget http://nginx.org/download/$NG_VERSION.tar.gz && tar xzvf $NG_VERSION.tar.gz && rm -rf $NG_VERSION.tar.gz
WORKDIR /usr/local/$NG_VERSION
RUN ./configure --user=nginx --group=nginx --prefix=/usr/local/nginx && make && make install
COPY backend-ui/dist /usr/local/nginx/dist
COPY website-ui /usr/local/nginx/website
COPY deploy/nginx.conf /usr/local/nginx/conf/
RUN useradd -M -s /sbin/nologin nginx
ENV PATH /usr/local/nginx/sbin:$PATH

WORKDIR /usr/local/
ENV JAVA_HOME /usr/local/java8
RUN wget https://repo.huaweicloud.com/java/jdk/8u201-b09/$JDK_VERSION.tar.gz && mkdir $JAVA_HOME && tar xzvf $JDK_VERSION.tar.gz -C $JAVA_HOME --strip-components 1
ENV JRE_HOME $JAVA_HOME/jre
ENV CLASSPATH .:$JAVA_HOME/lib:$JRE_HOME/lib
ENV PATH $JAVA_HOME/bin:$PATH
COPY ruoyi-admin/target/*.jar /server/app.jar

ENV REDIS_PATH /usr/local/redis
RUN wget https://mirrors.huaweicloud.com/redis/$REDIS_VERSION.tar.gz && tar xzvf $REDIS_VERSION.tar.gz
WORKDIR $REDIS_VERSION
RUN make && make PREFIX=$REDIS_PATH install && mv redis.conf $REDIS_PATH
RUN sed -i -e 's/daemonize no/daemonize yes/g' $REDIS_PATH/redis.conf && sed -i -e 's/protected-mode no/protected-mode yes/g' $REDIS_PATH/redis.conf

WORKDIR /
RUN echo "#! /bin/bash" >> start.sh &&  \
    echo "./usr/local/nginx/sbin/nginx" >> start.sh &&  \
    echo "./usr/local/redis/bin/redis-server /usr/local/redis/redis.conf" >> start.sh &&  \
    echo "java -Dfile.encoding='utf8' -Dsun.jnu.encoding='UTF-8' -jar /server/app.jar --ruoyi.profile=/home/ruoyi/uploadPath" >> start.sh &&  \
    chmod 777 start.sh

VOLUME /usr/local/bamboo_slips_system

EXPOSE 82/tcp
EXPOSE 83/tcp
CMD ["/start.sh"]
