package com.example.myapplication2;

import static android.content.ContentValues.TAG;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MyListActivity extends AppCompatActivity {

    private GridView mylist2;
    private List<HashMap<String, String>> listData;
    private MyAdapter adapter;
    private Handler handler;
    private String logData = "";
    private final String DATA_SP_KEY = "lastRateDataStr";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_my_list);

        SharedPreferences sp = getSharedPreferences("myrate", Context.MODE_PRIVATE);
        logData = sp.getString(DATA_SP_KEY,"");
        Log.i("List","lastRateDataStr="+logData);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

        mylist2 = findViewById(R.id.gridView);

        listData = new ArrayList<>();

        //构造适配器
//        SimpleAdapter simpleAdapter = new SimpleAdapter(this,
//                listData,R.layout.list_item,
//                new String[]{"currency","exrate"},
//                new int[]{R.id.itemTitle,R.id.itemDetail}
//        );

        adapter = new MyAdapter(MyListActivity.this, R.layout.list_item, listData);
        //绑定适配器
        mylist2.setAdapter(adapter);
        mylist2.setEmptyView(findViewById(R.id.nodata));

        handler = new Handler(Looper.myLooper()) {
            @Override
            public void handleMessage(@NonNull Message msg) {
                super.handleMessage(msg);
                //处理返回数据
                if (msg.what == 9) {
                    List<HashMap<String, String>> mylist =
                            (List<HashMap<String, String>>) msg.obj;

                    Log.i(TAG, "handleMessage: mylist.size=" + mylist.size());

                    listData.clear();
                    listData.addAll(mylist);
                    adapter.notifyDataSetChanged();

                    Toast.makeText(
                            MyListActivity.this,
                            "汇率数量：" + mylist.size(),
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        };

        RateManager rateManager = new RateManager(this);
        rateManager.add(new RateItem("new","2.5"));


        mylist2.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id

                    ) {
                        HashMap<String, String> map =
                                (HashMap<String, String>) parent.getItemAtPosition(position);

                        String currency = map.get("currency");
                        String exrate = map.get("exrate");

                        Log.i(TAG, "onItemClick: currency=" + currency);
                        Log.i(TAG, "onItemClick: exrate=" + exrate);

                        Intent intent = new Intent(
                                MyListActivity.this,
                                RateActivity.class
                        );
                        intent.putExtra("currency", currency);
                        intent.putExtra("exrate", exrate);
                        startActivity(intent);
                    }

                }
        );

        mylist2.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MyListActivity.this);
                builder.setTitle("提示")
                        .setMessage("请确认是否删除当前数据")
                        .setPositiveButton("是", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int witch) {
                                listData.remove(position);
                                adapter.notifyDataSetChanged();

                                Toast.makeText(MyListActivity.this,
                                        "已删除",
                                        Toast.LENGTH_SHORT).show();
                            }
                        }).setNegativeButton("否",null);
                builder.create().show();


                return true;
            }
        });




        WebThread webThread = new WebThread(this,logData);
        webThread.setHandler(handler);
        Thread t = new Thread(webThread);
        t.start();
    }
}
