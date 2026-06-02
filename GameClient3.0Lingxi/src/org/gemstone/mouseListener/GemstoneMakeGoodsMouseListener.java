package org.gemstone.mouseListener;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;

public class GemstoneMakeGoodsMouseListener extends MouseAdapter {

    private Goodstable goods;

    public GemstoneMakeGoodsMouseListener(Goodstable goods) {
        // TODO Auto-generated constructor stub
        this.goods = goods;
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub
        if (goods != null) {
            ZhuFrame.getZhuJpanel().creatgoodtext(goods);
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub
        ZhuFrame.getZhuJpanel().cleargoodtext();
    }

}
