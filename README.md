<div align="center">

# 🏛️ Civic Circuit

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.7-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=for-the-badge&logo=spring-security&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)

> 🎓 **A civic education platform** that helps users learn about governance, laws, and citizenship through interactive quizzes, structured articles, and a civic lexicon — with user progress tracking built in.

*🎓 Final Year Project*

</div>

---

## ✨ What is Civic Circuit?

**Civic Circuit** is a RESTful backend application for a civic literacy platform. Users can sign up, take randomised civic knowledge quizzes, and explore a structured lexicon of civic terms — each linked to detailed articles. The platform tracks each user's accuracy, streaks, and learning progress over time.

---

## 🌟 Key Features

| 🚀 Feature | 📝 Description |
|---|---|
| 👤 **User Auth** | Sign-up & login with BCrypt-hashed passwords |
| 🧠 **Civic Quiz** | Randomised 10-question quizzes on civic topics |
| 📊 **Progress Tracking** | Per-user accuracy rate, streaks & games completed |
| 📖 **Civic Lexicon** | Glossary of civic/legal terms with linked articles |
| 📰 **Articles** | Rich descriptions attached to each lexicon entry |
| 🌐 **CORS Ready** | Pre-configured for frontend at `localhost:3000` |
| ⚙️ **Multi-Profile** | Separate `dev` and `prod` configuration profiles |

---

## 🛠️ Tech Stack

| 🔧 Layer | 📦 Technology |
|---|---|
| ☕ Language | Java 21 |
| 🍃 Framework | Spring Boot 3.5.7 |
| 🔒 Security | Spring Security + BCrypt |
| 🗄️ Database | PostgreSQL |
| 🔗 ORM | Spring Data JPA / Hibernate |
| 🗺️ Mapping | ModelMapper 3.2.6 |
| ⚡ Boilerplate | Lombok |
| 🏗️ Build | Maven + Maven Wrapper |
| ☁️ Prod Hosting | Render (PostgreSQL) |

---

## 📁 Project Structure

```
Civic-Circuit/
├── 📂 src/
│   ├── 📂 main/
│   │   ├── 📂 java/com/spring/civic/
│   │   │   ├── 🚀 CivicCircuitApplication.java      # Entry point
│   │   │   ├── 📂 config/
│   │   │   │   ├── 🔒 WebSecurityConfig.java        # Spring Security (stateless)
│   │   │   │   ├── 🌐 CorsConfig.java               # CORS rules
│   │   │   │   └── ⚙️  AppConfiguration.java        # ModelMapper bean
│   │   │   ├── 📂 controllers/
│   │   │   │   ├── 🏠 HomeController.java           # Auth endpoints
│   │   │   │   ├── 🧠 QuizController.java           # Quiz endpoints
│   │   │   │   ├── 📰 ArticleController.java        # Article endpoints
│   │   │   │   └── 📖 LexiconController.java        # Lexicon endpoints
│   │   │   ├── 📂 service/
│   │   │   │   ├── 👤 UserService.java
│   │   │   │   ├── 🧠 QuizService.java
│   │   │   │   ├── 📰 ArticleService.java
│   │   │   │   └── 📖 LexiconService.java
│   │   │   ├── 📂 model/
│   │   │   │   ├── 👤 UserDetails.java              # User entity
│   │   │   │   ├── 🧩 Quiz.java                     # Quiz question entity
│   │   │   │   ├── 📰 Article.java                  # Article entity
│   │   │   │   └── 📖 Lexicon.java                  # Lexicon term entity
│   │   │   ├── 📂 dtos/
│   │   │   │   ├── LoginDTO / SignUpDTO / UserDTO
│   │   │   │   ├── QuizDTO
│   │   │   │   └── ArticleDTO
│   │   │   └── 📂 repo/                             # JPA Repositories
│   │   └── 📂 resources/
│   │       ├── ⚙️  application.properties           # Active profile selector
│   │       ├── 🔧 application.dev.properties        # Local dev DB config
│   │       └── 🚀 application.prod.properties       # Railway prod DB config
│   └── 📂 test/
├── 📄 pom.xml
└── 🔧 mvnw / mvnw.cmd
```

