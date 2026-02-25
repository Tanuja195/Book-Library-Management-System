# 📚 Book Library Management System

A full-stack **web application** built with **Spring Boot** and **Hibernate (JPA)** that allows users to manage a library of books — add, view, search, edit, and delete book records through a clean web interface.

---

## 🚀 Features

- **Add a Book** — Register new books with name, author, and price details
- **View All Books** — Display a complete list of all books stored in the database
- **Search a Book** — Find a specific book by its ID
- **Edit a Book** — Update existing book records
- **Delete a Book** — Remove a book record from the library

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 4.0.1 |
| ORM | Hibernate / Spring Data JPA |
| Database | MySQL |
| Template Engine | Thymeleaf |
| Build Tool | Maven |

---

## 📁 Project Structure

```
SBBookLibrary_Hibernate/
│
├── src/
│   ├── main/
│   │   ├── java/com/example/student/
│   │   │   ├── SbBookLibraryHibernateApplication.java   # Main entry point
│   │   │   ├── Book.java                                 # Entity class
│   │   │   ├── BookRepository.java                       # JPA Repository
│   │   │   └── BookController.java                       # MVC Controller
│   │   │
│   │   └── resources/
│   │       ├── static/                                   # Static assets (CSS, JS)
│   │       ├── templates/                                # Thymeleaf HTML views
│   │       │   ├── register.html                         # Add new book form
│   │       │   ├── view.html                             # View all books
│   │       │   ├── search.html                           # Search book form
│   │       │   ├── searchResult.html                     # Search result page
│   │       │   ├── edit.html                             # Edit book form
│   │       │   └── success.html                          # Success message page
│   │       └── application.properties                    # DB & app configuration
│   │
│   └── test/java/                                        # Test classes
│
├── target/                                               # Maven build output
├── mvnw                                                  # Maven wrapper (Linux)
├── mvnw.cmd                                              # Maven wrapper (Windows)
├── HELP.md
└── pom.xml
```

---

## ⚙️ Setup & Run

### Prerequisites
- Java 17+
- MySQL Server running
- Maven installed

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/SBBookLibrary_Hibernate.git
   cd SBBookLibrary_Hibernate
   ```

2. **Configure the database** — Open `src/main/resources/application.properties` and update:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/your_db_name
   spring.datasource.username=your_mysql_username
   spring.datasource.password=your_mysql_password
   spring.jpa.hibernate.ddl-auto=update
   ```

3. **Run the application**
   ```
   mvn spring-boot:run
   ```

4. **Open in browser**
   ```
   http://localhost:8080/register
   ```

---

## 🔗 Application Routes

| URL | Method | Description |
|---|---|---|
| `/register` | GET | Open book registration form |
| `/register` | POST | Submit and save a new book |
| `/view` | GET | View all books |
| `/search` | GET | Open search page |
| `/search` | POST | Search book by ID |
| `/edit/{id}` | GET | Open edit form for a book |
| `/update` | POST | Save updated book details |
| `/delete/{id}` | GET | Delete a book by ID |

---

## 🗄️ Database Table — `book`

| Column | Type | Description |
|---|---|---|
| `id` | INT (Auto) | Primary Key |
| `name` | VARCHAR | Book title |
| `author` | VARCHAR | Author name |
| `price` | INT | Price of the book |

---
