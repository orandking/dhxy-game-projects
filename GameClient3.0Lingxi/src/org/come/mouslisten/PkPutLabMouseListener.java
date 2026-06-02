package org.come.mouslisten;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import org.come.Jpanel.PalacePKJpanel;
import org.come.until.CutButtonImage;

/**
 * 投入资金选择框
 * 
 * @author Administrator
 * 
 */
public class PkPutLabMouseListener extends MouseAdapter {
    private int type;
    private PalacePKJpanel palacePKJpanel;

    public PkPutLabMouseListener(int type, PalacePKJpanel palacePKJpanel) {
        // TODO Auto-generated constructor stub
        this.palacePKJpanel = palacePKJpanel;
        this.type = type;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub
        if (!palacePKJpanel.isPutIntoBool() || palacePKJpanel.getWinnerType() == 2
                || palacePKJpanel.getWinnerType() == 3) {
            return;
        }
        palacePKJpanel.setPutTextType(type);
        if (palacePKJpanel.getPutChooseType()[type]) {
            palacePKJpanel.getPutLab()[type].setIcon(null);
            palacePKJpanel.getTextGold().setText("");
            palacePKJpanel.getPutUnit().setText("");
            palacePKJpanel.getFundString()[type] = "0";
            palacePKJpanel.getPutFundLab()[type].setText(palacePKJpanel.getUnitString()[type + 3]
                    + palacePKJpanel.getFundString()[type] + palacePKJpanel.getUnitString()[type]);
        } else {
            palacePKJpanel.getPutLab()[type].setIcon(CutButtonImage.getImage("inkImg/button/B118.png", 7, 7));
            palacePKJpanel.getPutUnit().setText(palacePKJpanel.getUnitString()[type]);
            palacePKJpanel.getTextGold().setText("0");
        }
        palacePKJpanel.getPutChooseType()[type] = !palacePKJpanel.getPutChooseType()[type];
    }
}
