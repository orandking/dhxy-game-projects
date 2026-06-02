package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.TestpackJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.GiveJpanel;
import org.come.entity.Goodstable;
import org.come.until.GoodsListFromServerUntil;

/**
 * 类说明
 * 
 * @author 黄建彬
 * @date 2017年12月21日 新建
 * 
 *       用来给予监听按钮事件
 */

public class GiveGoodsMouslisten implements MouseListener {

    private int goodsPlace;// 格子的位置

    // 给与的面板框
    private GiveJpanel giveJpanel;

    public GiveGoodsMouslisten(int goodsPlace, GiveJpanel giveJpanel) {
        super();
        this.goodsPlace = goodsPlace;
        this.giveJpanel = giveJpanel;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mousePressed(MouseEvent e) {
        giveJpanel.xuanzhong(GoodsListFromServerUntil.getGoodslist()[goodsPlace + GoodsListFromServerUntil.Pagenumber
                * 24], goodsPlace);
    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

        Goodstable goodstable = GoodsListFromServerUntil.getGoodslist()[goodsPlace
                + GoodsListFromServerUntil.Pagenumber * 24];
        if (goodstable != null) {
            giveJpanel.PaintingText(goodsPlace);
            TestpackJframe.getTestpackJframe().getJpac().PaintingText(goodsPlace);
            ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        giveJpanel.ClearText(goodsPlace);
        ZhuFrame.getZhuJpanel().cleargoodtext();
    }

    public int getGoodsPlace() {
        return goodsPlace;
    }

    public void setGoodsPlace(int goodsPlace) {
        this.goodsPlace = goodsPlace;
    }

}
