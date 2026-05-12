# Projet Boutique - Microservices E-commerce

## Description
Plateforme e-commerce basée sur une architecture microservices avec Spring Boot, Eureka, API Gateway, Redis, PostgreSQL, et une application mobile Flutter.

## Architecture
- **Eureka Server** (8761) - Service discovery
- **API Gateway** (8090) - Point d'entrée unique
- **Produits Service** (8091) - Gestion des produits et catégories (avec cache Redis)
- **Avis Service** (8092) - Gestion des avis (communication via Feign)
- **PostgreSQL** (5432) - Base de données
- **Redis** (6379) - Cache
- **Application Mobile** - Flutter

## Prérequis
- Docker & Docker Compose
- Java 25 (JDK)
- Maven
- Flutter SDK (pour l'app mobile)
- Node.js (pour les tests Cypress)

## Installation et Lancement

### 1. Cloner le dépôt
```bash
git clone https://github.com/votre-username/projet-boutique.git
cd projet-boutique