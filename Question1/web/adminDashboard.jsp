<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="model.Course" %>
<%@ page import="model.Faculty" %>
<%@ page import="model.Student" %>
<%
    String activeTab = (String) request.getAttribute("activeTab");
    if (activeTab == null) activeTab = "courses"; // default
%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(to right, #4e54c8, #8f94fb);
            margin: 0;
            padding: 0;
        }

        .container {
            max-width: 1100px;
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

        .tabs {
            display: flex;
            justify-content: space-around;
            margin-bottom: 20px;
        }

        .tab {
            padding: 10px 20px;
            background: #ccc;
            cursor: pointer;
            border-radius: 6px 6px 0 0;
        }

        .tab.active {
            background: #4e54c8;
            color: white;
        }

        .tab-content {
            display: none;
        }

        .tab-content.active {
            display: block;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin: 20px 0;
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
            padding: 6px;
            border: 1px solid #ccc;
            border-radius: 5px;
            width: 90%;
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

        .msg, .error {
            text-align: center;
            font-weight: bold;
            margin-bottom: 20px;
        }

        .msg { color: green; }
        .error { color: red; }
        
        .tab.active {
		    background: #4e54c8;
		    color: white;
		    font-weight: bold;
		    box-shadow: inset 0 -3px 0 #3b3fc1;
		}
		
		 a{
        
        	text-decoration: none;
        	color: #4e54c8;
        }
       
    </style>
</head>
<body>
<div class="container">
    <h1>Admin Dashboard</h1>

    <div class="tabs">
	    <a class="tab <%= "courses".equals(activeTab) ? "active" : "" %>" href="${pageContext.request.contextPath}/admin/courses" id="courses-tab">Courses</a>
	    <a class="tab <%= "faculty".equals(activeTab) ? "active" : "" %>" href="${pageContext.request.contextPath}/admin/faculty" id="faculty-tab">Faculty</a>
	    <a class="tab <%= "students".equals(activeTab) ? "active" : "" %>" href="${pageContext.request.contextPath}/admin/students" id="students-tab">Students</a>
	</div>

    <%-- Course Tab --%>
    <div class="tab-content <%= "courses".equals(activeTab) ? "active" : "" %>" id="courses">
        <h2>Manage Courses</h2>

        <form method="post" action="${pageContext.request.contextPath}/admin/courses?action=add">
            <table>
                <tr>
                    <th>Course Name</th>
                    <th>Course Code</th>
                    <th>Schedule</th>
                    <th>Faculty ID</th>
                    <th>Action</th>
                </tr>
                <tr>
                    <td><input type="text" name="courseName" required /></td>
                    <td><input type="text" name="courseCode" required /></td>
                    <td><input type="text" name="courseSchedule" required /></td>
                    <td><input type="number" name="facultyId" required /></td>
                    <td><button type="submit" class="submit-btn">Add Course</button></td>
                </tr>
            </table>
        </form>

        <% List<Course> allCourses = (List<Course>) request.getAttribute("allCourses");
           if (allCourses != null && !allCourses.isEmpty()) {
        %>
        <table>
            <tr>
                <th>Course ID</th>
                <th>Course Name</th>
                <th>Course Code</th>
                <th>Schedule</th>
                <th>Faculty ID</th>
                <th>Action</th>
            </tr>
            <% for (Course course : allCourses) { %>
            <tr>
                <td><%= course.getCourseId() %></td>
                <td><%= course.getCourseName() %></td>
                <td><%= course.getCourseCode() %></td>
                <td><%= course.getCourseSchedule() %></td>
                <td><%= course.getFacultyId() %></td>
                <td>
                    <form method="post" action="${pageContext.request.contextPath}/admin/courses">
                        <input type="hidden" name="courseId" value="<%= course.getCourseId() %>" />
                        <input type="hidden" name="action" value="delete" />
                        <button type="submit" class="submit-btn">Delete</button>
                    </form>
                </td>
            </tr>
            <% } %>
        </table>
        <% } else { %>
            <p>No courses available.</p>
        <% } %>
    </div>

    <%-- faculty--%>
    <div class="tab-content <%= "faculty".equals(activeTab) ? "active" : "" %>" id="faculty">
    <h2>Manage Faculty</h2>

    <!-- Add Faculty Form -->
    <form method="post" action="${pageContext.request.contextPath}/admin/faculty">
        <input type="hidden" name="action" value="add" />
	        <table>
	            <tr>
	                <th>First Name</th>
	                <th>Last Name</th>
	                <th>Email</th>
	                <th>Password</th>
	                <th>Role ID</th>
	                <th>Action</th>
	            </tr>
	            <tr>
	                <td><input type="text" name="firstName" required /></td>
	                <td><input type="text" name="lastName" required /></td>
	                <td><input type="email" name="email" required /></td>
	                <td><input type="password" name="password" required /></td>
	                <td><input type="number" name="roleId" min="1" max="2" required /></td>
	                <td><button type="submit" class="submit-btn">Add</button></td>
	            </tr>
	        </table>
	    </form>
	
	    <%
	        List<Faculty> allFaculty = (List<Faculty>) request.getAttribute("allFaculty");
	        if (allFaculty != null && !allFaculty.isEmpty()) {
	    %>
	
	    <!-- Faculty Table -->
	    <table>
	        <tr>
	            <th>Faculty ID</th>
	            <th>First Name</th>
	            <th>Last Name</th>
	            <th>Email</th>
	            <th>Role ID</th>
	            <th>Update</th>
	            <th>Delete</th>
	        </tr>
	
	        <% for (Faculty f : allFaculty) { %>
	        <tr>
	            <!-- Update Form -->
	            <form method="post" action="${pageContext.request.contextPath}/admin/faculty">
	                <td><%= f.getFacultyId() %></td>
	                <td><input type="text" name="firstName" value="<%= f.getFirstName() %>" required /></td>
	                <td><input type="text" name="lastName" value="<%= f.getLastName() %>" required /></td>
	                <td><input type="email" name="email" value="<%= f.getEmail() %>" required /></td>
	                <td><input type="number" name="roleId" value="<%= f.getRoleId() %>" min="1" max="2" required /></td>
	                <td>
	                    <input type="hidden" name="facultyId" value="<%= f.getFacultyId() %>" />
	                    <input type="hidden" name="action" value="update" />
	                    <button type="submit" class="submit-btn">Save</button>
	                </td>
	            </form>
	
	            <!-- Delete Form -->
	            <form method="post" action="${pageContext.request.contextPath}/admin/faculty">
	                <input type="hidden" name="facultyId" value="<%= f.getFacultyId() %>" />
	                <input type="hidden" name="action" value="delete" />
	                <td>
	                    <button type="submit" class="submit-btn" onclick="return confirm('Delete this faculty?');">Delete</button>
	                </td>
	            </form>
	        </tr>
	        <% } %>
	    </table>
	
	    <% } else { %>
	        <p>No faculty records found.</p>
	    <% } %>
	</div>

	<%-- students--%>
    <div class="tab-content <%= "students".equals(activeTab) ? "active" : "" %>" id="students">
    <h2>Manage Students</h2>

    <!-- Add Student Form -->
    <form method="post" action="${pageContext.request.contextPath}/admin/students">
        <input type="hidden" name="action" value="add" />
	        <table>
	            <tr>
	                <th>First Name</th>
	                <th>Last Name</th>
	                <th>Email</th>
	                <th>Password</th>
	                <th>Action</th>
	            </tr>
	            <tr>
	                <td><input type="text" name="firstName" required /></td>
	                <td><input type="text" name="lastName" required /></td>
	                <td><input type="email" name="email" required /></td>
	                <td><input type="password" name="password" required /></td>
	                <td><button type="submit" class="submit-btn">Add Student</button></td>
	            </tr>
	        </table>
	    </form>
	
	    <%-- Student Table --%>
	    <%
	        List<Student> allStudents = (List<Student>) request.getAttribute("allStudents");
	        Map<Integer, List<Course>> enrollments = (Map<Integer, List<Course>>) request.getAttribute("studentEnrollments");
	    %>
	
	    <% if (allStudents != null && !allStudents.isEmpty()) { %>
	    <table>
	        <tr>
	            <th>Student ID</th>
	            <th>Name</th>
	            <th>Email</th>
	            <th>Edit</th>
	            <th>Delete</th>
	        </tr>
	        <% for (Student s : allStudents) { %>
	        <tr>
	            <form method="post" action="${pageContext.request.contextPath}/admin/students">
	                <td><%= s.getStudentId() %></td>
	                <td>
	                    <input type="text" name="firstName" value="<%= s.getFirstName() %>" required />
	                    <input type="text" name="lastName" value="<%= s.getLastName() %>" required />
	                </td>
	                <td><input type="email" name="email" value="<%= s.getEmail() %>" required /></td>
	                <td>
	                    <input type="hidden" name="studentId" value="<%= s.getStudentId() %>" />
	                    <input type="hidden" name="action" value="update" />
	                    <button type="submit" class="submit-btn">Save</button>
	                </td>
	            </form>
	            <form method="post" action="${pageContext.request.contextPath}/admin/students">
	                <input type="hidden" name="studentId" value="<%= s.getStudentId() %>" />
	                <input type="hidden" name="action" value="delete" />
	                <td>
	                    <button type="submit" class="submit-btn" onclick="return confirm('Delete this student?');">Delete</button>
	                </td>
	            </form>
	        </tr>
	        <% } %>
	    </table>
	
	    <!-- Enrollment Table -->
	    <h2>Enrollments</h2>
	    <table>
	        <tr>
	            <th>Student</th>
	            <th>Enrolled Courses</th>
	            <th>Enroll in Course</th>
	            <th>Unenroll from Course</th>
	        </tr>
	        <% for (Student s : allStudents) {
	            List<Course> studentCourses = enrollments.get(s.getStudentId());
	        %>
	        <tr>
	            <td><%= s.getFirstName() %> <%= s.getLastName() %></td>
	            <td>
	                <% if (studentCourses != null && !studentCourses.isEmpty()) {
	                    for (Course c : studentCourses) { %>
	                        <div><%= c.getCourseCode() %> - <%= c.getCourseName() %></div>
	                <% } } else { %>
	                    <div>None</div>
	                <% } %>
	            </td>
	            <td>
	                <form method="post" action="${pageContext.request.contextPath}/admin/students">
	                    <input type="hidden" name="action" value="enroll" />
	                    <input type="hidden" name="studentId" value="<%= s.getStudentId() %>" />
	                    <input type="number" name="courseId" placeholder="Course ID" required />
	                    <button type="submit" class="submit-btn">Enroll</button>
	                </form>
	            </td>
	            <td>
	                <form method="post" action="${pageContext.request.contextPath}/admin/students">
	                    <input type="hidden" name="action" value="unenroll" />
	                    <input type="hidden" name="studentId" value="<%= s.getStudentId() %>" />
	                    <input type="number" name="courseId" placeholder="Course ID" required />
	                    <button type="submit" class="submit-btn">Unenroll</button>
	                </form>
	            </td>
	        </tr>
	        <% } %>
	    </table>
	
	    <% } else { %>
	        <p>No students available.</p>
	    <% } %>
	</div>

</div>
</body>
</html>