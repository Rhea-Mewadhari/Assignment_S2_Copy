<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Faculty Login - University Portal of Rhea</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(to right, #4e54c8, #8f94fb);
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
            margin-bottom: 30px;
        }

        label {
            display: block;
            font-weight: bold;
            margin: 10px 0 5px;
        }

        input[type="text"],
        input[type="password"] {
            width: 100%;
            padding: 10px;
            font-size: 14px;
            border-radius: 6px;
            border: 1px solid #ccc;
            margin-bottom: 15px;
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
        }

        .submit-btn:hover {
            background-color: #3b3fc1;
        }

        .error {
            color: red;
            margin-top: 10px;
            text-align: center;
            display: <%= (request.getAttribute("error") != null) ? "block" : "none" %>;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Welcome Faculty</h1>

        <form action="login" method="post">
            <input type="hidden" name="role" value="1" />
            <label for="email">Email:</label>
            <input type="text" name="email" id="email" required />

            <label for="password">Password:</label>
            <input type="password" name="password" id="password" required />

            <button type="submit" class="submit-btn">Login</button>

            <div class="error">
                <%= (request.getAttribute("error") != null) ? request.getAttribute("error") : "" %>
            </div>
        </form>
    </div>
</body>
</html>