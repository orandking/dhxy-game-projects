package com.tool.btn;

import java.awt.event.MouseEvent;

import org.come.mouslisten.ChangeMouseSymbolMouslisten;

public class MouseStyleBtn extends MoBanBtn{

      private String FlagMes;
    
	public MouseStyleBtn(String iconpath, int type,String FlagMes) {
		super(iconpath, type);
		// TODO Auto-generated constructor stub
		this.FlagMes=FlagMes;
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
		ChangeMouseSymbolMouslisten.dianji(FlagMes);
	}
}
