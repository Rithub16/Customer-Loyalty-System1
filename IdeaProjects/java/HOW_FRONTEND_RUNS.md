# 📱 How Frontend Was Run - Complete Guide

## 🎯 Frontend Setup Process

### **What is the Frontend?**
The frontend is a **static web application** consisting of:
- `index.html` - Web page structure
- `style.css` - Styling and design
- `script.js` - JavaScript for interactivity & API calls

### **Frontend Files Location**
```
C:\Users\Nipun\IdeaProjects\java\frontend\
├── index.html    (3.7 KB) - Main web page
├── script.js     (5.8 KB) - API interactions
└── style.css     (2.4 KB) - Styling
```

## 🚀 How I Ran the Frontend

### **Method Used: Python HTTP Server**

**Command I Executed:**
```bash
cd C:\Users\Nipun\IdeaProjects\java\frontend
python -m http.server 8000
```

### **Step-by-Step Breakdown**

#### **Step 1: Navigate to Frontend Folder**
```bash
cd C:\Users\Nipun\IdeaProjects\java\frontend
```
This changes the directory to where all frontend files are located.

#### **Step 2: Start Python HTTP Server**
```bash
python -m http.server 8000
```

**What this does:**
- Starts a built-in Python web server
- Listens on **port 8000**
- Serves files from current directory
- No installation needed (Python comes with this module)

**What you should see:**
```
Serving HTTP on 0.0.0.0 port 8000 (http://0.0.0.0:8000/) ...
```

### **Port 8000 Explained**
- **Port 8000**: Frontend server (web interface)
- **Port 8081**: Backend server (REST API)
- Think of ports as different "doors" on the computer

## 🌐 How the Frontend Works

```
┌─────────────────────────────────────────────────┐
│         Your Web Browser                        │
│    (Chrome, Firefox, Edge, Safari, etc.)       │
└────────────────────┬────────────────────────────┘
                     │
                     │ http://localhost:8000
                     │ (You open this URL)
                     ▼
┌─────────────────────────────────────────────────┐
│    Python HTTP Server on Port 8000              │
│  (Serves HTML, CSS, JavaScript files)          │
└────────────┬───────────────────────────┬────────┘
             │                           │
      ┌──────▼──────┐            ┌───────▼──────┐
      │ index.html  │            │  style.css   │
      │ (webpage)   │            │ (styling)    │
      └─────────────┘            └──────────────┘
                      │
                      │ script.js
                      │ (JavaScript)
                      │
                      ▼
              Makes API Calls to
              Backend on Port 8081
              (http://localhost:8081)
```

## 📋 Process Flow

### **When You Open Browser to http://localhost:8000:**

1. **Browser sends request** to Python server on port 8000
2. **Python server** finds `index.html` in frontend folder
3. **Browser loads** HTML structure
4. **Browser loads** CSS styling (style.css)
5. **Browser loads** JavaScript (script.js)
6. **JavaScript code runs** and waits for user interaction
7. **User enters data** and clicks button
8. **JavaScript makes API call** to backend on port 8081
9. **Backend processes** the request
10. **Response comes back** and displayed on page

## 🔄 Frontend & Backend Communication

```
User Interface (Port 8000)
         │
         │ JavaScript makes HTTP request
         │
         ▼
Backend API (Port 8081)
         │
         │ Processes request
         │ Queries H2 Database
         │
         ▼
Returns JSON Response
         │
         │ JavaScript parses response
         │
         ▼
Updates Web Page Display
```

## 📝 Frontend Files Explained

### **1. index.html**
```html
<!-- Contains 6 tabs/sections -->
<div id="register">     <!-- Register customer -->
<div id="addSpend">     <!-- Add spending points -->
<div id="addBonus">     <!-- Add bonus points -->
<div id="redeem">       <!-- Redeem points -->
<div id="view">         <!-- View all customers -->
<div id="summary">      <!-- Get customer summary -->
```

### **2. style.css**
```css
/* Styling for the web interface */
- Color scheme (purple/blue gradient)
- Responsive design (works on mobile/desktop)
- Button styling
- Form input styling
- Tab navigation styling
```

### **3. script.js**
```javascript
// Contains functions like:
- registerCustomer()      // Makes POST request to /api/customers
- addSpend()             // Makes POST request to /api/customers/{id}/spend
- addBonus()             // Makes POST request to /api/customers/{id}/bonus
- redeemPoints()         // Makes POST request to /api/customers/{id}/redeem
- viewAllCustomers()     // Makes GET request to /api/customers
- getCustomerSummary()   // Makes GET request to /api/customers/{id}/summary
```

