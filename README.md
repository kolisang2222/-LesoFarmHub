# 🌿 LesoFarm Hub

**Agricultural Supply Chain & Inventory Management System**

A full-stack Java Web Application built for Lesotho's agricultural sector.
LesoFarm Hub digitally transforms the agricultural supply chain by connecting
farmers, buyers, cooperative managers, delivery drivers and government officers
on one unified platform.

> Built as a portfolio project demonstrating enterprise Java development,
> MVC architecture, relational database design and full-stack engineering skills.

---

## 🚀 Live Demo

> Deploy locally following the setup instructions below.

**Demo Login Credentials** (password for all: `Admin@123`)

| Email | Role |
|-------|------|
| admin@lesofarm.ls | System Admin |
| thabo@lesofarm.ls | Farmer |
| palesa@lesofarm.ls | Buyer |

---

## 💡 Problem Statement

Farmers in Lesotho and across Africa face:

- Poor inventory tracking leading to product spoilage
- No direct market access to buyers
- Manual record keeping with no analytics
- Weak supply chain visibility from farm to buyer
- No forecasting or demand prediction tools

**LesoFarm Hub solves this** by providing a complete digital platform
for the entire agricultural supply chain.

---

## ✨ Features

### 🔐 Authentication & Security
- BCrypt password hashing — passwords never stored in plain text
- Session-based authentication with 30-minute timeout
- Role-based dashboard redirect on login
- AuthFilter protecting every URL from unauthorized access
- PreparedStatements throughout — SQL injection prevention

### 👥 Six Role-Based Dashboards

| Role | Key Functions |
|------|--------------|
| **Farmer** | Add products, manage inventory batches, view sales analytics |
| **Buyer** | Browse marketplace, place orders, track deliveries, print invoices |
| **Cooperative Manager** | Oversee all inventory, confirm orders, assign deliveries |
| **Delivery Personnel** | View assigned deliveries, update delivery status step by step |
| **Government Officer** | Read-only analytics, market activity, food security monitoring |
| **System Admin** | Full user management, platform-wide oversight |

### 📦 Inventory Management
- Batch-level tracking with batch numbers
- Expiry date tracking per batch
- Low stock alerts with configurable thresholds
- Automatic status updates: AVAILABLE → LOW → EXPIRED
- Warehouse assignment per batch
- Spoilage risk prediction (HIGH / MEDIUM / LOW)

### 🛒 Marketplace
- Farmers list products with price, category and unit
- Buyers browse with category, district and keyword filters
- Available stock shown per product in real time

### 📋 Orders & Delivery
- Multi-product order placement with live cart total
- Full order lifecycle: PENDING → CONFIRMED → PROCESSING → IN_TRANSIT → DELIVERED
- Delivery assignment to drivers with vehicle reference
- Driver status updates: ASSIGNED → PICKED_UP → IN_TRANSIT → DELIVERED
- Printable invoice for every order

### 🔔 Notifications
- Automatic notifications on low stock, order updates and delivery changes
- Unread badge count in navbar
- Mark all as read

### 📊 Analytics & Charts
- Revenue trend charts (Chart.js)
- Monthly sales data across all admin dashboards
- Low stock and expiry alerts for cooperative and government roles

### 🤖 AI Predictions (Rule-Based)
- **Spoilage Risk** — category-aware expiry threshold analysis
- **Price Trend** — moving average comparison (RISING / FALLING / STABLE)
- **Demand Forecast** — sales moving average with 10% buffer

---

## 🏗️ Architecture

The application follows a strict **MVC (Model-View-Controller)** pattern:

```
Browser
   ↓
AuthFilter (session guard on every request)
   ↓
Servlet — Controller (handles HTTP requests)
   ↓
Service Layer (business logic)
   ↓
DAO Layer (database access — PreparedStatements only)
   ↓
MySQL Database
   ↓
JSP + JSTL (View — no scriptlets)
```

---

## 🔧 Technology Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 21 |
| Backend | Jakarta Servlets |
| View | JSP + JSTL 3.x (no scriptlets) |
| Database | MySQL 8.x |
| Frontend | Bootstrap 5.3, Chart.js 4.4, Bootstrap Icons |
| Server | Apache Tomcat 10.1 |
| Build Tool | Apache Maven |
| Security | BCrypt (jbcrypt 0.4) |
| DB Access | JDBC with PreparedStatements |

---

## 📁 Project Structure

