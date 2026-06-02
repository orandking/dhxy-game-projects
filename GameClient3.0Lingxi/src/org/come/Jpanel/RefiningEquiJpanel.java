package org.come.Jpanel;

import java.awt.Dimension;
import java.awt.Graphics;
import java.math.BigDecimal;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.come.entity.Goodstable;
import org.come.mouslisten.RefinersMouslisten;
import org.come.until.CutButtonImage;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.RefiningUtil;
import org.come.until.Util;

import com.tool.btn.RefineOperBtn;
import com.tool.btn.goodbtn;
import com.tool.tcpimg.UIUtils;

public class RefiningEquiJpanel extends JPanel {

    public BigDecimal money = new BigDecimal(100000);// 消耗金钱
    private RefineOperBtn workshopBtn;// 炼化装备按钮

    // private JLabel labZfz,// 作坊主
    // labDw,// 段位
    // labDj,// 等级
    // labKsc,// 可生产
    // labSld,// 熟练度
    // labCj;// 成就
    public Goodstable[] goods = new Goodstable[6];
    private JLabel[] labGoods = new JLabel[6];

    public JLabel[] GoodsListLabel = new JLabel[24]; // 用来存放24个物品表格
    // 放置4个背包切换按钮
    private goodbtn[] btnrights;

    // private JComboBox<String> comboBox;
    public RefiningEquiJpanel() {
        this.setPreferredSize(new Dimension(536, 542));
        this.setLayout(null);
        this.setOpaque(false);

        // 炼化装备按钮
        workshopBtn = new RefineOperBtn("inkImg/button/50.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY14, this, 0,
                "?");
        workshopBtn.setBounds(441, 125, 80, 26);
        this.add(workshopBtn);

        for (int i = 0; i < 6; i++) {
            int row = i % 3;
            int col = i / 3;
            labGoods[i] = new JLabel();
            labGoods[i].addMouseListener(new RefinersMouslisten(this, 24 + i));
            labGoods[i].setBounds(250 + row * 67, 79 + col * 65, 54, 51);
            this.add(labGoods[i]);
        }

        // Font font = new Font("宋体", 0, 14);
        // Color color = new Color(187, 165, 75);
        // // 作坊主
        // labZfz = new JLabel();
        // labZfz.setBounds(88, 312, 96, 14);
        // labZfz.setForeground(color);
        // labZfz.setFont(font);
        // this.add(labZfz);
        // // 段位
        // labDw = new JLabel();
        // labDw.setBounds(88, 344, 96, 14);
        // labDw.setForeground(color);
        // labDw.setFont(font);
        // this.add(labDw);
        // // 等级
        // labDj = new JLabel();
        // labDj.setBounds(88, 376, 96, 14);
        // labDj.setForeground(color);
        // labDj.setFont(font);
        // this.add(labDj);
        // // 可生产
        // labKsc = new JLabel();
        // labKsc.setBounds(88, 408, 96, 14);
        // labKsc.setForeground(color);
        // labKsc.setFont(font);
        // this.add(labKsc);
        // // 熟练度
        // labSld = new JLabel();
        // labSld.setBounds(88, 440, 96, 14);
        // labSld.setForeground(color);
        // labSld.setFont(font);
        // this.add(labSld);
        // // 成就
        // labCj = new JLabel();
        // labCj.setBounds(88, 472, 96, 14);
        // labCj.setForeground(color);
        // labCj.setFont(font);
        // this.add(labCj);

        // comboBox=new JComboBox<String>();
        // comboBox.addItem("炼化装备");
        // comboBox.addItem("炼化仙器");
        // comboBox.addItem("炼化神兵");
        // comboBox.setBounds(345, 72, 141, 20);
        // this.add(comboBox);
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
            boolean a = true;
            if (good != null && good.getType() >= 497 && good.getType() <= 499) {
                int i = 1;
                if (good.getType() == 497) {
                    i = 1;
                } else if (good.getType() == 499) {
                    i = 2;
                } else if (good.getType() == 498) {
                    i = 3;
                }
                if (goods[i] == null) {
                    change(good, i);
                    a = false;
                } else if (goods[i].getType() != good.getType()) {
                    change(good, i);
                    a = false;
                }
            }
            if (a) {
                for (int i = 0; i < goods.length; i++) {
                    if (goods[i] == null) {
                        change(good, i);
                        break;
                    }
                }
            }
        } else {
            change(null, path - 24);
        }
        String v = RefiningUtil.detection(goods, type);
        if (!workshopBtn.getText().equals(v)) {
        	workshopBtn.setFont(UIUtils.TEXT_HY14);
            workshopBtn.setText(v);
        }
    }

    /** 切换指定位置 */
    public void change(Goodstable good, int path) {
        goods[path] = good;
        if (good != null) {
            labGoods[path].setIcon(GoodsListFromServerUntil.imgpathAdaptive(good.getSkin(),49,49));
        } else {
            labGoods[path].setIcon(null);
        }
    }
    /**重置物品*/
    public void ResetGood(Goodstable good) {
    	for (int i = 0; i < goods.length; i++) {
			if (goods[i]!=null&&goods[i].getRgid().compareTo(good.getRgid())==0) {
				if (good.getUsetime()<=0) {
					goods[i]=null;
					labGoods[i].setIcon(null);
				}else {
					goods[i]=good;
					labGoods[i].setIcon(GoodsListFromServerUntil.imgpathAdaptive(good.getSkin(),49,49));					
				}
				String v = RefiningUtil.detection(goods, type);
		        if (!workshopBtn.getText().equals(v)) {
		            workshopBtn.setText(v);
		        }
				break;
			}
		}
    }
    /** 1炼化装备 2炼化配饰 */
    private int type = 1;

    /** 切换界面 */
    public void changeFrom(int type) {
        if (this.type == type) {
            return;
        }
        for (int i = 0; i < goods.length; i++) {
            change(null, i);
        }
        this.type = type;
        this.icon2 = null;
    }

    private ImageIcon icon;
    private ImageIcon icon2;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null)
            icon = CutButtonImage.getImage("inkImg/background/89.png", -1, -1);
        if (icon2 == null) {
            icon2 = new ImageIcon("inkImg/background/88.png");
        }
        // 背景
        g.drawImage(icon.getImage(), 0, 0, this);
        g.drawImage(icon2.getImage(), 214, 55, this);
        // 画物品的图片和数量
        GoodsListFromServerUntil.draw(g, 218, 287);
        // 画现金
        Util.drawMoney(g, 322, 231);
        // 画消耗金钱
        if (money != null)
            Util.drawPrice(g, money, 322, 258);
    }

    public JLabel[] getGoodsListLabel() {
        return GoodsListLabel;
    }

    public void setGoodsListLabel(JLabel[] goodsListLabel) {
        GoodsListLabel = goodsListLabel;
    }

    public goodbtn[] getBtnrights() {
        return btnrights;
    }

    public void setBtnrights(goodbtn[] btnrights) {
        this.btnrights = btnrights;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

}
