package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.come.Frame.Teststatejframe;
import org.come.gltools.HuanPiConfig;
import org.come.mouslisten.PointChangeMouslisten;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;
import org.soaring.btn.CharacterBtn;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.JpanelOnJalbelBtn;
import com.tool.btn.SpecificBtn;
import com.tool.tcpimg.UIUtils;

/**
 * 人物状态窗口类
 * 
 * @author Administrator
 * 
 */

public class TeststateJpanel extends JPanel implements MouseListener {

    private final long serialVersionUID = 1L;
    private Teststatejframe teststatejframe;
    private int expsize;// 放置飞升经验条的长度
    private JLabel label;
    private JLabel labrolename // 名字输入框
            ,
            labappeleid // 角色Id
            , labappellation // 称谓输入框
            , labrace// 种族输入框
            , labgangs// 帮派输入框
            , labprestige// 声望输入框
            , labrecord// 战绩输入框
            , labrisegrade// 飞升等级
            , labrolelevel// 等级输入框
            , labHP, labMP, labAP, labSP, labCP, labEXP// HP、MP、AP、SP、禅定、EXP
            , labrootbone// 根骨输入框
            , labintelligence// 灵性输入框
            , labpower// 力量输入框
            , labspeed// 敏捷输入框
            , labability // 定力输入框
            , labpointnumber// 可分配点数输入框
            , labrolehead;// 人物头像
    private JpanelOnJalbelBtn btnmount,// 灵宝按钮
            wingBtn,// 翅膀按钮
            btnsure,// 确认加点按钮
            btnroleresistance// 角色抗性按钮
            , btndskills// 技能查看按钮
            , btnstall// 在线摆摊按钮
            , btnset// 套装
            , btnSevenTwo;// 七十二变

    private CharacterBtn nameBtn // 姓名按钮
            ,
            idBtn // id按钮
            , labappellationBtn // 称谓按钮
            , attributeBtn // 切换属性按钮
            , transformationBtn;// 转换

    private CharacterBtn[] dians = new CharacterBtn[10];
    private SpecificBtn btnXxzb;// 形象装扮按钮
    //皮肤切换 313611232
    FormsOnOffBtn offBtn;
    private JLabel labroleheadFrame;
    /**
     * 飞升后人物面板
     * 
     * @param teststatejframe
     * @throws Exception
     */
    public TeststateJpanel(Teststatejframe teststatejframe) throws Exception {

        this.setPreferredSize(new Dimension(362, 455));
        this.setOpaque(false);
        this.setLayout(null);

        // 关闭按钮事件
        offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 0);
        offBtn.setBounds(362 - 37, 10, 25, 25);
        this.add(offBtn);

        // 形象装扮按钮
        btnXxzb = new SpecificBtn("inkImg/button/49.png", 1, UIUtils.COLOR_BTNTEXT, "形象装扮", 1);
        btnXxzb.setBounds(70, 164, 68, 17);
        this.add(btnXxzb);

        for (int i = 0; i < dians.length; i++) {
            if (i % 2 == 0) {
                dians[i] = new CharacterBtn("inkImg/button/12.png", 1, 10 + i);
            } else {
                dians[i] = new CharacterBtn("inkImg/button/11.png", 1, 10 + i);
            }
            dians[i].setBounds(312 + i % 2 * 13, 213 + i / 2 * 24, 11, 16);
            dians[i].addMouseListener(new PointChangeMouslisten(i));
            this.add(dians[i]);
        }
        
        Font font = new Font("微软雅黑", 0, 12);

        // 名字
        labrolename = new JLabel();
        labrolename.setBounds(215, 33, 120, 15);
        labrolename.setForeground(Color.WHITE);
        labrolename.setFont(font);
        this.add(labrolename);

        // 角色Id
        labappeleid = new JLabel();
        labappeleid.setBounds(215, 59, 120, 15);
        labappeleid.setForeground(new Color(184, 164, 72));
        labappeleid.setFont(font);
        this.add(labappeleid);

