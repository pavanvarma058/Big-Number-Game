package com.example.bignumbergame;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private int number1;
    private int number2;
    private Button leftButton;
    private Button rightButton;
    private int score;
    private TextView scoreText;
    private int number3;
    private Button middleButton;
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
        leftButton = findViewById(R.id.left_button);
        leftButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                leftButtonClicked();
            }
        });

        rightButton = findViewById(R.id.right_button);
        rightButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rightButtonClicked();
            }
        });

        middleButton = findViewById(R.id.middle_button);
        middleButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                middleButtonClicked();
            }
        });
        roll();

        scoreText = findViewById(R.id.score_text);
    }
    private void roll(){
        Random r = new Random();
        int max_number = 51;
        number1 = r.nextInt(max_number);
        number2 = r.nextInt(max_number);
        number3 = r.nextInt(max_number);

        while(number2==number1){
            number2 = r.nextInt(max_number);
        }

        while(number3 == number1 || number3 == number2){
            number3 = r.nextInt(max_number);
        }

        leftButton.setText(number1 + "");
        rightButton.setText(number2 + "");
        middleButton.setText(number3 + "");
    }

    private void checkAnswer(int bigger_number, int smaller_number){
        if(bigger_number > smaller_number){
            score++;
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
        }else {
            score--;
            Toast.makeText(this, "Incorrect, try again!", Toast.LENGTH_SHORT).show();
        }
        scoreText.setText("Score: " + score);
        roll();
    }

    private void leftButtonClicked(){
//        Toast.makeText(this, "Left Button Pressed", Toast.LENGTH_SHORT).show();
        checkAnswer(number1, Math.max(number2, number3));
    }

    private void rightButtonClicked(){
//        Toast.makeText(this, "Right Button Pressed", Toast.LENGTH_SHORT).show();
        checkAnswer(number2, Math.max(number1, number3));
    }

    private void middleButtonClicked(){
        checkAnswer(number3, Math.max(number1, number2));
    }
}