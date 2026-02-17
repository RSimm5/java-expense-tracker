# Java Expense Tracker

Simple expense tracker application built in Java using Spring Boot and Maven.  
The app exposes a REST API for adding and viewing expenses.

## Features
- Add expenses via POST `/expenses`
- View total expenses via GET `/expenses/total`
- View expenses by category via GET `/expenses/category-total`
- View highest & lowest spend category via GET `/expenses/extremes`
- View expense trend via GET `/expenses/trend`

## Tech Stack
- Java 19
- Spring Boot 3.2
- Maven
- JUnit 5 (for unit testing)

## How to Run
1. Open a terminal in the project directory containing `pom.xml`.
2. Run the application:

```bash
mvn clean spring-boot:run
````

3. The application will start on `http://localhost:8080/`.

---

## API Endpoints

### 1. Add Expense

POST `/expenses`

#### Body (JSON):
```json
{
  "category": "Food",
  "amount": 12.50,
  "date": "2026-02-17"
}
```

#### Response:
* `200 OK` – "Successfully added expense."
* `400 Bad Request` – if category is empty, amount ≤ 0, or date is null.

---

### 2. Get Total Expenses

GET `/expenses/total`

#### Response:
```json
123.45
```

---

### 3. Get Total Expenses by Category
GET `/expenses/category-total`

#### Response:
```json
{
  "Food": 45.50,
  "Transport": 20.00,
  "Entertainment": 25.00
}
```

---

### 4. Get Expense Trend

GET `/expenses/trend`

**Response:** List of expenses sorted by date

```json
[
  { "category": "Food", "amount": 11.60, "date": "2025-12-12" },
  { "category": "Transport", "amount": 1.79, "date": "2025-12-12" },
  { "category": "Transport", "amount": 3.79, "date": "2025-12-14" },
  { "category": "Entertainment", "amount": 25.00, "date": "2025-12-13" }
]
```

---

### 5. Get Highest and Lowest Spend Category

**GET** `/expenses/extremes`

#### Response:

```json
{
  "highestCategory": "Entertainment",
  "highestAmount": 25.0,
  "lowestCategory": "Transport",
  "lowestAmount": 5.58
}
```

---

## How to Run JUnit Tests

```bash
mvn test
```

---

## Example `curl` Requests (PowerShell)

```powershell
# Add expense
curl -Method POST http://localhost:8080/expenses `
     -Body '{ "category": "Food", "amount": 12.5, "date": "2026-02-17" }' `
     -ContentType "application/json"

# Get total
curl http://localhost:8080/expenses/total

# Get total by category
curl http://localhost:8080/expenses/category-total

# Get expense trend
curl http://localhost:8080/expenses/trend

# Get highest & lowest category
curl http://localhost:8080/expenses/extremes
```

