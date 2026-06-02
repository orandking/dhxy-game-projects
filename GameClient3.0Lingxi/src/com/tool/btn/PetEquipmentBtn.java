package com.tool.btn;

import java.awt.event.MouseEvent;

import javax.swing.SwingConstants;

import org.come.summonequip.JframeSummonEquipMain;
import org.come.until.FormsManagement;
import org.come.until.Util;

import com.tool.tcpimg.UIUtils;

public class PetEquipmentBtn extends MoBanBtn {

	private int caozuo;

	public PetEquipmentBtn(String iconpath, int type, String text, int caozuo) {
		super(iconpath, type,UIUtils.COLOR_BTNPUTONG);
		this.caozuo = caozuo;
		setText(text);
		 setFont(UIUtils.TEXT_HY16);
		setVerticalTextPosition(SwingConstants.CENTER);
		setHorizontalTextPosition(SwingConstants.CENTER);
	}

	@Override
	public void chooseyes() {
		// TODO Auto-generated method stub

	}

	@Override
	public void chooseno() {
		// TODO Auto-generated method stub

	}

	@Override
	public void nochoose(MouseEvent e) {
		if (caozuo == 1) {
		    /**判断是否解锁*/
            if(Util.isCanBuyOrno()){
                return;
            }
			FormsManagement.HideForm(67);
			JframeSummonEquipMain.getJframeSummonEquipMain().getJpanelSummonEquipMain().changeMenuView(-1);
			FormsManagement.showForm(91);
		}
	}

}
