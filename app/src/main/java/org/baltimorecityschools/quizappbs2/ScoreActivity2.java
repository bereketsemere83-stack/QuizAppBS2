package org.baltimorecityschools.quizappbs2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ScoreActivity2 extends AppCompatActivity {

    TextView scoreTV;
    Button EmailBTN;
    int score;
    String scoreMessage;
    Intent incomingIntent;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_score2);

        scoreTV = (TextView) findViewById(R.id.scoreTV);
        score = 0;

        incomingIntent = getIntent();
        score = incomingIntent.getIntExtra("score", 0);
        scoreMessage = "SCORE: " + score + "/10";
        scoreTV.setText(scoreMessage);
        EmailBTN = (Button) findViewById(R.id.EmailBTN);

        // add button onClick listener that will call your method
        EmailBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String[] addresses = {""};
                String subject = "Flags Quiz App Score";
                String body = scoreMessage ;


            }
        });

    }
    public void composeEmail(String[] addresses, String subject, String body) {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:")); // Only email apps handle this.
        intent.putExtra(Intent.EXTRA_EMAIL, addresses);
        intent.putExtra(Intent.EXTRA_SUBJECT, subject);
        intent.putExtra(Intent.EXTRA_TEXT, body);
        //if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        //}
    }
}