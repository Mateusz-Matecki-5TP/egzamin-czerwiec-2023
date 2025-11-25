package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RadioButton pocztowka = findViewById(R.id.pocztowka);
        RadioButton list = findViewById(R.id.list);
        RadioButton paczka = findViewById(R.id.paczka);

        TextView textView = findViewById(R.id.textView);
        ImageView imageView = findViewById(R.id.imageView);

        EditText kodPocztowyInput = findViewById(R.id.kodPocztowyInput);

        Button button = findViewById(R.id.button);
        button.setOnClickListener(v -> {
            if (pocztowka.isChecked()) {
                imageView.setImageResource(R.drawable.pocztowka);
                textView.setText("Cena: 1 zł");
            } else if (list.isChecked()) {
                imageView.setImageResource(R.drawable.list);
                textView.setText("Cena: 1,5 zł");
            } else if (paczka.isChecked()) {
                imageView.setImageResource(R.drawable.paczka);
                textView.setText("Cena: 10 zł");
            }
        });

        Button submitButton = findViewById(R.id.button2);
        submitButton.setOnClickListener(v -> {
            String kodPocztowy = kodPocztowyInput.getText().toString().trim();
            if (kodPocztowy.length() != 5) {
                Toast.makeText(this, "Nieprawidłowa liczba cyfr w kodzie pocztowym", Toast.LENGTH_LONG).show();
                return;
            }

            Toast.makeText(this, "Dane przesyłki zostały wprowadzone", Toast.LENGTH_LONG).show();
        });
    }
}