package com.example.questionj;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // (ii) Declare all the widgets
    EditText etNum1, etNum2, etNum3, etAnswer;
    Button btnMax, btnMin, btnNext;

    // values kept so they can be sent to the second activity
    int maximum, minimum;
    boolean computed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // (ii) Bind the widgets to the XML ids
        etNum1   = findViewById(R.id.etNum1);
        etNum2   = findViewById(R.id.etNum2);
        etNum3   = findViewById(R.id.etNum3);
        etAnswer = findViewById(R.id.etAnswer);
        btnMax   = findViewById(R.id.btnMax);
        btnMin   = findViewById(R.id.btnMin);
        btnNext  = findViewById(R.id.btnNext);

        // (iii) Click event: Maximum
        btnMax.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!readInputs()) return;
                etAnswer.setText(String.valueOf(maximum));
            }
        });

        // (iii) Click event: Minimum
        btnMin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!readInputs()) return;
                etAnswer.setText(String.valueOf(minimum));
            }
        });

        // (iv-I) jump to the second activity and (iv-II) send the values
        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!readInputs()) return;
                Intent intent = new Intent(MainActivity.this, second.class);
                intent.putExtra("max", maximum);
                intent.putExtra("min", minimum);
                startActivity(intent);
            }
        });
    }

    // Reads the three integers and works out the max and min.
    // Returns false (with a message) if any box is empty.
    private boolean readInputs() {
        String s1 = etNum1.getText().toString().trim();
        String s2 = etNum2.getText().toString().trim();
        String s3 = etNum3.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty() || s3.isEmpty()) {
            Toast.makeText(this, "Please enter all three numbers", Toast.LENGTH_SHORT).show();
            return false;
        }

        int n1 = Integer.parseInt(s1);
        int n2 = Integer.parseInt(s2);
        int n3 = Integer.parseInt(s3);

        maximum = Math.max(n1, Math.max(n2, n3));
        minimum = Math.min(n1, Math.min(n2, n3));
        computed = true;
        return true;
    }
}
