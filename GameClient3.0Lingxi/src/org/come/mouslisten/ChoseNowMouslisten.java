package org.come.mouslisten;

import java.awt.event.MouseEvent;
/**
 * @author 郑吉利
 * @date : 2017年11月22日 下午8:47:16
 * 
 * 选择输入信息的范围
 */
import java.awt.event.MouseListener;

import org.come.Jpanel.ZhuJpanel;

import com.tool.btn.MyAWTEventListener;

/**
 * 设置当前聊天监听
 * 
 * @author Zy
 * 
 */
public class ChoseNowMouslisten implements MouseListener {

	private ZhuJpanel zhuJpanel;

	public ChoseNowMouslisten(ZhuJpanel zhuJpanel) {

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
		// TODO Auto-generated method stub

		String msg = zhuJpanel.getLabnow().getText();
		zhuJpanel.getDangqian().setText(msg);
		
		zhuJpanel.getLabnow().setVisible(false);
		zhuJpanel.getLabgroups().setVisible(false);
		zhuJpanel.getLabbangs().setVisible(false);
		zhuJpanel.getLabworld().setVisible(false);
		zhuJpanel.getLabnotice().setVisible(false);
		// 设置消息类型
		MyAWTEventListener.setMesageType("当前");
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
