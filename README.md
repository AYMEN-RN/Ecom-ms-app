# Activité Pratique N°2 — Architecture Micro-services avec Spring Cloud

Application e-commerce basée sur une architecture micro-services permettant de gérer des **factures** composées de **produits** et rattachées à un **client**. Chaque service possède sa propre base H2 en mémoire et s'enregistre auprès d'Eureka ; la passerelle expose l'ensemble des API.

## Stack technique

- **Java 21**
- **Spring Boot 3.3.5** · **Spring Cloud 2023.0.3**
- Eureka Discovery, Spring Cloud Config (mode `native`), Spring Cloud Gateway, OpenFeign
- Spring Data JPA, Spring Data REST, Spring HATEOAS, H2, Lombok
- Maven 3.9 (wrapper `mvnw` / `mvnw.cmd` inclus)
- Front : Angular 21.2, TypeScript 5.9, npm 10.9

## Structure du projet

```text
Ecom-ms-app/
├── discovery-service/   # Annuaire Eureka (8761)
├── config-service/      # Configuration centralisée Spring Cloud Config (9999)
├── gateway-service/     # API Gateway Spring Cloud Gateway (8888)
├── customer-service/    # Gestion des clients (8081)
├── inventory-service/   # Gestion des produits (8082)
├── billing-service/     # Facturation avec OpenFeign (8083)
├── angular-client/      # Client web Angular (4200)
├── .mvn/ + mvnw        # Wrapper Maven
└── README.md
```

Chaque service contient son propre `pom.xml` et son code source sous `src/main/java/com/aymen/ecom/...`.

## Prérequis

- JDK 21 (`JAVA_HOME` configuré)
- Maven 3.9+ ou utilisation du wrapper fourni
- Node.js 22+ et npm pour le client Angular

## Build

Depuis la racine du projet :

```bash
# Linux / macOS
./mvnw -f discovery-service/pom.xml clean package
./mvnw -f config-service/pom.xml clean package
./mvnw -f gateway-service/pom.xml clean package
./mvnw -f customer-service/pom.xml clean package
./mvnw -f inventory-service/pom.xml clean package
./mvnw -f billing-service/pom.xml clean package
```

```powershell
# Windows PowerShell
.\mvnw.cmd -f discovery-service\pom.xml clean package
.\mvnw.cmd -f config-service\pom.xml clean package
.\mvnw.cmd -f gateway-service\pom.xml clean package
.\mvnw.cmd -f customer-service\pom.xml clean package
.\mvnw.cmd -f inventory-service\pom.xml clean package
.\mvnw.cmd -f billing-service\pom.xml clean package
```

## Exécution

Démarrer les services dans cet ordre (dans des terminaux séparés) ; remplacer `./mvnw` par `.\mvnw.cmd` sous Windows :

```bash
# 1. Découverte et configuration
./mvnw.cmd -f discovery-service/pom.xml spring-boot:run     # http://localhost:8761
./mvnw.cmd -f config-service/pom.xml spring-boot:run        # http://localhost:9999

# 2. Services métier
./mvnw.cmd -f customer-service/pom.xml spring-boot:run      # http://localhost:8081
./mvnw.cmd -f inventory-service/pom.xml spring-boot:run     # http://localhost:8082
./mvnw.cmd -f billing-service/pom.xml spring-boot:run       # http://localhost:8083

# 3. Passerelle
./mvnw.cmd -f gateway-service/pom.xml spring-boot:run       # http://localhost:8888
```

### Client Angular

```bash
cd angular-client
npm install
npm start
```

L'interface est disponible sur `http://localhost:4200` (pages Clients, Produits et Facture), avec un proxy de développement vers la gateway sur `http://localhost:8888`.

# Capture de l'interface 
![Diagramme de classes du réseau de neurones](screenshots/Screenshot 2026-12-18 234134.png)


## Points d'accès principaux

| URL | Description |
|-----|-------------|
| `http://localhost:8761` | Console Eureka |
| `http://localhost:9999/customer-service/default` | Configuration servie par le config server |
| `http://localhost:8888/customer-service/api/customers` | Liste des clients via la gateway (Spring Data REST) |
| `http://localhost:8888/inventory-service/api/products` | Liste des produits via la gateway (Spring Data REST) |
| `http://localhost:8888/billing-service/bills/1` | Facture enrichie (client + lignes produits via OpenFeign) |

## Auteur

**Riani Aymen — GLSID** (`AYMEN-RN - GLSID`)
