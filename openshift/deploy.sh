#!/bin/bash
# Script zum Deployment der ChatGPT Logger-Anwendung auf OpenShift

set -e

# Konfigurierbare Variablen
NAMESPACE="chatgpt-logger"
IMAGE_STREAM="chatgpt-logger"
IMAGE_TAG="latest"

# Projektverzeichnis
PROJECT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
OPENSHIFT_DIR="${PROJECT_DIR}/openshift"

# Farben für die Ausgabe
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

echo -e "${GREEN}ChatGPT Logger - OpenShift Deployment${NC}"
echo "===================================="

# Überprüfen, ob der Benutzer bei OpenShift angemeldet ist
echo -e "${YELLOW}Überprüfe OpenShift-Anmeldung...${NC}"
if ! oc whoami &> /dev/null; then
    echo "Sie sind nicht bei OpenShift angemeldet. Bitte melden Sie sich an und versuchen Sie es erneut."
    echo "Beispiel: oc login <cluster_url> --token=<token>"
    exit 1
fi

# Prüfen, ob das Projekt (Namespace) existiert, wenn nicht, erstellen
echo -e "${YELLOW}Überprüfe Projekt/Namespace...${NC}"
if ! oc get project ${NAMESPACE} &> /dev/null; then
    echo "Namespace ${NAMESPACE} wird erstellt..."
    oc new-project ${NAMESPACE}
else
    echo "Verwende vorhandenen Namespace ${NAMESPACE}"
    oc project ${NAMESPACE}
fi

# Maven Build und Docker Build ausführen
echo -e "${YELLOW}Erstelle JAR-Datei mit Maven...${NC}"
cd ${PROJECT_DIR}
mvn clean package -DskipTests

# Docker-Image bauen und nach OpenShift pushen
echo -e "${YELLOW}Baue und pushe Docker-Image...${NC}"
if ! oc get imagestream ${IMAGE_STREAM} &> /dev/null; then
    echo "Erstelle neuen ImageStream ${IMAGE_STREAM}"
    oc create imagestream ${IMAGE_STREAM}
fi

# Image bauen und nach OpenShift pushen
oc start-build ${IMAGE_STREAM} --from-dir=${PROJECT_DIR} --follow

# Konfigurationen anwenden
echo -e "${YELLOW}Wende Konfigurationen an...${NC}"
oc apply -f ${OPENSHIFT_DIR}/configmap.yaml
oc apply -f ${OPENSHIFT_DIR}/pvc.yaml
oc apply -f ${OPENSHIFT_DIR}/deployment.yaml
oc apply -f ${OPENSHIFT_DIR}/service.yaml
oc apply -f ${OPENSHIFT_DIR}/route.yaml

# Status anzeigen
echo -e "${YELLOW}Zeige Status des Deployments...${NC}"
oc get pods -l app=chatgpt-logger
oc get svc -l app=chatgpt-logger
oc get route chatgpt-logger

echo -e "${GREEN}Deployment abgeschlossen!${NC}"
echo "Die Anwendung wird unter der folgenden URL verfügbar sein, sobald alle Pods bereit sind:"
echo "$(oc get route chatgpt-logger -o jsonpath='{.spec.host}')"
echo ""
echo "Verwenden Sie folgenden Befehl, um den Status der Pods zu überwachen:"
echo "oc get pods -l app=chatgpt-logger -w"