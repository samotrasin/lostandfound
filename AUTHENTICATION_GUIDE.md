# Lost & Found API - Hybrid Authentication Guide

## ✅ **Hybrid Authentication Successfully Implemented!**

### **🌐 Public Endpoints (No Authentication Required)**

Anyone can access these without logging in:

```
GET /api/lost-items             # View all lost items
GET /api/lost-items/{id}        # View specific lost item
GET /api/lost-items/search/title?title=phone
GET /api/lost-items/search/location?location=library
GET /api/lost-items/category/Electronics

GET /api/found-items            # View all found items
GET /api/found-items/{id}       # View specific found item
GET /api/found-items/search/title?title=wallet
GET /api/found-items/search/location?location=cafeteria
GET /api/found-items/category/Personal Items

GET /api/users                  # View all users (public profiles)
GET /api/users/{id}             # View specific user profile
```

### **🔒 Protected Endpoints (Authentication Required)**

These require a valid JWT token in the Authorization header:

```
POST /api/lost-items            # Create new lost item
PUT /api/lost-items/{id}        # Update lost item
DELETE /api/lost-items/{id}     # Delete lost item

POST /api/found-items           # Create new found item
PUT /api/found-items/{id}       # Update found item
DELETE /api/found-items/{id}    # Delete found item

POST /api/users                 # Create new user
PUT /api/users/{id}             # Update user
DELETE /api/users/{id}          # Delete user
```

## **🔑 How to Use Authentication**

### **1. Register a New User**

```bash
POST /api/auth/register
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "phoneNumber": "+1234567890"
}
```

### **2. Login to Get JWT Token**

```bash
POST /api/auth/login
{
  "email": "john@example.com",
  "password": "password123"
}
```

**Response:**

```json
{
  "success": true,
  "message": "Login successful",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "user": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "phoneNumber": "+1234567890",
    "joinedDate": "2025-08-19T15:30:45"
  }
}
```

### **3. Use Token for Protected Requests**

Add this header to your requests:

```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

**Example - Create Lost Item (Protected):**

```bash
POST /api/lost-items
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
Content-Type: application/json

{
  "title": "Lost iPhone 14",
  "description": "Blue iPhone with cracked screen",
  "location": "Library",
  "category": "Electronics",
  "userId": 1
}
```

## **🎯 Perfect for Lost & Found App!**

### **Benefits:**

- ✅ **Public Discovery**: Anyone can browse lost/found items without signup barriers
- ✅ **Authenticated Actions**: Only registered users can post/edit items
- ✅ **Security**: JWT tokens protect user actions
- ✅ **Mobile-Friendly**: Easy token-based authentication for Android app
- ✅ **Spam Prevention**: Authentication required for creating items

### **Testing with Postman:**

1. **Browse items (no auth needed)**: `GET /api/lost-items`
2. **Register**: `POST /api/auth/register`
3. **Login**: `POST /api/auth/login` → Copy the token
4. **Create item**: `POST /api/lost-items` with `Authorization: Bearer <token>`

Your hybrid authentication is ready! 🎉
