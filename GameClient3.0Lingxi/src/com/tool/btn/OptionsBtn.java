package com.tool.btn;

import java.awt.event.MouseEvent;

import javax.swing.SwingConstants;

import org.come.Jpanel.OptionsJpanel;

import com.tool.tcpimg.UIUtils;

public class OptionsBtn extends MoBanBtn {

	private OptionsJpanel jpanel;
	public OptionsBtn(String iconpath, int type,String text,OptionsJpanel jpanel) {
		super(iconpath, type ,UIUtils.COLOR_BTNPUTONG);
		// TODO Auto-generated constructor stub
		setText(text);
		setFont(UIUtils.TEXT_HY16);
		setVerticalTextPosition(SwingConstants.CENTER);
		setHorizontalTextPosition(SwingConstants.CENTER);
		this.jpanel=jpanel;
	}
	@Override
	public void chooseyes() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void chooseno() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void nochoose(MouseEvent e) {
		// TODO Auto-generated method stub
        jpanel.tipBox(getText().equals("确定"));
	}
}
