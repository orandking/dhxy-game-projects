package org.come.until;

import java.io.IOException;
import java.math.BigDecimal;

import org.come.Jpanel.FrameMessageChangeJpanel;
import org.come.bean.SummonPetBean;
import org.come.entity.Goodstable;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;

/**
 * 类说明
 * 
 * @author 黄建彬
 * @date 2017年12月26日 新建
 * 
 *       处理物品属性值得一个静态处理类(背包物品解析类)
 */

public class ControlGoodsValuesUntil {
	/**
	 * 解析召唤兽物品
	 * 
	 * @throws IOException
	 */
	public static void getPetFromItem(Goodstable goodstable){
		SummonPetBean summonPetBean = new SummonPetBean();
		summonPetBean.setPetid(new BigDecimal(goodstable.getValue()));
		String mes = Agreement.getAgreement().summonpetAgreement(GsonUtil.getGsonUtil().getgson().toJson(summonPetBean));
		// 向服务器发送信息
		SendMessageUntil.toServer(mes);
		goodstable.goodxh(1);
		// 展示到聊天信息
		FrameMessageChangeJpanel.addtext(5,"恭喜您获得了" + goodstable.getGoodsname() + "召唤兽",null,null);
	}

}
