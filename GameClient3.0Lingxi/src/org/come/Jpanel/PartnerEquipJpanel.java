package org.come.Jpanel;

import java.awt.Dimension;
import java.awt.Graphics;
import java.math.BigDecimal;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.come.entity.Goodstable;
import org.come.entity.Pal;
import org.come.mouslisten.PalEquipListener;
import org.come.until.GoodsListFromServerUntil;

import com.tool.btn.PartnerBtn;
import com.tool.image.ImageMixDeal;
import com.tool.tcpimg.UIUtils;

/**
 * @author HGC<br>
 * @time 2019年12月20日 下午4:08:59<br>
 * @class 类名:PartnerEquipJpanel 伙伴装备面板<br>
 */
public class PartnerEquipJpanel extends JPanel {

    /**
     * 字段名:labEquip 装备栏<br>
     * 字段名:labGoods 物品栏<br>
     */
    private JLabel[] labEquip;// labGoods

//    private JLabel labExpNum;

    /** 字段名:intExp 当前经验长度<br> */
//    private int intExp = 0;

    /** 字段名:btnBreak 突破按钮<br> */
    private PartnerBtn btnEquip;//btnBreak,

    /** 字段名:palEquipListeners 装备栏监听<br> */
    private PalEquipListener[] palEquipListeners;

    public PartnerEquipJpanel() {
        this.setPreferredSize(new Dimension(335, 291));
        setOpaque(false);
        setLayout(null);

        getLabEquip();
        // getLabGoods();
//        getBtnBreak();
//        getLabExpNum();
        getBtnEquip();
    }

    /** 获取伙伴经验 */
    public long palExp(int lvl) {
        return 3000 * (lvl - 20);
    }

    /** 刷新伙伴展示经验 */
//    public void showExpNum(Pal pal) {
//        if (pal == null) {
//            labExpNum.setText("");
//            intExp = 0;
//            btnBreak.setVisible(false);
//            return;
//        }
//        long palExp = palExp(pal.getLvl());
//        // long nowlvlExp = getNowlvlExp(pal.getExp(), pal.getLvl());
//        long nowlvlExp = pal.getExp();
//        labExpNum.setText(nowlvlExp + "/" + palExp);
//        intExp = new BigDecimal(nowlvlExp).divide(new BigDecimal(palExp), 2, BigDecimal.ROUND_DOWN)
//                .multiply(new BigDecimal(257)).intValue();
//        if (intExp > 257) {
//            intExp = 257;
//            int breakLevel = isBreakLevel(pal.getLvl());
//            if (breakLevel > 0) {
//                btnBreak.setVisible(true);
//            } else {
//                btnBreak.setVisible(false);
//            }
//        } else {
//            btnBreak.setVisible(false);
//        }
//    }

    /**
     * 判断是否到达突破等级
     * 
     * @param level
     * @return
     */
    public int isBreakLevel(int level) {
        if (level == 60) {
            return 10;
        } else if (level == 100) {
            return 20;
        } else if (level == 140) {
            return 40;
        } else if (level == 180) {
            return 80;
        }
        return -1;
    }

    /**
     * 初始化伙伴已穿戴装备
     * 
     * @param parts
     *            装备位置=装备物品id|装备位置=装备物品id
     */
    public void ShowEquipArr(Pal pal) {
        clearShowEquipArr();
        if (pal != null) {
            if (pal.getParts() != null && !"".equals(pal.getParts())) {
                String[] split = pal.getParts().split("\\|");
                for (int i = 0; i < split.length; i++) {
                    String[] placeAndEquip = split[i].split("=");
                    showEquip(placeAndEquip[1], placeAndEquip[0]);
                }
            }
        }
    }

    public void clearShowEquipArr() {
        for (int i = 0; i < labEquip.length; i++) {
            labEquip[i].setIcon(null);
            palEquipListeners[i].setRgid(null);
        }
    }

    /**
     * 刷新某个位置的装备
     */
    public void showEquip(String rgid, String place) {
        int parseInt = Integer.parseInt(place);
        if (rgid == null) {
            labEquip[parseInt].setIcon(null);
        } else {
            BigDecimal goodsRgid = new BigDecimal(rgid);
            Goodstable goodstable = GoodsListFromServerUntil.getRgid(goodsRgid);
            labEquip[parseInt].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
            palEquipListeners[parseInt].setRgid(goodsRgid);
        }
    }

