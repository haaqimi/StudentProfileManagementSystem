# Student Profile Management System

**Course:** CSC584 - Individual Assignment 2
**Student Name:** NIK AMIRUL HAQIMI BIN NIK ZAHIRUDDIN
**Student ID:** 2024206986

## Project Description
A web application that stores and manages student profiles in a database. It builds on
Assignment 1 and follows the MVC concept:

| Component | Role |
| --- | --- |
| Model | `ProfileBean.java` (JavaBean), `ProfileDAO.java` (JDBC) |
| View | `index.html`, `profile.jsp`, `viewProfiles.jsp`, `editProfile.jsp`, `error.jsp` |
| Controller | `ProfileServlet.java` |

**Technologies:** HTML, CSS, Java Servlet, JavaBean, JDBC, JSP, Java DB (Apache Derby), NetBeans 8.2, GlassFish 4.1.1

## Implemented Features
- Create a profile through an HTML form (HTTP POST) and save it with JDBC
- Show the saved profile on `profile.jsp`
- List all profiles in a table on `viewProfiles.jsp`
- **Search** profiles by Student ID or name (Option A)
- **Edit** profile information (Option B)
- **Delete** a profile with a confirmation prompt (Option C)
- **Filter** profiles by programme and hobby (Option D)
- Duplicate Student ID and empty-field validation, with a clear error page
- Consistent CSS styling across every page

## Database
Database: `StudentProfilesDB` - Table: `Profile` (see `database.sql`)

| Field | Type |
| --- | --- |
| studentID (PK) | VARCHAR(20) |
| name | VARCHAR(100) |
| programme | VARCHAR(100) |
| email | VARCHAR(100) |
| hobbies | VARCHAR(255) |
| introduction | VARCHAR(500) |

## How to Run
1. Open the project in NetBeans 8.2 (File > Open Project).
2. Services tab > Databases > Java DB > **Start Server**.
3. Create a database `StudentProfilesDB` (user `app`, password `app`), connect to it and run `database.sql`.
4. Make sure the **Java DB Driver** library is added (Project Properties > Libraries).
5. Right-click the project > **Run**. The app opens at `http://localhost:8080/StudentProfileSystem/`.

## Screenshots

![Add profile](screenshots/add-profile.png)
![View profiles](screenshots/view-profiles.png)
![Search and filter](screenshots/search.png)
![Edit profile](screenshots/edit.png)
![Filter profile](screenshots/filter.png)
![Profile-saved profile](screenshots/profile-saved.png)
![Edit 2 profile](screenshots/edit2.png)
