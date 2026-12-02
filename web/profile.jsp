<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.csc584.model.ProfileBean, com.csc584.util.HtmlUtil"%>
<%
    ProfileBean p = (ProfileBean) request.getAttribute("profile");
    if (p == null) {
        response.sendRedirect(request.getContextPath() + "/ProfileServlet");
        return;
    }
    String message = (String) request.getAttribute("message");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Profile - Student Profile Manager</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<header class="topbar"><div class="inner">
    <a class="brand" href="index.html">Student Profile Manager</a>
    <nav><a href="index.html" class="">Add profile</a><a href="ProfileServlet" class="">View profiles</a></nav>
</div></header>
<main class="container">
    <h1><%= HtmlUtil.esc(p.getName()) %></h1>
    <p class="lead">Student profile</p>
    <% if (message != null) { %>
        <div class="alert ok"><%= HtmlUtil.esc(message) %></div>
    <% } %>
    <div class="card narrow">
        <dl class="detail">
            <dt>Student ID</dt><dd><%= HtmlUtil.esc(p.getStudentID()) %></dd>
            <dt>Name</dt><dd><%= HtmlUtil.esc(p.getName()) %></dd>
            <dt>Programme</dt><dd><%= HtmlUtil.esc(p.getProgramme()) %></dd>
            <dt>Email</dt><dd><%= HtmlUtil.esc(p.getEmail()) %></dd>
            <dt>Hobbies</dt><dd><%= HtmlUtil.esc(p.getHobbies()) %></dd>
            <dt>Introduction</dt><dd><%= HtmlUtil.esc(p.getIntroduction()) %></dd>
        </dl>
        <div class="actions">
            <a class="btn" href="ProfileServlet?action=edit&id=<%= java.net.URLEncoder.encode(p.getStudentID(), "UTF-8") %>">Edit profile</a>
            <form class="inline" action="ProfileServlet" method="POST"
                  onsubmit="return confirm('Delete this profile?');">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= HtmlUtil.esc(p.getStudentID()) %>">
                <button type="submit" class="btn danger">Delete profile</button>
            </form>
            <a class="btn secondary" href="ProfileServlet">View all profiles</a>
            <a class="btn secondary" href="index.html">Add another</a>
        </div>
    </div>
</main>
</body>
</html>
