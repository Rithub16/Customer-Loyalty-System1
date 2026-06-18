# Customer Loyalty Points System

Professional entry-level Spring Boot application demonstrating MVC architecture.

## Quick Start

```bash
# 1. Create database
mysql -u root -p
CREATE DATABASE loyalty_db;
exit;

# 2. Build
mvn clean install

# 3. Run backend (Terminal 1)
mvn spring-boot:run

# 4. Run frontend (Terminal 2, in frontend folder)
python -m http.server 8000

# 5. Open browser
http://localhost:8000
```

## Technology Stack
- Java 17
- Spring Boot 3.1.5
- MySQL 8.0
- HTML5/CSS3/JavaScript

## Features
✅ Register customers  
✅ Calculate points (1 point per ₹1)  
✅ Add bonus points  
✅ Redeem points  
✅ View customers  
✅ Get summaries  

## API Base URL
http://localhost:8081/api/customers

