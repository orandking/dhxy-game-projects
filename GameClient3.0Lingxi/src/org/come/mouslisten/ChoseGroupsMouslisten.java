package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Jpanel.ZhuJpanel;

import com.tool.btn.MyAWTEventListener;
/**
 * 设置队伍聊天监听
 * @author Zy
 *
 */
public class ChoseGroupsMouslisten implements MouseListener {

    private ZhuJpanel zhuJpanel;
	
	public ChoseGroupsMouslisten(ZhuJpanel zhuJpanel) {
		
		this.zhuJpanel = zhuJpanel;
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseReleased(MouseEvent e) {
		
		String msg = zhuJpanel.getLabgroups().getText();
		zhuJpanel.getDangqian().setText(msg);
		
		zhuJpanel.getLabnow().setVisible(false);
		zhuJpanel.getLabgroups().setVisible(false);
		zhuJpanel.getLabbangs().setVisible(false);
		zhuJpanel.getLabworld().setVisible(false);
		zhuJpanel.getLabnotice().setVisible(false);
		//设置聊天类型
		MyAWTEventListener.setMesageType("队伍");
		zhuJpanel.getChoseDangQianMounslisten().setWhether(true);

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
