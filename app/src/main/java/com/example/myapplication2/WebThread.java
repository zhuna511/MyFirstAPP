package com.example.myapplication2;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class WebThread implements Runnable {

    private static final String TAG = "WebThread";

    private final Context context;
    private final String logData;
    private Handler handler;

    public WebThread(Context context, String logData) {
        this.context = context.getApplicationContext();
        this.logData = logData;
    }

    public void setHandler(Handler handler) {
        this.handler = handler;
    }

    @Override
    public void run() {

        Log.i(TAG, "run...");

        List<HashMap<String, String>> retlist = new ArrayList<HashMap<String, String>>();
        Message msg = handler.obtainMessage();

        String curDataStr = (new SimpleDateFormat("yyyy-MM-dd")).format(new Date());
        Log.i(TAG, "curDataStr:" + curDataStr + " logData:" + logData);

        if (curDataStr.equals(logData)) {
            // 相等则不从网络中获取数据
            Log.i(TAG, "日期相等，从数据库中获取数据");
            RateManager rateManager = new RateManager(context);
            for (RateItem item : rateManager.listAll()) {
                HashMap<String, String> map = new HashMap<String, String>();
                map.put("currency", item.getCname());
                map.put("exrate", item.getCval());
                retlist.add(map);
            }
            Log.i(TAG, "库中条数：" + retlist.size());

        } else {
            Log.i(TAG, "日期不相等，从网络中获取在线数据");
            // 获取网络数据
            try {
                String url = "https://chl.cn/huilv/?jinri";
                Document doc = Jsoup.connect(url).get();

                Log.i(TAG, "网页标题：" + doc.title());

                Elements tables = doc.getElementsByTag("table");
                Log.i(TAG, "table数量：" + tables.size());

                if (tables.size() == 0) {

                    Log.e(TAG, "网页中没有找到table");
                } else {
                    Element table = tables.first();
                    Elements trs = table.getElementsByTag("tr");
                    if (!trs.isEmpty()) trs.remove(0);
                    Log.i(TAG, "表格行数：" + trs.size());

                    List<RateItem> rateList = new ArrayList<RateItem>();

                    for (Element tr : trs) {
                        Elements tds = tr.children();
                        if (tds.size() > 2) {
                            String name = tds.get(0).text().trim();
                            String rate = tds.get(2).text().trim();

                            if (!name.isEmpty() && !rate.isEmpty()) {
                                rateList.add(new RateItem(name, rate));
                                Log.i(TAG, "币种：" + name + "，汇率：" + rate);
                            }
                        }
                    }

                    if (!rateList.isEmpty()) {
                        // 先清空旧数据，再整批写入
                        RateManager rateManager = new RateManager(context);
                        rateManager.deleteAll();
                        rateManager.addAll(rateList);
                        Log.i(TAG, "已入库：" + rateList.size() + " 条");

                        for (RateItem item : rateList) {
                            HashMap<String, String> map = new HashMap<String, String>();
                            map.put("currency", item.getCname());
                            map.put("exrate", item.getCval());
                            retlist.add(map);
                        }

                        // 更新记录日期
                        SharedPreferences sp =
                                context.getSharedPreferences("myrate", Context.MODE_PRIVATE);
                        SharedPreferences.Editor edit = sp.edit();
                        edit.putString("lastRateDataStr", curDataStr);
                        edit.commit();
                        Log.i(TAG, "更新日期：" + curDataStr);
                    }
                }
            } catch (Exception e) {
                Log.e(TAG, "获取网络数据失败", e);
            }
        }

        msg.obj = retlist;
        msg.what = 9;
        handler.sendMessage(msg);
    }
}