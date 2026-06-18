# 🚀 START HERE - 3 SIMPLE STEPS

## ✅ Your Project is Built and Ready!

The Customer Loyalty Points System has been successfully created and compiled!

**Build Status**: ✅ SUCCESS  
**JAR File Size**: 46.13 MB  
**Status**: READY TO RUN

---

## 📋 PREREQUISITES - Do This First!

Before running the application, you MUST have these installed:

1. **Java 17 or Higher**
   ```bash
   java -version
   ```
   If not installed, download from: https://www.oracle.com/java/technologies/downloads/

2. **Python 3**
   ```bash
   python --version
   ```
   If not installed, download from: https://www.python.org/downloads/

3. **MySQL 8.0 or Higher** ⚠️ IMPORTANT
   ```bash
   mysql --version
   ```
   If not installed, download from: https://dev.mysql.com/downloads/mysql/

4. **Maven** (optional - already built, but needed for rebuilding)
   ```bash
   mvn --version
   ```

---

## 🗄️ DATABASE SETUP (Do This FIRST!)

### Step 1: Start MySQL Service
**Windows**: 
- Open "Services" application
- Find "MySQL80" (or MySQL version you installed)
- Make sure it's running (status = "Running")

### Step 2: Create Database
Open Command Prompt or PowerShell and run:

```bash
mysql -u root -proot -e "CREATE DATABASE IF NOT EXISTS loyalty_db;"
```

**If you get an error**:
- Your MySQL password might be different than "root"
- Edit file: `src/main/resources/application.properties`
- Change this line: `spring.datasource.password=YOUR_PASSWORD`
- Rebuild: `mvn clean package -DskipTests`

---

## 🎮 RUNNING THE APPLICATION

### STEP 1: Start Backend Server
**Open Command Prompt/PowerShell (Terminal 1)**

```bash
cd C:\Users\Nipun\IdeaProjects\java
mvn spring-boot:run
```

**Wait for this message** (it means server started successfully):
```
Started LoyaltyPointsSystemApplication in 8.234 seconds
```

### STEP 2: Start Frontend Server
**Open NEW Command Prompt/PowerShell (Terminal 2)**

```bash
cd C:\Users\Nipun\IdeaProjects\java\frontend
python -m http.server 8000
```

**You should see**:
```
Serving HTTP on 0.0.0.0 port 8000 (http://0.0.0.0:8000/)
```

### STEP 3: Open in Web Browser
Go to: **http://localhost:8000**

You should see the beautiful Loyalty Points System interface! 🎉

---

## 🎯 QUICK TEST

1. **Register a Customer**
   - Click "Register" tab
   - Fill in: Name, Email, Phone
   - Click "Register"
   - You'll get a Customer ID (usually 1)

2. **Add Points**
   - Click "Add Points" tab
   - Enter: Customer ID = 1, Amount = 500
   - Click "Add Points"
   - You'll see "Points added!"

3. **View Summary**
   - Click "Summary" tab
   - Enter: Customer ID = 1
   - Click "Get Summary"
   - See your 500 points displayed!

---

## 📍 IMPORTANT URLs

| Service | URL | Status |
|---------|-----|--------|
| Frontend | http://localhost:8000 | Open in browser |
| Backend API | http://localhost:8081 | API calls only |
| Database | localhost:3306 | Internal only |

---

## ⚠️ TROUBLESHOOTING

### Problem: "Access denied for user 'root'@'localhost'"
**Cause**: MySQL not running or wrong password
**Fix**:
```bash
# Check if MySQL is running
mysql -u root -proot

# If it fails, start MySQL service or change password in application.properties
```

### Problem: "Port 8081 already in use"
**Cause**: Something else is using that port
**Fix**: Edit `src/main/resources/application.properties`:
```
server.port=8082
```

### Problem: "python: command not found"
**Cause**: Python not installed or not in PATH
**Fix**: Install Python from https://www.python.org/downloads/

### Problem: Application won't start
**Fix**:
1. Check Java version: `java -version` (must be 17+)
2. Create database: `mysql -u root -proot -e "CREATE DATABASE loyalty_db;"`
3. Rebuild: `mvn clean install -DskipTests`

---

## 📁 PROJECT STRUCTURE

