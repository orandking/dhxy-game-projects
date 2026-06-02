package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.math.BigDecimal;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.come.entity.Goodstable;
import org.come.gltools.HuanPiConfig;
import org.come.model.Lingbao;
import org.come.mouslisten.LingFaFuSkill;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserData;

import com.tool.btn.LingbaoPagingBtn;
import com.tool.role.ExpUtil;
import com.tool.role.RoleLingFa;
import com.tool.tcpimg.ChatBox;
import com.tool.tcpimg.UIUtils;

public class LingbaoAttributeJpanel extends JPanel {

    private JLabel labLingbao,// 放置灵宝图片
            labQuality,// 品质
            labCurrentlel,// 目前等级
            // labUpgradepath,// 升级道行
            labAttribute,// 属性
            labResistance;// 抗性

    private LingbaoPagingBtn btnLock,// 解锁按钮
            btnUnlock,// 加锁按钮
            btnDelete,// 删除按钮
            btnBreak,// 突破按钮
            btnTransformation// 转换按钮
            // ,btnLast1,// 灵宝上一页按钮
            // btnNext1,// 灵宝下一页按钮
            // btnLast2,// 法宝上一页按钮
            // btnNext2// 法宝下一页按钮
            ;
    private JLabel[] RuneListLabel = new JLabel[5];// 用来存放5个符石表格
    private JLabel[] SkillsListLabel = new JLabel[5];// 用来存放5个技能表格

    // private JLabel[] LingbaoListLabel = new JLabel[8];// 用来存放8个灵宝表格
    // private JLabel[] MagicListLabel = new JLabel[8];// 用来存放8个法宝表格

    private int Flag = 0, Flag1 = 0;
    private int count = 1, count1 = 1;

    private ChatBox box;

    // 符石和技能需要用的展示信息
    private ChatBox zsbox;
    // 展示的位置大小
    private int boxx;
    private int boxy;
    private int boxw;
    private int boxh;

    public LingbaoAttributeJpanel() {

        box = new ChatBox();
        zsbox = new ChatBox();
        this.setPreferredSize(new Dimension(440, 295));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);

        // 品质
        labQuality = new JLabel();
        labQuality.setBounds(102, 186, 64, 17);
        labQuality.setForeground(Color.ORANGE);
        labQuality.setFont(new Font("微软雅黑", 0, 12));
        // labQuality.setText("4544856");
        this.add(labQuality);

        // 目前等级
        labCurrentlel = new JLabel();
        labCurrentlel.setBounds(113, 217, 71, 16);
        labCurrentlel.setForeground(Color.WHITE);
        labCurrentlel.setFont(new Font("微软雅黑", 0, 14));
        this.add(labCurrentlel);

        // // 升级道行
        // labUpgradepath = new JLabel();
        // labUpgradepath.setBounds(162, 192, 68, 7);
        // this.add(labUpgradepath);

        // 放置灵宝图片
        labLingbao = new JLabel();
        labLingbao.setBounds(90, 97, 134, 154);
        this.add(labLingbao);

        // 解锁按钮
        btnLock = new LingbaoPagingBtn("inkImg/button/57.png", 1, 9, null);
        btnLock.setBounds(74, 164, 18, 18);
        this.add(btnLock);

        // 加锁按钮
        btnUnlock = new LingbaoPagingBtn("inkImg/button/56.png", 1, 8, null);
        btnUnlock.setBounds(94, 164, 18, 18);
        this.add(btnUnlock);

