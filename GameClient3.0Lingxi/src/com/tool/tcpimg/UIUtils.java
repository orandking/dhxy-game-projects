package com.tool.tcpimg;

/*
 * JavaXYQ Source Code
 * by kylixs
 * at 2010-5-15
 * please visit http://javaxyq.googlecode.com
 * or mail to kylixs@qq.com
 */
import java.awt.Color;
import java.awt.Font;
import java.awt.font.TextAttribute;
import java.util.HashMap;
import java.util.Map;

import org.come.until.AnalysisString;
import org.come.until.FontUntil;

/**
 * @author Administrator
 * @date 2010-5-15 create
 */
/**
 * @author HGC 2019年12月9日 下午3:57:12 类名:UIUtils
 */
public class UIUtils {
    public static final Font TEXT_TIP1 = new Font("微软雅黑", 1, 13);
    public static final Font TEXT_FONTZS = FontUntil.getHanYiFont(16);
    public static final Font TEXT_FONTSC = new Font("楷体", Font.PLAIN + Font.BOLD, 18);
    // 人物名字间隔
    public static final int NAMESiZE = 18;
    public static final Font TEXT_FONT10 = new Font("宋体", Font.PLAIN, 10);
    public static final Font TEXT_FONT11 = new Font("宋体", Font.PLAIN, 11);
    /** 字段名:TEXT_FONT "宋体", Font.PLAIN, 12<br> */
    public static final Font TEXT_FONT = new Font("宋体", Font.PLAIN, 12);
    public static final Font TEXT_FONT2 = new Font("宋体", Font.PLAIN, 13);
    public static final Font TEXT_FONT1 = new Font("宋体", Font.PLAIN, 14);
    public static final Font TEXT_FONT1B = new Font("宋体", Font.BOLD, 14);
    public static final Font TEXT_NAME_FONT = new Font("宋体", Font.PLAIN, 16);
    public static final Font TEXT_BOLD_FONT = new Font("宋体", Font.BOLD, 16);
    public static final Font TEXT_FONT22 = new Font("宋体", Font.PLAIN, 18);
    public static final Font TEXT_FONT_17 = new Font("宋体", Font.PLAIN, 17);
    public static final Font TEXT_FONT3 = new Font("宋体", Font.PLAIN, 20);
    public static final Font TEXT_FONT6 = new Font("微软雅体", Font.BOLD, 20);
    // 天演策技能名称
    public static final Font TEXT_FONT5 = new Font("宋体", 1, 19);
    public static final Color COLOR_HURTB3 = new Color(255, 255, 255);//纯白色;
    
//    /** 字段名:TEXT_HYK16 汉仪楷体简 <br> */
//    public static final Font TEXT_HYK16 = FontUntil.getHYKTJFont(16);
//    /** 汉仪小隶书简12号 */
//    public static final Font TEXT_HY12 = FontUntil.getHanYiFont(12);
//    /** 汉仪小隶书简14号 */
//    public static final Font TEXT_HY14 = FontUntil.getHanYiFont(14);
//    /** 汉仪小隶书简16号 */
//    public static final Font TEXT_HY16 = FontUntil.getHanYiFont(16);
//    /** 汉仪小隶书简17号 */
//    public static final Font TEXT_HY17 = FontUntil.getHanYiFont(17);
//    /** 汉仪小隶书简19号 */
//    public static final Font TEXT_HY19 = FontUntil.getHanYiFont(19);
//    /** 汉仪小隶书简24号 */
//    public static final Font TEXT_HY24 = FontUntil.getHanYiFont(24);
//    /** 汉仪小隶书简34号 */
//    public static final Font TEXT_HY34 = FontUntil.getHanYiFont(34);

