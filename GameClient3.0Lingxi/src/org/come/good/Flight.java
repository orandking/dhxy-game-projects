package org.come.good;

import org.come.Frame.NPCJfram;
import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.mouslisten.GoodsMouslisten;
import org.come.npc.TP;
import org.come.until.Util;

import com.tool.ModerateTask.TaskMixDeal;
import com.tool.image.ImageMixDeal;

/**
 * 飞行棋子
 * 
 * @author Administrator
 * 
 */
public class Flight {
	/**
	 * 传送旗子使用
	 */
	public static void Flightchess(Goodstable goodstable, long type) {
		if (!TaskMixDeal.istp()) {
			ZhuFrame.getZhuJpanel().addPrompt2("传送限制");
			return;
		}
		String flag = Util.mapmodel.getGamemap().getMapflag();
		if (flag == null||!flag.equals("1")||ImageMixDeal.userimg.getTeams()==null) {
			ZhuFrame.getZhuJpanel().addPrompt2("限制飞行旗类道具");
			return;
		}
		
		// 判断是否已经做好路标
		if (goodstable.getValue() != null && !goodstable.getValue().equals("")) {
			NPCJfram.getNpcJfram().getNpcjpanel().setNpcInfoBean(null);//npc操作距离
			// 做好路标
			NPCJfram.getNpcJfram().getNpcjpanel().FlightMsgS(goodstable);
		} else {
			// 未做好路标
			int sum = 0;
			if (type == 2010) {
				sum = 10;
			} else if (type == 2011) {
				sum = 1;
			} else if (type == 2012) {
				sum = 99;
			}
			TP.FlightRedraw(goodstable, sum);
			GoodsMouslisten.gooduse(goodstable, 2);
		}
	}
}
