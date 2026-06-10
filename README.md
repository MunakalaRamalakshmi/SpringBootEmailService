# 📧 Spring Boot Email Service

A RESTful backend application built using Spring Boot that enables sending emails through SMTP integration using JavaMailSender. This project demonstrates backend development concepts such as REST APIs, layered architecture, externalized configuration, and secure credential management.

---

## 🚀 Features

* Send simple text emails
* SMTP integration using Gmail
* REST API endpoint for email delivery
* Layered architecture (Controller → Service → Model)
* Environment variable support for credentials
* Maven-based project structure

---

## 🛠️ Technologies Used

* Java
* Spring Boot
* Spring Web
* Spring Mail (JavaMailSender)
* Maven
* SMTP (Gmail)

---

## 📁 Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.lucky.demo.emailproject
│   │       ├── controller
│   │       │   └── MailController.java
│   │       ├── model
│   │       │   └── EmailDetails.java
│   │       ├── service
│   │       │   ├── EmailService.java
│   │       │   └── EmailServiceImpl.java
│   │       └── Application.java
│   └── resources
│       └── application.yml
└── test
```

---

## ⚙️ Configuration

Configure SMTP settings in `application.yml`.

yaml
spring:
  mail:
    host: smtp.gmail.com
    port: 587
    username: ${MAIL_USERNAME}
    password: ${MAIL_PASSWORD}

    properties:
      mail:
        smtp:
          auth: true
          starttls:
            enable: true

---

## 🔐 Environment Variables

### Windows PowerShell

```powershell
$env:MAIL_USERNAME="your_email@gmail.com"
$env:MAIL_PASSWORD="your_app_password"
```

### Windows Command Prompt

```cmd
set MAIL_USERNAME=your_email@gmail.com
set MAIL_PASSWORD=your_app_password
```

---

## 📡 REST API

### Send Email

**POST** `/mail/send`

### Request Body

```json
{
  "recipient": "receiver@gmail.com",
  "subject": "Spring Boot Email Service",
  "messageBody": "Email sent successfully from Spring Boot."
}
```

### Success Response

text
Mail Sent Successfully


---

## 🔄 Application Flow

text
Client
   │
   ▼
MailController
   │
   ▼
EmailService
   │
   ▼
JavaMailSender
   │
   ▼
SMTP Server (Gmail)
   │
   ▼
Recipient Inbox


---

## ▶️ Running the Application

1. Clone the repository

```bash
git clone <repository-url>
```

2. Navigate to project directory

```bash
cd springboot-email-service
```

3. Configure environment variables

```bash
MAIL_USERNAME
MAIL_PASSWORD
```

4. Start the application

```bash
mvn spring-boot:run
```

5. Test API using Postman

---

## 📸 Screenshots

Add screenshots after testing:

### Postman Request

* Endpoint URL
* Request Body
* Response

### Email Received

* Inbox showing delivered email

### Application Console

* Spring Boot startup logs
* Email sent confirmation

---

## 🔮 Future Enhancements

* HTML Email Support
* Email Attachments
* Thymeleaf Email Templates
* Async Email Sending
* Exception Handling & Logging
* Email Delivery Tracking
* Docker Containerization
* Notification Microservice Architecture

---

## 👨‍💻 Author

Lakshmi Munakala

Java Backend Developer

---
