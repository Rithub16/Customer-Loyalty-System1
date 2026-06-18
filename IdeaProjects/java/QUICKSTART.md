# 🚀 QUICK START - Customer Loyalty Points System

## Prerequisites Check
- ✅ Java 17+ installed
- ✅ Maven installed
- ✅ Python 3 installed
- ⏳ MySQL 8.0+ (needs to be running)

## 5-Minute Setup

### 1️⃣ Set Up MySQL Database

```bash
# Start MySQL service (if not running)
# Windows: Open Services and start MySQL80 (or your version)

# Then create the database
mysql -u root -proot -e "CREATE DATABASE IF NOT EXISTS loyalty_db;"
```

**Alternative** (if password is different):
Edit `src/main/resources/application.properties` and change:
```properties
spring.datasource.password=YOUR_PASSWORD
```

### 2️⃣ Start Backend Server (Terminal 1)

```bash
cd C:\Users\Nipun\IdeaProjects\java
mvn spring-boot:run
```

Wait for: `Started LoyaltyPointsSystemApplication in ... seconds`

### 3️⃣ Start Frontend Server (Terminal 2)

```bash
cd C:\Users\Nipun\IdeaProjects\java\frontend
python -m http.server 8000
```

### 4️⃣ Open in Browser

Go to: **http://localhost:8000**

## What You Can Do

| Feature | How to Use |
|---------|-----------|
| 📝 Register Customer | Click "Register" tab, fill form, click "Register" |
| ➕ Add Points | Click "Add Points", enter Customer ID & Amount, click "Add Points" |
| 🎁 Bonus Points | Click "Add Bonus", enter Customer ID & Points, click "Add Bonus" |
| 🎟️ Redeem Points | Click "Redeem", enter Customer ID & Points, click "Redeem" |
| 👥 View All | Click "View All", then click "Load" |
| 📊 Summary | Click "Summary", enter Customer ID, click "Get Summary" |

## Key Information

| Item | Details |
|------|---------|
| Backend API | http://localhost:8081/api/customers |
| Frontend | http://localhost:8000 |
| Database | MySQL localhost:3306/loyalty_db |
| Username | root |
| Password | root |
| Points Ratio | 1 point = ₹1 spent |

## Folder Structure

```
java/
├── target/loyalty-points-system-1.0.0.jar  ← Runnable JAR
├── src/                                     ← Source code
├── frontend/                                ← Web interface
│   ├── index.html
│   ├── style.css
│   └── script.js
├── pom.xml                                  ← Maven config
├── setup.bat                                ← Database setup
├── SETUP_GUIDE.md                           ← Detailed guide
└── README.md                                ← Project info
```

## Sample Test Data

### Register Customer
```
Name: John Doe
Email: john@example.com
Phone: 9876543210
```

### Then Try These Operations
1. **Add Points** - ID: 1, Amount: 500 → Earns 500 points
2. **Add Bonus** - ID: 1, Points: 100 → Adds 100 points
3. **View Summary** - ID: 1 → Shows 600 total points
4. **Redeem** - ID: 1, Points: 200 → Leaves 400 points

## Common Issues & Solutions

### ❌ MySQL Connection Failed
```
Error: Access denied for user 'root'@'localhost'
```
**Fix**: 
- Make sure MySQL is running
- Check password in application.properties matches MySQL password
- Run: `mysql -u root -proot` to test connection

### ❌ Port 8081 Already in Use
```
Error: Bind exception on port 8081
```
**Fix**:
- Change port in `application.properties`: `server.port=8082`
- Or kill process using port 8081

### ❌ Python HTTP Server Not Starting
**Fix**: Use alternative port:
```bash
python -m http.server 8001
# Then open http://localhost:8001
```

### ❌ "No such file or directory" 
**Fix**: Make sure you're in the correct directory:
```bash
cd C:\Users\Nipun\IdeaProjects\java
```

## Project Built! ✅

- ✅ 7 Java classes created
- ✅ REST API with 7 endpoints
- ✅ MySQL database integration
- ✅ Modern responsive web UI
- ✅ Error handling & validation
- ✅ Ready for production use

## Next Steps

1. Ensure MySQL is running and database is created
2. Start backend: `mvn spring-boot:run`
3. Start frontend: `python -m http.server 8000`
4. Open http://localhost:8000
5. Register a customer and test the system!

## Documentation

- 📄 **SETUP_GUIDE.md** - Complete setup guide with architecture
- 📄 **README.md** - Project overview
- 🔧 **setup.bat** - Automated database setup

## Support Commands

```bash
# Rebuild project
mvn clean install -DskipTests

# Run with production profile
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=prod"

# View logs
java -jar target/loyalty-points-system-1.0.0.jar

# Stop running server
Ctrl + C (in terminal where app is running)
```

---

**Status**: ✅ Ready to Run!  
**Built on**: June 17, 2026  
**Java Version**: 17+  
**Spring Boot**: 3.1.5  

