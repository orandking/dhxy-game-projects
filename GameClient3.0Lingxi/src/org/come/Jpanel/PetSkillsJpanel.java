package org.come.Jpanel;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;

import com.tool.btn.GoodAndPetLockBtn;
import io.github.xhinliang.lunarcalendar.LunarCalendar;
import org.come.Frame.PetSkillsJframe;
import org.come.bean.Skill;
import org.come.entity.RoleSummoning;
import org.come.huluwa.HuaLianJframe;
import org.come.mouslisten.ShowPetSkillsMouslisten;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

import com.tool.btn.DeleteSkillBtn;
import com.tool.btn.FormsOnOffBtn;
import com.tool.tcpimg.RichLabel;
import com.tool.tcpimg.UIUtils;
import come.tool.FightingData.FBUtil;

public class PetSkillsJpanel extends JPanel {

    private JLabel labshowskills;

    private RichLabel box;

    private JLabel[] labPetskills = new JLabel[9];// 召唤兽的七个技能框
//    private JLabel[] tsskills = new JLabel[6];// 天生技能图片
    private JLabel[] qlPetskills = new JLabel[6]; //启灵技能 313611232
    private ShowPetSkillsMouslisten[] showPetSkills = new ShowPetSkillsMouslisten[9];
//    private ShowPetSkillsMouslisten[] showtsSkills = new ShowPetSkillsMouslisten[9];//天生技能图片
    private ShowPetSkillsMouslisten[] showQlPetSkills = new ShowPetSkillsMouslisten[6];
    private DeleteSkillBtn supportListBtn,// 支援列表
            deleteSkillBtn,// 删除技能
            deleteQlSkillBtn;//删除启灵
    private JList<String> listNaturalskill,// 天生技能列表
            listpetskill;// 后面学习的技能列表

    private DefaultListModel<String> modelNaturalskill,// 天生技能列表对象
            modelpetskill;// 后面学习的技能列表对象

    private JScrollPane jScrollPane1,// 天生技能列表滚动条
            jScrollPane2;// 后面学习的技能列表滚动条

    private String petskillID = "";// 选中的召唤兽技能id
    private int petskillNO;// 选中的召唤兽技能位置

    //宝宝技能锁
    private GoodAndPetLockBtn btnlock, // 召唤兽技能加锁按钮
            btnunlock;// 召唤兽技能解锁按钮
    private JLabel[] labPetskillslock = new JLabel[9];// 宝宝技能锁图标

    public PetSkillsJpanel() throws Exception {
        box = new RichLabel();
        box.setBounds(356,150,214,286);
//        this.setPreferredSize(new Dimension(492, 440));
        this.setPreferredSize(new Dimension(575, 473));// 天生技能图片
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);

        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 18);
