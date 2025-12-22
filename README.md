# 🏗️ Java Engineering Roadmap System (v10.0)
**Architect:** Erika (Software Engineering Track)

Este es un sistema de gestión de carrera profesional diseñado bajo principios sólidos de **Programación Orientada a Objetos (POO)** e integrado con **Inteligencia Artificial Generativa**. El sistema ahora no solo define la hoja de ruta, sino que actúa como un mentor activo que interactúa con el estudiante.

## 🚀 Arquitectura Evolucionada

El sistema utiliza una arquitectura modular basada en contratos y desacoplamiento, ahora potenciada por **Spring AI**:

- **Abstracción & POO:** Uso de `CareerData` y servicios desacoplados para gestionar el estado del estudiante.
- **AI Mentorship Layer:** Integración de **Google Gemini 1.5 Flash** para proporcionar feedback técnico en tiempo real basado en el roadmap.
- **Contextual Awareness:** El sistema inyecta dinámicamente el progreso del usuario y el contenido del plan maestro en el prompt de la IA.

## 🛠️ Stack Tecnológico
- **Language:** Java 17+
- **Framework:** Spring Boot 3.x
- **AI Stack:** Spring AI + Google Gemini API
- **Data:** JSON Persistence (Migrando a SQL para filtrado dinámico)
- **Paradigm:** Object-Oriented Programming & AI-Driven Development

## 🔬 Roadmap de Ingeniería (Upcoming Features)
Estamos diseñando las siguientes optimizaciones de alto nivel:

1. **Token Optimization Engine (PROXIMAMENTE):** Implementación de filtrado granular vía SQL para inyectar únicamente el nodo técnico correspondiente al `AAAA/MM/DD` actual, reduciendo drásticamente el consumo de tokens y latencia.
2. **Advanced Rate Limit Handling (PROXIMAMENTE):** Sistema de reintentos con *exponential backoff* y gestión proactiva de cuotas (Error 429) para asegurar la disponibilidad del servicio bajo alta demanda.
3. **Deterministic Session Control:** Lógica de cierre de sesión basada en validación de objetivos diarios; la IA actuará como gatekeeper para avanzar al siguiente módulo.

## 📁 Estructura del Proyecto

```text
src/main/java/org/example/
├── EngineeringController.java # API REST & AI Interaction
├── PlanService.java           # Business Logic & Data Access
├── CareerData.java            # Record: Student State & Progress
└── PlanFunctions.java         # AI Tool Calling (Optional)

src/main/resources/
├── static/index.html          # Web Interface: UI Minimalista
├── plan_maestro.json          # Roadmap de 4 años (Data Source)
└── progreso.json              # Estado persistente del estudiante