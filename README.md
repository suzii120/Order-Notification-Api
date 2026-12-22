# 📦 Order & Notification API

A full-stack **Spring Boot** web application demonstrating loose coupling, Java interfaces, and constructor-based dependency injection through a multi-channel order notification system (`EmailService`, `SmsService`, and `PopUpNotificationService`), paired with a responsive dark-mode frontend.

🔗 Live Demo:https://order-notification-api.onrender.com

---

## ✨ Features

* **Multi-Channel Notifications:** Dynamically switches between **Email**, **SMS**, and **Pop-Up** alert implementations at runtime.
* **Clean OOP Architecture:** Uses a `NotificationService` interface injected into `OrderService` so new notification channels can be added without modifying order logic.
* **Interactive Web UI:** Includes a **Control Center** (`index.html`) and **Order Studio** (`order.html`) with live customer alert previews and real-time backend confirmation.
* **Dockerized & Cloud-Ready:** Packaged with a multi-stage `Dockerfile` and deployed on Render.

---

## 🛠️ Tech Stack

* **Backend:** Java 17, Spring Boot 3.4.1 (Spring Web)
* **Frontend:** HTML5, CSS3 (Glassmorphism UI), Vanilla JavaScript (`Fetch API`)
* **Build & Deployment:** Maven, Docker, Render

---

## 📂 Project Structure

```text
Order-Notification-Api/
├── src/
│   └── main/
│       ├── java/com/example/demo/
│       │   ├── DemoApplication.java           # REST endpoints (/order, /ping)
│       │   ├── OrderService.java              # Handles order placement & dispatches alerts
│       │   ├── NotificationService.java       # Core notification interface
│       │   ├── EmailService.java              # Email alert implementation
│       │   ├── SmsService.java                # SMS alert implementation
│       │   └── PopUpNotificationService.java  # Pop-Up alert implementation
│       └── resources/
│           ├── static/
│           │   ├── index.html                 # Control Center landing page
│           │   └── order.html                 # Order & Notification Studio UI
│           └── application.properties         # Server port configuration
├── Dockerfile                                 # Multi-stage Maven + OpenJDK build
└── pom.xml                                    # Project dependencies
```

---

## 🔌 API Endpoints

| Method | Endpoint | Query Parameter | Description |
| :--- | :--- | :--- | :--- |
| `GET` | `/order` | `type` (`email`, `sms`, `popup`) | Places an order and triggers the selected notification service |
| `GET` | `/ping` | *None* | Lightweight health-check endpoint returning `OK` |

### Example Request
```http
GET /order?type=email
```

### Example Response
```text
Order placed! (EMAIL notification sent)
```

---

## 🚀 Run Locally

1. **Clone the repository:**
   ```bash
   git clone https://github.com/suzii120/Order-Notification-Api.git
   cd Order-Notification-Api
   ```

2. **Run with Maven:**
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Open in your browser:**
   Visit `http://localhost:8080` to launch the Control Center.
