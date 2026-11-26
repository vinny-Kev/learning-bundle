# FIDS — Flight Information Display System (Internship Project)

Welcome! I just started an internship at GTS Transco Solutions and I'll be working on a simple Flight Information Display System (FIDS).

Project stack
- Laravel (PHP framework)
- PHP
- SQL (MySQL / MariaDB / PostgreSQL — whichever the environment uses)

What I'll be doing
- Implement backend features using Laravel: models, controllers, migrations, and API endpoints.
- Use SQL for data storage and queries (schedules, flights, statuses, gates, etc.).
- Build basic views or APIs to serve a FIDS frontend or display panels.

Getting started (dev notes)
1. Install PHP, Composer, and a local database server.
2. Clone the repo and run `composer install`.
3. Copy `.env.example` to `.env`, configure database credentials, and run `php artisan key:generate`.
4. Run migrations: `php artisan migrate`.
5. Start the dev server: `php artisan serve`.

Plan for now
1. Pull data from FlightStats
2. Make a front-end app.


Assumptions & next steps
- This README is a brief intro for now. I'll expand it with setup details, environment config, and usage docs once the project structure is in place.
- If you need a frontend or WebSocket updates for live FIDS panels, we can add that after the API basics are working.

