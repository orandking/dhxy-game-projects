package com.tool.btn;

import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.SwingConstants;

import org.come.Jpanel.SupportListJpanel;

import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;

public class SupportBtn extends MoBanBtn {
    //0上 1下 2顶 3底
	private SupportListJpanel jpanel;
	private int p;
	public SupportBtn(String iconpath,int type,int p,SupportListJpanel jpanel) {
		super(iconpath, type);
		// TODO Auto-generated constructor stub
		this.p=p;
		this.jpanel=jpanel;
	}
	public SupportBtn(String iconpath, int type,int p,String text,SupportListJpanel jpanel) {
		// TODO Auto-generated constructor stub
		super(iconpath, type, UIUtils.COLOR_BTNTEXT);
		this.setText(text);
		this.setFont(UIUtils.TEXT_FONT);
		setVerticalTextPosition(SwingConstants.CENTER);
		setHorizontalTextPosition(SwingConstants.CENTER);
		this.p=p;
		this.jpanel = jpanel;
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
		// TODO Auto-generated method stub
		//获取当前选中的位置
		int w=jpanel.getListpet().getSelectedIndex();
		if (w==-1) {
			return;
		}
		RoleData data=RoleData.getRoleData();
		List<String> list=null;
		//0上 1下 2顶 3底
		if (p==0) {
			list=data.CHelpBb(w, w-1);	
		}else if (p==1) {
			list=data.CHelpBb(w, w+1);	
		}else if (p==2) {
			list=data.CHelpBb(w, 0);	
		}else {
			list=data.CHelpBb(w, 99);	
		}
		if (list!=null) {
			jpanel.init(list);	
		}
		
	}

}