    public static Font TEXT_HYK14_line; /** 字段名:TEXT_HYK16 汉仪楷体简 <br> */
    public static Font TEXT_HYK14; /** 字段名:TEXT_HYK16 汉仪楷体简 <br> */
    public static Font TEXT_HYK16; /** 字段名:TEXT_HYK16 汉仪楷体简 <br> */
    public static Font TEXT_HYK20; /** 字段名:TEXT_HYK20 汉仪楷体简 <br> */
    public static Font TEXT_HY12; /** 汉仪小隶书简12号 */
    public static Font TEXT_HY14; /** 汉仪小隶书简14号 */
    public static Font TEXT_HY16; /** 汉仪小隶书简16号 */
    public static Font TEXT_HY17; /** 汉仪小隶书简17号 */
    public static Font TEXT_HY19; /** 汉仪小隶书简19号 */
    public static Font TEXT_HY24; /** 汉仪小隶书简24号 */
    public static Font TEXT_HY34; /** 汉仪小隶书简34号 */
    public static Font TEXT_HY88;
    public static Font TEXT_HY192; /** 汉仪小隶书简19号 */
    public static Font TEXT_HY193; /** 汉仪小隶书简19号 */
    static{
        HashMap<TextAttribute, Object> hm = new HashMap<TextAttribute, Object>();
        hm.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON); // 定义是否有下划线
        hm.put(TextAttribute.SIZE, 14); // 定义字号
        hm.put(TextAttribute.FAMILY, "汉仪楷体简"); // 定义字体名
    	Font font=FontUntil.loadFont("font/HYF2GJM_0.TTF");
    	TEXT_HY12=font.deriveFont(Font.LAYOUT_LEFT_TO_RIGHT+Font.BOLD, 12);
    	TEXT_HY14=font.deriveFont(Font.LAYOUT_LEFT_TO_RIGHT+Font.BOLD, 14);
    	TEXT_HY16=font.deriveFont(Font.BOLD, 18);
    	TEXT_HY17=font.deriveFont(Font.LAYOUT_LEFT_TO_RIGHT+Font.BOLD, 17);
    	TEXT_HY19=font.deriveFont(Font.LAYOUT_LEFT_TO_RIGHT+Font.BOLD, 19);
    	TEXT_HY24=font.deriveFont(Font.LAYOUT_LEFT_TO_RIGHT+Font.BOLD, 24);
    	TEXT_HY34=font.deriveFont(Font.LAYOUT_LEFT_TO_RIGHT+Font.BOLD, 34);
    	
