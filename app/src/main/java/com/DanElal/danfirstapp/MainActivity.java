package com.DanElal.danfirstapp;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "RinatMainActivity";
    Button btnPlus, btnMinus, btnCheck, btnNewGame, btnPlus10, btnMinus10;
    TextView tvNumber, tvMessage, tvCounter;
    ImageView victory;

    EditText EdMin,EdMax;

    // Game variables
    int counter, randomNumber;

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

        initViews();

        initListeners();

        newGame();
    }

    private void newGame() {
        String min = EdMax.getText().toString();
        int minN = Integer.parseInt(min);
        String max = EdMax.getText().toString();
        int maxN = Integer.parseInt(max);


        victory.setVisibility(View.INVISIBLE);
        tvMessage.setTextColor(Color.BLUE);
        counter = 0;
        randomNumber = (int)(Math.random()*maxN)+minN; //1-100
        tvNumber.setText(50 +"");

        tvCounter.setText("מספר ניסיונות: " + counter);
        tvMessage.setText("האם תצליח לנחש?");

        Log.d(TAG,randomNumber+"");

        btnPlus.setEnabled(true);
        btnMinus.setEnabled(true);
        btnCheck.setEnabled(true);
        btnMinus10.setEnabled(true);
        btnPlus10.setEnabled(true);
    }

    private void initViews() {
        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnCheck = findViewById(R.id.btnCheck);
        btnNewGame = findViewById(R.id.btnNewGame);
        btnMinus10 = findViewById(R.id.btnMinus10);
        btnPlus10 = findViewById(R.id.btnPlus10);

        tvNumber = findViewById(R.id.tvNumber);
        tvMessage = findViewById(R.id.tvMessage);
        tvCounter = findViewById(R.id.tvCounter);

        victory = findViewById(R.id.victoryCup);

        EdMin=findViewById(R.id.EdMin);
        EdMax=findViewById(R.id.EdMax);

    }

    private void initListeners() {
        btnPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                // לא לעלות מעל 100
                if (currentIntNumber < 100) {
                    currentIntNumber++;
                    tvNumber.setText(String.format("%d", currentIntNumber));
                }
            }
        });


        btnPlus10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                // לא לעלות מעל 100
                if (currentIntNumber <= 90) {
                    currentIntNumber+=10;
                    tvNumber.setText(String.format("%d", currentIntNumber));
                }
            }
        });

        btnMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                // לא לרדת מתחת ל 1
                if (currentIntNumber > 1) {
                    currentIntNumber--;
                    tvNumber.setText(String.format("%d", currentIntNumber));
                }
            }
        });

        btnMinus10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                // לא לרדת מתחת ל 1
                if (currentIntNumber >10) {
                    currentIntNumber-=10;
                    tvNumber.setText(String.format("%d", currentIntNumber));
                }
            }
        });

        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                counter++;
                tvCounter.setText("מספר ניסיונות: " + counter);
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                int distance = Math.abs(currentIntNumber - randomNumber);//חישוב ההפרש בין המספר שהוגרל לניחוש

                if (currentIntNumber < randomNumber) {
                    if (distance <= 5) {
                        tvMessage.setText("המספר קטן מדי! 🔥 רותח");
                    }
                    else if (distance <= 10) {
                        tvMessage.setText("המספר קטן מדי! ☀️ חם");
                    }
                    else if (distance <= 20) {
                        tvMessage.setText("המספר קטן מדי! 💧 קר");
                    }
                    else {
                        tvMessage.setText("המספר קטן מדי! ❄️ קפוא");
                    }
                    tvMessage.setTextColor(Color.RED);
                }
                else if (currentIntNumber > randomNumber) {
                    if (distance <= 5) {
                        tvMessage.setText("המספר גדול מדי! 🔥 רותח");
                    }
                    else if (distance <= 10) {
                        tvMessage.setText("המספר גדול מדי! ☀️ חם");
                    }
                    else if (distance <= 20) {
                        tvMessage.setText("המספר גדול מדי! 💧 קר");
                    }
                    else {
                        tvMessage.setText("המספר גדול מדי! ❄️ קפוא");
                    }
                    tvMessage.setTextColor(Color.RED);
                }
                else {
                    tvMessage.setText("כל הכבוד! הצלחת!");

                    btnPlus.setEnabled(false);
                    btnMinus.setEnabled(false);
                    btnCheck.setEnabled(false);
                    btnPlus10.setEnabled(false);
                    btnMinus10.setEnabled(false);
                    tvMessage.setTextColor(Color.GREEN);
                    victory.setVisibility(View.VISIBLE);
                }

                if (counter == 10 && currentIntNumber != randomNumber) {
                    tvMessage.setText("הפסדת! המספר היה: " + randomNumber);

                    btnPlus.setEnabled(false);
                    btnMinus.setEnabled(false);
                    btnCheck.setEnabled(false);
                    btnPlus10.setEnabled(false);
                    btnMinus10.setEnabled(false);
                }
            }
        });

        btnNewGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                newGame();
            }
        });

    }
}