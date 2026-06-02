package org.come.mouslisten;

import org.come.Frame.MsgJframe;
import org.come.Frame.TestsmallmapJframe;
import org.come.entity.Goodstable;
import org.come.model.Goods;
import org.come.until.FormsManagement;
import org.come.worldmap.TestscitymapJframe;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
//小地图
public class MListenerSmall implements MouseListener {
    private int num;
    private int type;//1小地图,2世界地图
    private Goodstable goodstable;
    public MListenerSmall(int num,Goodstable goodstable,int type) {
        super();
        this.num = num;
        this.type=type;
        this.goodstable = goodstable;
    }
    @Override
    public void mouseClicked(MouseEvent e) {

    }
    @Override
    public void mousePressed(MouseEvent e) {

    }
    @Override
    public void mouseReleased(MouseEvent e) {
    }
    @Override
    public void mouseEntered(MouseEvent e) {
        SmallMapBtnListener[] smallMapBtnListener =null;
        if(type==1){
            smallMapBtnListener =TestsmallmapJframe.getTestsmallmapJframe().getTestsmallmapJpanel().getSmallMapBtnListener();
        }else{
            smallMapBtnListener = TestscitymapJframe.getTestscitymapJframe().getTestscitymapJpanel().getSmallMapBtnListener();
        }
        MsgJframe.getJframe().getJapnel().FM(smallMapBtnListener[num].getText());
    }
    @Override
    public void mouseExited(MouseEvent e) {
        FormsManagement.HideForm(46);
    }

}
