# Cybersecurity Incident Reporting System

![Language](https://img.shields.io/badge/Language-Java-blue)
![Database](https://img.shields.io/badge/Database-MongoDB-green)
![GUI](https://img.shields.io/badge/Interface-Java%20Swing-orange)
![Project](https://img.shields.io/badge/Type-Desktop%20Application-red)

A **Java Swing desktop application** designed to simplify the reporting, management, and analysis of cybersecurity incidents. The system provides a user-friendly interface for recording incidents, managing case information, tracking status updates, and visualizing security trends using **MongoDB** for persistent storage.

---

## Overview

The **Cybersecurity Incident Reporting System** is a desktop application that demonstrates the integration of Java GUI development with MongoDB database operations. It enables users to efficiently report cybersecurity incidents, manage investigation records, generate statistical insights, and maintain a centralized repository of security-related events.

The project was developed to demonstrate practical implementation of **CRUD operations**, **database integration**, **GUI design**, and **data visualization** within a cybersecurity-focused application.

---

## Features

- Report new cybersecurity incidents.
- Store incident data in MongoDB Atlas.
- View all incidents in an interactive table.
- Search incidents using keywords.
- Filter incidents by status.
- Edit existing incident details.
- Update incident status.
- Delete incident records.
- Display incident statistics and trends.
- View severity and category distributions.
- Analyze financial impact of incidents.
- Display database and application information.
- Includes a dataset containing over **1,000 sample incident records**.

---

## Technologies Used

- Java
- Java Swing
- MongoDB Atlas
- MongoDB Compass
- MongoDB Java Driver
- Object-Oriented Programming (OOP)
- Visual Studio Code

---

## Database

**Database Name**

```text
cyber_incident_db
```

**Collection Name**

```text
incidents
```

Each incident contains information such as:

- Title
- Category
- Severity
- Priority
- Affected System
- Description
- Reporter Information
- Status
- Financial Impact
- Date and Time

---

## System Modules

### Dashboard

The dashboard serves as the central navigation hub and provides quick access to every module within the application.

---

### Incident Reporting

Users can submit new cybersecurity incidents by completing an incident report form. Submitted information is validated and stored in MongoDB.

---

### Incident Management

Allows users to:

- View all incidents
- Search records
- Edit incident information
- Update incident status
- Delete incidents
- Filter incidents

---

### Statistics & Trends

Displays analytical information including:

- Total incidents
- Severity distribution
- Category distribution
- Financial impact analysis
- Incident trends

---

### System Settings

Displays application and database information.

---

## Project Structure

```text
CybersecurityIncidentReportingSystem/
│
├── src/
│   ├── Dashboard.java
│   ├── IncidentForm.java
│   ├── ViewIncidents.java
│   ├── MongoDBConnection.java
│   ├── Statistics.java
│   ├── Settings.java
│   └── Main.java
│
├── dataset/
│   └── IncidentDatasetGenerator.java
│
└── README.md
```

---

## Application Workflow

1. Launch the application.
2. Access the dashboard.
3. Report a new cybersecurity incident.
4. Store incident data in MongoDB.
5. View all recorded incidents.
6. Search or filter incident records.
7. Edit incident information when necessary.
8. Update investigation status.
9. Delete resolved or unnecessary records.
10. View statistical reports and system analytics.

---

## Requirements

- Java JDK 17 or later
- MongoDB Atlas account
- MongoDB Compass (optional)
- Visual Studio Code or IntelliJ IDEA

---

## Installation

Clone the repository:

```bash
git clone https://github.com/areeeesha/Cybersecurity-Incident-Reporting-System.git
```

Navigate to the project folder:

```bash
cd Cybersecurity-Incident-Reporting-System
```

Configure your MongoDB connection inside:

```text
MongoDBConnection.java
```

Build and run the project.

---

## Sample Functionality

The application supports the following operations:

- Create Incident
- Read Incident
- Update Incident
- Delete Incident
- Search Records
- Filter Records
- Generate Statistics
- View Dashboard
- Database Connectivity

---

## Learning Outcomes

This project demonstrates practical experience with:

- Java Swing GUI Development
- MongoDB Integration
- CRUD Operations
- NoSQL Database Design
- Database Connectivity
- Event-Driven Programming
- Object-Oriented Programming
- Search and Filtering
- Data Visualization
- Desktop Application Development

---

## Future Improvements

- User authentication and role-based access
- Email notifications
- Incident attachments
- PDF report generation
- Dashboard charts using JavaFX
- Export incident data to CSV or Excel
- Advanced search filters
- REST API integration
- Audit logging
- Cloud deployment

---

## License

This project is intended for educational purposes and may be used for learning and academic reference.

---

## Author

**Areesha Tahir**

GitHub: https://github.com/areeeesha
