package com.example.palindromeapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText getnum;
    Button check;
    TextView lbldisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        getnum = findViewById(R.id.getnum);
        check = findViewById(R.id.check);
        lbldisplay = findViewById(R.id.lbldisplay);

        check.setOnClickListener(v -> {

            String str = getnum.getText().toString().trim();

            if (str.isEmpty()) {
                lbldisplay.setText("Please enter a number");
                Toast.makeText(this, "Enter a number", Toast.LENGTH_SHORT).show();
                return;
            }

            int num = Integer.parseInt(str);
            int original = num;
            int reverse = 0;

            // Reverse the number
            while (num > 0) {
                int digit = num % 10;
                reverse = reverse * 10 + digit;
                num = num / 10;
            }

            // Check Palindrome
            if (original == reverse) {
                lbldisplay.setText(original + " is a Palindrome Number");
            } else {
                lbldisplay.setText(original + " is NOT a Palindrome Number");
            }
        });
    }
}