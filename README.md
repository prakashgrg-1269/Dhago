# Dhago — Clothing Store Management System

A full-stack clothing store web application built with Java (Servlets & JSP) following the MVC architecture. Developed as a group coursework project for the **CS5054NP Advanced Programming Technologies** module.

Dhago lets customers browse and order clothing products, while admins manage the entire store — products, categories, orders, customers, and sales analytics.

---

## Features

### Customer
- Register and log in (passwords secured with BCrypt hashing)
- Browse products by category
- View product details
- Add items to cart and update quantities
- Checkout and place orders
- View order history and bills
- Manage personal profile

### Admin
- Dashboard with sales statistics and analytics
- Add, edit, and manage products
- Manage product categories
- View and manage all customer orders
- View registered customers
- Upload product images

### System
- Role-based access control using an `AuthenticationFilter`
- Session and cookie management
- Server-side input validation
- 404 error handling

---

## Tech Stack

| Layer | Technology |
|-------|------------|
| Language | Java 17 |
| Web | Jakarta Servlets, JSP, JSTL |
| Architecture | MVC (Model–View–Controller) |
| Database | MySQL |
| Build Tool | Maven |
| Server | Apache Tomcat |
| Security | jBCrypt (password hashing) |
| Frontend | JSP + custom CSS (Flexbox), no external frameworks |

---

## Project Structure

```
Dhago/
├── pom.xml                  # Maven configuration & dependencies
├── sql/
│   └── dhago.sql            # Database schema + sample data
└── src/main/
    ├── java/com/clothingstore/
    │   ├── model/           # User, Product, Category, Order, OrderItem, CartItem
    │   ├── dao/             # Data access objects + interfaces
    │   ├── controller/
    │   │   ├── servlets/    # Request handlers (login, cart, orders, admin, etc.)
    │   │   └── filters/     # AuthenticationFilter
    │   └── utilities/       # DBConfig, PasswordUtil, SessionUtil, CookieUtil, ValidationUtil
    └── webapp/
        ├── *.jsp            # View pages
        ├── css/             # Stylesheets
        ├── resources/images/
        └── WEB-INF/web.xml
```

The database is normalized to **3NF** with 5 core tables: `users`, `categories`, `products`, `orders`, and `order_items`.

---

## Setup & Installation

### Prerequisites
- JDK 17
- Apache Tomcat 10+ (Jakarta EE 9+)
- MySQL Server
- Maven
- NetBeans (or any IDE with Maven support)

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/prakashgrg-1269/Dhago.git
   ```

2. **Set up the database**
   - Start MySQL (e.g. via XAMPP)
   - Create the database and import the schema:
     ```sql
     CREATE DATABASE dhago;
     ```
     Then import `sql/dhago.sql` (using phpMyAdmin or the MySQL CLI):
     ```bash
     mysql -u root dhago < sql/dhago.sql
     ```

3. **Configure the database connection**

   Open `src/main/java/com/clothingstore/utilities/DBConfig.java` and update the credentials if needed:
   ```java
   private static final String DB_NAME = "dhago";
   private static final String USER = "root";
   private static final String PASSWORD = "";  // set your MySQL password
   ```

4. **Build and run**
   - Open the project in NetBeans as a Maven project
   - Build with Maven (`mvn clean package`)
   - Deploy to Apache Tomcat
   - Visit: `http://localhost:8080/Dhago`

---

## Database Schema

The schema (`sql/dhago.sql`) contains 5 tables:

- **users** — account details, role (admin/customer), hashed password
- **categories** — product categories
- **products** — product info, price, stock, category reference, image
- **orders** — order records linked to users
- **order_items** — line items linking orders and products

---

## Notes

This was a learning project built to practice Java web development concepts: the MVC pattern, DAO design, servlet filters, session handling, and secure authentication. The frontend uses plain CSS (Flexbox) rather than a framework, by design, to focus on the fundamentals.

---

## Author

**Prakash Gurung** — BIT Student, Informatics College Pokhara
Developed as part of a group coursework project.