//        offBtn.setBounds(492 - 25, 0, 25, 25);
        offBtn.setBounds(535, 13, 25, 25);
        this.add(offBtn);

        // 天生技能列表对象
        modelNaturalskill = new DefaultListModel<String>();
        // 天生技能列表
        listNaturalskill = new JList<String>() {
            {
                setOpaque(false);
            } // instance initializer
        };
        listNaturalskill.setSelectionBackground(new Color(33, 42, 52));
        listNaturalskill.setSelectionForeground(Color.YELLOW);
        listNaturalskill.setForeground(Color.YELLOW);
        listNaturalskill.setFont(new Font("微软雅黑", 1, 14));
        listNaturalskill.setBackground(UIUtils.Color_BACK); // 设置列表框为透明背景
        listNaturalskill.setModel(modelNaturalskill);

        listNaturalskill.addMouseListener(new MouseListener() {
            @Override
            public void mouseReleased(MouseEvent e) {
                // TODO Auto-generated method stub

            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {
                // TODO Auto-generated method stub

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                // TODO Auto-generated method stub

            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (listNaturalskill.getSelectedValue() != null) {
                    String skillname = listNaturalskill.getSelectedValue();
                    // 获得该召唤兽技能
                    Skill skill = UserMessUntil.getskill1(skillname);
                    // 先判断这个表格是否有召唤兽技能信息
                    if (skill != null) {// 有召唤兽技能
                        PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().skillmsg(skill,0);
                        //点击技能显示心猿成圣之路
                        if("200193".equals(UserMessUntil.getChosePetMes().getSummoningid())&&skill.getSkillid().equals("25000")){
                            FormsManagement.showForm(607);
                        }
                    } else {
                        PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getBox().setText(null);
                    }

                }
            }
        });
        // 天生技能列表滚动条
        jScrollPane1 = new JScrollPane(listNaturalskill);
        jScrollPane1.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane1.getVerticalScrollBar().setUI(new SrcollPanelUI());
        jScrollPane1.getViewport().setOpaque(false);
        jScrollPane1.setOpaque(false);
        jScrollPane1.setBounds(317, 53, 149, 89);
        jScrollPane1.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane1.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
//        this.add(jScrollPane1);
        // 后面学习的技能列表滚动条
        jScrollPane2 = new JScrollPane(box);
//        jScrollPane2 = new JScrollPane();
        jScrollPane2.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane2.getVerticalScrollBar().setUI(new SrcollPanelUI());
        jScrollPane2.getVerticalScrollBar().setUnitIncrement(30);
        jScrollPane2.getViewport().setOpaque(false);
        jScrollPane2.setOpaque(false);
        jScrollPane2.setBounds(325, 135, 220, 290);
        jScrollPane2.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane2.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        this.add(jScrollPane2);

        int x=5,y=100;
        // 支援列表
        supportListBtn = new DeleteSkillBtn("inkImg/button/49.png", 1, "支援列表");
        supportListBtn.setBounds(66+x, 295+y, 68, 17);
        this.add(supportListBtn);

        // 删除技能
        deleteSkillBtn = new DeleteSkillBtn("inkImg/button/49.png", 1, "删除技能");
        deleteSkillBtn.setBounds(225+x, 295+y, 68, 17);
        this.add(deleteSkillBtn);

        this.deleteQlSkillBtn = new DeleteSkillBtn("inkImg/button/49.png", 1, "删除启灵");
        this.deleteQlSkillBtn.setBounds(370, 330, 68, 17);
//        add(this.deleteQlSkillBtn);

        //宝宝技能锁
        // 召唤兽加锁按钮
        btnlock = new GoodAndPetLockBtn("inkImg/button/56.png", 1, 5);
        btnlock.setBounds(60, 112, 19, 20);
        this.add(btnlock);
        // 召唤兽解锁按钮
        btnunlock = new GoodAndPetLockBtn("inkImg/button/57.png", 1, 6);
        btnunlock.setBounds(80, 112, 19, 20);
        this.add(btnunlock);
        for(int i=0;i<9;i++){
            labPetskillslock[i]=new JLabel();
            labPetskillslock[i].setIcon(new ImageIcon("img/xy2uiimg/goodorpet_lock.png"));
            labPetskillslock[i].setVisible(false);
        }
        labPetskillslock[0].setBounds(154+x, 41+y, 10, 12);
        labPetskillslock[1].setBounds(87+x, 87+y, 10, 12);
        labPetskillslock[2].setBounds(65+x, 154+y, 10, 12);
        labPetskillslock[3].setBounds(87+x, 220+y, 10, 12);
        labPetskillslock[4].setBounds(155+x, 262+y, 10, 12);
        labPetskillslock[5].setBounds(222+x, 220+y, 10, 12);
        labPetskillslock[6].setBounds(248+x, 154+y, 10, 12);
        labPetskillslock[7].setBounds(221+x, 87+y, 10, 12);
        labPetskillslock[8].setBounds(155+x, 154+y,  10, 12);
        for(int i=0;i<9;i++) {
            this.add(labPetskillslock[i]);
        }


        // 第一行第一个技能框
        labPetskills[0] = new JLabel();
        labPetskills[0].setBounds(154+x, 41+y, 50, 50);
        showPetSkills[0] = new ShowPetSkillsMouslisten(0);
        labPetskills[0].addMouseListener(showPetSkills[0]);
        this.add(labPetskills[0]);
        // 第二行第一个技能框
        labPetskills[1] = new JLabel();
        labPetskills[1].setBounds(87+x, 87+y, 50, 50);
        showPetSkills[1] = new ShowPetSkillsMouslisten(1);
        labPetskills[1].addMouseListener(showPetSkills[1]);
        this.add(labPetskills[1]);
        // 第二行第二个技能框
        labPetskills[7] = new JLabel();
        labPetskills[7].setBounds(221+x, 87+y, 50, 50);
        showPetSkills[7] = new ShowPetSkillsMouslisten(7);
        labPetskills[7].addMouseListener(showPetSkills[7]);
        this.add(labPetskills[7]);
        // 第四行第一个技能框
        labPetskills[3] = new JLabel();
        labPetskills[3].setBounds(87+x, 220+y, 50, 50);
        showPetSkills[3] = new ShowPetSkillsMouslisten(3);
        labPetskills[3].addMouseListener(showPetSkills[3]);
        this.add(labPetskills[3]);
        // 第四行第二个技能框
        labPetskills[5] = new JLabel();
        labPetskills[5].setBounds(222+x, 220+y, 50, 50);
        showPetSkills[5] = new ShowPetSkillsMouslisten(5);
        labPetskills[5].addMouseListener(showPetSkills[5]);
        this.add(labPetskills[5]);
        // 第五行第一个技能框
        labPetskills[4] = new JLabel();
        labPetskills[4].setBounds(155+x, 262+y, 50, 50);
        showPetSkills[4] = new ShowPetSkillsMouslisten(4);
        labPetskills[4].addMouseListener(showPetSkills[4]);
        this.add(labPetskills[4]);
        // 第三行第一个技能框
        labPetskills[2] = new JLabel();
        labPetskills[2].setBounds(65+x, 154+y, 50, 50);
        showPetSkills[2] = new ShowPetSkillsMouslisten(2);
        labPetskills[2].addMouseListener(showPetSkills[2]);
        this.add(labPetskills[2]);
        // 第三行第二个技能框
        labPetskills[8] = new JLabel();
        labPetskills[8].setBounds(155+x, 154+y, 50, 50);
        showPetSkills[8] = new ShowPetSkillsMouslisten(8);
        labPetskills[8].addMouseListener(showPetSkills[8]);
        this.add(labPetskills[8]);
        // 第三行第三个技能框
        labPetskills[6] = new JLabel();
        labPetskills[6].setBounds(248+x, 154+y, 50, 50);
        showPetSkills[6] = new ShowPetSkillsMouslisten(6);
        labPetskills[6].addMouseListener(showPetSkills[6]);
        this.add(labPetskills[6]);

        //启灵313611232
        this.qlPetskills[0] = new JLabel();
        this.qlPetskills[0].setBounds(59, 359, 50, 50);
        this.showQlPetSkills[0] = new ShowPetSkillsMouslisten(0);
        this.qlPetskills[0].addMouseListener(showQlPetSkills[0]);
//        add(this.qlPetskills[0]);
        this.qlPetskills[1] = new JLabel();
        this.qlPetskills[1].setBounds(127, 359, 50, 50);
        this.showQlPetSkills[1] = new ShowPetSkillsMouslisten(1);
        this.qlPetskills[1].addMouseListener(showQlPetSkills[1]);
//        add(this.qlPetskills[1]);
        this.qlPetskills[2] = new JLabel();
        this.qlPetskills[2].setBounds(195, 359, 50, 50);
        this.showQlPetSkills[2] = new ShowPetSkillsMouslisten(2);
        this.qlPetskills[2].addMouseListener(showQlPetSkills[2]);
//        add(this.qlPetskills[2]);
        this.qlPetskills[3] = new JLabel();
        this.qlPetskills[3].setBounds(264, 359, 50, 50);
        this.showQlPetSkills[3] = new ShowPetSkillsMouslisten(3);
        this.qlPetskills[3].addMouseListener(showQlPetSkills[3]);
//        add(this.qlPetskills[3]);
        this.qlPetskills[4] = new JLabel();
        this.qlPetskills[4].setBounds(332, 359, 50, 50);
        this.showQlPetSkills[4] = new ShowPetSkillsMouslisten(4);
        this.qlPetskills[4].addMouseListener(showQlPetSkills[4]);
//        add(this.qlPetskills[4]);
        this.qlPetskills[5] = new JLabel();
        this.qlPetskills[5].setBounds(400, 359, 50, 50);
        this.showQlPetSkills[5] = new ShowPetSkillsMouslisten(5);
        this.qlPetskills[5].addMouseListener(showQlPetSkills[5]);
//        add(this.qlPetskills[5]);

//        int tx=0,ty=5;
        //天生技能图片
//        this.tsskills[0] = new JLabel();
//        this.tsskills[0].setBounds(59+tx, 47+ty, 50, 50);
//        this.showtsSkills[0] = new ShowPetSkillsMouslisten(-1);
//        this.tsskills[0].addMouseListener(showtsSkills[0]);
//        add(this.tsskills[0]);
//        this.tsskills[1] = new JLabel();
//        this.tsskills[1].setBounds(127+tx, 47+ty, 50, 50);
//        this.showtsSkills[1] = new ShowPetSkillsMouslisten(-1);
//        this.tsskills[1].addMouseListener(showtsSkills[1]);
//        add(this.tsskills[1]);
//        this.tsskills[2] = new JLabel();
//        this.tsskills[2].setBounds(195+tx, 47+ty, 50, 50);
//        this.showtsSkills[2] = new ShowPetSkillsMouslisten(-1);
//        this.tsskills[2].addMouseListener(showtsSkills[2]);
//        add(this.tsskills[2]);
//        this.tsskills[3] = new JLabel();
//        this.tsskills[3].setBounds(264+tx, 47+ty, 50, 50);
//        this.showtsSkills[3] = new ShowPetSkillsMouslisten(-1);
//        this.tsskills[3].addMouseListener(showtsSkills[3]);
//        add(this.tsskills[3]);
//        this.tsskills[4] = new JLabel();
//        this.tsskills[4].setBounds(332+tx, 47+ty, 50, 50);
//        this.showtsSkills[4] = new ShowPetSkillsMouslisten(-1);
//        this.tsskills[4].addMouseListener(showtsSkills[4]);
//        add(this.tsskills[4]);
//        this.tsskills[5] = new JLabel();
//        this.tsskills[5].setBounds(400+tx, 47+ty, 50, 50);
//        this.showtsSkills[5] = new ShowPetSkillsMouslisten(-1);
//        this.tsskills[5].addMouseListener(showtsSkills[5]);
//        add(this.tsskills[5]);

    }

    private JLabel[] naturalSkills;//增加天生技能 葫芦娃
    /**天生技能展示*/
    public void addNaturalSkills(RoleSummoning pet) {
        deleteNaturalSkills();
        if (pet != null&&pet.getSkill()!=null) {
            String[] skills = pet.getSkill().split("\\|");
            int length = skills != null ? skills.length : 0;
            // 是否是葫芦娃  葫芦娃增加一个技能按钮
            boolean is = Arrays.asList("754", "755", "756", "757", "758", "759", "760").contains(pet.getSummoningid());
            if (is) {
                length++;
            }
            if (length>0) {
                naturalSkills = new JLabel[length];
                int x = 280 - 52 * naturalSkills.length / 2, y = 52;
                for (int i = 0; i < length; i++) {
                    naturalSkills[i] = new JLabel();
                    naturalSkills[i].setBounds(x,y,50,50);
                    // 新天生技能图片
                    ImageIcon img1;
                    RoleSummoning temPet = null;
                    Skill skill = null;
                    if (i >= skills.length) {
                        temPet = pet;
                        img1 = new ImageIcon("img/878D5747.png");
                    } else {
                        img1 = new ImageIcon("inkImg/petskill/" +skills[i] + ".png");
                        skill = UserMessUntil.getSkillBean().getSkillMap().get(skills[i]);
                    }
                    img1.setImage(img1.getImage().getScaledInstance(50, 50, 10));
                    naturalSkills[i].setIcon(img1);
                    naturalSkills[i].addMouseListener(getNaturalMouseListener(skill, temPet));
                    this.add(naturalSkills[i]);
                    x += 60;
                }
            }
        }
    }
    public MouseListener getNaturalMouseListener(Skill skill,RoleSummoning pet) {
        return new MouseListener() {
            @Override
            public void mouseReleased(MouseEvent e) {
                // TODO Auto-generated method stub

            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {
                // TODO Auto-generated method stub
                MessagrFlagUntil.setMouse( MessagrFlagUntil.MOUSE12 );
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                // TODO Auto-generated method stub
                MessagrFlagUntil.setMouse( MessagrFlagUntil.MOUSE1 );
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (pet != null) {
                    HuaLianJframe.getHuaLianJframe().getHuaLianJpanel().updatePet(pet);
                    FormsManagement.showForm(701);
                } else if (skill != null) {// 有召唤兽技能
                    PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().skillmsg(skill,0);
                    //点击技能显示心猿成圣之路
                    if("200193".equals(UserMessUntil.getChosePetMes().getSummoningid())&&skill.getSkillid().equals("25000")){
                        FormsManagement.showForm(607);
                    }
                } else {
                    PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getBox().setText( null );
                }
            }
        };
    }

    public void deleteNaturalSkills() {// 新天生技能
        if (naturalSkills != null) {
            for (JLabel naturalSkill : naturalSkills) {
                this.remove(naturalSkill);
            }
        }
        naturalSkills = null;
    }
    public JLabel[] getNaturalSkills() {
        return naturalSkills;
    }

    public void setNaturalSkills(JLabel[] naturalSkills) {
        this.naturalSkills = naturalSkills;
    }
//    private ImageIcon icon = new ImageIcon("inkImg/background/S65.png");
    private ImageIcon icon = new ImageIcon("inkImg/background/ss539.png");
    private ImageIcon icon1 = new ImageIcon("inkImg/background/petsk.png");// 天生技能图片
    private ImageIcon icon2 = new ImageIcon("inkImg/background/petsk1.png");// 天生技能图片
    private ImageIcon icon3 = new ImageIcon("inkImg/button/ss558.png");// 天生技能图片

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
//        g.drawImage(icon.getImage(), -2, 2, 492, 440, this);
        g.drawImage(icon.getImage(), 0, 0, 575, 451, this);// 天生技能图片
        g.drawImage(icon2.getImage(), 55, 134, 262, 290, this);// 天生技能图片
//        for(int i=0;i<tsskills.length;i++){
//            if(tsskills[i].getIcon()!=null){
//                g.drawImage(icon3.getImage(), tsskills[i].getX()-2, tsskills[i].getY()-2, 55, 55, this);// 天生技能图片
//            }
//        }
        if (UserMessUntil.getChosePetMes().getSkill() != null && !UserMessUntil.getChosePetMes().getSkill().equals("")) {
            for (JLabel naturalSkill : naturalSkills) {
                g.drawImage(icon3.getImage(), naturalSkill.getX() - 3, naturalSkill.getY() - 2, this);
            }
        }
        //宝宝技能锁
        if(showPetSkills!=null && showPetSkills.length>0){
            for(int i=0;i<showPetSkills.length;i++) {
                if(UserMessUntil.getChosePetMes().getPetSkilllock()!=null) {
                    String[] list = UserMessUntil.getChosePetMes().getPetSkilllock().split("\\|");
                    for(String sd:list) {
                        if(showPetSkills[i].getSkill()!=null && sd.equals(showPetSkills[i].getSkill().getSkillid())) {
                            labPetskillslock[i].setVisible(true);
                            labPetskillslock[i].setBounds(labPetskills[i].getX(),labPetskills[i].getY(),10,12);
                        }
                    }
                }
            }
        }

//        final Graphics g2 = g.create(325, 140, 214, 286);
//        this.box.paint(g2);
//        g2.dispose();


    }
    long skillgain=0;
    long skillhurt=0;
    /**
     * 显示技能描述
     */
    public void skillmsg(Skill skill,int skillwl) {
        box.setText(null);
        if (skill != null) {
            if (skillwl > 0) {
                this.box.addText("  该技能处于#G悟灵状态#r");
                this.box.addText("     等级：" + skillwl + "/10级 #r");
            } else if (Integer.parseInt(skill.getSkillid()) == 1833 || Integer.parseInt(skill.getSkillid()) == 1871 ||
                    Integer.parseInt(skill.getSkillid()) == 1612 || Integer.parseInt(skill.getSkillid()) == 1872 ||
                    Integer.parseInt(skill.getSkillid()) == 1831 || Integer.parseInt(skill.getSkillid()) == 1611 ||
                    Integer.parseInt(skill.getSkillid()) == 1834 || Integer.parseInt(skill.getSkillid()) == 1838 ||
                    Integer.parseInt(skill.getSkillid()) == 1880 || Integer.parseInt(skill.getSkillid()) == 1835 ||
                    Integer.parseInt(skill.getSkillid()) == 1836 || Integer.parseInt(skill.getSkillid()) == 1600 ||
                    Integer.parseInt(skill.getSkillid()) == 1601 || Integer.parseInt(skill.getSkillid()) == 1602 ||
                    Integer.parseInt(skill.getSkillid()) == 1603 || Integer.parseInt(skill.getSkillid()) == 1604 ||
                    Integer.parseInt(skill.getSkillid()) == 1604 || Integer.parseInt(skill.getSkillid()) == 1604 ||
                    Integer.parseInt(skill.getSkillid()) == 1836 || Integer.parseInt(skill.getSkillid()) == 1850 ||
                    Integer.parseInt(skill.getSkillid()) == 1852 || Integer.parseInt(skill.getSkillid()) == 1854 ||
                    Integer.parseInt(skill.getSkillid()) == 1839) {
                this.box.addText("     此技能可以#G悟灵#r");
                this.box.addText(" #r");
            } else {
                this.box.addText("#c5F9F9F     此技能无法悟灵#r");
                this.box.addText(" #r");
            }
            if (Integer.parseInt(skill.getSkillid()) < 1100) {
                String setText = setText(skill, 1, 200);
                if (setText != null) {
                    box.addText(setText);
                }
            } else {
                String msg = skill.getRemark();
                double sv = Double.parseDouble(skill.getGrow());
                long qm = UserMessUntil.getChosePetMes().getFriendliness().longValue();
                double value = Double.parseDouble(skill.getValue());
                if (skill.getSkillid().equals("1237")) {
                    msg = msg.replace("{0}", String.format("%.2f", new Object[]{Double.valueOf(value + CustomFunction.XS(qm, sv))}));
                    msg = msg.replace("{1}", String.format("%.2f", new Object[]{Double.valueOf(25.0D + CustomFunction.XS(qm, sv))}));
                } else if (skill.getSkillid().equals("1238")) {
                    msg = msg.replace("{0}", String.format("%.2f", new Object[]{Double.valueOf(value + CustomFunction.XS(qm, sv))}));
                    msg = msg.replace("{1}", String.format("%.2f", new Object[]{Double.valueOf(value + CustomFunction.XS(qm, sv))}));
                } else if (skill.getSkillid().equals("1240")) {//一御当千
                    RoleSummoning chosePetMes = UserMessUntil.getChosePetMes();
                    long l = 30 + (qm / 1000000 < 0 ? 1 : qm / 1000000);
                    int lvl = AnalysisString.petLvlint(chosePetMes.getGrade());
                    long l1 = 50+(qm / 666666 < 0 ? 1 : qm / 666666);
                    long one = lvl * 100 + qm / 100 < 0 ? 1 : qm / 100 + chosePetMes.getZBone() * 100;
                    msg = msg.replace("{0}", String.format("%.2f", new Object[]{Double.valueOf(one)}));
                    msg = msg.replace("{1}", String.format("%.2f", new Object[]{Double.valueOf(l)}));
                    msg = msg.replace("{2}", String.format("%.2f", new Object[]{Double.valueOf(l1)}));
                } else if (skill.getSkillid().equals("1244")) {//翩翩起舞
                    double fz = 50 + (qm / 6666.0/100.0 < 0 ? 0.0 : qm / 6666.0/100.0);
                    double ys = 70.0+(qm / 6666.0/100.0 < 0 ? 0.0 : qm / 6666.0/100.0);
                    msg = msg.replace("{0}", String.format("%.2f", new Object[]{Double.valueOf(fz)}));
                    msg = msg.replace("{1}", String.format("%.2f", new Object[]{ys}));
                    msg = msg.replace("{2}", String.format("%.2f", new Object[]{Double.valueOf(fz)}));
                } else if (skill.getSkillid().equals("1241")) {
                    msg = msg.replace("{0}", String.format("%.2f", new Object[]{Double.valueOf(value + CustomFunction.XS(qm, sv))}));
                } else if (skill.getSkillid().equals("1216")) {
                    msg = msg.replace("{0}", String.format("%.2f", new Object[]{Double.valueOf(value + CustomFunction.XS(qm, sv))}));
                    msg = msg.replace("{1}", String.format("%.2f", new Object[]{Double.valueOf(value + CustomFunction.XS(qm, sv))}));
                }else if (skill.getSkillid().equals("1206")) {//狐小妖被动
                    huxiaoyao(qm);
                    msg = msg.replace("{0}", String.format("%.2f", new Object[]{Double.valueOf(skillgain)}));
                    msg = msg.replace("{1}", String.format("%.2f", new Object[]{Double.valueOf(skillhurt)}));
                }


                String[] v = StringReplace(msg).split("\\|");
                for (int i = 0; i < v.length; i++) {
                    String[] v1 = v[i].split("=");
                    // 为培养技能，替换培养值
                    if (skill.getSkilltype().equals("4") && v1[1].equals("0/999"))
                        v1[1] = UserMessUntil.getChosePetMes().getTrainNum() + "/999";
                    // 判断下一个是否是公式
                    String vg = gongshi(v, i);
                    if (vg != null) {
                        i++;
                        box.addText("#c" + v1[0] + " " + v1[1] + "#c" + v[i].split("=")[0] + vg + "#r");
                    } else {
                        box.addText("#c" + v1[0] + " " + v1[1] + "#r");
                    }
                }
                Dimension d = box.computeSize(130);
                box.setSize(d);
                box.setPreferredSize(d);
            }
            //天生技能图片
            Dimension d = box.computeSize(200);
            box.setSize(d);
            box.setPreferredSize(d);
        }
    }

    /** 当召唤兽技能是人物技能时 */
    public String setText(Skill skill, double sld, int lvl) {

        String msg = skill.getRemark();
        int id = Integer.parseInt(skill.getSkillid());
        if (id < 1001 || id > 1100) {
            return null;
        }
        int level = Integer.parseInt(skill.getSkilllevel());// 技能等级
        double sv = Double.parseDouble(skill.getGrow());// 技能成长
        double mv = Double.parseDouble(skill.getDielectric());// 耗蓝介质
        double value = Double.parseDouble(skill.getValue());// 介值
        String type = id <= 1005 ? "混乱" : id <= 1010 ? "封印" : id <= 1015 ? "昏睡" : id <= 1020 ? "中毒" : id <= 1025 ? "震慑"
                : id <= 1030 ? "力量" : id <= 1035 ? "抗性" : id <= 1040 ? "加速" : id <= 1045 ? "风" : id <= 1050 ? "雷"
                        : id <= 1055 ? "水" : id <= 1060 ? "火" : id <= 1065 ? "鬼火" : id <= 1070 ? "三尸虫"
                                : id <= 1075 ? "遗忘" : id <= 1080 ? "smmh" : id <= 1085 ? "霹雳" : id <= 1090 ? "沧波"
                                        : id <= 1095 ? "甘霖" : "扶摇";

        msg = msg.replace("|个数|", FBUtil.geshu(level, (int) sld, type) + "");
        if (id <= 1015 || (id >= 1071 && id <= 1075)) {
            BigDecimal skillhitrate = new BigDecimal(value + sv
                    * new BigDecimal(Math.pow(sld, 0.3)).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
            msg = msg.replace("|几率|", skillhitrate.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
            msg = msg.replace("|回合|", "7");
        } else if (id <= 1020) {
            // 命中概率
            BigDecimal skillhitrate = new BigDecimal(((double) ((int) ((value + sld * sv / 1000) * 1000)) / 15) * 17);
            msg = msg.replace("|伤害|", level > 3 ? "15" : level > 1 ? "12.5" : "10");
            msg = msg.replace("|几率|", skillhitrate.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
            msg = msg.replace("|回合|", "3");
        } else if (id <= 1040 || (id >= 1076 && id <= 1080)) {
            BigDecimal skillhitrate = new BigDecimal((double) ((int) ((value + sld * sv / 1000) * 1000)) / 10);
            msg = msg.replace("|回合|", "7");
            msg = msg.replace("|伤害|", skillhitrate.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
        } else if (id <= 1065 || id >= 1081) {
            BigDecimal skillhitrate = new BigDecimal((value + sv * (1 + 5 * sld / 5000 * (10 - sld / 5000) / 2)) * lvl);
            msg = msg.replace("|伤害|", skillhitrate.intValue() + "");
        } else if (id <= 1070) {
            msg = msg.replace("|伤害|", (int) ((value * lvl + sld * sv / 1000) * 1000) + "");
            msg = msg.replace("|几率|", (int) (value * 100 + (int) (sld / 250)) + "");
        }
        msg = msg.replace("|蓝|", (int) (mv * ((sld / 25000) + 1)) + "");
        return msg;
    }

    /**
     * 公式判断
     */
    public String gongshi(String[] v, int i) {
        // 判断是否有下一个
        if (v.length > i + 1) {
            String[] vs = v[i + 1].split("=");
            if (vs.length > 1) {
                if (vs[1].equals("{公式一}") || vs[1].equals("{公式二}") || vs[1].equals("{公式三}") || vs[1].equals("{公式四}")
                        || vs[1].equals("{公式五}")) {
                    return 1 + "";
                }
            }
        }
        return null;
    }

    /**
     * 字符串替换
     */
    public static String StringReplace(String vs) {
        Pattern p = Pattern.compile(">(.*?)<");
        Matcher m = p.matcher(vs);
        Pattern pend = Pattern.compile("'#(.*?)'");
        Matcher mend = pend.matcher(vs);
        StringBuffer sb1 = new StringBuffer();
        while (mend.find()) {
            String s = mend.group();
            if (!sb1.toString().equals("")) {
                sb1.append("|" + s.split("'#")[1].split("'")[0]);
            } else {
                sb1.append(s.split("'#")[1].split("'")[0]);
            }
        }
        StringBuffer sb = new StringBuffer();
        while (m.find()) {
            String s = m.group();
            if (!s.equals("><")) {
                if (!sb.toString().equals("")) {
                    sb.append("|" + s.split(">")[1].split("<")[0]);

                } else {
                    sb.append(s.split(">")[1].split("<")[0]);
                }
            }

        }

        StringBuffer buffer = new StringBuffer();
        String[] v = sb1.toString().split("\\|");
        String[] v1 = sb.toString().split("\\|");
        for (int i = 0; i < v.length && i < v1.length; i++) {
            if (!buffer.toString().equals("")) {
                buffer.append("|" + v[i] + "=" + v1[i]);
            } else {
                buffer.append(v[i] + "=" + v1[i]);
            }
        }
        return buffer.toString();
    }

    public JList<String> getListNaturalskill() {
        return listNaturalskill;
    }

    public void setListNaturalskill(JList<String> listNaturalskill) {
        this.listNaturalskill = listNaturalskill;
    }

    public JList<String> getListpetskill() {
        return listpetskill;
    }

    public void setListpetskill(JList<String> listpetskill) {
        this.listpetskill = listpetskill;
    }

    public DefaultListModel<String> getModelNaturalskill() {
        return modelNaturalskill;
    }

    public void setModelNaturalskill(DefaultListModel<String> modelNaturalskill) {
        this.modelNaturalskill = modelNaturalskill;
    }

    public DefaultListModel<String> getModelpetskill() {
        return modelpetskill;
    }

    public void setModelpetskill(DefaultListModel<String> modelpetskill) {
        this.modelpetskill = modelpetskill;
    }

    public JScrollPane getjScrollPane1() {
        return jScrollPane1;
    }

    public void setjScrollPane1(JScrollPane jScrollPane1) {
        this.jScrollPane1 = jScrollPane1;
    }

    public JScrollPane getjScrollPane2() {
        return jScrollPane2;
    }

    public void setjScrollPane2(JScrollPane jScrollPane2) {
        this.jScrollPane2 = jScrollPane2;
    }

    public RichLabel getBox() {
        return box;
    }

    public void setBox(RichLabel box) {
        this.box = box;
    }

    public JLabel[] getLabPetskills() {
        return labPetskills;
    }

    public void setLabPetskills(JLabel[] labPetskills) {
        this.labPetskills = labPetskills;
    }

    public ShowPetSkillsMouslisten[] getShowPetSkills() {
        return showPetSkills;
    }

    public void setShowPetSkills(ShowPetSkillsMouslisten[] showPetSkills) {
        this.showPetSkills = showPetSkills;
    }

    public DeleteSkillBtn getSupportListBtn() {
        return supportListBtn;
    }

    public void setSupportListBtn(DeleteSkillBtn supportListBtn) {
        this.supportListBtn = supportListBtn;
    }

    public DeleteSkillBtn getDeleteSkillBtn() {
        return deleteSkillBtn;
    }

    public void setDeleteSkillBtn(DeleteSkillBtn deleteSkillBtn) {
        this.deleteSkillBtn = deleteSkillBtn;
    }

    public String getPetskillID() {
        return petskillID;
    }

    public void setPetskillID(String petskillID) {
        this.petskillID = petskillID;
    }

    public int getPetskillNO() {
        return petskillNO;
    }

    public void setPetskillNO(int petskillNO) {
        this.petskillNO = petskillNO;
    }

    public JLabel[] getQlPetskills() {
        return qlPetskills;
    }

    public void setQlPetskills(JLabel[] qlPetskills) {
        this.qlPetskills = qlPetskills;
    }

    public ShowPetSkillsMouslisten[] getShowQlPetSkills() {
        return showQlPetSkills;
    }

    public void setShowQlPetSkills(ShowPetSkillsMouslisten[] showQlPetSkills) {
        this.showQlPetSkills = showQlPetSkills;
    }


    public  void huxiaoyao(long qm) {
        if(qm<=4000000){
            skillgain=10;
            skillhurt=50;
        }else if(qm<=5500000){
            skillgain=16;
            skillhurt=60;
        }else if(qm<=6690000){
            skillgain=21;
            skillhurt=66;
        }else if(qm<=6820000){
            skillgain=22;
            skillhurt=69;
        }else if(qm<=7300000){
            skillgain=22;
            skillhurt=70;
        }else if(qm<=7430000){
            skillgain=22;
            skillhurt=71;
        }else if(qm<=7920000){
            skillgain=23;
            skillhurt=71;
        }else if(qm<=8010000){
            skillgain=23;
            skillhurt=72;
        }else if(qm<=8520000){
            skillgain=23;
            skillhurt=73;
        }else if(qm<=8530000){
            skillgain=23;
            skillhurt=74;
        }else if(qm<=9020000){
            skillgain=24;
            skillhurt=74;
        }else if(qm<=9200000){
            skillgain=24;
            skillhurt=75;
        }else if(qm<=9700000){
            skillgain=24;
            skillhurt=76;
        }else if(qm<=9800000){
            skillgain=24;
            skillhurt=77;
        }else if(qm<=10440000){
            skillgain=25;
            skillhurt=77;
        }else if(qm<=10910000){
            skillgain=25;
            skillhurt=78;
        }else if(qm<=11180000){
            skillgain=25;
            skillhurt=79;
        }else if(qm<=13000000){
            skillgain=26;
            skillhurt=80;
        }else if(qm>13000000){
            skillgain=27;
            skillhurt=80;
        }
    }

    public JLabel[] getLabPetskillslock() {
        return labPetskillslock;
    }

    public void setLabPetskillslock(JLabel[] labPetskillslock) {
        this.labPetskillslock = labPetskillslock;
    }
}
