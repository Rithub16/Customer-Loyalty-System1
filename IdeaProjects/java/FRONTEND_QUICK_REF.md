# 📱 FRONTEND RUNTIME - Quick Reference

## ⚡ THE COMMAND

```bash
python -m http.server 8000
```

**That's it!** This one command runs the frontend server.

## 📍 Location
```
C:\Users\Nipun\IdeaProjects\java\frontend
```

## 📋 Full Steps

### **Step 1: Open Command Prompt**
```bash
Windows + R → type: cmd → press Enter
```

### **Step 2: Go to Frontend Folder**
```bash
cd C:\Users\Nipun\IdeaProjects\java\frontend
```

### **Step 3: Start Server**
```bash
python -m http.server 8000
```

### **Step 4: Open Browser**
```
http://localhost:8000
```

## 🎯 What It Does

| Action | Result |
|--------|--------|
| Command runs | Python HTTP server starts |
| Port 8000 | Frontend server listening |
| Serves files | index.html, style.css, script.js |
| Browser opens | Web page appears |
| Users interact | JavaScript makes API calls |
| Backend responds | Data displays on page |

## 🌐 URLs After Running

| URL | What It Is |
|-----|-----------|
| http://localhost:8000 | **Your Frontend** |
| http://localhost:8000/index.html | **Main page** |
| http://localhost:8081/api/customers | **Backend API** |

## 📁 Frontend Files (3 files)

```
index.html   → Web page structure (3.7 KB)
style.css    → Styling (2.4 KB)
script.js    → JavaScript code (5.8 KB)
```

## ✅ How It Works

```
Python Server on Port 8000
       ↓
Serves Frontend Files
       ↓
Browser Opens Page
       ↓
JavaScript Code Runs
       ↓
API Calls to Backend (Port 8081)
       ↓
Data Displayed on Page
```

## 🎊 Output You'll See

```
Serving HTTP on 0.0.0.0 port 8000 (http://0.0.0.0:8000/) ...
127.0.0.1 - - [18/Jun/2026 10:30:45] "GET / HTTP/1.1" 200 -
127.0.0.1 - - [18/Jun/2026 10:30:45] "GET /style.css HTTP/1.1" 200 -
127.0.0.1 - - [18/Jun/2026 10:30:45] "GET /script.js HTTP/1.1" 200 -
```

This means files are being served! ✅

## 🔌 Running Both (Backend + Frontend)

### **Terminal 1 - Backend**
```bash
cd C:\Users\Nipun\IdeaProjects\java
java -jar target/loyalty-points-system-1.0.0.jar
```

### **Terminal 2 - Frontend**
```bash
cd C:\Users\Nipun\IdeaProjects\java\frontend
python -m http.server 8000
```

### **Terminal 3 - Browser**
```
Open: http://localhost:8000
```

## 🛑 How to Stop

```bash
Press: Ctrl + C
```

Both backends and frontend will stop.

## ⚙️ Alternative Methods

### **Method 1: With Python 3**
```bash
python3 -m http.server 8000
```

### **Method 2: Different Port**
```bash
python -m http.server 3000
# Then open: http://localhost:3000
```

### **Method 3: Node.js (if installed)**
```bash
npx http-server -p 8000
```

## 📊 Frontend Architecture

```
Port 8000 (Frontend)
├─ index.html      ← HTML structure
├─ style.css       ← CSS styling
└─ script.js       ← JavaScript logic
                      ↓
                   Makes API calls
                      ↓
                   Port 8081 (Backend)
                      ↓
                   Returns data (JSON)
                      ↓
                   Page updates
```

## 🎯 What Happens

1. **Python starts** → Listens on port 8000
2. **Browser opens** → http://localhost:8000
3. **Server sends** → index.html file
4. **Browser loads** → HTML, CSS, JS
5. **Page appears** → Beautiful UI 🎨
6. **User clicks** → JavaScript runs
7. **API call** → Sent to backend
8. **Backend responds** → Data (JSON)
9. **Page updates** → Results shown

## ✨ Features

✅ No installation needed
✅ Works immediately
✅ Perfect for development
✅ Zero configuration
✅ Single command
✅ Lightweight
✅ Cross-platform

## 🎊 Status

```
Frontend Server: ✅ RUNNING
Port: 8000
Service: Python HTTP Server
Files: 3 (HTML, CSS, JS)
Backend: Connected via API calls
Status: FULLY OPERATIONAL
```

---

## 🚀 Remember

**To run frontend:**
```bash
cd C:\Users\Nipun\IdeaProjects\java\frontend
python -m http.server 8000
```

**Then open:**
```
http://localhost:8000
```

That's all! 🎉

