package org.come.mouslisten;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.BorderFactory;
import javax.swing.JLabel;

import org.come.Frame.ZhuFrame;
import org.come.bean.BuyShopBean;
import org.come.bean.LoginResult;
import org.come.model.Eshop;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.GsonUtil;
import org.come.until.Util;

import com.tool.role.RoleData;

/**
 * 积分购买商品
 * @author Administrator
 *
 */
public class ShopingOnlineBuyBtnForXianYuMouslisten implements MouseListener {

	private JLabel jButton;// 点击的按钮对象

	private Eshop eshop;// 商品信息

	public ShopingOnlineBuyBtnForXianYuMouslisten(Eshop eshop, JLabel jButton) {
		this.eshop = eshop;
		this.jButton = jButton;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mousePressed(MouseEvent e) {
		// 判断背包是否解锁
		if (Util.isM()) {return;}
		if (!Util.canBuyOrno) {
			ZhuFrame.getZhuJpanel().addPrompt2("背包没有解锁!!");
			return;
		}
		if (!GoodsListFromServerUntil.sureCanBuyOrNo(eshop.getEshopiid())) {
			ZhuFrame.getZhuJpanel().addPrompt2("背包空间不足!");
			return;
		}
		LoginResult loginResult=RoleData.getRoleData().getLoginResult();
		int jg=Integer.parseInt(eshop.getEshopprice());
        if (loginResult.getMoney()<jg) {
        	ZhuFrame.getZhuJpanel().addPrompt2("没有足够的积分!");
			return;
		}
		try {
			BuyShopBean bean=new BuyShopBean();
			bean.setAte(0);
            bean.setCd(eshop.getEshopid());
            bean.setSum(1);
            String senmes = Agreement.getAgreement().nbuyAgreement(GsonUtil.getGsonUtil().getgson().toJson(bean));
			SendMessageUntil.toServer(senmes);
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseEntered(MouseEvent e) {
		jButton.setBorder(BorderFactory.createLineBorder(Color.red));

	}

	@Override
	public void mouseExited(MouseEvent e) {
		jButton.setBorder(null);

	}

}
