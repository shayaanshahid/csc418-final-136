# The JAR is built and tested before this step, so the image only needs a Java 17 runtime.
# There is no RUN line, so the arm64 image builds on an amd64 machine without emulation.
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/shopcalc.jar shopcalc.jar
USER 10001
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "shopcalc.jar"]
