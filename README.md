# Es Emin Baharat - Price List CRUD

A minimalist, high-performance, and printer-friendly web application built with Spring Boot to manage products and generate real-time dual-column A4 PDF price lists.

<img width="1204" height="727" alt="image" src="https://github.com/user-attachments/assets/f8d1e6b5-abd4-4c3d-98a2-8962d3ccf375" />


---
## 🛠️ Tech Stack

* **Backend:** Java 17 / Spring Boot 3
* **Database ORM:** Spring Data JPA & Hibernate
* **Database Engine:** PostgreSQL
* **Template Engine:** Thymeleaf & HTML5 (Bootstrap 5)
* **PDF Generation:** OpenPDF
---

## 🚀 Features

* **Column-First Dual-Column Layout:** Products automatically flow vertically down the left column first before moving to the right to optimize A4 paper usage.
* **Creative Admin Mode:** Double-click any row to open a hidden modal for editing or deleting products without cluttering the main display table.
* **Real-Time Filter:** A server-side search bar to filter large product lists instantly with case-insensitive matching.
* **Printer-Friendly PDF Engine:** Generates high-contrast, black-and-white dual-column PDFs with embedded local Arial font for native Turkish character support.
* **Flexible Pricing:** Supports optional prices; missing values are cleanly rendered as a hyphen (`—`) instead of throwing exceptions.
* **Immutable Timestamps:** Automatically captures original product creation times and locks them securely against updates.
---

## ⚙️ Configuration & Installation

### 1. Database Setup
Create a target database inside your PostgreSQL instance:
```sql
CREATE DATABASE fiyat_listesi_db;

spring.datasource.url=jdbc:postgresql://localhost:5432/fiyat_listesi_db
spring.datasource.username=your_postgres_username
spring.datasource.password=your_postgres_password
spring.jpa.hibernate.ddl-auto=update

mvn clean package

java -jar target/fiyatListesi-0.0.1-SNAPSHOT.jar
