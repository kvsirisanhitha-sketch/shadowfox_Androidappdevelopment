package com.example.fittrack;

import android.content.Context;

import com.example.fittrack.model.FitnessData;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class CSVReader {

    public static ArrayList<FitnessData> readCSV(Context context) {

        ArrayList<FitnessData> fitnessList = new ArrayList<>();

        try {

            InputStream inputStream =
                    context.getAssets().open("fitness_data.csv");

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(inputStream)
                    );

            String line;

            // Skip the header row
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                String date = data[0];
                int steps = Integer.parseInt(data[1]);
                int calories = Integer.parseInt(data[2]);
                int duration = Integer.parseInt(data[3]);

                fitnessList.add(
                        new FitnessData(
                                date,
                                steps,
                                calories,
                                duration
                        )
                );
            }

            reader.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        return fitnessList;
    }
}