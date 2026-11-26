<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use GuzzleHttp\Client;
use Illuminate\Support\Facades\Log;

class FlightController extends Controller
{
    public function index(Request $request)
    {

        // dd('controller hit');
        $url = env('FLIGHTS_API_URL');
        $client = new Client(['timeout'=>10.00]);

        ## Temp code for testing to see payload
        // $response = $client -> get( $url, [
        //     'headers' => ['User-Agent' => 'Kevin-FIDS/1.0']
        // ]);

        // $payload = json_decode($response -> getBody()->getContents(), true);
        // return response()->json($payload);
        ## End temp code

        try {
            $response = $client -> get($url, [
                'headers' => ['User-Agent' => 'Kevin-FIDS/1.0']
            ]);
            $payload = json_decode($response ->getBody()-> getContents(), true);
            $states = $payload['states'] ?? [];
            

            $mapped = array_map(function ($s){
                $icao = strtoupper($s[0] ?? '-');
                $callsign = trim($s[1] ?? '');
                if ($callsign ==='') {
                    $callsign = $icao;
                }

                // preferred time position 3, fallback to 4(last_contact)
                $timestamp = $s[3] ?? null;
                if (empty($timestamp) && !empty($s[4] ?? null)) {
                    $timestamp = $s[4];
                }
                $time = $timestamp ? date('Y-m-d H:i:s', (int)$timestamp) : '-';
                return [
                    'icao24' => $icao,
                    'callsign' => $callsign,
                    'origin' => $s[2] ?? '-',
                    'time' => $time,
                ];
            }, $states);
            $flights = array_slice($mapped, 0, 100); // limit to 100 for performance

        } catch (\Throwable $e) {
            dd('error caught');
            Log::error('Flights API error: ' . $e->getMessage());
            $flights = [];
        }
        return view('flights', ['flights' => $flights]);

    }
}