```
C:\Users\Nipun\IdeaProjects\java\
├── 📖 START_HERE.md                      ← You are here!
├── 📖 QUICKSTART.md                      ← Quick guide (5 min)
├── 📖 SETUP_GUIDE.md                     ← Detailed setup
├── 📖 PROJECT_SUMMARY.md                 ← Full info
├── 📖 README.md                          ← Overview
├── 🔧 setup.bat                          ← Database setup
├── 📦 pom.xml                            ← Maven config
├── 🎯 target/loyalty-points-system-1.0.0.jar  ← App (ready to run)
├── 📁 src/main/java/com/loyalty/        ← Source code (7 classes)
├── 📁 src/main/resources/               ← Configuration
└── 📁 frontend/                          ← Web UI
    ├── index.html
    ├── style.css
    └── script.js
```

---

## 🔄 TYPICAL WORKFLOW

1. **Register a customer**
   ```
   Name: John Doe
   Email: john@test.com
   Phone: 9876543210
   → Gets ID: 1
   ```

2. **Customer makes purchase of ₹500**
   ```
   Use "Add Points" tab
   Customer ID: 1
   Amount: 500
   → Earns 500 points
   ```

3. **Give customer bonus**
   ```
   Use "Add Bonus" tab
   Customer ID: 1
   Bonus Points: 100
   → Total: 600 points
   ```

4. **Customer redeems 200 points**
   ```
   Use "Redeem" tab
   Customer ID: 1
   Points to Redeem: 200
   → Remaining: 400 points
   ```

5. **Check customer status**
   ```
   Use "Summary" tab
   Customer ID: 1
   → See 400 points balance
   ```

---

## 📊 WHAT WAS BUILT

✅ **Backend**: Spring Boot REST API (7 endpoints)  
✅ **Frontend**: Modern responsive web interface  
✅ **Database**: MySQL with automatic table creation  
✅ **Features**: Register, add points, bonus, redeem, view summary  
✅ **Error Handling**: Validation and error messages  
✅ **Documentation**: 4 comprehensive guides  

---

## 🎓 NEXT STEPS (AFTER TESTING)

- [x] Build project ✅
- [x] Create database ⚠️ STILL NEEDED
- [x] Start backend ⚠️ STILL NEEDED
- [x] Start frontend ⚠️ STILL NEEDED
- [ ] Test features
- [ ] Customize colors/styling (optional)
- [ ] Deploy to cloud (optional)

---

## ✨ FEATURES AVAILABLE

| Feature | Tab | How to Use |
|---------|-----|-----------|
| Register | Register | Enter name, email, phone, click Register |
| Add Points | Add Points | Enter ID & amount, click Add Points |
| Bonus | Add Bonus | Enter ID & bonus points, click Add Bonus |
| Redeem | Redeem | Enter ID & points, click Redeem |
| View All | View All | Click Load to see all customers |
| Summary | Summary | Enter ID, click Get Summary |

---

## 🆘 STILL STUCK?

1. Read **SETUP_GUIDE.md** for detailed troubleshooting
2. Check **PROJECT_SUMMARY.md** for architecture details
3. Make sure all prerequisites are installed
4. Verify MySQL database is created
5. Check if ports 8000 and 8081 are available

---

## 📞 COMMON COMMANDS

```bash
# Rebuild project (if you made changes)
mvn clean package -DskipTests

# Run backend
mvn spring-boot:run

# Start frontend
python -m http.server 8000

# Create database
mysql -u root -proot -e "CREATE DATABASE loyalty_db;"

# Test database connection
mysql -u root -proot -e "SELECT 1;"
```

---

## ✅ READY?

Follow these 3 steps:

1. **Start MySQL** (if not running)
2. **Run**: `mvn spring-boot:run`
3. **Open**: http://localhost:8000

Then run Terminal 2 to start frontend:
```bash
cd frontend
python -m http.server 8000
```

That's it! Your application will be running! 🎉

---

## 📝 NOTES

- Keep both terminal windows open (backend & frontend)
- Don't close the terminals - that will stop the services
- To stop: Press `Ctrl+C` in each terminal
- Frontend files auto-reload if you edit them
- Backend requires restart if you change Java code

---

**Status**: ✅ Ready to Run!  
**Date**: June 17, 2026  
**Java**: 17+  
**Spring Boot**: 3.1.5  
**MySQL**: 8.0+  

🚀 Let's go!

