package org.come.login;

import java.awt.Graphics;

import javax.swing.JLabel;

import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;

public class SpriteBtn extends JLabel {

	// 按钮素材
	private Sprite sprite;
	// 按钮的状态
	private int zhen;
	// 出现的位置
	private int sx;
	private int sy;

	// 按钮样式类型 0正常 1表示会扩大缩小
	private int type;
	private int skx;
	private int sky;

	// 选择类的按钮 true表示选择
	private boolean choose;

	public SpriteBtn() {
		// TODO Auto-generated constructor stub

	}

	public void draw(Graphics g) {
		// TODO Auto-generated method stub
		sprite.draw(g, sx, sy);
	}

	public SpriteBtn(String spritepath, int sx, int sy, boolean choose) {
		super();
		this.sprite = SpriteFactory.VloadSprite(spritepath, null);
		sprite.updateToTime(-1, 0);
		btn(1);
		btn(0);
		this.zhen = 0;
		this.sx = sx;
		this.sy = sy;
		this.choose = choose;
	}

	public SpriteBtn(String spritepath, int sx, int sy, boolean choose, int type, int skx, int sky) {
		super();
		this.sprite = SpriteFactory.VloadSprite(spritepath, null);
		sprite.updateToTime(-1,0);
		if (type == 1)
			sprite.updateToTime(SpriteFactory.ANIMATION_INTERVAL,0);
		btn(1);
		btn(0);
		this.zhen = 0;
		this.sx = sx;
		this.sy = sy;
		this.choose = choose;
		this.type = type;
		this.skx = skx;
		this.sky = sky;

	}

	/**
	 * 切换按钮样式
	 * 
	 * @return 0移出和取消点击 1移入 2点击
	 */
	public void btn(int type) {

		if (this.type == 0) {
			uptime(type);
		} else if (this.type == 1) {
			if (type == 1) {
				uptime(2);
			} else {
				uptime(type);
			}
		}
		zhen = type;
	}

	/**
	 * 更新到指定的帧
	 * 
	 * @return
	 */
	public void uptime(int zhen) {
		if (zhen == 1) {
			sprite.updateToTime(-1,0);
		} else if (zhen == 0) {
			sprite.updateToTime(SpriteFactory.ANIMATION_INTERVAL - 1,0);
		} else {
			sprite.updateToTime(2 * SpriteFactory.ANIMATION_INTERVAL - 1,0);
		}
	}

	public Sprite getSprite() {
		return sprite;
	}

	public void setSprite(String spritepath) {
		this.sprite = SpriteFactory.VloadSprite(spritepath, null);
		sprite.updateToTime(-1, 0);
		if (type == 1)
			sprite.updateToTime(SpriteFactory.ANIMATION_INTERVAL,0);
	}

	public int getZhen() {
		return zhen;
	}

	public void setZhen(int zhen) {
		this.zhen = zhen;
	}

	public int getSx() {
		return sx;
	}

	public void setSx(int sx) {
		this.sx = sx;
	}

	public int getSy() {
		return sy;
	}

	public void setSy(int sy) {
		this.sy = sy;
	}

	public boolean isChoose() {
		return choose;
	}

	public void setChoose(boolean choose) {
		this.choose = choose;
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
	}

	public int getSkx() {
		return skx;
	}

	public void setSkx(int skx) {
		this.skx = skx;
	}

	public int getSky() {
		return sky;
	}

	public void setSky(int sky) {
		this.sky = sky;
	}

}
