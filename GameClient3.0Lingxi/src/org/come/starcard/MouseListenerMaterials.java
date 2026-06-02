package org.come.starcard;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import org.come.Frame.TestpackJframe;
import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.until.GoodsListFromServerUntil;

/**
 * 拥有材料监听
 * <p>
 * Title : MouseListenerMaterials
 * </p>
 * 
 * @author : HGC
 * @date : 2019年8月8日 上午9:21:50
 * @version : 1.0.0
 */
public class MouseListenerMaterials extends MouseAdapter {
    private int i;
    private JpanelStarCardMain jpanelStarCardMain;

    public MouseListenerMaterials(int i, JpanelStarCardMain jpanelStarCardMain) {
        this.i = i;
        this.jpanelStarCardMain = jpanelStarCardMain;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // 右键操作
        Goodstable goodstable = getGoodstable();
        if (goodstable != null) {
            if (jpanelStarCardMain.getSmallType() == 2) {
                int materialsLvl = Integer.parseInt(goodstable.getValue().split("=")[1]);
                if (materialsLvl != 11) {
                    ZhuFrame.getZhuJpanel().addPrompt2("物品不是11级矿石");
                    return;
                }
            }
            jpanelStarCardMain.chooseMaterialsImg(goodstable);
            if (jpanelStarCardMain.getSmallType() == 4) {
                jpanelStarCardMain.viewChange(goodstable);
            }
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        Goodstable goodstable = getGoodstable();
        if (goodstable != null) {
            ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        TestpackJframe.getTestpackJframe().getJpac().ClearText();
        ZhuFrame.getZhuJpanel().cleargoodtext();
    }

    /** 获取对应的材料 */
    public Goodstable getGoodstable() {
        int smallType = jpanelStarCardMain.getSmallType();
        int type = 0;
        if (smallType == 1) {
            type = 522;
        } else if (smallType == 2) {
            type = 500;
        } else if (smallType == 3) {
            int radioType = jpanelStarCardMain.getRadioType();
            if (radioType == 1) {
                type = 524;
            } else if (radioType == 2) {
                type = 523;
            }
        } else if (smallType == 4) {
            type = 521;
        }
        return GoodsListFromServerUntil.getStarCardCultivateMaterialGoods(type, i);
    }
}
