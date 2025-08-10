<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>University Portal of Rhea</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(to right, #4e54c8, #8f94fb);
            color: #333;
            margin: 0;
            padding: 0;
        }

        .container {
            max-width: 500px;
            margin: 80px auto;
            background: #fff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.15);
        }

        h1 {
            text-align: center;
            color: #4e54c8;
            margin-bottom: 20px;
        }

        label {
            display: block;
            font-weight: bold;
            margin-bottom: 10px;
        }

        .roles {
            display: flex;
            justify-content: space-between;
            margin-bottom: 20px;
        }

        .role-option {
            font-weight: normal;
        }

        .submit-btn {
            width: 100%;
            padding: 12px;
            background-color: #4e54c8;
            color: white;
            font-size: 16px;
            font-weight: bold;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            transition: background-color 0.3s;
        }

        .submit-btn:hover {
            background-color: #3b3fc1;
        }

        .error {
            color: red;
            margin-top: 10px;
            text-align: center;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Welcome to University Portal of Rhea</h1>

        <form action="login" method="post">
            <label>Please select your role:</label>
            <div class="roles">
                <label class="role-option">
                    <input type="radio" name="role" value="1" required /> Faculty
                </label>
                <label class="role-option">
                    <input type="radio" name="role" value="2" required /> Student
                </label>
            </div>

            <!-- These will be shown after selecting role via JavaScript or navigation -->
            <div style="text-align:center;">
                <button type="submit" class="submit-btn">Continue</button>
            </div>
        </form>

        <%
            String error = (String) request.getAttribute("error");
            if (error != null) {
        %>
            <div class="error"><%= error %></div>
        <%
            }
        %>
    </div>
</body>
</html>