    private ImageIcon icon;
//    private ImageIcon iconExp;
 
    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        if (icon == null) {
            icon = new ImageIcon("inkImg/background/S152.png");
        }
        g.drawImage(icon.getImage(), 0, 0, 335, 291, this);

        // GoodsListFromServerUntil.drawPalGoods(217, 21, g);
        if (PartnerTeamJpanel.part != null) {
        	PartnerTeamJpanel.part.draw(g, 70, 187, 0, ImageMixDeal.userimg.getTime());
        }

//        if (iconExp == null) {
//            iconExp = CutButtonImage.getImage("inkImg/background/S154.png", -1, -1);
//        }
//        g.drawImage(iconExp.getImage(), 74, 245, intExp, 22, null);
    }

    public JLabel[] getLabEquip() {
        if (labEquip == null) {
            labEquip = new JLabel[12];
            palEquipListeners = new PalEquipListener[12];
            for (int i = 0; i < labEquip.length; i++) {
                labEquip[i] = new JLabel() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        // TODO Auto-generated method stub
                        if (getIcon() != null) {
                            g.setColor(UIUtils.COLOR_Pack);
                            g.fillRect(0, 0, 49, 49);
                        }
                        super.paintComponent(g);
                    }
                };
                labEquip[i].setOpaque(false);
                palEquipListeners[i] = new PalEquipListener(null);
                labEquip[i].addMouseListener(palEquipListeners[i]);
                labEquip[i].setBounds(165 + i % 3 * 58, 4 + i / 3 * 56, 49, 49);
                this.add(labEquip[i]);
            }
        }
        return labEquip;
    }

    public void setLabEquip(JLabel[] labEquip) {
        this.labEquip = labEquip;
    }

    // public JLabel[] getLabGoods() {
    // if (labGoods == null) {
    // labGoods = new JLabel[21];
    // for (int i = 0; i < labGoods.length; i++) {
    // labGoods[i] = new JLabel();
    // labGoods[i].setBounds(217 + i % 3 * 39, 21 + i / 3 * 40, 38, 39);
    // PalGoodsListener listener = new PalGoodsListener(this, i);
    // labGoods[i].addMouseListener(listener);
    // labGoods[i].setOpaque(false);
    // this.add(labGoods[i]);
    // }
    // }
    // return labGoods;
    // }

    // public void setLabGoods(JLabel[] labGoods) {
    // this.labGoods = labGoods;
    // }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

//    public JLabel getLabExpNum() {
//        if (labExpNum == null) {
//            labExpNum = new JLabel("", SwingConstants.CENTER);
//            labExpNum.setForeground(Color.white);
//            labExpNum.setFont(UIUtils.TEXT_FONT1);
//            labExpNum.setBounds(74, 245, 257, 22);
//            this.add(labExpNum);
//        }
//        return labExpNum;
//    }
//
//    public void setLabExpNum(JLabel labExpNum) {
//        this.labExpNum = labExpNum;
//    }
//
//    public int getIntExp() {
//        return intExp;
//    }
//
//    public void setIntExp(int intExp) {
//        this.intExp = intExp;
//    }
//
//    public PartnerBtn getBtnBreak() {
//        if (btnBreak == null) {
//            btnBreak = new PartnerBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "突破", 8);
//            btnBreak.setBounds(74 + 257 - 34, 245 + 3, 34, 17);
//            btnBreak.setVisible(false);
//            this.add(btnBreak);
//        }
//        return btnBreak;
//    }
//
//    public void setBtnBreak(PartnerBtn btnBreak) {
//        this.btnBreak = btnBreak;
//    }
//
//    public ImageIcon getIconExp() {
//        return iconExp;
//    }
//
//    public void setIconExp(ImageIcon iconExp) {
//        this.iconExp = iconExp;
//    }

    public PartnerBtn getBtnEquip() {
        if (btnEquip == null) {
            btnEquip = new PartnerBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "物品栏", 9);
            btnEquip.setBounds(23, 205, 100, 26);
            this.add(btnEquip);
        }
        return btnEquip;
    }

    public void setBtnEquip(PartnerBtn btnEquip) {
        this.btnEquip = btnEquip;
    }

}
