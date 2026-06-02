package org.come.good;

import org.come.Frame.ZhuFrame;
import org.come.bean.PrivateData;
import org.come.bean.Skill;
import org.come.entity.Goodstable;
import org.come.mouslisten.GoodsMouslisten;
import org.come.until.AnalysisString;
import org.come.until.SendRoleAndRolesummingUntil;
import org.come.until.UserMessUntil;

import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;

/**
 * 消耗物品
 * 
 * @author Administrator
 * 
 */
public class Consumptions {
	/**
	 * 传入消耗物品属性
	 * 
	 * type==1表示是玩家的 2表示召唤兽
	 */
	public static void Consumption(Goodstable goodstable, String value) {
		// 消耗物品的属性
		long[] xiaohao = AnalysisString.xiaohao(value);
		// 技能熟练度
		if (xiaohao[4] != 0) {
			int use=goodstable.getUsetime();
			skillProficiency(goodstable, (int) xiaohao[4]);
			if (use!=goodstable.getUsetime()) {
				goodstable.setUsetime(use);
			}else {
				goodstable.goodxh(1);
				GoodsMouslisten.gooduse(goodstable,1);
				SendRoleAndRolesummingUntil.sendRole(RoleData.getRoleData().getPrivateData());	
			}		
			return;
		}
	}
	/**判断技能那个技能需要增加熟练度*/
	public static boolean skillProficiency(Goodstable goodPlace, int addsld) {
	    PrivateData data=RoleData.getRoleData().getPrivateData();
		int sld = AnalysisString.shuliandu(ImageMixDeal.userimg.getRoleShow().getGrade());
		String[] vs=data.getSkill("S");
		if (vs==null) {
			ZhuFrame.getZhuJpanel().addPrompt2("你还未学习技能");
			goodPlace.setUsetime(goodPlace.getUsetime() + 1);
			return false;
		}
		boolean a=false;
		for (int i = 0; i < vs.length; i++) {
			String[] vs2=vs[i].split("_");
			double usersld = Double.parseDouble(vs2[1]);
            if (sld<=usersld) {continue;}
			Skill skill=UserMessUntil.getSkillId(vs2[0]);
			if (skill==null) {continue;}
			if (sld<usersld+addsld) {
			    addsld=(int)(sld-usersld);
		    }
			usersld+=addsld;
			ZhuFrame.getZhuJpanel().addPrompt2("你的"+skill.getSkillname()+"获得"+addsld+"熟练度");
			a=true;
			vs[i]=vs2[1]+"_"+(int)usersld;
			StringBuffer buffer=new StringBuffer();
			for (int j = 0; j < vs.length; j++) {
				if (buffer.length()!=0) {buffer.append("#");}
				buffer.append(vs[j]);
			}
			data.setSkills("S",buffer.toString());
			SendRoleAndRolesummingUntil.sendRole(data);
			break;
		}
		if (!a) {
		    ZhuFrame.getZhuJpanel().addPrompt2("技能熟练度已满!");
		    goodPlace.setUsetime(goodPlace.getUsetime() + 1);
	    }
		return false;
	}
}
