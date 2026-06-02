package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Jpanel.LingbaoCardJpanel;


public class ChoseLingbaoTypeMouslisten implements MouseListener {
	
	private LingbaoCardJpanel lingbaoCardJpanel;
	private String type;
	
	public ChoseLingbaoTypeMouslisten(String type,LingbaoCardJpanel lingbaoCardJpanel) {
		
		this.type = type;
		this.lingbaoCardJpanel = lingbaoCardJpanel;
		
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mousePressed(MouseEvent e) {
        if(type.equals("灵宝装备")){
        	LingFaFanYeMouslisten.shijian=true;
			lingbaoCardJpanel.getCar().show(lingbaoCardJpanel,"l1");
		}else if(type.equals("灵宝属性")){
			LingFaFanYeMouslisten.shijian=false;
			lingbaoCardJpanel.getCar().show(lingbaoCardJpanel,"l2");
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

}
