package tab;

import com.main.Main;
import com.sun.jna.platform.win32.User32;
import org.come.login.LoginJpanel;
import org.come.socket.GameClient;
import org.come.until.StringUtil;

import javax.swing.*;
import javax.swing.plaf.metal.MetalTabbedPaneUI;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class TabJFrame extends JFrame {
    JSplitPane jSplitPane;
    JPanel add;
    JPanel addBTC;
    public JTabbedPane jTabbedPane = new JTabbedPane(){
        {
            setUI(new MetalTabbedPaneUI() {
                @Override
                protected int calculateTabWidth(int tabPlacement, int tabIndex,
                                                FontMetrics metrics) {
                    int width = super.calculateTabWidth(tabPlacement, tabIndex, metrics);
                    if (!games.containsKey(tabIndex) && tabIndex < index)return 0;
                    return width;
                }
            });
        }
    };
    public static int index = 0;
    public static int shouId = 0;
    public HashMap<Integer, Process> games = new HashMap<>();
    public TabJFrame(){
        setResizable(false);
        Toolkit tool = this.getToolkit();
        Image myimage = tool.getImage("img/icon/ico.png");
        this.setIconImage(myimage);
        add(jTabbedPane);
        jTabbedPane.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);
        add = createContent( -1);
        addBTC = new ButtonTabComponent(jTabbedPane, false);
        jTabbedPane.add("  +  ", add);
        jTabbedPane.setTabComponentAt(0, addBTC);
        int id = addGame();
        showGame(id);
        this.setPreferredSize(new Dimension(806, 666));
        this.setTitle(Main.title);
        this.pack();
        this.setLocationRelativeTo(null);
    }
    public int addGame(){
        ProcessBuilder processBuilder = getProcess(index);
        processBuilder.redirectErrorStream(true);
        Process process = null;
        try {
            process = processBuilder.start();
            Process finalProcess = process;
            int id = index;
            new Thread(() -> {
                int len;
                InputStream in = finalProcess.getInputStream();
                try {
                    String lastStr = "";
                    for (byte[] bytes = new byte[1024];(len = in.read(bytes)) > 0;){
                        String str = new String(bytes, 0, len);
                        if(str!="" && str!=null){
                            System.out.println(str.toString());
                        }
                        if ((lastStr + str).contains("Rolename:")){
                            String[] strs = (lastStr + str).split("\n");
                            for (String s : strs) {
                                if (s.startsWith("Rolename:")){
                                    jTabbedPane.setTitleAt(id, s.substring(9));
                                }
                            }
                        }
                        lastStr = str;
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }).start();
        } catch (IOException e) {
            e.printStackTrace();
            return -1;
        }
        jTabbedPane.remove(index);
        games.put(index, process);
        JPanel tab = createContent(index);
        ButtonTabComponent btc = new ButtonTabComponent(jTabbedPane, true);
        jTabbedPane.add(tab, GameClient.BT, index);
        jTabbedPane.add(add, "+", index + 1);
        jTabbedPane.setTabComponentAt(index, btc);
        jTabbedPane.setTabComponentAt(index + 1, addBTC);
        return index++;
    }
    public void removeGame(int id){
        jTabbedPane.setTabComponentAt(id, new JLabel());
    }
    public void showGame(int id){
        Main.lastX = -1;
        Main.lastY = -1;
        shouId = id;
    }
    public JSplitPane getJSplitPane() {
        return jSplitPane;
    }

    public HashMap<Integer, Process> getGames() {
        return games;
    }

    public int getShouId() {
        return shouId;
    }
    public ProcessBuilder getProcess(int id){
        List<String> res = new ArrayList<>();
        if (Main.debug) {
            res.add("\"D:\\jdk\\bin\\java.exe\"");
            res.add("-Dfile.encoding=UTF-8");
            res.add("-classpath");
            res.add("\""+ Main.dir +"\\bin;" +
                    Main.dir + "\\jre\\lib\\charsets.jar;" +
                    Main.dir + "\\jre\\lib\\deploy.jar;" +
                    Main.dir + "\\jre\\lib\\ext\\access-bridge-64.jar;" +
                    Main.dir + "\\jre\\lib\\ext\\cldrdata.jar;" +
                    Main.dir + "\\jre\\lib\\ext\\dnsns.jar;" +
                    Main.dir + "\\jre\\lib\\ext\\jaccess.jar;" +
                    Main.dir + "\\jre\\lib\\ext\\jfxrt.jar;" +
                    Main.dir + "\\jre\\lib\\ext\\localedata.jar;" +
                    Main.dir + "\\jre\\lib\\ext\\nashorn.jar;" +
                    Main.dir + "\\jre\\lib\\ext\\sunec.jar;" +
                    Main.dir + "\\jre\\lib\\ext\\sunjce_provider.jar;" +
                    Main.dir + "\\jre\\lib\\ext\\sunmscapi.jar;" +
                    Main.dir + "\\jre\\lib\\ext\\sunpkcs11.jar;" +
                    Main.dir + "\\jre\\lib\\ext\\zipfs.jar;" +
                    Main.dir + "\\jre\\lib\\javaws.jar;" +
                    Main.dir + "\\jre\\lib\\jce.jar;" +
                    Main.dir + "\\jre\\lib\\jfr.jar;" +
                    Main.dir + "\\jre\\lib\\jfxswt.jar;" +
                    Main.dir + "\\jre\\lib\\jsse.jar;" +
                    Main.dir + "\\jre\\lib\\management-agent.jar;" +
                    Main.dir + "\\jre\\lib\\plugin.jar;" +
                    Main.dir + "\\jre\\lib\\resources.jar;" +
                    Main.dir + "\\jre\\lib\\rt.jar;" +
                    Main.dir + "\\jre\\lib\\security\\local_policy.jar;" +
                    Main.dir + "\\jre\\lib\\security\\US_export_policy.jar;" +
                    Main.dir + "\\libs\\commons-beanutils-1.8.0.jar;" +
                    Main.dir + "\\libs\\commons-beanutils-core-1.8.2.jar;" +
                    Main.dir + "\\libs\\commons-codec-1.3.jar;" +
                    Main.dir + "\\libs\\commons-collections-3.2.1.jar;" +
                    Main.dir + "\\libs\\commons-dbutils-1.3.jar;" +
                    Main.dir + "\\libs\\commons-httpclient-3.0-rc4.jar;" +
                    Main.dir + "\\libs\\commons-jexl-2.0.1.jar;" +
                    Main.dir + "\\libs\\commons-lang-2.6.jar;" +
                    Main.dir + "\\libs\\commons-logging-1.0.4.jar;" +
                    Main.dir + "\\libs\\commons-logging-1.1.1.jar;" +
                    Main.dir + "\\libs\\dom4j-1.6.1.jar;" +
                    Main.dir + "\\libs\\gson-2.2.4.jar;" +
                    Main.dir + "\\libs\\jl1.0.1.jar;" +
                    Main.dir + "\\libs\\mp3spi1.9.5.jar;" +
                    Main.dir + "\\libs\\netty-all-4.1.19.Final-sources.jar;" +
                    Main.dir + "\\libs\\netty-all-4.1.19.Final.jar;" +
                    Main.dir + "\\libs\\tritonus_share.jar;" +
                    Main.dir + "\\libs\\fastjson-1.2.62.jar;" +
                    Main.dir + "\\libs\\hutool-core-5.7.16.jar;" +
                    Main.dir + "\\libs\\json.jar;" +
                    Main.dir + "\\libs\\commons-io-1.4.jar;\"");
            res.add("org.come.init.Main");
//            res.add("com.main.Main");
            res.add("-index");
            res.add(id + "");
            res.add("-Dfile.encoding=UTF-8");
        }else {
            res.add("天启部落.exe");
            res.add("-index");
            res.add(id + "");
            ProcessBuilder processBuilder = new ProcessBuilder(res);
        }

        ProcessBuilder processBuilder = new ProcessBuilder(res);
//        processBuilder.inheritIO();
        processBuilder.directory(new File( Main.dir + "\\"));
        return processBuilder;
    }

    private JPanel createContent(int id) {
        JPanel panel = new JPanel(){
            @Override
            public void setVisible(boolean aFlag) {
                if (aFlag == isVisible())return;
                super.setVisible(aFlag);
                if (aFlag) {
                    if (id >= 0) {
                        if (TabJFrame.shouId != id) showGame(id);
                    } else {
                        if (index > 0 && !Main.addIng) {
                            int ii = TabJFrame.shouId;
                            Main.addIng = true;
                            addGame();
                            jTabbedPane.setSelectedIndex(ii);
                            Main.addIng = false;
                        }
                    }
                }
            }
        };
        panel.setBackground(Color.BLACK);
        //创建一个label
        JLabel label = new JLabel("游戏正在加载中.....");
        label.setForeground(Color.YELLOW);
        //设置label的文本格式
        label.setHorizontalAlignment(JLabel.CENTER);
        //将label放入panel中
        panel.add(label);
        return panel;

    }
}
