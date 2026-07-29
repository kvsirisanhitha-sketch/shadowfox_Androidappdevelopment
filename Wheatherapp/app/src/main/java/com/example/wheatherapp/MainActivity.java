package com.example.wheatherapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.wheatherapp.model.WeatherResponse;
import com.example.wheatherapp.network.ApiClient;
import com.example.wheatherapp.network.ApiService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    EditText editCity;
    Button btnSearch;
    TextView txtTemperature, txtHumidity, txtWind, txtWeather;

    String API_KEY = "7153c004c11fb42c518a7bcaabc99e2e";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editCity = findViewById(R.id.editCity);
        btnSearch = findViewById(R.id.btnSearch);

        txtTemperature = findViewById(R.id.txtTemperature);
        txtHumidity = findViewById(R.id.txtHumidity);
        txtWind = findViewById(R.id.txtWind);
        txtWeather = findViewById(R.id.txtWeather);

        btnSearch.setOnClickListener(v -> {

            String city = editCity.getText().toString().trim();

            if(city.isEmpty()){
                Toast.makeText(MainActivity.this,
                        "Enter city name",
                        Toast.LENGTH_SHORT).show();
            }else{
                getWeather(city);
            }

        });

    }

    private void getWeather(String city){

        ApiService apiService =
                ApiClient.getClient().create(ApiService.class);

        Call<WeatherResponse> call =
                apiService.getWeather(city, API_KEY, "metric");

        call.enqueue(new Callback<WeatherResponse>() {
            @Override
            public void onResponse(Call<WeatherResponse> call,
                                   Response<WeatherResponse> response) {

                if(response.isSuccessful() && response.body()!=null){

                    WeatherResponse weather = response.body();

                    txtTemperature.setText(
                            "Temperature : "
                                    + weather.getMain().getTemp()
                                    + " °C");

                    txtHumidity.setText(
                            "Humidity : "
                                    + weather.getMain().getHumidity()
                                    + "%");

                    txtWind.setText(
                            "Wind Speed : "
                                    + weather.getWind().getSpeed()
                                    + " m/s");

                    txtWeather.setText(
                            "Weather : "
                                    + weather.getWeather().get(0).getDescription());

                }else{

                    Toast.makeText(MainActivity.this,
                            "City Not Found",
                            Toast.LENGTH_SHORT).show();

                }

            }

            @Override
            public void onFailure(Call<WeatherResponse> call,
                                  Throwable t) {

                Toast.makeText(MainActivity.this,
                        t.getMessage(),
                        Toast.LENGTH_LONG).show();

            }
        });

    }

}