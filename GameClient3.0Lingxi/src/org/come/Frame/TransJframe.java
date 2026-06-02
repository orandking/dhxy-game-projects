package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.TransJpanel;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.FormsManagement;

import com.tool.tcpimg.UIUtils;

public class TransJframe extends JInternalFrame implements MouseListener {
	private TransJpanel transJpanel;
	private int first_x, first_y;
	public static TransJframe getTransJframe() {
		return (TransJframe) FormsManagement.getInternalForm(14).getFrame();
	}

	public TransJframe() throws Exception {
		super();
		transJpanel = new TransJpanel();
		this.setContentPane(transJpanel);
		this.setBorder(BorderFactory.createEmptyBorder());
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);

		this.setBounds(110, 70, 536, 497);// 设置窗口出现的位置
		this.pack();
		this.setVisible(false);
		this.setBackground(UIUtils.Color_BACK);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.addMouseListener(this);
		this.addMouseMotionListener(new MouseMotionListener() {// 判断窗口移动的位置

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
		// TODO Auto-generated method stub
		// 打开了窗体
		if (e.isMetaDown()) {// 检测鼠标右键单击
			String send=Agreement.getAgreement().TransStateAgreement("2");
			SendMessageUntil.toServer(send);
		} else {
			FormsManagement.Switchinglevel(14);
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

	public TransJpanel getTransJpanel() {
		return transJpanel;
	}

	public void setTransJpanel(TransJpanel transJpanel) {
		this.transJpanel = transJpanel;
	}


}
