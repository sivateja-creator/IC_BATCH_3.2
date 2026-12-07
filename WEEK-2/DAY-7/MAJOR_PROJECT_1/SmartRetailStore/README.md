# Smart Retail Store Management System
Core Java + OOPS + JDBC + MySQL + Java Collections (console, menu-driven)

## 1. Setup
1. Install MySQL 8.0.16 or newer (CHECK constraints work from this version).
2. Run the database script:
   `mysql -u root -p < sql/retail_store.sql`
   (or open `sql/retail_store.sql` in MySQL Workbench and run it)
3. Download the MySQL JDBC driver (`mysql-connector-j-8.x.jar`) and keep it in a `lib/` folder.
4. Set your MySQL user and password in `util/DBConnection.java`
   (or set environment variables `DB_USER`, `DB_PASSWORD`, `DB_URL`).

## 2. Compile and run (from the SmartRetailStore folder)
Windows:
```
mkdir out
javac -cp "lib/*" -d out Main.java model/*.java interfaces/*.java dao/*.java service/*.java payment/*.java util/*.java exception/*.java
java -cp "out;lib/*" Main
```
Linux / Mac: use `:` instead of `;` in the last command.

In VS Code / IntelliJ / Eclipse: create a Java project, copy these folders into `src`, and add the connector jar to the build path.

## 3. Where each requirement is
| Requirement | Where |
|---|---|
| Encapsulation | `model/` classes: private fields, getters, setters |
| Abstraction | `interfaces/` (ProductOperations, CustomerOperations, SalesOperations, InventoryOperations), `model/User`, `payment/Payment` |
| Inheritance | `User` -> `Admin`, `StoreEmployee` (Admin can delete records, employee cannot) |
| Polymorphism | `Payment` -> `CashPayment`, `UpiPayment`, `CardPayment` (chosen in `BillingService.choosePayment`) |
| Composition | `ShoppingCart` has many `CartItem`, each `CartItem` has a `Product` |
| ArrayList / HashMap / HashSet / TreeSet / LinkedHashSet / TreeMap | `service/ProductService.java` |
| LinkedList | cart items inside `model/ShoppingCart.java` |
| LinkedHashMap | sales in `service/BillingService.java` and `dao/SalesDAO.getAllSales()` |
| JDBC transaction | `dao/SalesDAO.checkout()` (auto-commit off, commit, rollback) |
| PreparedStatement | every query in `dao/` |
| Collections stay in sync with MySQL | `loadProducts()` is called after every product, stock or checkout change |

## 4. Test data in the SQL file
20 products, 10 customers, 30 sales (69 sale items), 92 stock history rows.
Products 1, 3, 11 and 17 have stock below 10 so the low-stock alerts have something to show.

## 5. Screenshots to take for submission
Product add/search/low stock, customer register/search, cart with 2+ items, successful checkout receipt
(then check stock in Inventory), a failed stock check, all 10 reports, and Admin vs Employee delete.

## 6. Notes
- Stock updated by hand (Product menu > Update > stock) is logged as STOCK_IN when it goes up and ADJUSTMENT when it goes down. The CHECK on `stock_history.change_type` allows these three values.
- Payments are simulated. No payment gateway is used.
