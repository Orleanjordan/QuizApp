package org.baltimorecityschools.quizzappp;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

      

    private MediaPlayer mediaPlayer;
    Button trueButton, falseButton, nextButton, finishedButton, backButton;
    Button languageButton;
    Question q1, q2, q3, q4, q5, q6, q7, q8, q9, q10;
    TextView questionTV, questionNumberTV;
    Question currentQ;
    Question[] questionsBank;
    int currentNum;
    int score;
    boolean userAns;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        q1 = new Question(getString(R.string.q_Beethoven), true, R.raw.fur_elise);
        // Log.d("aaa", q1.toString());
        q2 = new Question(getString(R.string.q_Mozart), false, R.raw.mozart_allegro);
        q3 = new Question(getString(R.string.q_Camille_Saint_Saens), true, R.raw.rondocapriccioso);
        q4 = new Question(getString(R.string.q_edward_Elgar), false, R.raw.salutdamour);
        q5 = new Question(getString(R.string.q_Vivaldi), true, R.raw.antoniovivaldi);
        q6 = new Question(getString(R.string.q_Pauldesenneville), true, R.raw.mariagedamour);
        q7 = new Question(getString(R.string.q_dmitriShostakovich), true, R.raw.waltzno2);
        q8 = new Question(getString(R.string.q_pablo_de_Sarasate), false, R.raw.zigeunerweisen);
        q9 = new Question(getString(R.string.q_Paganini), true, R.raw.paganinilacampanella);
        q10 = new Question(getString(R.string.q_Bach), true, R.raw.partitano2);

        questionsBank = new Question[]{q1, q2, q3, q4, q5, q6, q7, q8, q9, q10};
        currentNum = 0;
        score = 0;
        currentQ = questionsBank[currentNum];

        questionTV = findViewById(R.id.questionText);
        questionNumberTV = findViewById(R.id.questionNumberText);
        trueButton = findViewById(R.id.trueButton);
        falseButton = findViewById(R.id.falseButton);
        nextButton = findViewById(R.id.nextButton);
        backButton = findViewById(R.id.backBTN);
        finishedButton = findViewById(R.id.finishedButton);

        nextButton.setVisibility(View.VISIBLE);
        finishedButton.setVisibility(View.GONE);

        mediaPlayer = MediaPlayer.create(MainActivity.this, R.raw.fur_elise);
        questionNumberTV.setText("Question " + (currentNum + 1) + " of " + questionsBank.length);

        trueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                userAns = true;
                if (userAns == currentQ.getcorrectAns()) {
                    Toast.makeText(MainActivity.this, R.string.right_ans, Toast.LENGTH_SHORT).show();
                    score++;
                    mediaPlayer.start();
                } else {
                    Toast.makeText(MainActivity.this, R.string.wrong_ans, Toast.LENGTH_SHORT).show();
                }
            }
        });

        falseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                userAns = false;
                if (userAns == currentQ.getcorrectAns()) {
                    Toast.makeText(MainActivity.this, R.string.right_ans, Toast.LENGTH_SHORT).show();
                    score++;
                    mediaPlayer.start();
                } else {
                    Toast.makeText(MainActivity.this, R.string.wrong_ans, Toast.LENGTH_SHORT).show();
                }
            }
        });

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentNum < questionsBank.length - 1) {
                    Toast.makeText(MainActivity.this, R.string.NQ, Toast.LENGTH_SHORT).show();
                    currentNum++;
                    currentQ = questionsBank[currentNum];
                    mediaPlayer.stop();
                    mediaPlayer.release();
                    questionTV.setText(currentQ.getqPrompt());
                    mediaPlayer = MediaPlayer.create(MainActivity.this, currentQ.getMusic());
                    questionNumberTV.setText("Question " + (currentNum + 1) + " of " + questionsBank.length);

                    if (currentNum == questionsBank.length - 1) {
                        nextButton.setVisibility(View.GONE);
                        finishedButton.setVisibility(View.VISIBLE);
                    }
                } else {
                    Toast.makeText(MainActivity.this, R.string.DoneQ, Toast.LENGTH_SHORT).show();
                }
            }
        });


        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentNum > 0) {
                    currentNum--;
                    currentQ = questionsBank[currentNum];

                    if (mediaPlayer != null) {
                        mediaPlayer.stop();
                        mediaPlayer.release();
                    }
                    mediaPlayer = MediaPlayer.create(MainActivity.this, currentQ.getMusic());

                    questionTV.setText(currentQ.getqPrompt());
                    questionNumberTV.setText("Question " + (currentNum + 1) + " of " + questionsBank.length);

                    nextButton.setVisibility(View.VISIBLE);
                    finishedButton.setVisibility(View.GONE);


                }
            }
        });




        finishedButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Finish clicked!", Toast.LENGTH_SHORT).show();
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                    mediaPlayer.release();
                    mediaPlayer = null;
                }
                Intent finishIntent = new Intent(MainActivity.this, ScoreActivity.class);
                finishIntent.putExtra("SCORE_KEY", score);
                finishIntent.putExtra("TOTAL_KEY", questionsBank.length);
                startActivity(finishIntent);
            }
        });
    }
}