    	TEXT_HY192=font.deriveFont(Font.BOLD, 18);
    	TEXT_HY193=font.deriveFont(Font.BOLD, 20);
        TEXT_HY88 = font.deriveFont(1, 16);
    	font=FontUntil.loadFont("font/HYC1GJM.TTF");
    	TEXT_HYK16=font.deriveFont(Font.BOLD, 16);
    	TEXT_HYK14=font.deriveFont(Font.BOLD, 14);
    	TEXT_HYK20=font.deriveFont(Font.BOLD, 20);
        TEXT_HYK14_line = font.deriveFont(hm);

    }
    /** 字体:宋体-加粗:0-字体:15号 */
    public static final Font TEXT_COM_FONT = new Font("宋体", 0, 15);
    /** 7-16-HGC-end */

    // 翅膀品质对应颜色
    /** 把玩品质颜色 */
    public static final Color COLOR_PLAY = new Color(41, 191, 107);
    /** 贴身品质颜色 */
    public static final Color COLOR_PERSONAL = new Color(1, 251, 249);
    /** 珍藏品质颜色 */
    public static final Color COLOR_TREASURE = new Color(239, 238, 12);
    /** 无价品质颜色 */
    public static final Color COLOR_NONVALENT = new Color(219, 10, 205);
    /** 传世品质颜色 */
    public static final Color COLOR_CHENS = new Color(243, 94, 1);
    /** 神迹品质颜色 */
    public static final Color COLOR_SIGN = new Color(251, 0, 1);

    /** 按钮字体颜色1 */
    public static final Color COLOR_TEXT1 = new Color(187, 165, 75);
    /**
     * 字段名:COLOR_BTNPUTONG1 <br>
     * 普通按钮
     */
    public static Color[] COLOR_BTNPUTONG;
    public static Color[] COLOR_BTNPUTONG1;
    public static Color[] COLOR_BTNPUTONG2;

    /**
     * 黄色按钮
     */
    public static Color[] COLOR_YELLOW;
    /**
     * 字段名:COLOR_BTNTEXT <br>
     * 文字按钮/选项卡按钮
     */
    public static Color[] COLOR_BTNTEXT;
    /**
     * 字段名:COLOR_BTNXUANXIANGKA <br>
     * 选项卡按钮
     */
    public static Color[] COLOR_BTNXUANXIANGKA;

    /** 首杀队伍颜色 */
    public static final Color COLOR_FIRSTTEAM = new Color(176, 180, 48);

    public static final Font TEXT_HURT2 = new Font("宋体", Font.BOLD, 14);// 战斗伤害字体
    public static Font nameFont = new Font("宋体", Font.BOLD, 16);// 名称字体

    public static final Font TEXT_FONT42 = new Font("楷体", Font.PLAIN, 18);

    public static final Font TEXT_FONT21 = new Font("楷体", Font.BOLD + Font.ITALIC, 17);

    public static final Font TEXT_FONT41 = new Font("微软雅体", Font.PLAIN, 20);
    public static final Font TEXT_MSG = new Font("微软雅体", Font.PLAIN, 14);

    public static final Font TEXT_FONT4 = new Font("微软雅体", Font.BOLD, 50);

    public static final Color COLOR_HIHT = new Color(8, 4, 8);
    public static final Color COLOR_NAME_BACKGROUND = new Color(27, 26, 18);
    public static final Color Color_BACK = new Color(0, 0, 0, 0);// 透明
    public static final Font TEXT_TIP = new Font("微软雅黑", 1, 15);
    public static final Font TEXT_RESULT = new Font("微软雅黑", Font.LAYOUT_LEFT_TO_RIGHT+Font.BOLD, 20);
    public static final Color COLOR_HURTR1 = new Color(255, 0, 0);
    public static final Color COLOR_HURTB1 = new Color(13, 116, 186);
    public static final Color COLOR_HURTB2 = new Color(0, 18, 31);
    public static final Color COLOR_HURTY1 = new Color(250, 245, 90);
    // NPC暗
    public static final Color COLOR_NPC0 = new Color(196, 199, 69);
    // NPC亮
    public static final Color COLOR_NPC1 = new Color(255, 255, 0);
    // NPC亮
    public static final Color COLOR_Y2 = Color.GREEN;
    // NPC悬停
    public static final Color COLOR_NPC_SELECT = Color.RED;
    // 0转
    public static final Color COLOR_NAME = new Color(102, 205, 0);
    // 1转
    public static final Color COLOR_NAME1 = new Color(255, 110, 0);
    // 2转
    public static final Color COLOR_NAME2 = new Color(62, 223, 236);
    // 3转
    public static final Color COLOR_NAME3 = new Color(255, 0, 0);
    // 飞升
    public static final Color COLOR_NAME4 = new Color(155, 48, 255);
    // 0转暗
    public static final Color COLOR_NAME5 = new Color(0, 111, 0);
    // 1转暗
    public static final Color COLOR_NAME6 = new Color(111, 67, 21);
    // 2转暗
    public static final Color COLOR_NAME7 = new Color(15, 70, 75);
    // 3转暗
    public static final Color COLOR_NAME8 = new Color(0, 0, 0);// 黑
    // 飞升暗
    public static final Color COLOR_NAME9 = new Color(85, 26, 139);
    // pet
    // 0转
    public static final Color COLOR_NAME_PET = new Color(238, 99, 99);
    // 1转
    public static final Color COLOR_NAME1_PET = new Color(255, 105, 180);
    // 2转
    public static final Color COLOR_NAME2_PET = new Color(153, 250, 204);
    // 3转
    public static final Color COLOR_NAME3_PET = Color.BLUE;
    // 飞升
    public static final Color COLOR_NAME4_PET = new Color(155, 48, 255);
    // 称谓一
    public static final Color COLOR_title = new Color(92, 138, 183);
    // 称谓二
    public static final Color COLOR_title2 = new Color(135, 180, 235);
    
    
    /** 字段名:COLOR_FightingRound 战斗回合<br>
      *@time 2019年12月28日 上午10:08:16<br>
      */
    public static final Color COLOR_FightingRound = new Color(199, 252, 0);
    public static final Color COLOR_FightingRound_Black = new Color(0, 0, 0,179);

    // 神兵编号
    public static final Color COLOR_SBCode = new Color(222,222,158);
    
    // 翅膀字体颜色
    public static final Color COLOR_Wing1 = new Color(187, 165, 75);
    public static final Color COLOR_Draw1 = new Color(210, 222, 122);
    public static final Color COLOR_TBule = new Color(87, 250, 255);
    public static final Color COLOR_Pack = new Color(36, 31, 0);//装备底图
    public static Color[] COLOR_RED_BTNTEXT;
    static {
        COLOR_RED_BTNTEXT = new Color[3];
        COLOR_RED_BTNTEXT[0] = new Color(16, 24, 2);
        COLOR_RED_BTNTEXT[2] = COLOR_RED_BTNTEXT[1] = new Color(48, 88, 56);
        COLOR_BTNTEXT = new Color[3];

        COLOR_BTNPUTONG = new Color[3];
        COLOR_BTNPUTONG[0] = new Color(16, 24, 2);
        COLOR_BTNPUTONG[2] = COLOR_BTNPUTONG[1] = new Color(48, 88, 56);
        //皮肤切换 313611232
        COLOR_BTNPUTONG1 = new Color[3];
        COLOR_BTNPUTONG1[0] = new Color(187,165,75);
        COLOR_BTNPUTONG1[2] = COLOR_BTNPUTONG1[1] = new Color(219,229,107);
        //新物品兑换
        COLOR_BTNPUTONG2 = new Color[3];
        COLOR_BTNPUTONG2[0] = new Color(215,215,170);
        COLOR_BTNPUTONG2[2] = COLOR_BTNPUTONG2[1] = new Color(215,215,170);

        COLOR_BTNTEXT = new Color[3];
        COLOR_BTNTEXT[0] = COLOR_BTNTEXT[2] = COLOR_BTNTEXT[1] = new Color(255, 255, 255);
        
        COLOR_BTNXUANXIANGKA = new Color[3];
        COLOR_BTNXUANXIANGKA[0] = new Color(23, 18, 22);
        COLOR_BTNXUANXIANGKA[2] = COLOR_BTNXUANXIANGKA[1] = new Color(40, 68, 40);
        
        COLOR_YELLOW =  new Color[3];
        COLOR_YELLOW[0] = COLOR_YELLOW[1] = COLOR_YELLOW[2] = Color.YELLOW;
    }

    /**
     * 根据转生系数获取颜色
     */
    public static Color getcolor(int zs) {
        switch (zs) {
        case -1:
            return Color.gray;
        case 0:
            return COLOR_NAME;
        case 1:
            return COLOR_NAME1;
        case 2:
            return COLOR_NAME2;
        case 3:
            return COLOR_NAME3;
        case 4:
            return COLOR_NAME4;
        }
        return COLOR_NAME;

    }

    /**
     * 根据转生系数获取暗颜色
     */
    public static Color getDarkColor(int zs) {
        switch (zs) {
        case 0:
            return COLOR_NAME5;
        case 1:
            return COLOR_NAME6;
        case 2:
            return COLOR_NAME7;
        case 3:
            return COLOR_NAME8;
        case 4:
            return COLOR_NAME9;
        }
        return COLOR_NAME;

    }

    /**
     * 根据转生系数获取召唤兽颜色
     */
    public static Color getPetcolor(int zs) {
        switch (zs) {
        case -1:
            return Color.gray;
        case 0:
            return COLOR_NAME_PET;
        case 1:
            return COLOR_NAME1_PET;
        case 2:
            return COLOR_NAME2_PET;
        case 3:
            return COLOR_NAME3_PET;
        case 4:
            return COLOR_NAME4_PET;
        }
        return COLOR_NAME;

    }

    public static final Color TEXT_NAME_NPC_COLOR = new Color(255, 255, 0);
    public static final Color COLOR_NAME_HIGHLIGHT = Color.RED;
    private static Map<String, Color> colors = new HashMap<String, Color>();
    /**
     * @param color
     * @return
     */
    public static Color getColor(String color) {
        Color c = colors.get(color);
        if (c == null) {
        	c = Color.decode("0x" + color.substring(2));
        	colors.put(color, c);
        }
        return c;
    }

    /**
     * 依据等级获取颜色
     */
    public static Color gradeForColor(int grade) {
        Color returnColor;
        // 依据等级获取转生系数
        String gradeMes = AnalysisString.lvl(grade);
        // 依据转进行切割
        String intMes[] = gradeMes.split("转");
        if (intMes.length > 1) {
            returnColor = getcolor(Integer.valueOf(intMes[0]));
        } else {
            returnColor = getcolor(4);
        }
        return returnColor;
    }
    /**
     * 黑绿按键
     */
    public static Color[] COLOR_WHITE2;
    //灰白
    public static Color[] COLOR_WHITE1;
    static {
        COLOR_WHITE2 = new Color[3];
        COLOR_WHITE2[0] = new Color(16, 24, 24);
        COLOR_WHITE2[1] = new Color(48, 88, 56);
        COLOR_WHITE2[2] = new Color(16, 24, 24);
        COLOR_WHITE1 = new Color[3];
        COLOR_WHITE1[0] = COLOR_WHITE1[1] = COLOR_WHITE1[2] = new Color(236, 236, 236);
    }
}
