# ChatGPT Logger - OpenShift Deployment

Diese Anleitung beschreibt, wie Sie die ChatGPT Logger-Anwendung auf einem Red Hat OpenShift-Cluster deployen können.

## Voraussetzungen

- Zugang zu einem OpenShift-Cluster (Version 4.x oder höher)
- OpenShift CLI (`oc`) installiert und konfiguriert
- Bei OpenShift angemeldet (`oc login`)
- Maven und Docker für lokales Bauen (optional)

## Schnelles Deployment

Verwenden Sie das bereitgestellte Skript für ein einfaches Deployment:

```bash
./openshift/deploy.sh
```

Das Skript führt folgende Schritte aus:
1. Überprüft die OpenShift-Anmeldung
2. Erstellt den Namespace, falls nicht vorhanden
3. Baut das JAR-Paket mit Maven
4. Erstellt den Image Stream
5. Baut das Docker-Image und pushed es nach OpenShift
6. Wendet die Kubernetes-Manifeste an (ConfigMap, PVC, Deployment, Service, Route)
7. Zeigt den Status des Deployments an

## Manuelles Deployment

Wenn Sie das Deployment manuell durchführen möchten, folgen Sie diesen Schritten:

### 1. Anwendung bauen

```bash
mvn clean package -DskipTests
```

### 2. Namespace erstellen

```bash
oc new-project chatgpt-logger
```

### 3. Kubernetes-Manifeste anwenden

```bash
oc apply -f openshift/configmap.yaml
oc apply -f openshift/pvc.yaml
oc apply -f openshift/deployment.yaml
oc apply -f openshift/service.yaml
oc apply -f openshift/route.yaml
```

### 4. Image Stream erstellen und Build starten

```bash
oc create imagestream chatgpt-logger
oc start-build chatgpt-logger --from-dir=. --follow
```

## Konfigurationsanpassungen

Die Anwendungskonfiguration ist in der ConfigMap `chatgpt-logger-config` zu finden. Sie können diese nach Bedarf anpassen:

```bash
oc edit configmap chatgpt-logger-config
```

## Zugriff auf die Anwendung

Nach erfolgreichem Deployment ist die Anwendung über die erstellte Route verfügbar. Die URL können Sie mit folgendem Befehl abrufen:

```bash
oc get route chatgpt-logger -o jsonpath='{.spec.host}'
```

## Fehlerbehebung

### Logs ansehen

```bash
# Pod-Name abrufen
oc get pods -l app=chatgpt-logger

# Logs eines spezifischen Pods ansehen
oc logs <pod-name>
```

### Status der Pods überwachen

```bash
oc get pods -l app=chatgpt-logger -w
```

### Anwendung manuell neu starten

```bash
oc rollout restart deployment chatgpt-logger
```