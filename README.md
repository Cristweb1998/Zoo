# Zoo Management System

Applicazione web sviluppata con Spring Boot per la gestione di animali e specie all'interno di uno zoo.

---

## Funzionalità

L'applicazione permette di:

- Visualizzare la lista delle specie
- Aggiungere una nuova specie
- Eliminare una specie
- Visualizzare la lista degli animali
- Aggiungere un animale associato ad una specie
- Eliminare un animale

Le entità Specie e Animale sono collegate tramite una relazione OneToMany utilizzando JPA / Hibernate.

---

## Tecnologie utilizzate:
- Java  
- Spring Boot  
- Spring Data JPA  
- Hibernate  
- Thymeleaf  
- MySQL  
- Maven  

---

## Struttura del progetto

Il progetto segue la classica architettura Spring Boot:

- entity → classi che rappresentano le tabelle del database  
- repository → accesso ai dati con Spring Data JPA  
- controller → gestione delle richieste web  
- templates → pagine HTML con Thymeleaf  

---

## Database

Nel progetto è incluso lo script SQL per creare il database che si trova nella cartella database.

## Avvio del progetto

1. Clonare il repository
2. Importare il progetto in un IDE Java (es. Eclipse,intellij,ecc.)
3. Configurare il database nel file application.properties
4. Avviare l'applicazione Spring Boot
5. aprire il browser alle pagine

## Pagine dell'applicazione

Dopo aver avviato il progetto, è possibile accedere alle seguenti pagine:

 Gestione specie
 - Pagina principale per la gestione delle specie: creazione, modifica e rimozione.
 URL: http://localhost:8080/specie-tabella

Gestione animali
- Pagina per la gestione degli animali: visualizzazione e modifica dei dati.
URL: http://localhost:8080/animali-tabella

## Autore
Cristian Bruno
   
