package org.wing.mouseListener;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import org.come.until.CutButtonImage;
import org.wing.panel.WingMainPanel;

public class ChooseRefiningCheckboxMouseListener extends MouseAdapter {
	private int p;
	private WingMainPanel wingMainPanel;

	public ChooseRefiningCheckboxMouseListener(int p, WingMainPanel wingMainPanel) {
		this.p = p;
		this.wingMainPanel = wingMainPanel;
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		int num = 0;
		for (int i = 0; i < wingMainPanel.getWingRefiningType().length; i++) {
			if (wingMainPanel.getWingRefiningType()[i])
				num++;
		}
		if (wingMainPanel.getWingRefiningType()[p]) {
			wingMainPanel.getWingRefining()[p].setIcon(null);
			num--;
		} else {
			if (num >= 3) {
				// 最多勾选三个
				return;
			}
			wingMainPanel.getWingRefining()[p]
					.setIcon(CutButtonImage.getImage("img/xy2uiimg/showjadesuit.png", 15, 15));
			num++;
		}
		int refiningMoney = wingMainPanel.getRefiningMoney(num);
		wingMainPanel.getRefiningTitle().setText("当前锁定花费仙玉为：" + refiningMoney + "仙玉");
		wingMainPanel.getWingRefiningType()[p] = !wingMainPanel.getWingRefiningType()[p];
	}

}
