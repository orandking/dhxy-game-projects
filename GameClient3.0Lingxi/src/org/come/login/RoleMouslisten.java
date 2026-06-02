package org.come.login;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class RoleMouslisten implements MouseListener {
	// 武器0左1右 坐骑2左3右 动作4左5右 时装6左7右 8左调整方向 9右调整方向 10创建角色 12进入游戏 13进入创建角色界面  14-18选中角色
	private int i;
	private SpriteBtn btn;
	private LoginJpanel loginJpanel;

	public RoleMouslisten() {
		// TODO Auto-generated constructor stub
	}

	public RoleMouslisten(int i, SpriteBtn btn, LoginJpanel loginJpanel) {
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
				if (i>=14&&i<=18) {//选中角色
					loginJpanel.loginSelected(i-14);
				}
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
			if (i < 8) {
				loginJpanel.getCreateView().btnAbout(i);
			} else if (i == 8) {// 8左调整方向
				loginJpanel.getCreateView().ModifyDir(-1, 0);
			} else if (i == 9) {// 9右调整方向
				loginJpanel.getCreateView().ModifyDir(-1, 1);
			} else if (i == 10) {// 创建角色
				loginJpanel.createRole();
			} else if (i == 11) {// 返回
				loginJpanel.framechange(-1, null);
			} else if (i == 12) {// 进入游戏
				loginJpanel.intoGame();
			} else if (i == 13) {// 创建角色选种族界面
				loginJpanel.framechange(3, null);
			}else if (i == 14) {// 删除角色 313611232
				loginJpanel.deleteRole();
			}
		}
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub

		if (btn.getZhen() != 2) {
			btn.btn(1);
		}
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		if (btn.getZhen() != 2) {
			btn.btn(0);
		}
	}

}
