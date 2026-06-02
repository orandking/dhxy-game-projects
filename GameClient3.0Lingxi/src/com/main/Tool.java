package com.main;

import org.apache.commons.io.FileUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.awt.*;
import java.io.*;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.Charset;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class Tool {

    public static JSONObject StrintToJson(String str){
        try {
            if (str.charAt(0) != '{'){
                str = str.substring(1);
            }
            JSONObject jsonObject=new JSONObject(str);
            return jsonObject;
        }catch (JSONException e){
            e.printStackTrace();
            return null;
        }
    }
    public static String getWebCon(String domain) {
        StringBuffer sb = new StringBuffer();
        try {
            URL url = new URL(domain);
            BufferedReader in = new BufferedReader(new InputStreamReader(url
                    .openStream()));
            String line;
            while ((line = in.readLine()) != null) {
                sb.append(line);
            }
            in.close();
        } catch (Exception e) {
            return null;
        }
        return sb.toString();
    }
    public static String readToString(String fileName) {
        String encoding = "UTF-8";
        File file = new File(fileName);
        Long filelength = file.length();
        byte[] filecontent = new byte[filelength.intValue()];
        try {
            FileInputStream in = new FileInputStream(file);
            in.read(filecontent);
            in.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            return new String(filecontent, encoding);
        } catch (UnsupportedEncodingException e) {
            System.err.println("The OS does not support " + encoding);
            e.printStackTrace();
            return null;
        }
    }
    public static void browse2(String url) throws Exception {
        Desktop desktop = Desktop.getDesktop();
        if (Desktop.isDesktopSupported() && desktop.isSupported(Desktop.Action.BROWSE)) {
            URI uri = new URI(url);
            desktop.browse(uri);
        }
    }
    public static void loadJar(String jarPath) {//加载JAR文件
        File jarFile = new File(jarPath);
        // 从URLClassLoader类中获取类所在文件夹的方法，jar也可以认为是一个文件夹
        Method method = null;
        try {
            method = URLClassLoader.class.getDeclaredMethod("addURL", URL.class);
        } catch (NoSuchMethodException | SecurityException e1) {
            e1.printStackTrace();
        }
        // 获取方法的访问权限以便写回
        boolean accessible = method.isAccessible();
        try {
            method.setAccessible(true);
            // 获取系统类加载器
            URLClassLoader classLoader = (URLClassLoader) ClassLoader.getSystemClassLoader();
            URL url = jarFile.toURI().toURL();
            method.invoke(classLoader, url);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            method.setAccessible(accessible);
        }
    }
    public static void parsing(JSONObject JSONArray, String version){
        try {
            JSONArray JSONCommands = JSONArray.getJSONArray("commands");
            for (int i = 0; i <JSONCommands.length(); i++) {
                try {
                    String string = (String) JSONCommands.get(i);
                    parsingCommand(string, version);
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
    public static void parsingCommand(String command, String version){
        String[] args = command.split(" ");
        for (int i = 0;i<args.length;i++){
            args[i] = args[i].replace("%p%", System.getProperty("user.dir")+"/update/UpdatePacks/"+version+"/")
                    .replace("%s%", System.getProperty("user.dir") + "/");
        }

        try {
            switch (args[0]){
                case "rm"://删除文件
                    if (args.length>1) {
                        if(!FileUtils.deleteQuietly(new File(args[1]))){
                            System.gc();
                            FileUtils.forceDelete(new File(args[1]));
                        }
                    }
                    break;
                case "mv"://移动文件
                    if (args.length>2) {
                        if (Equ(args[2], '/')){
                            FileUtils.moveFileToDirectory(new File(args[1]), new File(args[2]), true);
                        }else{
                            FileUtils.moveFile(new File(args[1]), new File(args[2]));
                        }
                    }
                    break;
                case "cp"://复制文件
                    if (args.length>2) {
                        if (Equ(args[2], '/')){
                            FileUtils.copyFileToDirectory(new File(args[1]), new File(args[2]), true);
                        }else{
                            FileUtils.copyFile(new File(args[1]), new File(args[2]));
                        }
                    }
                    break;
                case "mkdir"://创建文件夹
                    if (args.length>1) {
                            FileUtils.forceMkdir(new File(args[1]));
                    }
                    break;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static boolean Equ(String str,char ch)
    {
        if(str.charAt(str.length()-1)==ch)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
//    public static void downloadHttpUrl(String url, String dir, String fileName, UpdateView updateView, long length) {
//        InputStream input = null;
//        OutputStream output = null;
//        try {
//            URL httpurl = new URL(url);
//            File dirfile = new File(dir);
//            if (!dirfile.exists()) {
//                dirfile.mkdirs();
//            }
//            HttpURLConnection conn = (HttpURLConnection) httpurl.openConnection();
//            input = conn.getInputStream();
//            output = new FileOutputStream(dir + fileName);
//            byte[] buffer = new byte[4096];
//            long count = 0L;
//            int n;
//            double p = 0;
//            while (-1 != (n = input.read(buffer))) {
//                output.write(buffer, 0, n);
//                count += n;
//                p = count * 1.0D / length * 100;
//                updateView.getProgress().setBounds(105, 565, (int) ((int)p * 5.9), 29);//更新条
//            }
//
//        } catch (Exception e) {
//            try {
//                if (input!=null)input.close();
//                if (output!=null)output.close();
//            } catch (NullPointerException | IOException e1){
//                e1.printStackTrace();
//            }
//            e.printStackTrace();
//        }
//
//    }
    public static void run_cmd(String strcmd) {
        /*
        Runtime rt = Runtime.getRuntime(); //Runtime.getRuntime()返回当前应用程序的Runtime对象
        Process ps = null;  //Process可以控制该子进程的执行或获取该子进程的信息。
        try {
            ps = rt.exec(strcmd);   //该对象的exec()方法指示Java虚拟机创建一个子进程执行指定的可执行程序，并返回与该子进程对应的Process对象实例。
            ps.waitFor();  //等待子进程完成再往下执行。
        } catch (IOException e1) {
            e1.printStackTrace();
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        int i = ps.exitValue();  //接收执行完毕的返回值
        if (i == 0) {
            System.out.println("执行完成.");
        } else {
            System.out.println("执行失败.");
        }

        ps.destroy();  //销毁子进程
        ps = null;
         */
    }
    public static void unZip(File srcFile, String destDirPath) throws RuntimeException {
        // 判断源文件是否存在
        if (!srcFile.exists()) {
            throw new RuntimeException(srcFile.getPath() + "所指文件不存在");
        }
        // 开始解压
        ZipFile zipFile = null;
        try {
            zipFile = new ZipFile(srcFile, Charset.forName("GBK"));
            Enumeration<?> entries = zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = (ZipEntry) entries.nextElement();
                // 如果是文件夹，就创建个文件夹
                if (entry.isDirectory()) {
                    String dirPath = destDirPath + "/" + entry.getName();
                    File dir = new File(dirPath);
                    dir.mkdirs();
                } else {
                    // 如果是文件，就先创建一个文件，然后用io流把内容copy过去
                    File targetFile = new File(destDirPath + "/" + entry.getName());
                    // 保证这个文件的父文件夹必须要存在
                    if(!targetFile.getParentFile().exists()){
                        targetFile.getParentFile().mkdirs();
                    }
                    targetFile.createNewFile();
                    // 将压缩文件内容写入到这个文件中
                    InputStream is = zipFile.getInputStream(entry);
                    FileOutputStream fos = new FileOutputStream(targetFile);
                    int len;
                    byte[] buf = new byte[1024000];
                    while ((len = is.read(buf)) != -1) {
                        fos.write(buf, 0, len);
                    }
                    // 关流顺序，先打开的后关闭
                    fos.close();
                    is.close();
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("unzip error from ZipUtils", e);
        } finally {
            if(zipFile != null){
                try {
                    zipFile.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
