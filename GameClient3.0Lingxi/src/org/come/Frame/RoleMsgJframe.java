package org.come.Frame;

import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.RoleMsgJpanel;
import org.come.until.FormsManagement;

public class RoleMsgJframe extends JInternalFrame{
	
	private RoleMsgJpanel jpanel;
	
	public static RoleMsgJframe getRoleMsgJframe() {
		return (RoleMsgJframe)FormsManagement.getInternalForm(77).getFrame();
	}

	public RoleMsgJframe() {
		
		jpanel = new RoleMsgJpanel();
		this.add(jpanel);
		this.setBackground(new Color(0,0,0,0));
		this.setBorder(BorderFactory.createEmptyBorder());//去除内部窗体的边框
		((BasicInternalFrameUI)this.getUI()).setNorthPane(null);//去除顶部的边框
//		this.setBounds(0, 0,99, 147);//设置窗口出现的位置
		this.setBounds(0, 134, 160, 200);//设置窗口出现的位置
		this.pack();
		this.setVisible(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
	}

	public RoleMsgJpanel getJpanel() {
		return jpanel;
	}

	public void setJpanel(RoleMsgJpanel jpanel) {
		this.jpanel = jpanel;
	}

	

}
