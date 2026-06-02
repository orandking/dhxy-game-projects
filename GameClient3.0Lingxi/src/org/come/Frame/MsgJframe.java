package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.MsgJapnel;
import org.come.until.FormsManagement;

import com.tool.tcpimg.UIUtils;

/**
 * 描述框
 * 
 * @author Administrator
 */
public class MsgJframe extends JInternalFrame implements MouseListener {
	private MsgJapnel japnel;

	public static MsgJframe getJframe() {
		return (MsgJframe) FormsManagement.getInternalForm(46).getFrame();
	}

	public MsgJframe() {
		// TODO Auto-generated constructor stub
		japnel = new MsgJapnel();
		this.add(japnel);
		this.setBackground(UIUtils.Color_BACK);
		this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
		this.setBounds(0, 0, 470, 310);// 设置窗口出现的位置
		this.pack();
		this.setVisible(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	public MsgJapnel getJapnel() {
		return japnel;
	}

	public void setJapnel(MsgJapnel japnel) {
		this.japnel = japnel;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// 打开了窗体
		if (e.isMetaDown()) {// 检测鼠标右键单击
			FormsManagement.HideForm(46);
		}
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub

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
}
