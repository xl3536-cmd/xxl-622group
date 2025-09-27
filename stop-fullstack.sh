#!/bin/bash

echo "🛑 Stopping Video Game Database Full Stack Application"
echo "====================================================="

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Stop backend
echo -e "${YELLOW}🔧 Stopping backend...${NC}"

# Try to kill using PID file first
if [ -f "backend/backend.pid" ]; then
    PID=$(cat backend/backend.pid)
    if ps -p $PID > /dev/null; then
        kill $PID
        echo -e "${GREEN}✅ Backend stopped (PID: $PID)${NC}"
    fi
    rm -f backend/backend.pid
fi

# Fallback: kill any spring-boot processes
pkill -f "spring-boot:run" 2>/dev/null && echo -e "${GREEN}✅ Spring Boot processes stopped${NC}"

# Kill any Java processes running the backend
pkill -f "VideoGameDatabaseApplication" 2>/dev/null

# Stop web server
echo -e "${YELLOW}🔧 Stopping web server...${NC}"
if [ -f "web-server.pid" ]; then
    WEB_PID=$(cat web-server.pid)
    if ps -p $WEB_PID > /dev/null; then
        kill $WEB_PID
        echo -e "${GREEN}✅ Web server stopped (PID: $WEB_PID)${NC}"
    fi
    rm -f web-server.pid
fi

# Fallback: kill any Python web server processes
pkill -f "python3 -m http.server 3000" 2>/dev/null

# Wait a moment and check
sleep 2

if curl -s http://localhost:8080/api/platforms > /dev/null 2>&1; then
    echo -e "${RED}⚠️ Backend might still be running${NC}"
    echo "You can manually kill it with: sudo lsof -t -i tcp:8080 | xargs kill -9"
else
    echo -e "${GREEN}✅ Backend fully stopped${NC}"
fi

# Clean up log files
[ -f "backend/backend.log" ] && rm -f backend/backend.log

echo -e "\n${GREEN}🎉 Full Stack Application Stopped!${NC}"
