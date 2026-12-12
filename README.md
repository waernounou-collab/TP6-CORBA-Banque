# TP6 — Application bancaire distribuée avec CORBA

**Module :** Développement d'Applications Réparties (DAR)  
**Niveau :** LSI3 — Faculté des Sciences de Sfax  
**Année universitaire :** 2026–2027

## Présentation

Ce projet consiste à développer une application bancaire distribuée basée sur l'architecture client-serveur et la technologie CORBA.

Le client communique à distance avec le serveur bancaire afin d'effectuer différentes opérations sur les comptes.

## Fonctionnalités

- Création de comptes bancaires.
- Consultation d'un compte par son identifiant.
- Affichage de tous les comptes.
- Versement d'argent.
- Retrait d'argent.
- Conversion de l'Euro en Dinar Tunisien.
- Gestion des erreurs, notamment le solde insuffisant.

## Technologies utilisées

- Java 8
- CORBA
- IDL (Interface Definition Language)
- CORBA CosNaming (service de nommage)
- Maven
- IntelliJ IDEA

## Architecture du projet

```text
TP6-CORBA-Banque/
│
├── client/
│   ├── pom.xml
│   └── src/
│       └── main/
│           ├── java/
│           │   ├── Banque.idl
│           │   ├── corbaBanque/
│           │   └── corbaClient/
│           │       └── BanqueClient.java
│           └── resources/
│
├── serveur/
│   ├── pom.xml
│   └── src/
│       └── main/
│           ├── java/
│           │   ├── Banque.idl
│           │   ├── corbaBanque/
│           │   ├── corbaServer/
│           │   │   └── BanqueServer.java
│           │   └── service/
│           │       └── Banqueimpl.java
│           └── resources/
│
├── .gitignore
└── README.md
```

## Exécution du projet

### 1. Prérequis

- JDK 8
- IntelliJ IDEA
- Maven

### 2. Démarrer le service de nommage

Ouvrir un terminal et exécuter :

```powershell
tnameserv -ORBInitialPort 900
```

### 3. Démarrer le serveur

Ouvrir le projet `serveur` dans IntelliJ IDEA et exécuter la classe :

`corbaServer.BanqueServer`

Le serveur enregistre l'objet distant `banque` dans le service de nommage CORBA.

### 4. Démarrer le client

Exécuter la classe :

`corbaClient.BanqueClient`

Le client se connecte au serveur et réalise les opérations bancaires.

## Tests réalisés

| Test | Résultat |
|---|---|
| Création des comptes | Réussi |
| Versement | Réussi |
| Retrait | Réussi |
| Consultation | Réussi |
| Liste des comptes | Réussi |
| Conversion EUR vers DT | Réussi |
| Gestion du solde insuffisant | Réussi |

## Résultat

Les tests effectués confirment le bon fonctionnement de la communication distribuée entre le client et le serveur CORBA, ainsi que l'exécution des opérations bancaires et la gestion des erreurs.