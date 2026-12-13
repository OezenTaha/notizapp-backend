# Notizapp
Die Notizapp ist eine einfache Webanwendung zum Erstellen und Verwalten von Notizen, entwickelt im Modul Webtechnologien an der HTW Berlin. Nutzer können ihre Notizen mit Titel und Text in einer Übersicht ansehen und neue Notizen anlegen. Das Backend ist mit Spring Boot umgesetzt, das Frontend mit Vue.js.

## Lokal starten

Das Backend nutzt die PostgreSQL-Datenbank auf Render. Die Zugangsdaten kommen aus Umgebungsvariablen (nie ins Repo committen):

| Variable | Beispiel |
|---|---|
| `JDBC_DATABASE_URL` | `jdbc:postgresql://<host>.frankfurt-postgres.render.com:5432/<datenbank>` |
| `JDBC_DATABASE_USERNAME` | Username aus dem Render-Dashboard |
| `JDBC_DATABASE_PASSWORD` | Passwort aus dem Render-Dashboard |

## REST-Schnittstelle

| Methode | Route | Beschreibung |
|---|---|---|
| GET | `/notes` | alle Notizen (neueste zuerst) |
| GET | `/notes/{id}` | eine Notiz |
| POST | `/notes` | neue Notiz speichern, Body: `{"title": "...", "content": "..."}` |
