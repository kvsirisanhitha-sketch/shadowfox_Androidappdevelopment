package com.example.fittrack;
import android.widget.Toast;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.fittrack.model.FitnessData;

import java.util.ArrayList;
import android.content.Intent;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    TextView tvSteps;
    TextView tvCalories;
    TextView tvDuration;

    ProgressBar progressSteps;

    TextView tvPercentage;
    TextView tvGoalStatus;

    TextView tvAverageSteps;
    TextView tvAverageCalories;
    TextView tvBestDay;
    TextView tvTotalDuration;

    Button btnProfile;
    Button btnReport;
    Button btnAbout;
    Button btnTips;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Views
        tvSteps = findViewById(R.id.tvSteps);
        tvCalories = findViewById(R.id.tvCalories);
        tvDuration = findViewById(R.id.tvDuration);

        progressSteps = findViewById(R.id.progressSteps);

        tvPercentage = findViewById(R.id.tvPercentage);
        tvGoalStatus = findViewById(R.id.tvGoalStatus);

        tvAverageSteps = findViewById(R.id.tvAverageSteps);
        tvAverageCalories = findViewById(R.id.tvAverageCalories);
        tvBestDay = findViewById(R.id.tvBestDay);
        tvTotalDuration = findViewById(R.id.tvTotalDuration);

        btnProfile = findViewById(R.id.btnProfile);
        btnReport = findViewById(R.id.btnReport);
        btnAbout = findViewById(R.id.btnAbout);
        btnTips = findViewById(R.id.btnTips);

        // Open Profile Screen
        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    ProfileActivity.class
            );
            startActivity(intent);
        });

        btnReport.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            ReportActivity.class
                    );

            startActivity(intent);

        });

        // Read CSV Data
        ArrayList<FitnessData> data = CSVReader.readCSV(this);

        if (!data.isEmpty()) {

            FitnessData fitnessData = data.get(0);

            // Today's Data
            tvSteps.setText(
                    String.valueOf(fitnessData.getSteps())
            );

            tvCalories.setText(
                    "Calories : "
                            + fitnessData.getCalories()
                            + " kcal"
            );

            tvDuration.setText(
                    "Workout Duration : "
                            + fitnessData.getDuration()
                            + " mins"
            );

            // Daily Goal
            int goal = 10000;

            int percentage =
                    (fitnessData.getSteps() * 100) / goal;

            progressSteps.setProgress(percentage);

            tvPercentage.setText(
                    percentage + "% Completed"
            );

            if (fitnessData.getSteps() >= goal) {

                tvGoalStatus.setText("Goal Completed!");

                Toast.makeText(
                        MainActivity.this,
                        "Congratulations! Daily Goal Achieved.",
                        Toast.LENGTH_LONG
                ).show();
                AlertDialog.Builder builder =
                        new AlertDialog.Builder(MainActivity.this);

                builder.setTitle("Congratulations!");

                builder.setMessage(
                        "You have completed your daily fitness goal."
                );

                builder.setPositiveButton(
                        "OK",
                        (dialog, which) -> dialog.dismiss()
                );

                builder.show();

            } else {

                tvGoalStatus.setText("Keep Going!");

            }

            // Weekly Analytics
            int totalSteps = 0;
            int totalCalories = 0;
            int totalDuration = 0;

            int maxSteps = 0;
            String bestDay = "";

            for (FitnessData item : data) {

                totalSteps += item.getSteps();
                totalCalories += item.getCalories();
                totalDuration += item.getDuration();

                if (item.getSteps() > maxSteps) {
                    maxSteps = item.getSteps();
                    bestDay = item.getDate();
                }
            }

            int averageSteps = totalSteps / data.size();
            int averageCalories = totalCalories / data.size();

            tvAverageSteps.setText(
                    "Average Steps : " + averageSteps
            );

            tvAverageCalories.setText(
                    "Average Calories : "
                            + averageCalories + " kcal"
            );

            tvBestDay.setText(
                    "Best Performance Day : " + bestDay
            );

            tvTotalDuration.setText(
                    "Total Weekly Duration : "
                            + totalDuration + " mins"
            );
        }
    }
}