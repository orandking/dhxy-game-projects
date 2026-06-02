package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.ShopOnlineJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

//JInternalFrame
public class ShopOnlineJframe extends JInternalFrame implements MouseListener {

	private ShopOnlineJpanel shopOnlinejpanel;
	private int first_x, first_y;// x、y坐标

	public ShopOnlineJpanel getShopOnlinejpanel() {
		return shopOnlinejpanel;
	}

	public void setShopOnlinejpanel(ShopOnlineJpanel shopOnlinejpanel) {
		this.shopOnlinejpanel = shopOnlinejpanel;
	}

	public int getFirst_x() {
		return first_x;
	}

	public void setFirst_x(int first_x) {
		this.first_x = first_x;
	}

	public int getFirst_y() {
		return first_y;
	}

	public void setFirst_y(int first_y) {
		this.first_y = first_y;
	}

	public static ShopOnlineJframe getshopOnlineJfram() {
		return (ShopOnlineJframe) FormsManagement.getInternalForm(44).getFrame();
	}

	public ShopOnlineJframe() throws Exception {
		super();
		shopOnlinejpanel = new ShopOnlineJpanel();
		this.getContentPane().add(shopOnlinejpanel);
		this.setBounds(300, 85, 522, 483);// 设置窗口出现的位置

		this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
		// 获取焦点
		this.setFocusable(true);
		// this.setType(Type.UTILITY);
		// this.setUndecorated(true); // 去掉窗体的标题栏

		this.pack();
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(false);
		this.addMouseListener(this);
		this.addMouseMotionListener(new MouseMotionListener() {// 判断窗口移动的位置

			@Override
			public void mouseMoved(MouseEvent e) {

			}

			@Override
			public void mouseDragged(MouseEvent e) {
				if (getshopOnlineJfram().isVisible()) {
					int x = e.getX() - first_x;
					int y = e.getY() - first_y;
					getshopOnlineJfram().setBounds(x + getshopOnlineJfram().getX(), y + getshopOnlineJfram().getY(),
							getshopOnlineJfram().getWidth(), getshopOnlineJfram().getHeight());
				}

			}
		});

	}

	@Override
	public void mouseClicked(MouseEvent e) {

	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		// 关闭面板
		// 开启窗口音效
		Music.addyinxiao("关闭窗口.mp3");
		// 打开了窗体
		if (e.isMetaDown()) {// 检测鼠标右键单击
			FormsManagement.HideForm(44);
		} else {
			FormsManagement.Switchinglevel(44);
		}

		this.first_x = e.getX();
		this.first_y = e.getY();
	}

	@Override
	public void mouseReleased(MouseEvent e) {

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
