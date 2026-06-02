package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.TestfriendlistJapnel;
import org.come.until.FormsManagement;

/**
 * @author 郑天宇
 * @date : 2017年11月20日 下午3:21:40
 */
// 好友列表
public class TestfriendlistJframe extends JInternalFrame implements
		MouseListener {

	private TestfriendlistJapnel jflist;
	private int first_x, first_y;

	public static TestfriendlistJframe getTestfriendlistJframe() {
		return (TestfriendlistJframe) FormsManagement.getInternalForm(4).getFrame();
	}

	public TestfriendlistJframe() throws Exception {

		this.setBounds(650, 130, 141, 499);
		jflist = new TestfriendlistJapnel();
		this.getContentPane().add(jflist);

		this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框

		this.pack();
		this.setVisible(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
		// 打开了窗体

	}

	@Override
	public void mousePressed(MouseEvent e) {

		if (e.isMetaDown()) {// 检测鼠标右键单击
			FormsManagement.HideForm(4);
		} else {
			FormsManagement.Switchinglevel(4);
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

	public TestfriendlistJapnel getJflist() {
		return jflist;
	}

	public void setJflist(TestfriendlistJapnel jflist) {
		this.jflist = jflist;
	}

}
