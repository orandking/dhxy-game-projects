package org.cbg.control;

import org.cbg.frame.TrslationMainJframe;
import org.cbg.panel.TraslationMyMessageJpanel;
import org.come.action.FromServerAction;

/**
 * 藏宝阁删除消息类回调
 * 
 * @author Administrator
 * 
 */
public class SearchDeleteMessageResultControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub

		// 消息处理部分
		// Integer sa = GsonUtil.getGsonUtil().getgson()
		// .fromJson(mes, Integer.class);
		// switch (sa) {
		// case 1:
		// // MapAction.serverAction.get(AgreementUtil.CBGSearch6);
		// break;
		// case 2:
		//
		// break;
		//
		// default:
		// break;
		// }
	    TraslationMyMessageJpanel traslationMyMessageJpanel = TrslationMainJframe.getTrslationMainJframe().getTrslationMainJpanel().getTranslationMainCardJpanel().getTraslationMyMessageJpanel();
		traslationMyMessageJpanel.getjScrollPane().getViewport().getView().repaint();
		traslationMyMessageJpanel.getjScrollPane().updateUI();
		traslationMyMessageJpanel.getjScrollPane().invalidate();
		traslationMyMessageJpanel.getjScrollPane().validate();
		traslationMyMessageJpanel.getjScrollPane().repaint();

	}

}
