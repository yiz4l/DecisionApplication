# API DOCUMENT
## User Module

### register
POST /auth/register

Request:
```json
{
  "username": "liu",
  "password": "123456",
  "role": "ADMIN"
}
```
Response:
```json
{
  "code": 200,
  "message": "success",
  "data": null
}
```

### login
POST /auth/login

Request: 
```json
{
  "username": "liu",
  "password": "1234"
}
```
Response:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "token": "unknown",
    "expireTime": "JavaDate",
    "role": "ADMIN"
  }
}
```
### logout
POST /auth/logout

Request:
```json
{
  "username": "liu",
  "role": "USER",
  "token": "unknown"
}
```
Response:
```json
{
  "code": 200,
  "message": "success",
  "data": null
}
```

### Refresh
POST /auth/refresh

Request:
```json
{
  "username": "liu",
  "role": "ADMIN",
  "token": "unknown"
}
```
Response:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "token": "unknown",
    "expireTime": "JavaDate",
    "role": "ADMIN"
  }
}
```

## Business Module

### Post risk evaluate

POST /decision/submit

Request:
```json

```