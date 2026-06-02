package org.come.login;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class RaceMouslisten implements MouseListener {

	private int i;
	private SpriteBtn btn;
	private LoginJpanel loginJpanel;

	public RaceMouslisten() {
		// TODO Auto-generated constructor stub
	}

	public RaceMouslisten(int i, SpriteBtn btn, LoginJpanel loginJpanel) {
		super();
		this.i = i;
		this.btn = btn;
		this.loginJpanel = loginJpanel;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mousePressed(MouseEvent e) {
		// 点击
		if (btn.isChoose()) {
			if (btn.getZhen() != 2) {//选择类 选中
				btn.btn(2);
				loginJpanel.raceSelected(i);
			}
		} else {
			btn.btn(2);
		}
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		// 鼠标释放
		if (!btn.isChoose()) {// 非选择类生效
			btn.btn(0);
		}
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub

		if (btn.getZhen() != 2) {
			btn.btn(1);
            loginJpanel.getRaceView().yuxuantext(i);
		}
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		if (btn.getZhen() != 2) {
			btn.btn(0);
			loginJpanel.getRaceView().yuxuantext(-1);
		}
	}

}
