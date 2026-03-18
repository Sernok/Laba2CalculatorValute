package com.example.valutecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText editTextAmount;
    private Spinner spinnerFrom, spinnerTo;
    private Button buttonConvert;
    private TextView textViewResult;

    // Список валют
    private String[] currencies = {"USD", "EUR", "RUB", "GBP", "JPY", "CNY"};

    // Курсы валют относительно USD (базовая валюта)
    private double[] rates = {1.0, 0.92, 92.5, 0.79, 150.5, 7.2};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Инициализация view элементов
        initViews();

        // Настройка выпадающих списков
        setupSpinners();

        // Обработчик нажатия кнопки
        buttonConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertCurrency();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void initViews() {
        editTextAmount = findViewById(R.id.editTextAmount);
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        buttonConvert = findViewById(R.id.buttonConvert);
        textViewResult = findViewById(R.id.textViewResult);
    }

    private void setupSpinners() {
        // Создаем адаптер для спиннеров
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                currencies
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Устанавливаем адаптеры для спиннеров
        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);

        // Устанавливаем значения по умолчанию
        spinnerFrom.setSelection(0); // USD
        spinnerTo.setSelection(2);   // RUB
    }

    private void convertCurrency() {
        try {
            // Получаем введенную сумму
            String amountStr = editTextAmount.getText().toString().trim();

            if (amountStr.isEmpty()) {
                Toast.makeText(this, "Введите сумму", Toast.LENGTH_SHORT).show();
                return;
            }

            double amount = Double.parseDouble(amountStr);

            // Получаем выбранные валюты
            String fromCurrency = currencies[spinnerFrom.getSelectedItemPosition()];
            String toCurrency = currencies[spinnerTo.getSelectedItemPosition()];

            // Получаем курсы валют
            double fromRate = rates[spinnerFrom.getSelectedItemPosition()];
            double toRate = rates[spinnerTo.getSelectedItemPosition()];

            // Конвертируем сумму
            double result = (amount / fromRate) * toRate;

            // Форматируем результат
            DecimalFormat df = new DecimalFormat("#,##0.00");
            String formattedResult = df.format(result);

            // Отображаем результат
            String resultText = String.format("%s %s = %s %s",
                    amountStr, fromCurrency, formattedResult, toCurrency);
            textViewResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Некорректная сумма", Toast.LENGTH_SHORT).show();
        }
    }
}