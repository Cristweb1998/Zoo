🦁 Zoo Management System

Applicazione web sviluppata con Spring Boot per la gestione di animali e specie all'interno di uno zoo. Permette sia la gestione tramite interfaccia web sia tramite API REST JSON.

⚡ Funzionalità

Visualizzazione, creazione e rimozione di specie

Visualizzazione, creazione e rimozione di animali collegati alle specie

Endpoint REST JSON per ottenere dati sulle specie e sugli animali

Architettura Spring Boot / JPA / Hibernate

🛠 Tecnologie utilizzate

Java 17

Spring Boot 3

Spring Data JPA / Hibernate

Thymeleaf

MySQL

Maven

📂 Struttura del progetto
src/
├── main/
│   ├── java/com/example/zoo/
│   │   ├── controller/       # Controller per gestire le richieste web
│   │   ├── entity/           # Classi entità Specie e Animale
│   │   └── repository/       # Repository JPA per DB
│   └── resources/
│       ├── templates/        # Pagine HTML con Thymeleaf
│       └── application.properties
├── test/
│   └── java/com/example/zoo/ # Test unitari
database/
└── zoo.sql                    # Script per creare il database

💾 Database

Incluso script SQL database/zoo.sql per creare le tabelle e le relazioni tra Specie e Animale.

🚀 Avvio del progetto

Clonare il repository

Importare il progetto in un IDE Java (Eclipse, IntelliJ ecc.)

Configurare il database nel file application.properties

Avviare l'applicazione Spring Boot

Accedere alle pagine dell'applicazione:

🌐 Pagine web

Gestione specie
Pagina principale per la gestione delle specie: creazione, modifica, rimozione
http://localhost:8080/specie-tabella

Gestione animali
Pagina per la gestione degli animali: visualizzazione, modifica
http://localhost:8080/animali-tabella

🔗 API REST (JSON)

Tutte le specie: http://localhost:8080/specie

Specie per ID: http://localhost:8080/specie/{id}

Tutti gli animali: http://localhost:8080/animali

Animale per ID: http://localhost:8080/animali/{id}

Esempio per ottenere la specie con ID 1:
http://localhost:8080/specie/1

Esempio per ottenere l’animale con ID 1:
http://localhost:8080/animali/1

Autore
Cristian Bruno
