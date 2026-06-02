package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.until.FormsManagement;

public class ChoseSetupMouslisten implements MouseListener {

	@Override
	public void mouseClicked(MouseEvent e) {

		// ZhuFrame.getZhuJpanel().getTestSetupJframe().setVisible(true);
		if (!FormsManagement.getframe(50).isVisible()) {

			FormsManagement.showForm(50);
		} else {

			FormsManagement.HideForm(50);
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
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub

	}

}
