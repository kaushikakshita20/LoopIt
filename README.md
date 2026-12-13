# ♻️ Loop It
### OWN LESS. SHARE MORE.

**Loop It** is a console-based Java application designed to promote sustainable and responsible resource sharing. It connects people who want to lend unused resources with those who need them, encouraging reuse, reducing waste, earn money and building a collaborative sharing community.

Instead of purchasing items that may only be needed temporarily, users can borrow resources from others and earn money by lending their own.

---

## 🎯 Project Objectives

- Promote a culture of sharing and reuse.
- Reduce unnecessary purchases and resource wastage.
- Provide a platform for lending and borrowing resources.
- Enable lenders to earn through shared resources.
- Manage borrowing requests efficiently using Java concurrency.
- Maintain reliable records of users, resources, and bookings.

## ✨ Features

### 👤 Member Features
- **Browse Resources:** Explore all available resources.
- **Search Resources:** Find resources based on specific requirements.
- **Lend Resources:** Upload resources and make them available for borrowing.
- **Borrow Resources:** Request resources from other members.
- **Return Resources:** Complete borrowing transactions.
- **Borrowing History:** Track previous and current bookings.
- **Sort Resources:** Organize resources for easier browsing.
- **Earnings Report:** View earnings generated through lending activities.
- - **Free or Paid Lending:** Members can choose to lend their resources for free or set a rental price and earn money whenever someone borrows their items.

### 🛡️ Admin Features
- Manage registered users.
- Monitor listed resources.
- Oversee borrowing and booking activities.
- Maintain platform records and operations.

### ⚙️ Advanced Java Concepts
- **Object-Oriented Programming:** Encapsulation, inheritance, abstraction, and polymorphism.
- **Collections Framework:** ArrayList, LinkedHashMap, HashSet, and other collection utilities.
- **JDBC:** Database connectivity and CRUD operations.
- **Multithreading:** Concurrent processing of booking requests.
- **Synchronization:** Protect shared resources from race conditions.
- **Producer-Consumer Pattern:** Process booking requests using a shared queue.
- **Waitlist Management:** Handle requests when resources are unavailable.
- **Comparable:** Support resource sorting.
- **Exception Handling:** Handle runtime and database errors.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java (JDK 26) | Core application development |
| MySQL | Relational database management |
| JDBC | Database connectivity and CRUD operations |
| Apache Maven | Dependency management and build automation |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control and collaboration |

### Maven Configuration

Loop It uses **Apache Maven** to manage project dependencies, maintain the build configuration, and simplify compilation.

- `pom.xml` – Defines project configuration and dependencies.
- Maven handles dependency management and project builds.
- MySQL Connector/J is used for MySQL connectivity.
- dotenv-java is used to load database configuration from environment variables.

## 🚀 Getting Started

### Prerequisites

Make sure you have installed:

- Java JDK 26 or compatible version.
- Apache Maven.
- MySQL Server.
- IntelliJ IDEA (recommended).

### 1. Clone the Repository

```bash
git clone https://github.com/kaushikakshita20/LoopIt.git
```

### 2. Navigate to the Project Directory

```bash
cd LoopIt
```

### 3. Configure the Database

Create the MySQL database:

```sql
CREATE DATABASE loopit;
```

Configure your `.env` file using the following format:

```env
DB_URL=jdbc:mysql://localhost:3306/loopit
DB_USERNAME=root
DB_PASSWORD=your_password
```

### 4. Build the Project Using Maven

```bash
mvn clean install
```

### 5. Compile the Project

```bash
mvn clean compile
```

### 6. Run the Application

Open the project in IntelliJ IDEA and run `Main.java`.

**Note:** Ensure that MySQL Server is running and the database configuration is correct before starting the application.