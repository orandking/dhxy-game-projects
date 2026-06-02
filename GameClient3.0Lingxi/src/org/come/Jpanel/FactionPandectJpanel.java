package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ScrollPaneConstants;

import org.come.entity.Gang;
import org.come.entity.GangGroup;
import org.come.until.SrcollPanelUI;

import com.tool.btn.FactionBtn;
import com.tool.btn.GangGroupBtn;
import com.tool.tcpimg.UIUtils;

/**
 * 帮派总览面板
 * 
 * @author HGC<br>
 * @time 2020年1月11日 上午11:26:36<br>
 * @class 类名:FactionPandectJpanel<br>
 */
public class FactionPandectJpanel extends JPanel {

    /**
     * 字段名:btnReward 按钮赏功堂<br>
     * 字段名:btnWarehouse 按钮帮派仓库<br>
     * 字段名:btnFourTiger 图标四圣兽白虎<br>
     * 字段名:btnFourDragon 图标四圣兽青龙<br>
     * 字段名:btnFourRosefinch 图标四圣兽朱雀<br>
     * 字段名:btnFourTortoise 图标四圣兽玄武<br>
     * 字段名:btnDoor 图标门<br>
     * 字段名:btnDye 图标染料坊<br>2023
     * 字段名:btnShop 图标商店<br>
     * 字段名:btnTownHall 图标议政厅<br>
     * 字段名:btnBase 图标主基地<br> 2021
     * 字段名:btnTechfun 图标科技坊<br> 2022
     * 字段名:btnForge 图标锻造<br>
     * 字段名:btnWare 图标仓库<br>
     * 字段名:btnKylin 图标麒麟<br> 2026
     * 字段名:btnTwoTiger 图标双白虎<br> 
     * 字段名:btnTwoDragon 图标双青龙<br>
     */
    private FactionBtn btnReward, btnWarehouse,juanxian;
    private GangGroupBtn btnFourTiger, btnFourDragon, btnFourRosefinch, btnFourTortoise,
    btnDoor, btnDye, btnShop, btnTownHall, btnBase, btnTechfun, btnForge, btnWare, btnKylin, btnTwoTiger,
    btnTwoDragon;
    /**
     * 字段名:btnArrTower 塔图标数组<br>
     */
    private GangGroupBtn[] btnArrTower;

    private JLabel labFactionName, labFactionLvl, labFactionMoney, labFactionNum, labFactionWang;

    private JTextArea textArea;
    private JScrollPane scrollPane;

    private FactionCardJpanel factionCardJpanel;

    public FactionPandectJpanel(FactionCardJpanel factionCardJpanel) {
        this.factionCardJpanel = factionCardJpanel;
        setPreferredSize(new Dimension(662, 475));
        setOpaque(false);
        setLayout(null);

        getLabFactionName();
        getLabFactionLvl();
        getLabFactionMoney();
        getLabFactionNum();
        getLabFactionWang();
        getScrollPane();
        getBtnReward();
        getBtnWarehouse();
//        getjuanxian();
        getBtnArrTower();
        getBtnTechfun();
        getBtnTwoDragon();
        getBtnTwoTiger();
        getBtnBase();
        getBtnDoor();
        getBtnDye();
        getBtnForge();
        getBtnKylin();
        getBtnFourDragon();
        getBtnFourRosefinch();
        getBtnFourTiger();
        getBtnFourTortoise();
        getBtnShop();
        getBtnTownHall();
        getBtnWare();
    }

