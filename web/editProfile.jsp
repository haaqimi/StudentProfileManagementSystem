<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.csc584.model.ProfileBean, com.csc584.util.HtmlUtil"%>
<%
    ProfileBean p = (ProfileBean) request.getAttribute("profile");
    if (p == null) {
        response.sendRedirect(request.getContextPath() + "/ProfileServlet");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Edit profile - Student Profile Manager</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<header class="topbar"><div class="inner">
    <a class="brand" href="index.html">Student Profile Manager</a>
    <nav><a href="index.html" class="">Add profile</a><a href="ProfileServlet" class="">View profiles</a></nav>
</div></header>
<main class="container">
    <h1>Edit profile</h1>
    <p class="lead">Change the details below and save. The Student ID cannot be changed.</p>
    <div class="card narrow">
        <form action="ProfileServlet" method="POST">
            <input type="hidden" name="action" value="update">

            <label for="studentID">Student ID</label>
            <input type="text" id="studentID" name="studentID" value="<%= HtmlUtil.esc(p.getStudentID()) %>" readonly>

            <label for="name">Full name</label>
            <input type="text" id="name" name="name" maxlength="100" value="<%= HtmlUtil.esc(p.getName()) %>" required>

            <label for="programme">Programme</label>
            <input type="text" id="programme" name="programme" maxlength="100" list="programmeList"
                   value="<%= HtmlUtil.esc(p.getProgramme()) %>" required>
            <datalist id="programmeList">
                <option value="Diploma in Computer Science">
                <option value="Bachelor of Computer Science (Hons.)">
                <option value="Bachelor of Information Systems (Hons.)">
                <option value="Bachelor of Information Technology (Hons.)">
            </datalist>

            <label for="email">Email</label>
            <input type="email" id="email" name="email" maxlength="100" value="<%= HtmlUtil.esc(p.getEmail()) %>" required>

            <label for="hobbies">Hobbies <span class="hint">(separate with commas)</span></label>
            <input type="text" id="hobbies" name="hobbies" maxlength="255" value="<%= HtmlUtil.esc(p.getHobbies()) %>">

            <label for="introduction">Short introduction <span class="hint">(up to 500 characters)</span></label>
            <textarea id="introduction" name="introduction" maxlength="480"><%= HtmlUtil.esc(p.getIntroduction()) %></textarea>

            <div class="actions">
                <button type="submit" class="btn">Save changes</button>
                <a class="btn secondary" href="ProfileServlet?action=view&id=<%= java.net.URLEncoder.encode(p.getStudentID(), "UTF-8") %>">Cancel</a>
            </div>
        </form>
    </div>
</main>
</body>
</html>
