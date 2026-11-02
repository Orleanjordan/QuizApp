package org.baltimorecityschools.quizzappp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ScoreActivity extends AppCompatActivity {
    Intent incoming;
    int numQ;

    String[] andress;
    String subject;
    Button emailSent;
    
    String body;
    
    int score;
    TextView scoreDisplayTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);

        emailSent = findViewById(R.id.emailSent);
        scoreDisplayTextView = findViewById(R.id.scoreDisplayTextView);
        numQ = 0;
        score = 0;
        incoming = getIntent();


        numQ = incoming.getIntExtra("TOTAL_KEY", 0);
        score = incoming.getIntExtra("SCORE_KEY", 0);
        scoreDisplayTextView.setText(score + "/" + numQ );



        // add button onClick listener that will call your method
        emailSent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                andress = new String[]{ "nelsonpaucar32@gmail.com" };
                subject = "Final Score on the Music Quizz App ";
                body   =  " you scored " + score;
                composeEmail(andress,subject,body);
            }
        });



    }
    public void composeEmail(String[] addresses, String subject, String body) {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_EMAIL, addresses);
        intent.putExtra(Intent.EXTRA_SUBJECT, subject);
        intent.putExtra(Intent.EXTRA_TEXT, body);
            startActivity(intent);

    }
}