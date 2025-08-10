<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Course" %>
<%@ page import="model.Faculty" %>
<!DOCTYPE html>
<html>
<head>
    <title>Faculty Course Management</title>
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

        .submit-btn, .update-btn {
            padding: 8px 16px;
            background-color: #4e54c8;
            color: white;
            border: none;
            border-radius: 6px;
            font-weight: bold;
            cursor: pointer;
        }

        .submit-btn:hover, .update-btn:hover {
            background-color: #3b3fc1;
        }

        .msg, .error {
            text-align: center;
            font-weight: bold;
            margin-bottom: 20px;
        }

        .msg { color: green; }
        .error { color: red; }

        /* Popup styling */
        .modal {
            display: none;
            position: fixed;
            z-index: 999;
            left: 0;
            top: 0;
            width: 100%;
            height: 100%;
            overflow: auto;
            background: rgba(0, 0, 0, 0.5);
        }

        .modal-content {
            background-color: #fff;
            margin: 10% auto;
            padding: 20px;
            width: 400px;
            border-radius: 10px;
            text-align: center;
        }

        .close {
            float: right;
            font-size: 20px;
            cursor: pointer;
            color: #888;
        }

        .close:hover {
            color: black;
        }

        input {
            margin: 10px 0;
            padding: 8px;
            width: 90%;
        }
    </style>

    <script>
        function openModal(courseId) {
            document.getElementById('modal').style.display = 'block';
            document.getElementById('updateCourseId').value = courseId;
        }

        function closeModal() {
            document.getElementById('modal').style.display = 'none';
        }

        function validateAndSubmit() {
            const schedule = document.getElementById('courseSchedule').value;
            if (!schedule.trim()) {
                alert("Schedule is required.");
                return false;
            }
            document.getElementById('updateForm').submit();
        }
    </script>
</head>
<body>

<div class="container">
    <h1>Faculty Course Management</h1>

    <% 
        String success = (String) request.getAttribute("success");
        String error = (String) request.getAttribute("error");
        Faculty faculty = (Faculty) session.getAttribute("faculty");
    %>

    <% if (success != null) { %>
        <div class="msg"><%= success %></div>
    <% } else if (error != null) { %>
        <div class="error"><%= error %></div>
    <% } %>

    <%
        List<Course> facultyCourses = (List<Course>) request.getAttribute("facultyCourses");

        if (facultyCourses != null && !facultyCourses.isEmpty()) {
    %>
    <table>
        <tr>
            <th>Course ID</th>
            <th>Course Code</th>
            <th>Course Name</th>
            <th>Current Schedule</th>
            <th>Action</th>
        </tr>
        <% for (Course course : facultyCourses) { %>
        <tr>
            <td><%= course.getCourseId() %></td>
            <td><%= course.getCourseCode() %></td>
            <td><%= course.getCourseName() %></td>
            <td><%= course.getCourseSchedule() %></td>
            <td>
                <%-- Allow only if instructor --%>
                <% if (faculty.getRoleId() == 1) { %>
                    <button class="update-btn" onclick="openModal('<%= course.getCourseId() %>')">Update</button>
                <% } else { %>
                    <span style="color: gray;">No Access</span>
                <% } %>
            </td>
        </tr>
        <% } %>
    </table>
    <% } else { %>
        <p style="text-align:center;">No courses assigned to you yet.</p>
    <% } %>
</div>

<!-- Popup -->
<div id="modal" class="modal">
    <div class="modal-content">
        <span class="close" onclick="closeModal()">&times;</span>
        <h3>Update Course</h3>
        <form id="updateForm" method="post" action="${pageContext.request.contextPath}/faculty/courses">
            <input type="hidden" name="courseId" id="updateCourseId" />
            <input type="text" name="courseSchedule" id="courseSchedule" placeholder="New schedule" required />
            <input type="number" name="newFacultyId" placeholder="New Faculty ID (optional)" />
            <br>
            <input type="hidden" name="action" value="update" />
            <button type="button" class="submit-btn" onclick="validateAndSubmit()">OK</button>
        </form>
    </div>
</div>

</body>
</html>