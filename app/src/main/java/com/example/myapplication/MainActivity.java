package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;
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
    }

    public void checkAnswer(View view) {
        String text_right_answer = "Opowiedź prawidłowa";
        String text_wrong_answer = "Opowiedź błędna";
        int duration = Toast.LENGTH_LONG;

        Toast toast_right_answer = Toast.makeText(this, text_right_answer, duration);
        Toast toast_wrong_answer = Toast.makeText(this, text_wrong_answer, duration);

        Spinner spin = findViewById(R.id.spinner);
        String user_answer = String.valueOf(spin.getSelectedItem());
        String right_answer = "zielony";

        if(user_answer.equals(right_answer)) toast_right_answer.show();
        else toast_wrong_answer.show();

        TextView widget_user_answer = findViewById(R.id.user_answer);
        widget_user_answer.setText(user_answer);
    }
}