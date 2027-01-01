# Système de location de voitures – architecture microservices

Projet académique (Master Informatique & IA, Université Ibn Tofail) réalisé en équipe : application de gestion de location de voitures conçue en architecture microservices avec Spring Boot et Spring Cloud.

## Architecture
| Service | Rôle | Port |
|---|---|---|
| `discovery-service` | Annuaire des services (Eureka Server) | 8761 |
| `gateway-service` | Point d'entrée unique (Spring Cloud Gateway) | 8888 |
| `Voitures-service` / `GestionVoitures` | Gestion du parc de véhicules | 8082 |
| `Client-service` | Gestion des clients | 8085 |
| `Reservation_voiture` | Réservations | – |
| `Location` | Locations (agrège véhicules, clients, réservations) | 8084 |
| `maintenance-service` | Entretiens préventifs / correctifs | 8081 |
| `GestionUtilisateur-service` | Utilisateurs et rôles | – |

Les services communiquent entre eux via **OpenFeign** et s'enregistrent auprès d'**Eureka**. Chaque service expose une **API REST (CRUD)** et dispose de sa propre base **H2** (Spring Data JPA).

## Technologies
Java 17 · Spring Boot · Spring Cloud (Eureka, Gateway, OpenFeign) · Spring Data JPA · H2 · Lombok · Maven · Postman

## Lancer le projet
1. Démarrer `discovery-service` puis `gateway-service`
2. Démarrer les autres services :
```bash
cd Voitures-service
./mvnw spring-boot:run      # ou : mvn spring-boot:run
```
3. Tester les API avec Postman, par exemple `GET http://localhost:8888/voitures/`

## Auteur
Anass Lachhab – [LinkedIn](https://www.linkedin.com/in/anass-lachhab-082861277) (projet réalisé en équipe)
