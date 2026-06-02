package org.come.starcard;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.TestpackJframe;
import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.until.GoodsListFromServerUntil;

public class MouseListenerStarTransferMain implements MouseListener {

    private int i;
    private JpanelStarTransferMain jpanelStarTransferMain;

    public MouseListenerStarTransferMain(int i, JpanelStarTransferMain jpanelStarTransferMain) {
        this.i = i;
        this.jpanelStarTransferMain = jpanelStarTransferMain;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mousePressed(MouseEvent e) {
        Goodstable goodstable = GoodsListFromServerUntil.getStarArray(i);
        if (goodstable != null) {
            if (jpanelStarTransferMain.getChooseOneId() != null
                    && goodstable.getRgid().compareTo(jpanelStarTransferMain.getChooseOneId()) != 0) {
                String[] split = goodstable.getValue().split("\\|")[3].split("&");
                if (split.length >= 5) {
                    String[] split2 = split[4].split("=");
                    if (BtnStarCard.isfiveElements(split2[1])) {
                        jpanelStarTransferMain.showStarCardAttribute(1, split[4].split("="), goodstable);
                        return;
                    }
                }
                ZhuFrame.getZhuJpanel().addPrompt2("该星卡没有四神兽星阵");
                return;
            }
            ZhuFrame.getZhuJpanel().addPrompt2("不能选择主卡");
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        Goodstable goodstable = GoodsListFromServerUntil.getStarArray(i);
        if (goodstable != null) {
            ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        TestpackJframe.getTestpackJframe().getJpac().ClearText();
        ZhuFrame.getZhuJpanel().cleargoodtext();
    }

}
