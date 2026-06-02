package org.gemstone.mouseListener;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.gemstone.panel.GemstoneOperationMainFrame;
import org.gemstone.panel.GemstoneOperationMainPanel;

public class CancelMouseListener implements MouseListener {
    private int path;

    public CancelMouseListener(int path) {
        // TODO Auto-generated constructor stub
        this.path = path;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub
        GemstoneOperationMainPanel gemstoneOperationMainPanel = GemstoneOperationMainFrame
                .getGemstoneOperationMainFrame().getGemstoneOperationMainPanel();
        gemstoneOperationMainPanel.getGoodsLabes()[path] = null;
        switch (gemstoneOperationMainPanel.getTypePanel()) {
        case 1:
            gemstoneOperationMainPanel.changeIcon(null, path, gemstoneOperationMainPanel
                    .getGemstoneOperationMainCardPanel().getGemstoneOperationSynthesisPanel().getGemstoneNumber());
            break;
        case 2:
            gemstoneOperationMainPanel.changeIcon(null, path, gemstoneOperationMainPanel
                    .getGemstoneOperationMainCardPanel().getGemstoneOperationAppraisalAndRecastPanel()
                    .getGemstoneNumber());
            break;
        case 3:
            GemstoneOperationMainFrame
                    .getGemstoneOperationMainFrame()
                    .getGemstoneOperationMainPanel()
                    .changeIcon(
                            null,
                            path,
                            gemstoneOperationMainPanel.getGemstoneOperationMainCardPanel()
                                    .getGemstoneOperationAppraisalAndRecastPanel().getGemstoneNumber());
            break;
        default:
            break;
        }
        GemstoneOperationMainFrame.getGemstoneOperationMainFrame().getGemstoneOperationMainPanel().repaintBtn();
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
        Goodstable goodstable = GemstoneOperationMainFrame.getGemstoneOperationMainFrame()
                .getGemstoneOperationMainPanel().getGoodsLabes()[path];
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
