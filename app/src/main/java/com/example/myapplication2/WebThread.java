package com.example.myapplication2;

import android.os.Handler;
import android.os.Message;
import android.util.Log;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class WebThread implements Runnable {
    private static final String TAG = "WebThread";

    private Handler handler;

    public void setHandler(Handler handler) {
        this.handler = handler;
    }



    @Override
    public void run() {

        Log.i(TAG, "run:开始获取网络数据");

        List<HashMap<String, String>> list2 =
                new ArrayList<HashMap<String, String>>();


        try {
            String url =
                    "https://chl.cn/huilv/?jinri";

            Document doc =
                    Jsoup.connect(url).get();

            Log.i(
                    TAG,
                    "网页标题：" + doc.title()
            );

            Elements tables =
                    doc.getElementsByTag("table");

            Log.i(
                    TAG,
                    "table数量：" + tables.size()
            );

            if (tables.size() == 0) {
                Log.e(TAG, "网页中没有找到table");
                return;
            }

            Element table = tables.first();

            Elements trs =
                    table.getElementsByTag("tr");
            trs.remove(0);

            Log.i(
                    TAG,
                    "表格行数：" + trs.size()
            );

            for (Element tr : trs) {

                Elements tds = tr.children();

                if (tds.size() > 2) {

                    String name =
                            tds.get(0).text().trim();

                    String rate =
                            tds.get(2).text().trim();

                    if (!name.isEmpty()
                            && !rate.isEmpty()) {

                        HashMap<String, String> item = new HashMap<String, String>();
                        item.put("currency", name);
                        item.put("exrate", rate);
                        list2.add(item);

                        Log.i(TAG, "币种：" + name + "，汇率：" + rate);
                    }
                }
            }

            Message msg =
                    handler.obtainMessage(9);

            msg.obj = list2;

            handler.sendMessage(msg);

        } catch (Exception e) {
            Log.e(TAG, "获取网络数据失败", e);
        }
    }
}