# Dukaansaathi — Spring Boot + MongoDB MVP

A starter retail shop management app with product inventory, billing, optional customer details, paid/unpaid tracking, and a dashboard.

## Requirements
- JDK 25 (matching the project configuration)
- Maven 3.9+
- MongoDB Community Server running locally on port 27017
- Eclipse IDE (or another Java IDE)
- Postman (optional)

## Run in Eclipse
1. Extract the ZIP.
2. Start MongoDB Community Server.
3. In Eclipse choose **File → Import → Maven → Existing Maven Projects**.
4. Select the extracted `Dukaansaathi` folder and finish.
5. Wait for Maven dependencies to download.
6. Open `DukaansaathiApplication.java` and choose **Run As → Java Application** (or Spring Boot App if Spring Tools is installed).
7. Open `frontend/dashboard.html` in your browser. Keep the backend running.

Backend URL: `http://localhost:8081`
Database: `dukaansaathi`
Collections are created by MongoDB when the first records are saved.

## If your installed JDK is not 25
Change `<java.version>25</java.version>` in `pom.xml` to your installed JDK version (17 or later), then Maven → Update Project. Spring Boot 4.x requires Java 17 or later.

## API endpoints (Postman)
| Method | URL | Purpose |
|---|---|---|
| GET | `/api/products` | List products |
| POST | `/api/products` | Add product |
| GET | `/api/products/{id}` | Get product |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |
| DELETE | `/api/products` | Delete all products |
| GET | `/api/customers` | List customers |
| POST | `/api/customers` | Add customer |
| GET | `/api/bills` | List bills |
| GET | `/api/bills/unpaid` | List unpaid bills |
| POST | `/api/bills` | Create bill and reduce stock |
| PATCH | `/api/bills/{id}/status` | Change payment status |
| GET | `/api/dashboard` | Dashboard totals |

### Example: add product
POST `http://localhost:8081/api/products`
```json
{
  "name": "Rice",
  "category": "Grocery",
  "unit": "kg",
  "price": 60,
  "quantity": 25,
  "lowStockLevel": 5
}
```

### Example: create bill
POST `http://localhost:8081/api/bills`
```json
{
  "customerName": "Asha",
  "customerPhone": "9876543210",
  "paymentStatus": "UNPAID",
  "items": [
    {"productId": "PASTE_PRODUCT_ID_HERE", "quantity": 2}
  ]
}
```
The server uses the product's saved price, calculates the total without tax, and deducts stock.

### Example: mark a bill paid
PATCH `http://localhost:8081/api/bills/BILL_ID/status`
```json
{"paymentStatus":"PAID"}
```

## Important notes
- `DELETE /api/products` permanently deletes every product document in the products collection. Use carefully.
- This is a local-development MVP, not production-ready. It has no login/authentication, backups, audit trail, or transaction rollback. Keep it on your own trusted machine/network.
- For production use, add authentication, validation, database backups, and transactional stock/billing logic.
- Frontend pages are standalone HTML files with CSS and JavaScript embedded, as requested.
