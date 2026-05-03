package com.voxo.bmitracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etWeight, etHeight;
    private Button btnCalculate;
    private Button btnViewHistory;
    private TextView tvBMIResult, tvCategory;
    private BMIDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ডাটাবেজ ইনিশিয়ালাইজ
        database = BMIDatabase.getInstance(this);

        etWeight = findViewById(R.id.etWeight);
        etHeight = findViewById(R.id.etHeight);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnViewHistory = findViewById(R.id.btnViewHistory);
        tvBMIResult = findViewById(R.id.tvBMIResult);
        tvCategory = findViewById(R.id.tvCategory);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBMI();
            }
        });


        btnViewHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, HistoryActivity.class);
                startActivity(intent);
            }
        });
    }

    private void calculateBMI() {
        String weightStr = etWeight.getText().toString().trim();
        String heightStr = etHeight.getText().toString().trim();

        if (weightStr.isEmpty()) {
            etWeight.setError("ওজন দিন");
            etWeight.requestFocus();
            return;
        }

        if (heightStr.isEmpty()) {
            etHeight.setError("উচ্চতা দিন");
            etHeight.requestFocus();
            return;
        }

        try {
            double weight = Double.parseDouble(weightStr);
            double height = Double.parseDouble(heightStr);

            if (weight <= 0 || height <= 0) {
                Toast.makeText(this, "সঠিক ওজন ও উচ্চতা দিন", Toast.LENGTH_SHORT).show();
                return;
            }

            double heightInMeters = height / 100;
            double bmi = weight / (heightInMeters * heightInMeters);
            String bmiText = String.format("%.1f", bmi);
            tvBMIResult.setText(bmiText);

            String category;
            int color;

            if (bmi < 18.5) {
                category = "অপর্যাপ্ত ওজন (Underweight) 📉";
                color = 0xFF2196F3;
            } else if (bmi < 25) {
                category = "স্বাভাবিক ওজন (Normal) ✅";
                color = 0xFF4CAF50;
            } else if (bmi < 30) {
                category = "অধিক ওজন (Overweight) ⚠️";
                color = 0xFFFF9800;
            } else {
                category = "স্থূলকায় (Obese) ❌";
                color = 0xFFF44336;
            }

            tvCategory.setText(category);
            tvCategory.setTextColor(color);

            // 🔥 ডাটাবেজে সেভ করা (নতুন অংশ)
            saveToDatabase(weight, height, bmi, category);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "সঠিক সংখ্যা দিন", Toast.LENGTH_SHORT).show();
        }
    }

    // ডাটাবেজে BMI সেভ করার মেথড
    private void saveToDatabase(double weight, double height, double bmi, String category) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                BMIEntity entity = new BMIEntity(weight, height, bmi, category, System.currentTimeMillis());
                database.bmiDao().insert(entity);

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(MainActivity.this, "BMI ইতিহাসে সেভ হয়েছে ✅", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        }).start();
    }
}