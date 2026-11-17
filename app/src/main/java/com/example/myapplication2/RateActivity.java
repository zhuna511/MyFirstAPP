package com.example.myapplication2;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class RateActivity extends AppCompatActivity {

    private String currency;
    private float selectedRate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rate);

        TextView currencyName = findViewById(R.id.currencyName);
        EditText inputEdit = findViewById(R.id.input1);
        TextView result = findViewById(R.id.text1);

        // 接收列表页面传来的币种名称和汇率
        currency = getIntent().getStringExtra("currency");
        String rateStr = getIntent().getStringExtra("exrate");

        if (currency == null || rateStr == null) {
            currencyName.setText("没有收到币种信息");
            return;
        }

        currencyName.setText(currency);
        selectedRate = Float.parseFloat(rateStr);


        inputEdit.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                String inputStr = s.toString().trim();

                if (inputStr.isEmpty() || inputStr.equals(".")) {
                    result.setText("");
                    return;
                }

                try {
                    float input = Float.parseFloat(inputStr);


                    float converted = input * 100 / selectedRate;

                    result.setText(String.valueOf(converted));
                } catch (NumberFormatException e) {
                    result.setText("");
                }
            }
        });
    }
}