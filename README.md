# MediRdv

![CI](https://github.com/lahmarons/MediRdv/actions/workflows/ci.yml/badge.svg)

Backend de gestion de rendez-vous médicaux, découpé en sept services Spring Boot : patients, médecins,
rendez-vous et notifications. Travaux pratiques du module Microservices, 5e année de génie logiciel,
EPI Sousse, novembre et décembre 2026.

**Technologies :** Java 17, Spring Boot 4, Spring Cloud (Config, Eureka, Gateway, OpenFeign), RabbitMQ,
Spring Data JPA, MySQL, Swagger.

## Architecture

```mermaid
flowchart LR
    C[Client] --> G[gateway-service]
    G --> P[patient-service]
    G --> M[medecin-service]
    G --> R[rdv-service]
    R -- OpenFeign --> P
    R -- OpenFeign --> M
    R -- rdv.created --> Q([RabbitMQ])
    Q --> N[notification-service]
```

| Service | Port | Rôle | Base |
|---|---|---|---|
| `config-service` | 8889 | Configuration centralisée | |
| `discovery-service` | 8761 | Annuaire des services (Eureka) | |
| `gateway-service` | 8888 | Point d'entrée, une route par service inscrit dans Eureka | |
| `patient-service` | 8081 | Patients et maladies | `bd-patient` |
| `medecin-service` | 8082 | Médecins | `bd-medecin` |
| `rdv-service` | 8083 | Rendez-vous | `bd-rdv` |
| `notification-service` | 8084 | Reçoit les rendez-vous créés | |

- **Appels synchrones :** `rdv-service` complète chaque rendez-vous avec le patient et le médecin, demandés
  aux deux autres services par OpenFeign.
- **Messages asynchrones :** à chaque rendez-vous créé, `rdv-service` publie un événement JSON dans
  RabbitMQ, que `notification-service` lit dans une file durable.
- **DTO et pagination :** `patient-service` ne renvoie jamais ses entités, et sa liste est paginée.

## Points d'accès

| Méthode | Chemin | Action |
|---|---|---|
| GET | `/api/patient/all?page=0&size=5` | Lister les patients, page par page |
| GET | `/api/patient/id/{id}` | Trouver un patient par identifiant |
| GET | `/api/patient/tel/{tel}` | Trouver un patient par téléphone |
| GET | `/api/patient/maladie/{nom}` | Lister les patients ayant une maladie |
| POST | `/api/patient/add` | Ajouter un patient |
| PUT | `/api/patient/addMaladie/{patientId}/{maladieId}` | Associer une maladie à un patient |
| GET | `/api/medecin/all` | Lister les médecins |
| GET | `/api/medecin/id/{id}` | Trouver un médecin |
| POST | `/api/medecin/add` | Ajouter un médecin |
| GET | `/api/rdv/all` | Lister les rendez-vous, avec patient et médecin |
| GET | `/api/rdv/{id}` | Trouver un rendez-vous |
| POST | `/api/rdv/add` | Créer un rendez-vous et publier l'événement |

Par la gateway, le chemin commence par le nom du service :
`http://localhost:8888/patient-service/api/patient/all`.

## Lancer le projet

Il faut Java 17, MySQL sur le port 3306 (utilisateur `root` sans mot de passe) et RabbitMQ sur le port 5672 :

```bash
docker run -d --name medirdv-rabbit -p 5672:5672 -p 15672:15672 rabbitmq:management
```

1. Créer les bases `bd-patient` et `bd-medecin`. La base `bd-rdv` est créée au démarrage.
2. Lancer `config-service`, puis `discovery-service`, puis les autres services, chacun dans son dossier :

```bash
./mvnw spring-boot:run
```

La documentation Swagger est sur `http://localhost:8081/swagger-ui.html` (patients) et
`http://localhost:8082/swagger-ui.html` (médecins).
