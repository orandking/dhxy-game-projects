package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

import javax.swing.ImageIcon;

import com.tool.tcpimg.UIUtils;
import com.tool.time.TimeLimit;
import org.come.Frame.MountJframe;
import org.come.Frame.TestSetupJframe;
import org.come.Jpanel.TestSetupJpanel;
import org.come.control.TestMain;
import org.come.gltools.HuanPiConfig;
import org.come.socket.Agreement;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.role.RoleSystem;

import come.tool.Fighting.FightingMixDeal;

public class SystemMouslisten implements MouseListener {
    private static ImageIcon icon = new ImageIcon("inkImg/button/B88.png");
    // static {
    // Image bbimg = icon.getImage().getScaledInstance(13, 12,
    // Image.SCALE_DEFAULT);
    // icon = new ImageIcon(bbimg);
    // }
    // 类型 0 800*600 1 1024*768 2音乐 3音效 4切磋开关 5拒接陌生人消息 6信件接收 7加入好友 8接受物品 9接受组队
    private int type;

    public SystemMouslisten() {
        // TODO Auto-generated constructor stub
    }

    public SystemMouslisten(int type) {
        super();
        this.type = type;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub
        switch (type) {
        case 0:
            type0();
            break;
        case 1:
            type1();
            break;
        case 2:
            type2();
            break;
        case 3:
            type3();
            break;
        case 4:
            type4();
            RoleSystem roleSystem = RoleData.getRoleData().getRoleSystem();
            String senmes = Agreement.getAgreement().roleSystemAgreement(
                    GsonUtil.getGsonUtil().getgson().toJson(roleSystem));
            SendMessageUntil.toServer(senmes);
            break;
        case 5:
            type5();
            break;
        case 6:
            type6();
            break;
        case 7:
            type7();
            break;
        case 8:
            type8();
            RoleSystem roleSystem8 = RoleData.getRoleData().getRoleSystem();
            String senmes8 = Agreement.getAgreement().roleSystemAgreement(
                    GsonUtil.getGsonUtil().getgson().toJson(roleSystem8));
            SendMessageUntil.toServer(senmes8);
            break;
        case 9:
            type9();
            break;
        case 10:
            type10();
            break;
        case 11:
            type11();
            break;
        case 12:
            type12();
            break;
        case 13:
            type13();
            break;
        default:
            break;
        }
        if(type !=4 && type != 8){
            writeTxt();
        }
    }
    //全屏法术 313611232
    private void type12() {
        TestSetupJpanel testSetupJpanel = TestSetupJframe.getTestSetupJframe().getTestSetupJpanel();
        try {
            if (testSetupJpanel.getQuanpin().getIcon() == null) {
                testSetupJpanel.getQuanpin().setIcon(icon);
                GameClient.quanpin = 1;
            }else{
                testSetupJpanel.getQuanpin().setIcon(null);
                GameClient.quanpin = 0;
            }
        }catch (Exception e){

        }
    }

