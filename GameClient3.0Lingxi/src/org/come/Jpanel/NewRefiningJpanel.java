package org.come.Jpanel;

import com.tool.btn.BaptizeBtn;
import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.RefineOperBtn;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;
import com.tool.time.Limit;
import com.tool.time.TimeLimit;
import org.come.Frame.WorkshopRefiningJframe;
import org.come.Frame.ZhuFrame;
import org.come.bean.QualityClBean;
import org.come.bean.Skill;
import org.come.bean.SuitOperBean;
import org.come.entity.Goodstable;
import org.come.entity.RefiningValue;
import org.come.socket.Agreement;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.until.*;
import org.skill.panel.SkillSMSelectOptionJpanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class NewRefiningJpanel extends JPanel {
    private RefineOperBtn operBtn1,// 保留原属性
            operBtn2,// 替换新属性
            operBtn3,// 再次炼化
            btnDown;// 下拉框
    private JLabel[] jLabels;
    private SkillSMSelectOptionJpanel optionJpanel;// 下拉框
    private JLabel labName;

    public NewRefiningJpanel() {
        this.setPreferredSize(new Dimension(470, 315));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);
        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 11);
        offBtn.setBounds(470 - 37, 10, 25, 25);
        this.add(offBtn);
        // 保留原属性
        operBtn1 = new RefineOperBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, this, 0,
                "保 留");
        operBtn1.setBounds(80, 275, 100, 26);
        this.add(operBtn1);
        // 替换新属性
        operBtn2 = new RefineOperBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, this, 1,
                "替 换");
        operBtn2.setBounds(300, 275, 100, 26);
        this.add(operBtn2);
        // 再次炼化
        operBtn3 = new RefineOperBtn("inkImg/button/49.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, this, 2,
                "再次炼化");
        operBtn3.setBounds(365, 29, 68, 17);
        this.add(operBtn3);
        jLabels = new JLabel[6];
        for (int i = 0; i < jLabels.length; i++) {
            jLabels[i] = new JLabel();
            jLabels[i].setBounds(148, 92 + i * 28, 13, 13);
            jLabels[i].addMouseListener(new Gmouslisten(i));
            jLabels[i].setVisible(false);
            this.add(jLabels[i]);
        }
        labName = new JLabel();
        labName.setBounds(68, 24, 96, 16);
        labName.setForeground(Color.white);
        labName.setFont(UIUtils.TEXT_HY16);
        this.add(labName);
        String[] rowData = { "初学乍练", "初窥门径", "略有小成", "融会贯通", "心领神会", "炉火纯青" };
        optionJpanel = new SkillSMSelectOptionJpanel(98, 120, "inkImg/background/15.png", rowData);
        optionJpanel.setBounds(68, 41, 98, 120);
        this.add(optionJpanel);
        optionJpanel.getJlist().addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                String value = getValue(true);
                addValues(value, 0, false);
                if(value!=null){
                    optionJpanel.setVisible(false);
                }
            }
        });
        btnDown = new RefineOperBtn("inkImg/button/8.png", 1, this, 3);
        btnDown.setBounds(148, 24, 18, 18);
        this.add(btnDown);
    }
    /**获取修炼属性*/
    public String getValue(boolean type) {
        JList<String> jlist = optionJpanel.getJlist();
        int selectedIndex = jlist.getSelectedIndex();
        if (selectedIndex == -1) {
            return null;
        }
        Limit limit = TimeLimit.getLimits().getLimit("单人竞技场");
        if (limit == null) {
            if (type)
                ZhuFrame.getZhuJpanel().addPrompt2("你还未获得称号");
            return null;
        }
        String[] split = limit.getValue().split("\\|");
        String selectedValue = jlist.getSelectedValue();
        if (split.length < (selectedIndex + 1)) {
            if (type)
                ZhuFrame.getZhuJpanel().addPrompt2("你还未获得" + selectedValue + "称号");
            return null;
        }
        labName.setText(selectedValue);
        return split[selectedIndex];
    }

    /** 再次炼化操作 */
    public void selectArenaIndex() {
        JList<String> jlist = optionJpanel.getJlist();
        int selectedIndex = jlist.getSelectedIndex();
        if (selectedIndex == -1) {
            ZhuFrame.getZhuJpanel().addPrompt2("请先选择一个称号");
            return;
        }
        if (RoleData.getRoleData().getLoginResult().getGold().compareTo(new BigDecimal(1000000)) < 0) {
            ZhuFrame.getZhuJpanel().addPrompt2("大话币不足100万,无法再次炼化");
            return;
        }
        List<Goodstable> chaxunss = GoodsListFromServerUntil.chaxunss(119);
        if (chaxunss.size() == 0) {
            ZhuFrame.getZhuJpanel().addPrompt2("炼化道具不足,无法再次炼化");
            return;
        }
        Goodstable goodstable = chaxunss.get(0);
        Limit limit = TimeLimit.getLimits().getLimit("单人竞技场");
        if (limit == null) {
            ZhuFrame.getZhuJpanel().addPrompt2("你还未获得称号");
            return;
        }
        String[] split = limit.getValue().split("\\|");
        if (split.length < (selectedIndex + 1)) {
            String selectedValue = jlist.getSelectedValue();
            ZhuFrame.getZhuJpanel().addPrompt2("你还未获得" + selectedValue + "称号");
            return;
        }
        SuitOperBean operBean = new SuitOperBean();
        operBean.setType(70 + selectedIndex + 1);
        List<BigDecimal> list = new ArrayList<>();
        list.add(goodstable.getRgid());
        operBean.setGoods(list);
        String sendmes = Agreement.suitOperateAgreement(GsonUtil.getGsonUtil().getgson().toJson(operBean));
        SendMessageUntil.toServer(sendmes);

    }
    /** 显示 */
    public void show(String value, int leixing, boolean is) {
        for (int i = 0; i < jLabels.length; i++) {
            jLabels[i].setIcon(null);
            jLabels[i].setVisible(false);
        }
        msg = null;
        this.leixing = leixing;
        String concealArena = concealArena(leixing == 4);
        if(leixing == 4){
            value = concealArena;
        }
        addValues(value, 0, is);
//        FormsManagement.upgradForm(11);//自动炼化
        FormsManagement.showForm(11);
    }

    /** 隐藏或展示竞技称号炼化 */
    public String concealArena(boolean type) {
        optionJpanel.setVisible(false);
        btnDown.setVisible(type);
        labName.setVisible(type);
        if(type){
            return getValue(false);
        }
        return null;
    }

    /** 展示与隐藏下拉框 */
    public void showArenaDownLab() {
        optionJpanel.setVisible(!optionJpanel.isVisible());
    }

    /** 获取额外属性 */
    public void ew(QualityClBean clBean) {
        if (clBean.getType() == -2||clBean.getType()==2) {//炼器替换修复
//            TH(clBean);
            this.clBean = clBean;
            addValues(clBean.getNewAttr(), 1, false);
            String text = ZhuFrame.getZhuJpanel().getSendMes().getText();
            if (text.equals("")) {
                return;
            }
            String[] vs = text.split("\\|");
            if (!vs[0].equals("炼器")) {
                return;
            }
            for (int i = 1; i < vs.length; i++) {
                String[] v = vs[i].split("=");
                if (v.length == 1) {
                    if (clBean.getNewAttr().indexOf(vs[i]) != -1) {
                        return;
                    }
                } else {
                    if (Integer.parseInt(v[1]) <= getCount(clBean.getNewAttr(), v[0])) {
                        return;
                    }
                }
            }
            try {
                Thread.sleep(1200);
            } catch (Exception e) {
            }
            RefinersJpanel rJpanel = WorkshopRefiningJframe.getWorkshopRefiningJframe().getWorkshopRefiningJpanel().getCardJpanel().getRefinersJpanel();
            String v = rJpanel.detection();
            if (v.equals("炼器")) {
                operBtn1.cao1(rJpanel.goods, rJpanel.money, 1);
            }
        } else if (clBean.getType() == 1) {
            this.clBean = clBean;
            addValues(clBean.getNewAttr(), 1, false);
            String text = ZhuFrame.getZhuJpanel().getSendMes().getText();
            if (text.equals("")) {
                return;
            }
            String[] vs = text.split("\\|");
            if (!vs[0].equals("炼化")) {
                return;
            }
            for (int i = 1; i < vs.length; i++) {
                String[] v = vs[i].split("=");
                if (v.length == 1) {
                    if (clBean.getNewAttr().indexOf(vs[i]) != -1) {
                        return;
                    }
                } else {
                    if (Integer.parseInt(v[1]) <= getCount(clBean.getNewAttr(), v[0])) {
                        return;
                    }
                }
            }
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
            RefiningEquiJpanel EJpanel = WorkshopRefiningJframe.getWorkshopRefiningJframe().getWorkshopRefiningJpanel()
                    .getCardJpanel().getEquiJpanel();
            String v = RefiningUtil.detection(EJpanel.goods, EJpanel.getType());
            if (v.equals("炼化装备") || v.equals("炼化仙器") || v.equals("炼化神兵")) {
                operBtn1.cao1(EJpanel.goods, EJpanel.money, 4);
            }
        } else if (clBean.getType() == 53) {
            this.clBean = clBean;
            addValues(clBean.getNewAttr(), 1, false);

        } else if (clBean.getType() == 54) {
            this.clBean = clBean;
            addValues(clBean.getNewAttr(), 1, false);
        } else if (clBean.getType() >= 71 && clBean.getType() <= 76) {
            this.clBean = clBean;
            addValues(clBean.getNewAttr(), 1, false);
        }
    }

    /** 字符串在另一个字符串出现的次数 */
    public static int getCount(String source, String sub) {
        int count = 0;
        int length = source.length() - sub.length();
        for (int i = 0; i < length; i++) {
            String sourceBak = source.substring(i, i + sub.length());
            int index = sourceBak.indexOf(sub);
            if (index != -1) {
                count++;
            }
        }
        return count;
    }

    /** 替换属性 */
