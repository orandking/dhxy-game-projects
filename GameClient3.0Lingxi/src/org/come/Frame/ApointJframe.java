package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.ApointJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

/**
 * @author 郑吉利
 * @date : 2017年11月22日 下午10:25:15
 * 
 */
// JInternalFrame
// 任命界面
public class ApointJframe extends JInternalFrame implements MouseListener {

	private ApointJpanel apointJpanel;
	private int first_x, first_y;// x、y坐标

	public static ApointJframe getApointJframe() {
		return (ApointJframe) FormsManagement.getInternalForm(37).getFrame();
	}

	public ApointJframe() throws Exception {
		super();

		apointJpanel = new ApointJpanel();
		this.getContentPane().add(apointJpanel);
		this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
		this.setBackground(UIUtils.Color_BACK);

		this.setBounds(370, 150, 100, 100);// 设置窗口出现的位置
		this.pack();
		this.setVisible(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
		this.addMouseListener(this);
	}

	@Override
	public void mouseClicked(MouseEvent e) {

	}

	@Override
	public void mousePressed(MouseEvent e) {
		// 开启窗口音效
		Music.addyinxiao("关闭窗口.mp3");
		// 打开了窗体
		if (e.isMetaDown()) {// 检测鼠标右键单击
			FormsManagement.HideForm(37);
		} else {
			FormsManagement.Switchinglevel(37);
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

	public ApointJpanel getapointJpanel() {
		return apointJpanel;
	}

	public void setapointJpanel(ApointJpanel apointJpanel) {
		this.apointJpanel = apointJpanel;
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

	public ApointJpanel getApointJpanel() {
		return apointJpanel;
	}

	public void setApointJpanel(ApointJpanel apointJpanel) {
		this.apointJpanel = apointJpanel;
	}

}
