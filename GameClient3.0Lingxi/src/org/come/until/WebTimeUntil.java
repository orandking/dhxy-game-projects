package org.come.until;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;

public class WebTimeUntil {
    //获取北京时间
    public static long getNetworkTime() {
        try {
            String webUrl2 = "http://www.baidu.com";// 百度
            String webUrl3 = "http://www.taobao.com";// 淘宝
            String webUrl5 = "http://www.360.cn";// 360
//            String webUrl6 = "http://www.beijing-time.org";// beijing-time
            String webUrl7 = "http://www.163.com/";// 网易
            String webUrl8 = "https://www.tmall.com/";// 天猫
            String webUrl9 = "http://time.tianqi.com";//北京时间()  
            String webUrl10 = "http://tv.cctv.com";// 央视网  
            List<String> a=new ArrayList<>();
            a.add(webUrl2);a.add(webUrl3);
            a.add(webUrl5);
            a.add(webUrl7);a.add(webUrl8);a.add(webUrl9);
            a.add(webUrl10);
            URL url = new URL(a.get(Util.random.nextInt(7)));
            URLConnection conn = url.openConnection();
            conn.connect();
            long dateL = conn.getDate()+30000;
            return dateL;
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return System.currentTimeMillis()+30000;
    }
    public static long getNetworkTime1() {
        String webUrl2 = "http://www.baidu.com";// 百度
        String webUrl3 = "http://www.taobao.com";// 淘宝
        String webUrl5 = "http://www.360.cn";// 360
        String webUrl7 = "http://www.163.com/";// 网易
        String webUrl8 = "https://www.tmall.com/";// 天猫
        String webUrl9 = "http://time.tianqi.com";//北京时间()
        String webUrl10 = "http://tv.cctv.com";// 央视网
        List<String> a=new ArrayList<>();
        a.add(webUrl2);a.add(webUrl3);
        a.add(webUrl5);
        a.add(webUrl7);a.add(webUrl8);a.add(webUrl9);
        a.add(webUrl10);
        int i = Util.random.nextInt(7);
        try {
            URL url = new URL(a.get(i));
            URLConnection conn = url.openConnection();
            conn.connect();
            long dateL = conn.getDate();
            return dateL;
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return System.currentTimeMillis();
    }
}