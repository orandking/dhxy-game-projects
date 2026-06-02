package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Jpanel.ZhuJpanel;

import com.tool.btn.MyAWTEventListener;

public class ChoseNoticeMouslisten implements MouseListener {

    private ZhuJpanel zhuJpanel;

    public ChoseNoticeMouslisten(ZhuJpanel zhuJpanel) {

        this.zhuJpanel = zhuJpanel;

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseReleased(MouseEvent e) {

        String msg = zhuJpanel.getLabnotice().getText();
        zhuJpanel.getDangqian().setText(msg);

        zhuJpanel.getLabnow().setVisible(false);
        zhuJpanel.getLabgroups().setVisible(false);
        zhuJpanel.getLabbangs().setVisible(false);
        zhuJpanel.getLabworld().setVisible(false);
        zhuJpanel.getLabnotice().setVisible(false);
        // 设置消息类型
        MyAWTEventListener.setMesageType("传音");
        zhuJpanel.getChoseDangQianMounslisten().setWhether(true);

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
