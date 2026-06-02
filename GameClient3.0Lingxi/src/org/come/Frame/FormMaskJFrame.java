package org.come.Frame;

import javax.swing.BorderFactory;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.FormMaskJpanel;
import org.come.until.ScrenceUntil;

import com.tool.tcpimg.UIUtils;

public class FormMaskJFrame extends JInternalFrame {

	private FormMaskJpanel formMaskJpanel;

	public FormMaskJFrame() {
		// TODO Auto-generated constructor stub
		formMaskJpanel = new FormMaskJpanel();
		this.add(formMaskJpanel);
		this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
		this.pack();
		this.setVisible(false);
		this.setBackground(UIUtils.Color_BACK);
		this.setBounds(0, 0, ScrenceUntil.ChatFram_X + ScrenceUntil.Screen_x,ScrenceUntil.Screen_y);
	}

	/**
	 * 修改窗体大小
	 */
	public void change(int w, int h) {
		this.setBounds(0, 0, w, h);
		formMaskJpanel.changge(w, h);
	}
}
