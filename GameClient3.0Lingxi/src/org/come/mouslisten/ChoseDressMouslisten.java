package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;

import org.come.Frame.ImageDressJframe;
import org.come.Frame.TaobaoCourtMainJframe;
import org.come.Jpanel.ImageDressJpanel;
import org.come.Jpanel.TaobaoCourtSplendidJpanel;
import org.come.model.Eshop;

import com.tool.role.RoleTX;

public class ChoseDressMouslisten implements MouseListener {

	private int type;
	private int caozuo;

	public ChoseDressMouslisten(int type, int caozuo) {
		this.type = type;
		this.caozuo = caozuo;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mousePressed(MouseEvent e) {
		ImageDressJpanel dressJpanel = ImageDressJframe.getImageDressJframe().getDressJpanel();
		if (caozuo == 1) {
			// 人物面板点击
			if (type == 1) {// 特效
				dressJpanel.getBtnTx().setIcon(dressJpanel.getIcon0());
				dressJpanel.getBtnZsp().setIcon(dressJpanel.getIcon3());
				dressJpanel.getBtnZj().setIcon(dressJpanel.getIcon5());
			} else if (type == 2) {// 装饰品
				dressJpanel.getBtnTx().setIcon(dressJpanel.getIcon1());
				dressJpanel.getBtnZsp().setIcon(dressJpanel.getIcon2());
				dressJpanel.getBtnZj().setIcon(dressJpanel.getIcon5());
			} else if (type == 3) {// 足迹
				dressJpanel.getBtnTx().setIcon(dressJpanel.getIcon1());
				dressJpanel.getBtnZsp().setIcon(dressJpanel.getIcon3());
				dressJpanel.getBtnZj().setIcon(dressJpanel.getIcon4());
			}
			RoleTX.getRoleTX().Toggle(type - 1, 0);
		} else if (caozuo == 2) {
			TaobaoCourtSplendidJpanel taobaoCourtSplendidJpanel = TaobaoCourtMainJframe.getTaobaoCourtJframe()
					.getTaobaoCourtMainJpanel().getTaobaoCourtCardJpanel().getTaobaoCourtSplendidJpanel();
			if (type == 1) {// 特效
				taobaoCourtSplendidJpanel.getBtnTx().setIcon(dressJpanel.getIcon0());
				taobaoCourtSplendidJpanel.getBtnZsp().setIcon(dressJpanel.getIcon3());
				taobaoCourtSplendidJpanel.getBtnZj().setIcon(dressJpanel.getIcon5());
				taobaoCourtSplendidJpanel.setType(11);
			} else if (type == 2) {// 装饰品
				taobaoCourtSplendidJpanel.getBtnTx().setIcon(dressJpanel.getIcon1());
				taobaoCourtSplendidJpanel.getBtnZsp().setIcon(dressJpanel.getIcon2());
				taobaoCourtSplendidJpanel.getBtnZj().setIcon(dressJpanel.getIcon5());
				taobaoCourtSplendidJpanel.setType(12);
			} else if (type == 3) {// 足迹
				taobaoCourtSplendidJpanel.getBtnTx().setIcon(dressJpanel.getIcon1());
				taobaoCourtSplendidJpanel.getBtnZsp().setIcon(dressJpanel.getIcon3());
				taobaoCourtSplendidJpanel.getBtnZj().setIcon(dressJpanel.getIcon4());
				taobaoCourtSplendidJpanel.setType(13);
			}
			// 获取该类别所展示的物品信息
			List<Eshop> lEshops = taobaoCourtSplendidJpanel.returnlEshops(taobaoCourtSplendidJpanel.getType());
			if (lEshops == null || (lEshops != null && lEshops.size() <= 0))
				return;
			taobaoCourtSplendidJpanel.setNowpage(1);
			// 刷新界面
			taobaoCourtSplendidJpanel.refreshDbgSplendid(lEshops, taobaoCourtSplendidJpanel.getNowpage());
		}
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
