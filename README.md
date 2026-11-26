# Bacheca Elettronica — Progetto di Basi di Dati

Applicazione Java con interfaccia testuale (CLI) collegata a un database relazionale MySQL/MariaDB per la gestione di una bacheca di annunci. Il sistema è progettato seguendo il pattern architetturale **MVC (Model-View-Controller)** con livello **DAO** e logica transazionale delegata a *Stored Procedure* lato database.

## Funzionalità principali

* **Autenticazione e gestione utenze:** registrazione di nuovi account con associazione dei recapiti e login differenziato in base al ruolo (**Utente** o **Gestore**).
* **Operazioni Utente:**
  * Pubblicazione di nuovi annunci.
  * Ricerca degli annunci filtrati per categoria.
  * Possibilità di seguire annunci di interesse e contrassegnare i propri annunci come venduti.
  * Pubblicazione di commenti pubblici sugli annunci e invio di messaggi privati tra utenti.
* **Operazioni Gestore:**
  * Creazione e gestione delle categorie merceologiche.
  * Consultazione del report sulle vendite degli utenti.

## Struttura del repository

```text
├── libs/                  # Connettori JDBC (MySQL Connector/J e MariaDB Java Client)
├── resources/             # File di configurazione della connessione al database (db.properties)
├── schema.sql             # Script SQL per la creazione di database, tabelle e stored procedure
└── src/main/java/io/github/davideviola/
    ├── Main.java          # Entry point dell'applicazione
    ├── controller/        # Gestione del flusso applicativo e controllo per ruolo
    ├── exception/         # Eccezioni personalizzate (Application, Controller, DAO)
    ├── model/
    │   ├── dao/           # Classi DAO per l'invocazione delle stored procedure via JDBC
    │   ├── domain/        # Entità del dominio (Annuncio, Utente, Categoria, ecc.)
    │   └── dto/           # Oggetti di trasferimento dati per richieste e risultati
    └── view/              # Interfacce CLI per Login, Utente e Gestore
