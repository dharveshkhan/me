# CR QBR Tracker Dashboard

A web-based Change Request (CR) tracking dashboard for monitoring delivery status across QBRs, tribes, and sectors. Built as a Spring Boot WAR application deployable on Apache Tomcat with Oracle as the sole database.

## Features

- **Login** — Session-based authentication with BCrypt password hashing
- **Dashboard** — Summary cards (Total, Design, Development, SIT, UAT, Live, On Hold) with filters
- **CR List** — Sortable, paginated table with search and row-click navigation
- **CR Detail** — Full CR view with stage dates, assigned people, remarks, and audit history
- **Add / Edit CR** — Admin-only CR management with status and date updates
- **Reports** — Counts by QBR, Tribe, Status, combined breakdown, and delayed CR list

## Technology Stack

| Layer | Technology |
|-------|------------|
| Runtime | Apache Tomcat 10.x |
| Framework | Spring Boot 3.2 (WAR packaging) |
| Views | JSP + JSTL + Bootstrap 5 |
| Database | Oracle (JDBC, prepared statements) |
| Build | Maven, Java 17+ |

## Project Structure

```
cr-qbr-tracker/
├── pom.xml
├── sql/
│   ├── 01_ddl.sql           # Table definitions
│   ├── 02_users.sql         # Admin and viewer accounts
│   └── 03_sample_data.sql   # 24 sample CR records
├── docs/ui-preview/         # Static UI preview pages
├── src/main/java/com/company/crtracker/
│   ├── config/              # App and web configuration
│   ├── controller/          # MVC controllers
│   ├── dao/                 # JDBC data access layer
│   ├── filter/              # Authentication filter
│   ├── model/               # Domain models
│   ├── service/             # Business logic layer
│   └── util/                # Constants and date helpers
├── src/main/resources/
│   └── application.properties
└── src/main/webapp/
    ├── css/style.css
    └── WEB-INF/views/       # JSP pages
```

## Prerequisites

- Java 17 or higher
- Apache Maven 3.8+
- Apache Tomcat 10.1+
- Oracle Database 12c+ (or Oracle XE)

## Database Setup

### 1. Create Oracle user (optional)

```sql
CREATE USER cr_tracker IDENTIFIED BY cr_tracker_pass;
GRANT CONNECT, RESOURCE TO cr_tracker;
GRANT UNLIMITED TABLESPACE TO cr_tracker;
```

### 2. Run DDL and seed scripts

Connect as the application user and run in order:

```bash
sqlplus cr_tracker/cr_tracker_pass@localhost:1521/ORCL @sql/01_ddl.sql
sqlplus cr_tracker/cr_tracker_pass@localhost:1521/ORCL @sql/02_users.sql
sqlplus cr_tracker/cr_tracker_pass@localhost:1521/ORCL @sql/03_sample_data.sql
```

### Default login credentials

| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN |
| viewer | admin123 | USER |

## Configuration

Edit `src/main/resources/application.properties` before building, or override at runtime:

```properties
spring.datasource.url=jdbc:oracle:thin:@//hostname:1521/ORCLPDB1
spring.datasource.username=cr_tracker
spring.datasource.password=cr_tracker_pass
server.servlet.context-path=/cr-tracker
```

For Tomcat deployment, you can also place `application.properties` in:

```
$TOMCAT_HOME/conf/cr-tracker/application.properties
```

and reference it via a `context.xml` Resource or Spring external config.

## Build

```bash
cd cr-qbr-tracker
mvn clean package
```

The deployable WAR is produced at:

```
target/cr-qbr-tracker.war
```

## Deploy to Apache Tomcat

1. Copy the WAR to Tomcat's `webapps` directory:

   ```bash
   cp target/cr-qbr-tracker.war $TOMCAT_HOME/webapps/
   ```

2. Ensure the Oracle JDBC driver is available (included in the WAR).

3. Start Tomcat:

   ```bash
   $TOMCAT_HOME/bin/startup.sh
   ```

4. Access the application:

   ```
   http://localhost:8080/cr-tracker/
   ```

## Run Locally (Embedded Tomcat)

For development without external Tomcat:

```bash
mvn spring-boot:run
```

Then open `http://localhost:8080/cr-tracker/`.

## UI Preview

Static HTML previews of key screens are in `docs/ui-preview/`:

- `login.html` — Login page layout
- `dashboard.html` — Dashboard with summary cards and sidebar navigation

## Oracle Tables

| Table | Purpose |
|-------|---------|
| `CR_TRACKER` | Main change request records |
| `CR_USERS` | Application users and roles |
| `CR_AUDIT_LOG` | Status change audit trail |

## Security Notes

- All SQL uses prepared statements (no string concatenation)
- Passwords stored as BCrypt hashes
- Session-based authentication with 30-minute timeout
- Admin-only access for Add/Edit CR operations

## Reports

| Report | Description |
|--------|-------------|
| CRs by QBR | Count grouped by QBR1–QBR4 |
| CRs by Tribe | Count grouped by tribe |
| CRs by Status | Count grouped by delivery status |
| QBR + Tribe + Status | Combined dimensional breakdown |
| Delayed CRs | CRs not Live/Cancelled with missed planned dates or overdue stages |

## Troubleshooting

| Issue | Solution |
|-------|----------|
| 404 on JSP pages | Verify Tomcat 10.x and `tomcat-embed-jasper` in WAR |
| DB connection failure | Check Oracle listener, credentials, and JDBC URL format |
| Login fails | Re-run `02_users.sql` to reset BCrypt password hashes |
| Empty dashboard | Run `03_sample_data.sql` to load sample CRs |

## License

Internal use — enterprise CR/QBR tracking MVP.
