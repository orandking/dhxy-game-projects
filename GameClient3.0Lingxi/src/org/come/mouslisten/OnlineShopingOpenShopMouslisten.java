package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.until.FormsManagement;
import org.come.until.Music;

public class OnlineShopingOpenShopMouslisten implements MouseListener {

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mousePressed(MouseEvent e) {

		// 打开商城面板
		// 打开了窗体
		if (e.getButton() == MouseEvent.BUTTON1) {// 检测鼠标左键单击
			FormsManagement.showForm(39);
		}
		// 打开面板
		Music.addyinxiao("开关窗口.mp3");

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
