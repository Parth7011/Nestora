# Nestora

Nestora is a JavaFX desktop application for tracking customers, property listings and real estate deals. It stores records and images in MySQL and generates PDF and Excel reports.

## Features

| Workspace | What you can do |
| --- | --- |
| Customers | Register buyers and sellers, attach photos and documents, filter by category, and export PDF or Excel reports. |
| Properties | List properties with dimensions, prices and photos. Filter active listings by location, property type, construction type and price range, then export a PDF. |
| Deals | Look up a property by ID, record payments and commission, track registration dates and deal status, and export PDF or Excel reports. |
| Analytics | View property status, property types, deal status and deals by city in four charts. |

## Run locally

Install **JDK 25 or later**, **MySQL 8** with the `mysql` command-line client, and Git. The included Maven wrapper downloads JavaFX, MySQL Connector/J, Apache POI and OpenPDF. A graphical desktop is required.

```sh
git clone https://github.com/Parth7011/Nestora.git
cd Nestora
```

### 1. Initialize MySQL

Start MySQL and open a session from the repository root using an account with permission to create a database and users:

```sh
mysql -u root -p
```

At the `mysql>` prompt, run:

```sql
SOURCE Database/schema.sql;
SHOW TABLES FROM pms;
```

The [schema](Database/schema.sql) creates `pms` and four empty tables. Running it again leaves existing tables and rows intact. It does not migrate older table definitions.

### 2. Set up database access and an application login

On a fresh installation, run the following in the same MySQL session. Replace both placeholders with **different, unique passwords** before running the commands.

```sql
CREATE USER 'nestora_app'@'localhost' IDENTIFIED BY 'replace-with-database-password';
GRANT SELECT, INSERT, UPDATE, DELETE ON pms.* TO 'nestora_app'@'localhost';

INSERT INTO pms.users (username, password)
VALUES ('operator', 'replace-with-application-password');
```

`nestora_app` connects the program to MySQL. `operator` signs into the desktop application. If you already have these accounts, use your existing credentials.

> **Security:** The current login controller compares passwords directly with plaintext stored in `users`. Use this setup for local evaluation with non-sensitive data. Before production use, implement password hashing and restrict access to customer documents and database backups.

### 3. Configure the application

Create a file named `.env` beside `pom.xml`:

```dotenv
DB_URL=jdbc:mysql://localhost:3306/pms
DB_USERNAME=nestora_app
DB_PASSWORD=replace-with-database-password
```

Use the MySQL password from step 2. Adjust the host or port if necessary. The separate email utility reads `MAIL_USERNAME` and `MAIL_PASSWORD` for Gmail SMTP; these are optional for the desktop workflow. Keep `.env` private. Git ignores it.

### 4. Launch Nestora

| Platform | Start the application | Verify the build |
| --- | --- | --- |
| macOS / Linux | `./mvnw javafx:run` | `./mvnw clean verify` |
| Windows PowerShell | `.\mvnw.cmd javafx:run` | `.\mvnw.cmd clean verify` |

Sign in with `operator` and the **application password** from step 2. The project currently has no automated test suite. Use the walkthrough below to check the main workflow after building.

## First listing walkthrough

1. Open **Customers**, register a seller, attach both images and save. Keep the mobile number for the next step.
2. Open **Properties** and enter the same mobile number. Fill in the listing details, select the property and construction types, attach a photo and choose **List Now**.
3. Open **Property Finder**, choose **Find & Show**, and note the property ID.
4. Open **Deals**, enter that ID and choose **Fetch Details**. Check the seller, enter the buyer, amounts, dates and status, then save.
5. Open **Deal History** to check the record. Open **Analytics** to review the charts.

## Database relationships

| Table | Primary key | Relationship |
| --- | --- | --- |
| `Customer` | `mobile` | A customer can own multiple properties. |
| `properties` | `rid` | The seller lookup joins `properties.mobile` to `Customer.mobile`. MySQL does not enforce this link. |
| `Deals` | `pid` | `rid` is a unique foreign key to `properties.rid`. Each property has at most one deal. |
| `users` | `id` | `username` is unique. Login accounts are separate from customer records. |

Removing a listing changes its status to `Removed`. Property Finder shows only `Active` listings. Preserve the table-name capitalization above on case-sensitive MySQL installations.

## Known limitations

- Opening the dashboard can raise an exception while registering its window-close handler. Use **Logout** to close the associated windows.
- Updating an existing customer or property can fail without reselecting images. Property updates with two photos can also fail.
- In Deal History, use a numeric property ID for search. Names and some mobile numbers trigger parsing errors. Apply date and status filters separately.
- Check both dates and the selected status when switching properties on the Deals form. Previous values can remain visible.

## Project layout

- [`src/main/java`](src/main/java) — JavaFX controllers, JDBC connection, configuration and utilities.
- [`src/main/resources`](src/main/resources) — FXML views, per-page stylesheets and images.
- [`Database/schema.sql`](Database/schema.sql) — MySQL setup without account credentials or customer records.
- [`pom.xml`](pom.xml) — build settings, dependencies and JavaFX entry point.
