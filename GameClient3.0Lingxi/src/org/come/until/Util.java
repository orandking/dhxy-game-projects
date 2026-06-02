package org.come.until;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Random;
import java.util.Vector;
import java.util.regex.Pattern;

import javax.swing.ImageIcon;
import javax.swing.JTextField;

import org.come.Frame.TestsmallmapJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.GameJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.bean.LoginResult;
import org.come.bean.Mapmodel;
import org.come.entity.Mount;
import org.come.model.Door;
import org.come.model.Gamemap;
import org.come.npc.Creeps;
import org.come.socket.GameClient;

import com.tool.PlayerKill.PKSys;
import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;
import com.tool.time.TimeLimit;
import org.come.worldmap.TestscitymapJframe;

/*
 * 初始化地图属性和人物位置
 */
public class Util {
    public static long nowtime = 0;
    /** 对话框停留时间绘制次数 */
    public static int TIME_CHAT2 = 108;
    /** 对话框停留时间 */
    public static long TIME_CHAT = 2500;
    /** 清除tcp时间 */
    public static long TIME_TCP = 180000;
    /** 障碍物格子 */
    public static final int CELL_WIDTH = 20;
    /** 移动触发暗雷怪的间隔 */
    public final static int CREEPS = 320;
    // 是否隐藏称谓
    public static boolean hideTitle = true;
    /** 属于触发暗雷怪地图 */
    public static boolean CREEPSMAP = false;
    /** 随机数产生 */
    public static Random random = new Random();
    public static int ditubianma = 0;
    //世界地图
    public static int ditubianma2 = 0;
    /** 地图运行时间 */
    public static long maptime = 0;
    /** 地图参数 */
    public static Mapmodel mapmodel = new Mapmodel();
    //世界地图
    public static Mapmodel mapmodel2 = new Mapmodel();
    /** 北京时间 */
    private static long BJTime;
    /** 背包锁 */
    public static boolean canBuyOrno = false;
    /** 坐骑技能效果系数 */
    public static double[] xishu = { 0.3, 0.3, 0.7, 0.7, 0, 0, 10000, 10000, 1.2 };
    public static double[][] zuoqi = { { 4.115226337, 1.141552511 }, { 14.40329218, 3.99543379 }, { 4.8, 1.333333333 },
            { 14.4, 4 }, { 14.4, 4 }, { 3.6, 1 }, { 7.2, 2 }, { 4.8, 1.333333333 }, { 7.2, 2 }, { 4.8, 1.333333333 },
            { 7.2, 2 }, { 4.8, 1.333333333 }, { 7.2, 2 }, { 7.2, 2 }, { 4.8, 1.333333333 }, { 7.2, 2 }, { 14.4, 4 },
            { 4.8, 1.333333333 }, { 7.2, 2 }, { 4.8, 1.333333333 }, { 3.6, 1 }, { 14.4, 4 }, { 7.2, 2 } };
    // 金币上限313611232
    public static BigDecimal GoldUP = new BigDecimal("999999999999");
    public static Vector<String> vector = new Vector<String>();
    static {
        BJTime = new Long("1587606505273");
        vector.add("成员名称");
        vector.add("职务");
        vector.add("种族");
        vector.add("等级");
        vector.add("贡献");
        vector.add("成就");
        vector.add("上线时间");
    }
    public static Vector<String> vector2 = new Vector<String>();
    static {
        vector2.add("名字");
        vector2.add("等级");
        vector2.add("种族");
        vector2.add("性别");
    }
    public static Vector<String> vector3 = new Vector<String>();
    static {
        vector3.add("");
        vector3.add("");
        vector3.add("");
        vector3.add("");
    }

    // 判断非法字符
    public static boolean isIllegal(String name) {
        boolean bool = true;
        String ss = "管理|GM|gm|Gm|gM|卖|物集|菜|新开|群|号|币|艹|贱";
        String[] v = ss.split("\\|");
        for (int i = 0; i < v.length; i++) {
            if (name.contains(v[i])) {
                bool = false;
                break;
            }
        }
        return bool;
    }

