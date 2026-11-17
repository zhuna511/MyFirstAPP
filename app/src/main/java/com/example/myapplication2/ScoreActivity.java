package com.example.myapplication2;

import static android.content.ContentValues.TAG;

import android.nfc.Tag;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ScoreActivity extends AppCompatActivity implements View.OnClickListener{
    int pointA = 0;
    int pointB = 0;

    TextView scoreA;
    TextView scoreB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_score);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.Hello), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//    });
        scoreA = findViewById(R.id.scoreA);
        scoreB = findViewById(R.id.scoreB);

        Button a3 = findViewById(R.id.a3);
        Button a2 = findViewById(R.id.a2);
        Button a1 = findViewById(R.id.a1);

        Button b3 = findViewById(R.id.b3);
        Button b2 = findViewById(R.id.b2);
        Button b1 = findViewById(R.id.b1);

        Button reset = findViewById(R.id.reset);

        a3.setOnClickListener(this);
        a2.setOnClickListener(this);
        a1.setOnClickListener(this);

        b3.setOnClickListener(this);
        b2.setOnClickListener(this);
        b1.setOnClickListener(this);

        reset.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.a3) {
            pointA = pointA + 3;
        } else if (v.getId() == R.id.a2) {
            pointA = pointA + 2;
        } else if (v.getId() == R.id.a1) {
            pointA = pointA + 1;
        } else if (v.getId() == R.id.b3) {
            pointB = pointB + 3;
        } else if (v.getId() == R.id.b2) {
            pointB = pointB + 2;
        } else if (v.getId() == R.id.b1) {
            pointB = pointB + 1;
        } else if (v.getId() == R.id.reset) {
            pointA = 0;
            pointB = 0;
        }

        scoreA.setText(String.valueOf(pointA));
        scoreB.setText(String.valueOf(pointB));

    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("teama_score",pointA);
        outState.putInt("teamb_score",pointB);

        Log.i(TAG,"onSaveInstanceState:");

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        pointA = savedInstanceState.getInt("teama_score", 0);
        pointB = savedInstanceState.getInt("teamb_score", 0);

        Log.i(TAG, "onRestoreInstanceState:");
        scoreA.setText(String.valueOf(pointA));
        scoreB.setText(String.valueOf(pointB));

    }
}