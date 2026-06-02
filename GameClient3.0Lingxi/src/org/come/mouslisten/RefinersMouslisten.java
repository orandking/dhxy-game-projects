package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.ZhuFrame;
import org.come.Jpanel.RefinersJpanel;
import org.come.Jpanel.RefiningEquiJpanel;
import org.come.entity.Goodstable;
import org.come.until.GoodsListFromServerUntil;

public class RefinersMouslisten implements MouseListener {

    private RefinersJpanel jpanel;
    private RefiningEquiJpanel Ejpanel;

    // 0-23 24-28
    private int path;

    public RefinersMouslisten(RefinersJpanel jpanel, int path) {
        super();
        this.jpanel = jpanel;
        this.path = path;
    }

    public RefinersMouslisten(RefiningEquiJpanel jpanel, int path) {
        super();
        this.Ejpanel = jpanel;
        this.path = path;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub
        Goodstable goodstable = null;
        if (path < 24) {
            goodstable = GoodsListFromServerUntil.Getgood(path);
        } else {
            if (jpanel != null) {
                goodstable = jpanel.goods[path - 24];
            } else if (Ejpanel != null) {
                goodstable = Ejpanel.goods[path - 24];
            }
        }
        if (goodstable != null) {
            //物品使用效果
            GoodsMouslisten.isAn=path;
            if (jpanel != null) {
                jpanel.ClickGood(goodstable, path);
            } else if (Ejpanel != null) {
                Ejpanel.ClickGood(goodstable, path);
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub
        //物品使用效果
        GoodsMouslisten.isAn=-1;
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub鼠标移入
        Goodstable goodstable = null;
        if (path < 24) {
            goodstable = GoodsListFromServerUntil.Getgood(path);
        } else {
            if (jpanel != null) {
                goodstable = jpanel.goods[path - 24];
            } else if (Ejpanel != null) {
                goodstable = Ejpanel.goods[path - 24];
            }
        }
        if (goodstable != null) {
            ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub鼠标离开
        ZhuFrame.getZhuJpanel().cleargoodtext();
    }
}
