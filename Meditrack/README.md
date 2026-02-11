# MediTrack Clinic Management System

## Overview

MediTrack is a high-performance Clinic Management System designed to streamline patient appointments, doctor scheduling, and billing processes. The system follows a modular monolith architecture that mimics microservices, providing scalability and maintainability.

## Architecture

### Design Principles

1. **Modular Monolith**: Each domain (Patient, Doctor, Appointment) is self-contained with its own service and repository logic.
2. **Clean Architecture**: Separation of concerns with core infrastructure, modules, and API layers.
3. **Data Engineering Focus**: Strict schema validation and data cleansing using CSV files as a mini data warehouse.
4. **Advanced Patterns**: Strategy Pattern for billing, Observer Pattern for notifications, Factory Pattern for object creation.

### Project Structure

```
src/main/java/com/airtribe/meditrack/
├── core/                    # Shared logic and system design
│   ├── config/             # App configs and singleton patterns
│   ├── infrastructure/     # Data storage and messaging
│   │   ├── persistence/    # Generic DataStore<T>, CSV Engines
│   │   └── messaging/      # Simulated Event Bus (Observer Pattern)
│   └── common/             # Constants, Enums, Custom Exceptions
├── modules/                # The "Microservices"
│   ├── patient/            # Patient Domain (Logic, Entity, Service)
│   ├── doctor/             # Doctor Domain
│   └── scheduling/         # Appointment & Billing (Complex logic)
└── api/                    # Entry points (Console UI or Test Runner)
```

## Features

### Patient Management
- Create, update, delete, and search patients
- Validate patient information
- Sort and filter patients

### Doctor Management
- Create, update, delete, and search doctors
- Manage specialties and consultation fees
- Sort doctors by fee or name

### Appointment Management
- Schedule appointments
- Update appointment status
- Search appointments by patient, doctor, or status
- Generate bills with different billing strategies

### Billing System
- **InsuranceBillingStrategy**: Covers 50% of the consultation fee
- **CashBillingStrategy**: Applies a 10% discount
- Immutable BillSummary for data integrity

### Notifications
- Observer Pattern for appointment status changes
- ConsoleLogger for real-time updates

## Technology Stack

- Java 17+
- Maven (build and dependency management)
- CSV files for persistence
- Java Streams for data processing

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Installation

1. Clone the repository
2. Navigate to the project directory
3. Run `mvn compile` to compile the project
4. Run `mvn exec:java -Dexec.mainClass="com.airtribe.meditrack.api.TestRunner"` to run the test application

### Running the Test Application

The TestRunner demonstrates:
- Creating patients and doctors
- Scheduling appointments
- Updating appointment status
- Generating bills with different strategies
- Deep cloning appointments
- Handling exceptions

## Configuration

The application uses CSV files for persistence. The default data directory is `data/` and can be configured in `Constants.java`.

## Documentation

- **Design_Decisions.md**: Architectural manifesto and design principles
- **JVM_Report.md**: JVM internal architecture and performance report
- JavaDoc comments for all public methods

## Contributing

1. Create a feature branch from `develop`
2. Make your changes
3. Commit using conventional commits (feat:, fix:, refactor:, chore:)
4. Push to your branch
5. Create a Pull Request to merge into `develop`

## License

This project is licensed under the MIT License.
