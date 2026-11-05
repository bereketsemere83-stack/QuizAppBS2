package org.baltimorecityschools.quizappbs2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ScoreActivity2 extends AppCompatActivity {

    TextView scoreTV;
    Button EmailBTN;

    int score;
    String scoreMessage;
    Intent incomingIntent;
    Button startOverBTN;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_score2);

        scoreTV = (TextView) findViewById(R.id.scoreTV);
        EmailBTN = (Button) findViewById(R.id.EmailBTN);
        startOverBTN = (Button) findViewById(R.id.startOverBTN);
        score = 0;

        incomingIntent = getIntent();

        score = incomingIntent.getIntExtra("score", 0);

        scoreMessage = "SCORE: " + score + "/10";

        scoreTV.setText(scoreMessage);


        // When user clicks SEND TO YOUR EMAIL
        EmailBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String[] addresses = {""};
                String subject = "Flag Quiz Score";
                String body = "My Flag Quiz score is " + score + "/10";
                composeEmail(addresses, subject, body);
            }
        });


        startOverBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent restartIntent =
                        new Intent(ScoreActivity2.this, MainActivity.class);

                startActivity(restartIntent);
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