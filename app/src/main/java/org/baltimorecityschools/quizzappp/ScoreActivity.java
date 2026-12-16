package org.baltimorecityschools.quizzappp;

import static android.content.ContentValues.TAG;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ScoreActivity extends AppCompatActivity {

    FirebaseDatabase database;
    DatabaseReference myRef;
    EditText nameET;
    Intent incoming;
    int numQ;
    String[] andress;
    String subject;
    Button emailSent, btnSend, leaderboardBTN ;
    String body;
    int score;


    TextView scoreDisplayTextView;
    highScoreEntry hSE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);




        database = FirebaseDatabase.getInstance();
        myRef = database.getReference("message");
        emailSent = findViewById(R.id.emailSent);
        scoreDisplayTextView = findViewById(R.id.scoreDisplayTextView);
        btnSend = findViewById(R.id.btnSend);
        nameET = findViewById(R.id.nameET);
        leaderboardBTN = findViewById(R.id.btnGreenLeaderBoard);

        incoming = getIntent();
        numQ = incoming.getIntExtra("TOTAL_KEY", 0);
        score = incoming.getIntExtra("SCORE_KEY", 0);
        scoreDisplayTextView.setText(score + "/" + numQ);








        emailSent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                andress = new String[]{ "nelsonpaucar32@gmail.com" };
                subject = "Final Score on the Music Quizz App";
                body = "You scored " + score + " out of " + numQ;
                composeEmail(andress, subject, body);
            }
        });





        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userName = nameET.getText().toString().trim();
                hSE = new highScoreEntry(userName, score);


                String key = myRef.push().getKey();

                myRef.child(key).setValue(hSE);


            }
        });




        leaderboardBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {







                Intent intent = new Intent(ScoreActivity.this, HighScoreActivity.class);
                startActivity(intent);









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
