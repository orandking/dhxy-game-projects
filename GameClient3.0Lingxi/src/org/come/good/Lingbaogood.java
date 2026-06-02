package org.come.good;

import org.come.Frame.LingbaoJframe;
import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.model.Lingbao;
import org.come.mouslisten.GoodsMouslisten;
import org.come.until.ExpIncreaseUntil;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserData;

import com.tool.role.RoleLingFa;

/**灵宝类物品使用*/
public class Lingbaogood {
	/**灵法宝经验丹*/
	public static void baoExp(Goodstable goodstable,int goodPlace){
		Lingbao lingbao=RoleLingFa.getRoleLingFa().getChoseBao();
		if (lingbao==null) {
			 ZhuFrame.getZhuJpanel().addPrompt2("你没有选中的灵宝");
			 return;
		}
		try {
			//经验值
			int addvalue = Integer.parseInt(goodstable.getValue().split("=")[1]);
			ExpIncreaseUntil.IncreaseLFExp(lingbao,addvalue);
			LingbaoJframe.getLingbaoJframe().getLingbaoJpanel().getLingbaoCardJpanel().getAttributeJpanel().sj(lingbao);
		    UserData.upling(lingbao);
			goodstable.setUsetime(goodstable.getUsetime()-1);
			GoodsMouslisten.gooduse(goodstable,1);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	/**符石使用*/
	public static void fushi(Goodstable goodstable,int goodPlace){
	    //先判断灵宝界面是否有选中的灵宝
        Lingbao lingbao=RoleLingFa.getRoleLingFa().getChoseBao();
		if (lingbao==null) {
			 ZhuFrame.getZhuJpanel().addPrompt2("你没有选中的灵宝");
			 return;
		}
		if (lingbao.getBaotype().equals("法宝")) {
			 ZhuFrame.getZhuJpanel().addPrompt2("法宝不能打符石");
			 return;
		}

        //先判断灵宝是否有足够的格子
    	String[] fuids=null;
    	if (lingbao.getFushis()!=null&&!lingbao.getFushis().equals("")) {
    		fuids=lingbao.getFushis().split("\\|");
		}
    	if ((fuids==null&&lingbao.getFusum()>0)||(fuids!=null&&fuids.length<lingbao.getFusum())) {
			//在判断否有由同类型的符石存在
    		if (RoleLingFa.getRoleLingFa().fushity(fuids, goodstable.getGoodsname())) {
		    //开始装备
    			RoleLingFa.getRoleLingFa().fushichange(lingbao, goodstable, true);
                GoodsListFromServerUntil.Deleted(goodPlace+GoodsListFromServerUntil.Pagenumber*24);
			}else {
				ZhuFrame.getZhuJpanel().addPrompt2("你已经穿戴了同类型的符石");
			}
		}			
	}	
}
