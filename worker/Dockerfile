FROM eclipse-temurin:25-jdk AS build

ARG MAVEN_VERSION=3.10.2

RUN apt-get update && apt-get install -y --no-install-recommends curl \
    && rm -rf /var/lib/apt/lists/* \
    && curl -fsSL https://archive.apache.org/dist/maven/maven-3/${MAVEN_VERSION}/binaries/apache-maven-${MAVEN_VERSION}-bin.tar.gz \
       | tar -xz -C /opt \
    && ln -s /opt/apache-maven-${MAVEN_VERSION} /opt/maven

ENV MAVEN_HOME=/opt/maven
ENV PATH="${MAVEN_HOME}/bin:${PATH}"
# Maven 3.3.x (Guice/cglib) a besoin de ces ouvertures sur un JDK récent
ENV MAVEN_OPTS="--add-opens java.base/java.lang=ALL-UNNAMED --add-opens java.base/java.util=ALL-UNNAMED"

WORKDIR /app
COPY worker/pom.xml .
COPY worker/src ./src
RUN mvn -B clean package -DskipTests

# ---------- Étape 2 : exécution ----------
FROM eclipse-temurin:25-jre

WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
RUN useradd --system --uid 10001 appuser
USER 10001
ENTRYPOINT ["java", "-jar", "app.jar"]