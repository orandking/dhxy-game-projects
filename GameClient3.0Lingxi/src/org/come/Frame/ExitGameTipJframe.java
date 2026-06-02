package org.come.Frame;

import javax.swing.JFrame;

import org.come.Jpanel.ExitGameTipJpanel;
import org.come.until.FormsManagement;

public class ExitGameTipJframe extends JFrame {
	
	private ExitGameTipJpanel exitGameTipJpanel;
	public ExitGameTipJframe() {
		
		exitGameTipJpanel = new ExitGameTipJpanel();
		this.add(exitGameTipJpanel);
		this.setBackground(null);
		this.setUndecorated(true); 

        //获取焦点
		this.setFocusable(true);
		this.pack();
		this.setVisible(true);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}

	public ExitGameTipJpanel getExitGameTipJpanel() {
		return exitGameTipJpanel;
	}

	public void setExitGameTipJpanel(ExitGameTipJpanel exitGameTipJpanel) {
		this.exitGameTipJpanel = exitGameTipJpanel;
	}

}