---

## 🔌 API Endpoints

### 👤 Authentication — `/app`

| Method | Endpoint | 📝 Description |
|---|---|---|
| `GET` | `/app/test` | 🟢 Health check |
| `POST` | `/app/sign-up` | ✏️ Register a new user |
| `POST` | `/app/login` | 🔑 Login and get user profile |

### 🧠 Quiz — `/quiz`

| Method | Endpoint | 📝 Description |
|---|---|---|
| `GET` | `/quiz/quetions` | 🎲 Fetch 10 random quiz questions |
| `POST` | `/quiz/insert` | ➕ Add a new question |
| `POST` | `/quiz/submit/{email}` | ✅ Submit answers & update user stats |

### 📖 Lexicon — `/lexicon`

| Method | Endpoint | 📝 Description |
|---|---|---|
| `GET` | `/lexicon/{id}` | 🔍 Get a lexicon term by ID |
| `POST` | `/lexicon/save` | 💾 Save a new lexicon term |

### 📰 Articles — `/articles`

| Method | Endpoint | 📝 Description |
|---|---|---|
| `GET` | `/articles/{id}` | 📄 Get an article by ID |
| `POST` | `/articles/save` | 💾 Save a new article (linked to lexicon) |

---

## ⚙️ Configuration

### 🔧 Local Development (`application.dev.properties`)

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/civic
spring.datasource.username=postgres
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 🚀 Production (`application.prod.properties`)

Configured for **Railway** hosted PostgreSQL. The active profile is controlled by:

```properties
spring.profiles.active=${ENV:dev}
```

Set the `ENV=prod` environment variable on your deployment platform to switch profiles.

---

## 🚀 Getting Started

### 📋 Prerequisites

- ✅ Java 21+
- ✅ PostgreSQL running locally
- ✅ A database named `civic` created in PostgreSQL

```sql
CREATE DATABASE civic;
```

---

### ▶️ Run the Server

**🐧 Linux / macOS:**
```bash
./mvnw spring-boot:run
```

**🪟 Windows:**
```bash
mvnw.cmd spring-boot:run
```

The server starts at: **🌐 `http://localhost:8080`**

---

### 📦 Build a JAR

```bash
./mvnw clean package
java -jar target/Civic-Circuit-0.0.1-SNAPSHOT.jar
```

---

## 📊 User Progress Model

Every time a user completes a quiz, their profile is automatically updated:

| 📈 Field | 💡 Description |
|---|---|
| `gamesCompleted` | Total quizzes finished |
| `attempted` | Total questions answered |
| `factor` | Total correct answers |
| `accuracyRate` | `(correct / attempted) × 100` |
| `streaks` | Consecutive activity streaks |
| `learningTime` | Time spent on the platform |

---

## 🧪 Running Tests

```bash
./mvnw test
```

---

## 📂 Data Model Relationships

```
Lexicon (1) ──────────── (Many) Article
  │
  └── word, id

Article ─── aTitle, aNumber, aDesc, lexicon_id (FK)

Quiz ─── qid, quetion, rightanswer, option1, option2, option3

UserDetails ─── email (PK), fullname, password (BCrypt), stats...
```

---

## 📚 Reference Documentation

- 🍃 [Spring Boot Docs](https://docs.spring.io/spring-boot/3.5.7/reference/)
- 🔒 [Spring Security](https://docs.spring.io/spring-security/reference/)
- 🗄️ [Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/)
- 🗺️ [ModelMapper](http://modelmapper.org/getting-started/)

---

<div align="center">

🏛️ Built with ❤️ for Civic Literacy | Final Year Project

</div>
