package org.come.feixingqi;

import com.tool.btn.FormsOnOffBtn;
import com.tool.image.ImageMixDeal;
import com.tool.image.ManimgAttribute;
import com.tool.tcp.NewPart;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;
import org.come.Jpanel.ZhuJpanel;
import org.come.bean.RoleShow;
import org.come.until.CutButtonImage;
import org.come.until.ExpIncreaseUntil;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.Vector;

public class FeixingJPanel extends JPanel {
    private JLabel labfeixingName;//飞行器名字
    private JLabel labmounttili;//燃灵值
    private JLabel usetili;//每分钟消耗的燃灵值
    private JLabel lablingturong;//灵兔绒
    private JLabel labmountpower;//技能修炼等级
    private JLabel labmountexp;//灵动值
    private JLabel speed;//当前飞行速度
    private JLabel nextspeed;//下一等级飞行速度
    private JLabel openTx;//下一等级飞行速度
    private JList<String> listfeixing;
    private DefaultListModel<String> modelfeixing;
    private JLabel[] tabfeixing = new JLabel[6];//放置飞行器6个小图标
    public static int feixingNO = -1;
    public static int xuanzhong = -1;
    private FeixingPanelBtn btnRiding;//起飞降落
    private FeixingPanelBtn zhuangbei;//装备
    private FeixingPanelBtn btnControl;//升阶
    private FeixingPanelBtn btnXiu;//修炼
    private FeixingPanelBtn btnFeeding;//补充燃灵
    private FeixingPanelBtn btnRelease;//销毁飞行器
    private Vector<Vector<String>> verVectors;
    int shu = 0;
    private ImageIcon icon;

