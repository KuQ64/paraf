# Paraf

**Paraf** is a Java-based desktop application for creating, organizing, and editing documents. It provides a simple interface for managing files and folders in a hierarchical structure, editing document content, and tracking application activities.

## Features

- **Document Management** – Create and manage different types of documents.
- **Folder Organization** – Organize documents into folders using a hierarchical tree structure.
- **Document Editing** – Open and edit documents in separate editor tabs.
- **Code Documents** – Create specialized documents intended for writing code.
- **History Panel** – Track important actions and changes performed within the application.
- **Dynamic Project Tree** – Automatically update the project tree when folders or documents are added, removed, or renamed.

## Technologies

- **Java** – Main programming language.
- **Java Swing** – Graphical user interface.
- **IntelliJ IDEA** – Development environment.
- **Git & GitHub** – Version control and collaborative development.

## Architecture

The application follows the **Model-View-Controller (MVC)** architectural pattern, separating the application's data and business logic from its graphical interface and user interactions.

The main parts of the application include:

- **Model** – Represents folders, documents, and their relationships.
- **View** – Provides the graphical interface, including the project tree, editor tabs, and history panel.
- **Controller** – Handles user actions and coordinates interactions between the model and the view.

## Design Patterns

Several design patterns are used to improve the application's structure, maintainability, and extensibility:

- **Singleton** – Ensures a single instance of important application components.
- **Observer** – Keeps the graphical interface synchronized with changes in the model.
- **Composite** – Represents folders and documents through a common abstraction, allowing them to be organized hierarchically.
- **Factory Method** – Encapsulates document creation and allows different document types to be instantiated through a common procedure.
- **Decorator** – Allows additional behavior to be added to documents without modifying their original implementations.

## Getting Started

1. Clone the repository:

   ```bash
   git clone <repository-url>
   ```

2. Open the project in IntelliJ IDEA.

3. Make sure a compatible Java Development Kit (JDK) is configured.

4. Locate and run the `AppCore` class to start the application.

## Project Goal

The main goal of Paraf is to provide a modular and extensible document management application while demonstrating the practical use of object-oriented programming principles, software architecture, and design patterns.
