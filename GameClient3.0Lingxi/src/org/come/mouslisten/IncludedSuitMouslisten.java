package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.AlreadyRecordedJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.AlreadyRecordedJpanel;
import org.come.until.AccessSuitMsgUntil;

public class IncludedSuitMouslisten implements MouseListener {

	private AlreadyRecordedJpanel recordedJpanel;

	public IncludedSuitMouslisten(AlreadyRecordedJpanel recordedJpanel) {
		this.recordedJpanel = recordedJpanel;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		if (recordedJpanel.getListModel().size() <= 0) {
			return;
		}
		if (recordedJpanel.getListSuit().getSelectedIndex() != -1) {
			String v = recordedJpanel.getListSuit().getSelectedValue();
			int suitid = AccessSuitMsgUntil.returnSuitID(v);
			AlreadyRecordedJframe.getAlreadyRecordedJframe().getRecordedJpanel().setSuitid(suitid);
		} else {
			ZhuFrame.getZhuJpanel().addPrompt("请选择要收录的套装！！");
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
