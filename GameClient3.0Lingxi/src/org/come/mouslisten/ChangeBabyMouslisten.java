package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;

import org.come.Frame.TestChildJframe;
import org.come.entity.Baby;
import org.come.until.UserMessUntil;

public class ChangeBabyMouslisten implements MouseListener {
	private int path;
	public ChangeBabyMouslisten(int path) {
		super();
		this.path = path;
	}
	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		List<Baby> a=UserMessUntil.getMyListBaby();
        if (a==null||path>=a.size())return;
        TestChildJframe.getTestChildJframe().
        getTestChildJpanel().ShowBaby(a.get(path));	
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
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
}