        // 帮派
        labgangs = new JLabel();
        labgangs.setBounds(215, 81, 120, 15);
        labgangs.setForeground(Color.WHITE);
        labgangs.setFont(font);
        this.add(labgangs);

        // 声望
        labprestige = new JLabel();
        labprestige.setBounds(215, 106, 120, 15);
        labprestige.setForeground(Color.WHITE);
        labprestige.setFont(font);
        this.add(labprestige);

        // 战绩
        labrecord = new JLabel();
        labrecord.setBounds(215, 129, 120, 15);
        labrecord.setForeground(Color.WHITE);
        labrecord.setFont(font);
        this.add(labrecord);

        // 称谓
        labappellation = new JLabel();
        labappellation.setBounds(215, 150, 120, 18);
        labappellation.setForeground(Color.WHITE);
        labappellation.setFont(font);
        this.add(labappellation);

        // 种族
        labrace = new JLabel();
        labrace.setBounds(53, 148, 100, 15);
        labrace.setForeground(new Color(0, 0, 0));
        labrace.setFont(UIUtils.TEXT_HY17);
        labrace.setHorizontalAlignment(SwingConstants.CENTER);
        this.add(labrace);

        // 飞升等级
        labrisegrade = new JLabel();
        labrisegrade.setBounds(91, 156, 55, 15);
        labrisegrade.setForeground(Color.WHITE);
        labrisegrade.setFont(font);
        this.add(labrisegrade);

        // 级别
        labrolelevel = new JLabel();
        labrolelevel.setBounds(80, 189, 80, 15);
        labrolelevel.setForeground(Color.WHITE);
        labrolelevel.setFont(font);
        this.add(labrolelevel);

        // HP
        labHP = new JLabel();
        labHP.setBounds(80, 213, 150, 15);
        labHP.setForeground(Color.WHITE);
        labHP.setFont(font);
        this.add(labHP);

        // MP
        labMP = new JLabel();
        labMP.setBounds(80, 237, 150, 15);
        labMP.setForeground(Color.WHITE);
        labMP.setFont(font);
        this.add(labMP);

        // AP
        labAP = new JLabel();
        labAP.setBounds(80, 261, 125, 15);
        labAP.setForeground(Color.WHITE);
        labAP.setFont(font);
        this.add(labAP);

        // SP
        labSP = new JLabel();
        labSP.setBounds(80, 285, 125, 15);
        labSP.setForeground(Color.WHITE);
        labSP.setFont(font);
        this.add(labSP);

        // 禅定
        labCP = new JLabel();
        labCP.setBounds(80, 309, 125, 15);
        labCP.setForeground(Color.WHITE);
        labCP.setFont(font);
        this.add(labCP);

        // EXP
        labEXP = new JLabel();
        labEXP.setBounds(91, 309, 185, 15);
        labEXP.setForeground(Color.WHITE);
        labEXP.setFont(font);
        this.add(labEXP);

        // 根骨
        labrootbone = new JLabel();
        labrootbone.setBounds(275, 213, 61, 15);
        labrootbone.setForeground(Color.WHITE);
        labrootbone.setFont(font);
        this.add(labrootbone);

        // 灵性
        labintelligence = new JLabel();
        labintelligence.setBounds(275, 237, 61, 15);
        labintelligence.setForeground(Color.WHITE);
        labintelligence.setFont(font);
        this.add(labintelligence);

        // 力量
        labpower = new JLabel();
        labpower.setBounds(275, 261, 61, 15);
        labpower.setForeground(Color.WHITE);
        labpower.setFont(font);
        this.add(labpower);

        // 敏捷
        labspeed = new JLabel();
        labspeed.setBounds(275, 285, 61, 15);
        labspeed.setForeground(Color.WHITE);
        labspeed.setFont(font);
        this.add(labspeed);

