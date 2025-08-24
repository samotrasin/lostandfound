# Lost & Found API - Option 1 (Simple Authentication)

## ✅ **Successfully Implemented Option 1!**

You now have a **RESTful API** with **hybrid authentication**:

- **Public viewing** of all items (no authentication needed)
- **Protected actions** for creating/editing items (HTTP Basic Auth required)

---

## **🌐 Public Endpoints (No Authentication Required)**

Anyone can access these without any credentials:

```bash
# View all lost items
GET /api/lost-items

# View specific lost item
GET /api/lost-items/1

# Search lost items
GET /api/lost-items/search/title?title=phone
GET /api/lost-items/search/location?location=library
GET /api/lost-items/category/Electronics

# View all found items
GET /api/found-items

# View all users (public profiles)
GET /api/users
```

---

## **🔒 Protected Endpoints (HTTP Basic Auth Required)**

These require username and password in the Authorization header:

```bash
# Create new lost item
POST /api/lost-items

# Update lost item
PUT /api/lost-items/1

# Delete lost item
DELETE /api/lost-items/1

# Same for found items and users
POST /api/found-items
PUT /api/found-items/1
DELETE /api/found-items/1
```

---

## **🔑 How to Use Authentication**

### **1. Register a New User**

```bash
POST /api/auth/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "phoneNumber": "+1234567890"
}
```

### **2. Login to Verify Credentials**

```bash
POST /api/auth/login
Content-Type: application/json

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
  "user": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "phoneNumber": "+1234567890",
    "joinedDate": "2025-08-19T23:00:00"
  }
}
```

### **3. Use HTTP Basic Auth for Protected Requests**

**Method 1: Using curl with -u flag**

```bash
curl -X POST http://localhost:8080/api/lost-items \
  -u "john@example.com:password123" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Lost iPhone 14",
    "description": "Blue iPhone with cracked screen",
    "location": "Library",
    "category": "Electronics",
    "userId": 1
  }'
```

**Method 2: Using Authorization header**

```bash
# First encode credentials to Base64
# "john@example.com:password123" → "am9obkBleGFtcGxlLmNvbTpwYXNzd29yZDEyMw=="

curl -X POST http://localhost:8080/api/lost-items \
  -H "Authorization: Basic am9obkBleGFtcGxlLmNvbTpwYXNzd29yZDEyMw==" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Lost iPhone 14",
    "description": "Blue iPhone with cracked screen",
    "location": "Library",
    "category": "Electronics",
    "userId": 1
  }'
```

---

## **📱 Android Integration**

Your Android app can use this easily:

```kotlin
interface LostFoundApiService {
    // Public endpoints - no auth needed
    @GET("lost-items")
    suspend fun getAllLostItems(): Response<List<LostItem>>

    @GET("found-items")
    suspend fun getAllFoundItems(): Response<List<FoundItem>>

    // Protected endpoints - basic auth needed
    @POST("lost-items")
    suspend fun createLostItem(
        @Header("Authorization") basicAuth: String,
        @Body item: LostItem
    ): Response<LostItem>
}

// Usage in Android
class ApiRepository {
    fun createBasicAuthHeader(email: String, password: String): String {
        val credentials = "$email:$password"
        val encoded = Base64.encodeToString(credentials.toByteArray(), Base64.NO_WRAP)
        return "Basic $encoded"
    }

    suspend fun createLostItem(item: LostItem, email: String, password: String) {
        val authHeader = createBasicAuthHeader(email, password)
        apiService.createLostItem(authHeader, item)
    }
}
```

---

## **🎯 Perfect for Your Lost & Found App!**

### **Benefits:**

- ✅ **Simple & RESTful** - Standard HTTP methods and authentication
- ✅ **Public Discovery** - Anyone can browse items without signup
- ✅ **Protected Actions** - Only registered users can post items
- ✅ **Standard Authentication** - HTTP Basic Auth works everywhere
- ✅ **Mobile-Friendly** - Easy to implement in Android
- ✅ **No JWT Complexity** - Simple username/password authentication

### **Testing with Postman:**

1. **Browse items**: `GET localhost:8080/api/lost-items` (no auth)
2. **Register user**: `POST localhost:8080/api/auth/register`
3. **Create item**: `POST localhost:8080/api/lost-items` with Basic Auth
   - **Auth Type**: Basic Auth
   - **Username**: your-email@example.com
   - **Password**: your-password

Your simple authentication is ready! 🎉
