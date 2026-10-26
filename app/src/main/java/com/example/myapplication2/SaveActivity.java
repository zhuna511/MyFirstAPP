package com.example.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SaveActivity extends AppCompatActivity {

    EditText input1;
    EditText input2;
    EditText input3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_save);

        input1 = findViewById(R.id.input1);
        input2 = findViewById(R.id.input2);
        input3 = findViewById(R.id.input3);

        Intent intent = getIntent();
        Bundle bundle = intent.getExtras();

        if (bundle != null) {
            float dollarRate = bundle.getFloat(
                    "key_dollar",
                    3.24f
            );

            float euroRate = bundle.getFloat(
                    "key_euro",
                    12.45f
            );

            float wonRate = bundle.getFloat(
                    "key_won",
                    122.45f
            );

            input1.setText(String.valueOf(dollarRate));
            input2.setText(String.valueOf(euroRate));
            input3.setText(String.valueOf(wonRate));
        }
    }

    // SAVE按钮事件
    public void save(View view) {

        String dollarStr =
                input1.getText().toString().trim();

        String euroStr =
                input2.getText().toString().trim();

        String wonStr =
                input3.getText().toString().trim();

        if (dollarStr.length() == 0
                || euroStr.length() == 0
                || wonStr.length() == 0) {

            return;

        }

        float newDollar = Float.parseFloat(dollarStr);
        float newEuro = Float.parseFloat(euroStr);
        float newWon = Float.parseFloat(wonStr);


        Intent intent = getIntent();

        Bundle bdl = new Bundle();
        bdl.putFloat("key_dollar", newDollar);
        bdl.putFloat("key_euro", newEuro);
        bdl.putFloat("key_won", newWon);

        intent.putExtras(bdl);


        setResult(2, intent);


        finish();


    }
}

