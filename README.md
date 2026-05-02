# EcommerceApp

Java J2EE online electronic shopping application built as a Maven WAR project for Eclipse EE and Tomcat.

## Features

- Customer registration, login, logout
- Product listing and details
- Session-based shopping cart
- Checkout with order persistence
- Admin dashboard for adding and deleting products
- Admin customer management view
- SQLite database created and seeded automatically on first run

## Technology

- Java Servlets and JSP
- HTML, CSS, Bootstrap, JavaScript
- SQLite with JDBC
- Maven
- Apache Tomcat 8+

## Default Accounts

- Admin: `admin@shop.com` / `admin123`

Customers can register from the application UI.

## Run In Eclipse

1. Import as `Existing Maven Project`.
2. Make sure Tomcat 8+ is configured in Eclipse.
3. Run the project on the Tomcat server.
4. Open `http://localhost:8080/EcommerceApp/`.

## Build

```bash
mvn clean package
```

The deployable WAR is generated at `target/EcommerceApp.war`.
