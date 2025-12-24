package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "plan_maestro")
public class PlanContent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int year;
    private int monthNumber;
    private String monthTheme;
    private String week;
    private String day;

    @Column(columnDefinition = "TEXT")
    private String topic;

    // Default constructor (Required by JPA)
    public PlanContent() {}

    // Constructor with 6 arguments (Required by MigrationService)
    public PlanContent(int year, int monthNumber, String monthTheme, String week, String day, String topic) {
        this.year = year;
        this.monthNumber = monthNumber;
        this.monthTheme = monthTheme;
        this.week = week;
        this.day = day;
        this.topic = topic;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public int getMonthNumber() { return monthNumber; }
    public void setMonthNumber(int monthNumber) { this.monthNumber = monthNumber; }
    public String getMonthTheme() { return monthTheme; }
    public void setMonthTheme(String monthTheme) { this.monthTheme = monthTheme; }
    public String getWeek() { return week; }
    public void setWeek(String week) { this.week = week; }
    public String getDay() { return day; }
    public void setDay(String day) { this.day = day; }
    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }
}