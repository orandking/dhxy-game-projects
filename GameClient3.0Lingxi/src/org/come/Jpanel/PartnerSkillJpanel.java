package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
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

import org.come.Frame.PartnerJframe;
import org.come.bean.Skill;
import org.come.entity.Pal;
import org.come.model.PalData;
import org.come.until.AnalysisString;
import org.come.until.CutButtonImage;
import org.come.until.SrcollPanelUI;
import org.come.until.UserMessUntil;

import com.tool.btn.PartnerBtn;
import com.tool.role.RoleData;
import com.tool.tcpimg.RichLabel;
import com.tool.tcpimg.UIUtils;

import come.tool.FightingData.FBUtil;

/**
 * @author HGC<br>
 * @time 2019年12月20日 下午4:09:15<br>
 * @class 类名:PartnerSkillJpanel 伙伴技能面板<br>
 */
public class PartnerSkillJpanel extends JPanel {

    /**
     * 字段名:btnDelete 删除技能<br>
     * 字段名:btnUseGoods 使用物品<br>
     */
    private PartnerBtn btnDelete, btnUseGoods;

    private JLabel[] labSkill;

    /**
     * 字段名:richName 技能名称<br>
     * 字段名:richMessage 技能介绍<br>
     */
    private RichLabel richMessage;

    private JScrollPane jScrollPane1,// 天生技能列表滚动条
            jScrollPane2;// 后面学习的技能列表滚动条

    private JList<String> listNaturalskill;// 天生技能列表

    private DefaultListModel<String> modelNaturalskill;// 天生技能列表对象

