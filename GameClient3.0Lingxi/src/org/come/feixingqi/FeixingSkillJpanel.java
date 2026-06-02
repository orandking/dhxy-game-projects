package org.come.feixingqi;

import com.tool.btn.FormsOnOffBtn;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;
import org.come.Jpanel.ZhuJpanel;
import org.come.bean.LoginResult;
import org.come.until.CutButtonImage;
import org.come.until.Util;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class FeixingSkillJpanel extends JPanel {
    private JLabel labLvl,  labNeedExp, labHaveExp;
    private FeixingPanelBtn btnPractice;//技能修炼按钮
    private BigDecimal money = new BigDecimal(2000000);//修炼所需金币
    private int menuType = -1;
    FeixingJPanel feixingJPanel;
    Feixing feixing;
    private JLabel experience,exptest,skillname; // 经验
    public FeixingSkillJpanel() {
        setPreferredSize(new Dimension(296, 358));
        setOpaque(false);
        setLayout(null);
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/hongmu/s74.png", 1, 911);
        offBtn.setBounds(270, 0, 25, 25);
        this.add(offBtn);

        exptest = new JLabel();
        exptest.setBounds(173, 127, 98, 14);
        exptest.setForeground(UIUtils.COLOR_HURTB3);
        add(exptest);
        skillname = new JLabel("飞行");
        skillname.setBounds(173, 75, 98, 14);
        skillname.setForeground(UIUtils.COLOR_HURTB3);
        add(skillname);
        this.add(getExperience());
        getLabHaveExp();
        getLabLvl();
        getLabNeedExp();
        btnPractice=new FeixingPanelBtn("inkImg/hongmu/a2.png", 1, "技能修炼");
        btnPractice.setBounds(120, 290, 85, 30);
        btnPractice.setColors(UIUtils.COLOR_YELLOW);
        add(btnPractice);
    }

    /** 展示面板 */
    public void showPanel(FeixingJPanel feixingJPanel) {
        this.feixingJPanel=feixingJPanel;
        btnPractice.setFeixingJPanel(feixingJPanel);
        if(feixingJPanel.xuanzhong!=-1){
            feixing= ZhuJpanel.getListFeixing().get(feixingJPanel.xuanzhong);
            Integer feixinglorder = feixing.getFeixinglorder();
            Double i = feixing.getSkilllvl().doubleValue() / (double) (feixinglorder*16) * 125d;
            exptest.setText(feixing.getSkilllvl()>=(feixinglorder*16)?feixinglorder*16+"/"+feixinglorder*16:feixing.getSkilllvl()+"/"+feixinglorder*16);
            experience.setIcon(CutButtonImage.getImage("inkImg/background/S22.png", feixing.getSkilllvl() == 0 ? 1 : i.intValue(), 14));
            LoginResult loginResult = RoleData.getRoleData().getLoginResult();
            labLvl.setText(String.valueOf(feixinglorder));
            labHaveExp.setText(loginResult.getExperience().toString());
        }
        labNeedExp.setText("2000000");
    }


    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        if (icon == null) {
            icon = new ImageIcon("inkImg/background/fly-promote-bg.png");
        }
        g.drawImage(icon.getImage(), 0, 0, 296, 358, null);
        Util.drawMoney(g, 126, 270);
        if (money != null) {
            Util.drawPrice(g, money, 126, 245);
        }
    }

    public JLabel getLabLvl() {
        if (labLvl == null) {
            labLvl = new JLabel();
            labLvl.setBounds(185, 101, 40, 16);
            labLvl.setForeground(Color.white);
            labLvl.setFont(UIUtils.TEXT_FONT1);
            this.add(labLvl);
        }
        return labLvl;
    }

    public void setLabLvl(JLabel labLvl) {
        this.labLvl = labLvl;
    }


    public JLabel getLabNeedExp() {
        if (labNeedExp == null) {
            labNeedExp = new JLabel();
            labNeedExp.setBounds(126, 180, 127, 16);
            labNeedExp.setForeground(Color.white);
            labNeedExp.setFont(UIUtils.TEXT_FONT1);
            this.add(labNeedExp);
        }
        return labNeedExp;
    }

    public void setLabNeedExp(JLabel labNeedExp) {
        this.labNeedExp = labNeedExp;
    }

    public JLabel getLabHaveExp() {
        if (labHaveExp == null) {
            labHaveExp = new JLabel();
            labHaveExp.setBounds(126, 205, 127, 16);
            labHaveExp.setForeground(Color.white);
            labHaveExp.setFont(UIUtils.TEXT_FONT1);
            this.add(labHaveExp);
        }
        return labHaveExp;
    }


    public BigDecimal getMoney() {
        return money;
    }

    public void setMoney(BigDecimal money) {
        this.money = money;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }


    public FeixingPanelBtn getBtnPractice() {
        return btnPractice;
    }

    public void setBtnPractice(FeixingPanelBtn btnPractice) {
        this.btnPractice = btnPractice;
    }

    public int getMenuType() {
        return menuType;
    }

    public void setMenuType(int menuType) {
        this.menuType = menuType;
    }
    public JLabel getExperience() {
        if (experience == null) {
            experience = new JLabel();
            experience.setBounds(125, 127, 125, 14);
            experience.setOpaque(false);

        }
        return experience;
    }

    public FeixingJPanel getFeixingJPanel() {
        return feixingJPanel;
    }

    public void setFeixingJPanel(FeixingJPanel feixingJPanel) {
        this.feixingJPanel = feixingJPanel;
    }

    public Feixing getFeixing() {
        return feixing;
    }

    public void setFeixing(Feixing feixing) {
        this.feixing = feixing;
    }

    public void setExperience(JLabel experience) {
        this.experience = experience;
    }
}
