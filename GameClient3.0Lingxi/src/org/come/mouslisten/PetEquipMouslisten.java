package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.ZhuFrame;
import org.come.Jpanel.PetEquipmentJpanel;
import org.come.entity.Goodstable;
import org.come.entity.RoleSummoning;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;
import org.come.until.Util;

public class PetEquipMouslisten implements MouseListener {

    private PetEquipmentJpanel jpanel;
    private int type;

    public PetEquipMouslisten(PetEquipmentJpanel jpanel, int type) {
        super();
        this.jpanel = jpanel;
        this.type = type;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        RoleSummoning pet = UserMessUntil.getChosePetMes();
        if (pet != null) {
            /** 判断是否解锁 */
            if (Util.isCanBuyOrno()) {
                return;
            }
            jpanel.Equip(pet, null, type);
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
        Goodstable goodstable = GoodsListFromServerUntil.fushis.get(UserMessUntil.getChosePetMes().getGoodId(type));
        if (goodstable != null) {
            ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
        }

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub
        ZhuFrame.getZhuJpanel().cleargoodtext();
    }

}
