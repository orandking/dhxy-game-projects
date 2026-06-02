package org.wing.mouseListener;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import org.come.Frame.TestpackJframe;
import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.until.GoodsListFromServerUntil;
import org.wing.panel.WingMainPanel;

public class WingGoodsListMouseLitener extends MouseAdapter {

    private int type;
    private WingMainPanel wingMainPanel;

    public WingGoodsListMouseLitener(int type, WingMainPanel wingMainPanel) {
        super();
        this.type = type;
        this.wingMainPanel = wingMainPanel;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON3) {
            if ((type + ((wingMainPanel.getPageNumber() - 1) * 25)) >= GoodsListFromServerUntil.getWingGoodsList()
                    .size()) {
                return;
            }
            Goodstable goodstable = GoodsListFromServerUntil.getWingGoodsList().get(
                    type + ((wingMainPanel.getPageNumber() - 1) * 25));
            wingMainPanel.changeChooseWingGoods(goodstable, type + ((wingMainPanel.getPageNumber() - 1) * 25));

        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        if ((type + ((wingMainPanel.getPageNumber() - 1) * 25)) >= GoodsListFromServerUntil.getWingGoodsList().size()) {
            return;
        }
        Goodstable goodstable = GoodsListFromServerUntil.getWingGoodsList().get(
                type + ((wingMainPanel.getPageNumber() - 1) * 25));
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
