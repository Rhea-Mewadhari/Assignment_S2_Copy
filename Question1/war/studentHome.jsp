<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Course" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Dashboard - University Portal of Rhea</title>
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

        h1, h2 {
            text-align: center;
            color: #4e54c8;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
            margin-bottom: 40px;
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

        .section {
            margin-top: 40px;
        }

        .form-inline {
            text-align: center;
            margin-bottom: 20px;
        }

        .form-inline input[type="text"] {
            padding: 8px;
            width: 200px;
            border-radius: 6px;
            border: 1px solid #ccc;
        }

        .form-inline button {
            padding: 8px 16px;
            background-color: #4e54c8;
            color: white;
            border: none;
            border-radius: 6px;
            font-weight: bold;
            cursor: pointer;
        }

        .error {
            text-align: center;
            color: red;
            margin-top: 10px;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>Welcome Student</h1>

    <!-- all courses -->
    <div class="section">
        <h2>All Available Courses</h2>
        <%
            List<Course> availableCourses = (List<Course>) request.getAttribute("availableCourses");
            if (availableCourses != null && !availableCourses.isEmpty()) {
        %>
        <table>
            <tr>
                <th>Course Code</th>
                <th>Course Name</th>
                <th>Schedule</th>
                <th>Faculty ID</th>
            </tr>
            <%
                for (Course c : availableCourses) {
            %>
            <tr>
                <td><%= c.getCourseCode() %></td>
                <td><%= c.getCourseName() %></td>
                <td><%= c.getCourseSchedule() %></td>
                <td><%= c.getFacultyId() %></td>
            </tr>
            <% } %>
        </table>
        <% } else { %>
        <p style="text-align:center;">No available courses found.</p>
        <% } %>
    </div>

    <!-- student schedule -->
    <div class="section">
        <h2>Your Course Schedule</h2>

        <form class="form-inline" action="student/viewSchedule" method="post">
            <input type="text" name="studentId" placeholder="Enter your Student ID" required />
            <button type="submit">View Schedule</button>
        </form>

        <%
            List<Course> studentCourses = (List<Course>) request.getAttribute("studentCourses");
            if (studentCourses != null) {
                if (!studentCourses.isEmpty()) {
        %>
        <table>
            <tr>
                <th>Course Code</th>
                <th>Course Name</th>
                <th>Schedule</th>
                <th>Faculty ID</th>
            </tr>
            <%
                for (Course c : studentCourses) {
            %>
            <tr>
                <td><%= c.getCourseCode() %></td>
                <td><%= c.getCourseName() %></td>
                <td><%= c.getCourseSchedule() %></td>
                <td><%= c.getFacultyId() %></td>
            </tr>
            <% } %>
        </table>
        <% 
                } else { 
        %>
            <p style="text-align:center;">You are not enrolled in any courses yet.</p>
        <%
                }
            }

            String error = (String) request.getAttribute("error");
            if (error != null) {
        %>
            <div class="error"><%= error %></div>
        <%
            }
        %>
    </div>
</div>
</body>
</html>