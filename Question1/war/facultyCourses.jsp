<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Course" %>
<!DOCTYPE html>
<html>
<head>
    <title>Faculty Course Management - University Portal of Rhea</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(to right, #4e54c8, #8f94fb);
            margin: 0;
            padding: 0;
        }

        .container {
            max-width: 1000px;
            margin: 50px auto;
            background: #fff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.15);
        }

        h1 {
            text-align: center;
            color: #4e54c8;
            margin-bottom: 30px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 30px;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 12px;
            text-align: center;
        }

        th {
            background-color: #4e54c8;
            color: white;
        }

        input[type="text"], input[type="number"] {
            width: 90%;
            padding: 6px;
            border-radius: 5px;
            border: 1px solid #ccc;
        }

        .submit-btn {
            padding: 8px 16px;
            background-color: #4e54c8;
            color: white;
            border: none;
            border-radius: 6px;
            font-weight: bold;
            cursor: pointer;
        }

        .submit-btn:hover {
            background-color: #3b3fc1;
        }

        .msg {
            text-align: center;
            font-weight: bold;
            color: green;
            margin-bottom: 20px;
        }

        .error {
            text-align: center;
            font-weight: bold;
            color: red;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>Faculty Course Management</h1>

    <%
        String success = (String) request.getAttribute("success");
        String error = (String) request.getAttribute("error");

        if (success != null) {
    %>
        <div class="msg"><%= success %></div>
    <% } else if (error != null) { %>
        <div class="error"><%= error %></div>
    <% } %>

    <%
        List<Course> facultyCourses = (List<Course>) request.getAttribute("facultyCourses");

        if (facultyCourses != null && !facultyCourses.isEmpty()) {
    %>
    <form method="post" action="faculty/courses">
        <table>
            <tr>
                <th>Course ID</th>
                <th>Course Code</th>
                <th>Course Name</th>
                <th>Current Schedule</th>
                <th>Update Schedule</th>
                <th>Reassign Faculty ID<br/><small>(optional)</small></th>
                <th>Action</th>
            </tr>
            <% for (Course course : facultyCourses) { %>
            <tr>
                <td><%= course.getCourseId() %></td>
                <td><%= course.getCourseCode() %></td>
                <td><%= course.getCourseName() %></td>
                <td><%= course.getCourseSchedule() %></td>
                <td>
                    <input type="text" name="courseSchedule" placeholder="New schedule" required />
                </td>
                <td>
                    <input type="number" name="newFacultyId" placeholder="New faculty ID (optional)" />
                </td>
                <td>
                    <input type="hidden" name="courseId" value="<%= course.getCourseId() %>" />
                    <button type="submit" class="submit-btn">Update</button>
                </td>
            </tr>
            <% } %>
        </table>
    </form>
    <% } else { %>
        <p style="text-align:center;">No courses assigned to you yet.</p>
    <% } %>
</div>
</body>
</html>