    public PartnerSkillJpanel() {
        this.setPreferredSize(new Dimension(335, 288));
        setOpaque(false);
        setLayout(null);

        getBtnDelete();
        getLabSkill();
        getBtnUseGoods();
        getLabSkill();
        getRichMessage();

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
        // listNaturalskill.setOpaque(true);
        listNaturalskill.setModel(modelNaturalskill);
        listNaturalskill.setBounds(210, 20, 113, 78);
        this.add(listNaturalskill);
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
                        skillmsg(skill);
                    } else {
                        richMessage.setText(null);
                    }
                }
            }
        });
        // // 天生技能列表滚动条
        // jScrollPane1 = new JScrollPane(listNaturalskill);
        // jScrollPane1.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        // jScrollPane1.getVerticalScrollBar().setUI(new SrcollPanelUI());
        // jScrollPane1.getViewport().setOpaque(false);
        // jScrollPane1.setOpaque(false);
        // jScrollPane1.setBounds(211, 21, 121, 78);
        // jScrollPane1.setBorder(BorderFactory.createEmptyBorder());
        // jScrollPane1.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        // this.add(jScrollPane1);
        // 后面学习的技能列表滚动条
        jScrollPane2 = new JScrollPane(richMessage);
        jScrollPane2.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane2.getVerticalScrollBar().setUI(new SrcollPanelUI());
        jScrollPane2.getVerticalScrollBar().setUnitIncrement(30);
        jScrollPane2.getViewport().setOpaque(false);
        jScrollPane2.setOpaque(false);
        jScrollPane2.setBounds(211, 122, 128, 165);
        jScrollPane2.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane2.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        this.add(jScrollPane2);
    }

    /**
     * 展示天生技能
     */
    public void showBornSkill(int chooseId) {
        // 先将召唤兽面板的天生技能清空
        modelNaturalskill.removeAllElements();
        PalData palData = UserMessUntil.getPalData(chooseId);
        // 判断召唤兽有没有天生技能
        if (palData.getSkill() != null && !palData.getSkill().equals("")) {
            String[] petnaturalskill = palData.getSkill().split("\\|");
            for (int i = 0; i < petnaturalskill.length; i++) {
                Skill skill = UserMessUntil.getSkillBean().getSkillMap().get(petnaturalskill[i]);
                // 将召唤兽技能展示出来
                modelNaturalskill.add(i, skill.getSkillname());
            }
        }
    }

    /**
     * 显示技能描述
     */
    public void skillmsg(Skill skill) {
        richMessage.setText(null);
        if (skill != null) {
            PartnerMainJpanel mainJpanel = PartnerJframe.getPartnerJframe().getPartnerMainJpanel();
            PalData palData = UserMessUntil.getPalData(mainJpanel.getPalDataChooseId());
            Pal pal = RoleData.getRoleData().getPal(palData.getPalId());
            String msg = skill.getRemark();
            int id = Integer.parseInt(skill.getSkillid());
            if (id < 1001 || id > 1100) {
                return;
            }
            int level = Integer.parseInt(skill.getSkilllevel());// 技能等级
            double sv = Double.parseDouble(skill.getGrow());// 技能成长
            double mv = Double.parseDouble(skill.getDielectric());// 耗蓝介质
            double value = Double.parseDouble(skill.getValue());// 介值
            Integer grade = RoleData.getRoleData().getLoginResult().getGrade();
            int lvl = AnalysisString.lvlint(grade);
            double sld = lvl * 150;
            if (sld < 10000) {sld = 10000;}
            else if (sld >= 25000) {sld = 25000;}
            
            String type = id <= 1005 ? "混乱" : id <= 1010 ? "封印" : id <= 1015 ? "昏睡" : id <= 1020 ? "中毒"
                    : id <= 1025 ? "震慑" : id <= 1030 ? "力量" : id <= 1035 ? "抗性" : id <= 1040 ? "加速" : id <= 1045 ? "风"
                            : id <= 1050 ? "雷" : id <= 1055 ? "水" : id <= 1060 ? "火" : id <= 1065 ? "鬼火"
                                    : id <= 1070 ? "三尸虫" : id <= 1075 ? "遗忘" : id <= 1080 ? "smmh" : id <= 1085 ? "霹雳"
                                            : id <= 1090 ? "沧波" : id <= 1095 ? "甘霖" : "扶摇";

            msg = msg.replace("|个数|", FBUtil.geshu(level, (int) sld, type) + "");
            if (id <= 1015 || (id >= 1071 && id <= 1075)) {
                BigDecimal skillhitrate = new BigDecimal(value + sv
                        * new BigDecimal(Math.pow(sld, 0.3)).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
                msg = msg.replace("|几率|", skillhitrate.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
                msg = msg.replace("|回合|", "7");
            } else if (id <= 1020) {
                // 命中概率
                BigDecimal skillhitrate = new BigDecimal(
                        ((double) ((int) ((value + sld * sv / 1000) * 1000)) / 15) * 17);
                msg = msg.replace("|伤害|", level > 3 ? "15" : level > 1 ? "12.5" : "10");
                msg = msg.replace("|几率|", skillhitrate.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
                msg = msg.replace("|回合|", "3");
            } else if (id <= 1040 || (id >= 1076 && id <= 1080)) {
                BigDecimal skillhitrate = new BigDecimal((double) ((int) ((value + sld * sv / 1000) * 1000)) / 10);
                msg = msg.replace("|回合|", "7");
                msg = msg.replace("|伤害|", skillhitrate.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
            } else if (id <= 1065 || id >= 1081) {
                BigDecimal skillhitrate = new BigDecimal((value + sv * (1 + 5 * sld / 5000 * (10 - sld / 5000) / 2))
                        * lvl);
                msg = msg.replace("|伤害|", skillhitrate.intValue() + "");
            } else if (id <= 1070) {
                msg = msg.replace("|伤害|", (int) ((value * lvl + sld * sv / 1000) * 1000) + "");
                msg = msg.replace("|几率|", (int) (value * 100 + (int) (sld / 250)) + "");
            }
            msg = msg.replace("|蓝|", (int) (mv * ((sld / 25000) + 1)) + "");
            richMessage.setText(msg);
            Dimension d = richMessage.computeSize(118);
            richMessage.setSize(d);
            richMessage.setPreferredSize(d);
        }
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

    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        if (icon == null) {
            icon = new ImageIcon("inkImg/background/S151.png");
        }
        g.drawImage(icon.getImage(), 0, 0, 335, 288, this);
    }

    public PartnerBtn getBtnDelete() {
        if (btnDelete == null) {
            btnDelete = new PartnerBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "删除技能", 6);
            btnDelete.setBounds(0, 256, 100, 26);
            this.add(btnDelete);
        }
        return btnDelete;
    }

    public void setBtnDelete(PartnerBtn btnDelete) {
        this.btnDelete = btnDelete;
    }

    public PartnerBtn getBtnUseGoods() {
        if (btnUseGoods == null) {
            btnUseGoods = new PartnerBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "使用物品",
                    7);
            btnUseGoods.setBounds(105, 256, 100, 26);
            this.add(btnUseGoods);
        }
        return btnUseGoods;
    }

    public void setBtnUseGoods(PartnerBtn btnUseGoods) {
        this.btnUseGoods = btnUseGoods;
    }

    public JLabel[] getLabSkill() {
        if (labSkill == null) {
            labSkill = new JLabel[6];
            labSkill[0] = new JLabel();
            labSkill[0].setOpaque(false);
            labSkill[0].setIcon(CutButtonImage.getImage("img/xy2uiimg/111_png.xy2uiimg.wxs_fy.png", 46, 46));
            labSkill[0].setBounds(80, 25, 46, 46);
            this.add(labSkill[0]);
            labSkill[1] = new JLabel();
            labSkill[1].setOpaque(false);
            labSkill[1].setIcon(CutButtonImage.getImage("img/xy2uiimg/111_png.xy2uiimg.wxs_fy.png", 46, 46));
            labSkill[1].setBounds(14, 69, 46, 46);
            this.add(labSkill[1]);
            labSkill[2] = new JLabel();
            labSkill[2].setOpaque(false);
            labSkill[2].setIcon(CutButtonImage.getImage("img/xy2uiimg/111_png.xy2uiimg.wxs_fy.png", 46, 46));
            labSkill[2].setBounds(14, 134, 46, 46);
            this.add(labSkill[2]);
            labSkill[3] = new JLabel();
            labSkill[3].setOpaque(false);
            labSkill[3].setIcon(CutButtonImage.getImage("img/xy2uiimg/111_png.xy2uiimg.wxs_fy.png", 46, 46));
            labSkill[3].setBounds(77, 173, 46, 46);
            this.add(labSkill[3]);
            labSkill[4] = new JLabel();
            labSkill[4].setOpaque(false);
            labSkill[4].setIcon(CutButtonImage.getImage("img/xy2uiimg/111_png.xy2uiimg.wxs_fy.png", 46, 46));
            labSkill[4].setBounds(142, 134, 46, 46);
            this.add(labSkill[4]);
            labSkill[5] = new JLabel();
            labSkill[5].setOpaque(false);
            labSkill[5].setIcon(CutButtonImage.getImage("img/xy2uiimg/111_png.xy2uiimg.wxs_fy.png", 46, 46));
            labSkill[5].setBounds(142, 69, 46, 46);
            this.add(labSkill[5]);
        }
        return labSkill;
    }

    public void setLabSkill(JLabel[] labSkill) {
        this.labSkill = labSkill;
    }

    public RichLabel getRichMessage() {
        if (richMessage == null) {
            richMessage = new RichLabel();
            this.add(richMessage);
        }
        return richMessage;
    }

    public void setRichMessage(RichLabel richMessage) {
        this.richMessage = richMessage;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

}
