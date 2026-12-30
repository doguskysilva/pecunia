FROM docker.io/library/clojure:temurin-25-lein-2.13.0-noble AS build

WORKDIR /app

COPY project.clj ./
RUN lein with-profile uberjar deps

COPY src ./src
COPY resources ./resources
RUN lein uberjar

FROM docker.io/library/eclipse-temurin:25-jre-noble

WORKDIR /app
COPY --from=build /app/target/uberjar/pecunia.jar ./

USER 10001:10001

ENV PORT=8080
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/pecunia.jar"]
