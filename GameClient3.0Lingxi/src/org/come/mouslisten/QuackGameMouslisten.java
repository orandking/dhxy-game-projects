package org.come.mouslisten;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;

import org.come.Jpanel.QuackGameJpanel;

public class QuackGameMouslisten implements MouseListener {
	
	private int index;
	private QuackGameJpanel gameJpanel;
	private static ImageIcon icon = new ImageIcon(new ImageIcon("img/xy2uiimg/border_quack.png").getImage().getScaledInstance(48,48,10));
	public QuackGameMouslisten(int index, QuackGameJpanel gameJpanel) {
		this.index = index;
		this.gameJpanel = gameJpanel;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		for (int i = 0; i < 20; i++) {
			if (BorderFactory.createEmptyBorder()!=gameJpanel.getLabBorder()[i].getBorder()) {
				gameJpanel.getLabBorder()[i].setBorder(BorderFactory.createEmptyBorder());	
			}	
		}
		gameJpanel.getLabBorder()[index].setBorder(BorderFactory.createLineBorder(Color.red, 1));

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
		gameJpanel.getLabBorder()[index].setIcon(icon);
	}

	@Override
	public void mouseExited(MouseEvent e) {
		gameJpanel.getLabBorder()[index].setIcon(null);
	}
}
