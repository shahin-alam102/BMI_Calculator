package com.voxo.bmitracker;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "bmi_history")
public class BMIEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private double weight;
    private double height;
    private double bmi;
    private String category;
    private long timestamp;

    // Constructor
    public BMIEntity(double weight, double height, double bmi, String category, long timestamp) {
        this.weight = weight;
        this.height = height;
        this.bmi = bmi;
        this.category = category;
        this.timestamp = timestamp;
    }

    // Getter
    public int getId() { return id; }
    public double getWeight() { return weight; }
    public double getHeight() { return height; }
    public double getBmi() { return bmi; }
    public String getCategory() { return category; }
    public long getTimestamp() { return timestamp; }

    // Setter
    public void setId(int id) { this.id = id; }
    public void setWeight(double weight) { this.weight = weight; }
    public void setHeight(double height) { this.height = height; }
    public void setBmi(double bmi) { this.bmi = bmi; }
    public void setCategory(String category) { this.category = category; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}