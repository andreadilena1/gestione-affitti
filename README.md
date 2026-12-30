# Gestione affitti

Gestionale per piccoli proprietari che affittano stanze o altri immobili. Tiene traccia di contratti, canoni mensili, quote condominiali e ripartizione delle bollette tra gli inquilini. Nasce da un caso reale: gestire le stanze che affitto, che oggi seguo con fogli e messaggi.

## Funzionalità

### Disponibili
- Struttura del progetto (Spring Boot + PostgreSQL)

### In programma
- Immobili e unità affittabili (stanze, garage)
- Contratti con generazione automatica delle scadenze mensili
- Periodi extra fuori contratto (es. pochi giorni per esami)
- Ripartizione delle bollette tra i contratti attivi, giorno per giorno
- Quote condominiali e confronto con la spesa reale
- Riepilogo mensile con incassi e arretrati
- Bacheca avvisi per immobile e per stanza, con allegati

## Tecnologie
- Java 21
- Spring Boot 4.2
- Spring Data JPA (Hibernate)
- PostgreSQL 18
- Maven

## Come avviarlo 
### Requisiti
- Java 21
- PostgreSQL 18

### Database
Creare utente e database:

```sql
CREATE USER affitti_app WITH PASSWORD 'una-password';
CREATE DATABASE gestione_affitti OWNER affitti_app;
```

### Avvio
Impostare la variabile d'ambiente `DB_PASSWORD` con la password dell'utente, poi:

```
./mvnw spring-boot:run
```

Su Windows: `mvnw.cmd spring-boot:run`

## Stato del progetto
In sviluppo: creata la struttura del progetto, prossimo passo la connessione al database.