        // 定力
        labability = new JLabel("0");
        labability.setBounds(275, 310, 61, 15);
        labability.setForeground(Color.WHITE);
        labability.setFont(font);
        this.add(labability);

        // 可分配点数
        labpointnumber = new JLabel();
        labpointnumber.setBounds(292, 188, 41, 15);
        labpointnumber.setForeground(Color.WHITE);
        labpointnumber.setFont(font);
        this.add(labpointnumber);

        // 人物头像框
         labroleheadFrame = new JLabel();
//         labroleheadFrame.setBounds(36, 30, 87, 112);
//         labroleheadFrame.setIcon(new ImageIcon("img/soaring/头像框w87,h122px.png"));
         this.add(labroleheadFrame);

        // 人物头像
        labrolehead = new JLabel();
        labrolehead.setBounds(67, 41, 75, 100);
        this.add(labrolehead);

        // 灵 宝
        btnmount = new JpanelOnJalbelBtn("inkImg/button/B59.png", 1, UIUtils.COLOR_BTNPUTONG, 1, "灵宝", this);
        btnmount.setBounds(35, 372, 68, 26);
        this.add(btnmount);

        // 确认加点
        btnsure = new JpanelOnJalbelBtn("inkImg/button/49.png", 1, UIUtils.COLOR_BTNTEXT, 0, "确认加点", this);
        btnsure.setBounds(160, 405, 68, 17);
        this.add(btnsure);

        // 翅膀
        wingBtn = new JpanelOnJalbelBtn("inkImg/button/B59.png", 1, UIUtils.COLOR_BTNPUTONG, 9, "翅膀", this);
        wingBtn.setBounds(113, 372, 68, 26);
        this.add(wingBtn);

        // 角色抗性
        btnroleresistance = new JpanelOnJalbelBtn("inkImg/button/B59.png", 1, UIUtils.COLOR_BTNPUTONG, 2, "抗性", this);
        btnroleresistance.setBounds(191, 372, 92, 26);
        this.add(btnroleresistance);

        // 套装
        btnset = new JpanelOnJalbelBtn("inkImg/button/B59.png", 1, UIUtils.COLOR_BTNPUTONG, 7, "作坊", this);
        btnset.setBounds(269, 372, 92, 26);
        this.add(btnset);

