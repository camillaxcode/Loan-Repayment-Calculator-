package com.example.q2;


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText atPrincipal, atRate, atTime;
    private TextView resultView;
    private Button calIntButton, calLoanButton, quitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initializing UI components
        atPrincipal = findViewById(R.id.atPrincipal);
        atRate = findViewById(R.id.atRate);
        atTime = findViewById(R.id.atTime);
        resultView = findViewById(R.id.resultView);
        calIntButton = findViewById(R.id.calIntButton);
        calLoanButton = findViewById(R.id.calLoanButton);
        quitButton = findViewById(R.id.quitButton);

        // Setting up listeners
        calIntButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateSimpleInterest();
            }
        });

        calLoanButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateLoanRepayment();
            }
        });

        quitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();  // Exits the app
            }
        });
    }

    // Method to calculate Simple Interest
    private void calculateSimpleInterest() {
        double principal = Double.parseDouble(atPrincipal.getText().toString());
        double rate = Double.parseDouble(atRate.getText().toString());
        int time = Integer.parseInt(atTime.getText().toString());

        double simpleInterest = (principal * rate * time) / 100;
        resultView.setText("Simple Interest: " + simpleInterest);
    }

    // Method to calculate Loan Repayment
    private void calculateLoanRepayment() {
        double principal = Double.parseDouble(atPrincipal.getText().toString());
        double rate = Double.parseDouble(atRate.getText().toString());
        int time = Integer.parseInt(atTime.getText().toString());

        double simpleInterest = (principal * rate * time) / 100;
        double totalRepayment = principal + simpleInterest;
        resultView.setText("Total Loan Repayment: " + totalRepayment);
    }
}
