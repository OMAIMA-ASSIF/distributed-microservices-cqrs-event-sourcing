
# Order Management Platform

Examen blanc Systèmes Distribués.

## Description

Application distribuée de gestion des clients,
des produits, des stocks et des commandes.

## Architecture

- Microservices Spring Boot
- Architecture CQRS
- Event Sourcing avec Axon Framework
- Axon Server comme Event Store
- MySQL pour les projections de lecture
- Kafka pour le messaging
- Kafka Streams pour les analyses temps réel
- Spring Cloud Gateway
- Eureka Discovery Server
- Spring Cloud Config Server
- Angular
- Keycloak OAuth2/OIDC
- Docker Compose

## Microservices

- Customer Command / Query
- Inventory Command / Query
- Order Command / Query
- Analytics Service
- API Gateway
- Eureka Server
- Config Server

