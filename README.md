🏗# 🏗️ Engineering Tracker: Advanced Data Ecosystem (v11.0)
**Architect:** Erika (Software Engineering Track)

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-%236DB33F.svg?style=for-the-badge&logo=springboot&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=Hibernate&logoColor=white)
![Postgres](https://img.shields.io/badge/postgres-%23316192.svg?style=for-the-badge&logo=postgresql&logoColor=white)
![Lombok](https://img.shields.io/badge/Lombok-red?style=for-the-badge&logo=Lombok&logoColor=white)
![Google Gemini](https://img.shields.io/badge/Google%20Gemini-8E75B2?style=for-the-badge&logo=googlegemini&logoColor=white)
![Docker](https://img.shields.io/badge/docker-%230db7ed.svg?style=for-the-badge&logo=docker&logoColor=white)
![Git](https://img.shields.io/badge/git-%23F05033.svg?style=for-the-badge&logo=git&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ%20IDEA-000000.svg?style=for-the-badge&logo=intellij-idea&logoColor=white)

A high-performance career management system engineered with **Spring Boot 3.x**, designed to transform a static 4-year roadmap into a dynamic, AI-integrated professional development búnker. This version marks the transition from flat-file persistence to a robust **PostgreSQL-driven architecture**.

---

## 🚀 Architectural Evolution: The "Clean Code" Shift

Today's refactor focused on **Domain-Driven Design (DDD)** principles and internationalization, ensuring the system meets global engineering standards:

* **Standardized Domain Model:** Complete transition to English-only naming conventions for entities, services, and repositories, eliminating technical debt and "Spanglish" ambiguity.
* **Intelligent Data Synchronization:** Implemented a `DatabaseInitializer` that performs an automated "Hydration" process. It validates the PostgreSQL state before triggering the `MigrationService`, preventing data duplication and optimizing startup time.
* **Infrastructure Stabilization:** Resolved critical constructor mismatches and type-safety issues in the persistence layer.
* **AI Contextual Bridge:** Re-engineered `PlanFunctions` into a database-backed `PlanAiService`. Instead of reading raw JSON bytes, it now leverages **Java Streams** to provide the AI with a structured, real-time context of the roadmap.

---

## 🛠️ Tech Stack & Key Components

| Component | Technology | Role |
| :--- | :--- | :--- |
| **Language** | Java 17+ | Core logic and OOP principles |
| **Framework** | Spring Boot 3.x | Application engine and dependency injection |
| **Data Source** | PostgreSQL | Persistent storage for the 4-year roadmap |
| **AI Integration** | Spring AI (Gemini Ready) | Contextual aware mentorship via Function Calling |
| **Parser** | Jackson FasterXML | JSON-to-SQL ETL processing |

---

## 🔬 System Intelligence Roadmap (Upcoming)

1. **Smart Sync Engine:** Moving from full-migration to "Check-sum" based updates to synchronize JSON changes without wiping the database.
2. **Semantic Search (RAG):** Preparing the database for Vector search integration, allowing the AI to retrieve specific technical topics with high precision.
3. **Career Analytics:** Activating the `CareerStats` module to track learning velocity and mastery levels.

---

## 📁 Standardized Project Structure

```text
src/main/java/org/example/
├── config/
│   └── DatabaseInitializer.java # Smart Startup Sync Logic
├── controller/
│   └── EngineeringController.java # RESTful API Endpoints
├── model/
│   ├── PlanContent.java         # Primary Entity (JPA Mapped)
│   └── CareerStats.java         # Progress Persistence Draft
├── repository/
│   └── PlanRepository.java      # Data Access Layer (Spring Data JPA)
└── service/
    ├── PlanService.java         # Core Business Logic
    ├── MigrationService.java    # JSON ETL & Database Hydration
    └── PlanAiService.java       # AI Context/Function Provider