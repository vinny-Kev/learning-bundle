<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="{{ asset('css/app.css') }}">
    <title>Kevin's FIDS — Flights</title>
</head>
<body>
    <header class="site-header">
        <div class="container">
            <h1>Flight Information Display System (FIDS)</h1>
            <p class="lead">Latest flight information.</p>
            <div class="actions">
                <button class="btn" onclick="location.href='/'">Go to Home</button>
            </div>
        </div>
    </header>

    <main class="container">
        <section class="card flights-table">
            <h2>Flights</h2>
            <div class="table-wrap">
            <table>
                <thead>
                    <tr>
                        <th>Callsign</th>
                        <th>ICAO24</th>
                        <th>Origin</th>
                        <th>Time</th>
                    </tr>
                </thead>
                <tbody>
                    @forelse($flights as $f)
                    <tr>
                        <td>{{ $f['callsign'] ?? 'N/A'}}</td>
                        <td class="mono">{{ $f['icao24'] ?? 'N/A'}}</td>
                        <td>{{ $f['origin'] ?? 'N/A'}}</td>
                        <td>{{ $f['time'] ?? 'N/A'}}</td>
                    </tr>
                    @empty
                    <tr><td colspan="4">No flight data available.</td></tr>
                    @endforelse
                </tbody>
            </table>
            </div>
        </section>
    </main>

</body>
</html>