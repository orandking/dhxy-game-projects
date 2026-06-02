package com.tool.btn;

import java.awt.event.MouseEvent;

public interface BtnInterface {
	/**
	 * 选择类生效		
	 */
	public void chooseyes();
	/**
	 * 选择类取消		
	  */
	public void chooseno();
	/**
	 * 非选择类点击生效	
	 */
	public void nochoose(MouseEvent e);

}
