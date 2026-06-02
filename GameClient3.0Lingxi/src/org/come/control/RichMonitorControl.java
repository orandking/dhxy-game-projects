package org.come.control;

import org.come.Frame.ZhuFrame;
import org.come.action.FromServerAction;
import org.come.entity.Goodstable;
import org.come.entity.RoleSummoning;
import org.come.model.Lingbao;
import org.come.until.GsonUtil;

import java.util.List;

public class RichMonitorControl implements FromServerAction {
	@Override
	public void controlMessFromServer(String mes, String type) {
		// TODO Auto-generated method stub
		//System.out.println(mes);
		if (mes.startsWith("2")) {
			mes = mes.substring(1);
			Goodstable goodstable = GsonUtil.getGsonUtil().getgson().fromJson(mes, Goodstable.class);
			ZhuFrame.getZhuJpanel().creatgoodtext2(goodstable);
		} else if (mes.startsWith("3")) {
			mes = mes.substring(1);
			RoleSummoning pet = GsonUtil.getGsonUtil().getgson().fromJson(mes, RoleSummoning.class);
			ZhuFrame.getZhuJpanel().creatpettext2(pet,null);
		} else if (mes.startsWith("4")) {
			mes = mes.substring(1);
			Lingbao lingbao = GsonUtil.getGsonUtil().getgson().fromJson(mes, Lingbao.class);
			ZhuFrame.getZhuJpanel().creatlingtext2(lingbao);
		} else if (mes.startsWith("5")) {
			mes = mes.substring(1);
			int wz = mes.indexOf("//");
			String pett = mes.substring(wz + 2);
			String goodtables = mes.substring(0, wz);
			RoleSummoning pet = GsonUtil.getGsonUtil().getgson().fromJson(pett, RoleSummoning.class);
			List<Goodstable> goods = com.alibaba.fastjson.JSONObject.parseArray(goodtables, Goodstable.class);
			ZhuFrame.getZhuJpanel().creatpettext2(pet,goods);
		}
	}

}
