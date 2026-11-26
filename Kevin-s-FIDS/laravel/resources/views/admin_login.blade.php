<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <h1>Admin Login</h1>
    <form method="POST" action="/admin/login">
        @csrf
        <label for="username">Username/Email: </label>
        <input type="text" id="username" name="username" required>
        <br>
        <label for="password">Password: </label>
        <input type="password" id="password" name="password" required>
        <br>
        <button tupe="submit" class="btn">Sign in</button>
    </form>
</body>
</html>