package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Jpanel.ZhuJpanel;

/**
 * @author 郑吉利
 * @date : 2017年11月22日 下午3:43:16
 * 
 *       点击当前之后的监听
 */
public class ChoseDangQianMounslisten implements MouseListener {

	private ZhuJpanel zhuJpanel;
	private boolean whether = true;// 判断点击第二下之后的效果
	public ChoseDangQianMounslisten(ZhuJpanel zhuJpanel) {
		this.zhuJpanel = zhuJpanel;
	}
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		if (whether) {
			zhuJpanel.getLabnow().setVisible(true);
			zhuJpanel.getLabgroups().setVisible(true);
			zhuJpanel.getLabbangs().setVisible(true);
			zhuJpanel.getLabworld().setVisible(true);
			zhuJpanel.getLabnotice().setVisible(true);
		} else {
			zhuJpanel.getLabnow().setVisible(false);
			zhuJpanel.getLabgroups().setVisible(false);
			zhuJpanel.getLabbangs().setVisible(false);
			zhuJpanel.getLabworld().setVisible(false);
			zhuJpanel.getLabnotice().setVisible(false);
		}
		whether = !whether;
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

	}
	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub

	}
    public boolean isWhether() {
        return whether;
    }
    public void setWhether(boolean whether) {
        this.whether = whether;
    }
}
