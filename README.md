# Academy Management Project - Architecture Documentation

This project is a JavaFX application built with a modular architecture following the **MVC (Model-View-Controller)** pattern, augmented with a **DAO (Data Access Object)** layer for persistence.

## 🏗 Architectural Overview

The application is structured into clearly defined layers to ensure separation of concerns and maintainability.

```mermaid
graph TD
    subgraph "View Layer (FXML & CSS)"
        V[FXML Files]
        S[style.css]
    end

    subgraph "Controller Layer"
        C[Controllers]
    end

    subgraph "Logic & Data Layer"
        DAO[DAO Implementation]
        I[CRUD Interface]
        M[Models / POJOs]
    end

    subgraph "Infrastructure"
        DB[(PostgreSQL)]
        Util[DBConnection Singleton]
    end

    V -- "UI Events" --> C
    C -- "Update UI" --> V
    C -- "Use" --> DAO
    DAO -- "Implement" --> I
    DAO -- "Map to" --> M
    DAO -- "Query" --> DB
    Util -- "Manage" --> DB
```

---

## 📁 Project Structure & File Roles

### 1. View Layer (`src/main/resources/.../view`)
- **FXML Files**: Define the UI structure. Each view (e.g., `FiliereView.fxml`) is bound to a specific controller.
- **`style.css`**: Centralized styling for the entire application.

### 2. Controller Layer (`src/main/java/.../controller`)
- **`MainController`**: Acts as the layout manager. It controls the `BorderPane` in `MainView.fxml` and dynamically swaps the center content when navigation buttons are clicked.
- **Feature Controllers**: (e.g., `EleveController`, `CoursController`) Handle UI logic, input validation, and bridge the gap between the View and the DAO.

### 3. Model Layer (`src/main/java/.../model`)
- **POJOs**: Represent the data entities (e.g., `Eleve`, `Cours`). These are passed across all layers.

### 4. Data Access Layer (`src/main/java/.../dao`)
- **`CRUD<T, ID>`**: A generic interface defining standard operations (Save, FindById, FindAll, Update, Delete).
- **DAO Implementations**: (e.g., `EleveDAO`) Contain the raw JDBC code to interact with PostgreSQL. They map SQL ResultSets into Model objects.

### 5. Utility Layer (`src/main/java/.../util`)
- **`DBConnection`**: Implements the **Singleton pattern** to ensure the application maintains a single, robust connection to the database.

---

## 🔄 Core Interactions

### View Initialization Flow
1. **Launch**: `MainApp` starts the JavaFX toolkit.
2. **Layout Loading**: `MainController` loads `MainView.fxml`.
3. **Internal Navigation**: When a user clicks a menu button, `MainController` calls `FXMLLoader` to load a sub-view (e.g., `FiliereView.fxml`) into the `center` region of the layout.

### Data Flow (Create/Update)
1. **User Action**: User clicks "Ajouter" in the View.
2. **Controller Entry**: The `@FXML` method in the Controller is triggered.
3. **Transformation**: The Controller extracts data from form fields and creates a **Model** object.
4. **DAO Call**: The Controller passes the Model to the **DAO**'s `save()` or `update()` method.
5. **Persistence**: The DAO executes SQL via `DBConnection` and the database is updated.
6. **UI Refresh**: The Controller re-fetches the list from the DAO and updates the `TableView`.

---

## 🛡 Modular System (`module-info.java`)
The project utilizes Java Modules (JPMS):
- **Requires**: Specifies dependencies like `javafx.controls`, `javafx.fxml`, and `java.sql`.
- **Opens**: Grants reflection access to `javafx.fxml` (for controllers) and `javafx.base` (to allow `TableView` to read Model properties via reflection).

---

## 🛠 Tech Stack
- **UI**: JavaFX 21
- **Database**: PostgreSQL 16+
- **Build System**: Maven
- **Driver**: JDBC (PostgreSQL Driver)
