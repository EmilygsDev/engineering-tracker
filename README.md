# 🏗️ Java Engineering Roadmap System (v9.0)
**Architect:** Erika (Software Engineering Track)

Este es un sistema de gestión de carrera profesional diseñado bajo principios sólidos de **Programación Orientada a Objetos (POO)**. El objetivo es proporcionar una hoja de ruta técnica de 4 años para alcanzar el nivel de **Senior Software Engineer**, especializándose en el ecosistema Java/Spring Boot.

## 🚀 Arquitectura del Software

El sistema utiliza una arquitectura modular basada en contratos (Interfaces) y desacoplamiento de lógica:

- **Abstracción:** Uso de la interface `CareerYear` para estandarizar el comportamiento de cada nivel.
- **Patrón Strategy:** Implementación de `Specialty` para inyectar conocimientos específicos (como Electrónica o IA) dinámicamente.
- **Inyección de Dependencias:** El `MasterPlan` actúa como el conmutador central que configura los módulos según la elección del usuario.
- **Polimorfismo:** Manejo de múltiples implementaciones de años bajo una misma estructura de datos (`Map<Integer, CareerYear>`).

## 🛠️ Stack Tecnológico
- **Language:** Java 17+
- **Paradigm:** Object-Oriented Programming (Pure OOP)
- **Architecture Patterns:** Strategy, Dependency Injection, Controller-Service-Data.

## 📁 Estructura del Proyecto

```text
src/org/example/
├── Main.java              # Entry point & User Interface
├── MasterPlan.java        # System Router & Dependency Injector
├── CareerYear.java        # Interface (The Contract)
├── Specialty.java         # Interface for modular extensions
├── Year1.java             # Core: Foundations & Memory Management
├── Year2.java             # Core: Spring Boot Ecosystem
├── Year3.java             # Core: Fullstack & Security
├── Year4.java             # Core: Cloud & Architecture
└── ElectronicsSpecialty.java # Strategy Implementation