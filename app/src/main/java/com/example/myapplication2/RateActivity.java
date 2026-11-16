package com.example.myapplication2;

import static android.content.ContentValues.TAG;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;


public class RateActivity extends AppCompatActivity {

    private float dollarRate = 3.24f;
    private float euroRate = 12.45f;
    private float wonRate = 122.45f;

    Handler handler;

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

        handler = new Handler(Looper.myLooper()){
            @Override
            public void handleMessage(Message msg){
                if(msg.what == 5){
                    String str = (String)msg.obj;
                    Log.i(TAG,"handleMessage:getMessage msg = "+str);

                    TextView out = findViewById(R.id.text1);
                    out.setText(str);
                }
                super.handleMessage(msg);
            }
        };




    }





    private String inputStream2String(InputStream inputStream)
            throws IOException{
        final int bufferSize = 1024;
        final char[] buffer = new char[bufferSize];
        final  StringBuilder out = new StringBuilder();
        Reader in = new InputStreamReader(inputStream,"gb2312");
        while (true) {
            int rsz = in.read(buffer, 0, buffer.length);
            if (rsz < 0)
                break;
            out.append(buffer, 0, rsz);
        }
        return out.toString();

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