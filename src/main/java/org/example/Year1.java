package org.example;

import java.util.HashMap;
import java.util.Map;

public class Year1 implements CareerYear {
    private final Map<String, String> schedule = new HashMap<>();
    private Specialty specialty; // Composition

    public Year1() {
        loadSchedule();
    }

    public void setSpecialty(Specialty specialty) {
        this.specialty = specialty;
    }

    private void loadSchedule() {
        // PHASE 1: THE FOUNDATIONS (Months 1-4)
        // Month 1: Memory & Logic
        schedule.put("1-1", "Memory Management: Stack vs Heap & LIFO.");
        schedule.put("1-2", "Flow Control: Bitwise operators and complex loops.");
        schedule.put("1-3", "Methods: Pass by value vs reference & Recursion.");
        schedule.put("1-4", "MILESTONE: Memory Simulator & Console Debugger.");

        // Month 2: Advanced OOP
        schedule.put("2-1", "Object Lifecycle: Constructors & Garbage Collection.");
        schedule.put("2-2", "Encapsulation: Access Modifiers & Package design.");
        schedule.put("2-3", "Inheritance vs Composition: The 'is-a' vs 'has-a' rule.");
        schedule.put("2-4", "MILESTONE: University Management System (Logic only).");

        // Month 3: Data Structures (Collections)
        schedule.put("3-1", "Java Collections Framework: Lists & Sets internals.");
        schedule.put("3-2", "Maps & Hashing: How HashMap works under the hood.");
        schedule.put("3-3", "Generics <T>: Creating type-safe reusable code.");
        schedule.put("3-4", "MILESTONE: Custom Data Structure Implementation.");

        // Month 4: Functional Programming
        schedule.put("4-1", "Lambda Expressions & Functional Interfaces.");
        schedule.put("4-2", "Streams API: Declarative data processing (Filter/Map).");
        schedule.put("4-3", "Optional API: Handling NullPointerExceptions like a pro.");
        schedule.put("4-4", "MILESTONE: Functional Data Processor Project.");

        // PHASE 2: ARCHITECTURAL PILLARS (Months 5-8)
        for (int m = 5; m <= 8; m++) {
            schedule.put(m + "-1", "SOLID Principles: SRP & Open/Closed Focus.");
            schedule.put(m + "-2", "Creational Patterns: Singleton & Factory Method.");
            schedule.put(m + "-3", "Structural Patterns: Adapter & Decorator.");
            schedule.put(m + "-4", "MILESTONE: Refactoring Legacy Code to Design Patterns.");
        }

        // PHASE 3: PRECISION TOOLS (Months 9-12)
        // Month 9: Multithreading
        schedule.put("9-1", "Threads & Runnable: Creating concurrent tasks.");
        schedule.put("9-2", "Synchronization: Volatile, Atomic & Locks.");
        schedule.put("9-3", "Executor Service & Thread Pools.");
        schedule.put("9-4", "MILESTONE: Multi-threaded File Downloader.");

        // Month 10: I/O and Networking
        schedule.put("10-1", "Java I/O vs NIO: Buffer-oriented processing.");
        schedule.put("10-2", "Serialization: Saving objects to disk.");
        schedule.put("10-3", "Sockets: Basic Client-Server communication.");
        schedule.put("10-4", "MILESTONE: Local Chat Server.");

        // Month 11: Reflection & Testing
        schedule.put("11-1", "Reflection API: Analyzing code at runtime.");
        schedule.put("11-2", "Annotations: Creating custom @Interfaces.");
        schedule.put("11-3", "JUnit 5: Unit testing foundations.");
        schedule.put("11-4", "MILESTONE: Test-Driven Development (TDD) Lab.");

        // Month 12: The Grand Finale
        schedule.put("12-1", "Clean Code & Best Practices (Uncle Bob).");
        schedule.put("12-2", "System Design: Monolithic Architecture.");
        schedule.put("12-3", "Final Project: The Smart City Simulator.");
        schedule.put("12-4", "GRADUATION: Year 1 Core Certification.");
    }

    @Override
    public String getWeeklyActivity(int month, int week, int day) {
        String base = "Year 1 [" + getPhaseName(month) + "]: " +
                schedule.getOrDefault(month + "-" + week, "Planning phase...");

        if (specialty != null) {
            base += "\n" + specialty.getSpecialTopic();
        }
        return base + " (Day " + day + ")";
    }

    @Override
    public String getPhaseName(int month) {
        if (month <= 4) return "FOUNDATIONS";
        if (month <= 8) return "PILLARS";
        return "PRECISION TOOLS";
    }
}