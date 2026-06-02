package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Jpanel.WorkshopRefiningCardJpanel;

public class ChoseWorkshopTypeMouslisten implements MouseListener {

	private WorkshopRefiningCardJpanel cardJpanel;
	private int type;

	public ChoseWorkshopTypeMouslisten(int type, WorkshopRefiningCardJpanel cardJpanel) {
		this.type = type;
		this.cardJpanel = cardJpanel;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mousePressed(MouseEvent e) {

		if (type == 1 || type == 2) {
			cardJpanel.getCar().show(cardJpanel, "l1");
			cardJpanel.getEquiJpanel().changeFrom(type);
		} else if (type == 3) {
			cardJpanel.getCar().show(cardJpanel, "l3");
		} else if (type == 4) {
			cardJpanel.getCar().show(cardJpanel, "l4");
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