        // 删除按钮
        btnDelete = new LingbaoPagingBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, 5,
                "删除");
        btnDelete.setBounds(45, 261, 60, 26);
        this.add(btnDelete);

        // 突破按钮
        btnBreak = new LingbaoPagingBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, 10,
                "突破");
        btnBreak.setBounds(110, 261, 60, 26);
        this.add(btnBreak);

        // 转换按钮
        btnTransformation = new LingbaoPagingBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, 4,
                "转换");
        btnTransformation.setBounds(393, 129, 34, 17);
        this.add(btnTransformation);

        // 属性
        labAttribute = new JLabel();
        labAttribute.setBounds(229, 44, 197, 77);
        this.add(labAttribute);

        // 抗性
        labResistance = new JLabel();
        labResistance.setBounds(275, 129, 116, 16);
        labResistance.setForeground(Color.YELLOW);
        labResistance.setFont(new Font("微软雅黑", 0, 14));
        // labResistance.setText("4544856");
        this.add(labResistance);

        // 用来存放5个符石表格
        // 用来存放5个技能表格
        for (int i = 0; i < 5; i++) {
            RuneListLabel[i] = new JLabel();
            RuneListLabel[i].addMouseListener(new LingFaFuSkill(true, i));
            RuneListLabel[i].setIcon(fushiimg);
            SkillsListLabel[i] = new JLabel();
            SkillsListLabel[i].addMouseListener(new LingFaFuSkill(false, i));
            SkillsListLabel[i].setIcon(skillimg);
            if ((Flag < 5) && (count == 1)) {
                if (i == 4) {
                    RuneListLabel[i].setBounds(242 + Flag * 37, 180, 30, 30);
                } else {
                    RuneListLabel[i].setBounds(241 + Flag * 37, 180, 30, 30);
                }
                SkillsListLabel[i].setBounds(238 + Flag * 39, 251, 28, 28);
                Flag++;// 用来标记行
                this.add(RuneListLabel[i]);
                this.add(SkillsListLabel[i]);
            }
        }
        // // 灵宝上一页按钮
        // btnLast1 = new
        // LingbaoPagingBtn("img/xy2uiimg/29_png.button.btn_8.png", 1, 0, null);
        // btnLast1.setBounds(215, 449, 20, 21);
        // this.add(btnLast1);
        //
        // // 灵宝下一页按钮
        // btnNext1 = new
        // LingbaoPagingBtn("img/xy2uiimg/36_png.button.btn_7.png", 1, 1, null);
        // btnNext1.setBounds(235, 449, 20, 21);
        // this.add(btnNext1);
        //
        // // 法宝上一页按钮
        // btnLast2 = new
        // LingbaoPagingBtn("img/xy2uiimg/29_png.button.btn_8.png", 1, 2, null);
        // btnLast2.setBounds(447, 449, 20, 21);
        // this.add(btnLast2);
        //
        // // 法宝下一页按钮
        // btnNext2 = new
        // LingbaoPagingBtn("img/xy2uiimg/36_png.button.btn_7.png", 1, 3, null);
        // btnNext2.setBounds(467, 449, 20, 21);
        // this.add(btnNext2);
        //
        // // 存放灵宝的表格1~8
        // // 存放法宝的表格1~8
        // for (int i = 0; i < 8; i++) {
        // LingbaoListLabel[i] = new JLabel();
        // MagicListLabel[i] = new JLabel();
        // if ((Flag1 < 4) && (count1 == 1)) {
        // LingbaoListLabel[i].setBounds(48 + Flag1 * 51, 346, 48, 48);
        // LingbaoListLabel[i].addMouseListener(new LingFaFanYeMouslisten(true,
        // i));
        //
        // MagicListLabel[i].setBounds(282 + Flag1 * 51, 346, 48, 48);
        // MagicListLabel[i].addMouseListener(new LingFaFanYeMouslisten(false,
        // i));
        // ;
        //
        // Flag1++;// 用来标记行
        // this.add(LingbaoListLabel[i]);
        // this.add(MagicListLabel[i]);
        //
        // }
        // if ((Flag1 < 4) && (count1 == 2)) {
        // LingbaoListLabel[i].setBounds(48 + Flag1 * 51, 397, 48, 48);
        // LingbaoListLabel[i].addMouseListener(new LingFaFanYeMouslisten(true,
        // i));
        //
        // MagicListLabel[i].setBounds(282 + Flag1 * 51, 397, 48, 48);
        // MagicListLabel[i].addMouseListener(new LingFaFanYeMouslisten(false,
        // i));
        // ;
        //
        // Flag1++;// 用来标记行
        // this.add(LingbaoListLabel[i]);
        // this.add(MagicListLabel[i]);
        // } else if (Flag1 == 4) {
        // Flag1 = 0;
        // count1++;
        // }
        // }

    }

    /**
     * 灵宝点击属性展示
     */
    public void shuxingzhanshi(Lingbao lingbao) {
        // 先判断开启了几个格子
        if (lingbao != null) {
            lingimg = RoleLingFa.lingbaoimg(lingbao.getSkin(), -1, -1);
            // 符石开启数
            for (int i = 0; i < 5; i++) {
                if (lingbao.getFusum() > i) {
                    RuneListLabel[i].setIcon(null);
                } else {
                    RuneListLabel[i].setIcon(fuskillopen(true));
                }
            }
            // 根据符石数贴图
            if (lingbao.getFushis() != null && !lingbao.getFushis().equals("")) {
                String[] v = lingbao.getFushis().split("\\|");
                for (int i = 0; i < v.length; i++) {
                    Goodstable goodstable = GoodsListFromServerUntil.fushis.get(new BigDecimal(Long.parseLong(v[i])));
                    if (goodstable != null) {
                        ImageIcon imageIcon = new ImageIcon("img/lingbao/msg/" + goodstable.getSkin() + ".png");
                        RuneListLabel[i].setIcon(imageIcon);
                    }
                }
            }
            // 技能开启数
            for (int i = 0; i < 5; i++) {
                if (lingbao.getSkillsum() > i) {
                    SkillsListLabel[i].setIcon(skillimgopen);
                } else {
                    SkillsListLabel[i].setIcon(fuskillopen(false));
                }
            }
            // 根据技能数贴图
            String[] v = null;
            if (lingbao.getSkills() != null) {
                v = lingbao.getSkills().split("\\|");
            }
            if (v != null) {
                for (int i = 0; i < v.length; i++) {
                    ImageIcon imageIcon = skillskin(v[i].split("=")[0]);
                    imageIcon.setImage(imageIcon.getImage().getScaledInstance(33, 33, Image.SCALE_DEFAULT));
                    SkillsListLabel[i].setIcon(imageIcon);
                }
            }
            // 显示品质等级 道行 附加抗性
            labQuality.setText(lingbao.getBaoquality());
            labCurrentlel.setText(lingbao.getLingbaolvl() + "级");
            int size = (int) (lingbao.getLingbaoexe().doubleValue() / ExpUtil.LFExp(lingbao.getLingbaolvl().intValue()) * 65);
            if (size > 65) {
                size = 65;
            }
            s = size / 10;
            w = size % 10;
            labResistance.setText(lingbao.getKangxing());
            box = new ChatBox();
            // 契合度 活跃度
            // 速度 援助
            // 回复 落宝
            // 伤害 抗落宝 #G绿色 #W白色
            box.addText("#G契合度" + lingbao.getLingbaoqihe() + " 活跃度" + lingbao.hyz() + "#W(" + lingbao.getBaoactive()
                    + ")", 210);
            box.addText(
                    "#G速度" + lingbao.spz() + "#W(" + lingbao.getBaospeed() + ")" + " #G援助"
                            + UserData.xiaoshu(lingbao.zyz() * 100) + "#W("
                            + UserData.xiaoshu(lingbao.getAssistance() * 100) + ")", 195);
            box.addText(
                    "#G回复" + UserData.xiaoshu(lingbao.replyz() * 100) + "#W("
                            + UserData.xiaoshu(Double.parseDouble(lingbao.getBaoreply()) * 100) + ")" + " #G落宝"
                            + UserData.xiaoshu(lingbao.shotz() * 100) + "#W("
                            + UserData.xiaoshu(lingbao.getBaoshot() * 100) + ")", 195);
            box.addText(
                    "#G伤害" + UserData.xiaoshu(lingbao.apz() * 100) + "#W("
                            + UserData.xiaoshu(Double.parseDouble(lingbao.getBaoap()) * 100) + ")" + " #G抗落宝"
                            + UserData.xiaoshu(lingbao.resistshopz() * 100) + "#W("
                            + UserData.xiaoshu(lingbao.getResistshop() * 100) + ")", 195);

        } else {
            lingimg = null;
            box.removemsg();// 符石开启数
            for (int i = 0; i < 5; i++) {
                RuneListLabel[i].setIcon(fuskillopen(true));
                SkillsListLabel[i].setIcon(fuskillopen(false));
            }
        }
    }

    /**
     * true=符石 获取符石技能未开启的图像
     */
    public ImageIcon fuskillopen(boolean type) {
        if (type)
            return fushiimg;
        return skillimg;
    }

    // 符石锁
    private ImageIcon fushiimg = new ImageIcon("img/lingbao/msg/圆封.png");
    // 技能锁
    private ImageIcon skillimg = new ImageIcon("img/lingbao/msg/封.png");
    // 技能开
    private ImageIcon skillimgopen = new ImageIcon("img/lingbao/msg/开.png");

    /**
     * 获取技能皮肤
     */
    public ImageIcon skillskin(String skin) {
        return new ImageIcon("img/lingbao/skill/" + skin + ".png");
    }

    private ImageIcon icon;
    private ImageIcon lingimg;
    private ImageIcon dian = new ImageIcon("inkImg/background/80.png");
    private int s = 0;// 5
    private int w = 0;

    // 灵宝升级刷新
    public void sj(Lingbao lingbao) {
        if (lingbao == null) {
            return;
        }
        Lingbao lingbao2 = RoleLingFa.getRoleLingFa().getChoseBao();
        if (lingbao2 == lingbao) {
            labCurrentlel.setText(lingbao.getLingbaolvl() + "级");
            int size = (int) (lingbao.getLingbaoexe().doubleValue() / ExpUtil.LFExp(lingbao.getLingbaolvl().intValue()) * 65);
            if (size > 65) {
                size = 65;
            }
            s = size / 10;
            w = size % 10;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null)
            icon = new ImageIcon("inkImg/background/78.png");
        if(HuanPiConfig.pifuType==1){
            g.drawImage(icon.getImage(), 0, 0, 440, 295, this);
            if (lingimg != null) {
                // for (int i = 0; i < s; i++) {
                // g.drawImage(dian.getImage(), 162 + 10 * i, 242, 10, 3, null);
                // }
                g.drawImage(dian.getImage(), 113, 242, s * 10 + w, 7, null);
                g.drawImage(lingimg.getImage(), 60, 52, 100, 100, this);
                Graphics g2 = g.create(229, 44, box.getWidth(), box.getHeight());
                box.paint(g2);
                g2.dispose();
                Graphics g3 = g.create(boxx, boxy, boxw, boxh);
                zsbox.paint(g3);
                g3.dispose();
            }
        }else{
            g.drawImage(icon.getImage(), 1, 0, 440, 295, this);
            if (this.lingimg != null) {
                for(int i = 0; i < this.s; ++i) {
                    g.drawImage(this.dian.getImage(), 162 + 10 * i, 292, 10, 3, null);
                }
                g.drawImage(this.dian.getImage(), 162 + this.s * 10, 292, this.w, 3, null);
                g.drawImage(this.lingimg.getImage(), 60, 52, 100, 100, this);
                Graphics g2 = g.create(230, 42, this.box.getWidth(), this.box.getHeight());
                this.box.paint(g2);
                g2.dispose();
                Graphics g3 = g.create(this.boxx, this.boxy, this.boxw, this.boxh);
                this.zsbox.paint(g3);
                g3.dispose();
            }
        }

        // RoleLingFa.getRoleLingFa().drawL(g, 48, 346);
        // RoleLingFa.getRoleLingFa().drawF(g, 282, 346);
    }

    /**
     * 画出技能展示信息 true 为擅长信息
     * 
     * @return
     */
    public void zsskill(String v, boolean type, int x, int y) {
        zsbox.removemsg();
        String[] vs = v.split("=");
        zsbox.addText("#W" + vs[0], 250);
        zsbox.addText("#Y【组合技能】: " + vs[1] + "人合技", 250);
        zsbox.addText("#Y【组合类型】: 攻击类", 250);
        if (type) {
            zsbox.addText("#Y【目标数量】: " + (Integer.parseInt(vs[1]) + 1), 250);
        } else {
            zsbox.addText("#Y【目标数量】: " + vs[1], 250);
        }
        zsbox.addText("#G目标剩余法量越低伤害越高", 250);

        boxw = zsbox.getWidth();
        boxh = zsbox.getHeight();

        boxx = x - zsbox.getWidth() / 2;
        boxy = y - boxh - 5;

    }

    /**
     * 画出符石展示信息
     * 
     * @return
     */
    public void zsfs(Goodstable goodstable) {
        zsbox.removemsg();
        boxx = 0;
        boxy = 0;
        boxw = 0;
        boxh = 0;
    }

    /**
     * 取消展示信息
     */
    public void removemsg() {
        zsbox.removemsg();
    }

    public JLabel getLabLingbao() {
        return labLingbao;
    }

    public void setLabLingbao(JLabel labLingbao) {
        this.labLingbao = labLingbao;
    }

    public JLabel getLabQuality() {
        return labQuality;
    }

    public void setLabQuality(JLabel labQuality) {
        this.labQuality = labQuality;
    }

    public JLabel getLabCurrentlel() {
        return labCurrentlel;
    }

    public void setLabCurrentlel(JLabel labCurrentlel) {
        this.labCurrentlel = labCurrentlel;
    }

    // public JLabel getLabUpgradepath() {
    // return labUpgradepath;
    // }
    //
    // public void setLabUpgradepath(JLabel labUpgradepath) {
    // this.labUpgradepath = labUpgradepath;
    // }

    public JLabel getLabAttribute() {
        return labAttribute;
    }

    public void setLabAttribute(JLabel labAttribute) {
        this.labAttribute = labAttribute;
    }

    public JLabel getLabResistance() {
        return labResistance;
    }

    public void setLabResistance(JLabel labResistance) {
        this.labResistance = labResistance;
    }

    public JLabel[] getRuneListLabel() {
        return RuneListLabel;
    }

    public void setRuneListLabel(JLabel[] runeListLabel) {
        RuneListLabel = runeListLabel;
    }

    public JLabel[] getSkillsListLabel() {
        return SkillsListLabel;
    }

    public void setSkillsListLabel(JLabel[] skillsListLabel) {
        SkillsListLabel = skillsListLabel;
    }

    public ChatBox getZsbox() {
        return zsbox;
    }

    public void setZsbox(ChatBox zsbox) {
        this.zsbox = zsbox;
    }

    public LingbaoPagingBtn getBtnLock() {
        return btnLock;
    }

    public void setBtnLock(LingbaoPagingBtn btnLock) {
        this.btnLock = btnLock;
    }

    public LingbaoPagingBtn getBtnUnlock() {
        return btnUnlock;
    }

    public void setBtnUnlock(LingbaoPagingBtn btnUnlock) {
        this.btnUnlock = btnUnlock;
    }

    public LingbaoPagingBtn getBtnDelete() {
        return btnDelete;
    }

    public void setBtnDelete(LingbaoPagingBtn btnDelete) {
        this.btnDelete = btnDelete;
    }

    public LingbaoPagingBtn getBtnBreak() {
        return btnBreak;
    }

    public void setBtnBreak(LingbaoPagingBtn btnBreak) {
        this.btnBreak = btnBreak;
    }

    public LingbaoPagingBtn getBtnTransformation() {
        return btnTransformation;
    }

    public void setBtnTransformation(LingbaoPagingBtn btnTransformation) {
        this.btnTransformation = btnTransformation;
    }

    public int getFlag() {
        return Flag;
    }

    public void setFlag(int flag) {
        Flag = flag;
    }

    public int getFlag1() {
        return Flag1;
    }

    public void setFlag1(int flag1) {
        Flag1 = flag1;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public int getCount1() {
        return count1;
    }

    public void setCount1(int count1) {
        this.count1 = count1;
    }

    public ChatBox getBox() {
        return box;
    }

    public void setBox(ChatBox box) {
        this.box = box;
    }

    public int getBoxx() {
        return boxx;
    }

    public void setBoxx(int boxx) {
        this.boxx = boxx;
    }

    public int getBoxy() {
        return boxy;
    }

    public void setBoxy(int boxy) {
        this.boxy = boxy;
    }

    public int getBoxw() {
        return boxw;
    }

    public void setBoxw(int boxw) {
        this.boxw = boxw;
    }

    public int getBoxh() {
        return boxh;
    }

    public void setBoxh(int boxh) {
        this.boxh = boxh;
    }

    public ImageIcon getFushiimg() {
        return fushiimg;
    }

    public void setFushiimg(ImageIcon fushiimg) {
        this.fushiimg = fushiimg;
    }

    public ImageIcon getSkillimg() {
        return skillimg;
    }

    public void setSkillimg(ImageIcon skillimg) {
        this.skillimg = skillimg;
    }

    public ImageIcon getSkillimgopen() {
        return skillimgopen;
    }

    public void setSkillimgopen(ImageIcon skillimgopen) {
        this.skillimgopen = skillimgopen;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public ImageIcon getLingimg() {
        return lingimg;
    }

    public void setLingimg(ImageIcon lingimg) {
        this.lingimg = lingimg;
    }

    public ImageIcon getDian() {
        return dian;
    }

    public void setDian(ImageIcon dian) {
        this.dian = dian;
    }

    public int getS() {
        return s;
    }

    public void setS(int s) {
        this.s = s;
    }

    public int getW() {
        return w;
    }

    public void setW(int w) {
        this.w = w;
    }
}
