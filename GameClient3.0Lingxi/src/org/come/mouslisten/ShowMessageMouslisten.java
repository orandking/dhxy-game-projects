package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.entity.RoleSummoning;

public class ShowMessageMouslisten implements MouseListener {

    private int type; // 0:物品 1:宠物
    private Goodstable goodstable;
    private RoleSummoning roleSummoning;

    public ShowMessageMouslisten(int type, int index) {

        this.type = type;

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub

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
        if (type == 0 && goodstable != null) {
            ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
        } else if (type == 1 && roleSummoning != null) {
            ZhuFrame.getZhuJpanel().creatpettext(roleSummoning);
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
