package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.PetsMsgJpanel;
import org.come.until.FormsManagement;

import com.tool.tcpimg.UIUtils;

public class PetsMsgJframe extends JInternalFrame implements MouseListener {

	private PetsMsgJpanel petsMsgJpanel;
	public static PetsMsgJframe getPetsMsgJframe() {
		return (PetsMsgJframe) FormsManagement.getInternalForm(42).getFrame();
	}
	public PetsMsgJframe(int gheight) {
		petsMsgJpanel = new PetsMsgJpanel(gheight);
		this.add(petsMsgJpanel);

		// this.addMouseListener(this);
		this.setBackground(UIUtils.Color_BACK);
		this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
		this.setBounds(0, 0, 400, gheight);// 设置窗口出现的位置
		this.pack();
		this.setVisible(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.addMouseListener(this);
	}
	@Override
	public void mouseClicked(MouseEvent e) {

	}

	@Override
	public void mousePressed(MouseEvent e) {
		// 打开了窗体
		if (e.isMetaDown()) {// 检测鼠标右键单击
			FormsManagement.HideForm(42);
		} else {
			FormsManagement.Switchinglevel(42);

		}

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

	public PetsMsgJpanel getPetsMsgJpanel() {
		return petsMsgJpanel;
	}

	public void setPetsMsgJpanel(PetsMsgJpanel petsMsgJpanel) {
		this.petsMsgJpanel = petsMsgJpanel;
	}

}
