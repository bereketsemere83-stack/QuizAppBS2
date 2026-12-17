package org.baltimorecityschools.quizappbs2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ScoreActivity2 extends AppCompatActivity {

    TextView scoreTV, messageTV;
    Button EmailBTN;
    HighScoreEntry highScore;

    int score;
    String scoreMessage, name;
    Intent incomingIntent;
    Button startOverBTN, sendBTN, highScoresBTN;
    EditText nameET;
    FirebaseDatabase database;
    DatabaseReference myRef;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_score2);

        scoreTV = (TextView) findViewById(R.id.scoreTV);
        EmailBTN = (Button) findViewById(R.id.EmailBTN);
        sendBTN = (Button) findViewById(R.id.sendBTN);
        nameET = (EditText) findViewById(R.id.nameET);
        highScoresBTN = (Button) findViewById(R.id.highScoresBTN);
        startOverBTN = (Button) findViewById(R.id.startOverBTN);
        score = 0;

        incomingIntent = getIntent();
        score = incomingIntent.getIntExtra("score", 0);
        scoreMessage = "SCORE: " + score + " /10";
        scoreTV.setText(scoreMessage);


        // When user clicks SEND TO YOUR EMAIL
        EmailBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String[] addresses = {""};
                String subject = getString(R.string.email_subject);
                String body = getString(R.string.email_body) + score + " /10";
                composeEmail(addresses, subject, body);

            }
        });


        sendBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                database = FirebaseDatabase.getInstance();
                name = nameET.getText().toString();
                highScore = new HighScoreEntry(name,score);
                myRef = database.getReference("highScore");
                //myRef.setValue(highScore);
                //Get an automatically generated "key" for the customer
                String key = myRef.push().getKey();
                //Add the customer to the datbase with the newly generated key
                myRef.child(key).setValue(highScore);



            }

        });


        highScoresBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent =
                        new Intent(ScoreActivity2.this,
                                HighScoresActivity.class);

                startActivity(intent);
            }
        });

        startOverBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent =
                        new Intent(ScoreActivity2.this,
                                MainActivity.class);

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