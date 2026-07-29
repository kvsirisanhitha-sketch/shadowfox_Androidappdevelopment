package com.example.fittrack.model;

public class FitnessData {

    private String date;
    private int steps;
    private int calories;
    private int duration;

    public FitnessData(String date, int steps, int calories, int duration) {
        this.date = date;
        this.steps = steps;
        this.calories = calories;
        this.duration = duration;
    }

    public String getDate() {
        return date;
    }

    public int getSteps() {
        return steps;
    }

    public int getCalories() {
        return calories;
    }

    public int getDuration() {
        return duration;
    }
}