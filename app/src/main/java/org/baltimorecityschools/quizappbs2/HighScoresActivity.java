package org.baltimorecityschools.quizappbs2;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;


public class HighScoresActivity extends AppCompatActivity {
    // 1. Declare variables
    TextView highScoresTV;
    Button backBTN;

    FirebaseDatabase database;
    DatabaseReference myRef;
    ArrayList<HighScoreEntry> highScoreList;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_high_scores);
        // 2. Initialize variables
        highScoresTV = (TextView) findViewById(R.id.highScoresTV);
        backBTN = (Button) findViewById(R.id.backBTN);







        // 3. Do stuff

        // retrieve high scores from Firebase
        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {

                highScoreList = new ArrayList<HighScoreEntry>();

                for (DataSnapshot scoreSnapshot :
                        dataSnapshot.getChildren()) {

                    HighScoreEntry highScore = scoreSnapshot.getValue(HighScoreEntry.class);

                    highScoreList.add(highScore);
                }

            }



}