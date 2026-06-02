package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.ZhuFrame;
import org.come.Jpanel.StallBuyJpanel;
import org.come.entity.Goodstable;
import org.come.entity.RoleSummoning;
import com.tool.Stall.Commodity;

public class CancelStallMouslisten implements MouseListener {

    private int type;
    private int index;
    private StallBuyJpanel buyJpanel;

    public CancelStallMouslisten(int index, int type, StallBuyJpanel buyJpanel) {
        this.index = index;
        this.type = type;
        this.buyJpanel = buyJpanel;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Commodity commodity = buyJpanel.getStall().getCommodity(type, index);
        if (commodity != null) {
            buyJpanel.reset(commodity);
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub
        Commodity commodity = buyJpanel.getStall().getCommodity(type, index);
        if (commodity != null) {
            Goodstable good = commodity.getGood();
            RoleSummoning pet = commodity.getPet();
            if (good != null) {
                ZhuFrame.getZhuJpanel().creatgoodtext(good);
            } else if (pet != null) {
                ZhuFrame.getZhuJpanel().creatpettext(pet);
            }
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub
        if (type == 0) {
            ZhuFrame.getZhuJpanel().cleargoodtext();
        } else if (type == 1) {
            ZhuFrame.getZhuJpanel().pettext();
        }
    }
}
