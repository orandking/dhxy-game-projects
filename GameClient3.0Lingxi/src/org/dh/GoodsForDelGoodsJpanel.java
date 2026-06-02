package org.dh;

import org.come.entity.Goodstable;
import org.come.until.CutButtonImage;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

/**
 * 兑换物品
 * 需要要物品的底图修改
 */
public class GoodsForDelGoodsJpanel extends JPanel {
    private JLabel goodsImg;
    private JLabel gooname;
    private GodsForGodMouslisten[] goomouslinte = new GodsForGodMouslisten[9];
    private final GoodsExchangeJpanel goodsExchangeJpanel;

    public GoodsForDelGoodsJpanel(GoodsExchangeJpanel goodsExchangeJpanel) {
        this.goodsExchangeJpanel = goodsExchangeJpanel;
        this.setPreferredSize(new Dimension(400, 85));
        this.setLayout(null);
        this.setOpaque(false);
    }

    public void initGoodMes(GoodsForGoodsBean goodsBean) {
        String[] mesa = goodsBean.getDelte().split("\\|");
        int index = 0;
        for(int i = 0; i < mesa.length; ++i) {
            if (mesa[i].startsWith("D")){
                String[] mesa1 = mesa[i].split("=");
                if (mesa1.length > 1) {
                    goodsExchangeJpanel.getNeedMoney().setText(new DecimalFormat().format(Long.valueOf(mesa1[1])));
                }
                continue;
            }
            mesa[i] = mesa[i].substring(2);
            String[] mesa1 = mesa[i].split("=");
            Goodstable goodstable = this.GetGoodstable(mesa1[0], goodsBean);
            ImageIcon image = CutButtonImage.getImage("img/item/" + goodstable.getSkin() + ".png", 55, 55);//需要要物品的图标大小
            if (goomouslinte[index] != null)goodsExchangeJpanel.getNeedIcons()[index].removeMouseListener(this.goomouslinte[index]);
            this.goomouslinte[index] = new GodsForGodMouslisten(goodstable);
            goodsExchangeJpanel.getNeedIcons()[index].setIcon(image);
            goodsExchangeJpanel.getNeedIcons()[index].addMouseListener(this.goomouslinte[index]);
            goodsExchangeJpanel.getNeedCount()[index].setIcon(CutButtonImage.getImage("inkimg/hongmu/exchange/9_2.png", 20, 20));
            goodsExchangeJpanel.getNeedCountText()[index].setText(mesa1[1]);
            index++;
        }
        for (int i = index; i < 9; i++) {
            goodsExchangeJpanel.getNeedIcons()[index].setIcon(null);
            goodsExchangeJpanel.getNeedIcons()[index].removeMouseListener(this.goomouslinte[index]);
            goodsExchangeJpanel.getNeedCount()[index].setIcon(null);
            goodsExchangeJpanel.getNeedCountText()[index].setText("");
            index++;
        }
    }

    public Goodstable GetGoodstable(String goodis, GoodsForGoodsBean goodsBean) {
        for(int i = 0; i < goodsBean.getDelGoodstables().size(); ++i) {
            String goodsmes = "" + ((Goodstable)goodsBean.getDelGoodstables().get(i)).getGoodsid();
            if (goodsmes.equals(goodis)) {
                return (Goodstable)goodsBean.getDelGoodstables().get(i);
            }
        }

        return null;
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
}
