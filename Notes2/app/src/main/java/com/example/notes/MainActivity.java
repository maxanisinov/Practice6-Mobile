
package com.example.notes;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.graphics.Typeface;
import android.widget.EditText;
import android.widget.Toast;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity {

    // Имя файла с заметкой
    private final String FILE_NAME = "note.txt";

    // Поле для текста
    private EditText noteEdit;

    // Состояние жирного шрифта
    private boolean isBold = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        noteEdit = findViewById(R.id.noteEdit);

        // Восстанавливаем выбранный шрифт
        isBold = getSharedPreferences("settings", MODE_PRIVATE)
                .getBoolean("bold", false);

        updateTextStyle();
    }

    // Сохраняем заметку
    public void saveNote(View view) {

        String text = noteEdit.getText().toString();

        try (FileOutputStream file =
                     openFileOutput(FILE_NAME, MODE_PRIVATE)) {

            file.write(text.getBytes(StandardCharsets.UTF_8));

            Toast.makeText(this, "Заметка сохранена",
                    Toast.LENGTH_SHORT).show();

        } catch (IOException e) {

            Toast.makeText(this, "Ошибка сохранения",
                    Toast.LENGTH_SHORT).show();
        }
    }

    // Открываем заметку
    public void openNote(View view) {

        try (FileInputStream input = openFileInput(FILE_NAME);
             InputStreamReader reader =
                     new InputStreamReader(
                             input, StandardCharsets.UTF_8)) {

            StringBuilder text = new StringBuilder();
            char[] buffer = new char[1024];
            int count;

            while ((count = reader.read(buffer)) != -1) {
                text.append(buffer, 0, count);
            }

            noteEdit.setText(text.toString());

            // Ставим курсор в конец текста
            noteEdit.setSelection(noteEdit.length());

            Toast.makeText(this, "Заметка открыта",
                    Toast.LENGTH_SHORT).show();

        } catch (FileNotFoundException e) {

            Toast.makeText(this, "Заметка ещё не создана",
                    Toast.LENGTH_SHORT).show();

        } catch (IOException e) {

            Toast.makeText(this, "Ошибка открытия",
                    Toast.LENGTH_SHORT).show();
        }
    }

    // Переключаем жирный шрифт
    public void toggleBold(View view) {

        isBold = !isBold;

        updateTextStyle();

        // Запоминаем выбранный шрифт
        getSharedPreferences("settings", MODE_PRIVATE)
                .edit()
                .putBoolean("bold", isBold)
                .apply();
    }

    // Изменяем оформление текста
    private void updateTextStyle() {

        if (isBold) {
            noteEdit.setTypeface(Typeface.DEFAULT_BOLD);
        } else {
            noteEdit.setTypeface(Typeface.DEFAULT);
        }
    }
}
