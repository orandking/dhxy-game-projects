package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.TestChildJframe;
import org.come.Jpanel.TestChildCardJpanel;
import org.come.gltools.HuanPiConfig;
import org.come.until.CutButtonImage;

public class ChoseChildTypeMouslisten implements MouseListener {

    private TestChildCardJpanel childCardJpanel;
    private int type;
    public static int type1;

    public ChoseChildTypeMouslisten(int type, TestChildCardJpanel childCardJpanel) {

        this.type = type;
        this.childCardJpanel = childCardJpanel;

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mousePressed(MouseEvent e) {
        type1=type;  //皮肤切换 313611232
        try {
            if (type == 1) {
                childCardJpanel.getCar().show(childCardJpanel, "l1");
                //皮肤切换 313611232
                if(HuanPiConfig.pifuType==1){
                    TestChildJframe.getTestChildJframe().getTestChildJpanel().getLabAttr()
                            .setIcons(CutButtonImage.cuts("inkImg/button/B180.png"));
                    TestChildJframe.getTestChildJframe().getTestChildJpanel().getLabTalent()
                            .setIcons(CutButtonImage.cuts("inkImg/button/B181.png"));
                }else{
                    TestChildJframe.getTestChildJframe().getTestChildJpanel().getLabAttr()
                            .setIcons(CutButtonImage.cuts("img/xy2uiimg/childattr_checked.png"));
                    TestChildJframe.getTestChildJframe().getTestChildJpanel().getLabTalent()
                            .setIcons(CutButtonImage.cuts("img/xy2uiimg/childtalent_unchecked.png"));
                }

            }
            if (type == 2) {
                childCardJpanel.getCar().show(childCardJpanel, "l2");
                //皮肤切换 313611232
                if(HuanPiConfig.pifuType==1) {
                    TestChildJframe.getTestChildJframe().getTestChildJpanel().getLabAttr()
                            .setIcons(CutButtonImage.cuts("inkImg/button/B179.png"));
                    TestChildJframe.getTestChildJframe().getTestChildJpanel().getLabTalent()
                            .setIcons(CutButtonImage.cuts("inkImg/button/B182.png"));
                }else{
                    TestChildJframe.getTestChildJframe().getTestChildJpanel().getLabAttr().setIcons(CutButtonImage.cuts("img/xy2uiimg/childattr_unchecked.png"));
                    TestChildJframe.getTestChildJframe().getTestChildJpanel().getLabTalent().setIcons(CutButtonImage.cuts("img/xy2uiimg/childtalent_checked.png"));
                }
            }

        } catch (Exception e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

    }

}
