package org.come.login;

import java.awt.Graphics;

import javax.swing.ImageIcon;

import org.come.view.View;

public class RaceView extends View{
	// 11返回
	private SpriteBtn fanghui;
	// 预选背景
	private ImageIcon yuxuan;
	// 预选柱子
	private ImageIcon zuzhi;
	// 预选种族选择
	private SpriteBtn leis[];
	// 预选的种族描述
	private SpriteBtn leitext;
	public RaceView(LoginJpanel loginJpanel) {
		// TODO Auto-generated constructor stub
		this.setBounds(0, 0, 800, 600);
		fanghui = new SpriteBtn("resource/NewUi/返回按钮", 10, 560, false);
		fanghui.setBounds(10, 560, 60, 30);
		fanghui.addMouseListener(new RoleMouslisten(11, fanghui, loginJpanel));
		this.add(fanghui);
		yuxuan = new ImageIcon("resource/NewUi/创建角色预选背景.png");
		zuzhi = new ImageIcon("resource/NewUi/创建角色预选柱子.png");
		leis = new SpriteBtn[5];
		for (int i = 0; i < leis.length; i++) {
			if (i == 4) {
				leis[i] = new SpriteBtn("resource/NewRoleUi/按钮_种族选择" + LoginJpanel.leipath(i), 600, 30, true);
				leis[i].setBounds(600, 30, 175, 510);
			} else {
				leis[i] = new SpriteBtn("resource/NewRoleUi/按钮_种族选择" + LoginJpanel.leipath(i), 375, 65 + i * 125, true);
				leis[i].setBounds(350, 60 + i * 120, 70, 70);
			}
			leis[i].addMouseListener(new RaceMouslisten(i,leis[i],loginJpanel));
			this.add(leis[i]);
		}
	}
	/**初始化预选种族描述文字 -1清除 1234人魔仙鬼*/
	public void yuxuantext(int type) {
		if (type != -1 && type != 4) {
			leitext = new SpriteBtn("resource/NewRoleUi/描述_新创建角色" + LoginJpanel.leipath(type), 348 + type * 2, 65 + type * 130, true);
		} else {
			leitext = null;
		}
	}
	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
		g.drawImage(yuxuan.getImage(), 0, 0, 800, 600, null);
		// 预选种族描述
		if (leitext != null) {
			leitext.draw(g);
		}
		g.drawImage(zuzhi.getImage(), 330, 0, 148, 600, null);
		// 预选种族选择
		for (int i = 0; i < leis.length; i++) {
			leis[i].draw(g);
		}
		fanghui.draw(g);
		
	}
	public SpriteBtn[] getLeis() {
		return leis;
	}
	
}
