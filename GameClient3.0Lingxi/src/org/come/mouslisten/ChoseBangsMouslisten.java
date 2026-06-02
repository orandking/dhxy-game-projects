package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Jpanel.ZhuJpanel;

import com.tool.btn.MyAWTEventListener;

/**
 * @author 黄建彬
 * @date : 2017年11月27日 下午3:49:17
 */
/**
 * 选择帮派聊天监听
 * 
 * @author Zy
 * 
 */
public class ChoseBangsMouslisten implements MouseListener {

	private ZhuJpanel zhuJpanel;

	public ChoseBangsMouslisten(ZhuJpanel zhuJpanel) {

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

		String msg = zhuJpanel.getLabbangs().getText();
		zhuJpanel.getDangqian().setText(msg);

		zhuJpanel.getLabnow().setVisible(false);
		zhuJpanel.getLabgroups().setVisible(false);
		zhuJpanel.getLabbangs().setVisible(false);
		zhuJpanel.getLabworld().setVisible(false);
		zhuJpanel.getLabnotice().setVisible(false);
		// 设置聊天类型
		MyAWTEventListener.setMesageType("帮派");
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
