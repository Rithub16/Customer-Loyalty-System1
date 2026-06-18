# Customer Loyalty Points System - Setup Guide

## System Overview

The **Customer Loyalty Points System** is a Spring Boot backend application with an HTML5/CSS3/JavaScript frontend that allows you to:
- Register customers
- Add loyalty points from purchases
- Add bonus points
- Redeem points
- View customer summaries

## Architecture

- **Backend**: Spring Boot 3.1.5 (Java 17)
- **Database**: MySQL 8.0+
- **Frontend**: HTML5, CSS3, JavaScript
- **API Port**: 8081
- **Frontend Port**: 8000

## Prerequisites

1. **Java 17 or higher** - Required to run Spring Boot 3.1.5
2. **MySQL 8.0+** - Required for the database
3. **Python 3** - Required to serve the frontend (or use any HTTP server)
4. **Maven 3.6+** - For building the project

## Installation & Setup

### Step 1: Install MySQL

#### On Windows:
1. Download from: https://dev.mysql.com/downloads/mysql/
2. Run the installer and complete the installation
3. During setup, set password for `root` user to `root`
4. Make sure MySQL service is running

#### Verify MySQL Installation:
```bash
mysql --version
mysql -u root -proot -e "SELECT VERSION();"
```

### Step 2: Create the Database

Run the setup script:
```bash
setup.bat
```

Or manually create the database:
```bash
mysql -u root -proot
CREATE DATABASE loyalty_db;
EXIT;
```

### Step 3: Build the Project

```bash
mvn clean install -DskipTests
```

This will download all dependencies and build the jar file.

## Running the Application

### Terminal 1 - Start Backend (Port 8081)

```bash
cd C:\Users\Nipun\IdeaProjects\java
mvn spring-boot:run
```

Or using the jar file:
```bash
java -jar target/loyalty-points-system-1.0.0.jar
```

Wait for the message: `Started LoyaltyPointsSystemApplication in X seconds`

### Terminal 2 - Start Frontend (Port 8000)

```bash
cd C:\Users\Nipun\IdeaProjects\java\frontend
python -m http.server 8000
```

### Open in Browser

Navigate to: **http://localhost:8000**

You should see the Loyalty Points System UI with these sections:
- Register - Register new customers
- Add Points - Add loyalty points from spending
- Add Bonus - Add bonus points to customers
- Redeem - Redeem customer points
- View All - See all registered customers
- Summary - View customer summary with total points

## API Endpoints

### Base URL
```
http://localhost:8081/api/customers
```

### Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/` | Register a new customer |
| GET | `/` | Get all customers |
| GET | `/{id}` | Get customer by ID |
| GET | `/{id}/summary` | Get customer summary |
| POST | `/{id}/spend` | Add points from spending |
| POST | `/{id}/bonus` | Add bonus points |
| POST | `/{id}/redeem` | Redeem points |
| DELETE | `/{id}` | Delete a customer |

### Example Requests

**Register Customer:**
```json
POST /api/customers
{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "9876543210"
}
```

**Add Points from Spending:**
```json
POST /api/customers/1/spend
{
  "amount": 500
}
```

## Project Structure

```
java/
├── pom.xml                                 # Maven configuration
├── README.md                               # Project documentation
├── setup.bat                               # Database setup script
├── target/
│   └── loyalty-points-system-1.0.0.jar    # Built application
├── src/
│   └── main/
│       ├── java/com/loyalty/
│       │   ├── LoyaltyPointsSystemApplication.java
│       │   ├── controller/CustomerController.java
│       │   ├── service/CustomerService.java
│       │   ├── repository/CustomerRepository.java
│       │   ├── entity/Customer.java
│       │   └── exception/
│       │       ├── CustomerNotFoundException.java
│       │       └── DuplicateCustomerException.java
│       └── resources/
│           └── application.properties
└── frontend/
    ├── index.html
    ├── style.css
    └── script.js
```

## Troubleshooting

### MySQL Connection Error
**Error**: `Access denied for user 'root'@'localhost'`

**Solution**: 
1. Check if MySQL is running: `mysql -u root -proot`
2. If password is different, update `application.properties`
3. Create the database: `mysql -u root -proot -e "CREATE DATABASE loyalty_db;"`

### Port Already in Use
**Backend (8081)**:
```bash
# Find process using port 8081
netstat -ano | findstr :8081
# Kill process (replace PID with actual process ID)
taskkill /PID <PID> /F
```

**Frontend (8000)**:
Use a different port:
```bash
python -m http.server 8001
# Then open http://localhost:8001
```

### Application Won't Start
1. Check Java version: `java -version` (should be 17+)
2. Check Maven: `mvn -version`
3. Rebuild: `mvn clean install -DskipTests`

## Features Implemented

✅ **Customer Registration** - Register with name, email, and phone
✅ **Points System** - Earn 1 point per ₹1 spent
✅ **Bonus Points** - Manually add bonus points
✅ **Point Redemption** - Redeem earned points
✅ **Customer Management** - View all customers and individual summaries
✅ **Error Handling** - Comprehensive validation and error messages
✅ **REST API** - Full REST API for all operations
✅ **Responsive UI** - Beautiful, responsive web interface

## Technology Stack

| Component | Technology | Version |
|-----------|-----------|---------|
| Backend | Spring Boot | 3.1.5 |
| Database | MySQL | 8.0.33 |
| ORM | Hibernate JPA | 6.2.13 |
| Build Tool | Maven | 3.9.4 |
| Java Version | Java | 17 |
| Frontend | HTML5/CSS3/JS | Latest |

## Testing the Application

### Via Web UI (Recommended)
1. Go to http://localhost:8000
2. Register a customer
3. Add points from spending
4. Add bonus points
5. View all customers
6. Redeem points

### Via cURL/Postman

**Register a Customer:**
```bash
curl -X POST http://localhost:8081/api/customers \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Alice\",\"email\":\"alice@example.com\",\"phone\":\"1234567890\"}"
```

**Get All Customers:**
```bash
curl http://localhost:8081/api/customers
```

**Add Points from Spending:**
```bash
curl -X POST http://localhost:8081/api/customers/1/spend \
  -H "Content-Type: application/json" \
  -d "{\"amount\":1000}"
```

## Support

For issues or questions:
1. Check the troubleshooting section above
2. Verify MySQL is running
3. Check if ports 8081 and 8000 are available
4. Review application logs in the terminal

## Next Steps

- Customize styling in `frontend/style.css`
- Add authentication (Spring Security)
- Add database backup features
- Implement point expiry
- Add customer tiers/levels
- Deploy to cloud (AWS, Azure, Heroku)

---

**Setup Date**: June 17, 2026  
**Status**: Ready to Use ✅