        // 技能查看
        btndskills = new JpanelOnJalbelBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, 4, "技能查看", this);
        btndskills.setBounds(35, 405, 100, 26);
        this.add(btndskills);
        // 七十二变
        btnSevenTwo = new JpanelOnJalbelBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, 8, "七十二变", this);
        btnSevenTwo.setBounds(137, 405, 100, 26);
        this.add(btnSevenTwo);

        // 在线摆摊
        btnstall = new JpanelOnJalbelBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, 5, "在线摆摊", this);
        btnstall.setBounds(239, 405, 100, 26);
        this.add(btnstall);
        // 名字按钮
        nameBtn = new CharacterBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, "名字", 1);
        nameBtn.setBounds(173, 32, 34, 17);
        this.add(nameBtn);
        // id按钮
        idBtn = new CharacterBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, "ID", 2);
        idBtn.setBounds(173, 57, 34, 17);
        this.add(idBtn);
        // 称谓按钮
        labappellationBtn = new CharacterBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, "称谓", 3);
        labappellationBtn.setBounds(173, 151, 34, 17);
        this.add(labappellationBtn);

        // 切换属性
        attributeBtn = new CharacterBtn("inkImg/button/34.png", 1, UIUtils.COLOR_BTNTEXT, "切属性", 4);
        attributeBtn.setBounds(165, 188, 51, 17);
        this.add(attributeBtn);

        // 转换
        transformationBtn = new CharacterBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, "转换", 5);
        transformationBtn.setBounds(196, 332, 34, 17);
        this.add(transformationBtn);

    }

    private ImageIcon icon;

    // private ImageIcon icon2;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // 道具栏
        if (icon == null)
            icon = new ImageIcon("inkImg/background/S34.png");
        // if (icon2 == null)
        // icon2 = new ImageIcon("inkImg/background/S35.png");
    if(HuanPiConfig.pifuType==1){
        g.drawImage(icon.getImage(), 0, 0, 362, 455, this);
    }else{
        g.drawImage(this.icon.getImage(), 0, 0, 337, 450, this);
    }
        // g.drawImage(icon2.getImage(), 20, 363, expsize, 3, this);
    }

    /**
     * 0-4 获取根骨灵性力量敏捷可分配点
     */
    public int getdian(int type) {
        try {
            if (type == 0) {
                type = Integer.parseInt(labrootbone.getText());
            } else if (type == 1) {
                type = Integer.parseInt(labintelligence.getText());
            } else if (type == 2) {
                type = Integer.parseInt(labpower.getText());
            } else if (type == 3) {
                type = Integer.parseInt(labspeed.getText());
            } else if (type == 4) {
                type = Integer.parseInt(labability.getText());
            } else if (type == 5) {
                type = Integer.parseInt(labpointnumber.getText());
            }
        } catch (Exception e) {
            // TODO: handle exception
            type = 0;
        }
        return type;
    }

    /**
     * 0-4 点数变化根骨灵性力量敏捷可分配点
     */
    public void adddian(int type, int point) {
        try {
            if (type == 0) {
                type = Integer.parseInt(labrootbone.getText());
                labrootbone.setText(type + point + "");
            } else if (type == 1) {
                type = Integer.parseInt(labintelligence.getText());
                labintelligence.setText(type + point + "");
            } else if (type == 2) {
                type = Integer.parseInt(labpower.getText());
                labpower.setText(type + point + "");
            } else if (type == 3) {
                type = Integer.parseInt(labspeed.getText());
                labspeed.setText(type + point + "");
            } else if (type == 4) {
                type = Integer.parseInt(labability.getText());
                labability.setText(type + point + "");
            }
            type = Integer.parseInt(labpointnumber.getText());
            labpointnumber.setText(type - point + "");
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    /**
     * 飞升前面板与飞升后面板切换
     * 
     * @param lvltrue
     *            <=3没有飞升 >3飞升
     */
    public void changeSoaringPanel(int lvltrue) {
        if (lvltrue <= 3) {// 没有飞升
            // 隐藏飞升后才有的功能
            transformationBtn.setVisible(false);
            dians[8].setVisible(false);
            dians[9].setVisible(false);
            labability.setVisible(false);
            labCP.setVisible(false);
            //皮肤切换 313611232
            if(HuanPiConfig.pifuType==1){
                labEXP.setBounds(80, 309, 150, 15);
                icon = CutButtonImage.getImage("inkImg/background/S34.png", -1, -1);
                btnsure.setBounds(265, 309, 68, 17);
            }else{
                labEXP.setBounds(58, 304, 125, 15);
                icon = CutButtonImage.getImage("img/soaring/人物属性面板新（飞升前）w335,h477px.png", -1, -1);
                btnsure.setBounds(239, 298, 68, 17);
            }
        } else {// 飞升
            // 展示飞升才有的功能
            transformationBtn.setVisible(true);
            dians[8].setVisible(true);
            dians[9].setVisible(true);
            labability.setVisible(true);
            labCP.setVisible(true);
            //皮肤切换 313611232
            if(HuanPiConfig.pifuType==1) {
                labEXP.setBounds(80, 333, 150, 15);
                icon = CutButtonImage.getImage("inkImg/background/S35.png", -1, -1);
                btnsure.setBounds(265, 333, 68, 17);
            }else{
                labEXP.setBounds(58, 325, 125, 15);
                icon = CutButtonImage.getImage("img/soaring/人物属性面板新w335,h477px.png", -1, -1);
                btnsure.setBounds(239, 325, 68, 17);
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        FormsManagement.HideForm(0);
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    public Teststatejframe getTeststatejframe() {
        return teststatejframe;
    }

    public void setTeststatejframe(Teststatejframe teststatejframe) {
        this.teststatejframe = teststatejframe;
    }

    public JLabel getLabel() {
        return label;
    }

    public void setLabel(JLabel label) {
        this.label = label;
    }

    public JLabel getLabrolename() {
        return labrolename;
    }

    public void setLabrolename(JLabel labrolename) {
        this.labrolename = labrolename;
    }

    public JLabel getLabappellation() {
        return labappellation;
    }

    public void setLabappellation(JLabel labappellation) {
        this.labappellation = labappellation;
    }

    public JLabel getLabrace() {
        return labrace;
    }

    public void setLabrace(JLabel labrace) {
        this.labrace = labrace;
    }

    public JLabel getLabgangs() {
        return labgangs;
    }

    public void setLabgangs(JLabel labgangs) {
        this.labgangs = labgangs;
    }

    public JLabel getLabprestige() {
        return labprestige;
    }

    public void setLabprestige(JLabel labprestige) {
        this.labprestige = labprestige;
    }

    public JLabel getLabrecord() {
        return labrecord;
    }

    public void setLabrecord(JLabel labrecord) {
        this.labrecord = labrecord;
    }

    public JLabel getLabrolelevel() {
        return labrolelevel;
    }

    public void setLabrolelevel(JLabel labrolelevel) {
        this.labrolelevel = labrolelevel;
    }

    public JLabel getLabHP() {
        return labHP;
    }

    public void setLabHP(JLabel labHP) {
        this.labHP = labHP;
    }

    public JLabel getLabMP() {
        return labMP;
    }

    public void setLabMP(JLabel labMP) {
        this.labMP = labMP;
    }

    public JLabel getLabAP() {
        return labAP;
    }

    public void setLabAP(JLabel labAP) {
        this.labAP = labAP;
    }

    public JLabel getLabSP() {
        return labSP;
    }

    public void setLabSP(JLabel labSP) {
        this.labSP = labSP;
    }

    public JLabel getLabEXP() {
        return labEXP;
    }

    public void setLabEXP(JLabel labEXP) {
        this.labEXP = labEXP;
    }

    public JLabel getLabrootbone() {
        return labrootbone;
    }

    public void setLabrootbone(JLabel labrootbone) {
        this.labrootbone = labrootbone;
    }

    public JLabel getLabintelligence() {
        return labintelligence;
    }

    public void setLabintelligence(JLabel labintelligence) {
        this.labintelligence = labintelligence;
    }

    public JLabel getLabpower() {
        return labpower;
    }

    public void setLabpower(JLabel labpower) {
        this.labpower = labpower;
    }

    public JLabel getLabspeed() {
        return labspeed;
    }

    public void setLabspeed(JLabel labspeed) {
        this.labspeed = labspeed;
    }

    public JLabel getLabpointnumber() {
        return labpointnumber;
    }

    public void setLabpointnumber(JLabel labpointnumber) {
        this.labpointnumber = labpointnumber;
    }

    public int getExpsize() {
        return expsize;
    }

    public void setExpsize(int expsize) {
        this.expsize = expsize;
    }

    public JLabel getLabrisegrade() {
        return labrisegrade;
    }

    public void setLabrisegrade(JLabel labrisegrade) {
        this.labrisegrade = labrisegrade;
    }

    public JLabel getLabrolehead() {
        return labrolehead;
    }

    public void setLabrolehead(JLabel labrolehead) {
        this.labrolehead = labrolehead;
    }

    public JLabel getLabappeleid() {
        return labappeleid;
    }

    public void setLabappeleid(JLabel labappeleid) {
        this.labappeleid = labappeleid;
    }

    public JLabel getLabCP() {
        return labCP;
    }

    public void setLabCP(JLabel labCP) {
        this.labCP = labCP;
    }

    public JLabel getLabability() {
        return labability;
    }

    public void setLabability(JLabel labability) {
        this.labability = labability;
    }

    public JpanelOnJalbelBtn getBtnmount() {
        return btnmount;
    }

    public void setBtnmount(JpanelOnJalbelBtn btnmount) {
        this.btnmount = btnmount;
    }

    public JpanelOnJalbelBtn getBtnsure() {
        return btnsure;
    }

    public void setBtnsure(JpanelOnJalbelBtn btnsure) {
        this.btnsure = btnsure;
    }

    public JpanelOnJalbelBtn getBtnroleresistance() {
        return btnroleresistance;
    }

    public void setBtnroleresistance(JpanelOnJalbelBtn btnroleresistance) {
        this.btnroleresistance = btnroleresistance;
    }

    public JpanelOnJalbelBtn getBtndskills() {
        return btndskills;
    }

    public void setBtndskills(JpanelOnJalbelBtn btndskills) {
        this.btndskills = btndskills;
    }

    public JpanelOnJalbelBtn getBtnstall() {
        return btnstall;
    }

    public void setBtnstall(JpanelOnJalbelBtn btnstall) {
        this.btnstall = btnstall;
    }

    public JpanelOnJalbelBtn getBtnset() {
        return btnset;
    }

    public void setBtnset(JpanelOnJalbelBtn btnset) {
        this.btnset = btnset;
    }

    public CharacterBtn getNameBtn() {
        return nameBtn;
    }

    public void setNameBtn(CharacterBtn nameBtn) {
        this.nameBtn = nameBtn;
    }

    public CharacterBtn getIdBtn() {
        return idBtn;
    }

    public void setIdBtn(CharacterBtn idBtn) {
        this.idBtn = idBtn;
    }

    public CharacterBtn getLabappellationBtn() {
        return labappellationBtn;
    }

    public void setLabappellationBtn(CharacterBtn labappellationBtn) {
        this.labappellationBtn = labappellationBtn;
    }

    public CharacterBtn getAttributeBtn() {
        return attributeBtn;
    }

    public void setAttributeBtn(CharacterBtn attributeBtn) {
        this.attributeBtn = attributeBtn;
    }

    public CharacterBtn getTransformationBtn() {
        return transformationBtn;
    }

    public void setTransformationBtn(CharacterBtn transformationBtn) {
        this.transformationBtn = transformationBtn;
    }

    public JpanelOnJalbelBtn getBtnSevenTwo() {
        return btnSevenTwo;
    }

    public void setBtnSevenTwo(JpanelOnJalbelBtn btnSevenTwo) {
        this.btnSevenTwo = btnSevenTwo;
    }

    public CharacterBtn[] getDians() {
        return dians;
    }

    public void setDians(CharacterBtn[] dians) {
        this.dians = dians;
    }

    public SpecificBtn getBtnXxzb() {
        return btnXxzb;
    }

    public void setBtnXxzb(SpecificBtn btnXxzb) {
        this.btnXxzb = btnXxzb;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    // public ImageIcon getIcon2() {
    // return icon2;
    // }
    //
    // public void setIcon2(ImageIcon icon2) {
    // this.icon2 = icon2;
    // }

    public JLabel getLabroleheadFrame() {
        return labroleheadFrame;
    }

    public void setLabroleheadFrame(JLabel labroleheadFrame) {
        this.labroleheadFrame = labroleheadFrame;
    }

    public long getSerialversionuid() {
        return serialVersionUID;
    }

    public JpanelOnJalbelBtn getWingBtn() {
        return wingBtn;
    }

    public void setWingBtn(JpanelOnJalbelBtn wingBtn) {
        this.wingBtn = wingBtn;
    }

    public FormsOnOffBtn getOffBtn() {
        return offBtn;
    }

    public void setOffBtn(FormsOnOffBtn offBtn) {
        this.offBtn = offBtn;
    }
}
