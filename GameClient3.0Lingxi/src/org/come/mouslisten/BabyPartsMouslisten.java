package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;

import org.come.Frame.TestChildJframe;
import org.come.Frame.ZhuFrame;
import org.come.entity.Baby;
import org.come.entity.Goodstable;
import org.come.good.BabyGood;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;

/**
 * 宝宝装备监听
 * @author Administrator
 */
public class BabyPartsMouslisten implements MouseListener{

	private int type;
	public BabyPartsMouslisten(int type) {
		super();
		this.type = type;
	}
    @Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		Baby baby=UserMessUntil.getbaby(TestChildJframe.getTestChildJframe().getTestChildJpanel().getBabyid());
		if (baby==null) {
			ZhuFrame.getZhuJpanel().addPrompt2("你没有选中的孩子");
			return;
		}
		BigDecimal id=baby.ChangePart(new BigDecimal(-1),type);
		Goodstable good=GoodsListFromServerUntil.fushis.get(id);
		if (good==null)return;
		if (TestChildJframe.getTestChildJframe().getTestChildJpanel().ChangeParts(baby,good,null,type)) {
			BabyGood.UpdaBaby(baby);	
		}else {
			baby.ChangePart(good.getRgid(),type);	
			ZhuFrame.getZhuJpanel().addPrompt2("背包已满");
			return;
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
