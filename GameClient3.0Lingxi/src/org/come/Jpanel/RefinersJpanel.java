package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.math.BigDecimal;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.come.entity.Goodstable;
import org.come.mouslisten.RefinersMouslisten;
import org.come.until.CutButtonImage;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.Goodtype;
import org.come.until.Util;

import com.tool.btn.RefineOperBtn;
import com.tool.btn.goodbtn;
import com.tool.tcpimg.UIUtils;

/**
 * @author Administrator 炼器
 */
public class RefinersJpanel extends JPanel {

    public BigDecimal money = new BigDecimal(100000);// 消耗金钱
    private RefineOperBtn workshopBtn;// 炼器按钮

    private JLabel labOwner,// 作坊主
            labSegment,// 段位
            labLevel,// 等级
            labShulian,// 熟练度
            labAchieve;// 成就

    public JLabel[] labMark = new JLabel[5];// 放置炼化装备以及炼化材料
    public Goodstable[] goods = new Goodstable[5];
    public JLabel[] GoodsListLabel = new JLabel[24]; // 用来存放24个物品表格
    // 放置4个背包切换按钮
    private goodbtn[] btnrights;

    public RefinersJpanel() {
        this.setPreferredSize(new Dimension(562, 520));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);
        // 炼器按钮
        workshopBtn = new RefineOperBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, this, 0,
                "?");
        workshopBtn.setBounds(448, 125, 60, 26);
        this.add(workshopBtn);
        // 放置炼化装备以及炼化材料
        for (int i = 0; i < 5; i++) {
            labMark[i] = new JLabel();
            if (i == 4) {
                labMark[i].setBounds(385, 112, 53, 51);
            } else {
                int row = i % 2;
                int col = i / 2;
                labMark[i].setBounds(250 + row * 67, 79 + col * 65, 53, 51);
            }
            labMark[i].addMouseListener(new RefinersMouslisten(this, i + 24));
            this.add(labMark[i]);
        }
        Font font = new Font("宋体", 0, 14);
        Color color = new Color(187, 165, 75);
        // 作坊主
        labOwner = new JLabel();
        labOwner.setBounds(88, 312, 96, 14);
        labOwner.setForeground(color);
        labOwner.setFont(font);
        this.add(labOwner);
        // 段位
        labSegment = new JLabel();
        labSegment.setBounds(88, 344, 96, 14);
        labSegment.setForeground(color);
        labSegment.setFont(font);
        this.add(labSegment);
        // 等级
        labLevel = new JLabel();
        labLevel.setBounds(88, 376, 96, 14);
        labLevel.setForeground(color);
        labLevel.setFont(font);
        this.add(labLevel);
        // 熟练度
        labShulian = new JLabel();
        labShulian.setBounds(88, 408, 96, 14);
        labShulian.setForeground(color);
        labShulian.setFont(font);
        this.add(labShulian);
        // 成就
        labAchieve = new JLabel();
        labAchieve.setBounds(88, 440, 96, 14);
        labAchieve.setForeground(color);
        labAchieve.setFont(font);
        this.add(labAchieve);
        // 存放物品的表格1~24
        for (int i = 0; i < 24; i++) {
            int row = i % 6;
            int col = i / 6;
            GoodsListLabel[i] = new JLabel();
            GoodsListLabel[i].addMouseListener(new RefinersMouslisten(this, i));
            GoodsListLabel[i].setBounds(218 + row * 51, 277 + col * 51, 49, 49);
            this.add(GoodsListLabel[i]);
        }
        // 背包四个页数的按钮
        btnrights = new goodbtn[6];
        for (int i = 0; i < btnrights.length; i++) {
            btnrights[i] = new goodbtn("inkImg/button/40-" + (i+1) + ".png", 0, this, i);
            btnrights[i].setBounds(524, 284 + i * 35, 39, 31);
            this.add(btnrights[i]);
        }
    }

    /** 点击good */
    public void ClickGood(Goodstable good, int path) {
        if (path < 24) {
            if (Goodtype.Weapons(good.getType())) {
                change(good, 0);
            } else {
                if (good.getType() == 505 || good.getType() == 507) {
                    path = vacantGood();
                    if (path > 0) {
                        change(good, path);
                    }
                }
            }
        } else {
            change(null, path - 24);
        }
        String v = detection();
        if (!workshopBtn.getText().equals(v)) {
            workshopBtn.setText(v);
        }
    }
    /**重置物品*/
    public void ResetGood(Goodstable good) {
    	for (int i = 0; i < goods.length; i++) {
			if (goods[i]!=null&&goods[i].getRgid().compareTo(good.getRgid())==0) {
				if (good.getUsetime()<=0) {
					goods[i]=null;
					labMark[i].setIcon(null);
				}else {
					goods[i]=good;
					labMark[i].setIcon(GoodsListFromServerUntil.imgpathAdaptive(good.getSkin(),49,49));					
				}
				String v = detection();
				if (!workshopBtn.getText().equals(v)) {
		            workshopBtn.setText(v);
		        }
				break;
			}
		}
    }
    /** 检测公式 */
    public String detection() {
        // 检测是否是清除炼器
        int path = vacantGood();
        if (path == 0) {
            return "?";
        }
        Goodstable good = goods[0];
        if (!Goodtype.Weapons(good.getType())) {
            return "?";
        }
        if (path == 1) {
            if (good.getValue().indexOf("炼器属性") != -1) {
                return "清除";
            }
        } else if (path == 2) {
            if (goods[1].getType() == 505) {// 505
                return "开光";
            }
        } else if (path == 4) {
            if (goods[1].getType() == 507 || goods[2].getType() == 507 || goods[3].getType() == 507) {// 507
                return "炼器";
            }
        }
        return "?";
    }

    /** 切换指定位置 */
    public void change(Goodstable good, int path) {
        goods[path] = good;
        if (good != null) {
            labMark[path].setIcon(GoodsListFromServerUntil.imgpathAdaptive(good.getSkin(),49,49));
        } else {
            labMark[path].setIcon(null);
        }
    }

    /** 返回空余位置 */
    public int vacantGood() {
        for (int i = 0; i < goods.length; i++) {
            if (goods[i] == null) {
                return i;
            }
        }
        return -1;
    }

    private ImageIcon icon;
    private ImageIcon iconSixGoods;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null)
            icon = CutButtonImage.getImage("inkImg/background/89.png", -1, -1);
        // 背景
        g.drawImage(icon.getImage(), 0, 0, this);
        if (iconSixGoods == null)
            iconSixGoods = new ImageIcon("inkImg/background/90.png");

        g.drawImage(iconSixGoods.getImage(), 214, 55, this);
        // 画物品的图片和数量
        GoodsListFromServerUntil.draw(g, 218, 287);
        // 画现金
        Util.drawMoney(g, 322, 231);
        // 画消耗金钱
        if (money != null)
            Util.drawPrice(g, money, 322, 258);

    }

    public goodbtn[] getBtnrights() {
        return btnrights;
    }

    public void setBtnrights(goodbtn[] btnrights) {
        this.btnrights = btnrights;
    }

}
