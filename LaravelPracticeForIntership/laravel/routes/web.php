<?php

use Illuminate\Support\Facades\Route;
use App\Http\Controllers\FlightController;
/**
 * Web Routes
 * 
 * 
 * 
 * 
 */
Route::get('/', function () {
    return view('home');
});

/** Flight Route */
Route::get('/flights', [FlightController::class, 'index']);

