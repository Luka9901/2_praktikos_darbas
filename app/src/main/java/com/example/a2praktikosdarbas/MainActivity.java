package com.example.a2praktikosdarbas;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.a2praktikosdarbas.utils.TextCounter;

public class MainActivity extends AppCompatActivity {
    TextView tvResult;
    EditText edUserInput;
    Spinner spinner;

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
        this.spinner = findViewById(R.id.spinner);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.count_options,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        this.spinner.setAdapter(adapter);

        this.tvResult = findViewById(R.id.tvResult);
        this.edUserInput = findViewById(R.id.edUserInput);
    }

    public void btnOnClickCount(View view) {
        if (this.edUserInput.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Įveskite tekstą!", Toast.LENGTH_SHORT).show();
            return;
        }
        if(this.spinner.getSelectedItem().toString().equalsIgnoreCase("Chars")){
        String userText = this.edUserInput.getText().toString();
        int charsCount = TextCounter.getCharsCount(userText);
        this.tvResult.setText(String.valueOf(charsCount));
        }
        if(this.spinner.getSelectedItem().toString().equalsIgnoreCase("Words")){
            String userText = this.edUserInput.getText().toString();
            int wordsCount = TextCounter.getWordsCount(userText);
            this.tvResult.setText(String.valueOf(wordsCount));
        }
        if(this.spinner.getSelectedItem().toString().equalsIgnoreCase("Sentences")){
            String userText = this.edUserInput.getText().toString();
            int sentencesCount = TextCounter.getSentencesCount(userText);
            this.tvResult.setText(String.valueOf(sentencesCount));
        }
        if(this.spinner.getSelectedItem().toString().equalsIgnoreCase("Numbers")){
            String userText = this.edUserInput.getText().toString();
            int numbersCount = TextCounter.getNumbersCount(userText);
            this.tvResult.setText(String.valueOf(numbersCount));
        }

    }
}