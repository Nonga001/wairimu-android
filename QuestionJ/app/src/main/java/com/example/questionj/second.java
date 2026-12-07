package com.example.questionj;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

// second.java  (uses second.xml)
public class second extends AppCompatActivity {

    TextView tvMax, tvMin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.second);

        tvMax = findViewById(R.id.tvMax);
        tvMin = findViewById(R.id.tvMin);

        // (iv-II) receive the values sent from the first activity
        Intent intent = getIntent();
        int max = intent.getIntExtra("max", 0);
        int min = intent.getIntExtra("min", 0);

        tvMax.setText("Maximum: " + max);
        tvMin.setText("Minimum: " + min);
    }
}
