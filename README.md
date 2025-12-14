## FitPlanHub

FitPlanHub is a full‑stack fitness subscription platform built with **Spring MVC, JSP, and MySQL**.  
It allows trainers to create and manage fitness plans, and users to explore, subscribe, and follow trainers.

## Features
- **User Authentication**: Login via password or OTP.
- **Trainer Dashboard**: Create, update, and delete fitness plans.
- **Plan Management**: Preview vs full access depending on subscription.
- **Personalized Feed**: Shows plans from followed trainers and purchased subscriptions.
- **Trainer Profiles**: Follow/unfollow trainers and view their plans.
- **Secure Passwords**: BCrypt hashing for user credentials.
- **Responsive Frontend**: JSP views styled with CSS/Bootstrap and interactive JS (`main.js`).

---

## ⚙️ Tech Stack
- **Backend**: Java 11+, Spring MVC, Spring JDBC
- **Frontend**: JSP, JSTL, Bootstrap, custom CSS/JS
- **Database**: MySQL
- **Build Tool**: Maven
- **Server**: Apache Tomcat 9/10

---

### 1. Prerequisites
- JDK 11+
- Apache Maven
- Apache Tomcat 9/10
- MySQL server

### 2. Database Setup
```sql
CREATE DATABASE fitplanhub;
USE fitplanhub;
-- Run db.sql schema here
