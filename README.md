# DepartmentHibernate

A simple, beginner-friendly Maven-based Java project demonstrating how to persist data to **MySQL** using **Hibernate ORM** (traditional `Configuration` and `SessionFactory`) and **Jakarta Persistence** annotations.

## Features

- Traditional Hibernate `Configuration`, `SessionFactory`, `Session`, and `Transaction` workflow (no Spring Boot, Lombok, or Spring Data JPA)
- Jakarta Persistence entity mapping (`@Entity`, `@Table`, `@Id`, `@GeneratedValue(strategy = GenerationType.IDENTITY)`, `@Column`)
- Automatic table creation/update via `hibernate.hbm2ddl.auto = update`
- Auto-increment primary key (`DepID`) managed by MySQL
- Formatted SQL logging in the console (`hibernate.show_sql` & `hibernate.format_sql`)
- Console input using `Scanner`
- Exception handling with transaction rollback and proper resource cleanup

## Tech Stack

- **Java:** 17
- **Build Tool:** Maven
- **ORM:** Hibernate Core `7.4.15.Final`
- **Database:** MySQL (`mysql-connector-j` `9.5.0`)

## Project Structure

```text
Hibernate-Java-Project/
├── .gitignore
├── README.md
└── DepartmentHibernate/
    ├── pom.xml
    └── src/
        └── main/
            ├── java/
            │   └── com/Kodnest/DepartmentHibernate/
            │       ├── App.java
            │       └── Department.java
            └── resources/
                └── hibernate.cfg.xml
```

## Entity Overview (`Department`)

| Field | Java Type | Column | Notes |
| --- | --- | --- | --- |
| `DepID` | `int` | `DepID` | Primary key, auto-increment (`IDENTITY`) |
| `Depname` | `String` | `Depname` | Department name |
| `Deplocation` | `String` | `Deplocation` | Department location |
| `NumOfEmployees` | `int` | `NumOfEmployees` | Total employees |
| `NumOfBranches` | `int` | `NumOfBranches` | Total branches |

`Department.java` includes:
- Default constructor
- Parameterized constructor without `DepID`
- Parameterized constructor with `DepID`
- Getters and setters
- `toString()`, `equals()`, and `hashCode()`

## Prerequisites

- JDK 17 or higher (tested with JDK 21 targeting release 17)
- Apache Maven
- MySQL Server running on `localhost:3306`

## Setup & Configuration

1. **Clone the repository**
   ```bash
   git clone https://github.com/Sreedhar-1305/Hibernate-Java-Project.git
   cd Hibernate-Java-Project/DepartmentHibernate
   ```

2. **Create the MySQL database**
   ```sql
   CREATE DATABASE IF NOT EXISTS Kodhibernate;
   ```
   > You do **not** need to create the `Department` table manually — Hibernate creates it automatically when the app runs.

3. **Update database credentials**

   Open `src/main/resources/hibernate.cfg.xml` and replace `YOUR_MYSQL_PASSWORD` with your local MySQL password:
   ```xml
   <property name="hibernate.connection.url">jdbc:mysql://localhost:3306/Kodhibernate</property>
   <property name="hibernate.connection.username">root</property>
   <property name="hibernate.connection.password">YOUR_MYSQL_PASSWORD</property>
   ```
   > **Security tip:** Avoid committing your real MySQL password to GitHub.

## Build & Run

Compile the project with Maven:

```bash
mvn compile
```

Run `com.Kodnest.DepartmentHibernate.App` from your IDE (IntelliJ IDEA, Eclipse, or VS Code) or via Maven:

```bash
mvn exec:java -Dexec.mainClass="com.Kodnest.DepartmentHibernate.App"
```

## Hibernate Workflow (`App.java`)

1. Load configuration from `hibernate.cfg.xml`
2. Build `SessionFactory`
3. Open a `Session`
4. Begin a `Transaction`
5. Create a `Department` object from console input (without `DepID`)
6. Persist the object with `session.persist(department)`
7. Commit the transaction
8. Roll back if an exception occurs
9. Close `Session`, `SessionFactory`, and `Scanner` in the `finally` block
10. Print `"Department saved successfully!"`

## Example Console Input & Output

```text
Enter Department Name:
Information Technology

Enter Department Location:
Bangalore

Enter Number of Employees:
150

Enter Number of Branches:
5

Department saved successfully!
```