## 🖥️ Actual Process I Used

### **Terminal 1 - Backend**
```bash
# Started Spring Boot application
cd C:\Users\Nipun\IdeaProjects\java
java -jar target/loyalty-points-system-1.0.0.jar

# Result: Backend running on http://localhost:8081 ✅
```

### **Terminal 2 - Frontend**
```bash
# Navigated to frontend folder
cd C:\Users\Nipun\IdeaProjects\java\frontend

# Started Python HTTP server
python -m http.server 8000

# Result: Frontend running on http://localhost:8000 ✅
```

### **Terminal 3 - (Optional) H2 Console**
```bash
# H2 database console available at
http://localhost:8081/h2-console
```

## ✅ Frontend Running Status

**Current Status**: ✅ RUNNING

Python processes detected:
```
ProcessName: python
Handles: 128
CPU: Running
```

## 🌐 How to Access

1. **Open Web Browser** (Chrome, Firefox, Edge, Safari)
2. **Go to**: `http://localhost:8000`
3. **You will see**: The beautiful Loyalty Points System UI

### **What You See**
```
Header: 🎁 Customer Loyalty Points System
Tabs: [Register] [Add Points] [Add Bonus] [Redeem] [View All] [Summary]
Forms: Input fields, buttons, message displays
```

## 🔗 URLs Explained

| URL | What It Is | Who Uses It |
|-----|-----------|-----------|
| `http://localhost:8000` | **Frontend** (Your Web Interface) | Users/Browsers |
| `http://localhost:8000/index.html` | **Main page** (same as above) | Browsers |
| `http://localhost:8081/api/customers` | **Backend API** | JavaScript (script.js) |
| `http://localhost:8081/h2-console` | **Database Console** | Developers |

## 📊 Data Flow Example

### **When User Clicks "Register":**

```
1. User fills form:
   - Name: John
   - Email: john@test.com
   - Phone: 1234567890

2. User clicks "Register" button

3. JavaScript code runs:
   ```javascript
   fetch('http://localhost:8081/api/customers', {
     method: 'POST',
     body: JSON.stringify({name, email, phone})
   })
   ```

4. Request sent to Backend API

5. Backend:
   - Validates data
   - Creates customer in H2 database
   - Returns customer with ID

6. JavaScript displays:
   "✅ Customer registered! ID: 1"
```

## 🛠️ Why Python HTTP Server?

| Option | Pros | Cons |
|--------|------|------|
| **Python HTTP Server** | ✅ Built-in, No install | ❌ For dev only |
| **Node.js/npm** | ✅ Professional | ❌ Needs installation |
| **Apache/Nginx** | ✅ Production grade | ❌ Complex setup |

**I used Python** because:
- ✅ Already installed on most computers
- ✅ Single command to start
- ✅ Perfect for development
- ✅ Zero configuration needed

## 🚀 Alternative Ways to Run Frontend

### **Option 1: Python (What I Used)**
```bash
python -m http.server 8000
```

### **Option 2: Python 3 Specific**
```bash
python3 -m http.server 8000
```

### **Option 3: Node.js (if installed)**
```bash
npx http-server
```

### **Option 4: Node.js npm (if installed)**
```bash
npm install -g http-server
http-server
```

### **Option 5: Live Server VS Code Extension**
- Install "Live Server" extension in VS Code
- Right-click index.html
- Select "Open with Live Server"

## 📋 Frontend Checklist

- ✅ **index.html** exists (3.7 KB)
- ✅ **style.css** exists (2.4 KB)
- ✅ **script.js** exists (5.8 KB)
- ✅ **Python HTTP Server** running on port 8000
- ✅ **Backend API** running on port 8081
- ✅ **H2 Database** embedded in backend
- ✅ **Communication** working between frontend & backend

## 🎯 Summary

**Frontend was run using:**
```bash
cd C:\Users\Nipun\IdeaProjects\java\frontend
python -m http.server 8000
```

**This:**
- Started a simple web server
- Served HTML, CSS, JavaScript files
- Made frontend accessible at http://localhost:8000
- JavaScript code in script.js makes API calls to backend on port 8081
- Data flows from frontend (UI) → backend (API) → database (H2)

**Result**: Full-stack application running! 🚀

---

**Status**: ✅ Frontend Running on Port 8000  
**Method**: Python HTTP Server  
**Backend**: Running on Port 8081  
**Database**: H2 Embedded  
**Date**: June 18, 2026

