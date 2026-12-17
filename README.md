# Acarajé da Sorte 🍤

A simple fortune cookie web application built with **Java 21 and Spring Boot**.

The application displays a random positive message when users access the page or click the button to receive another fortune.

## 🖥️ Application Preview

    ☁️ Deployment

Deployed on **Render** using Docker and Spring Boot.

**Live application:** https://acaraje-da-sorte.onrender.com/

*⚠️Note: The free Render instance may spin down after inactivity. The first request after suspension can take 50 seconds or more to respond.*

<p align="center">
  <img src="./src/main/resources/static/acarajeDaSorte.jpeg"
       alt="Acarajé da Sorte"
       width="200">
</p>

## 🛠️ Technologies

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming language |
| Spring Boot | Backend framework |
| Spring Web | REST API |
| Maven | Dependency management |
| HTML5 | Frontend structure |
| CSS3 | Styling |
| JavaScript | Frontend interactions and API consumption |
| JSON | Message data storage |
| Docker | Containerization |
| Render | Cloud deployment |

## 🏗️ Architecture — File Communication

The application follows a layered architecture, separating HTTP requests, business logic, and data access.

![Flow Acarajé da Sorte](src/main/resources/static/flowAcarajeDaSorte.png)

### Component responsibilities

| Component | Responsibility |
|---|---|
| `SentenceController` | Receives HTTP requests and returns API responses. |
| `SentenceService` | Coordinates application logic. |
| `SentenceRepository` | Retrieves messages from the JSON file. |
| `Sentence` | Represents a fortune message with its ID and text. |
| `script.js` | Calls the REST API and updates the frontend. |
| `index.html` | Defines the application page structure. |
| `style.css` | Controls the visual presentation. |

## 🔌 REST API

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/sentences/random` | Returns a random fortune message. |
| GET | `/api/sentences/{id}` | Returns a fortune message by ID. |

### Example JSON response

```json
{
  "id": 1,
  "text": "Believe in the possibilities ahead."
}
```

**Author:** [Deise Kinsk](https://github.com/deisekinsk) | [GitHub Repository](https://github.com/deisekinsk/fortune-cookie-java)
