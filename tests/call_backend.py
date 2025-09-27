# import sys

# import base64, os

# print(base64.b64encode(os.urandom(64)).decode())

# sys.exit(0)

import requests
from cryptography.fernet import Fernet

ENCRYPTION_KEY = "V8ACU_XVui0O6_ZP6gs2smzJSFBMiVXhpmEaYf11tK8="
fernet = Fernet(ENCRYPTION_KEY.encode())

BASE_URL = "http://localhost:8080/api/auth"


# --- LOGIN ---
def login(username, password):
    url = f"{BASE_URL}/login"
    payload = {"username": username, "password": password}
    response = requests.post(url, json=payload)

    print("Status Code:", response.status_code)
    print("Response Headers:", response.headers)
    print("Response Body:", response.text)  # prints raw JSON or error

    if response.status_code == 200:
        data = response.json()
        print("Login successful ✅")
        print("JWT Token:", data.get("token"))
        print("Full Response JSON:", data)
        return data.get("token")
    else:
        print("Login failed ❌")
        return None


# --- SIGNUP / REGISTER ---
def signup(username, email, first_name, last_name, password):
    url = f"{BASE_URL}/register"
    payload = {
        "username": username,
        "email": email,
        "firstName": first_name,
        "lastName": last_name,
        "password": password,
    }
    response = requests.post(url, json=payload)
    if response.status_code == 200:
        print("Signup successful ✅")
        print(response.json())
    else:
        print("Signup failed ❌")
        print(response.text)


username = "1hel121211211l123oThere"
email = "hell2s21222222233322112d@gmail.com"
first_name = "dez"
last_name = "hello"


# --- Register a new user with a known password ---
new_password = "MySecurePassword123"
signup(
    username=username,
    email=email,
    first_name=first_name,
    last_name=last_name,
    password=new_password,
)

# --- Login with the same user ---
login(username=username, password=new_password)
