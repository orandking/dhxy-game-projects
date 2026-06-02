package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.ZhuFrame;
import org.come.Jpanel.BoothBoxJpanel;
import org.come.entity.Goodstable;
import org.come.entity.RoleSummoning;
import com.tool.Stall.Commodity;

public class ChoseGoodsStallMouslisten implements MouseListener {

    private int type;
    private int index;
    private BoothBoxJpanel boxJpanel;
    private Goodstable goodstable;// 用来存放摆摊时的物品信息
    private RoleSummoning roleSummoning;// 用来存放摆摊时的宠物信息

    public ChoseGoodsStallMouslisten(int index, int type, BoothBoxJpanel boxJpanel) {
        super();
        this.type = type;
        this.index = index;
        this.boxJpanel = boxJpanel;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Commodity commodity = boxJpanel.getStall().getCommodity(type, index);
        if (commodity != null) {
            boxJpanel.XZBuy(commodity);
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
        Commodity commodity = boxJpanel.getStall().getCommodity(type, index);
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

    public Goodstable getGoodstable() {
        return goodstable;
    }

    public void setGoodstable(Goodstable goodstable) {
        this.goodstable = goodstable;
    }

    public RoleSummoning getRoleSummoning() {
        return roleSummoning;
    }

    public void setRoleSummoning(RoleSummoning roleSummoning) {
        this.roleSummoning = roleSummoning;
    }

}
