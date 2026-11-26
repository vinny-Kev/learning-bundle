<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="{{ asset('css/app.css') }}">
    <title>Kevin's FIDS</title>
</head>
<body>
    <header class="site-header">
        <div class="container">
            <h1>Welcome to Kevin's FIDS</h1>
            <p class="lead">A simple Flight Information Display System prototype.</p>
            <div class="actions">
                <button class="btn" onclick="location.href='/flights'">Check Flights</button>
            </div>
        </div>
    </header>

    <main class="container">
        <h1>Welcome to Kevin's Flight Information Display System (FIDS)</h1>
        <p> README is accessible here: <a href="https://github.com/vinny-Kev/laravel-fids/blob/main/README.md">https://github.com/vinny-Kev/laravel-fids/blob/main/README.md</a></p>
        <p>This is a simple prototype of a Flight Information Display System (FIDS) built with Laravel. Use the button above to navigate to the flights page and see the latest flight information.</p>
    </main>

    <footer class="site-footer">
        <div class="container">Kevin's FIDS — demo UI</div>
    </footer>

</body>
</html>