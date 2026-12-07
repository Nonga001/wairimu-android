package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    TextView tvDisplay, tvExpr;

    String current = "";      // number being typed
    double first = 0;         // left-hand operand
    String op = null;         // pending operator
    boolean justEvaluated = false;

    private final DecimalFormat fmt =
            new DecimalFormat("#.##########", DecimalFormatSymbols.getInstance(Locale.US));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvDisplay = findViewById(R.id.tvDisplay);
        tvExpr    = findViewById(R.id.tvExpr);
    }

    // ---- button handlers (wired with android:onClick in the layout) ----

    public void onDigit(View v) {
        String d = ((Button) v).getText().toString();
        if (justEvaluated) {
            current = "";
            justEvaluated = false;
        }
        if (d.equals(".")) {
            if (current.contains(".")) return;
            if (current.isEmpty()) current = "0";
        } else if (current.equals("0")) {
            current = "";
        }
        current += d;
        refresh();
    }

    public void onOperator(View v) {
        String symbol = ((Button) v).getText().toString();
        if (!current.isEmpty()) {
            if (op != null) {
                Double r = apply(first, Double.parseDouble(current), op);
                if (r == null) { showError(); return; }
                first = r;
            } else {
                first = Double.parseDouble(current);
            }
            current = "";
        } else if (op == null) {
            return;   // nothing typed yet
        }
        justEvaluated = false;
        op = symbol;
        refresh();
    }

    public void onEquals(View v) {
        if (op == null || current.isEmpty()) return;
        Double r = apply(first, Double.parseDouble(current), op);
        if (r == null) { showError(); return; }
        tvExpr.setText(fmt.format(first) + " " + op + " " + current + " =");
        current = fmt.format(r);
        op = null;
        justEvaluated = true;
        tvDisplay.setText(current);
    }

    public void onPercent(View v) {
        if (current.isEmpty()) return;
        current = fmt.format(Double.parseDouble(current) / 100);
        refresh();
    }

    public void onDelete(View v) {
        if (justEvaluated || current.isEmpty()) return;
        current = current.substring(0, current.length() - 1);
        refresh();
    }

    public void onClear(View v) {
        current = "";
        first = 0;
        op = null;
        justEvaluated = false;
        tvExpr.setText("");
        tvDisplay.setText("0");
    }

    // ---- helpers ----

    /** Returns null on divide by zero. */
    private Double apply(double a, double b, String operator) {
        switch (operator) {
            case "+": return a + b;
            case "−": return a - b;
            case "×": return a * b;
            case "÷": return b == 0 ? null : a / b;
        }
        return null;
    }

    private void showError() {
        onClear(null);
        tvDisplay.setText("Error");
    }

    private void refresh() {
        if (op == null) {
            tvExpr.setText("");
        } else {
            tvExpr.setText(fmt.format(first) + " " + op);
        }
        tvDisplay.setText(current.isEmpty() ? (op == null ? "0" : fmt.format(first)) : current);
    }
}
