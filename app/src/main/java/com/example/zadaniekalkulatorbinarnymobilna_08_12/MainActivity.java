package com.example.zadaniekalkulatorbinarnymobilna_08_12;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView textViewWynik;
    Spinner spinnerZ, spinnerNa;
    Button button0, button1, button2, button3, button4, button5, button6, button7, button8, button9, buttonA, buttonB, buttonC, buttonD, buttonE, buttonF;

    Button buttonPrzelicz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        button0 = findViewById(R.id.button2);
        button1 = findViewById(R.id.button3);
        button2 = findViewById(R.id.button4);
        button3 = findViewById(R.id.button5);
        button4 = findViewById(R.id.button6);
        button5 = findViewById(R.id.button7);
        button6 = findViewById(R.id.button8);
        button7 = findViewById(R.id.button9);
        button8 = findViewById(R.id.button10);
        button9 = findViewById(R.id.button11);
        buttonA = findViewById(R.id.button12);
        buttonB = findViewById(R.id.button13);
        buttonC = findViewById(R.id.button14);
        buttonD = findViewById(R.id.button15);
        buttonE = findViewById(R.id.button16);
        buttonF = findViewById(R.id.button17);
        textViewWynik = findViewById(R.id.textView);


    }
}