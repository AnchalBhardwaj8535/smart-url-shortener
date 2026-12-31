# Smart URL Shortener

A full-stack URL Shortener application built using Java, Spring Boot, MySQL, HTML, CSS, and JavaScript.

## Overview

Smart URL Shortener allows users to convert long URLs into short, shareable links. It also provides custom aliases, click tracking, URL history, and dashboard statistics.

## Application Preview

### Homepage

![Smart URL Shortener Homepage](screenshots/homepage.png)

### Dashboard

![Smart URL Shortener Dashboard](screenshots/dashboard.png)git add README.md screenshots/dashboard.png

### URL History

![Smart URL Shortener URL History](screenshots/history.png)

## Features

- Generate unique short URLs.
- Create custom URL aliases.
- Redirect short URLs to original URLs.
- Track the number of clicks.
- View previously created URLs.
- Dashboard with URL statistics.
- Validate URLs and custom aliases.
- Responsive and user-friendly interface.

## Technologies Used

**Backend**
- Java
- Spring Boot
- Spring Data JPA
- Hibernate

**Database**
- MySQL

**Frontend**
- HTML5
- CSS3
- JavaScript

**Tools**
- Maven
- Git and GitHub
- VS Code

## Project Structure

```text
smarturl/
├── src/
│   ├── main/
│   │   ├── java/com/smarturl/smarturl/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── SmarturlApplication.java
│   │   └── resources/
│   │       └── static/
│   │           ├── index.html
│   │           ├── style.css
│   │           └── script.js
├── pom.xml
└── README.md
```

## Setup and Installation

1. Clone the repository:

```bash
git clone https://github.com/AnchalBhardwaj8535/smart-url-shortener.git
```

2. Open the project folder.

3. Create a MySQL database:

```sql
CREATE DATABASE smarturl_db;
```

4. Configure your database credentials using environment variables:

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/smarturl_db"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
```

5. Run the Spring Boot application:

```powershell
.\mvnw.cmd spring-boot:run
```

6. Open your browser:

```text
http://localhost:8080
```

## Future Improvements

- User authentication and authorization.
- QR code generation for shortened URLs.
- URL expiration functionality.
- Advanced analytics dashboard.

## Author

**Anchal Bhardwaj**

GitHub: [AnchalBhardwaj8535](https://github.com/AnchalBhardwaj8535)
