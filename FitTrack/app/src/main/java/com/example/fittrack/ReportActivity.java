package com.example.fittrack;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fittrack.model.FitnessData;

import java.util.ArrayList;

public class ReportActivity extends AppCompatActivity {

    TextView tvTotalSteps;
    TextView tvTotalCalories;
    TextView tvAverageSteps;
    TextView tvBestDay;
    TextView tvDuration;
    TextView tvFitnessRating;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        // Initialize all TextViews

        tvTotalSteps = findViewById(R.id.tvTotalSteps);
        tvTotalCalories = findViewById(R.id.tvTotalCalories);
        tvAverageSteps = findViewById(R.id.tvAverageSteps);
        tvBestDay = findViewById(R.id.tvBestDay);
        tvDuration = findViewById(R.id.tvDuration);
        tvFitnessRating = findViewById(R.id.tvFitnessRating);

        // Read CSV data

        ArrayList<FitnessData> data = CSVReader.readCSV(this);

        int totalSteps = 0;
        int totalCalories = 0;
        int totalDuration = 0;

        int maxSteps = 0;
        String bestDay = "";

        // Calculate totals

        for (FitnessData item : data) {

            totalSteps += item.getSteps();
            totalCalories += item.getCalories();
            totalDuration += item.getDuration();

            if (item.getSteps() > maxSteps) {
                maxSteps = item.getSteps();
                bestDay = item.getDate();
            }
        }

        // Calculate average steps

        int averageSteps = totalSteps / data.size();

        // Display the results

        tvTotalSteps.setText(
                "Total Weekly Steps : " + totalSteps
        );

        tvTotalCalories.setText(
                "Total Calories Burned : "
                        + totalCalories + " kcal"
        );

        tvAverageSteps.setText(
                "Average Steps : " + averageSteps
        );

        tvBestDay.setText(
                "Best Performance Day : " + bestDay
        );

        tvDuration.setText(
                "Total Workout Duration : "
                        + totalDuration + " mins"
        );

        // Fitness Rating

        String rating;

        if (averageSteps >= 10000) {

            rating = "Excellent";

        } else if (averageSteps >= 7000) {

            rating = "Good";

        } else {

            rating = "Needs Improvement";
        }

        tvFitnessRating.setText(
                "Fitness Rating : " + rating
        );
    }
}