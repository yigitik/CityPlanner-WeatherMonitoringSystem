# City Planner & Weather Monitoring System

A JavaFX desktop application that simulates real-time weather updates for multiple cities while providing interactive data visualization, filtering, sorting, and trip planning features.

The project was developed to demonstrate object-oriented software design through the implementation of several design patterns in a modular Java application.

---

# Features

### City Monitoring

- Display weather information for multiple cities
- Automatic weather updates at regular intervals
- Dynamic temperature changes
- Real-time UI synchronization

### Weather Visualization

- Temperature comparison using a Bar Chart
- Weather distribution using a Pie Chart
- Automatic chart updates whenever weather data changes

### Filtering

Filter cities by weather condition:

- All
- Sunny
- Cloudy
- Rainy
- Snowy

### Sorting

Sort city information using different strategies:

- Alphabetically
- Population
- Area

### Trip Planning

Estimate different city visit experiences using decorators, including:

- Walking Tour
- Museum Visit
- Shopping Mall Visit
- City Center Visit

---

# Design Patterns

This project demonstrates practical implementations of several object-oriented design patterns.

### Observer Pattern

The weather provider periodically updates weather information and automatically notifies the user interface.

### Strategy Pattern

Different sorting algorithms can be selected dynamically without modifying the application logic.

### Iterator Pattern

A custom iterator is used to traverse filtered city collections efficiently.

### Decorator Pattern

City visit plans are extended dynamically by combining optional activities.

---

# Technologies

- Java
- JavaFX
- Gradle
- Object-Oriented Programming
- Design Patterns

---

# Project Structure

```text
src/
├── model/
├── repository/
├── observer/
├── strategy/
├── iterator/
├── decorator/
├── ui/
└── MainApp.java
```

---

# Architecture

```text
                JavaFX UI
                     │
              Weather Provider
          (Observer Pattern)
                     │
        -------------------------
        │                       │
   City Repository         UI Components
        │                       │
  Strategy Pattern       Charts & Tables
        │
 Iterator Pattern
        │
 Decorator Pattern
```

---

# Getting Started

## Requirements

- Java 17 or newer
- Gradle

## Clone the repository

```bash
git clone <repository-url>
```

## Build

```bash
gradlew clean shadowJar
```

## Run

```bash
java -jar build/libs/yourPackagedApp.jar
```

or

```bash
gradlew run
```

---

# Learning Outcomes

This project demonstrates experience with:

- JavaFX Desktop Development
- Object-Oriented Programming
- Design Pattern Implementation
- Real-Time UI Updates
- Concurrent Programming
- Data Visualization
- Modular Software Architecture

---

# Future Improvements

- Integration with a real weather API
- Interactive map support
- Historical weather analysis
- Favorite cities
- Weather notifications
- Export reports
- Database integration

---

# Screenshots

Application screenshots can be added inside a `screenshots/` directory.

Example:

```text
screenshots/
├── dashboard.png
├── charts.png
├── filtering.png
└── trip-planner.png
```
