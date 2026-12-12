# Bacheca Elettronica

Applicazione Java da terminale per la gestione di una bacheca di annunci. Gli utenti possono pubblicare e cercare annunci, comunicare tra loro e seguire le inserzioni; i gestori amministrano le categorie e consultano le statistiche di vendita.

Il progetto è realizzato come applicazione didattica per basi di dati: usa MySQL, JDBC e un'architettura **MVC** con **DAO**. Le operazioni applicative vengono eseguite tramite stored procedure e le regole del dominio sono supportate da trigger e vincoli relazionali.

## Funzionalità

### Utente

- Registrazione con dati anagrafici, indirizzo di residenza, indirizzo di fatturazione facoltativo e uno o più recapiti.
- Accesso con credenziali e ruolo.
- Ricerca degli annunci attivi per categoria, includendo le sottocategorie e i commenti pubblici.
- Pubblicazione di annunci.
- Invio e consultazione dei messaggi privati associati agli annunci.
- Inserimento di commenti pubblici.
- Possibilità di seguire un annuncio e contrassegnare come venduti i propri annunci.

### Gestore

- Creazione di categorie radice e sottocategorie.
- Consultazione del report aggregato delle vendite per utente, con numero di annunci e percentuale venduta.

## Tecnologie e requisiti

- Java **17 o superiore**.
- MySQL **8.0 o superiore**.
- MySQL Connector/J 8.0.31, incluso in `libs/mysql-connector-j-8.0.31.jar`.
- IntelliJ IDEA (facoltativo, per importare ed eseguire il progetto).

Il repository non include un wrapper Maven o Gradle. Il progetto può essere compilato con `javac` oppure aperto in IntelliJ IDEA.

## Configurazione e avvio

### 1. Crea il database

Avvia MySQL e, dalla cartella principale del progetto, esegui lo script con un account amministrativo da PowerShell:

```powershell
Get-Content -Raw -Encoding UTF8 schema.sql | mysql --default-character-set=utf8mb4 -u root -p
```

*(In alternativa, da Prompt dei comandi `cmd` o terminale Unix: `mysql --default-character-set=utf8mb4 -u root -p < schema.sql`.)*

Lo script crea lo schema `bacheca_elettronica`, tabelle, stored procedure, trigger, utenti MySQL e dati di esempio. **Attenzione:** inizia con `DROP SCHEMA IF EXISTS` e ricrea lo schema da zero; elimina quindi tutti i dati già presenti in `bacheca_elettronica`. Elimina e ricrea anche gli utenti MySQL `login`, `utente` e `gestore`. Usalo solo su un'istanza di sviluppo o su dati sacrificabili e fai un backup prima di eseguirlo.

### 2. Configura la connessione

Crea o modifica `resources/db.properties` (il file è escluso dal controllo versione) con l'URL e le credenziali degli utenti creati dallo script:

```properties
CONNECTION_URL=jdbc:mysql://localhost:3306/bacheca_elettronica

LOGIN_USER=login
LOGIN_PASS=login_password

UTENTE_USER=utente
UTENTE_PASS=utente_password

GESTORE_USER=gestore
GESTORE_PASS=gestore_password
```

Se MySQL ascolta su un host o una porta diversi, aggiorna `CONNECTION_URL`. Le credenziali riportate sono quelle predefinite per lo sviluppo definite in `schema.sql`: sostituiscile con password robuste prima di usare dati o ambienti reali, aggiornando sia lo script sia il file locale.

### 3. Compila ed esegui da PowerShell

Esegui i comandi dalla cartella principale del repository:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -encoding UTF-8 -cp "libs\mysql-connector-j-8.0.31.jar" -d out (Get-ChildItem -Path src\main\java -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp "out;resources;libs\mysql-connector-j-8.0.31.jar" io.github.davideviola.Main
```

In IntelliJ IDEA, importa la cartella come progetto Java, imposta un JDK 17 o superiore, marca `src/main/java` come **Sources Root**, marca `resources` come **Resources Root** e aggiungi `libs/mysql-connector-j-8.0.31.jar` alle dipendenze del modulo. `db.properties` deve essere incluso nel classpath; se avvii da PowerShell con una working directory diversa dalla cartella del progetto, usa percorsi assoluti nelle voci del classpath.

All'avvio scegli **Login** oppure **Registrazione nuovo utente**. Dopo l'accesso, il menu disponibile dipende dal ruolo.

## Account di esempio

Lo script inizializza questi account applicativi:

| Ruolo | Username | Password |
|---|---|---|
| Gestore | `admin.rossi` | `gestore123` |
| Gestore | `admin.bianchi` | `gestore123` |
| Utente | `m.verdi` | `utente123` |
| Utente | `l.neri` | `utente123` |
| Utente | `g.russo` | `utente123` |
| Utente | `s.ferrari` | `utente123` |
| Utente | `a.esposito` | `utente123` |
| Utente | `f.romano` | `utente123` |

Sono credenziali dimostrative, non adatte a un ambiente reale.

## Struttura del progetto

```text
.
├── libs/
│   └── mysql-connector-j-8.0.31.jar
├── resources/
│   └── db.properties                 # Configurazione locale, non versionata
├── schema.sql                        # Schema, procedure, trigger, utenti e dati demo
└── src/main/java/io/github/davideviola/
    ├── Main.java                     # Punto di ingresso
    ├── controller/                   # Flusso applicativo e menu per ruolo
    ├── exception/                    # Eccezioni applicative, dei controller e dei DAO
    ├── model/
    │   ├── dao/                      # Accesso JDBC e DAO tipizzati delle stored procedure
    │   ├── domain/                   # Modelli di dominio, credenziali ed enum dei ruoli
    │   └── dto/                      # Record di richiesta e risultati delle procedure
    └── view/                         # Interfacce testuali e gestione input da console
```

## Modello dati

Lo schema relazionale comprende utenti e credenziali (`SHA-256`), recapiti, categorie gerarchiche, annunci, commenti pubblici, messaggi privati e relazioni di interesse (`Segue`). L'accesso al database segue il *Principle of Least Privilege*: gli utenti MySQL `login`, `utente` e `gestore` dispongono esclusivamente del privilegio `EXECUTE` sulle stored procedure di propria competenza, mentre i trigger applicano i vincoli di integrità su recapiti, indirizzi di fatturazione, categorie, annunci, commenti, iscrizioni e messaggi privati.
