

http://localhost:8080/h2-console

http://localhost:8080/swagger-ui/index.html

```code
Für Github:
Udemy: Java Spring Boot Microservices eCommerce Project Masterclass
Url: https://www.udemy.com/course/java-spring-boot-microservices-with-spring-cloud-k8s-docker/
Github: https://github.com/EmbarkXOfficial/ecom-microservices
```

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
### 🟩 5. PATCH‑Support sichtbar in der Struktur

Der PATCH‑Endpoint liegt hier:
```Code
bcs/com/shop/users/controller/UserController.java
```
Der Service‑Teil:

```code
bcs/com/shop/users/service/UserService.java
bcs/com/shop/users/service/impl/UserServiceImpl.java

``
Der Mapper‑Teil:
```code
bcs/com/shop/users/mapper/UserMapper.java
bcs/com/shop/users/mapper/AddressMapper.java
`