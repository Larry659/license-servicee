#stage 1
#Start with a base image containing Java runtime : license is the imageName
FROM openjdk:17-slim
# Add Maintainer Info
LABEL maintainer="Lanre balogun <larryfunmbi26@gmail.com>"
# The application's jar file

# Add the application's jar to the container
COPY target/licensing-service-0.0.1-SNAPSHOT.jar license-0.0.1-SNAPSHOT.jar
#execute the application
ENTRYPOINT ["java","-jar","/license-0.0.1-SNAPSHOT.jar"]


#stage 2
#Same Java runtime
#FROM openjdk:11-slim
#Add volume pointing to /tmp
#VOLUME /tmp
#Copy unpackaged application to new container
#ARG DEPENDENCY=/target/dependency
#COPY --from=build ${DEPENDENCY}/BOOT-INF/lib /app/lib
#COPY --from=build ${DEPENDENCY}/META-INF /app/META-INF
#COPY --from=build ${DEPENDENCY}/BOOT-INF/classes /app
#execute the application
#ENTRYPOINT ["java","-cp","app:app/lib/*","com.optimagrowth.licensing_service.LicenseServiceApplication"]