# UniMatch - Setup and Deployment Guide

Follow these step-by-step instructions to run the UniMatch project on your local machine.

## Prerequisites

Ensure you have the following installed on your system:
1. **Java Development Kit (JDK)**: Version 11 or higher.
2. **Apache Tomcat**: Version 9.0 or higher.
3. **MySQL Server**: Version 8.0 or higher.
4. **Maven**: For building the project.
5. An IDE like **IntelliJ IDEA**, **Eclipse**, or **VS Code** (optional but recommended).

---

## Step 1: Database Setup

1. Open your MySQL client (e.g., MySQL Workbench or Command Line).
2. Connect using your root credentials.
3. Locate the `database/schema.sql` file in the project directory.
4. Run the entire script in your MySQL environment.
   - This will create the `unimatch_db` database.
   - It will create 4 tables: `students`, `universities`, `shortlists`, `match_history`.
   - It will automatically insert 50+ real-world universities as seed data.

## Step 2: Configure Database Credentials

1. Open the project in your text editor or IDE.
2. Navigate to `src/main/resources/db.properties` (or edit the static strings directly in `src/main/java/com/unimatch/dao/DatabaseConnection.java`).
3. Ensure the JDBC URL, Username, and Password match your local MySQL configuration:
   ```properties
   db.url=jdbc:mysql://localhost:3306/unimatch_db
   db.username=root
   db.password=root
   ```
   *(Note: The DatabaseConnection class currently has fallback hardcoded values of root/root for ease of testing by recruiters).*

## Step 3: Build the Project using Maven

1. Open a terminal or command prompt.
2. Navigate to the root directory of the project (where `pom.xml` is located).
3. Run the following command to clean and build the `.war` file:
   ```bash
   mvn clean package
   ```
4. Upon successful build, a `UniMatch.war` file will be generated inside the `target/` directory.

## Step 4: Deploy to Apache Tomcat

**Method A: Using an IDE (IntelliJ IDEA Ultimate or Eclipse)**
1. Configure a new Local Tomcat Server run configuration.
2. Add the `UniMatch:war exploded` artifact to deployment.
3. Set the application context to `/` (or `/UniMatch`).
4. Click Run/Debug.

**Method B: Manual Deployment**
1. Locate your Tomcat installation directory.
2. Copy the `target/UniMatch.war` file.
3. Paste it into the `webapps` folder inside the Tomcat directory (e.g., `C:\apache-tomcat-9.0\webapps\`).
4. Start Tomcat by running `bin/startup.bat` (Windows) or `bin/startup.sh` (Mac/Linux).
5. Tomcat will automatically extract the WAR file.

## Step 5: Access the Application

1. Open your web browser.
2. Navigate to: `http://localhost:8080/UniMatch` (or `http://localhost:8080/` depending on your Tomcat configuration).
3. You should see the UniMatch Landing Page.

## Step 6: Testing the Flow

To fully test the application as an Ambitio reviewer:
1. Click **Sign Up** and create a new student account.
2. You will be redirected to **Login**. Enter your credentials.
3. You will arrive at the **Dashboard**. Initially, scores will be average since your profile is empty.
4. Click **Edit Profile** (or go to My Profile).
5. Enter sample academic details (e.g., GPA: 3.8, GRE: 320, Budget: 50000, Preferred Country: USA).
6. Click **Save Profile & Re-Match**.
7. Return to the **Dashboard** and observe how the AI Scoring Engine has updated your recommendations based on your new data.
8. Use the search bar to test the **Trie Autocomplete**.
9. Click **⭐ Shortlist** on a few universities, then navigate to the **Shortlist** tab to add notes.
10. Check 2-3 universities using the checkbox and click **Compare** to view the Chart.js visualization.

## Troubleshooting

- **Database Connection Error (Class Not Found)**: Ensure the `mysql-connector-java` dependency is properly loaded by Maven.
- **Access Denied for user 'root'**: Double-check your MySQL password in `DatabaseConnection.java`.
- **404 Not Found**: Ensure the URL matches your Tomcat deployment context path (sometimes it deploys to `/UniMatch-1.0-SNAPSHOT` if not configured otherwise in Tomcat).
