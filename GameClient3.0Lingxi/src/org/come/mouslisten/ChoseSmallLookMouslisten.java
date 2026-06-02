package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.ZhuFrame;
import org.come.Jpanel.SmallExpressionJpanel;
import org.come.until.FormsManagement;

public class ChoseSmallLookMouslisten implements MouseListener {

	private int number;

	public ChoseSmallLookMouslisten(int number) {

		this.number = number;

	}

	@Override
	public void mouseClicked(MouseEvent e) {

		// 打开了窗体
		if (e.isMetaDown()) {// 检测鼠标右键单击
			FormsManagement.HideForm(52);
			return;
		}

		if (((SmallExpressionJpanel.getIndex() - 1) * 40 + number) <= 168) {
			ZhuFrame.getZhuJpanel()
					.getSendMes()
					.setText(
							ZhuFrame.getZhuJpanel().getSendMes().getText()
									+ "#"
									+ ((SmallExpressionJpanel.getIndex() - 1) * 40 + number));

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
