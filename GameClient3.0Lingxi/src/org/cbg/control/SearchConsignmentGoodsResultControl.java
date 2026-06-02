package org.cbg.control;

import org.cbg.bean.SearchGoodsResultBean;
import org.cbg.frame.TrslationMainJframe;
import org.cbg.panel.TraslationWantSendCardJpanel;
import org.come.action.FromServerAction;
import org.come.until.GsonUtil;

/**
 * 藏宝阁物品搜索类回调
 * 
 * @author Administrator
 * 
 */
public class SearchConsignmentGoodsResultControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
	    TraslationWantSendCardJpanel traslationWantSendCardJpanel = TrslationMainJframe.getTrslationMainJframe().getTrslationMainJpanel().getTranslationMainCardJpanel().getTraslationWantSentJpanel().getTraslationWantSendCardJpanel();
		// 消息处理部分
		SearchGoodsResultBean bean = GsonUtil.getGsonUtil().getgson().fromJson(mes, SearchGoodsResultBean.class);
		traslationWantSendCardJpanel.getTraslationWantSentYijishangpinJpanel().MyShow(bean);
		// /**
		// * 当点击我要卖之已寄售品时的结果处理
		// */
		// /**
		// * 添加数据
		// */
		// TraslationTableYijishangpinUntil.setTableModel(
		// TraslationWantSentYijishangpinJpanel
		// .getTraslationWantSentYijishangpinJpanel()
		// .getjScrollPane(), sa.getSalegoods());
		// /**
		// * 设置最大页数
		// */
		// TraslationWantSentYijishangpinJpanel
		// .getTraslationWantSentYijishangpinJpanel().setPage(
		// sa.getTotal());
		//
		// /**
		// * 展示页面
		// */
		// TraslationWantSendCardJpanel
		// .getTraslationWantSendCardJpanel()
		// .getVcarCardLayout()
		// .show(TraslationWantSendCardJpanel
		// .getTraslationWantSendCardJpanel(),
		// "yijishoupin");
	}

}
