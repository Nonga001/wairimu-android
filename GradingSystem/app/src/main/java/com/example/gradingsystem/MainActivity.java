package com.example.gradingsystem;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText etName, etMaths, etEnglish, etKiswahili, etScience, etSocial;
    TextView tvResult, tvList;
    Button btnCalc, btnSave, btnClear;

    // last calculated result (needed by Save)
    boolean calculated = false;
    String lastLine = "";
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName      = findViewById(R.id.etName);
        etMaths     = findViewById(R.id.etMaths);
        etEnglish   = findViewById(R.id.etEnglish);
        etKiswahili = findViewById(R.id.etKiswahili);
        etScience   = findViewById(R.id.etScience);
        etSocial    = findViewById(R.id.etSocial);
        tvResult    = findViewById(R.id.tvResult);
        tvList      = findViewById(R.id.tvList);
        btnCalc     = findViewById(R.id.btnCalc);
        btnSave     = findViewById(R.id.btnSave);
        btnClear    = findViewById(R.id.btnClear);

        btnCalc.setOnClickListener(v -> calculate());
        btnSave.setOnClickListener(v -> save());
        btnClear.setOnClickListener(v -> clearForm());
    }

    /** Returns the mark in the box, or -1 if empty / not between 0 and 100. */
    private int readMark(EditText et) {
        String s = et.getText().toString().trim();
        if (s.isEmpty()) {
            et.setError("Required");
            return -1;
        }
        int m = Integer.parseInt(s);
        if (m < 0 || m > 100) {
            et.setError("Must be 0 - 100");
            return -1;
        }
        return m;
    }

    private void calculate() {
        String name = etName.getText().toString().trim();
        if (name.isEmpty()) {
            etName.setError("Required");
            return;
        }

        int[] marks = {
                readMark(etMaths), readMark(etEnglish), readMark(etKiswahili),
                readMark(etScience), readMark(etSocial)
        };
        int total = 0;
        for (int m : marks) {
            if (m < 0) return;       // a box was invalid, error already shown
            total += m;
        }

        double average = total / (double) marks.length;
        String grade = gradeFor(average);

        String text = String.format(Locale.US,
                "%s%nTotal: %d / 500%nAverage: %.1f%nGrade: %s (%s)",
                name, total, average, grade, remarkFor(grade));
        tvResult.setText(text);

        lastLine = String.format(Locale.US, "%s - Total %d, Avg %.1f, Grade %s",
                name, total, average, grade);
        calculated = true;
    }

    /** Grading bands: 70-100 A, 60-69 B, 50-59 C, 40-49 D, below 40 E */
    static String gradeFor(double average) {
        if (average >= 70) return "A";
        if (average >= 60) return "B";
        if (average >= 50) return "C";
        if (average >= 40) return "D";
        return "E";
    }

    static String remarkFor(String grade) {
        switch (grade) {
            case "A": return "Excellent";
            case "B": return "Good";
            case "C": return "Average";
            case "D": return "Below average";
            default:  return "Fail";
        }
    }

    private void save() {
        if (!calculated) {
            Toast.makeText(this, "Press Calculate first", Toast.LENGTH_SHORT).show();
            return;
        }
        count++;
        String entry = count + ". " + lastLine;
        if (count == 1) {
            tvList.setText(entry);
        } else {
            tvList.append("\n" + entry);
        }
        clearForm();
    }

    private void clearForm() {
        etName.setText("");
        etMaths.setText("");
        etEnglish.setText("");
        etKiswahili.setText("");
        etScience.setText("");
        etSocial.setText("");
        tvResult.setText("");
        calculated = false;
        etName.requestFocus();
    }
}
