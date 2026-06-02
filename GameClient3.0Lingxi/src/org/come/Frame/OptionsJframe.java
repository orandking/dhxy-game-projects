package org.come.Frame;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.OptionsJpanel;
import org.come.until.FormsManagement;

import com.tool.tcpimg.UIUtils;

public class OptionsJframe extends JInternalFrame{

	private OptionsJpanel optionsJpanel;

	/** 实例化界面 */
	public static OptionsJframe getOptionsJframe() {
		return (OptionsJframe) FormsManagement.getInternalForm(104).getFrame();
	}
	
	public OptionsJframe(){
		optionsJpanel = new OptionsJpanel();
		this.setContentPane(optionsJpanel);
		this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
		this.setBackground(UIUtils.Color_BACK);
		this.setBounds(270, 180, 534, 145);// 设置窗口出现的位置
		this.pack();
		this.setVisible(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	public OptionsJpanel getOptionsJpanel() {
		return optionsJpanel;
	}

	public void setOptionsJpanel(OptionsJpanel optionsJpanel) {
		this.optionsJpanel = optionsJpanel;
	}
	
}