//    public void TH(QualityClBean clBean) {
//            Goodstable good = GoodsListFromServerUntil.getRgid(clBean.getRgid());
//            if (good != null) {
//                if (clBean.getType() == 2 || clBean.getType() == -2) {
//                    this.leixing = 1;
//                    good.setValue(BaptizeBtn.newExtra(good.getValue().split("\\|"), 1, clBean.getNewAttr()));
//                    addValues(clBean.getNewAttr(), 0, true);
//                } else if (clBean.getType() == 1) {
//                    this.leixing = 0;
//                    good.setValue(BaptizeBtn.newExtra(good.getValue().split("\\|"), 0, clBean.getNewAttr()));
//                    addValues(clBean.getNewAttr(), 0, true);
//                }
//            } else {
//                addValues(null, 0, false);
//            }
//
//        this.clBean = null;
//    }
    //替换属性
    public void TH(QualityClBean clBean) {
        if (clBean.getType() >= 71 && clBean.getType() <= 76) {
            this.leixing = 4;
            addValues(clBean.getNewAttr(), 0, false);
        }else {
            Goodstable good = GoodsListFromServerUntil.getRgid(clBean.getRgid());
            if (good != null) {
                if (clBean.getType() == 2 || clBean.getType() == -2) {
                    this.leixing = 1;
                    good.setValue(BaptizeBtn.newExtra(good.getValue().split("\\|"), 1, clBean.getNewAttr()));
                    addValues(clBean.getNewAttr(), 0, true);
                } else if (clBean.getType() == 1) {
                    this.leixing = 0;
                    good.setValue(BaptizeBtn.newExtra(good.getValue().split("\\|"), 0, clBean.getNewAttr()));
                    addValues(clBean.getNewAttr(), 0, true);
                } else if (clBean.getType() == 53) {
                    this.leixing = 2;
                    good.setValue(BaptizeBtn.newExtra(good.getValue().split("\\|"), 0, clBean.getNewAttr()));
                    addValues(clBean.getNewAttr(), 0, false);
                } else if (clBean.getType() == 54) {
                    this.leixing = 3;
                    good.setValue(BaptizeBtn.newExtra(good.getValue().split("\\|"), 6, clBean.getNewAttr()));
                    addValues(clBean.getNewAttr(), 0, false);
                }
            } else {
                addValues(null, 0, false);
            }
        }

        this.clBean = null;
    }

    public QualityClBean clBean;
    public int leixing;// 面板类型是炼化还是炼器 0炼化 1炼器 2星卡重洗神通 3星卡重洗五行 4竞技称号炼化
    public static List<RefiningValue> values = new ArrayList<>();//自动炼化

    /** 添加炼化属性 */
    public void addValues(String v, int type, boolean is) {
        int x = 35;
        if (type == 0) {// 现在物品属性
            for (int i = 0; i < jLabels.length; i++) {
                jLabels[i].setVisible(false);
            }
            if (leixing == 0) {
                msg = null;
            }
            clBean = null;
            values.clear();
            x = 35;
        } else if (type == 1) {// 右边属性
            for (int i = values.size() - 1; i >= 0; i--) {
                if (values.get(i).getX() != 35) {
                    values.remove(i);
                }
            }
            x = 245;
        }
        if (v == null || v.equals("")) {
            return;
        }
        String[] vs = v.split("&");
        int size = 0;
        if (leixing == 0 || leixing == 1) {
            for (int i = leixing == 0 ? 1 : 2; i < vs.length; i++) {
                String[] vss = vs[i].split("=");
                if (!vss[0].equals("特技")) {
                    RefiningValue value = new RefiningValue(x, 87 + size * 28, vss[0], vss[1]
                            + GoodsMsgJpanel.tianjia(vss[0]), is);
                    values.add(value);
                    if (is) {
                        jLabels[size].setVisible(true);
                    }
                    size++;
                } else {
                    for (int j = 1; j < vss.length; j++) {
                        Skill skill = UserMessUntil.getSkillId(vss[j]);
                        if (skill != null) {
                            RefiningValue value = new RefiningValue(x, 87 + size * 28, vss[0], skill.getSkillname(), is);
                            values.add(value);
                            if (is) {
                                jLabels[size].setVisible(true);
                            }
                            size++;
                        }
                    }
                }
            }
        }else if (leixing == 2 || leixing == 3) {// 星卡重洗神通或者重洗五行
            for (int i = 1; i < vs.length; i++) {
                if (is) {
                    jLabels[size].setVisible(true);
                }
                String[] vss = vs[i].split("=");
                if (!vss[0].equals("星阵 ")) {
                    RefiningValue value = new RefiningValue(x, 87 + size * 28, vss[0], vss[1]
                            + GoodsMsgJpanel.tianjia(vss[0]), is);
                    values.add(value);
                    size++;
                } else {
                    RefiningValue value = new RefiningValue(x, 87 + size * 28, vss[1], vss[2], is);
                    values.add(value);
                    size++;
                }
            }
        } else if (leixing == 4) {// 竞技称号炼化
            for (int i = 0; i < vs.length; i++) {
                if (is) {
                    jLabels[size].setVisible(true);
                }
                String[] vss = vs[i].split("=");
                RefiningValue value = new RefiningValue(x, 87 + size * 28, vss[0], vss[1], is);
                values.add(value);
                size++;
            }
        }
        boolean is2 = false;
        if (type == 0) {
            if (leixing == 1) {
                for (int i = 0; i < jLabels.length; i++) {
                    if (jLabels[i].getIcon() != null && i >= values.size()) {
                        is2 = true;
                        ZhuFrame.getZhuJpanel().addPrompt2("请重新锁定");
                        break;
                    }
                }
            } else {
                is2 = true;
            }
        }
        if (is2) {
            for (int i = 0; i < jLabels.length; i++) {
                jLabels[i].setIcon(null);
            }
        }
    }



    private ImageIcon icon;
    private ImageIcon iconTitle;
    private String msg;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null)
            icon = new ImageIcon("inkImg/background/S53.png");
        // 背景
        g.drawImage(icon.getImage(), 0, 0, 470, 315, this);
        g.setColor(Color.white);
        if (leixing != 4) {
            g.drawString(RoleData.getRoleData().getLoginResult().getCodecard().toString(), 68, 35);
        } else {
            if (iconTitle == null) {
                iconTitle = CutButtonImage.getImage("inkImg/background/S185.png", 42, 28);
            }
            g.drawImage(iconTitle.getImage(), 24, 18, 42, 28, null);
        }
        g.setColor(UIUtils.COLOR_HIHT);
        if (msg != null) {
            g.drawString(msg, 175, 40);
        }
        g.setFont(UIUtils.TEXT_HURT2);
        for (RefiningValue value : values) {
            value.draw(g);
        }
    }

    /** 位置点击 0取消 1是点击 */
    public void click(int p, int type) {
        int size = 0;
        for (int i = 0; i < jLabels.length; i++) {
            if (jLabels[i].getIcon() != null) {
                size++;
            }
        }
        if (type == 0) {
            if (jLabels[p].getIcon() != null) {
                jLabels[p].setIcon(null);
                size--;
            }
        } else {
            if (size >= 4) {
                ZhuFrame.getZhuJpanel().addPrompt2("最多锁定4个");
                return;
            }
            if (jLabels[p].getIcon() == null) {
                jLabels[p].setIcon(CutButtonImage.getImage("inkImg/button/B88.png", -1, -1));
                size++;
            }
        }
        if (size == 0) {
            msg = null;
        } else if (size == 1) {
            if (leixing == 0) {
                msg = "消耗1000仙玉锁定一条炼化属性";
            } else if (leixing == 1) {
                msg = "消耗2000仙玉锁定一条炼化属性";
            }
        } else if (size == 2) {
            if (leixing == 0) {
                msg = "消耗5000仙玉锁定二条炼化属性";
            } else if (leixing == 1) {
                msg = "消耗8000仙玉锁定二条炼化属性";
            }
        } else if (size == 3) {
            if (leixing == 0) {
                msg = "消耗10000仙玉锁定三条炼化属性";
            } else if (leixing == 1) {
                msg = "消耗14000仙玉锁定三条炼化属性";
            }
        }else if (size == 4) {//锁定炼化313611232
            if (leixing == 0) {
                msg = "消耗20000仙玉锁定四条炼化属性";
            } else if (leixing == 1) {
                msg = "消耗25000仙玉锁定四条炼化属性";
            }
        }
    }

    /** 获取锁定值 */
    public int getlock() {
        int lock = 0;
        int size = 0;
        for (int i = 0; i < jLabels.length; i++) {
            if (jLabels[i].getIcon() != null) {
                lock += Math.pow(10, i);
                size++;
            }
        }
        return lock * 10 + size;
    }



    class Gmouslisten implements MouseListener {
        private int p;

        public Gmouslisten(int p) {
            super();
            this.p = p;
        }

        @Override
        public void mouseClicked(MouseEvent e) {
        }

        @Override
        public void mousePressed(MouseEvent e) {
            if (GameClient.lianhua == 0) {
                click(p, jLabels[p].getIcon() == null ? 1 : 0);
            }
        }

        @Override
        public void mouseReleased(MouseEvent e) {
        }

        @Override
        public void mouseEntered(MouseEvent e) {
        }

        @Override
        public void mouseExited(MouseEvent e) {
        }
    }

    public RefineOperBtn getBtnDown() {
        return btnDown;
    }

    public void setBtnDown(RefineOperBtn btnDown) {
        this.btnDown = btnDown;
    }

    public SkillSMSelectOptionJpanel getOptionJpanel() {
        return optionJpanel;
    }

    public void setOptionJpanel(SkillSMSelectOptionJpanel optionJpanel) {
        this.optionJpanel = optionJpanel;
    }

}
