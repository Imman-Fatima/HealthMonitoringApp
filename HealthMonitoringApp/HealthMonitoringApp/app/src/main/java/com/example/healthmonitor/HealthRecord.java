package com.example.healthmonitor;
public class HealthRecord {
    public int id, water, steps; public double sleep; public String date, mood;
    public HealthRecord(int id, String date, int water, int steps, double sleep, String mood) {
        this.id=id; this.date=date; this.water=water; this.steps=steps; this.sleep=sleep; this.mood=mood;
    }
}
