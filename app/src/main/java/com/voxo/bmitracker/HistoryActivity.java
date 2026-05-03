package com.voxo.bmitracker;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private RecyclerView rvHistory;
    private TextView tvEmpty;
    private BMIDatabase database;
    private HistoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        rvHistory = findViewById(R.id.rvHistory);
        tvEmpty = findViewById(R.id.tvEmpty);

        database = BMIDatabase.getInstance(this);

        rvHistory.setLayoutManager(new LinearLayoutManager(this));

        loadHistory();
    }

    private void loadHistory() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                List<BMIEntity> historyList = database.bmiDao().getAllHistory();

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (historyList.isEmpty()) {
                            tvEmpty.setVisibility(TextView.VISIBLE);
                            rvHistory.setVisibility(RecyclerView.GONE);
                        } else {
                            tvEmpty.setVisibility(TextView.GONE);
                            rvHistory.setVisibility(RecyclerView.VISIBLE);
                            adapter = new HistoryAdapter(historyList);
                            rvHistory.setAdapter(adapter);
                        }
                    }
                });
            }
        }).start();
    }
}