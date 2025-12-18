# 🎵 Playlist Manager – Java MVC Project

A **console-based Playlist Management System** developed using **Java and MVC Architecture**, integrated with **MySQL database**.
This project allows users to create playlists, add songs, view playlists, remove songs, and delete playlists through a menu-driven interface.

---

## 📝 Project Description

The **Playlist Manager** is a Java-based application designed to demonstrate the **Model–View–Controller (MVC)** design pattern with real-time **database connectivity**.
Users can manage playlists and songs efficiently while maintaining a clear separation of concerns between application logic, user interface, and data access.

---

## 🏗️ Architecture Used

The project follows **MVC Architecture**:

* **Model** – Represents data objects (Playlist, Song)
* **View** – Handles user input/output (console UI)
* **Controller** – Controls application flow and logic
* **DAO (Data Access Object)** – Handles database operations using JDBC

---

## 🛠️ Technologies Used

* **Java (JDK 8+)**
* **JDBC**
* **MySQL Database**
* **MVC Design Pattern**
* **VS Code**
* **MySQL Connector/J**

---

## ✨ Features

* Create a new playlist
* Add songs to a playlist
* View songs in a playlist
* Remove a song from a playlist
* Delete an entire playlist
* Secure database configuration using external properties file

---

## 📂 Project Structure

```
PlayListManager-MVC/
│
├── src/
│   ├── model/
│   │   ├── playlist.java
│   │   └── song.java
│   │
│   ├── dao/
│   │   ├── dbConnect.java
│   │   ├── playlistdao.java
│   │   └── songdao.java
│   │
│   ├── view/
│   │   └── playlistView.java
│   │
│   ├── controller/
│   │   └── playlistController.java
│   │
│   └── main/
│       └── Main.java
│
├── lib/
│   └── mysql-connector-j-9.5.0.jar
│
├── db.properties
├── .gitignore
└── README.md
```

---

## 🗄️ Database Setup

### 1️⃣ Create Database

```sql
CREATE DATABASE playlist_db;
USE playlist_db;
```

### 2️⃣ Create Tables

```sql
CREATE TABLE playlists (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE songs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100),
    artist VARCHAR(100),
    duration INT,
    playlist_id INT,
    FOREIGN KEY (playlist_id) REFERENCES playlists(id) ON DELETE CASCADE
);
```

---

## 🔐 Database Configuration (IMPORTANT)

Database credentials are stored **securely** in an external file.

### `db.properties`

```
db.url=jdbc:mysql://localhost:3306/playlist_db
db.user=root
db.password=YOUR_PASSWORD
```

---

## ▶️ How to Run the Project

### 1️⃣ Compile

```bash
javac -cp "lib/mysql-connector-j-9.5.0.jar" -d bin src/**/*.java
```

### 2️⃣ Run

```bash
java -cp ".;bin;lib/mysql-connector-j-9.5.0.jar" main.Main
```

---

## 📸 Sample Output

```
=== Playlist Menu ===
1. Create Playlist
2. Add Song
3. Show Playlist
4. Remove Song
5. Delete Playlist
6. Exit
```

---

## 🎯 Learning Outcomes

* Understanding MVC Architecture in Java
* JDBC and MySQL integration
* DAO design pattern
* Secure handling of database credentials
* Console-based application development
ect is for **educational purposes only**.
