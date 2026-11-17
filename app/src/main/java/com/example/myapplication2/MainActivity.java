package com.example.myapplication2;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View

        .OnClickListener{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Log.d("MainActivity","onCreate execute");
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.Hello), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        Button btn = findViewById(R.id.btn);

        btn.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {

        EditText input1 = findViewById(R.id.edit1);
        EditText input2 = findViewById(R.id.edit2);
        String h1 = input1.getText().toString();
        String w1 = input2.getText().toString();
        float h2 = Float.parseFloat(h1);
        float w2 = Float.parseFloat(w1);
        float r = w2 / (h2 * h2);
        EditText out = findViewById(R.id.edit3);
        out.setText(String.format("%.2f", r));

        TextView ad = findViewById(R.id.advice);
        if (r < 18.5) {
            ad.setText("BMI偏瘦，建议多补充营养，均衡饮食！\n 祝您身体健康！");
        } else if (r < 24) {
            ad.setText("BMI正常，继续保持良好生活习惯！\n 祝您身体健康！");
        } else if (r < 28) {
            ad.setText("BMI超重，建议增加运动，控制高热量食物！\n 祝您身体健康！");
        } else {
            ad.setText("BMI肥胖，建议坚持锻炼，合理控制饮食！\n 祝您身体健康！");
        }
    }
}