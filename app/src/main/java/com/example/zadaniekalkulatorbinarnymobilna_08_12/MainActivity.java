package com.example.zadaniekalkulatorbinarnymobilna_08_12;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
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
    int zSystemu = 10, naSystem = 10;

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
        buttonPrzelicz = findViewById(R.id.button18);
        spinnerNa = findViewById(R.id.spinner2);
        spinnerZ = findViewById(R.id.spinner);
        Button[] buttons = new Button[]{button0, button1, button2, button3, button4, button5, button6, button7,
                button8, button9, buttonA, buttonB, buttonC, buttonD, buttonE, buttonF};
        spinnerZ.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                        for(int j = 0; j < 1+2; j++) {
                            buttons[j].setEnabled(true);
                        }
                        for(int j = i + 2; j < buttons.length; j++) {
                            buttons[j].setEnabled(false);
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> adapterView) {

                    }
                }
        );
        spinnerNa.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> adapterView) {

                    }
                }
        );
        for(int i = 0; i < buttons.length; i++) {
            int finalI = i;
            buttons[i].setOnClickListener(
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if(textViewWynik.getText().toString().equals("0")){
                                textViewWynik.setText("");
                            }
                            if(finalI < 10) {
                                textViewWynik.setText(textViewWynik.getText().toString()+finalI);
                            } else {
                                textViewWynik.setText(textViewWynik.getText().toString()+ (char)(finalI+55));
                            }
                        }
                    }
            );
        }
        buttonPrzelicz.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        int liczbaDziesietna = Kalkulator.zamianaNaDziesietny(textViewWynik.getText().toString(), zSystemu);
                        String wynik = Kalkulator.zamianaZSystemuDziesietnego(liczbaDziesietna, naSystem);
                        textViewWynik.setText(wynik);
                    }
                }
        );

    }
}