<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, java.net.URLEncoder, com.csc584.model.ProfileBean, com.csc584.util.HtmlUtil"%>
<%
    List<ProfileBean> profiles = (List<ProfileBean>) request.getAttribute("profiles");
    if (profiles == null) {
        response.sendRedirect(request.getContextPath() + "/ProfileServlet");
        return;
    }
    List<String> programmes = (List<String>) request.getAttribute("programmes");
    String keyword = (String) request.getAttribute("keyword");
    String selectedProgramme = (String) request.getAttribute("selectedProgramme");
    String hobby = (String) request.getAttribute("hobby");
    boolean filtered = Boolean.TRUE.equals(request.getAttribute("filtered"));
    String message = (String) request.getAttribute("message");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>All profiles - Student Profile Manager</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<header class="topbar"><div class="inner">
    <a class="brand" href="index.html">Student Profile Manager</a>
    <nav><a href="index.html" class="">Add profile</a><a href="ProfileServlet" class="active">View profiles</a></nav>
</div></header>
<main class="container">
    <h1>Student profiles</h1>
    <p class="lead">Search by Student ID or name, or filter by programme and hobby.</p>

    <% if (message != null) { %>
        <div class="alert ok"><%= HtmlUtil.esc(message) %></div>
    <% } %>

    <form class="filters" action="ProfileServlet" method="GET">
        <div>
            <label for="keyword">Student ID or name</label>
            <input type="text" id="keyword" name="keyword" value="<%= HtmlUtil.esc(keyword) %>">
        </div>
        <div>
            <label for="programme">Programme</label>
            <select id="programme" name="programme">
                <option value="">All programmes</option>
                <% for (String prog : programmes) { %>
                    <option value="<%= HtmlUtil.esc(prog) %>"<%= prog.equals(selectedProgramme) ? " selected" : "" %>><%= HtmlUtil.esc(prog) %></option>
                <% } %>
            </select>
        </div>
        <div>
            <label for="hobby">Hobby</label>
            <input type="text" id="hobby" name="hobby" value="<%= HtmlUtil.esc(hobby) %>">
        </div>
        <div>
            <button type="submit" class="btn">Search</button>
            <% if (filtered) { %><a class="btn secondary" href="ProfileServlet">Reset</a><% } %>
        </div>
    </form>

    <p class="count"><%= profiles.size() %> profile<%= profiles.size() == 1 ? "" : "s" %> found</p>

    <% if (profiles.isEmpty()) { %>
        <div class="card empty">
            <%= filtered ? "No profiles match your search." : "No profiles yet." %>
            <a href="index.html">Add a profile</a>
        </div>
    <% } else { %>
    <div class="table-wrap">
    <table>
        <thead>
            <tr>
                <th>Student ID</th><th>Name</th><th>Programme</th><th>Email</th><th>Hobbies</th><th>Actions</th>
            </tr>
        </thead>
        <tbody>
        <% for (ProfileBean p : profiles) {
               String idParam = URLEncoder.encode(p.getStudentID(), "UTF-8"); %>
            <tr>
                <td><%= HtmlUtil.esc(p.getStudentID()) %></td>
                <td><a href="ProfileServlet?action=view&id=<%= idParam %>"><%= HtmlUtil.esc(p.getName()) %></a></td>
                <td><%= HtmlUtil.esc(p.getProgramme()) %></td>
                <td><%= HtmlUtil.esc(p.getEmail()) %></td>
                <td><%= HtmlUtil.esc(p.getHobbies()) %></td>
                <td class="row-actions">
                    <a class="btn small secondary" href="ProfileServlet?action=edit&id=<%= idParam %>">Edit</a>
                    <form class="inline" action="ProfileServlet" method="POST"
                          onsubmit="return confirm('Delete this profile?');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%= HtmlUtil.esc(p.getStudentID()) %>">
                        <button type="submit" class="btn small danger">Delete</button>
                    </form>
                </td>
            </tr>
        <% } %>
        </tbody>
    </table>
    </div>
    <% } %>
</main>
</body>
</html>
