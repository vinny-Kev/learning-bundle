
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
        <section class="filter-button">
            <!--Open a small modal with tickboxes-->
            <button class="btn" onclick="document.getElementById('filterModal').style.display='block'">Filter Flights</button>
        </section>
        <!-- Simple modal (hidden by default) -->
        <div id="filterModal" style="display:none; position:fixed; inset:0; background:rgba(0,0,0,.4); z-index:50;">
          <div style="width:320px; margin:80px auto; background:white; padding:1rem; border-radius:8px;">
            <h3 style="margin-top:0">Filter flights</h3>

            <!-- GET form: submit will reload /flights?origin=United+States -->
            <form method="GET" action="{{ url('/flights') }}">
              <label for="origin">Origin country (partial allowed)</label>
              <input id="origin" name="origin" type="text" placeholder="e.g. United States" value="{{ request('origin') }}" style="width:100%; padding:.5rem; margin:.25rem 0;">

              <div style="display:flex; gap:.5rem; margin-top:.5rem">
                <button type="submit" class="btn">Apply</button>
                <button type="button" class="btn" onclick="document.getElementById('filterModal').style.display='none'">Cancel</button>
                <a href="{{ url('/flights') }}" style="margin-left:auto; align-self:center; color:#0366d6">Clear</a>
              </div>
            </form>
          </div>
        </div>
        <section class="card flights-table">
            <h2>Outgoing Flights</h2>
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
            <div class="pagination">
                @if(isset($flights) && is_object($flights) && method_exists($flights, 'links'))
                    {{ $flights->links() }}
                @endif
            </div>
        </section>
    </main>

</body>
</html>