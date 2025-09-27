# Adapter Pattern Assignment

This project demonstrates the **Adapter Pattern** in Java using a PostgreSQL database.  
The `PostgresUserAdapter` class adapts the `ResultSet` from PostgreSQL into a list of `User` objects without modifying existing code.

## ⚙️ Setup Instructions

### 1. Clone the repository
```bash
git clone https://github.com/YourUsername/YourRepoName.git
```

### 2. Create database and insert sample data
```sql
CREATE DATABASE users;

\c users

CREATE TABLE users (
    name VARCHAR(100),
    age INT
);

INSERT INTO users (name, age) VALUES
('Alice', 22),
('Bob', 25),
('Charlie', 30);
```

### 3. Configure credentials
Edit `src/database/PostgresDB.java` and replace with your own PostgreSQL username and password:
```java
private final static String USER = "username-to-change";
private final static String PASSWORD = "password-to-change";
```
⚠️ Do not commit real credentials to GitHub.

### 4. Run the project
Execute `Main.java` to fetch and display users from the database.

## 📂 Project Structure
```
src/
 ├── adapter/
 │   ├── IUserDataProvider.java
 │   └── PostgresUserAdapter.java
 ├── dao/
 │   └── PostgresUserDAO.java
 ├── data/
 │   └── User.java
 ├── database/
 │   └── PostgresDB.java
 └── Main.java
```
