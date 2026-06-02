package org.come.kuaijiejian;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.tool.image.ImageMixDeal;
import com.tool.imagemonitor.FightingMonitor;
import com.tool.role.RoleData;
import come.tool.Fighting.FightingMixDeal;
import come.tool.handle.HandleState;
import org.come.Frame.GoodsMsgJframe;
import org.come.Frame.MsgJframe;
import org.come.Frame.TestpackJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.GameJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.bean.GoodsResultArrBean;
import org.come.bean.Skill;
import org.come.entity.Goodstable;
import org.come.good.Medicine;
import org.come.mouslisten.GoodsMouslisten;
import org.come.mouslisten.PetAddPointMouslisten;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.Map;

/**
 * @author 黄建彬
 * @date : 2017年12月1日 下午8:38:08
 *
 *       用来背包监听
 */
public class HotKeyMouseListen implements MouseListener {
    public static final String F1 = "hot_0";
    public static final String F2 = "hot_1";
    public static final String F3 = "hot_2";
    public static final String F4 = "hot_3";
    public static final String F5 = "hot_4";
    public static final String F6 = "hot_5";
    public static final String F7 = "hot_6";
    public static final String F8 = "hot_8";

    public static int goodPlace;// 物品的位置

    public static Map<String, String> keyMap = new HashMap<>();

    public  Goodstable goodstable;
    // 要替换物品的位置
    public static int replace = -1;
    // 正在预备替换的格子位置
    public static int replacepath = -1;
    public static Skill replacepathskill =null;
    public static int replacepathskillId =-1;

    public ZhuJpanel zhuJpanel;

    public static Boolean isHide = false;
    public  int index=-1;
    public HotKeyMouseListen(int goodPlace, ZhuJpanel zhuJpanel) {
        super();
        this.goodPlace = goodPlace;
        this.zhuJpanel = zhuJpanel;
        this.index=goodPlace;

    }

