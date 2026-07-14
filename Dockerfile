FROM eclipse-temurin:17-jre

# Set container environment marker
ENV DOCKER_CONTAINER=true
ENV HUAWEICLOUD_SDK_REGION=cn-southwest-2

# 删除已存在的 UID 1000 用户
RUN userdel -r ubuntu 2>/dev/null || true

# Create non-root user for security
RUN groupadd -g 1000 appuser && \
    useradd -u 1000 -g 1000 -m -s /bin/bash appuser

# 设置工作目录
WORKDIR /app

# 复制 JAR 文件
COPY target/nav-agent-demo-1.0-SNAPSHOT-jar-with-dependencies.jar app.jar

RUN mkdir -p /app/mem

RUN chown -R appuser:appuser /app

# 创建非 root 用户运行应用（提高安全性）
USER appuser

# 暴露端口
EXPOSE 8080

# JVM 参数优化
ENV JAVA_OPTS="-Xms128m -Xmx256m -XX:+UseG1GC"

# 启动应用
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]