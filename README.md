# 📂 Advanced File Organizer (Java)

A robust, command-line Java application designed to automate file classification and directory cleanups. Built from scratch using modern **Object-Oriented Programming (OOP)** principles and Java's modern NIO.2 architecture.

---

## 🚀 Features

* **Automated Categorization:** Detects file extensions and maps them to clean sub-folders (e.g., `.pdf` to `Documents/`, `.png` to `Images/`).
* **Robust File I/O:** Uses `java.nio.file.Files` to execute safe, atomic file moves across directories.
* **Interactive CLI:** Prompts the user dynamically for the target directory path.
* **Error Handling:** Built-in safeguards to catch and log `IOException` issues without crashing the application.

---

## 🛠️ Tech Stack

* **Language:** Java (JDK 17+)
* **API:** Java NIO.2 (`java.nio.file`)
* **Concepts:** OOP Encapsulation, Switch Expressions, Exception Handling

---

## 📂 Project Structure

```text
FileOrganizer-Java/
├── src/
│   ├── Main.java         # Application entry point & interactive user CLI
│   ├── FileSorter.java   # Core sorting logic and directory creation
│   └── FileModel.java    # Object representation and metadata parsing of a file
├── .gitignore            # Automatically filters out IDE settings and .class files
└── README.md             # Project documentation