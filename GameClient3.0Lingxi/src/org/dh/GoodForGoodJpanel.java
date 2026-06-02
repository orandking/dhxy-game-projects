package org.dh;

import org.come.entity.Goodstable;
import org.come.until.CutButtonImage;
import org.come.until.MessagrFlagUntil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

/**
 * 物品兑换
 */
public class GoodForGoodJpanel extends JPanel {
    private JLabel goodsImg;
    private JLabel gooname;
    private JLabel goodType;
    private JLabel bbackground;
    private JLabel select;
    private GoodsForGoodsBean goodsBean;
    private final GodsForGodMouslisten goomouslinte;

    public Goodstable GetGoodstable(String goodis, GoodsForGoodsBean goodsBean) {
        for(int i = 0; i < goodsBean.getDelGoodstables().size(); ++i) {
            String goodsmes = "" + ((Goodstable)goodsBean.getGetApplyGoods().get(i)).getGoodsid();
            if (goodsmes.equals(goodis)) {
                return (Goodstable)goodsBean.getGetApplyGoods().get(i);
            }
        }

        return null;
    }

    public GoodForGoodJpanel(GoodsForGoodsBean goodsBean) {
        this.setPreferredSize(new Dimension(400, 40));
        this.setLayout(null);
        this.setOpaque(false);
        bbackground = new JLabel();
        bbackground.setBounds(0, 0, 400, 40);
        bbackground.setBackground(new Color(128, 128, 128));
        select = new JLabel();
        select.setBounds(0, 0, 400, 40);
        select.setBackground(new Color(128, 128, 128));
        Goodstable goodstable = (Goodstable)goodsBean.getGetApplyGoods().get(0);
        JLabel background = new JLabel();
        background.setBounds(95, 0, 40, 40);
        ImageIcon backgroundImage = CutButtonImage.getImage("inkimg/hongmu/exchange/9_4.png", 40, 40);
        background.setIcon(backgroundImage);
        this.goodsImg = new JLabel();
        this.goodsImg.setBounds(95, 0, 40, 40);//物品图标坐标
        ImageIcon image = CutButtonImage.getImage("img/item/" + goodstable.getSkin() + ".png", 40, 40);
        this.goodsImg.setIcon(image);
        this.goomouslinte = new GodsForGodMouslisten(goodstable);
        this.goodsImg.addMouseListener(this.goomouslinte);
        this.add(this.goodsImg);
        this.add(background);
        this.gooname = new JLabel(goodsBean.getNameString());
        this.gooname.setBounds(190, 0, 160, 40);
        Font f = new Font("宋体", 0, 12);
        this.gooname.setFont(f);
        this.gooname.setForeground(Color.yellow);
        this.add(this.gooname);
        this.goodType = new JLabel(this.typereturn(goodsBean.getType()));
        this.goodType.setBounds(10, 0, 100, 40);
        this.goodType.setFont(f);
        this.goodType.setForeground(Color.yellow);
        this.add(this.goodType);
        this.add(bbackground);
        addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {

            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
                bbackground.setOpaque(true);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
                bbackground.setOpaque(false);
            }
        });
    }
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage((new ImageIcon("inkImg/hongmu/exchange/12.png")).getImage(), 0, 40, 355, 2, this);
    }
    public String typereturn(Integer typea) {
        if (typea == 4) {
            return "杂货";
        } else if (typea == 1) {
            return "装备";
        } else if (typea == 3) {
            return "珍品";
        } else {
            return typea == 2 ? "宠物" : null;
        }
    }

    public JLabel getGoodsImg() {
        return this.goodsImg;
    }

    public void setGoodsImg(JLabel goodsImg) {
        this.goodsImg = goodsImg;
    }

    public JLabel getGooname() {
        return this.gooname;
    }

    public void setGooname(JLabel gooname) {
        this.gooname = gooname;
    }

    public JLabel getGoodType() {
        return this.goodType;
    }

    public void setGoodType(JLabel goodType) {
        this.goodType = goodType;
    }


    @Override
    public synchronized void addMouseListener(MouseListener l) {
        super.addMouseListener(l);
        goodType.addMouseListener(l);
        gooname.addMouseListener(l);
        goodsImg.addMouseListener(l);
        select.addMouseListener(l);
        bbackground.addMouseListener(l);
    }
}
