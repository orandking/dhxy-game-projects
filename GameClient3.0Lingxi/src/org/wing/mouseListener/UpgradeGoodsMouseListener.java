package org.wing.mouseListener;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import org.come.Frame.TestpackJframe;
import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.until.GoodsListFromServerUntil;
import org.wing.panel.WingMainPanel;

public class UpgradeGoodsMouseListener extends MouseAdapter {

    private int type;
    private WingMainPanel wingMainPanel;

    public UpgradeGoodsMouseListener(int type, WingMainPanel wingMainPanel) {
        this.type = type;
        this.wingMainPanel = wingMainPanel;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub
        if (e.getButton() == MouseEvent.BUTTON3) {
            wingMainPanel.setChosegoods(GoodsListFromServerUntil.getUpgradeGoods(type, wingMainPanel));
            if (wingMainPanel.getChosegoods() == null) {
                return;
            }
            wingMainPanel.getChooseGoodsImg().setIcon(
                    GoodsListFromServerUntil.imgpathAdaptive(wingMainPanel.getChosegoods().getSkin(), 58, 56));

        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        Goodstable goodstable = GoodsListFromServerUntil.getUpgradeGoods(type, wingMainPanel);
        if (goodstable != null) {
            // TestpackJapnel.PaintingText(goodPlace);
            ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        TestpackJframe.getTestpackJframe().getJpac().ClearText();
        ZhuFrame.getZhuJpanel().cleargoodtext();
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

}
