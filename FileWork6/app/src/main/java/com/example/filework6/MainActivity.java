
package com.example.filework6;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity {

    // Имя файла для сохранения
    private final String FILE_NAME = "document.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }


    private File getExternalPath() {
        return new File(getExternalFilesDir(null), FILE_NAME);
    }


    public void saveText(View view) {

        EditText editor = findViewById(R.id.editor);

        String text = editor.getText().toString();

        try (FileOutputStream file =
                     new FileOutputStream(getExternalPath())) {

            file.write(text.getBytes(StandardCharsets.UTF_8));

            Toast.makeText(this, "Файл сохранён",
                    Toast.LENGTH_SHORT).show();

        } catch (IOException e) {

            Toast.makeText(this, "Ошибка сохранения",
                    Toast.LENGTH_SHORT).show();
        }
    }


    public void openText(View view) {

        TextView textView = findViewById(R.id.text);

        File file = getExternalPath();

        if (!file.exists()) {
            Toast.makeText(this, "Файл ещё не создан",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        try (FileInputStream input = new FileInputStream(file);
             InputStreamReader reader =
                     new InputStreamReader(
                             input, StandardCharsets.UTF_8)) {

            StringBuilder text = new StringBuilder();
            char[] buffer = new char[1024];
            int count;

            while ((count = reader.read(buffer)) != -1) {
                text.append(buffer, 0, count);
            }

            textView.setText(text.toString());

        } catch (IOException e) {

            Toast.makeText(this, "Ошибка открытия",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
