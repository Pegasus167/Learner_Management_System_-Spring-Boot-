MediTrack: JVM Internal Architecture & Performance Report

1. Introduction
MediTrack is a high-performance Clinic Management System designed to run on the Java Virtual Machine (JVM). This report details how the code is managed by the JVM, from class loading to execution and memory management.

2. The JVM Architecture
The JVM acts as an abstraction layer between the MediTrack source code and the underlying Operating System, enabling the "Write Once, Run Anywhere" (WORA) capability.

A. Class Loader Subsystem
When Main.java or TestRunner.java is executed, the Class Loader performs three critical functions:

Loading: Finding and importing the binary data for classes (e.g., Doctor.class, Patient.class).

Linking: Verifying bytecode, preparing static fields (like those in Constants.java), and resolving symbolic references.

Initialization: Executing static blocks, such as those used in our IdGenerator or DataStore to initialize global counters.

B. Runtime Data Areas
The JVM allocates memory for MediTrack across several areas:

Heap Area: This is where all objects reside. When MediTrack creates a new Appointment or Bill, it is stored here. It is shared across all threads.

Stack Area: Every thread in the system (e.g., the main thread or background TimerTask threads) has its own stack. It stores local variables and partial results.

Method Area: Stores class-level data, including the code for methods and static variables.

PC Registers: Contains the address of the JVM instruction currently being executed.

3. Execution Engine: Performance Optimization
MediTrack utilizes a hybrid execution model:

Interpreter: Reads bytecode and executes instructions one by one. This allows the application to start quickly.

JIT (Just-In-Time) Compiler: Monitors "hot spots" in our code—methods that are called frequently, such as Validator.validate() or CSVUtil.parse(). The JIT compiles these frequently used sections directly into native machine code to significantly boost execution speed.

4. Garbage Collection (GC)
To prevent memory leaks, the JVM automatically manages the lifecycle of MediTrack objects. Once a BillSummary or a temporary Search result is no longer referenced in the code, the Garbage Collector reclaims that heap memory. We utilize try-with-resources in our CSVUtil to ensure that file handles are closed immediately, assisting the GC in efficient resource management.

5. Design Considerations for MediTrack

Immutability: By making BillSummary immutable, we reduce overhead on the JVM's synchronization needs, making the object inherently thread-safe.

Generics: Our DataStore<T> uses type erasure at runtime, ensuring that the JVM doesn't incur the performance penalty of creating unique classes for every data type.
