<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.csc584.util.HtmlUtil"%>
<%
    String error = (String) request.getAttribute("error");
    if (error == null) {
        error = "Something went wrong.";
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Error - Student Profile Manager</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<header class="topbar"><div class="inner">
    <a class="brand" href="index.html">Student Profile Manager</a>
    <nav><a href="index.html" class="">Add profile</a><a href="ProfileServlet" class="">View profiles</a></nav>
</div></header>
<main class="container">
    <h1>That did not work</h1>
    <div class="alert err"><%= HtmlUtil.esc(error) %></div>
    <div class="actions">
        <a class="btn" href="javascript:history.back()">Go back and fix it</a>
        <a class="btn secondary" href="ProfileServlet">View all profiles</a>
    </div>
</main>
</body>
</html>
