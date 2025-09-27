# Video Game Database - Full Stack Application

A secure video game database application with Spring Boot backend, Java CLI frontend, and MongoDB Atlas database.

## 🚀 Complete Setup Guide (First Time)

### Prerequisites
- **Java 17** (required for both frontend and backend)
- **Maven 3.6+** (build tool)
- **Python 3.8+** (for data generation)
- **MongoDB Atlas account** (cloud database)

## 📋 Step-by-Step Setup Process

### Step 1: Install Prerequisites

#### Install Java 17 & Maven (Ubuntu/Debian)
```bash
sudo apt update
sudo apt install openjdk-17-jdk maven python3 python3-venv
```

#### Verify Installation
```bash
java -version    # Should show Java 17
mvn -version     # Should show Maven 3.6+
python3 --version # Should show Python 3.8+
```

### Step 2: MongoDB Atlas Setup (First Time)

#### 2.1: Create MongoDB Atlas Account
1. Go to [MongoDB Atlas](https://www.mongodb.com/atlas)
2. Create a **free account**
3. Create a new **cluster** (select free tier M0)
4. Choose a **cloud provider** and **region** (any will work)
5. Wait for cluster to be created (2-3 minutes)

#### 2.2: Configure Database Access
1. Go to **Database Access** → **Add New Database User**
   - **Authentication Method**: Password
   - **Username**: `your_username` (e.g., `xl3536_db_user`)
   - **Password**: Generate a secure password (save it!)
   - **Database User Privileges**: **Read and write to any database**
   - Click **Add User**

#### 2.3: Configure Network Access
1. Go to **Network Access** → **Add IP Address**
   - **For testing**: `0.0.0.0/0` (allows access from anywhere)
   - **For production**: Add your specific IP address
   - Click **Confirm**

#### 2.4: Get Connection String
1. Go to **Database** → **Connect** → **Connect your application**
2. Select **Driver**: Java, **Version**: 4.3 or later
3. Copy the connection string:
   ```
   mongodb+srv://username:password@cluster0.xxxxx.mongodb.net/?retryWrites=true&w=majority
   ```
4. **Replace `<password>` with your actual password**

### Step 3: Configure Application

#### 3.1: Update Backend Configuration
Edit `backend/src/main/resources/application.properties`:

```properties
# Replace with YOUR MongoDB Atlas connection string
spring.data.mongodb.uri=mongodb+srv://your_username:your_password@cluster0.xxxxx.mongodb.net/game_db?retryWrites=true&w=majority
spring.data.mongodb.database=game_db

# Other settings (keep these as-is)
app.jwtSecret=FkFHBNjlSGeeNBhKb3jxtkiG6zBN5xlmOC6/aq1UOIv0Y7WEnSEC2wwCV3GNn9tI7lhr8j954muHUpnWMffquQ==
app.jwtExpirationInMs=86400000
spring.data.mongodb.auto-index-creation=true
spring.data.mongodb.ssl.enabled=true
server.port=8080
spring.main.allow-bean-definition-overriding=true
spring.main.allow-circular-references=true
```

### Step 4: Populate Database with Sample Data

#### 4.1: Setup Python Environment
```bash
cd database
python3 -m venv venv
source venv/bin/activate
pip install faker pymongo cryptography python-dotenv certifi
```

#### 4.2: Generate and Upload Sample Data
```bash
# Set environment variables and run data generation
ENCRYPTION_KEY=V8ACU_XVui0O6_ZP6gs2smzJSFBMiVXhpmEaYf11tK8= \
MONGO_URI=mongodb+srv://your_username:your_password@cluster0.xxxxx.mongodb.net/game_db?retryWrites=true\&w=majority \
python3 fields_secure_data_generation.py --upload-data-to-mongo --drop-database
```

**✅ This will create:**
- 50 Users with encrypted PII
- 30 Video Games
- 10 Platforms (Steam, PlayStation, etc.)
- 15 Genres (Action, RPG, etc.)
- 40 Contributors (developers/publishers)
- Various relationships (collections, ratings, play sessions)

### Step 5: Start the Full Stack Application

#### 5.1: Terminal 1 - Start Backend
```bash
# Navigate to backend directory
cd backend

# Set Java environment
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export PATH=$JAVA_HOME/bin:$PATH

# Build and run the backend
mvn clean install -DskipTests
mvn spring-boot:run
```

**✅ Backend will start on:** `http://localhost:8080`

**Look for these success messages:**
```
✅ Indexes created for all collections.
Started VideoGameDatabaseApplication in X.XXX seconds
Tomcat started on port 8080 (http)
```

#### 5.2: Terminal 2 - Test Backend API
```bash
# Test if backend is working
curl http://localhost:8080/api/platforms
curl http://localhost:8080/api/genres
```

#### 5.3: Frontend - Web Interface

**⚠️ Important:** The existing Java CLI frontend is designed for a different architecture (PostgreSQL via SSH to `starbug.cs.rit.edu`), not for your Spring Boot REST API.

##### ✅ Web Frontend (Working Solution)

**Method 1: Use the Easy Startup Script (Recommended)**
```bash
cd /home/xxl/Desktop/rit/2025\ Fall/data\ security/Assignment/group1_secure-main
./start-fullstack.sh
```

This script will:
- ✅ Start/check the backend
- ✅ Start a web server on port 3000
- ✅ Open the frontend automatically
- ✅ Handle CORS issues

**Method 2: Manual Setup**
```bash
# Terminal 1: Start Python web server (to avoid CORS issues)
cd /home/xxl/Desktop/rit/2025\ Fall/data\ security/Assignment/group1_secure-main
python3 -m http.server 3000 &

# Terminal 2: Open frontend through web server
firefox http://localhost:3000/test-frontend.html
```

**✅ Your Working Frontend:** `http://localhost:3000/test-frontend.html`
- Beautiful, responsive web interface
- Real-time backend API testing
- All endpoints working with live data
- Green "Backend Connected Successfully!" status
- Interactive buttons for all data types

## 🎉 Success! Your Full Stack is Working

Once everything is running, you should see:

### ✅ Backend Status
```
✅ Indexes created for all collections.
Started VideoGameDatabaseApplication in X.XXX seconds
Tomcat started on port 8080 (http)
```

### ✅ Frontend Status
- **Green banner**: "✅ Backend Connected Successfully!"
- **Working data**: Click buttons to see platforms, genres, games, etc.
- **Live API calls**: Real-time communication with your backend

### ✅ What You've Built
- **Secure Backend**: Spring Boot with JWT authentication
- **Cloud Database**: MongoDB Atlas with encrypted user data
- **Modern Frontend**: Responsive web interface
- **Full CRUD Operations**: Create, Read, Update, Delete via REST API
- **Security Features**: Field-level encryption, password hashing, CORS handling

##### Option B: Java CLI Frontend (Requires RIT Access)
```bash
# Navigate to frontend directory
cd frontend

# Update login.txt with your RIT credentials
echo "your_rit_username" > login.txt
echo "your_rit_password" >> login.txt

# Set Java environment  
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export PATH=$JAVA_HOME/bin:$PATH

# Build and run the frontend
mvn clean install
mvn exec:java -Dexec.mainClass="com.javacli.App"
```

##### Option C: Direct API Testing
```bash
# Test endpoints directly with curl
curl http://localhost:8080/api/platforms
curl http://localhost:8080/api/genres
curl http://localhost:8080/api/videogames
```

## 🧪 Testing Your Backend API

### Available Endpoints

#### Platforms
```bash
# Get all platforms
curl http://localhost:8080/api/platforms

# Get platform by ID
curl http://localhost:8080/api/platforms/PLATFORM_ID

# Search platforms by name
curl "http://localhost:8080/api/platforms/search?name=Steam"
```

#### Genres
```bash
# Get all genres
curl http://localhost:8080/api/genres

# Search genres by name
curl "http://localhost:8080/api/genres/search?name=Action"
```

#### Video Games
```bash
# Get all video games
curl http://localhost:8080/api/videogames

# Get video game by ID
curl http://localhost:8080/api/videogames/GAME_ID
```

#### Users
```bash
# Get all users
curl http://localhost:8080/api/users

# Get user by ID
curl http://localhost:8080/api/users/USER_ID
```

#### Contributors
```bash
# Get all contributors
curl http://localhost:8080/api/contributors

# Get contributors by type
curl http://localhost:8080/api/contributors/type/developer
```

### Expected Response Example
```json
[
  {
    "id": "68d835e5041a9d236986e1ef",
    "platformName": "Steam"
  },
  {
    "id": "68d835e5041a9d236986e1f0", 
    "platformName": "Nintendo eStore"
  }
]
```

## 🐛 Troubleshooting

### Backend Issues

#### "Connection to MongoDB failed"
- ✅ Check your MongoDB Atlas credentials in `application.properties`
- ✅ Verify your IP address is whitelisted in Network Access
- ✅ Ensure your MongoDB Atlas cluster is running (not paused)

#### "Port 8080 already in use"
```bash
# Kill process using port 8080
sudo lsof -t -i tcp:8080 | xargs kill -9
```

#### "Java version error"
```bash
# Verify Java 17 is installed
java -version

# Set JAVA_HOME if needed
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export PATH=$JAVA_HOME/bin:$PATH
```

### Database Issues

#### "No data returned from API"
- ✅ Run the data generation script first (Step 4.2)
- ✅ Check MongoDB Atlas → Collections to verify data exists

#### "Data generation script fails"
- ✅ Activate Python virtual environment: `source database/venv/bin/activate`
- ✅ Install missing packages: `pip install faker pymongo cryptography python-dotenv certifi`
- ✅ Set environment variables correctly

### Frontend Issues

#### "SSH Authentication failed"
- ✅ The frontend requires RIT credentials for `starbug.cs.rit.edu`
- ✅ Update `frontend/login.txt` with your RIT username/password
- ✅ Alternative: Test backend API directly with curl commands

## 🔧 Installation (Ubuntu/Debian)

### Install Java 17
```bash
sudo apt update
sudo apt install openjdk-17-jdk
```

### Install Maven
```bash
sudo apt install maven
```

### Verify Installation
```bash
java -version    # Should show Java 17
mvn -version     # Should show Maven 3.6+
```

## 📁 Project Structure

```
group1_secure-main/
├── backend/                 # Spring Boot API server
│   ├── src/main/java/      # Java source code
│   ├── src/main/resources/ # Configuration files
│   │   └── application.properties  # ⚠️ Contains sensitive data
│   ├── environment.env     # ⚠️ Contains sensitive data
│   └── pom.xml            # Maven dependencies
├── frontend/               # Java CLI client
│   ├── src/main/java/     # Java source code
│   ├── login.txt          # ⚠️ Contains credentials
│   └── pom.xml           # Maven dependencies
├── video-game-cli/        # Additional CLI tool
└── README.md             # This file
```

## 🛡️ Security Files - REMOVE Before GitHub Upload

**⚠️ CRITICAL: These files contain sensitive information and MUST be removed before uploading to GitHub:**

### Backend Security Files
- `backend/src/main/resources/application.properties` - Contains MongoDB credentials
- `backend/environment.env` - Contains encryption keys and MongoDB URI
- `backend/.env` - Environment variables (if exists)

### Frontend Security Files
- `frontend/login.txt` - Contains user credentials

### Other Sensitive Files
- Any `.env` files
- Any `*.key` files
- Any files containing passwords or API keys

## 🔒 Safe GitHub Upload Process

1. **Remove sensitive files:**
   ```bash
   rm backend/src/main/resources/application.properties
   rm backend/environment.env
   rm frontend/login.txt
   ```

2. **Create template files for other users:**
   ```bash
   # Create application.properties.template
   cp backend/src/main/resources/application.properties backend/src/main/resources/application.properties.template
   
   # Edit template to remove actual credentials
   # Replace with placeholder values like:
   # spring.data.mongodb.uri=mongodb+srv://USERNAME:PASSWORD@cluster0.xxxxx.mongodb.net/game_db
   ```

3. **Add to .gitignore:**
   ```bash
   echo "backend/src/main/resources/application.properties" >> .gitignore
   echo "backend/environment.env" >> .gitignore
   echo "frontend/login.txt" >> .gitignore
   echo "*.env" >> .gitignore
   echo "*.key" >> .gitignore
   ```

## 🧪 Testing the Application

### Test Backend API
```bash
# Health check
curl http://localhost:8080/actuator/health

# Get platforms
curl http://localhost:8080/api/platforms
```

### Test Frontend
- Run the frontend and follow the interactive menu
- Try different operations like listing games, searching, etc.

## 🐛 Troubleshooting

### Backend Issues
- **Java version error**: Make sure Java 17 is installed and JAVA_HOME is set
- **MongoDB connection failed**: Check your Atlas credentials and network access settings
- **Port 8080 in use**: Kill other processes using port 8080 or change the port in application.properties

### Frontend Issues
- **Class not found**: Make sure you're running from the frontend directory
- **SSH connection failed**: The frontend tries to connect via SSH - check your SSH configuration

### MongoDB Atlas Issues
- **Connection timeout**: Add your IP address to Network Access in Atlas
- **Authentication failed**: Double-check username and password in connection string
- **SSL errors**: Make sure your connection string includes SSL parameters

## 📞 Support

If you encounter issues:
1. Check the troubleshooting section above
2. Verify all prerequisites are installed
3. Ensure MongoDB Atlas is properly configured
4. Check that both backend and frontend are using Java 17

---

**Remember: Always remove sensitive files before uploading to GitHub!**# xxl-622group
