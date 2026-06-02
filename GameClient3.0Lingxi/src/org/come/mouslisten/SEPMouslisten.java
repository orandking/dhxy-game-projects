package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Jpanel.SmallExpressionJpanel;

public class SEPMouslisten implements MouseListener{

	private SmallExpressionJpanel jpanel;
	private int i;
	
	public SEPMouslisten(SmallExpressionJpanel jpanel, int i) {
		super();
		this.jpanel = jpanel;
		this.i = i;
	}
	@Override
	public void mouseClicked(MouseEvent e) {	
		SmallExpressionJpanel.setIndex(i);
		jpanel.getbqs();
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