```
LesoFarmHub/
├── database/
│   └── lesofarm_schema.sql          ← Run this first
├── pom.xml                          ← Maven build file
└── src/main/
    ├── java/com/lesofarm/
    │   ├── controllers/             ← Servlets (HTTP handlers)
    │   │   ├── AuthServlet.java
    │   │   ├── DashboardServlet.java
    │   │   ├── InventoryServlet.java
    │   │   ├── MarketplaceServlet.java
    │   │   ├── OrderServlet.java
    │   │   ├── DeliveryServlet.java
    │   │   ├── NotificationServlet.java
    │   │   └── AdminServlet.java
    │   ├── models/                  ← Java Beans (POJOs)
    │   ├── dao/                     ← Database Access Objects
    │   ├── services/                ← Business logic layer
    │   ├── filters/                 ← AuthFilter
    │   └── utils/                   ← DBConnection, PasswordUtil, SessionUtil
    └── webapp/
        ├── WEB-INF/web.xml
        ├── views/                   ← JSP pages
        │   ├── auth/                ← login, register
        │   ├── common/              ← header, sidebar, footer
        │   ├── dashboards/          ← 6 role dashboards
        │   ├── inventory/           ← list, add, edit
        │   ├── marketplace/         ← browse, listings, add/edit product
        │   ├── orders/              ← list, detail, place, invoice, assign
        │   ├── delivery/            ← list, status update
        │   └── admin/               ← user management
        └── assets/
            ├── css/lesofarm.css     ← Custom SaaS stylesheet
            └── js/lesofarm.js       ← Chart.js helpers and UI logic
```

---

## 🗄️ Database Schema

11 tables with full referential integrity:

```
users            — All platform users with roles
roles            — FARMER, BUYER, COOPERATIVE_MANAGER, etc.
products         — Farmer product listings
inventory        — Batch-level stock tracking
warehouses       — Storage locations
orders           — Buyer orders
order_items      — Line items per order
deliveries       — Driver delivery assignments
price_history    — Historical price data for trend analysis
notifications    — User notification inbox
password_reset_tokens — Secure password reset
```

---

## ⚙️ Getting Started

### Prerequisites

- JDK 21 or higher
- Apache Tomcat 10.1
- MySQL 8.0
- Apache Maven 3.8+

### 1. Clone the repository

```bash
git clone https://github.com/kolisang2222/-LesoFarmHub.git
cd LesoFarmHub
```

### 2. Set up the database

Open MySQL Workbench or run via command line:

```bash
mysql -u root -p < database/lesofarm_schema.sql
```

This creates the `lesofarm_hub` database, all 11 tables, and 3 demo users.

### 3. Configure database connection

```bash
cp src/main/java/com/lesofarm/utils/DBConnection.template.java \
   src/main/java/com/lesofarm/utils/DBConnection.java
```

Open `DBConnection.java` and set your MySQL password:

```java
private static final String DB_PASS = "your_password_here";
```

### 4. Build the project

```bash
mvn clean package
```

### 5. Deploy to Tomcat

Copy `target/LesoFarmHub.war` to your Tomcat `webapps/` folder and start Tomcat.

### 6. Open the application

```
http://localhost:8080/LesoFarmHub/auth/login
```

---

## 📦 Maven Dependencies

```xml
<!-- Jakarta Servlet API (provided by Tomcat) -->
<dependency>
    <groupId>jakarta.servlet</groupId>
    <artifactId>jakarta.servlet-api</artifactId>
    <version>6.0.0</version>
    <scope>provided</scope>
</dependency>

<!-- JSTL 3.x -->
<dependency>
    <groupId>org.glassfish.web</groupId>
    <artifactId>jakarta.servlet.jsp.jstl</artifactId>
    <version>3.0.1</version>
</dependency>

<!-- MySQL Connector -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>8.3.0</version>
</dependency>

<!-- BCrypt -->
<dependency>
    <groupId>org.mindrot</groupId>
    <artifactId>jbcrypt</artifactId>
    <version>0.4</version>
</dependency>
```

---

## 🔐 Security Implementation

| Concern | Implementation |
|---------|---------------|
| Password storage | BCrypt with work factor 12 |
| SQL injection | PreparedStatements on all queries |
| Unauthorized access | AuthFilter on every request |
| Role enforcement | SessionUtil.requireRole() in every Servlet |
| Session hijacking | Session invalidated on logout |
| Cache control | No-cache headers on authenticated pages |

---

## 🌍 About the Project

This system was designed specifically for **Lesotho's agricultural sector**,
covering all 10 districts:

Maseru · Leribe · Berea · Mafeteng · Mohale's Hoek · Quthing ·
Qacha's Nek · Mokhotlong · Thaba-Tseka · Butha-Buthe

Currency displayed throughout: **Lesotho Loti (M)**

---

## 👨‍💻 Author

**Kolisang**

- GitHub: [@kolisang2222](https://github.com/kolisang2222)
- LinkedIn: [Add your LinkedIn URL here]

---

## 📄 License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

---

*LesoFarm Hub — Growing Lesotho Together 🌿*