    // 初始化时间
    public static void uptime(String uptime) {
        try {
            BJTime = Long.parseLong(uptime) + 3000;
        } catch (Exception e) {
            // TODO: handle exception
            BJTime = WebTimeUntil.getNetworkTime();
        }
    }
    //世界地图
    public synchronized static void loadMap1(Gamemap gm){
        ditubianma2=Integer.parseInt(gm.getMapid());
        mapmodel2.setGamemap1(gm);
        List<Door> doors = new ArrayList<>();
        if (gm.getMapway() != null) {
            List<String> strings = SplitStringTool.splitString(gm.getMapway());
            for (int i = 0; i < strings.size(); i++) {
                doors.add(UserMessUntil.getDoor(strings.get(i)));
            }
        }
        GregorianCalendar calendar = new GregorianCalendar();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        if ((ditubianma2 == 1193 || ditubianma2 == 1207) && (hour >= 19 || hour <= 7)) {
            mapmodel2.getjMap().loadMap(new File("resource/map/" + ditubianma2 + "1.map"), doors);
        } else {
            mapmodel2.getjMap().loadMap(new File("resource/map/" + ditubianma2 + ".map"), doors);
        }
        // 重置大小
        mapmodel2.Mapsize();
        try {
            Image image = null;
            if ((ditubianma2 == 1193 || ditubianma2 == 1207) && (hour >= 19 || hour <= 7)) {
                image = new ImageIcon("resource/smap/s" + ditubianma2 + "1.png").getImage();
            }else{
                image = new ImageIcon("resource/smap/s" + ditubianma2 + ".png").getImage();
            }
            if (image.getWidth(null) <= 0) {
                TestscitymapJframe.getTestscitymapJframe().setBounds(100, 50, 50, 50);
            } else {
                TestscitymapJframe.getTestscitymapJframe().setBounds(100, 50, image.getWidth(null) + 50,
                        image.getHeight(null) + 50);
            }
            mapmodel2.MiniMap2(image);
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    public synchronized static void loadMap(int mapid, int x, int y) {
        if (ditubianma == mapid) {
        	if (GameJpanel.isAlpha) {
				GameJpanel.alpha = 0.35f;
			} else {
				GameJpanel.isAlpha = true;
			}
            mapmodel.force(x, y);
            return;
        }
        if (mapid == 3333) {
            FormsManagement.showForm(9);
        } else if (ditubianma == 3333) {
            FormsManagement.HideForm(9);
        }
        ditubianma = mapid;
        maptime = 0;
        Gamemap gamemap = UserMessUntil.getAllmapbean().getAllMap().get(ditubianma + "");
        mapmodel.setGamemap(gamemap);
        // 加载传送门
        List<Door> doors = new ArrayList<>();
        if (gamemap.getMapway() != null) {
            List<String> strings = SplitStringTool.splitString(gamemap.getMapway());
            for (int i = 0; i < strings.size(); i++) {
                doors.add(UserMessUntil.getDoor(strings.get(i)));
            }
        }
        mapmodel.setDoors(doors);
        ImageMixDeal.NpcLoad(gamemap.getMapnpc());
        DarkCreeps(gamemap.getMonster());
        GregorianCalendar calendar = new GregorianCalendar();
		int hour = calendar.get(Calendar.HOUR_OF_DAY);
		if ((ditubianma == 1193 || ditubianma == 1207) && (hour >= 20 || hour <= 6)) {
			mapmodel.getjMap().loadMap(new File("resource/map/" + ditubianma + "1.map"),doors);
		} else {
			mapmodel.getjMap().loadMap(new File("resource/map/" + ditubianma + ".map"),doors);
		}
        // 重置大小
        mapmodel.Mapsize();
        mapmodel.force(x, y);
        try {
            Image image = null;
            if ((ditubianma == 1193 || ditubianma == 1207) && (hour >= 19 || hour <= 7)) {
                image = new ImageIcon("resource/smap/s" + ditubianma + "1.png").getImage();
            }else{
                image = new ImageIcon("resource/smap/s" + ditubianma + ".png").getImage();
            }
            if (image.getWidth(null) <= 0) {
                TestsmallmapJframe.getTestsmallmapJframe().setBounds(70, 80, 50, 50);
            } else {
                TestsmallmapJframe.getTestsmallmapJframe().setBounds(70, 80, image.getWidth(null) + 50,
                        image.getHeight(null) + 50);
            }
            mapmodel.MiniMap(image);
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        // 进入游戏判断是否播放背景音乐
        if (Music.kz1) {
            try {
                Music.addbeijing(gamemap.getMusic() + ".mp3");
            } catch (Exception e) {
                // TODO Auto-generated catch block
                // e.printStackTrace();
            }
        }
    }


    public static void dogame(LoginResult loginResult) {
        int x = loginResult.getX().intValue();
        int y = loginResult.getY().intValue();
        int map_id = loginResult.getMapid().intValue();
        boolean isCM = ditubianma != map_id;
        if (isCM) {
        	 CREEPSMAP = false;
        }
        loadMap(map_id, x, y);
        ZhuJpanel.getxAndY().setText(loginResult.getX() / 20 + "," + loginResult.getY() / 20);
        ZhuJpanel.getMapName().setText(mapmodel.getGamemap().getMapname());
        if (isCM) {
            if (PKSys.getPkSys().getPk1() > 4) {
                if (PKSys.getPkSys().getPk2() == 0) {
                    String[] v = ImageMixDeal.userimg.getTeams();
                    if (v != null && !CREEPSMAP && random.nextInt(100) < 30) {
                        // 判断是否进城遇到天兵抓人
                        Creeps.getfight(15);
                    } else {
                        ZhuFrame.getZhuJpanel().addPrompt2("你当前有" + PKSys.getPkSys().getPk1() + "点PK标志,进城有惊喜");
                    }
                }
            }
        }
    }

    /** 判断是否遇上暗雷怪 */
    public static void GotoCreeps() {
        if (random.nextInt(CREEPS) == 0) {
            if (good()) {
                Creeps.yeguai();
            }
        }
    }

    /** 判断是否有躲避暗雷怪道具 true 没有 */
    public static boolean good() {
        if (ImageMixDeal.userimg.getRoleShow().getFighting() != 0)
            return false;
        if (TimeLimit.getLimits().getLimit("摄妖香") != null) {
            if (AnalysisString.lvlint(ImageMixDeal.userimg.getRoleShow().getGrade()) - 10 > Integer.parseInt(mapmodel
                    .getGamemap().getMaplvl())) {
                return false;
            }
        }
        return true;
    }

    /** 判断该地图是否有暗雷怪 */
    public static void DarkCreeps(String ids) {
        if (ids == null || ids.equals("")) {
            CREEPSMAP = false;
        } else {
            CREEPSMAP = true;
        }
    }

    /** 根据id换取性别0女 1男 */
    public static int getSex(BigDecimal se) {
        int id = se.intValue() % 10;
        return (id == 1 || id == 2 || id == 3 || id == 7 || id == 9) ? 1 : 0;
    }

    /** 根据id换取性别0女 1男 */
    public static String getSexSting(BigDecimal se) {
        int id = se.intValue() % 10;
        return (id == 1 || id == 2 || id == 3 || id == 7 || id == 9) ? "男" : "女";
    }

    /** 种族 */
    public static int getRace(BigDecimal se) {
        if (se == null) {
            return 0;
        }
        int id = se.intValue();
        if (id >= 20001 && id <= 20010) {
            return 10001;
        } else if (id >= 21001 && id <= 21010) {
            return 10002;
        } else if (id >= 22001 && id <= 22010) {
            return 10003;
        } else if (id >= 23001 && id <= 23010) {
            return 10004;
        } else {
            return 10005;
        }
    }

    /** 种族 */
    public static String getRaceSting(BigDecimal se) {
        if (se == null) {
            return "";
        }
        int id = se.intValue();
        if (id >= 20001 && id <= 20010) {
            return "人";
        } else if (id >= 21001 && id <= 21010) {
            return "魔";
        } else if (id >= 22001 && id <= 22010) {
            return "仙";
        } else if (id >= 23001 && id <= 23010) {
            return "鬼";
        } else {
            return "龙";
        }
    }

    /** 判断字符串是否含有特殊符号 **/
    public static boolean special(String ChangeName) {
        String[] a = { "!", "|", "*", "&", "@", "#", "$", "%", "^", "/" };
        for (int i = 0; i < a.length; i++) {
            if (ChangeName.indexOf(a[i]) != -1) {
                return false;
            }
        }
        return true;
    }

    public final static BigDecimal b1 = new BigDecimal(10000);
    public final static BigDecimal b2 = new BigDecimal(100000);
    public final static BigDecimal b3 = new BigDecimal(1000000);
    public final static BigDecimal b4 = new BigDecimal(10000000);
    public final static BigDecimal b5 = new BigDecimal(100000000);
    public final static BigDecimal b6 = new BigDecimal(1000000000);

    /** 判断金币颜色变化 */
    public static void drawMoney(Graphics g, int x, int y) {
        BigDecimal money = RoleData.getRoleData().getLoginResult().getGold();
        drawPrice(g, money, x, y);
    }
    public static void drawbangyu(Graphics g, int x, int y) {
        BigDecimal money = RoleData.getRoleData().getLoginResult().getSavegold();
        drawPrice(g, money, x, y);
    }

    /** 判断单价/总价颜色变化 */
    public static void drawPrice(Graphics g, BigDecimal money, int x, int y) {
        if (money.compareTo(b1) < 0) {
            g.setColor(Color.white);
        } else if (money.compareTo(b2) < 0) {
            g.setColor(new Color(36, 219, 118));
        } else if (money.compareTo(b3) < 0) {
            g.setColor(new Color(253, 68, 221));
        } else if (money.compareTo(b4) < 0) {
            g.setColor(new Color(251, 217, 50));
        } else if (money.compareTo(b5) < 0) {
            g.setColor(new Color(0, 239, 239));
        } else if (money.compareTo(b6) < 0) {
            g.setColor(Color.GREEN);
        } else {
            g.setColor(Color.RED);
        }
        g.setFont(UIUtils.TEXT_FONT1);
        if (money.compareTo(new BigDecimal(1000)) >= 0) {
            String str = money.toString();
            StringBuffer gold = new StringBuffer(str);
            int index;
            for (index = gold.length() - 3; index > 0; index -= 3) {
                gold.insert(index, ',');
            }
            g.drawString(gold.toString(), x, y);
        } else {
            g.drawString(money.toString(), x, y);
        }
    }

    /**
     * 根据金币数量改变输入框字体颜色
     */
    public static void changeTextColor(JTextField field, BigDecimal money) {
        if (money.compareTo(b1) < 0) {
            field.setForeground(Color.white);
        } else if (money.compareTo(b2) < 0) {
            field.setForeground(new Color(36, 219, 118));
        } else if (money.compareTo(b3) < 0) {
            field.setForeground(new Color(253, 68, 221));
        } else if (money.compareTo(b4) < 0) {
            field.setForeground(new Color(251, 217, 50));
        } else if (money.compareTo(b5) < 0) {
            field.setForeground(new Color(0, 239, 239));
        } else if (money.compareTo(b6) < 0) {
            field.setForeground(Color.GREEN);
        } else {
            field.setForeground(Color.RED);
        }
    }

    /**
     * 判断一个子符串中都是数字
     */
    public static boolean isNumeric(String str) {
        Pattern pattern = Pattern.compile("[0-9]*");
        return pattern.matcher(str).matches();
    }

    /**
     * 读取文本文件
     */
    public static List<String> readGG(String path) {
        List<String> gg = new ArrayList<>();
        String read;
        try {
            FileInputStream fis = new FileInputStream(new File(path));
            InputStreamReader isr = new InputStreamReader(fis, "UTF-8");
            BufferedReader br = new BufferedReader(isr);
            try {
                while ((read = br.readLine()) != null) {
                    gg.add(read);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            br.close();
            isr.close();
            fis.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return gg;
    }

    /** 读取记录用户密码文件 */
    public static String readUserPwd(){
        try {
            if(GameClient.Mac=="" ||GameClient.Mac==null)
                GameClient.Mac = GameClient.getLocalMac();
        } catch (Exception e) {
            e.printStackTrace();
        }
        String value = readTxt("resource/other/RecordUser.txt");
        if(value==null||"".equals(value)){
        	return "";
        }
        String value2 = NewAESUtil.AESJDKDncode(value);
        if (value2 == null) {
            if (value.indexOf("=") != -1) {
                writeUserPwd(value);
                return value;
            }
            return "";
        }
        value2 = value2.substring(13);
        if (value2.startsWith(GameClient.Mac)) {
            return value2.substring(17);
        }
        return "";
    }

    /** 添加记录用户密码文件 */
    public static void writeUserPwd(String text) {
        try {
            System.out.println(GameClient.Mac);
            String filein = GameClient.Mac + text;
            OutputStreamWriter write = new OutputStreamWriter(new FileOutputStream(new File(
                    "resource/other/RecordUser.txt")), "UTF-8");
            BufferedWriter writer = new BufferedWriter(write);
            writer.write(NewAESUtil.AESJDKEncode(filein));
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** 读取文本文件 */
    public static String readTxt(String path) {
        String readStr = "";
        String read;
        try {
            File file = new File(path);
            if (!file.exists()) {
                return null;
            }
            FileInputStream fis = new FileInputStream(file);
            InputStreamReader isr = new InputStreamReader(fis, "UTF-8");
            BufferedReader br = new BufferedReader(isr);
            try {
                while ((read = br.readLine()) != null) {
                    readStr = readStr + read;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            br.close();
            isr.close();
            fis.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return readStr;
    }

    /** 将坐骑几率改成百分比形式 */
    public static String changeToPercentage(String mountskillmsg) {
        String newmsg = "";
        String[] strings = mountskillmsg.split("\\=");

        if (strings[0].equals("抗三尸虫")) {
            newmsg = strings[0] + "+" + Integer.parseInt(strings[1]);
        } else {
            newmsg = strings[0] + "+" + (int) (Float.parseFloat(strings[1]) * 100) + "%";
        }
        return newmsg;
    }

    /** 计算坐骑技能四维加成的方法 */
    public static String calculateAdditionBase(Mount mount, String skillname) {
        if (skillname.equals("夺命追魂")) {
            return returnsCalculation("SP", mount, "夺命追魂");
        } else if (skillname.equals("天雷怒火")) {
            return returnsCalculation("MP", mount, "天雷怒火");
        } else if (skillname.equals("金身不坏")) {
            return returnsCalculation("HP", mount, "金身不坏");
        } else if (skillname.equals("破釜沉舟")) {
            return returnsCalculation("AP", mount, "破釜沉舟");
        } else if (skillname.equals("兴风作浪")) {
            return returnsCalculation("MP", mount, "兴风作浪");
        } else if (skillname.equals("天神护体")) {
            return returnsCalculation("SP", mount, "天神护体");
        } else if (skillname.equals("后发制人")) {
            return returnsCalculation("HP", mount, "后发制人");
        } else if (skillname.equals("万劫不复")) {
            return returnsCalculation("MP", mount, "万劫不复");
        } else if (skillname.equals("心如止水")) {
            return returnsCalculation("HP", mount, "心如止水");
        }
        return null;
    }

    /** 计算坐骑技能加成的方法 */
    public static String calculateAddition(Mount mount, String skillname) {
        String value = "";
        // 判断是什么种族坐骑
        // 判断是几阶的技能
        if (skillname.equals("夺命追魂")) {
            String s1 = returnsCalculation("SP", mount, "夺命追魂");
            String s2 = returnsCalculation("连击率", mount, "夺命追魂");
            String s3 = returnsCalculation("致命", mount, "夺命追魂");
            String s4 = returnsCalculation("命中", mount, "夺命追魂");
            value = s1 + "|" + s2 + "|" + s3 + "|" + s4;
        } else if (skillname.equals("天雷怒火")) {
            String s1 = returnsCalculation("MP", mount, "天雷怒火");
            String s2 = returnsCalculation("火法伤害", mount, "天雷怒火");
            String s3 = returnsCalculation("雷法伤害", mount, "天雷怒火");
            String s4 = returnsCalculation("抗火", mount, "天雷怒火");
            String s5 = returnsCalculation("抗雷", mount, "天雷怒火");
            String s6 = returnsCalculation("抗鬼火", mount, "天雷怒火");
            value = s1 + "|" + s2 + "|" + s3 + "|" + s4 + "|" + s5 + "|" + s6;
        } else if (skillname.equals("金身不坏")) {
            String s1 = returnsCalculation("HP", mount, "金身不坏");
            String s2 = returnsCalculation("抗物理", mount, "金身不坏");
            String s3 = returnsCalculation("抗震慑", mount, "金身不坏");
            String s4 = returnsCalculation("抗中毒", mount, "金身不坏");
            String s5 = returnsCalculation("抗三尸虫", mount, "金身不坏");
            value = s1 + "|" + s2 + "|" + s3 + "|" + s4 + "|" + s5;
        } else if (skillname.equals("破釜沉舟")) {
            String s1 = returnsCalculation("AP", mount, "破釜沉舟");
            String s2 = returnsCalculation("狂暴", mount, "破釜沉舟");
            String s3 = returnsCalculation("忽视防御几率", mount, "破釜沉舟");
            String s4 = returnsCalculation("忽视防御程度", mount, "破釜沉舟");
            value = s1 + "|" + s2 + "|" + s3 + "|" + s4;
        } else if (skillname.equals("兴风作浪")) {
            String s1 = returnsCalculation("MP", mount, "兴风作浪");
            String s2 = returnsCalculation("风法伤害", mount, "兴风作浪");
            String s3 = returnsCalculation("水法伤害", mount, "兴风作浪");
            String s4 = returnsCalculation("抗风法", mount, "兴风作浪");
            String s5 = returnsCalculation("抗水法", mount, "兴风作浪");
            String s6 = returnsCalculation("抗鬼火", mount, "兴风作浪");
            value = s1 + "|" + s2 + "|" + s3 + "|" + s4 + "|" + s5 + "|" + s6;
        } else if (skillname.equals("天神护体")) {
            String s1 = returnsCalculation("SP", mount, "天神护体");
            String s2 = returnsCalculation("抗风法", mount, "天神护体");
            String s3 = returnsCalculation("抗火法", mount, "天神护体");
            String s4 = returnsCalculation("抗水法", mount, "天神护体");
            String s5 = returnsCalculation("抗雷法", mount, "天神护体");
            String s6 = returnsCalculation("抗鬼火", mount, "天神护体");
            value = s1 + "|" + s2 + "|" + s3 + "|" + s4 + "|" + s5 + "|" + s6;
        } else if (skillname.equals("后发制人")) {
            String s1 = returnsCalculation("HP", mount, "后发制人");
            String s2 = returnsCalculation("狂暴", mount, "后发制人");
            value = s1 + "|" + s2;
        } else if (skillname.equals("万劫不复")) {
            String s1 = returnsCalculation("MP", mount, "万劫不复");
            String s2 = returnsCalculation("加强风", mount, "万劫不复");
            String s3 = returnsCalculation("加强火", mount, "万劫不复");
            String s4 = returnsCalculation("加强水", mount, "万劫不复");
            String s5 = returnsCalculation("加强雷", mount, "万劫不复");
            value = s1 + "|" + s2 + "|" + s3 + "|" + s4 + "|" + s5;
        } else if (skillname.equals("心如止水")) {
            String s1 = returnsCalculation("HP", mount, "心如止水");
            String s2 = returnsCalculation("抗昏睡", mount, "心如止水");
            String s3 = returnsCalculation("抗封印", mount, "心如止水");
            String s4 = returnsCalculation("抗中毒", mount, "心如止水");
            String s5 = returnsCalculation("抗混乱", mount, "心如止水");
            String s6 = returnsCalculation("抗遗忘", mount, "心如止水");
            value = s1 + "|" + s2 + "|" + s3 + "|" + s4 + "|" + s5 + "|" + s6;
        }
        return value;
    }

    /**
     * 计算技能效果的方法
     */
    public static String returnsCalculation(String mes, Mount mount, String skillname) {
        double zjxz = 1;
        if (mount.getMountid() == 2 || mount.getMountid() == 4) {
            zjxz = 1.2;
        }
        int grade = mount.getMountlvl();// 等级
        if (grade > 100) {
            grade -= 100;
        }
        // 最新的坐骑属性
        int lingxing = (int) Math.floor(mount.getSpri() + (float) grade / 10 * mount.getSpri() / 2);
        int liliang = (int) Math.floor(mount.getPower() + (float) grade / 10 * mount.getPower() / 2);
        int genggu = (int) Math.floor(mount.getBone() + (float) grade / 10 * mount.getBone() / 2);
        int shulian = mount.getProficiency();// 熟练度
        // 计算出来的技能效果值
        double jnxgz = 0;
        if (mes.equals("HP")) {
            if (skillname.equals("金身不坏")) {
                jnxgz = (genggu * xishu[2] + lingxing * xishu[4] + liliang * xishu[1]) * zjxz / zuoqi[4][0] + shulian
                        / 10000 / zuoqi[4][1];
            } else if (skillname.equals("后发制人")) {
                jnxgz = (genggu * xishu[0] + lingxing * xishu[4] + liliang * xishu[3]) * zjxz / zuoqi[16][0] + shulian
                        / xishu[7] / zuoqi[16][1];
            } else if (skillname.equals("心如止水")) {
                jnxgz = (genggu * xishu[2] + lingxing * xishu[1] + liliang * xishu[5]) * zjxz / zuoqi[1][0] + shulian
                        / xishu[6] / zuoqi[1][1];
            }
        } else if (mes.equals("MP")) {
            if (skillname.equals("天雷怒火")) {
                jnxgz = (genggu * xishu[4] + lingxing * xishu[3] + liliang * xishu[0]) * zjxz / zuoqi[13][0] + shulian
                        / xishu[6] / zuoqi[13][1];
            } else if (skillname.equals("兴风作浪")) {
                jnxgz = (genggu * xishu[1] + lingxing * xishu[2] + liliang * xishu[5]) * zjxz / zuoqi[10][0] + shulian
                        / xishu[6] / zuoqi[10][1];
            } else if (skillname.equals("万劫不复")) {
                jnxgz = (genggu * xishu[5] + lingxing * 1 + liliang * xishu[4]) * zjxz / zuoqi[8][0] + shulian
                        / xishu[6] / zuoqi[8][1];
            }
        } else if (mes.equals("AP")) {
            jnxgz = (genggu * xishu[5] + lingxing * xishu[4] + liliang * 1) * zjxz / zuoqi[18][0] + shulian / xishu[7]
                    / zuoqi[18][1];
        } else if (mes.equals("SP")) {
            if (skillname.equals("夺命追魂")) {
                jnxgz = (genggu * xishu[4] + lingxing * xishu[0] + liliang * xishu[3]) * zjxz / zuoqi[21][0] + shulian
                        / xishu[6] / zuoqi[21][1];
            } else if (skillname.equals("天神护体")) {
                jnxgz = (genggu * 1 + lingxing * xishu[4] + liliang * xishu[4]) * zjxz / zuoqi[3][0] + shulian
                        / xishu[6] / zuoqi[3][1];
            }
        } else if (mes.equals("连击率") || mes.equals("致命") || mes.equals("命中")) {
            jnxgz = (genggu * xishu[5] + lingxing * xishu[1] + liliang * xishu[2]) * zjxz / zuoqi[22][0] + shulian
                    / 10000 / zuoqi[22][1];
        } else if (mes.equals("抗鬼火")) {
            if (skillname.equals("天神护体")) {
                jnxgz = (genggu * 1 + lingxing * xishu[4] + liliang * xishu[4]) * zjxz / zuoqi[2][0] + shulian
                        / xishu[6] / zuoqi[2][1];
            } else if (skillname.equals("天雷怒火")) {
                jnxgz = (genggu * xishu[4] + lingxing * xishu[2] + liliang * xishu[1]) * zjxz / zuoqi[15][0] + shulian
                        / xishu[6] / zuoqi[15][1];
            } else if (skillname.equals("兴风作浪")) {
                jnxgz = (genggu * xishu[1] + lingxing * xishu[2] + liliang * xishu[5]) * zjxz / zuoqi[12][0] + shulian
                        / xishu[6] / zuoqi[12][1];
            }
        } else if (mes.equals("抗风法") || mes.equals("抗火法") || mes.equals("抗水法") || mes.equals("抗雷法")) {
            if (skillname.equals("天神护体")) {
                jnxgz = (genggu * 1 + lingxing * xishu[4] + liliang * xishu[4]) * zjxz / zuoqi[2][0] + shulian
                        / xishu[6] / zuoqi[2][1];
            } else if (skillname.equals("兴风作浪")) {
                jnxgz = (genggu * xishu[1] + lingxing * xishu[2] + liliang * xishu[5]) * zjxz / zuoqi[12][0] + shulian
                        / xishu[6] / zuoqi[12][1];
            } else if (skillname.equals("天雷怒火")) {
                jnxgz = (genggu * xishu[4] + lingxing * xishu[2] + liliang * xishu[1]) * zjxz / zuoqi[15][0] + shulian
                        / xishu[6] / zuoqi[15][1];
            }
        } else if (mes.equals("火法伤害") || mes.equals("雷法伤害") || mes.equals("火雷伤害")) {
            jnxgz = (genggu * xishu[5] + lingxing * xishu[3] + liliang * xishu[0]) * zjxz / zuoqi[14][0] + shulian
                    / 10000 / zuoqi[14][1];
        } else if (mes.equals("抗火雷")) {
            jnxgz = (genggu * xishu[4] + lingxing * xishu[2] + liliang * xishu[1]) * zjxz / zuoqi[15][0] + shulian
                    / xishu[6] / zuoqi[15][1];
        } else if (mes.equals("抗物理")) {
            jnxgz = (genggu * xishu[3] + lingxing * xishu[5] + liliang * xishu[0]) * zjxz / zuoqi[5][0] + shulian
                    / xishu[6] / zuoqi[5][1];
        } else if (mes.equals("抗震慑")) {
            jnxgz = (genggu * xishu[3] + lingxing * xishu[4] + liliang * xishu[1]) * zjxz / zuoqi[6][0] + shulian
                    / xishu[6] / zuoqi[6][1];
        } else if (mes.equals("抗中毒")) {
            if (skillname.equals("金身不坏")) {
                jnxgz = (genggu * xishu[2] + lingxing * xishu[4] + liliang * xishu[0]) * zjxz / zuoqi[7][0] + shulian
                        / 10000 / zuoqi[7][1];
            } else if (skillname.equals("心如止水")) {
                jnxgz = (genggu * xishu[3] + lingxing * xishu[0] + liliang * xishu[4]) * zjxz / zuoqi[0][0] + shulian
                        / xishu[7] / zuoqi[0][1];
            }
        } else if (mes.equals("抗三尸虫")) {
            jnxgz = (genggu * xishu[2] + lingxing * xishu[4] + liliang * xishu[0]) * 125 / 3 + shulian * 1500 / 100000;
            ;
        } else if (mes.equals("狂暴")) {
            if (skillname.equals("破釜沉舟")) {
                jnxgz = (genggu * xishu[4] + lingxing * xishu[4] + liliang * 1) * zjxz / zuoqi[19][0] + shulian
                        / xishu[6] / zuoqi[19][1];
            } else if (skillname.equals("后发制人")) {
                jnxgz = (genggu * xishu[1] + lingxing * xishu[5] + liliang * xishu[3]) * zjxz / zuoqi[17][0] + shulian
                        / xishu[6] / zuoqi[17][1];
            }
        } else if (mes.equals("忽视防御几率") || mes.equals("忽视防御程度")) {
            jnxgz = (genggu * xishu[4] + lingxing * xishu[5] + liliang * 1) * zjxz / zuoqi[20][0] + shulian / xishu[6]
                    / zuoqi[20][1];
        } else if (mes.equals("风法伤害") || mes.equals("水法伤害")) {
            jnxgz = (genggu * xishu[0] + lingxing * xishu[3] + liliang * xishu[5]) * zjxz / zuoqi[11][0] + shulian
                    / xishu[6] / zuoqi[11][1];
        } else if (mes.equals("加强风") || mes.equals("加强火") || mes.equals("加强水") || mes.equals("加强雷")) {
            jnxgz = (genggu * xishu[5] + lingxing * 1 + liliang * xishu[5]) * zjxz / zuoqi[9][0] + shulian / xishu[6]
                    / zuoqi[9][1];
        } else if (mes.equals("抗昏睡") || mes.equals("抗封印") || mes.equals("抗混乱")) {
            jnxgz = (genggu * xishu[3] + lingxing * xishu[0] + liliang * xishu[4]) * zjxz / zuoqi[0][0] + shulian
                    / xishu[7] / zuoqi[0][1];
        } else if (mes.equals("抗遗忘")) {
            jnxgz = (genggu * xishu[3] + lingxing * xishu[0] + liliang * xishu[4]) * zjxz / zuoqi[0][0] + shulian
                    / xishu[7] / zuoqi[0][1];
        }
        String ss = mes + "=" + keepTwoDecimals(jnxgz / 100);
        if (mes.equals("抗三尸虫")) {
            ss = mes + "=" + (int) keepTwoDecimals(jnxgz);
        }
        return ss;

    }

    /**
     * 保留两位小数的方法
     */
    public static double keepTwoDecimals(Double value) {
        BigDecimal b = new BigDecimal(value);
        double d = b.setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
        return d;
    }

    private static Object object = new Object();

    /** 获取时间参数 */
    public static long getTime() {
        return BJTime;
    }

    /** 根据时间参数做唯一标识 */
    static int s = 0;

    public static long getTime2() {
        synchronized (object) {
            s++;
            BJTime++;
            return BJTime;
        }
    }

    /** 记录时间流逝 */
    public static void addtime(int sj) {
        synchronized (object) {
            sj = sj - s;
            s = 0;
            BJTime += sj;
        }
    }

    static long time;

    /** 点击间隔 */
    public static boolean isM() {
        if (BJTime - time < 200) {
            return true;
        }
        time = BJTime;
        return false;
    }

    /** 判断是否解锁背包 */
    public static boolean isCanBuyOrno() {
        if (!canBuyOrno) {
            if (RoleData.getRoleData().getLoginResult().getPassword() == null) {
                FormsManagement.showForm(32);
            } else{
                FormsManagement.showForm(33);
            }
            return true;
        }
        return false;
    }
}