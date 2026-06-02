package org.come.Jpanel;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;

import org.come.entity.RoleSummoning;
import org.come.gltools.HuanPiConfig;
import org.come.mouslisten.PetJlistChoseMouslisten;
import org.come.mouslisten.PointChangeMouslisten;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.SrcollPanelUI;
import org.come.until.UserMessUntil;
import org.soaring.btn.CharacterBtn;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.GoodAndPetLockBtn;
import com.tool.btn.NeidanBtn;
import com.tool.btn.PetPanelBtn;
import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.tcp.NewPart;
import com.tool.tcpimg.UIUtils;

/**
 * @author 郑吉利
 * @date : 2017年11月22日 下午10:26:40
 */

public class TestPetJpanel extends JPanel implements MouseListener {


    private static TestPetJpanel testPetJpanel;
    // 召唤兽列表
    private static JList<String> listpet;
    // 列表中的对象
    private static DefaultListModel<String> listModel;// 放置召唤兽的对象
    // 列表中对象的名字颜色
    private Color fontcolor;
    // 滚动条
    private JScrollPane jScrollPane;
    // 召唤兽名称
    private static JTextField labname;
    private static JLabel lablevel,// 放置召唤兽等级
            labloyalty// 放置召唤兽忠诚
            , labclose // 放置召唤兽亲密
            , labHP, labMP, labAP, labSP, labCP, labEXP// HP、MP、AP、SP、禅定、 EXP
            , labrootbone// 根骨输入框
            , labintelligence// 灵性输入框
            , labpower// 力量输入框
            , labspeed// 敏捷输入框
            , labconcentrate // 定力输入框
            , labpointnumber;// 可分配点数输入框

    private PetPanelBtn btnpetnamech, // 更改召唤兽名字按钮
    		lingxi, // 灵犀按钮
            btnwar // 参战按钮
            // , btnrest// 召唤兽休息按钮
            , btnaddlittle// 召唤兽加点按钮
            , btndomesticated// 召唤兽驯养按钮
            , btnpetkills// 召唤兽技能按钮
            , btnpetarticles// 召唤兽物品按钮
            , btnsmeltmonster// 炼妖按钮
            , btnrelease// 放生按钮
            , btnRolequality// 抗性按钮
            , btnsummon// 召唤按钮
            , up//上移
            , down//下移
            , top//顶部
            , end//底部
            , huan//召唤兽动作
            ,cun//存
            ,qu//取
            ;
    private GoodAndPetLockBtn btnlock, // 召唤兽加锁按钮
            btnunlock;// 召唤兽解锁按钮
    private static NeidanBtn[] labNedan = new NeidanBtn[3];// 放置内丹的三个小框框
    private CharacterBtn[] dians = new CharacterBtn[10];

