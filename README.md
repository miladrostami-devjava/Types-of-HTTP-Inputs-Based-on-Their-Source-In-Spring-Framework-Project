# Types of HTTP Inputs Based on Their Source

These inputs are data or information that the client (web browser, mobile application, or another service) sends to the server. In **Spring Boot** and **Spring MVC**, almost all of these inputs can be received and processed using different annotations.

---

## 1. Types of HTTP Inputs Based on Their Source

### 1. Query Parameters (URL Parameters / URL-encoded Parameters)

Query parameters are key-value pairs appended to the URL. They are mainly used to **control how data is retrieved**, not to identify a specific resource.

**Example URL:**

```
GET /api/users?age=25&sort=name&page=1&size=20
```

**Typical Use Cases:**

* Filtering results (age, status, category)
* Searching (keywords)
* Pagination (`page`, `size`)
* Sorting (`sort=name,asc`)

**Characteristics:**

* Appended to the URL after `?` and separated by `&`
* Optional by nature
* Visible and bookmarkable
* Limited in size (URL length constraints)

**Spring Boot Usage:**

```java
@GetMapping("/users")
public List<User> getUsers(
    @RequestParam(required = false) Integer age,
    @RequestParam(defaultValue = "name") String sort) {
    // ...
}
```

**Best Practices:**

* Do not use query parameters for sensitive data
* Keep them optional and descriptive
* Combine them with pagination for large datasets

---

### 2. Path Variables (URL Path Segments)

Path variables are used to **identify a specific resource** in a RESTful API. They are a core part of REST design principles.

**Example URL:**

```
GET /api/users/123/orders/456
```

**Typical Use Cases:**

* Resource identifiers (User ID, Order ID)
* Hierarchical relationships between resources

**Characteristics:**

* Mandatory values
* Part of the URL structure
* Clearly express resource identity

**Spring Boot Usage:**

```java
@GetMapping("/users/{userId}/orders/{orderId}")
public Order getOrder(
    @PathVariable Long userId,
    @PathVariable Long orderId) {
    // ...
}
```

**Best Practices:**

* Use path variables for resource identity, not filtering
* Keep them meaningful and stable
* Avoid changing URL structures frequently

---

### 3. HTTP Headers (Request Headers)

**Example:**

```
GET /api/users
Authorization: Bearer <token>
Accept-Language: en-US
```

**Characteristics:**

* Used for metadata information (Authentication, Content-Type, Language, CORS)
* Accessed in Spring using `@RequestHeader`

**Common Use Cases:**

* Authentication and authorization
* User language or locale
* Expected response format (JSON, XML)

---

### 4. Request Body

**Characteristics:**

* The main payload sent to the server
* Commonly used with `POST`, `PUT`, and `PATCH` requests
* Can contain JSON, XML, Form Data, or Multipart Data

**Spring Annotations:**

* `@RequestBody` for JSON/XML
* `@ModelAttribute` for form data and multi-field forms
* `@RequestParam` can also be used for `x-www-form-urlencoded` or multipart forms

**Example JSON:**

```json
{
  "username": "ali",
  "password": "12345"
}
```

---

### 5. Form Data (application/x-www-form-urlencoded)

**HTML Form Example:**

```html
<form method="POST" action="/login">
    <input name="username" />
    <input name="password" />
</form>
```

**Characteristics:**

* Data is sent in the format `key=value&key2=value2`
* In Spring, it can be read using `@RequestParam` or `@ModelAttribute`

---

### 6. Multipart / File Uploads (multipart/form-data)

**Example:**
Uploading a file from the client

```html
<input type="file" name="photo" />
```

**Characteristics:**

* Usually sent via `POST` or `PUT`
* In Spring:

  ```java
  @RequestParam("photo") MultipartFile photo;
  ```
* Supports multiple file uploads using `List<MultipartFile>`

---

### 7. Cookies

**Header Example:**

```
Cookie: sessionId=abc123
```

**Characteristics:**

* Data stored in the browser for authentication or session management
* Accessed in Spring using `@CookieValue`

---

### 8. Matrix Variables

**Example URL:**

```
GET /cars;color=red;year=2020
```

**Characteristics:**

* Less commonly used
* Accessed in Spring using `@MatrixVariable`
* Used to filter resources in the URL without relying on query parameters

---

## Project Usage Notes

This README is intended to serve as a **practical reference** for Spring Boot / Spring MVC projects. It explains how different HTTP input sources are commonly used in real-world backend development, how Spring processes them internally, and when each approach is recommended.

The examples and explanations below are suitable for:

* Enterprise backend projects
* RESTful API design
* Interview preparation
* Code reviews and architectural documentation

---
