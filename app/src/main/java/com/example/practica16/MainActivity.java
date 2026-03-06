package com.example.practica16;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    // Элементы интерфейса
    private EditText etInput;
    private TextView tvOutput;
    private Button btnSave;
    private Button btnLoad;

    // Константа для ключа сохранения
    private static final String SAVED_TEXT = "saved_text";

    // Объект для работы с Preferences
    private SharedPreferences sPref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация элементов (Задание 2)
        etInput = findViewById(R.id.etInput);
        tvOutput = findViewById(R.id.tvOutput);
        btnSave = findViewById(R.id.btnSave);
        btnLoad = findViewById(R.id.btnLoad);

        // Установка обработчиков нажатий
        btnSave.setOnClickListener(this);
        btnLoad.setOnClickListener(this);

        // Инициализация SharedPreferences
        // Используем getPreferences, как в методичке (файл создастся с именем MainActivity.xml)
        sPref = getPreferences(MODE_PRIVATE);

        // Опционально: Автоматическая загрузка при старте (из методички)
        loadText();
    }

    @Override
    public void onClick(View v) {
        // Определение нажатой кнопки
        if (v.getId() == R.id.btnSave) {
            saveText();
        } else if (v.getId() == R.id.btnLoad) {
            loadText();
        }
    }

    // Метод сохранения (Задание 3 + Приложение А)
    void saveText() {
        // Получаем редактор
        SharedPreferences.Editor ed = sPref.edit();
        // Сохраняем текст из поля ввода
        ed.putString(SAVED_TEXT, etInput.getText().toString());
        // Обязательно фиксируем изменения
        ed.commit();

        // Всплывающее сообщение (Приложение Б)
        Toast.makeText(this, "Text saved", Toast.LENGTH_SHORT).show();
    }

    // Метод загрузки (Задание 3 + Приложение А)
    void loadText() {
        // Читаем данные. Второй параметр "" - значение по умолчанию
        String savedText = sPref.getString(SAVED_TEXT, "");
        // Выводим в текстовое поле
        tvOutput.setText(savedText);

        // Всплывающее сообщение (Приложение Б)
        Toast.makeText(this, "Text loaded", Toast.LENGTH_SHORT).show();
    }
}