    /**
     * 字段名:warNum 参战位数<br>
     */
    public static int warNum = -1;
    FormsOnOffBtn offBtn;
    public TestPetJpanel() throws Exception {

        testPetJpanel = this;
        this.setPreferredSize(new Dimension(382, 495));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);
        this.setLayout(null);
        // 关闭按钮事件
        offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 6);
        offBtn.setBounds(382 - 25, 2, 25, 25);
        this.add(offBtn);
        listModel = new DefaultListModel<String>();
        // 召唤兽列表
        listpet = new JList<String>() {
            {
                setOpaque(false);
            } // instance initializer
        };
        listpet.setSelectionBackground(new Color(33, 42, 52));
        fontcolor = Color.white;// 203,181,91
        listpet.setSelectionForeground(fontcolor);
        listpet.setForeground(fontcolor);
        listpet.setFont(new Font("微软雅黑", 1, 14));
        listpet.setBackground(UIUtils.Color_BACK); // 设置列表框为透明背景
        listpet.setModel(listModel);
        listpet.setBounds(50,0,50,20);
        listpet.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        DefaultListCellRenderer renderer = new DefaultListCellRenderer() {
            Color color = new Color(203, 181, 91);
            int index;//召唤兽序号
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
                    boolean cellHasFocus) {
                this.index=index;//召唤兽序号
                String[] split = value.toString().split("@");//召唤兽死亡标记
                super.getListCellRendererComponent(list, split[0], index, isSelected, cellHasFocus);
                if (warNum == index) {
                    this.setForeground(color);
                } else {
                    this.setForeground(Color.white);
                }
                return this;
            }
            //召唤兽序号
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D)g;
                g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                ImageIcon peiimg = new ImageIcon("inkImg/button/ss507.png");
                g.drawImage(peiimg.getImage(), 1, 3, 17, 17, null);
                Font fon1t = new Font("宋体", 0, 13);
                g2d.setFont(fon1t);
                g2d.setColor(new Color(255, 255, 255));
                if(index<9) {
                    g2d.drawString(index + 1 + "", 5, 15);
                }else {
                    g2d.drawString(index + 1 + "", 3, 15);
                }
            }
        };
        listpet.setCellRenderer(renderer);
        listpet.addMouseListener(new PetJlistChoseMouslisten(listpet, this));
        listpet.addMouseMotionListener(new PetJlistChoseMouslisten(listpet, this));

        // 召唤兽列表滚动条
        jScrollPane = new JScrollPane(listpet);
        jScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane.getVerticalScrollBar().setUI(new SrcollPanelUI());
        jScrollPane.getViewport().setOpaque(false);
        jScrollPane.setOpaque(false);
        jScrollPane.setBounds(48, 41, 154, 140);
        jScrollPane.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        this.add(jScrollPane);

        for (int i = 0; i < 3; i++) {
            labNedan[i] = new NeidanBtn("inkImg/button/B161.png", 1, i);
            labNedan[i].setBounds(202, 40 + i * 18, 18, 18);
            this.add(labNedan[i]);
        }

        for (int i = 0; i < dians.length; i++) {
            if (i % 2 == 0) {
                dians[i] = new CharacterBtn("inkImg/button/12.png", 1, 10 + i);
            } else {
                dians[i] = new CharacterBtn("inkImg/button/11.png", 1, 10 + i);
            }
            dians[i].setBounds(331 + i % 2 * 14, 300 + i / 2 * 25, 11, 16);
            dians[i].addMouseListener(new PointChangeMouslisten(i + 10));
            this.add(dians[i]);
        }

        Font font = new Font("微软雅黑", 1, 14);
        // 名称
        labname = new JTextField();
        labname.setBounds(81, 196, 99, 18);
        labname.setForeground(Color.white);
        labname.setOpaque(false);
        labname.setBorder(BorderFactory.createEmptyBorder());
        labname.setFont(font);
        labname.setCaretColor(Color.white);
        this.add(labname);

        // 等级
        lablevel = new JLabel();
        lablevel.setBounds(81, 223, 99, 15);
        lablevel.setForeground(Color.WHITE);
        lablevel.setFont(font);
        this.add(lablevel);

        // 忠诚
        labloyalty = new JLabel();
        labloyalty.setBounds(81, 248, 99, 15);
        labloyalty.setForeground(Color.WHITE);
        labloyalty.setFont(font);
        this.add(labloyalty);

        // 亲密
        labclose = new JLabel();
        labclose.setBounds(81, 273, 99, 15);
        labclose.setForeground(Color.WHITE);
        labclose.setFont(font);
        this.add(labclose);

        // HP
        labHP = new JLabel();
        labHP.setBounds(81, 299, 170, 15);
        labHP.setForeground(Color.WHITE);
        labHP.setFont(font);
        this.add(labHP);

        // MP
        labMP = new JLabel();
        labMP.setBounds(81, 324, 170, 15);
        labMP.setForeground(Color.WHITE);
        labMP.setFont(font);
        this.add(labMP);

        // AP
        labAP = new JLabel();
        labAP.setBounds(81, 348, 135, 15);
        labAP.setForeground(Color.WHITE);
        labAP.setFont(font);
        this.add(labAP);

        // SP
        labSP = new JLabel();
        labSP.setBounds(81, 376, 135, 15);
        labSP.setForeground(Color.WHITE);
        labSP.setFont(font);
        this.add(labSP);

        // 禅定
        labCP = new JLabel();
        labCP.setBounds(81, 399, 135, 15);
        labCP.setForeground(Color.WHITE);
        labCP.setFont(font);
        this.add(labCP);

        // EXP
        labEXP = new JLabel();
        labEXP.setBounds(81, 423, 135, 15);
        labEXP.setForeground(Color.WHITE);
        labEXP.setFont(font);
        this.add(labEXP);

        // 根骨
        labrootbone = new JLabel();
        labrootbone.setBounds(291, 300, 60, 15);
        labrootbone.setForeground(Color.WHITE);
        labrootbone.setFont(font);
        this.add(labrootbone);

        // 灵性
        labintelligence = new JLabel();
        labintelligence.setBounds(291, 325, 60, 15);
        labintelligence.setForeground(Color.WHITE);
        labintelligence.setFont(font);
        this.add(labintelligence);

        // 力量
        labpower = new JLabel();
        labpower.setBounds(291, 350, 60, 15);
        labpower.setForeground(Color.WHITE);
        labpower.setFont(font);
        this.add(labpower);

        // 敏捷
        labspeed = new JLabel();
        labspeed.setBounds(291, 375, 60, 15);
        labspeed.setForeground(Color.WHITE);
        labspeed.setFont(font);
        this.add(labspeed);

        // 定力
        labconcentrate = new JLabel();
        labconcentrate.setBounds(291, 400, 60, 15);
        labconcentrate.setForeground(Color.WHITE);
        labconcentrate.setFont(font);
        this.add(labconcentrate);

        // 可分配点数
        labpointnumber = new JLabel();
        labpointnumber.setBounds(310, 273, 40, 15);
        labpointnumber.setForeground(Color.WHITE);
        labpointnumber.setFont(font);
        this.add(labpointnumber);

        //召唤兽寄存
        cun = new PetPanelBtn("inkImg/new/B31.png",  1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT2, "存", 24,
                this);
        cun.setBounds(260, 20, 18, 18);
        this.add(cun);
        //召唤兽寄存
        qu = new PetPanelBtn("inkImg//new/B31.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT2, "取", 23,
                this);
        qu.setBounds(260 + 22, 20, 18, 18);
        this.add(qu);

        // 修改名称按钮
        btnpetnamech = new PetPanelBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT2, "改", 1,
                this);
        btnpetnamech.setBounds(183, 196, 19, 19);
        this.add(btnpetnamech);
        // 驯养按钮
        btndomesticated = new PetPanelBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT2, "驯养", 5,
                this);
        btndomesticated.setBounds(170, 247, 34, 17);
        this.add(btndomesticated);
        // 放生宠物按钮
        btnrelease = new PetPanelBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT2, "放生", 9, this);
        btnrelease.setBounds(170, 221, 34, 17);
        this.add(btnrelease);

        // 灵犀按钮
        lingxi = new PetPanelBtn("inkImg/button/B59.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "灵犀", 601, this);
        lingxi.setBounds(220, 241, 68, 26);
        this.add(lingxi);
        
//        lingxi.setVisible(false);
        
        // 参战按钮
        btnwar = new PetPanelBtn("inkImg/button/B59.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "参战", 2, this);
        btnwar.setBounds(290, 241, 68, 26);
        this.add(btnwar);

        // 加点按钮
        btnaddlittle = new PetPanelBtn("inkImg/button/49.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT2, "确认加点", 4,
                this);
        btnaddlittle.setBounds(255, 398, 68, 17);
        this.add(btnaddlittle);

        // 宠物物品按钮
        btnpetarticles = new PetPanelBtn("inkImg/button/B59.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "物品",
                7, this);
        btnpetarticles.setBounds(18 + 9, 460 - 8, 68, 26);
        this.add(btnpetarticles);
        // 宠物炼妖按钮
        btnsmeltmonster = new PetPanelBtn("inkImg/button/B59.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "炼妖",
                8, this);
        btnsmeltmonster.setBounds(82 + 13, 460 - 8, 68, 26);
        this.add(btnsmeltmonster);
        // 召唤按钮
        btnsummon = new PetPanelBtn("inkImg/button/B59.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "召唤", 11,
                this);
        btnsummon.setBounds(146 + 17, 460 - 8, 68, 26);
        this.add(btnsummon);
        // 抗性按钮
        btnRolequality = new PetPanelBtn("inkImg/button/B59.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "抗性",
                10, this);
        btnRolequality.setBounds(210 + 21, 460 - 8, 68, 26);
        this.add(btnRolequality);
        // 宠物技能按钮
        btnpetkills = new PetPanelBtn("inkImg/button/B59.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "技能", 6,
                this);
        btnpetkills.setBounds(274 + 25, 460 - 8, 68, 26);
        this.add(btnpetkills);

        // 召唤兽加锁按钮
        btnlock = new GoodAndPetLockBtn("inkImg/button/56.png", 1, 3);
        btnlock.setBounds(275 + 45, 20, 19, 20);
        this.add(btnlock);

        // 召唤兽加锁按钮
        btnunlock = new GoodAndPetLockBtn("inkImg/button/57.png", 1, 4);
        btnunlock.setBounds(297 + 45, 20, 19, 20);
        this.add(btnunlock);

        //召唤兽动作
        huan = new PetPanelBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT2, "变", 16,
                this);
        huan.setBounds(230, 210, 19, 19);
        this.add(huan);
        up = new PetPanelBtn("inkImg/button/7.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 12,
                this);
        up.setBounds(200, 100, 19, 19);
        this.add(up);
        // 下移
        down = new PetPanelBtn("inkImg/button/8.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "", 13,
                this);
        down.setBounds(200, 120, 19, 19);
        this.add(down);
        // 顶
        top = new PetPanelBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT2, "顶", 14,
                this);
        top.setBounds(200, 140, 19, 19);
        this.add(top);
        // 底
        end = new PetPanelBtn("inkImg/button/19.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT2, "底", 15,
                this);
        end.setBounds(200, 160, 19, 19);
        this.add(end);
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
                type = Integer.parseInt(labconcentrate.getText());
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
                type = Integer.parseInt(labconcentrate.getText());
                labconcentrate.setText(type + point + "");
            }
            type = Integer.parseInt(labpointnumber.getText());
            labpointnumber.setText(type - point + "");
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    // 添加召唤兽名字
    public static void showStar() {

        int i;
        if (RoleData.getRoleData().getLoginResult().getSummoning_id() != null) {//空
            listModel.removeAllElements();//去除
            for (i = 0; i < UserMessUntil.getPetListTable().size(); ++i) {// 召唤兽信息list
                // 放置召唤兽的对象(召唤兽+召唤兽名字)
                listModel.add(i,"      "+UserMessUntil.getPetListTable().get(i).getSummoningname()+"@"+UserMessUntil.getPetListTable().get(i).getSid());//召唤兽死亡标记
                if (RoleData.getRoleData().getLoginResult().getSummoning_id().compareTo(UserMessUntil.getPetListTable().get(i).getSid()) == 0) {//点击参战后
                    listModel.set(i, "      *" +  UserMessUntil.getPetListTable().get(i).getSummoningname()+"@"+UserMessUntil.getPetListTable().get(i).getSid());//召唤兽名字  //召唤兽死亡标记
                }
            }
        } else {
            listModel.removeAllElements();
            for (i = 0; i < UserMessUntil.getPetListTable().size(); ++i) {
                listModel.add(i, "      "+UserMessUntil.getPetListTable().get(i).getSummoningname()+"@"+UserMessUntil.getPetListTable().get(i).getSid()); //召唤兽死亡标记
            }
        }
    }

    /**
     * 飞升前和飞升后的界面切换
     *
     * @param lvltrue
     *            <=3没有飞升 >3飞升
     */
    public void changeSoaringPanel(int lvltrue) {

        if(HuanPiConfig.pifuType==1) {//召唤兽面板皮肤切换 313611232
            if (lvltrue <= 3) {// 没有飞升
                // 隐藏飞升后才有的功能
                dians[8].setVisible(false);
                dians[9].setVisible(false);
                labconcentrate.setVisible(false);
                labCP.setVisible(false);
                labEXP.setBounds(81, 399, 170, 15);
                btnaddlittle.setBounds(292, 398, 68, 17);
                icon = CutButtonImage.getImage("inkImg/background/S63.png", -1, -1);
            } else {// 飞升
                // 展示飞升才有的功能
                dians[8].setVisible(true);
                dians[9].setVisible(true);
                labconcentrate.setVisible(true);
                labCP.setVisible(true);
                labEXP.setBounds(81, 425, 170, 15);
                btnaddlittle.setBounds(292, 425, 68, 17);
                icon = CutButtonImage.getImage("inkImg/background/S70.png", -1, -1);
            }
        }else{
            if (lvltrue <= 3) {// 没有飞升
                // 隐藏飞升后才有的功能
                dians[8].setVisible(false);
                dians[9].setVisible(false);
                labconcentrate.setVisible(false);
                labCP.setVisible(false);
                labEXP.setBounds(59, 412, 135, 15);
                btnaddlittle.setBounds(250, 412, 68, 17);
                icon = CutButtonImage.getImage("img/soaring/召唤兽(无飞升)w356,h517px.png", -1, -1);
            } else {// 飞升
                // 展示飞升才有的功能
                dians[8].setVisible(true);
                dians[9].setVisible(true);
                labconcentrate.setVisible(true);
                labCP.setVisible(true);
                labEXP.setBounds(59, 437, 135, 15);
                btnaddlittle.setBounds(250, 437, 68, 17);
                icon = CutButtonImage.getImage("img/soaring/召唤兽w356,h517px.png", -1, -1);
            }
        }
    }

    private ImageIcon icon;
    public static NewPart part;
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null)
            icon = new ImageIcon("inkImg/background/S63.png");
        // 召唤兽面板皮肤切换 313611232
        if(HuanPiConfig.pifuType==1){
            g.drawImage(icon.getImage(), 0, 0, 382, 495, this);
        }else{
            g.drawImage(this.icon.getImage(), 0, 0, 356, 517, this);
        }
        RoleSummoning pet = UserMessUntil.getChosePetMes();
        if (pet != null) {
            if (part == null) {
                part = pet.getPart();
            }
            if (part != null) {
                if(HuanPiConfig.pifuType==1){ // 召唤兽面板皮肤切换 313611232
                    part.draw(g, 288, 200, 0, ImageMixDeal.userimg.getTime());
                }else{
                    part.draw(g, 280, 200, 0, ImageMixDeal.userimg.getTime());
                }
            }
            // 如果这只召唤兽有加锁
            if (pet.getPetlock() == 1) {
                GoodsListFromServerUntil.drawPetLock(g, pet);
            }
        }
        if (listModel.size() <= 0) {
            for (int i = 0; i < 3; i++) {
                labNedan[i].setIcon(null);
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseReleased(MouseEvent e) {

        FormsManagement.HideForm(6);
        // ChosePetMouslisten.setWhether(true);

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    public static JList<String> getListpet() {
        return listpet;
    }

    public static void setListpet(JList<String> listpet) {
        TestPetJpanel.listpet = listpet;
    }

    public static void showListModel(List<RoleSummoning> pets,BigDecimal petid) {
    	listModel.removeAllElements();
    	warNum=-1;
    	for (int i = 0,length =pets.size(); i < length; i++) {
    		RoleSummoning pet=pets.get(i);
    		if (petid!=null&&petid.compareTo(pet.getSid())==0) {
				warNum=i;
				listModel.addElement("      * "+pet.getSummoningname()+"@"+pet.getSid());//召唤兽死亡标记
			} else {
				listModel.addElement("      "+pet.getSummoningname()+"@"+pet.getSid());//召唤兽死亡标记
			}
		}
    }

    public Color getFontcolor() {
        return fontcolor;
    }

    public void setFontcolor(Color fontcolor) {
        this.fontcolor = fontcolor;
    }

    public JScrollPane getjScrollPane() {
        return jScrollPane;
    }

    public void setjScrollPane(JScrollPane jScrollPane) {
        this.jScrollPane = jScrollPane;
    }

    public static JTextField getLabname() {
        return labname;
    }

    public static void setLabname(JTextField labname) {
        TestPetJpanel.labname = labname;
    }

    public static JLabel getLablevel() {
        return lablevel;
    }

    public static void setLablevel(JLabel lablevel) {
        TestPetJpanel.lablevel = lablevel;
    }

    public static JLabel getLabloyalty() {
        return labloyalty;
    }

    public static void setLabloyalty(JLabel labloyalty) {
        TestPetJpanel.labloyalty = labloyalty;
    }

    public static JLabel getLabHP() {
        return labHP;
    }

    public static void setLabHP(JLabel labHP) {
        TestPetJpanel.labHP = labHP;
    }

    public static JLabel getLabMP() {
        return labMP;
    }

    public static void setLabMP(JLabel labMP) {
        TestPetJpanel.labMP = labMP;
    }

    public static JLabel getLabAP() {
        return labAP;
    }

    public static void setLabAP(JLabel labAP) {
        TestPetJpanel.labAP = labAP;
    }

    public static JLabel getLabSP() {
        return labSP;
    }

    public static void setLabSP(JLabel labSP) {
        TestPetJpanel.labSP = labSP;
    }

    public static JLabel getLabEXP() {
        return labEXP;
    }

    public static void setLabEXP(JLabel labEXP) {
        TestPetJpanel.labEXP = labEXP;
    }

    public static JLabel getLabrootbone() {
        return labrootbone;
    }

    public static void setLabrootbone(JLabel labrootbone) {
        TestPetJpanel.labrootbone = labrootbone;
    }

    public static JLabel getLabintelligence() {
        return labintelligence;
    }

    public static void setLabintelligence(JLabel labintelligence) {
        TestPetJpanel.labintelligence = labintelligence;
    }

    public static JLabel getLabpower() {
        return labpower;
    }

    public static void setLabpower(JLabel labpower) {
        TestPetJpanel.labpower = labpower;
    }

    public static JLabel getLabspeed() {
        return labspeed;
    }

    public static void setLabspeed(JLabel labspeed) {
        TestPetJpanel.labspeed = labspeed;
    }

    public static JLabel getLabpointnumber() {
        return labpointnumber;
    }

    public static void setLabpointnumber(JLabel labpointnumber) {
        TestPetJpanel.labpointnumber = labpointnumber;
    }

    public PetPanelBtn getBtnpetnamech() {
        return btnpetnamech;
    }

    public void setBtnpetnamech(PetPanelBtn btnpetnamech) {
        this.btnpetnamech = btnpetnamech;
    }

    public PetPanelBtn getBtnaddlittle() {
        return btnaddlittle;
    }

    public void setBtnaddlittle(PetPanelBtn btnaddlittle) {
        this.btnaddlittle = btnaddlittle;
    }

    public PetPanelBtn getBtndomesticated() {
        return btndomesticated;
    }

    public void setBtndomesticated(PetPanelBtn btndomesticated) {
        this.btndomesticated = btndomesticated;
    }

    public PetPanelBtn getBtnpetkills() {
        return btnpetkills;
    }

    public void setBtnpetkills(PetPanelBtn btnpetkills) {
        this.btnpetkills = btnpetkills;
    }

    public PetPanelBtn getBtnpetarticles() {
        return btnpetarticles;
    }

    public void setBtnpetarticles(PetPanelBtn btnpetarticles) {
        this.btnpetarticles = btnpetarticles;
    }

    public PetPanelBtn getBtnsmeltmonster() {
        return btnsmeltmonster;
    }

    public void setBtnsmeltmonster(PetPanelBtn btnsmeltmonster) {
        this.btnsmeltmonster = btnsmeltmonster;
    }

    public PetPanelBtn getBtnrelease() {
        return btnrelease;
    }

    public void setBtnrelease(PetPanelBtn btnrelease) {
        this.btnrelease = btnrelease;
    }

    public PetPanelBtn getBtnsummon() {
        return btnsummon;
    }

    public void setBtnsummon(PetPanelBtn btnsummon) {
        this.btnsummon = btnsummon;
    }

    public static NeidanBtn[] getLabNedan() {
        return labNedan;
    }

    public static void setLabNedan(NeidanBtn[] labNedan) {
        TestPetJpanel.labNedan = labNedan;
    }

    public static JLabel getLabclose() {
        return labclose;
    }

    public static void setLabclose(JLabel labclose) {
        TestPetJpanel.labclose = labclose;
    }

    public static JLabel getLabCP() {
        return labCP;
    }

    public static void setLabCP(JLabel labCP) {
        TestPetJpanel.labCP = labCP;
    }

    public static JLabel getLabconcentrate() {
        return labconcentrate;
    }

    public static void setLabconcentrate(JLabel labconcentrate) {
        TestPetJpanel.labconcentrate = labconcentrate;
    }

    public PetPanelBtn getBtnwar() {
        return btnwar;
    }

    public void setBtnwar(PetPanelBtn btnwar) {
        this.btnwar = btnwar;
    }
    
    public PetPanelBtn getLingxi() {
        return lingxi;
    }

    public void setLingxi(PetPanelBtn lingxi) {
        this.lingxi = lingxi;
    }


    public PetPanelBtn getBtnRolequality() {
        return btnRolequality;
    }

    public void setBtnRolequality(PetPanelBtn btnRolequality) {
        this.btnRolequality = btnRolequality;
    }

    public GoodAndPetLockBtn getBtnlock() {
        return btnlock;
    }

    public void setBtnlock(GoodAndPetLockBtn btnlock) {
        this.btnlock = btnlock;
    }

    public GoodAndPetLockBtn getBtnunlock() {
        return btnunlock;
    }

    public void setBtnunlock(GoodAndPetLockBtn btnunlock) {
        this.btnunlock = btnunlock;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public static NewPart getPart() {
        return part;
    }

    public static void setPart(NewPart part) {
        TestPetJpanel.part = part;
    }

    public static TestPetJpanel getTestPetJpanel() {
        return testPetJpanel;
    }

    public static void setTestPetJpanel(TestPetJpanel testPetJpanel) {
        TestPetJpanel.testPetJpanel = testPetJpanel;
    }

    public static int getWarNum() {
        return warNum;
    }

    public static void setWarNum(int warNum) {
        TestPetJpanel.warNum = warNum;
    }

    public static DefaultListModel<String> getListModel() {
        return listModel;
    }

    public static void setListModel(DefaultListModel<String> listModel) {
        TestPetJpanel.listModel = listModel;
    }

    public CharacterBtn[] getDians() {
        return dians;
    }

    public void setDians(CharacterBtn[] dians) {
        this.dians = dians;
    }

    public FormsOnOffBtn getOffBtn() {
        return offBtn;
    }

    public void setOffBtn(FormsOnOffBtn offBtn) {
        this.offBtn = offBtn;
    }
}
