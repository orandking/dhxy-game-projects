package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.until.DDGoodUntil;

public class TakeBackGoodMouslisten implements MouseListener {

	private int index;//第几个表格
	
	public TakeBackGoodMouslisten(int index) {
		
		this.index = index;
		
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
		
		if (e.getButton() == MouseEvent.BUTTON3) {
			DDGoodUntil.Retrieve(index);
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
		Goodstable good=DDGoodUntil.getgood(index);
		if (good!=null) {
			ZhuFrame.getZhuJpanel().creatgoodtext(good);
	}


	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		ZhuFrame.getZhuJpanel().cleargoodtext();
	}

	
	

}
