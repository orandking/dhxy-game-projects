package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Jpanel.ZhuJpanel;

import com.tool.btn.MyAWTEventListener;

public class ChoseWorldMouslisten implements MouseListener {

	private ZhuJpanel zhuJpanel;

	public ChoseWorldMouslisten(ZhuJpanel zhuJpanel) {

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

		String msg = zhuJpanel.getLabworld().getText();
		zhuJpanel.getDangqian().setText(msg);

		zhuJpanel.getLabnow().setVisible(false);
		zhuJpanel.getLabgroups().setVisible(false);
		zhuJpanel.getLabbangs().setVisible(false);
		zhuJpanel.getLabworld().setVisible(false);
		zhuJpanel.getLabnotice().setVisible(false);
		// 设置消息类型
		MyAWTEventListener.setMesageType("世界");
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
