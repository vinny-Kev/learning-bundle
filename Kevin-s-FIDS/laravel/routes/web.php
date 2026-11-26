<?php

use Illuminate\Support\Facades\Route;
use App\Http\Controllers\FlightController;
use App\Http\Controllers\AdminAuthController;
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

/** Admin Login Route */
Route::get('/admin/login', function(\Illuminate\Http\Request $request){
    return view('admin_login');
})->name('admin.login.form');

Route::post('/admin/login', [AdminAuthController::class, 'login'])
        ->name('admin.login')
        ->middleware('throttle:6,1');

Route::get('/admin/dashboard', function(){
    return view('admin_dashboard');
})->middleware("auth")->name('admin.dashboard');

Route::post('/admin/logout', [AdminAuthController::class, 'logout'])
        ->name('admin.logout')
        ->middleware('auth');
        