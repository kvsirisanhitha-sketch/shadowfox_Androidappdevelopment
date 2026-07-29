package com.example.fittrack;

import android.os.Bundle;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {
    TextView tvBMI, tvCategory;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_profile);
        tvBMI = findViewById(R.id.tvBMI);
        tvCategory = findViewById(R.id.tvCategory);

// Height in metres
        double height = 1.65;

// Weight in kilograms
        double weight = 58;

// BMI calculation
        double bmi = weight / (height * height);

// Display BMI value
        tvBMI.setText(
                "BMI : " +
                        String.format("%.1f", bmi)
        );

// Determine BMI category
        String category;

        if (bmi < 18.5) {
            category = "Underweight";
        } else if (bmi < 25) {
            category = "Normal Weight";
        } else if (bmi < 30) {
            category = "Overweight";
        } else {
            category = "Obese";
        }

// Display category
        tvCategory.setText(
                "Category : " + category
        );

    }
}