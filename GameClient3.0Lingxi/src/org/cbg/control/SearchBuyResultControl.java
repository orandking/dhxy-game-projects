package org.cbg.control;

import com.tool.image.ImageMixDeal;
import com.tool.tcpimg.InputBean;
import org.cbg.bean.BuyBtnGetBean;
import org.cbg.frame.TraslationCommodityJFrame;
import org.cbg.frame.TrslationMainJframe;
import org.cbg.panel.TraslationCommodityMainJPane;
import org.come.Jpanel.FriendChatMessageJpanel;
import org.come.action.FromServerAction;
import org.come.bean.ChatBean;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

import java.math.BigDecimal;

/**
 * 藏宝阁购买按钮消息回调
 * 
 * @author Administrator
 * 
 */
public class SearchBuyResultControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub

		// 消息处理部分(转换为对应的类)
		BuyBtnGetBean sa = GsonUtil.getGsonUtil().getgson().fromJson(mes, BuyBtnGetBean.class);

		// sa.getMessages()s
		/**
		 * 重绘消息面板内容 最大页数赋值
		 */
		TraslationCommodityJFrame.getTraslationCommodityJFrame().getTraslationCommodityMainJPane().getNickname().setText(sa.getGoodsRoleName());
		TraslationCommodityJFrame.getTraslationCommodityJFrame().getTraslationCommodityMainJPane().getShoucangrenshu().setText(sa.getInGetPeoSum() + "人收藏");

		/**
		 * 展示当前对应面板
		 */
		//藏宝阁下单
		if(TrslationMainJframe.getTrslationMainJframe().getPanelOpen() != 7){
			FormsManagement.showForm(79);
		}else{
			//公示期联系卖家
			MessagrFlagUntil.ShowMessage(sa.getGoodsRoleName());
			TraslationCommodityMainJPane traslationCommodityMainJPane = TraslationCommodityJFrame.getTraslationCommodityJFrame().getTraslationCommodityMainJPane();
			InputBean bean=new InputBean(0, 2, new BigDecimal(traslationCommodityMainJPane.getWupinming().getName()), "["+traslationCommodityMainJPane.getWupinming().getText()+"]", "G");
			ChatBean chatBean = new ChatBean();
			chatBean.setRolename(ImageMixDeal.userimg.getRoleShow().getRolename());
			if (FriendChatMessageJpanel.getHyName() != null && !FriendChatMessageJpanel.getHyName().equals(""))
				chatBean.setFriendName(FriendChatMessageJpanel.getHyName());
			else
				chatBean.setFriendName(UserMessUntil.getChatFriendName());
			chatBean.setMessage("#28#r#G商品编号:"+traslationCommodityMainJPane.getNumber().getText()+
					"#r商品名称:#V"+GsonUtil.getGsonUtil().getgson().toJson(bean)+"#L");
			chatBean.setTime(Util.getTime());
			SendMessageUntil.toServer(Agreement.getAgreement().friendchatAgreement(GsonUtil.getGsonUtil().getgson().toJson(chatBean)));
			MessagrFlagUntil.ReceiveMessage(chatBean, chatBean.getFriendName());
			if (!FriendChatMessageJpanel.closeCk) {
				FormsManagement.HideForm(56);
			}
		}

	}

}