    @Override
    public void mouseClicked(MouseEvent e) {
//        System.out.println("mouseClicked");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        JLabel jLabel = (JLabel) e.getSource();
        String roleId = ImageMixDeal.userimg.getRoleShow().getRole_id().toString();
        if(GoodsMouslisten.replacepath != -1){
            Goodstable getgood = GoodsListFromServerUntil.Getgood(GoodsMouslisten.replacepath);
            System.out.println(getgood.getUsetime());
            System.out.println("GoodsMouslisten.goodPlace = "+ getgood.getGoodsname());
            if(getgood.getType() <= 1){
                jLabel.setIcon(new ImageIcon(new ImageIcon("img/item/" + getgood.getSkin() + ".png").getImage().getScaledInstance(35, 35, 1)));
                keyMap.put(jLabel.getName(), getgood.getGoodsid().toString());
                String skey = JSONUtil.toJsonStr(keyMap);
                writeHotkey(roleId, skey);
                zhuJpanel.hotKeyImg();
            }
        }
        if(GameJpanel.skill != null){
            System.out.println("GoodsMouslisten.goodPlace = "+ GameJpanel.skill.getSkillname());
            jLabel.setIcon(new ImageIcon(new ImageIcon("img/skill/wxs_" + GameJpanel.skill.getSkillid() + ".png").getImage().getScaledInstance(33, 33, 1)));
            keyMap.put(jLabel.getName(), "s_"+GameJpanel.skill.getSkillid());
            String skey = JSONUtil.toJsonStr(keyMap);
            writeHotkey(roleId, skey);
            zhuJpanel.hotKeyImg();
        }
        Skill skill=null;
        Goodstable goodstable=null;
        String gid = keyMap.get(jLabel.getName());
        if(StrUtil.isNotBlank(gid)){
            if(NumberUtil.isNumber(gid)){
                int chaxuns = GoodsListFromServerUntil.chaxuns(Integer.parseInt(gid));
                goodstable = GoodsListFromServerUntil.Getgood(chaxuns);
                // 右键使用物品
                if (e.getButton() == MouseEvent.BUTTON3) {
                    // 判断是否是加锁或者解锁状态
                    if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE10)
                            || MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE11)) {
                        return;
                    }
                    // 判断是否处于替换
                    if (replace != -1) {// 取消物品替换
                        goodreplace(-1, -1);
                    } else {// 判断当前物品不为空
                        doUse(goodstable);
                    }
                }
            }else{
                String fashu = gid.split("_")[1];
                skill = UserMessUntil.getSkillId(fashu);
            }

            if (e.getButton() == MouseEvent.BUTTON1&&FightingMixDeal.State==HandleState.USUAL) {
                if(GoodsMouslisten.replacepath==-1) {
//                    if (replace != -1) {
//                        goodreplace(replace, index);
//                    } else {
                        if (goodstable != null) {
                            replacepath = index;
                            replace = index;
                        }
//                    }
                }
                if(GameJpanel.skill==null){
                    if (skill != null) {
                        replacepathskill = skill;
                        replacepathskillId = index;
                    }
                }
                //点击完恢复
                GoodsMouslisten.replacepath = -1;
                GoodsMouslisten.replace = -1;
                GameJpanel.skill = null;
            }
            if (e.getButton() == MouseEvent.BUTTON3) {
                if(GameJpanel.skill!=null){
                    GameJpanel.skill=null;
                }
                //当前玩家操作
                if (FightingMixDeal.State!=HandleState.USUAL && HandleState.HANDLE_PLAYER == FightingMixDeal.State) {
                    String fashu = gid.split("_")[1];
                    skill = UserMessUntil.getSkillId(fashu);
                    if(skill != null){
                        FightingMonitor.mousesname = skill.getSkillname();
                        FightingMonitor.mousestate = 1;
                        MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE8);
                        ZhuFrame.getZhuJpanel().HideBeastBtn();
                    }
                }
            }
        }
    }

    //使用物品
    private static void doUse(Goodstable goodstable) {
        if (goodstable != null) {
            long type = goodstable.getType();
            if (FightingMixDeal.State == HandleState.USUAL) {
                if (ZhuJpanel.getUseGoodsType() == 0) {
                    try {
                        ManNoCombat(goodstable, type);
                    } catch (Exception e1) {
                        e1.printStackTrace();
                    }
                }
            }else{
                int man = -1;
                if (FightingMixDeal.State == HandleState.HANDLE_PLAYER) {
                    man = FightingMixDeal.myman();
                } else if (FightingMixDeal.State == HandleState.HANDLE_PET) {
                    man = FightingMixDeal.myman() + 5;
                }
                int path = FightingMixDeal.CurrentData(FightingMixDeal.camp, man);
                if (path != -1 && !FightingMixDeal.CurrentData.get(path).getFightingManData().ztcz("遗忘")) {
                    FightingMonitor.mousesname = goodstable.getRgid() + "";
                    MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE9);
                    FightingMonitor.mousestate = 2;
                    ZhuFrame.getZhuJpanel().HideBeastBtn();
                } else {
                    ZhuFrame.getZhuJpanel().addPrompt("当前状态无法使用药品");
                }
                TestpackJframe.getTestpackJframe().getJpac().ClearText();
                ZhuFrame.getZhuJpanel().cleargoodtext();
                FormsManagement.HideForm(2);
            }
        }
    }

    public static void doHotKey(String key){

        String gid = keyMap.get(key);
        if(StrUtil.isBlank(gid)){
            return;
        }
        boolean number = NumberUtil.isNumber(gid);
        if(number){
            int chaxuns = GoodsListFromServerUntil.chaxuns(Integer.parseInt(gid));
            if(chaxuns != -1){
                Goodstable goodstable = GoodsListFromServerUntil.Getgood(chaxuns);
                doUse(goodstable);
            }
        }else{
            //当前玩家操作
            if (FightingMixDeal.State!=HandleState.USUAL && HandleState.HANDLE_PLAYER == FightingMixDeal.State) {
                String fashu = gid.split("_")[1];
                Skill skill = UserMessUntil.getSkillId(fashu);
                if(skill != null){
                    FightingMonitor.mousesname = skill.getSkillname();
                    FightingMonitor.mousestate = 1;
                    MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE8);
                    ZhuFrame.getZhuJpanel().HideBeastBtn();
                }
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    /**
     * 玩家平常点击物品使用
     *
     * @param goodstable
     * @throws Exception
     */
    public static   void ManNoCombat(Goodstable goodstable, long type) throws Exception {
        if (type == 0) {// 药品使用
            int usetime = goodstable.getUsetime();
            Medicine.RedAndBlue(goodstable, goodstable.getValue());
            if (usetime != goodstable.getUsetime()) {
                GoodsMouslisten.gooduse(goodstable, 1);
                String mes = Agreement.getAgreement().rolechangeAgreement(
                        "H" + RoleData.getRoleData().getLoginResult().getHp() + "="
                                + RoleData.getRoleData().getLoginResult().getMp());
                SendMessageUntil.toServer(mes);
                PetAddPointMouslisten.getplayerValue();// 进行面板刷新
                Music.addyinxiao("战斗、站立、行走使用药品.mp3");// 药品使用监听
            }
        }
        if (goodstable.getUsetime() <= 0) {
            GoodsListFromServerUntil.Delete(goodPlace + GoodsListFromServerUntil.Pagenumber * 24);
        }
        ZhuFrame.getZhuJpanel().hotKeyImg();
    }


    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub鼠标移入
//        System.out.println("stub鼠标移入");
        JLabel jLabel = (JLabel) e.getSource();
        String gid = keyMap.get(jLabel.getName());
        if(StrUtil.isBlank(gid)){
            return;
        }
        boolean number = NumberUtil.isNumber(gid);
        if(number){
            int chaxuns = GoodsListFromServerUntil.chaxuns(Integer.parseInt(gid));
            if(chaxuns != -1){
                Goodstable goodstable = GoodsListFromServerUntil.Getgood(chaxuns);
                GoodsMsgJframe goodsMsgJframe = GoodsMsgJframe.getGoodsMsgJframe();
                int height = goodsMsgJframe.getGoodsMsgJpanel().showGood(goodstable);
                Point goodx = ZhuFrame.getZhuJpanel().framepoint(GameJpanel.getGameJpanel().getMousePosition(), goodsMsgJframe.getSize());
                goodsMsgJframe.setBounds((int) goodx.getX(), (int) goodx.getY(), 500, height);
                FormsManagement.showForm(24);
            }
        }else{
            String fashu = gid.split("_")[1];
            Skill skill = UserMessUntil.getSkillId(fashu);
            MsgJframe.getJframe().getJapnel().SM(skill, 25000, AnalysisString.lvlint(RoleData.getRoleData().getLoginResult().getGrade()));
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub鼠标离开
//        System.out.println("stub鼠标离开");
        FormsManagement.HideForm(46);
        FormsManagement.HideForm(24);
    }

    public int getGoodPlace() {
        return goodPlace;
    }

    public void setGoodPlace(int goodPlace) {
        this.goodPlace = goodPlace;
    }

    /** 物品替换 one=-1为取消当前替换 */
    public  void goodreplace(int one, int two) {
        if (one != -1) {
            tihuan(one, two);
        }
        HotKeyMouseListen.replace = -1;
        HotKeyMouseListen.replacepath = -1;
    }
    public static   void goodreplace(int one, int two,String ss) {
        HotKeyMouseListen.replace = -1;
        HotKeyMouseListen.replacepath = -1;
    }
    public  void tihuan(int one, int two) {
//        ZhuJpanel zhuJpanel1 = ZhuFrame.getZhuJpanel();
//        //数量
//        String num = zhuJpanel1.getHotKeyGoodsListLabelNum()[one].getText();
//        zhuJpanel1.getHotKeyGoodsListLabelNum()[one].setText(zhuJpanel1.getHotKeyGoodsListLabelNum()[two].getText());
//        zhuJpanel1.getHotKeyGoodsListLabelNum()[two].setText(num);
//
//        //图片
//        Icon icon = zhuJpanel1.getHotKeyGoodsListLabel()[one].getIcon();
//        zhuJpanel1.getHotKeyGoodsListLabel()[one].setIcon(zhuJpanel1.getHotKeyGoodsListLabel()[two].getIcon());
//        zhuJpanel1.getHotKeyGoodsListLabel()[two].setIcon(icon);
//        String name = zhuJpanel1.getHotKeyGoodsListLabel()[one].getName();
//        String name1 = zhuJpanel1.getHotKeyGoodsListLabel()[two].getName();
//        String rgid1 = keyMap.get(name);
//        String rgid2 = keyMap.get(name1);
//        keyMap.put(name, rgid2);
//        keyMap.put(name1, rgid1);
//        String skey = JSONUtil.toJsonStr(keyMap);
//
//        HotKeyMouseListen mouseListener = (HotKeyMouseListen)zhuJpanel1.getHotKeyGoodsListLabel()[one].getMouseListeners()[0];
//        HotKeyMouseListen mouseListener1 = (HotKeyMouseListen)zhuJpanel1.getHotKeyGoodsListLabel()[two].getMouseListeners()[0];
//        int index1 = mouseListener.index;
//        mouseListener.index=mouseListener1.index;
//        mouseListener1.index=index1;
//
//
//        writeHotkey(ImageMixDeal.userimg.getRoleShow().getRole_id().toString(), skey);
//        zhuJpanel1.getHotKeyGoodsListLabel()[one].setName("hot_"+two);
//        zhuJpanel1.getHotKeyGoodsListLabel()[two].setName("hot_"+one);


    }
    public static GoodsResultArrBean goodarr = new GoodsResultArrBean();

    /** 将单独物品情况返回给服务器 */
    public static void gooduse(Goodstable goodstable, int type) {
        // 0装备或者加锁之类修改 1物品消耗 2超级聚魄丹提取成功 夜明珠 孔明灯 八荒瓶子 元气蛋 召唤兽饰品类 内丹
        goodarr.setI(type);
        goodarr.getList().clear();
        goodarr.getList().add(goodstable);
        String sendmes = Agreement.getAgreement().packchangeAgreement(GsonUtil.getGsonUtil().getgson().toJson(goodarr));
        // 将装备物品返还给客户端// 向服务器发送信息
        SendMessageUntil.toServer(sendmes);
    }

    public static void writeHotkey(String roleId, String text) {
        try {
            OutputStreamWriter write = new OutputStreamWriter(new FileOutputStream(new File("resource/hotkey/hotKey_" + roleId + ".txt")), "UTF-8");
            BufferedWriter writer = new BufferedWriter(write);
            writer.write(text);
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String readHotkey(String roleId) {
        String value = Util.readTxt("resource/hotkey/hotKey_" + roleId + ".txt");
        if (value == null || "".equals(value)) {
            return null;
        }
        return value;
    }

    public  Goodstable getGoodstable() {
        return goodstable;
    }

    public  void setGoodstable(Goodstable goodstable) {
        this.goodstable = goodstable;
    }

    public static int getReplacepath() {
        return replacepath;
    }

    public static void setReplacepath(int replacepath) {
        HotKeyMouseListen.replacepath = replacepath;
    }


}

