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

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;


public class RateActivity extends AppCompatActivity implements Runnable {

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

        Thread t = new Thread(this);
        t.start();

    }

    public void run(){
        Log.i(TAG,"run:run()......");

        try{
            String url = "https://chl.cn/huilv/";

            Document doc = Jsoup.connect(url).get();

            Element dollarElement =
                    doc.selectFirst("a[href='/huilv/?cny'] + em");

            if (dollarElement != null) {
                Log.i(TAG, "美元原始汇率：" + dollarElement.text());
                float dollarValue =
                        Float.parseFloat(dollarElement.text());

                dollarRate = 1f / dollarValue;

            } else {
                Log.i(TAG, "没有找到美元汇率");
            }

            Log.i(TAG, "开始请求欧元页面");

            Document euroDoc =
                    Jsoup.connect("https://chl.cn/huilv/?eur").get();

            Log.i(
                    TAG,
                    "欧元页面请求成功：" + euroDoc.title()
            );

            Elements euroNumbers =
                    euroDoc.select("*:matchesOwn(\\d+\\.\\d+)");

            Log.i(TAG, "欧元数字节点数量：" + euroNumbers.size());
            String euroText = euroNumbers
                    .get(1)
                    .text()
                    .replace("元人民币", "")
                    .trim();

            euroRate =
                    1f / Float.parseFloat(euroText);

            Log.i(TAG, "欧元汇率：" + euroRate);



            for (int i = 0;
                 i < euroNumbers.size() && i < 15;
                 i++) {

                Element element = euroNumbers.get(i);

                Log.i(TAG, "欧元数字[" + i + "]：" + element.outerHtml());
            }


            Log.i(TAG, "开始请求韩元页面");

            Document wonDoc =
                    Jsoup.connect("https://chl.cn/huilv/?krw").get();

            Log.i(TAG, "韩元页面请求成功：" + wonDoc.title());

            Elements wonNumbers =
                    wonDoc.select("*:matchesOwn(\\d+\\.\\d+)");

            Log.i(TAG, "韩元数字节点数量：" + wonNumbers.size());
            String wonText = wonNumbers
                    .get(1)
                    .text()
                    .replace("元人民币", "")
                    .trim();

            wonRate =
                    100f / Float.parseFloat(wonText);

            Log.i(TAG, "韩元汇率：" + wonRate);



            for (int i = 0;
                 i < wonNumbers.size() && i < 15;
                 i++) {

                Element element = wonNumbers.get(i);

                Log.i(
                        TAG,
                        "韩元数字[" + i + "]：" + element.outerHtml()
                );
            }

            String title = doc.title();

            Log.i(TAG, "title：" + title);
            Elements tables = doc.getElementsByTag("table");
            Log.i(TAG, "table数量：" + tables.size());



            Message msg = handler.obtainMessage(5);
            msg.obj = "hello from run";
            handler.sendMessage(msg);
        } catch (IOException e){
            Log.e(TAG,"获取失败",e);

        }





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