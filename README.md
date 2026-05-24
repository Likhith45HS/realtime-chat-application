# Java Real-Time Chat Application

A simple Java Spring Boot chat application with real-time messaging via WebSocket (STOMP) and SQL persistence using MySQL.

## Features
- Real-time chat with WebSocket + STOMP
- Message persistence in SQL database via Spring Data JPA
- Simple browser UI served from `src/main/resources/static/index.html`

## Run locally

1. Open a terminal in `e:\chart`
2. Build the project:
   ```powershell
   mvn clean package
   ```
3. Run the app:
   ```powershell
   mvn spring-boot:run
   ```
4. Open the chat UI:
   - http://localhost:8080/

## MySQL setup

1. Create the database:
   ```sql
   CREATE DATABASE chat_app;
   CREATE USER 'chatuser'@'localhost' IDENTIFIED BY 'secret';
   GRANT ALL PRIVILEGES ON chat_app.* TO 'chatuser'@'localhost';
   FLUSH PRIVILEGES;
   ```
2. Update `src/main/resources/application.properties` if your MySQL host, database, username, or password differ.

## Notes
- The default configuration now uses MySQL.
- If you want to switch back to H2 for local testing, replace the datasource settings in `src/main/resources/application.properties` and add an H2 dependency again.
