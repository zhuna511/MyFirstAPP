package com.example.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RateActivity extends AppCompatActivity {


    public static final String EXTRA_DOLLAR_RATE = "key_dollar";
    public static final String EXTRA_EURO_RATE = "key_euro";
    public static final String EXTRA_WON_RATE = "key_won";

    // 用变量保存三种汇率
    private float dollarRate = 3.24f;
    private float euroRate = 12.45f;
    private float wonRate = 122.45f;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rate);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

    }
    public void btnClick(View v){

        if (v.getId() == R.id.bt4) {

            Intent intent = new Intent(
                    this,
                    SaveActivity.class
            );


            Bundle bdl = new Bundle();
            bdl.putFloat("key_dollar", dollarRate);
            bdl.putFloat("key_euro", euroRate);
            bdl.putFloat("key_won", wonRate);

            intent.putExtras(bdl);

            // 1为requestCode
            startActivityForResult(intent, 1);
            return;
        }

        EditText inputEdit = findViewById(R.id.input1);
        String inputStr = inputEdit.getText().toString().trim();

        if (inputStr.length() == 0) {
            Toast.makeText(
                    this,
                    "请输入数据后计算",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        float input = Float.parseFloat(inputStr);

        float r = 0;

        if (v.getId() == R.id.bt1) {
            r = input * dollarRate;
        } else if (v.getId() == R.id.bt2) {
            r = input * euroRate;
        } else if (v.getId() == R.id.bt3) {
            r = input * wonRate;
        }

        TextView out = findViewById(R.id.text1);
        out.setText(String.valueOf(r));
    }

    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data
    ) {

        if (requestCode == 1
                && resultCode == 2
                && data != null) {

            Bundle bundle = data.getExtras();

            if (bundle != null) {
                dollarRate = bundle.getFloat(
                        "key_dollar",
                        dollarRate
                );

                euroRate = bundle.getFloat(
                        "key_euro",
                        euroRate
                );

                wonRate = bundle.getFloat(
                        "key_won",
                        wonRate
                );

            }
        }

        super.onActivityResult(
                requestCode,
                resultCode,
                data
        );
    }
}