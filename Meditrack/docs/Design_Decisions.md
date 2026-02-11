Design Decisions: MediTrack High-Scale Architecture

1. Architectural Style: Modular Monolith
Instead of a simple package structure, we utilize Domain-Driven Design (DDD) principles to simulate microservices. Each domain (Patient, Doctor, Appointment) is self-contained with its own service and repository logic.

2. Data Engineering: The "CSV-as-a-Lake" Approach
We treat our persistence layer as a mini-Data Warehouse.

Schema Enforcement: CSVUtil implements strict type-checking and data cleansing during the ingestion of files.

Generic Data Access: The DataStore<T> class uses Java Generics to provide a unified interface for CRUD operations, mimicking a Repository Pattern used in Spring Boot.

Atomic IDs: IdGenerator uses AtomicInteger to ensure thread-safe ID generation, simulating a distributed sequence generator.

3. System Design Patterns
To demonstrate seniority, we avoided hard-coding logic in favor of extensible patterns:

Strategy Pattern: Used for billing (e.g., FlatFeeStrategy, InsuranceStrategy) via the Payable interface.

Observer Pattern: The AppointmentService notifies an Observer (like a console logger) when status changes, simulating an Event-Driven architecture.

Immutability: BillSummary is designed as a Value Object (final fields, no setters) to ensure data integrity during concurrent read operations.

4. Concurrency & Performance
We utilize the Execution Engine concepts discussed in the JVM Report:

Streams & Lambdas: Used for all search and analytics tasks to optimize for multicore processing potential.

Cloneable Interfaces: Implemented for Patient and Appointment to demonstrate deep-copying, ensuring that historical "snapshots" of data are preserved during mutations.
