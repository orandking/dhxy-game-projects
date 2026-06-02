package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.TestSetupJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.btn.GoodPanelBtn;

public class TestSetupJframe extends JInternalFrame implements MouseListener {

	private TestSetupJpanel testSetupJpanel;
	private int first_x, first_y;// x、y坐标
	private GoodPanelBtn close;


	public static TestSetupJframe getTestSetupJframe() {
		return (TestSetupJframe) FormsManagement.getInternalForm(50).getFrame();
	}

	public TestSetupJframe() throws Exception {

		testSetupJpanel = new TestSetupJpanel();
//		this.getContentPane().add(testSetupJpanel);
		this.setContentPane(testSetupJpanel);
		this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框

		this.setOpaque(false);
		this.setBounds(150, 70, 337, 450);
		this.pack();
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(false);
		this.addMouseListener(this);
		this.addMouseMotionListener(new MouseMotionListener() {// 判断窗口移动的位置
			@Override
			public void mouseMoved(MouseEvent e) {
				// TODO Auto-generated method stub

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
		
		close = new GoodPanelBtn("inkImg/button/B60.png", 1, "退出游戏");
		close.setBounds(235, 305, 92, 26);
        this.add(close);

	}

	// public static void main(String[] args) throws Exception {
	// new TestSetupJframe();
	// }

	@Override
	public void mouseClicked(MouseEvent e) {

	}

	@Override
	public void mousePressed(MouseEvent e) {
		//开启窗口音效
		 Music.addyinxiao("关闭窗口.mp3");
		// 打开了窗体
		if (e.isMetaDown()) {// 检测鼠标右键单击

			FormsManagement.HideForm(50);
		} else {
			FormsManagement.Switchinglevel(50);
		}
		this.first_x = e.getX();
		this.first_y = e.getY();

	}
	public GoodPanelBtn getClose() {
		return close;
	}

	public void setClose(GoodPanelBtn close) {
		this.close = close;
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

	public TestSetupJpanel getTestSetupJpanel() {
		return testSetupJpanel;
	}

	public void setTestSetupJpanel(TestSetupJpanel testSetupJpanel) {
		this.testSetupJpanel = testSetupJpanel;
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

}
