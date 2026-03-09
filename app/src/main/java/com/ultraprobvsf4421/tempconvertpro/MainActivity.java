package com.ultraprobvsf4421.tempconvertpro;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText editTextC, editTextF;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextC = findViewById(R.id.editTextC);
        editTextF = findViewById(R.id.editTextF);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        resultCard = findViewById(R.id.resultCard);
        textResult = findViewById(R.id.textResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performConversion();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void performConversion() {
        String cStr = editTextC.getText().toString().trim();
        String fStr = editTextF.getText().toString().trim();

        if (!cStr.isEmpty() && fStr.isEmpty()) {
            try {
                double c = Double.parseDouble(cStr);
                double f = c * 9/5.0 + 32;
                resultText = String.format(Locale.US, "%.2f °C = %.2f °F", c, f);
            } catch (NumberFormatException e) {
                resultText = "Enter a valid Celsius value!";
            }
        } else if (cStr.isEmpty() && !fStr.isEmpty()) {
            try {
                double f = Double.parseDouble(fStr);
                double c = (f - 32) * 5/9.0;
                resultText = String.format(Locale.US, "%.2f °F = %.2f °C", f, c);
            } catch (NumberFormatException e) {
                resultText = "Enter a valid Fahrenheit value!";
            }
        } else if (!cStr.isEmpty() && !fStr.isEmpty()) {
            resultText = "Fill only one: Celsius OR Fahrenheit.";
        } else {
            resultText = "Enter a value in either Celsius or Fahrenheit.";
        }
        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TempConvertPro Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextC.setText("");
        editTextF.setText("");
        resultText = "";
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}