    public FeixingJPanel() throws Exception {
        setPreferredSize(new Dimension(496, 454));
        setLayout(null);
        setBackground(UIUtils.Color_BACK);
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/hongmu/s74.png", 1, 401);
        offBtn.setBounds(465, 0, 25, 25);
        add(offBtn);
        Font font = new Font("楷体", 1, 14);
        Font font1 = new Font("楷体", 1, 18);

        this.labfeixingName = new JLabel();
        this.labfeixingName.setBounds(300, 60, 190, 17);
        this.labfeixingName.setForeground(Color.yellow);
        this.labfeixingName.setFont(font1);
        add(this.labfeixingName);
        //当前燃灵值
        this.labmounttili = new JLabel();
        this.labmounttili.setBounds(140, 255, 99, 17);
        this.labmounttili.setForeground(Color.WHITE);
        this.labmounttili.setFont(font);
        add(this.labmounttili);
        //每分钟消耗的燃灵值
        this.usetili = new JLabel();
        this.usetili.setBounds(180, 279, 99, 17);
        this.usetili.setForeground(Color.WHITE);
        this.usetili.setFont(font);
        add(this.usetili);
        //兔绒
        this.lablingturong = new JLabel();
        this.lablingturong.setBounds(340, 211, 99, 17);
        this.lablingturong.setForeground(Color.WHITE);
        this.lablingturong.setFont(font);
        add(this.lablingturong);
        //修炼技能等级
        this.labmountpower = new JLabel();
        this.labmountpower.setBounds(350, 92, 99, 17);
        this.labmountpower.setForeground(Color.WHITE);
        this.labmountpower.setFont(font);
        add(this.labmountpower);
        //灵动值
        this.labmountexp = new JLabel();
        this.labmountexp.setBounds(350, 117, 99, 17);
        this.labmountexp.setForeground(Color.WHITE);
        this.labmountexp.setFont(font);
        add(this.labmountexp);
        //当前飞行速度
        this.speed = new JLabel();
        this.speed.setBounds(342, 246, 99, 17);
        this.speed.setForeground(Color.orange);
        this.speed.setFont(new Font("楷体", 2, 16));
        add(this.speed);
        //下一级飞行速度
        this.nextspeed = new JLabel();
        this.nextspeed.setBounds(410, 246, 99, 17);
        this.nextspeed.setForeground(Color.orange);
        this.nextspeed.setFont(new Font("楷体", 2, 16));
        add(this.nextspeed);
        //开启特效
        this.openTx = new JLabel("", SwingConstants.CENTER);
        openTx.setIcon(CutButtonImage.getImage("inkImg/button/B118.png", 9, 9));
        this.openTx.setBounds(79, 385, 17, 17);
        openTx.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if(openTx.getIcon()==null){
                    ManimgAttribute.fxbj=true;
                    openTx.setIcon(CutButtonImage.getImage("inkImg/button/B118.png", 9, 9));
                }else{
                    openTx.setIcon(null);
                    ManimgAttribute.fxbj=false;
                }
            }
        });
        add(this.openTx);

        for (int i = 0; i < 6; i++) {
            tabfeixing[i] = new JLabel();
            tabfeixing[i].setBounds(55 + i * 66, 314, 52, 52);
            tabfeixing[i].setIcon(null);
            tabfeixing[i].addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                }
            });
            add(this.tabfeixing[i]);
        }
        this.modelfeixing = new DefaultListModel<>();
        this.listfeixing = new JList<String>() {  };
        this.listfeixing.setSelectionBackground(new Color(33, 42, 52));
        this.listfeixing.setSelectionForeground(Color.GREEN);
        this.listfeixing.setForeground(Color.GREEN);
        this.listfeixing.setFont(new Font("楷体", 1, 14));
        this.listfeixing.setBackground(UIUtils.Color_BACK);
        this.listfeixing.setModel(this.modelfeixing);
        this.listfeixing.addListSelectionListener(new ListSelectionListener() {

            public void valueChanged(ListSelectionEvent e) {
                try {
                    if (listfeixing.getSelectedIndex() >= 0) {
                        Feixing mount = ZhuJpanel.getListFeixing().get(listfeixing.getSelectedIndex());
                        ExpIncreaseUntil.showFeixingValue(mount);
                        if (mount.getFeixingid().intValue() == ImageMixDeal.userimg.getRoleShow().getFeixing_id()) {
                            btnRiding.setText("降落");
                        } else {
                            btnRiding.setText("起飞");
                        }
                    }
                } catch (Exception e2) {

                    e2.printStackTrace();
                }
            }
        });
        this.verVectors = new Vector<>();
        Vector<String> verStrings = new Vector<>();
        verStrings.add("");
        verStrings.add("");


        this.btnRiding = new FeixingPanelBtn("inkImg/hongmu/50x50.png", 1, "起飞", this);
        this.btnRiding.setBounds(390, 380, 49, 26);
        btnRiding.setColors(UIUtils.COLOR_YELLOW);
        add(btnRiding);

        this.zhuangbei = new FeixingPanelBtn("inkImg/hongmu/50x50.png", 1, "装备", this);
        this.zhuangbei.setBounds(330, 380, 49, 26);
        zhuangbei.setColors(UIUtils.COLOR_YELLOW);
        add(zhuangbei);

        this.btnControl = new FeixingPanelBtn("inkImg/hongmu/50x50.png", 1, "升阶", this);
        this.btnControl.setBounds(330, 270, 49, 26);
        btnControl.setColors(UIUtils.COLOR_YELLOW);
        add(btnControl);

        this.btnXiu = new FeixingPanelBtn("inkImg/hongmu/21_png.button.tab_nex.png", 1, "修炼", this);
        btnXiu.setFont(UIUtils.TEXT_FONT2);
        btnXiu.setColors(UIUtils.COLOR_YELLOW);
        this.btnXiu.setBounds(410, 90, 33, 19);
        add(btnXiu);

        this.btnFeeding = new FeixingPanelBtn("inkImg/hongmu/21_png.button.tab_nex.png", 1, "补充", this);
        btnFeeding.setFont(UIUtils.TEXT_FONT2);
        btnFeeding.setColors(UIUtils.COLOR_YELLOW);
        this.btnFeeding.setBounds(214, 252, 34, 18);
        add(btnFeeding);

        this.btnRelease = new FeixingPanelBtn("inkImg/hongmu/21_png.button.tab_nex.png", 1, "摧毁", this);
        btnRelease.setFont(UIUtils.TEXT_FONT2);
        btnRelease.setColors(UIUtils.COLOR_YELLOW);
        this.btnRelease.setBounds(26, 380, 38, 19);
        add(btnRelease);
    }

    private NewPart newPart;

    private int mountid;
    private int mountlvl;

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (this.icon == null) {
            this.icon = new ImageIcon("inkImg/background/fly-bg.png");
        }
        g.drawImage(this.icon.getImage(), 0, 0, 496, 454, this);
        if (feixingNO != -1&&xuanzhong!=-1) {
            int index = feixingNO;
            if (ZhuJpanel.getListFeixing().size() > index) {
                g.drawImage(xzImg.getImage(),tabfeixing[feixingNO].getX()+35,tabfeixing[feixingNO].getY(),20,20,null);
                Feixing mount = ZhuJpanel.getListFeixing().get(xuanzhong);
                mountid = mount.getFeixingid().intValue();
                mountlvl = mount.getFeixinglorder().intValue()-1;
                Integer feixinglvl = Integer.valueOf(String.valueOf(mountlvl) + mountid);
                NewPart newPart1 = SpriteFactory.createPart(ImageMixDeal.userimg.getRoleShow().getSpecies_id().longValue(), 2, 1, null);
                newPart = SpriteFactory.createPart((150000 + feixinglvl), 2, 1, null);
                newPart.addPart(newPart1);
                newPart.draw(g, 160, 190, 0, ImageMixDeal.userimg.getTime());
            }
        }else{
            newPart=SpriteFactory.createPart(ImageMixDeal.userimg.getRoleShow().getSpecies_id().longValue(), 2, 1, null);
            newPart.draw(g, 160, 190, 0, ImageMixDeal.userimg.getTime());
        }
        if(xuanzhong!=-1&&sprite!=null){
            sprite.updateToTime(ImageMixDeal.userimg.getTime(), 0);
            sprite.draw(g, tabfeixing[xuanzhong].getX(), tabfeixing[xuanzhong].getY());
        }
    }

    public void shuaxin() {
        for (int v = 0; v <6; v++) {
            this.tabfeixing[v].setIcon(null);
            this.tabfeixing[v].addMouseListener(null);
        }
        for (int i = 0; i < ZhuJpanel.getListFeixing().size(); i++) {
             Feixing mount = ZhuJpanel.getListFeixing().get(i);
            int mountid = mount.getFeixingid().intValue();
            int mountlvl = mount.getFeixinglorder().intValue()-1;
                ImageIcon img = new ImageIcon("img/item/fx" + String.valueOf(mountlvl) + mountid + ".png");
                img.setImage(img.getImage().getScaledInstance(52, 52, 10));
                this.tabfeixing[i].setIcon(img);
            final int x = i;
            this.tabfeixing[i].addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    xuanzhong=x;
                    ExpIncreaseUntil.showFeixingValue(mount);
                    //设置选中
                }
            });
        }
    }
    //选中流动框
    Sprite sprite=SpriteFactory.VloadSprite("resource/mouse/flicker.tcp", null);
    //装备图标
    public static ImageIcon xzImg = new ImageIcon("img/lingbao/msg/lf_g.png");

    public JLabel getLabfeixingName() {
        return labfeixingName;
    }

    public void setLabfeixingName(JLabel labfeixingName) {
        this.labfeixingName = labfeixingName;
    }

    public JLabel getLabmounttili() {
        return labmounttili;
    }

    public void setLabmounttili(JLabel labmounttili) {
        this.labmounttili = labmounttili;
    }

    public JLabel getLablingturong() {
        return lablingturong;
    }

    public void setLablingturong(JLabel lablingturong) {
        this.lablingturong = lablingturong;
    }

    public JLabel getLabmountpower() {
        return labmountpower;
    }

    public void setLabmountpower(JLabel labmountpower) {
        this.labmountpower = labmountpower;
    }


    public JLabel getLabmountexp() {
        return labmountexp;
    }

    public void setLabmountexp(JLabel labmountexp) {
        this.labmountexp = labmountexp;
    }

    public JList<String> getListfeixing() {
        return listfeixing;
    }

    public void setListfeixing(JList<String> listfeixing) {
        this.listfeixing = listfeixing;
    }

    public DefaultListModel<String> getModelfeixing() {
        return modelfeixing;
    }

    public void setModelfeixing(DefaultListModel<String> modelfeixing) {
        this.modelfeixing = modelfeixing;
    }

    public JLabel[] getTabfeixing() {
        return tabfeixing;
    }

    public void setTabfeixing(JLabel[] tabfeixing) {
        this.tabfeixing = tabfeixing;
    }

    public static int getFeixingNO() {
        return feixingNO;
    }

    public static void setFeixingNO(int feixingNO) {
        FeixingJPanel.feixingNO = feixingNO;
    }



    public FeixingPanelBtn getBtnRiding() {
        return btnRiding;
    }

    public void setBtnRiding(FeixingPanelBtn btnRiding) {
        this.btnRiding = btnRiding;
    }

    public FeixingPanelBtn getBtnControl() {
        return btnControl;
    }

    public void setBtnControl(FeixingPanelBtn btnControl) {
        this.btnControl = btnControl;
    }

    public FeixingPanelBtn getBtnFeeding() {
        return btnFeeding;
    }

    public void setBtnFeeding(FeixingPanelBtn btnFeeding) {
        this.btnFeeding = btnFeeding;
    }


    public FeixingPanelBtn getBtnRelease() {
        return btnRelease;
    }

    public void setBtnRelease(FeixingPanelBtn btnRelease) {
        this.btnRelease = btnRelease;
    }



    public Vector<Vector<String>> getVerVectors() {
        return verVectors;
    }

    public void setVerVectors(Vector<Vector<String>> verVectors) {
        this.verVectors = verVectors;
    }

    public int getShu() {
        return shu;
    }

    public void setShu(int shu) {
        this.shu = shu;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public NewPart getNewPart() {
        return newPart;
    }

    public void setNewPart(NewPart newPart) {
        this.newPart = newPart;
    }


    public int getMountid() {
        return mountid;
    }

    public void setMountid(int mountid) {
        this.mountid = mountid;
    }

    public int getMountlvl() {
        return mountlvl;
    }

    public void setMountlvl(int mountlvl) {
        this.mountlvl = mountlvl;
    }

    public JLabel getUsetili() {
        return usetili;
    }

    public void setUsetili(JLabel usetili) {
        this.usetili = usetili;
    }

    public JLabel getSpeed() {
        return speed;
    }

    public void setSpeed(JLabel speed) {
        this.speed = speed;
    }

    public static int getXuanzhong() {
        return xuanzhong;
    }

    public static void setXuanzhong(int xuanzhong) {
        FeixingJPanel.xuanzhong = xuanzhong;
    }

    public FeixingPanelBtn getZhuangbei() {
        return zhuangbei;
    }

    public void setZhuangbei(FeixingPanelBtn zhuangbei) {
        this.zhuangbei = zhuangbei;
    }

    public FeixingPanelBtn getBtnXiu() {
        return btnXiu;
    }

    public void setBtnXiu(FeixingPanelBtn btnXiu) {
        this.btnXiu = btnXiu;
    }

    public JLabel getNextspeed() {
        return nextspeed;
    }

    public void setNextspeed(JLabel nextspeed) {
        this.nextspeed = nextspeed;
    }

    public Sprite getSprite() {
        return sprite;
    }

    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

    public static ImageIcon getXzImg() {
        return xzImg;
    }

    public static void setXzImg(ImageIcon xzImg) {
        FeixingJPanel.xzImg = xzImg;
    }

    public JLabel getOpenTx() {
        return openTx;
    }

    public void setOpenTx(JLabel openTx) {
        this.openTx = openTx;
    }
}