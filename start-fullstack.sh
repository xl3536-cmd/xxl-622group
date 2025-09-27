#!/bin/bash

echo "🎮 Starting Video Game Database Full Stack Application"
echo "======================================================"

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Check if backend is already running
if curl -s http://localhost:8080/api/platforms > /dev/null 2>&1; then
    echo -e "${GREEN}✅ Backend is already running!${NC}"
else
    echo -e "${YELLOW}🔧 Starting backend...${NC}"
    
    # Start backend in background
    cd backend
    export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
    export PATH=$JAVA_HOME/bin:$PATH
    export ENCRYPTION_KEY=V8ACU_XVui0O6_ZP6gs2smzJSFBMiVXhpmEaYf11tK8=
    export MONGO_URI=mongodb+srv://xl3536_db_user:daXx4WJzi35S2aoY@cluster0.z5twkyu.mongodb.net/game_db?retryWrites=true\&w=majority
    
    # Start backend
    nohup mvn spring-boot:run > backend.log 2>&1 &
    BACKEND_PID=$!
    echo "Backend PID: $BACKEND_PID" > backend.pid
    
    cd ..
    
    echo -e "${YELLOW}⏳ Waiting for backend to start (this may take 30-60 seconds)...${NC}"
    
    # Wait for backend to be ready
    for i in {1..60}; do
        if curl -s http://localhost:8080/api/platforms > /dev/null 2>&1; then
            echo -e "${GREEN}✅ Backend started successfully!${NC}"
            break
        fi
        echo -n "."
        sleep 1
    done
fi

# Test backend
echo -e "\n${BLUE}🧪 Testing backend API:${NC}"
echo "Platforms: $(curl -s http://localhost:8080/api/platforms | jq length 2>/dev/null || echo "API working")"
echo "Genres: $(curl -s http://localhost:8080/api/genres | jq length 2>/dev/null || echo "API working")"

# Start web server for frontend (to avoid CORS issues)
echo -e "\n${BLUE}🌐 Starting web server for frontend...${NC}"
if ! curl -s http://localhost:3000 > /dev/null 2>&1; then
    python3 -m http.server 3000 > /dev/null 2>&1 &
    WEB_SERVER_PID=$!
    echo "Web server PID: $WEB_SERVER_PID" > web-server.pid
    sleep 2
    echo -e "${GREEN}✅ Web server started on port 3000${NC}"
else
    echo -e "${GREEN}✅ Web server already running on port 3000${NC}"
fi

# Open web frontend through web server
echo -e "\n${BLUE}🌐 Opening web frontend...${NC}"
if command -v firefox &> /dev/null; then
    firefox http://localhost:3000/test-frontend.html &
elif command -v google-chrome &> /dev/null; then
    google-chrome http://localhost:3000/test-frontend.html &
elif command -v chromium-browser &> /dev/null; then
    chromium-browser http://localhost:3000/test-frontend.html &
else
    xdg-open http://localhost:3000/test-frontend.html &
fi

echo -e "\n${GREEN}🎉 Full Stack Application Started!${NC}"
echo "======================================"
echo -e "${BLUE}Backend:${NC} http://localhost:8080"
echo -e "${BLUE}Frontend:${NC} http://localhost:3000/test-frontend.html"
echo ""
echo -e "${YELLOW}📋 Available API Endpoints:${NC}"
echo "  • http://localhost:8080/api/platforms"
echo "  • http://localhost:8080/api/genres"
echo "  • http://localhost:8080/api/videogames"
echo "  • http://localhost:8080/api/users"
echo "  • http://localhost:8080/api/contributors"
echo ""
echo -e "${YELLOW}🛑 To stop the backend:${NC}"
echo "  kill \$(cat backend/backend.pid) 2>/dev/null || pkill -f spring-boot:run"
echo ""
echo -e "${GREEN}✨ Enjoy your Video Game Database!${NC}"
