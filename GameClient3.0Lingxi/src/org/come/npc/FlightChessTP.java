package org.come.npc;

import org.come.Frame.NPCJfram;
import org.come.Frame.ZhuFrame;
import org.come.action.NpcMenuAction;
import org.come.entity.Goodstable;
import org.come.model.Door;
import org.come.mouslisten.GoodsMouslisten;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.Util;

import com.tool.ModerateTask.TaskMixDeal;
import com.tool.image.ImageMixDeal;

/**
 * 飞行旗传送
 * 
 * @author Administrator
 * 
 */
public class FlightChessTP implements NpcMenuAction {

	@Override
	public void menuControl(String type) {
		if (!TaskMixDeal.istp()) {
			ZhuFrame.getZhuJpanel().addPrompt2("传送限制");
			return;
		}
		if (type.equals("快送我去")) {
			TP1();
		} else if (type.equals("新增坐标")) {
			TP2();
		} else if (type.equals("删除路标")) {
			TP3();
		} else if (type.equals("重新做路标")) {
			TP4();
		}
	}

	/** 快送我去 */
	public void TP1() {
		String[] vs = NPCJfram.getNpcJfram().getNpcjpanel().getGood().getValue().split("\\|");
		String[] cishu = vs[vs.length - 1].split("=");
		int sum = Integer.parseInt(cishu[1]);
		sum--;
		String[] path = null;
		StringBuffer buffer = new StringBuffer();
		for (int i = 0; i < vs.length - 1; i++) {
			if (buffer.length() != 0) {
				buffer.append("|");
			}
			buffer.append(vs[i]);
			if (path == null) {
				String[] pathv = vs[i].split("=")[1].split(",");
				String wz = pathv[1] + "(" + pathv[2] + "," + pathv[3] + ")";
				if (wz.equals(NPCJfram.getNpcJfram().getNpcjpanel().getFvalue()[0])) {
					path = pathv;
				}
			}
		}
		if (buffer.length() != 0) {
			buffer.append("|");
		}
		buffer.append(cishu[0]);
		buffer.append("=");
		buffer.append(sum);
		if (path != null) {
			NPCJfram.getNpcJfram().getNpcjpanel().getGood().setValue(buffer.toString());
			if (sum <= 0)
				NPCJfram.getNpcJfram().getNpcjpanel().getGood().setUsetime(0);
			GoodsMouslisten.gooduse(NPCJfram.getNpcJfram().getNpcjpanel().getGood(), 2);
			if (sum <= 0)
				GoodsListFromServerUntil.Deletebiaoid(NPCJfram.getNpcJfram().getNpcjpanel().getGood().getRgid());

			Door door = new Door();
			door.setDoormap(path[0]);
			door.setDoorpoint(path[2] + "|" + path[3]);
			try {
				TP.tp(door,1);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	/** 新增坐标 */
	public void TP2() {
		String[] vs = NPCJfram.getNpcJfram().getNpcjpanel().getGood().getValue().split("\\|");
		String ky = vs[vs.length - 1];
		String path = "传送=" + ImageMixDeal.userimg.getRoleShow().getMapid() + "," + Util.mapmodel.getGamemap().getMapname() + ","
				+ ImageMixDeal.userimg.getRoleShow().getX() + "," + ImageMixDeal.userimg.getRoleShow().getY();
		StringBuffer buffer = new StringBuffer();
		for (int i = 0; i < vs.length - 1; i++) {
			if (buffer.length() != 0) {
				buffer.append("|");
			}
			buffer.append(vs[i]);
		}
		if (buffer.length() != 0) {
			buffer.append("|");
		}
		buffer.append(path);
		if (buffer.length() != 0) {
			buffer.append("|");
		}
		buffer.append(ky);
		ZhuFrame.getZhuJpanel().addPrompt2("路标已添加");
		NPCJfram.getNpcJfram().getNpcjpanel().getGood().setValue(buffer.toString());
		GoodsMouslisten.gooduse(NPCJfram.getNpcJfram().getNpcjpanel().getGood(), 2);
	}

	/** 删除路标 */
	public void TP3() {
		String[] vs = NPCJfram.getNpcJfram().getNpcjpanel().getGood().getValue().split("\\|");
		String ky = vs[vs.length - 1];
		String path = "";
		StringBuffer buffer = new StringBuffer();
		for (int i = 0; i < vs.length - 1; i++) {
			if (path != null) {
				String[] pathv = vs[i].split("=")[1].split(",");
				String wz = pathv[1] + "(" + pathv[2] + "," + pathv[3] + ")";
				if (wz.equals(NPCJfram.getNpcJfram().getNpcjpanel().getFvalue()[0])) {
					vs[i] = null;
					path = null;
				}
			}
			if (vs[i] != null) {
				if (buffer.length() != 0) {
					buffer.append("|");
				}
				buffer.append(vs[i]);
			}
		}
		if (buffer.length() != 0) {
			buffer.append("|");
		}
		buffer.append(ky);
		ZhuFrame.getZhuJpanel().addPrompt2("路标已删除");
		NPCJfram.getNpcJfram().getNpcjpanel().getGood().setValue(buffer.toString());
		GoodsMouslisten.gooduse(NPCJfram.getNpcJfram().getNpcjpanel().getGood(), 2);
	}

	/** 重新做路标 */
	public void TP4() {
		FlightRedraw(NPCJfram.getNpcJfram().getNpcjpanel().getGood(), 0);
	}

	/** 给传送旗做路标 0是旧旗子 其他数是新旗子的使用次数 */
	public static void FlightRedraw(Goodstable good, int leixing) {
		if (!TaskMixDeal.istp()) {
			ZhuFrame.getZhuJpanel().addPrompt2("传送限制");
			return;
		}
		String[] vs = NPCJfram.getNpcJfram().getNpcjpanel().getGood().getValue().split("\\|");
		String ky = null;
		if (leixing != 0) {
			ky = "可用次数=" + leixing;
		} else {
			ky = vs[vs.length - 1];
		}
		String path = "传送=" + ImageMixDeal.userimg.getRoleShow().getMapid() + "," + Util.mapmodel.getGamemap().getMapname() + ","
				+ ImageMixDeal.userimg.getRoleShow().getX() + "," + ImageMixDeal.userimg.getRoleShow().getY();
		StringBuffer buffer = new StringBuffer();
		for (int i = 0; i < vs.length - 1; i++) {

			if (path != null) {
				String[] pathv = vs[i].split("=")[1].split(",");
				String wz = pathv[1] + "(" + pathv[2] + "," + pathv[3] + ")";
				if (wz.equals(NPCJfram.getNpcJfram().getNpcjpanel().getFvalue()[0])) {
					vs[i] = path;
					path = null;
				}
			}
			if (buffer.length() != 0) {
				buffer.append("|");
			}
			buffer.append(vs[i]);
		}
		if (buffer.length() != 0) {
			buffer.append("|");
		}
		buffer.append(ky);
		ZhuFrame.getZhuJpanel().addPrompt2("已经重新做好路标");
		NPCJfram.getNpcJfram().getNpcjpanel().getGood().setValue(buffer.toString());
		GoodsMouslisten.gooduse(NPCJfram.getNpcJfram().getNpcjpanel().getGood(), 2);
	}
}
