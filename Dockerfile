FROM registry.access.redhat.com/ubi8/openjdk-17:latest

LABEL maintainer="ChatGPT Logger"

# Arbeitsverzeichnis im Container festlegen
WORKDIR /opt/app-root/src

# Erstellen des Datenverzeichnisses
RUN mkdir -p /opt/app-root/src/data && \
    chmod -R 777 /opt/app-root/src/data

# Kopieren des kompilierten JAR-Files in den Container
COPY target/logger-1.0-SNAPSHOT.jar app.jar

# Kopieren der OpenShift-Konfigurationsdatei
COPY openshift/configmap.yaml /opt/app-root/src/

# Port, auf dem die Anwendung läuft
EXPOSE 8080

# Rechte für OpenShift
USER 1001

# Volume für persistente Daten
VOLUME ["/opt/app-root/src/data"]

# Startbefehl mit OpenShift-Profil
ENTRYPOINT ["java", "-jar", "-Dspring.profiles.active=openshift", "app.jar"]