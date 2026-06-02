package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.PawnJfpanel;
import org.come.until.FormsManagement;

import com.tool.tcpimg.UIUtils;

/**
 * 类说明
 * 
 * @author 黄建彬
 * @date 2017年12月21日 新建
 * 
 *       典当面板
 */

public class PawnJfram extends JInternalFrame implements MouseListener {

	private PawnJfpanel pawnjpanel;// 典当面板

	private int first_x, first_y;

	public static PawnJfram getPawnJfram() {
		return (PawnJfram) FormsManagement.getInternalForm(29).getFrame();
	}

	public PawnJfram() throws Exception {
		this.setTitle("[回忆西游*有兄弟不在寂寞]");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		pawnjpanel = new PawnJfpanel();

		this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
		this.setBounds(100, 130, 360, 370);
		this.add(pawnjpanel);
		this.pack();
		this.setVisible(false);
		this.setBackground(UIUtils.Color_BACK);
		this.addMouseListener(this);
		this.addMouseMotionListener(new MouseMotionListener() {

			@Override
			public void mouseMoved(MouseEvent e) {

			}

			@Override
			public void mouseDragged(MouseEvent e) {
				if (isVisible()) {
					int x = e.getX() - first_x;
					int y = e.getY() - first_y;
					setBounds(x + getX(), y + getY(),getWidth(),getHeight());
				}
			}
		});
	}

	@Override
	public void mouseClicked(MouseEvent e) {

	}

	@Override
	public void mousePressed(MouseEvent e) {
		// 打开了窗体
		if (e.isMetaDown()) {// 检测鼠标右键单击
			FormsManagement.HideForm(29);
		} else {
			FormsManagement.Switchinglevel(29);
		}
		this.first_x = e.getX();
		this.first_y = e.getY();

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

	public PawnJfpanel getPawnjpanel() {
		return pawnjpanel;
	}

	public void setPawnjpanel(PawnJfpanel pawnjpanel) {
		this.pawnjpanel = pawnjpanel;
	}

}
