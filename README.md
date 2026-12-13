# Uptime Checker

Service de surveillance de disponibilité d'URLs, construit en sprint pour démontrer une chaîne complète : API REST, traitement asynchrone, conteneurisation, orchestration Kubernetes et intégration continue.

## Architecture

```
Client ──POST /monitors──► API ──► [RabbitMQ : file "checks"] ──► Worker (x2)
                            │                                        │
                            └────────────► PostgreSQL ◄──────────────┘
                                     (monitors, monitor_results)
```

- **API** (Spring Boot) : enregistre les URLs à surveiller, publie un message par vérification, expose les résultats.
- **Worker** (Spring Boot) : consomme la file, appelle l'URL, enregistre le code HTTP, le temps de réponse ou l'erreur.
- **RabbitMQ** : découple l'API du traitement, les workers se scalent indépendamment.
- **PostgreSQL** : une table `monitor` (configuration) et une table `monitor_results` (historique des vérifications).

## Stack

Java 25, Spring Boot 4, Maven, JUnit 5 / Mockito, RabbitMQ, PostgreSQL, Docker, Kubernetes (kind), GitLab CI.

## Lancer en local (Docker Compose)

```bash
cp .env.example .env      # puis renseigner les valeurs
docker compose up --build
```

L'API écoute sur http://localhost:8080.

## Utiliser l'API

```bash
# Enregistrer une URL à surveiller
curl -X POST http://localhost:8080/monitors -H "Content-Type: application/json" -d '{"url": "https://example.com"}'

# Lister les moniteurs
curl http://localhost:8080/monitors

# [Lister les résultats : adapter la route]
curl http://localhost:8080/monitors/results
```

`POST /monitors` répond `202 Accepted` : la vérification est faite en différé par un worker. Une URL invalide est refusée avec un `400`.

## Déployer sur Kubernetes (kind)

```bash
docker build -t uptime-api:version -f api/Dockerfile .
docker build -t uptime-worker:version -f worker/Dockerfile .

kind create cluster --name uptime --config k8s/kind-config.yaml
kind load docker-image uptime-api:dev uptime-worker:dev --name uptime

kubectl apply -f k8s/namespace.yaml
kubectl create secret generic uptime-secrets -n uptime --from-literal=DB_USER=... --from-literal=DB_PASSWORD=...  -from-literal=RABBITMQ_USER=... --from-literal=RABBITMQ_PASSWORD=...
kubectl apply -f k8s/configmap.yaml -f k8s/postgres.yaml -f k8s/rabbitmq.yaml -f k8s/api.yaml -f k8s/worker.yaml
```

L'API est alors disponible sur http://localhost:8080 (NodePort mappé par la configuration kind). Les secrets ne sont jamais versionnés : `k8s/secret.example.yaml` n'est qu'un modèle.

## Tests

cd api && ./mvnw test (worker à venir)

Tests de contrôleur (`@WebMvcTest`, validation des entrées) et de service (Mockito), base H2 en mémoire pour les tests.

## Intégration continue

Pipeline GitLab CI (`.gitlab-ci.yml`) : build et tests de l'API et du worker à chaque push, rapports JUnit dans les merge requests.