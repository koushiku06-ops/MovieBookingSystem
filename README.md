# CineBook - Online Movie Ticket Booking System

Java Servlet + JSP + MySQL project. Built for academic submission.

## What's included (working, end-to-end)
- User register/login/logout (session-based)
- Browse movies -> pick theatre -> pick show -> interactive seat selection
- Seat types (Regular/Premium/VIP) with price multipliers, live seat status
- Booking with **transaction-safe double-booking prevention** (`SELECT ... FOR UPDATE` + status check)
- Mock payment ("Pay Now" button — confirms booking instantly, no real gateway)
- Booking confirmation "ticket" screen + booking history + cancel booking (releases seats)
- Admin: dashboard (counts + revenue), CRUD for Movies, Theatres, Screens (auto-generates seats), Shows (auto-generates show_seats)

## Deliberately left out (mention as "Future Enhancements" in your report)
Real payment gateway, PDF ticket + QR code generation, email notifications, coupons, loyalty points, wishlist, reviews/ratings, JWT/Spring Security — the prompt's full spec is essentially a production SaaS; these are standard "future scope" bullets for a college project and examiners expect to see this list.

---

## Setup (Eclipse + Tomcat + MySQL)

### 1. Database
Open MySQL Workbench / CLI and run:
```
source sql/schema.sql
```
This creates the `movie_booking` database, all tables, an admin user, and sample movies/theatres so the demo isn't empty.

Default admin login: `admin@movieapp.com` / `admin123`

### 2. Edit DB credentials
Open `src/com/movieapp/util/DBConnection.java` and set your MySQL username/password (default assumes `root`/`root`):
```java
private static final String DB_USER = "root";
private static final String DB_PASSWORD = "root";
```

### 3. Import into Eclipse
- File -> New -> Dynamic Web Project -> name it `MovieBookingSystem`
- Copy the `src` folder contents into your project's `src`
- Copy the `WebContent` folder contents into your project's `WebContent` (or `src/main/webapp` if your Eclipse uses Maven layout)
- Right-click project -> Build Path -> Add External JARs -> add your **mysql-connector-j-9.7.0.jar** (the one you already have from your other project) to `WebContent/WEB-INF/lib`

### 4. Servlet API version note
This code uses `javax.servlet.*` imports (Tomcat 8.5/9 — the common Eclipse classroom setup).
If your Tomcat is version 10+, it uses `jakarta.servlet.*` instead and you'll get import errors. Fix with one command from the project root:
```
grep -rl "javax.servlet" src | xargs sed -i 's/javax\.servlet/jakarta.servlet/g'
```

### 5. Run
Right-click project -> Run As -> Run on Server. Visit `http://localhost:8080/MovieBookingSystem/home`

---

## Demo script for your viva
1. Register a new user, login.
2. Click a movie -> pick a theatre -> pick a showtime -> select 2-3 seats -> Pay Now -> see the ticket.
3. Go to "My Bookings" -> cancel the booking -> show seats are released.
4. Logout, login as admin (`admin@movieapp.com` / `admin123`).
5. Show Dashboard (counts + revenue), then add a new Movie, add a Screen (mention auto seat generation: 60% Regular/25% Premium/15% VIP), create a Show for it.
6. Logout, login as the user again, book a seat on the new show you just admin-created — ties the whole flow together.

## Architecture notes worth mentioning in your report/viva
- **MVC-ish structure**: Servlets (controller) -> DAO (data access, plain JDBC + PreparedStatement) -> JSP (view), Model = POJOs.
- **SQL injection prevention**: every query uses PreparedStatement, no string concatenation.
- **Double-booking prevention**: `BookingDAO.createBooking()` runs inside a DB transaction; each seat is locked (`FOR UPDATE`) and its status re-checked immediately before booking, so two users can't grab the same seat in a race condition.
- **Database design**: normalized — `seats` (physical seats per screen) are separate from `show_seats` (per-show availability), so the same physical seat can be AVAILABLE for one showtime and BOOKED for another.

## Run with Gradle (alternative to Eclipse/Tomcat)

If you have Gradle installed, you can run this webapp locally using the `gretty` plugin added to the project. From the project root run:

```bash
gradle appRun
```

This starts an embedded Tomcat on port `8080` and serves the app at `http://localhost:8080/` (context path `/`).

Notes:
- Ensure MySQL is running and `sql/schema.sql` has been executed.
- Update DB credentials in `src/com/movieapp/util/DBConnection.java` before running.