    private void type11() {
        HuanPiConfig huanPiConfig=new HuanPiConfig();
        huanPiConfig.init();
        TestSetupJpanel testSetupJpanel = TestSetupJframe.getTestSetupJframe().getTestSetupJpanel();
        try {
            if (testSetupJpanel.getHongmu().getIcon() == null) {
                testSetupJpanel.getHongmu().setIcon(icon);
//                HuanPiConfig.pifuType=2;
                huanPiConfig.huanpi(2);
                testSetupJpanel.setIcon(new ImageIcon("img/xy2uiimg/Setup-2.png"));
                testSetupJpanel.getOffBtn().setIcons(CutButtonImage.cuts("img/xy2uiimg/8_jpg.button.btn_close.jpg"));
                testSetupJpanel.getOffBtn().setBounds(421, 0, 23, 23);
                testSetupJpanel.getLabFullscreen().setBounds(264, 51, 13, 12);
                testSetupJpanel.getLabWindow().setBounds(392, 51, 13, 12);
                testSetupJpanel.getLabMusic().setBounds(153, 88, 13, 12);
                testSetupJpanel.getLabSound().setBounds(392, 88, 13, 12);
                testSetupJpanel.getLabPlayswitch().setBounds(153, 158, 13, 12);
                testSetupJpanel.getLabRefusemsg().setBounds(275, 158, 13, 12);
                testSetupJpanel.getLabLetter().setBounds(153, 182, 13, 12);
                testSetupJpanel.getLabJoinfriends().setBounds(275, 180, 13, 12);
                testSetupJpanel.getLabReceiveitems().setBounds(153, 225, 13, 12);
                testSetupJpanel.getLabAcceptteam().setBounds(275, 225, 13, 12);
                testSetupJpanel.getjSlider().setBounds(156, 126, 253, 5);
                testSetupJpanel.getOldRole().setBounds(153, 202, 13, 12);
                testSetupJpanel.getQuanpin().setBounds(153, 245, 13, 12);
                testSetupJpanel.getHongmu().setBounds(275, 202, 13, 12);
                TestSetupJframe.getTestSetupJframe().getClose().setIcons(CutButtonImage.cuts("inkimg/hongmu/1_png.button.btn_xy.png"));
                TestSetupJframe.getTestSetupJframe().getClose().setColors(UIUtils.COLOR_BTNPUTONG1);
                TestSetupJframe.getTestSetupJframe().getClose().setBounds(180, 240, 80, 26);
            }else{
                testSetupJpanel.getHongmu().setIcon(null);
//                HuanPiConfig.pifuType=1;
                huanPiConfig.huanpi(1);
                testSetupJpanel.setIcon(new ImageIcon("inkImg/background/S47-2.png"));
                testSetupJpanel.getOffBtn().setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
                testSetupJpanel.getOffBtn().setBounds(538 - 37, 10, 25, 25);
                testSetupJpanel.getLabFullscreen().setBounds(264 + 22, 51 + 3, 16, 14);
                testSetupJpanel.getLabWindow().setBounds(392 + 37, 51 + 3, 16, 14);
                testSetupJpanel.getLabMusic().setBounds(153 + 10, 88 + 9, 16, 14);
                testSetupJpanel.getLabSound().setBounds(392 + 37, 88 + 9, 16, 14);
                testSetupJpanel.getLabPlayswitch().setBounds(153 + 10, 158 + 24, 16, 14);
                testSetupJpanel.getLabRefusemsg().setBounds(275 + 61, 158 + 24, 16, 14);
                testSetupJpanel.getLabLetter().setBounds(153 + 10, 184 + 24, 16, 14);
                testSetupJpanel.getLabJoinfriends().setBounds(275 + 61, 184 + 24, 16, 14);
                testSetupJpanel.getLabReceiveitems().setBounds(153 + 10, 210 + 24, 16, 14);
                testSetupJpanel.getLabAcceptteam().setBounds(275 + 61, 210 + 24, 16, 14);
                testSetupJpanel.getjSlider().setBounds(156, 126 + 19, 253 + 14, 5);
                testSetupJpanel.getOldRole().setBounds(153 + 10, 236 + 24, 16, 14);
                testSetupJpanel.getQuanpin().setBounds(275 + 61, 236 + 24, 16, 14);
                testSetupJpanel.getHongmu().setBounds(153 + 10, 262 + 24, 16, 14);
                TestSetupJframe.getTestSetupJframe().getClose().setIcons(CutButtonImage.cuts("inkImg/button/B60.png"));
                TestSetupJframe.getTestSetupJframe().getClose().setColors(UIUtils.COLOR_BTNPUTONG);
                TestSetupJframe.getTestSetupJframe().getClose().setBounds(235, 305, 92, 26);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    //新旧素材切换逻辑 313611232
    private void type10() {
        TestSetupJpanel testSetupJpanel = TestSetupJframe.getTestSetupJframe().getTestSetupJpanel();
        try {
            if (testSetupJpanel.getOldRole().getIcon() == null) {
                testSetupJpanel.getOldRole().setIcon(icon);
                GameClient.roleType=1;
                TimeLimit.getLimits().changeSkin();
                ImageMixDeal.userimg.changeskin(null);
                MountJframe.getMountjframe().getMountjpanel().setNewPart(null);
                String sendmes1 = Agreement.getAgreement().MountAgreement();
                SendMessageUntil.toServer(sendmes1);
                String sendmes11 = Agreement.getAgreement().setNewOrOldRoleAgreement(String.valueOf(GameClient.roleType));
                SendMessageUntil.toServer(sendmes11);
            }else{
                testSetupJpanel.getOldRole().setIcon(null);
                GameClient.roleType=0;
                TimeLimit.getLimits().changeSkin();
                ImageMixDeal.userimg.changeskin(null);
                MountJframe.getMountjframe().getMountjpanel().setNewPart(null);
                String sendmes1 = Agreement.getAgreement().MountAgreement();
                SendMessageUntil.toServer(sendmes1);
                String sendmes11 = Agreement.getAgreement().setNewOrOldRoleAgreement(String.valueOf(GameClient.roleType));
                SendMessageUntil.toServer(sendmes11);
            }
        }catch (Exception e){

        }
    }

    // 类型 0 800*600 1 1024*768 2音乐 3音效 4切磋开关 5拒接陌生人消息 6信件接收 7加入好友 8接受物品 9接受组队
    /** 800*600 */
    public static void type0() {
        if (TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabWindow().getIcon() == null) {
            // 开启
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabWindow().setIcon(icon);
            // 将窗口的关掉
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabFullscreen().setIcon(null);
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabFullscreen1().setIcon(null);
            ScrenceUntil.ScreceChange(0);
            FightingMixDeal.changepath();
        }
    }

    /** 1024*768 */
    public static void type1() {

        if (TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabFullscreen().getIcon() == null) {
            // 开启
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabFullscreen().setIcon(icon);
            // 将窗口的关掉
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabWindow().setIcon(null);
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabFullscreen1().setIcon(null);
            ScrenceUntil.ScreceChange(1);
            FightingMixDeal.changepath();
        } else {
            // 关闭
            // ZhuFrame.getZhuJpanel()
            // .getTestSetupJframe()
            // .getTestSetupJpanel()
            // .getLabFullscreen()
            // .setIcon(null);
            // //将窗口的关掉
            // ZhuFrame
            // .getZhuJpanel()
            // .getTestSetupJframe()
            // .getTestSetupJpanel()
            // .getLabWindow().setIcon(new
            // ImageIcon("img/xy2uiimg/xuanzhong.png"));
            // ScrenceUntil.ScreceChange(0);
        }

    }
    public static void type13() {

        if (TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabFullscreen1().getIcon() == null) {
            // 开启
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabFullscreen1().setIcon(icon);
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabFullscreen().setIcon(null);
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabWindow().setIcon(null);
            ScrenceUntil.ScreceChange(2);
            FightingMixDeal.changepath();
        }
    }
    /** 音乐 */
    public static void type2() {
        if (TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabMusic().getIcon() == null) {
            // 开启
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabMusic().setIcon(icon);
            // 开启音乐
            Music.kz1 = true;
            Music.addbeijing(Util.mapmodel.getGamemap().getMusic() + ".mp3");
            Music.beijing(Music.kz1);
        } else {
            // 关闭
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabMusic().setIcon(null);
            // 关闭音乐
            Music.kz1 = false;
            // 关闭音乐
            Music.beijing(Music.kz1);

        }
    }

    /** 音效 */
    public static void type3() {
        if (TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabSound().getIcon() == null) {
            // 开启
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabSound().setIcon(icon);
            // 开启音效
            Music.kz2 = true;
        } else {
            // 关闭
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabSound().setIcon(null);
            // 关闭音效
            Music.kz2 = false;
            // 关闭音乐
            Music.yinxiao(Music.kz2);

        }
    }

    /** 切磋开关 */
    public static void type4() {
        if (TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabPlayswitch().getIcon() == null) {
            // 开启
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabPlayswitch().setIcon(icon);
            RoleSystem roleSystem = RoleData.getRoleData().getRoleSystem();
            roleSystem.setIsPk(1);

        } else {
            // 关闭
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabPlayswitch().setIcon(null);
            RoleSystem roleSystem = RoleData.getRoleData().getRoleSystem();
            roleSystem.setIsPk(0);

        }
    }

    /** 拒接陌生人消息 */
    public static void type5() {

        if (TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabRefusemsg().getIcon() == null) {
            // 开启
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabRefusemsg().setIcon(icon);

        } else {
            // 关闭
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabRefusemsg().setIcon(null);

        }
    }

    /** 信件接收 */
    public static void type6() {
        // //信件接收 flase允许
        // private boolean receiveMail;
        if (TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabLetter().getIcon() == null) {
            // 开启
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabLetter().setIcon(icon);
            // ImageMixDeal.userimg.getLoginResult().setReceiveMail(false);
            ImageMixDeal.isShadow = true;
        } else {
            // 关闭
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabLetter().setIcon(null);
            // ImageMixDeal.userimg.getLoginResult().setReceiveMail(true);
            ImageMixDeal.isShadow = false;
        }
    }

    /** 加入好友 */
    public static void type7() {

        // //允许被加入好友 flase允许
        // private boolean acceptBeAddFriend;
        if (TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabJoinfriends().getIcon() == null) {
            // 开启
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabJoinfriends().setIcon(icon);
            RoleSystem roleSystem = RoleData.getRoleData().getRoleSystem();
            roleSystem.setIsFriend(1);

        } else {
            // 关闭
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabJoinfriends().setIcon(null);
            RoleSystem roleSystem = RoleData.getRoleData().getRoleSystem();
            roleSystem.setIsFriend(0);

        }
    }

    /** 接受物品 */
    public static void type8() {
        // //接收物品 flase允许
        // private boolean acceptGoods;
        if (TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabReceiveitems().getIcon() == null) {
            // 开启
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabReceiveitems().setIcon(icon);
            RoleSystem roleSystem = RoleData.getRoleData().getRoleSystem();
            roleSystem.setIsGood(1);

        } else {
            // 关闭
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabReceiveitems().setIcon(null);
            RoleSystem roleSystem = RoleData.getRoleData().getRoleSystem();
            roleSystem.setIsGood(0);

        }
    }

    /** 接受组队 */
    public static void type9() {
        // //接受组队 flase允许
        // private boolean acceptGetGroup;
        if (TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabAcceptteam().getIcon() == null) {
            // 开启
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabAcceptteam().setIcon(icon);
            RoleSystem roleSystem = RoleData.getRoleData().getRoleSystem();
            roleSystem.setIsTeam(1);
        } else {
            // 关闭
            TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabAcceptteam().setIcon(null);
            RoleSystem roleSystem = RoleData.getRoleData().getRoleSystem();
            roleSystem.setIsTeam(0);
        }
    }

    /** 系统设置初始化 */
    public static void Systeminitial() {
        // 界面设置初始化
        type13();
        TestSetupJpanel setupJpanel = TestSetupJframe.getTestSetupJframe().getTestSetupJpanel();
        setupJpanel.getLabMusic().setIcon(icon);
        setupJpanel.getLabSound().setIcon(icon);
        setupJpanel.getLabPlayswitch().setIcon(icon);
        setupJpanel.getLabRefusemsg().setIcon(icon);
        setupJpanel.getLabLetter().setIcon(icon);
        setupJpanel.getLabJoinfriends().setIcon(icon);
        setupJpanel.getLabReceiveitems().setIcon(icon);
        setupJpanel.getLabAcceptteam().setIcon(icon);
        setupJpanel.getOldRole().setIcon(icon);
    }
    
    /** 读取配置文件初始化面板 */
    public static void readSysteminit() {

        Properties properties = new Properties();
        FileInputStream fis = null;
        InputStreamReader isr = null;
        try {
            fis = new FileInputStream(new File("resource/other/systemInit.txt"));
            isr = new InputStreamReader(fis, "UTF-8");
            properties.load(isr);// 使用properties对象加载输入流
            String showView = properties.getProperty("showView");// 显示模式
            String music = properties.getProperty("music");// 音乐
            String musicSound = properties.getProperty("musicSound");// 音效
            String stranger = properties.getProperty("stranger");// 拒绝陌生人消息
            String shadow = properties.getProperty("shadow");// 影子模式
            String addFriend = properties.getProperty("addFriend");// 加入好友
            String acceptTeam = properties.getProperty("acceptTeam");// 接收组队
            String roleType = properties.getProperty("roleType");// 旧版角色
            String quanpin = properties.getProperty("quanpin");// 全屏法术
            TestSetupJpanel setupJpanel = TestSetupJframe.getTestSetupJframe().getTestSetupJpanel();
            if (showView != null) {
                if ("0".equals(showView)) {
                    type0();
                } else if ("1".equals(showView)){
                    type1();
                }else{
                    type13();
                }
            } else {
                type13();
            }
            //旧版角色配置313611232
            if(roleType!=null){
                if(roleType.equals("1")){
                    setupJpanel.getOldRole().setIcon(icon);
                }else{
                    setupJpanel.getLabMusic().setIcon(null);
                }
                GameClient.roleType=Integer.parseInt(roleType);
            }
            if(quanpin!=null){
                if(quanpin.equals("1")){
                    setupJpanel.getQuanpin().setIcon(icon);
                }else{
                    setupJpanel.getQuanpin().setIcon(null);
                }
                GameClient.quanpin=Integer.parseInt(quanpin);
            }
            if (music != null) {
                if ("off".equals(music)) {
                    setupJpanel.getLabMusic().setIcon(icon);
                } else {
                    setupJpanel.getLabMusic().setIcon(null);
                }
                type2();
            } else {
                setupJpanel.getLabMusic().setIcon(icon);
            }
            if (musicSound != null) {
                if ("off".equals(musicSound)) {
                    setupJpanel.getLabSound().setIcon(icon);
                } else {
                    setupJpanel.getLabSound().setIcon(null);
                }
                type3();
            } else {
                setupJpanel.getLabSound().setIcon(icon);
            }
            if (stranger != null) {
                if ("off".equals(stranger)) {
                    setupJpanel.getLabRefusemsg().setIcon(icon);
                } else {
                    setupJpanel.getLabRefusemsg().setIcon(null);
                }
                type5();
            } else {
                setupJpanel.getLabRefusemsg().setIcon(icon);
            }
            if (shadow != null) {
                if ("off".equals(shadow)) {
                    setupJpanel.getLabLetter().setIcon(icon);
                } else {
                    setupJpanel.getLabLetter().setIcon(null);
                }
                type6();
            } else {
                setupJpanel.getLabLetter().setIcon(icon);
            }
            if (addFriend != null) {
                if ("off".equals(addFriend)) {
                    setupJpanel.getLabJoinfriends().setIcon(icon);
                } else {
                    setupJpanel.getLabJoinfriends().setIcon(null);
                }
                type7();
            } else {
                setupJpanel.getLabJoinfriends().setIcon(icon);
            }
            if (acceptTeam != null) {
                if ("off".equals(acceptTeam)) {
                    setupJpanel.getLabAcceptteam().setIcon(icon);
                } else {
                    setupJpanel.getLabAcceptteam().setIcon(null);
                }
                type9();
            } else {
                setupJpanel.getLabAcceptteam().setIcon(icon);
            }
            setupJpanel.getLabPlayswitch().setIcon(icon);
            setupJpanel.getLabReceiveitems().setIcon(icon);
            //音乐离开界面停止,移入播放
            TestMain.gameJframe.addWindowFocusListener(new WindowFocusListener() {
                @Override
                public void windowGainedFocus(final WindowEvent e) {
                    try {
                        if (TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabMusic().getIcon() != null) {
                            Music.player.continues();
                        }
                    } catch (Exception ex) {
                        System.out.println("eeeeee"+ex);
                    }
                }
                @Override
                public void windowLostFocus(final WindowEvent e) {
                    try {
                        if (TestSetupJframe.getTestSetupJframe().getTestSetupJpanel().getLabMusic().getIcon() != null) {
                            Music.player.stop();
                        }
                    } catch (Exception ex) {
                        System.out.println("eeeeeeeee"+ex);
                    }
                }
            });
        } catch (IOException e1) {
            Systeminitial();
        } finally {
            try {
                if (isr != null) {
                    isr.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                if (fis != null) {
                    fis.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    /** 改写配置文件 */
    public void writeTxt() {
        FileOutputStream outputStream = null;
        Properties properties = new Properties();
        try {
            outputStream = new FileOutputStream("resource/other/systemInit.txt");
            TestSetupJpanel setupJpanel = TestSetupJframe.getTestSetupJframe().getTestSetupJpanel();
            //是否新旧版角色写入配置 313611232
            if(setupJpanel.getOldRole().getIcon()!=null){
                properties.setProperty("roleType", "1");
            }else {
                properties.setProperty("roleType", "0");
            }
            //全屏法术 313611232
            if(setupJpanel.getQuanpin().getIcon()!=null){
                properties.setProperty("quanpin", "1");
            }else {
                properties.setProperty("quanpin", "0");
            }
            if(setupJpanel.getLabFullscreen().getIcon()!=null){
                properties.setProperty("showView", "1");
            }else if(setupJpanel.getLabWindow().getIcon()!=null){
                properties.setProperty("showView", "0");
            }else if(setupJpanel.getLabFullscreen1().getIcon()!=null){
                properties.setProperty("showView", "2");
            }
            if(setupJpanel.getLabMusic().getIcon()!=null){
                properties.setProperty("music", "on");
            }else{
                properties.setProperty("music", "off");
            }
            if(setupJpanel.getLabSound().getIcon()!=null){
                properties.setProperty("musicSound", "on");
            }else{
                properties.setProperty("musicSound", "off");
            }
            if(setupJpanel.getLabRefusemsg().getIcon()!=null){
                properties.setProperty("stranger", "on");
            }else{
                properties.setProperty("stranger", "off");
            }
            if(setupJpanel.getLabLetter().getIcon()!=null){
                properties.setProperty("shadow", "on");
            }else{
                properties.setProperty("shadow", "off");
            }
            if(setupJpanel.getLabJoinfriends().getIcon()!=null){
                properties.setProperty("addFriend", "on");
            }else{
                properties.setProperty("addFriend", "off");
            }
            if(setupJpanel.getLabAcceptteam().getIcon()!=null){
                properties.setProperty("acceptTeam", "on");
            }else{
                properties.setProperty("acceptTeam", "off");
            }
            properties.store(outputStream, null);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

    }

}
