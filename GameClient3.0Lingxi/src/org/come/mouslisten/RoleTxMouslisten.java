package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.ZhuFrame;
import org.come.bean.RoleTxBean;
import org.come.entity.Goodstable;
import com.tool.role.RoleTX;

public class RoleTxMouslisten implements MouseListener {

    private int p;

    public RoleTxMouslisten(int p) {
        super();
        this.p = p;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub
        // 右键使用物品
        if (e.getButton() == MouseEvent.BUTTON3) {
            RoleTxBean bean = getTX();
            if (bean != null) {
                if (p < 0) {
                    RoleTX.getRoleTX().EToggle(p);
                } else {
                    RoleTX.getRoleTX().EToggle(bean.getGid());
                }
            } else {
                Goodstable goodstable = RoleTX.getRoleTX().getWing(p);
                if (goodstable != null) {
                    RoleTX.getRoleTX().EToggle(p);
                }
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub
        RoleTxBean bean = getTX();
        if (bean != null) {
            ZhuFrame.getZhuJpanel().creatgoodtext(bean);
        } else {
            Goodstable goodstable = RoleTX.getRoleTX().getWing(p);
            if (goodstable != null) {
                // TestpackJapnel.PaintingText(goodPlace);
                ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
            }
        }

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub
        ZhuFrame.getZhuJpanel().cleargoodtext();
    }

    // 获取对象
    public RoleTxBean getTX() {
        return RoleTX.getRoleTX().getTx(p);
    }
}