    /** 展示帮派信息 */
    public void showFactionMessage(Gang gang,GangGroup gangGroup) {
        labFactionName.setText(gang.getGangname());
        labFactionLvl.setText(gang.getGanggrade().toString());
        labFactionMoney.setText(gang.getBuilder().toString());
        labFactionNum.setText(gang.getGangnumber().toString());
        labFactionWang.setText(gang.getGangbelong());
        textArea.setText(gang.getIntroduction());
        btnBase.setLvl(gang.getGanggrade().intValue());
        if (gangGroup!=null) {
            btnDye.setLvl(gangGroup.getXy());
            btnTechfun.setLvl(gangGroup.getKj());
        }
    }

    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        if (icon == null) {
            icon = new ImageIcon("inkImg/background/S166.png");
        }
        g.drawImage(icon.getImage(), 0, 0, 662, 475, null);
    }

    public JLabel getLabFactionName() {
        if (labFactionName == null) {
            labFactionName = new JLabel("帮派名称");
            labFactionName.setBounds(541, 87, 101, 16);
            labFactionName.setFont(UIUtils.TEXT_FONT1);
            labFactionName.setForeground(Color.white);
            this.add(labFactionName);
        }
        return labFactionName;
    }

    public void setLabFactionName(JLabel labFactionName) {
        this.labFactionName = labFactionName;
    }

    public JLabel getLabFactionLvl() {
        if (labFactionLvl == null) {
            labFactionLvl = new JLabel("帮派名称");
            labFactionLvl.setBounds(541, 129, 101, 16);
            labFactionLvl.setFont(UIUtils.TEXT_FONT1);
            labFactionLvl.setForeground(Color.white);
            this.add(labFactionLvl);
        }
        return labFactionLvl;
    }

    public void setLabFactionLvl(JLabel labFactionLvl) {
        this.labFactionLvl = labFactionLvl;
    }

    public JLabel getLabFactionMoney() {
        if (labFactionMoney == null) {
            labFactionMoney = new JLabel("帮派名称");
            labFactionMoney.setBounds(541, 171, 101, 16);
            labFactionMoney.setFont(UIUtils.TEXT_FONT1);
            labFactionMoney.setForeground(Color.white);
            this.add(labFactionMoney);
        }
        return labFactionMoney;
    }

    public void setLabFactionMoney(JLabel labFactionMoney) {
        this.labFactionMoney = labFactionMoney;
    }

    public JLabel getLabFactionNum() {
        if (labFactionNum == null) {
            labFactionNum = new JLabel("帮派名称");
            labFactionNum.setFont(UIUtils.TEXT_FONT1);
            labFactionNum.setForeground(Color.white);
            labFactionNum.setBounds(541, 213, 101, 16);
            this.add(labFactionNum);
        }
        return labFactionNum;
    }

    public void setLabFactionNum(JLabel labFactionNum) {
        this.labFactionNum = labFactionNum;
    }

    public JLabel getLabFactionWang() {
        if (labFactionWang == null) {
            labFactionWang = new JLabel("帮派名称");
            labFactionWang.setBounds(541, 255, 101, 16);
            labFactionWang.setFont(UIUtils.TEXT_FONT1);
            labFactionWang.setForeground(Color.white);
            this.add(labFactionWang);
        }
        return labFactionWang;
    }

    public void setLabFactionWang(JLabel labFactionWang) {
        this.labFactionWang = labFactionWang;
    }

    public JTextArea getTextArea() {
        if (textArea == null) {
            textArea = new JTextArea();
            textArea.setOpaque(false);
            textArea.setForeground(Color.white);
            textArea.setFont(UIUtils.TEXT_FONT1);
            textArea.setLineWrap(true);
        }
        return textArea;
    }

    public void setTextArea(JTextArea textArea) {
        this.textArea = textArea;
    }

    public JScrollPane getScrollPane() {
        if (scrollPane == null) {
            scrollPane = new JScrollPane(getTextArea());
            scrollPane.getVerticalScrollBar().setUI(new SrcollPanelUI());
            scrollPane.getVerticalScrollBar().setUnitIncrement(30);
            scrollPane.setOpaque(false);
            scrollPane.getViewport().setOpaque(false);
            scrollPane.setBounds(50, 345, 490, 88);
            scrollPane.setBorder(BorderFactory.createEmptyBorder());
            scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
            scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            this.add(scrollPane);
        }
        return scrollPane;
    }

    public void setScrollPane(JScrollPane scrollPane) {
        this.scrollPane = scrollPane;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public void setjuanxian(FactionBtn btnReward) {
        this.juanxian = juanxian;
    }

    public FactionBtn getjuanxian() {
        if (juanxian == null) {
            juanxian = new FactionBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, "帮派捐献",
                    UIUtils.TEXT_HY16, 4, this);
            juanxian.setBounds(541, 313, 100, 26);
            this.add(juanxian);

        }
        return juanxian;
    }
    public FactionBtn getBtnReward() {
        if (btnReward == null) {
            btnReward = new FactionBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, "赏功堂", UIUtils.TEXT_HY16, 8,
                    this);
            btnReward.setBounds(541, 343, 100, 26);
            this.add(btnReward);

        }
        return btnReward;
    }

    public void setBtnReward(FactionBtn btnReward) {
        this.btnReward = btnReward;
    }

    public FactionBtn getBtnWarehouse() {
        if (btnWarehouse == null) {
            btnWarehouse = new FactionBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, "帮派仓库",
                    UIUtils.TEXT_HY16, 9, this);
            btnWarehouse.setBounds(541, 373, 100, 26);
            this.add(btnWarehouse);

        }
        return btnWarehouse;
    }

    public void setBtnWarehouse(FactionBtn btnWarehouse) {
        this.btnWarehouse = btnWarehouse;
    }

    public FactionCardJpanel getFactionCardJpanel() {
        return factionCardJpanel;
    }

    public void setFactionCardJpanel(FactionCardJpanel factionCardJpanel) {
        this.factionCardJpanel = factionCardJpanel;
    }

    public GangGroupBtn getBtnFourTiger() {
        if (btnFourTiger == null) {
            btnFourTiger = new GangGroupBtn("inkImg/button/B292.png", 1, 0);
            btnFourTiger.setBounds(250, 180, 19, 18);
            this.add(btnFourTiger);
        }
        return btnFourTiger;
    }
    public GangGroupBtn getBtnFourDragon() {
        if (btnFourDragon == null) {
            btnFourDragon = new GangGroupBtn("inkImg/button/B294.png", 1, 0);
            btnFourDragon.setBounds(203, 202, 22, 19);
            this.add(btnFourDragon);
        }
        return btnFourDragon;
    }
    public GangGroupBtn getBtnFourRosefinch() {
        if (btnFourRosefinch == null) {
            btnFourRosefinch = new GangGroupBtn("inkImg/button/B293.png",1,0);
            btnFourRosefinch.setBounds(293, 204, 20, 22);
            this.add(btnFourRosefinch);
        }
        return btnFourRosefinch;
    }
    public GangGroupBtn getBtnFourTortoise() {
        if (btnFourTortoise == null) {
            btnFourTortoise = new GangGroupBtn("inkImg/button/B295.png",1,0);
            btnFourTortoise.setBounds(244, 224, 16, 22);
            this.add(btnFourTortoise);
        }
        return btnFourTortoise;
    }

    public GangGroupBtn getBtnDoor() {
        if (btnDoor == null) {
            btnDoor = new GangGroupBtn("inkImg/button/B300.png",1,0);
            btnDoor.setBounds(93, 231, 78, 59);
            this.add(btnDoor);
        }
        return btnDoor;
    }

    public GangGroupBtn getBtnDye() {
        if (btnDye == null) {
            btnDye = new GangGroupBtn("inkImg/button/B301.png",1,2023);
            btnDye.setBounds(427, 160, 102, 70);
            this.add(btnDye);
        }
        return btnDye;
    }

    public GangGroupBtn getBtnShop() {
        if (btnShop == null) {
            btnShop = new GangGroupBtn("inkImg/button/B302.png",1,0);
            btnShop.setBounds(50, 175, 57, 61);
            this.add(btnShop);
        }
        return btnShop;
    }

    public GangGroupBtn getBtnTownHall() {
        if (btnTownHall == null) {
            btnTownHall = new GangGroupBtn("inkImg/button/B304.png",1,0);
            btnTownHall.setBounds(438, 62, 87, 71);
            this.add(btnTownHall);
        }
        return btnTownHall;
    }

    public GangGroupBtn getBtnBase() {
        if (btnBase == null) {
            btnBase = new GangGroupBtn("inkImg/button/B305.png",1,2021);
            btnBase.setBounds(330, 93, 130, 88);
            this.add(btnBase);
        }
        return btnBase;
    }

    public GangGroupBtn getBtnTechfun() {
        if (btnTechfun == null) {
            btnTechfun = new GangGroupBtn("inkImg/button/B299.png",1,2022);
            btnTechfun.setBounds(385, 200, 108, 85);
            this.add(btnTechfun);
        }
        return btnTechfun;
    }
    
    public GangGroupBtn getBtnForge() {
        if (btnForge == null) {
            btnForge = new GangGroupBtn("inkImg/button/B298.png",1,0);
            btnForge.setBounds(305, 256, 86, 52);
            this.add(btnForge);
        }
        return btnForge;
    }

    public GangGroupBtn getBtnWare() {
        if (btnWare == null) {
            btnWare = new GangGroupBtn("inkImg/button/B297.png",1,4000);
            btnWare.setBounds(279, 75, 99, 67);
            this.add(btnWare);
        }
        return btnWare;
    }

    public GangGroupBtn getBtnKylin() {
        if (btnKylin == null) {
            btnKylin = new GangGroupBtn("inkImg/button/B296.png",1,2026);
            btnKylin.setBounds(241, 179, 38, 47);
            this.add(btnKylin);
        }
        return btnKylin;
    }

    public GangGroupBtn getBtnTwoTiger() {
        if (btnTwoTiger == null) {
            btnTwoTiger = new GangGroupBtn("inkImg/button/B290.png",1,0);
            btnTwoTiger.setBounds(326, 134, 21, 32);
            this.add(btnTwoTiger);
        }
        return btnTwoTiger;
    }

    public GangGroupBtn getBtnTwoDragon() {
        if (btnTwoDragon == null) {
            btnTwoDragon = new GangGroupBtn("inkImg/button/B291.png",1,0);
            btnTwoDragon.setBounds(370, 160, 21, 27);
            this.add(btnTwoDragon);
        }
        return btnTwoDragon;
    }

    public GangGroupBtn[] getBtnArrTower() {
        if (btnArrTower == null) {
            btnArrTower = new GangGroupBtn[8];
            for (int i = 0; i < btnArrTower.length; i++) {// 24,42
                btnArrTower[i] = new GangGroupBtn("inkImg/button/B303.png", 1,0);
                this.add(btnArrTower[i]);
            }
            btnArrTower[0].setBounds(106, 276 - 42, 24, 42);
            btnArrTower[1].setBounds(152, 299 - 42, 24, 42);
            btnArrTower[2].setBounds(179, 244 - 42, 24, 42);
            btnArrTower[3].setBounds(210, 264 - 42, 24, 42);
            btnArrTower[4].setBounds(279, 190 - 42, 24, 42);
            btnArrTower[5].setBounds(312, 210 - 42, 24, 42);
            btnArrTower[6].setBounds(423, 100 - 42, 24, 42);
            btnArrTower[7].setBounds(496, 142 - 42, 24, 42);

        }
        return btnArrTower;
    }

    public FactionBtn getJuanxian() {
        return juanxian;
    }

    public void setJuanxian(FactionBtn juanxian) {
        this.juanxian = juanxian;
    }

    public void setBtnFourTiger(GangGroupBtn btnFourTiger) {
        this.btnFourTiger = btnFourTiger;
    }

    public void setBtnFourDragon(GangGroupBtn btnFourDragon) {
        this.btnFourDragon = btnFourDragon;
    }

    public void setBtnFourRosefinch(GangGroupBtn btnFourRosefinch) {
        this.btnFourRosefinch = btnFourRosefinch;
    }

    public void setBtnFourTortoise(GangGroupBtn btnFourTortoise) {
        this.btnFourTortoise = btnFourTortoise;
    }

    public void setBtnDoor(GangGroupBtn btnDoor) {
        this.btnDoor = btnDoor;
    }

    public void setBtnDye(GangGroupBtn btnDye) {
        this.btnDye = btnDye;
    }

    public void setBtnShop(GangGroupBtn btnShop) {
        this.btnShop = btnShop;
    }

    public void setBtnTownHall(GangGroupBtn btnTownHall) {
        this.btnTownHall = btnTownHall;
    }

    public void setBtnBase(GangGroupBtn btnBase) {
        this.btnBase = btnBase;
    }

    public void setBtnTechfun(GangGroupBtn btnTechfun) {
        this.btnTechfun = btnTechfun;
    }

    public void setBtnForge(GangGroupBtn btnForge) {
        this.btnForge = btnForge;
    }

    public void setBtnWare(GangGroupBtn btnWare) {
        this.btnWare = btnWare;
    }

    public void setBtnKylin(GangGroupBtn btnKylin) {
        this.btnKylin = btnKylin;
    }

    public void setBtnTwoTiger(GangGroupBtn btnTwoTiger) {
        this.btnTwoTiger = btnTwoTiger;
    }

    public void setBtnTwoDragon(GangGroupBtn btnTwoDragon) {
        this.btnTwoDragon = btnTwoDragon;
    }

    public void setBtnArrTower(GangGroupBtn[] btnArrTower) {
        this.btnArrTower = btnArrTower;
    }
}
