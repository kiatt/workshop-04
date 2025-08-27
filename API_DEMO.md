# Spring Boot Authentication API - CURL Examples

## 1. สมัครสมาชิก (Register) - ข้อมูลครบถ้วน
```bash
curl -X POST "http://localhost:8080/register" \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john.doe@example.com",
    "password": "password123",
    "firstname": "John",
    "lastname": "Doe",
    "phoneNumber": "0812345678",
    "birthday": "1990-01-15"
  }'
```

## 2. สมัครสมาชิก (Register) - ข้อมูลขั้นต่ำ (ไม่มี phone และ birthday)
```bash
curl -X POST "http://localhost:8080/register" \
  -H "Content-Type: application/json" \
  -d '{
    "email": "jane.smith@example.com",
    "password": "mypassword456",
    "firstname": "Jane",
    "lastname": "Smith"
  }'
```

## 3. เข้าสู่ระบบ (Login)
```bash
curl -X POST "http://localhost:8080/login" \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john.doe@example.com",
    "password": "password123"
  }'
```

## 4. ดูข้อมูลโปรไฟล์ (Get Profile) - ต้องใส่ JWT Token ที่ได้จาก Login
```bash
curl -X GET "http://localhost:8080/me" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN_HERE"
```

## 5. Hello World (ไม่ต้อง Authentication)
```bash
curl -X GET "http://localhost:8080/"
```

## 6. ดู Swagger Documentation
เปิดเบราว์เซอร์ไปที่: http://localhost:8080/swagger-ui.html

## 7. ทดสอบข้อมูล validation (จะได้ error)
```bash
curl -X POST "http://localhost:8080/register" \
  -H "Content-Type: application/json" \
  -d '{
    "email": "invalid-email",
    "password": "",
    "firstname": "",
    "lastname": ""
  }'
```

## วิธีใช้งาน:
1. ทดสอบ Hello World API ก่อน
2. สมัครสมาชิกด้วย register API 
3. เข้าสู่ระบบด้วย login API เพื่อรับ JWT token
4. ใช้ JWT token เพื่อเข้าถึง /me API

## Expected Responses:

### Register Success:
```json
{
  "id": 1,
  "email": "john.doe@example.com",
  "firstname": "John",
  "lastname": "Doe",
  "phoneNumber": "0812345678",
  "birthday": "1990-01-15"
}
```

### Login Success:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "email": "john.doe@example.com"
}
```

### Profile Success:
```json
{
  "id": 1,
  "email": "john.doe@example.com",
  "firstname": "John",
  "lastname": "Doe",
  "phoneNumber": "0812345678",
  "birthday": "1990-01-15"
}
```
