package com.example.myapplication2;

import static android.content.ContentValues.TAG;

import android.app.ListActivity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainListActivity extends ListActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_main_list);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
        //准备数据
        List<String> list1 = new ArrayList<String>();
        for(int i = 10;i<111;i++){
            list1.add("Item"+i);
        }

        String[] list_data = {"one","two","three","four"};

        //构造适配器
        ListAdapter adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_list_item_1,list_data);
        //绑定控件
        setListAdapter(adapter);

        Handler handler = new Handler(Looper.myLooper()){
            @Override
            public  void  handleMessage(@NonNull Message msg){
                super.handleMessage(msg);
                //处理返回数据
                if(msg.what == 8){
                    Log.i(TAG,"handMessage:get msg");
                    List<String> mylist = (List<String>) msg.obj;
                    Log.i(TAG,"handleMessage:mylist.size = " + mylist.size());

                    ListAdapter adapter =
                            new ArrayAdapter<String>(
                                    MainListActivity.this,
                                    android.R.layout.simple_list_item_1,
                                    mylist
                            );

                    setListAdapter(adapter);



                }
            }
        };

        //指定一个线程获取网络数据
        WebThread webThread = new WebThread();
        webThread.setHandler(handler);
        Thread t = new Thread(webThread);
        t.start();
    }


}