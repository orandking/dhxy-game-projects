package org.dh;

import org.come.entity.Goodstable;
import org.come.until.CutButtonImage;
import org.come.until.MessagrFlagUntil;
import org.come.until.Music;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

/**物品兑换*/
public class GoodsForGoodsChooseGetMouslisten implements MouseListener {
    private final GoodForGoodJpanel[] goodForGoodJpanel;
    private final int chosetype;
    private final GoodsForDelGoodsJpanel goodsForDelGoodsJpanel;
    private final GoodsForGoodsBean goodsbean;
    private final GoodsExchangeJpanel goodsExchangeJpanel;

    public GoodsForGoodsChooseGetMouslisten(GoodForGoodJpanel[] goodForGoodJpanel, int chosei, GoodsForDelGoodsJpanel goodsForDelGoodsJpanel, GoodsForGoodsBean goodsbean, GoodsExchangeJpanel goodsExchangeJpanel) {
        this.chosetype = chosei;
        this.goodForGoodJpanel = goodForGoodJpanel;
        this.goodsForDelGoodsJpanel = goodsForDelGoodsJpanel;
        this.goodsbean = goodsbean;
        this.goodsExchangeJpanel = goodsExchangeJpanel;
    }

    public GoodsExchangeJpanel getGoodsExchangeJpanel() {
        return goodsExchangeJpanel;
    }

    public void mouseClicked(MouseEvent e) {
        for(int i = 0; i < this.goodForGoodJpanel.length; ++i) {
            if (i != this.chosetype) {
                this.goodForGoodJpanel[i].setBorder(null);
                this.goodForGoodJpanel[i].repaint();
            }
        }
//        this.goodsForDelGoodsJpanel.initGoodMes(this.goodsbean);
        Goodstable goodstable = (Goodstable) goodsbean.getGetApplyGoods().get(0);
        System.out.println("点击到"+goodstable.getGoodsname());
        ImageIcon image = CutButtonImage.getImage("img/item/"+goodstable.getSkin()+".png", 57, 57);
        getGoodsExchangeJpanel().getSelectIcon().setIcon(image);
        GodsForGodMouslisten goomouslinte = new GodsForGodMouslisten(goodstable);
        getGoodsExchangeJpanel().getSelectIcon().addMouseListener(goomouslinte);
        getGoodsExchangeJpanel().getSelectIcon().addMouseListener(goomouslinte);
        getGoodsExchangeJpanel().getSelectText().setText(goodsbean.getNameString());
        this.goodsForDelGoodsJpanel.repaint();
        GoodsExchangeBtn.goodsbean = this.goodsbean;
        this.goodsForDelGoodsJpanel.removeAll();
        this.goodsForDelGoodsJpanel.initGoodMes(this.goodsbean);
        Music.addyinxiao("开关窗口.mp3");
    }

    public void mousePressed(MouseEvent e) {

    }

    public void mouseReleased(MouseEvent e) {
    }

    public void mouseEntered(MouseEvent e) {
        MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
    }

    public void mouseExited(MouseEvent e) {
        MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
    }
}
