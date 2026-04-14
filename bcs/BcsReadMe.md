

http://localhost:8080/h2-console

http://localhost:8080/swagger-ui/index.html

```json
{
"firstName": "Franz",
"lastName": "Berr",
"email": "franz@example.com",
"phone": "123456",
"address": {
  "street": "Musterweg 1",
  "city": "Gilching",
  "state": "BY",
  "country": "DE",
  "zipcode": "82205"
  }
}
```
```json
{
"firstName": "Hans",
"lastName": "Dampf",
"email": "franz@example.com",
"phone": "123456",
"address": {
  "street": "Musterweg 1",
  "city": "Gilching",
  "state": "BY",
  "country": "DE",
  "zipcode": "82205"
  }
}
```

## Damit ist PATCH perfekt implementiert:
Damit ist PATCH perfekt implementiert:

```Code
    PATCH /users/5 mit { "email": "new@mail.com" }  
    → nur Email wird geändert

    PATCH /users/5 mit { "address": { "city": "Berlin" } }  
    → nur City wird geändert

    PATCH /users/5 mit {}  
    → keine Änderung
```
