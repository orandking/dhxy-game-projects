package org.come.npc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import org.come.Frame.NPCJfram;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.NPCJpanel;
import org.come.action.NpcMenuAction;
import org.come.bean.RoleShow;
import org.come.model.Npctable;
import org.come.model.Robots;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.GsonUtil;
import org.come.until.SplitStringTool;
import org.come.until.UserMessUntil;
import org.come.until.Util;

import com.tool.ModerateTask.TaskMixDeal;
import com.tool.image.ImageMixDeal;

import come.tool.FightingData.FightingForesee;

/**
 * 野怪点击
 * 
 * @author Administrator
 */
public class Creeps implements NpcMenuAction {

	@Override
	public void menuControl(String type) {
		if (type.startsWith("我是来击杀你的")) {
			NPCJpanel npcJpanel=NPCJfram.getNpcJfram().getNpcjpanel();
			if (npcJpanel.getTaskMonster() != null) {
				if (TaskMixDeal.istrigger(0,npcJpanel.getTaskMonster())){
					taskGuai(UserMessUntil.getRobot(npcJpanel.getTaskMonster().getDId()+""), npcJpanel.getTaskMonster().getDName(),getND(type));
				}
			}else if (npcJpanel.getNpcInfoBean() != null) {
				Npctable ntb=npcJpanel.getNpcInfoBean().getNpctable();
				String binding = ntb.getBinding();
				if (binding != null&&!binding.equals("")) {
				    //孤竹城难度区分313611232
					if(Integer.valueOf(ntb.getNpcid())>=400166&&Integer.valueOf(ntb.getNpcid())<=400173){
                        if(getND(type)!=0){
                            binding=binding+getND(type);
                        }
                    }
					//大雁塔难度区分313611232
					if(Integer.valueOf(ntb.getNpcid())>=300268&&Integer.valueOf(ntb.getNpcid())<=300273){
						if(getND(type)!=0){
							binding=binding+getND(type);
						}
					}
					if (TaskMixDeal.istrigger(Integer.parseInt(npcJpanel.getNpcInfoBean().getNpctable().getNpcid()), null)){
						taskGuai(UserMessUntil.getRobot(binding), npcJpanel.getNpcInfoBean().getNpctable().getNpcname(),getND(type));
					}
				}
			}
		} else if (type.equals("满地宝物先抢一个在说") || type.equals("我是来劫道的") || type.equals("攻击")) {
			Minglei();
		}
	}
	/**获取难度*/
	public static int getND(String type){
		//"我是来击杀你的" "我是来击杀你的(困难难度)" ...
		if (type.length()==7) {return 0;}
		String ndString=type.substring(8,10);
		return ndString.equals("困难")?1:ndString.equals("卓越")?2:ndString.equals("地狱")?3:4;
	}
	/**传任务怪*/
	public static void taskGuai(Robots robots, String name, int nd) {
		// 判断是否在战斗
		if (robots == null||ImageMixDeal.userimg.getRoleShow().getFighting() != 0)
			return;
		String team = ImageMixDeal.userimg.getRoleShow().getTeam();
		if (!team.split("\\|")[0].equals(ImageMixDeal.userimg.getRoleShow().getRolename())) {
			return;
		}
		
			
		ImageMixDeal.userimg.getRoleShow().getPlayer_Paths().clear();
		FightingForesee fightingForesee = new FightingForesee();
		fightingForesee.setYidui(team);
		fightingForesee.setAlias(name);
		fightingForesee.setRobotid(robots.getRobotid());
		fightingForesee.setNd(nd);
		fightingForesee.setType(2);
		
		if (robots.getRobotid().equals("8000")) {
			if (team.split("\\|").length > 1) {
				ZhuFrame.getZhuJpanel().addPrompt2("只能单人击杀");
				return;
			}
		}
		
		String sendMes = Agreement.FightingForeseeAgreement(GsonUtil.getGsonUtil().getgson().toJson(fightingForesee));
		SendMessageUntil.toServer(sendMes);
	}
	/**传明雷怪*/
	public void Minglei() {
		RoleShow roleShow = ImageMixDeal.userimg.getRoleShow();
		// 判断是否在战斗
		if (roleShow.getFighting() != 0)
			return;
		NPCJpanel npcJpanel=NPCJfram.getNpcJfram().getNpcjpanel();
		if (npcJpanel.getMapMonsterBean().getType() != 0) {
			ZhuFrame.getZhuJpanel().addPrompt2("怪物正在忙碌中");
			return;
		}
		FightingForesee fightingForesee = new FightingForesee();
		fightingForesee.setType(1);
		int robotid = npcJpanel.getMapMonsterBean().getRobotid();
		//TODO 是否允许多人参与，type=4不带伙伴
		if (robotid == 651) {
			if (roleShow.getTeam().split("\\|").length > 1) {
				ZhuFrame.getZhuJpanel().addPrompt2("只能单人击杀");
				return;
			}
			fightingForesee.setType(4);
		}
		String team = roleShow.getTeam();
		if (!team.split("\\|")[0].equals(roleShow.getRolename())) {
			return;
		}
		fightingForesee.setI(npcJpanel.getMapMonsterBean().getI());
		fightingForesee.setYidui(team);
		roleShow.getPlayer_Paths().clear();
		String sendMes = Agreement.FightingForeseeAgreement(GsonUtil.getGsonUtil().getgson().toJson(fightingForesee));
		SendMessageUntil.toServer(sendMes);
	}
	static String ss="攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340" +
			"-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340" +
			"-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340" +
			"-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340" +
			"-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340" +
			"-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340" +
			"-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340" +
			"-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340" +
			"-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340" +
			"-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340" +
			"-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340" +
			"-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340" +
			"-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340-攻击-4340";
	/**传暗雷怪*/
	public static void yeguai() {
		// 判断是否在战斗
		if (ImageMixDeal.userimg.getRoleShow().getFighting() != 0)
			return;
            FightingForesee fightingForesee = new FightingForesee();
            String team = ImageMixDeal.userimg.getRoleShow().getTeam();
            if (!team.split("\\|")[0].equals(ImageMixDeal.userimg.getRoleShow().getRolename())) {
                return;
            }
            fightingForesee.setYidui(team);
//            fightingForesee.setCreepids(geListMoster(Util.mapmodel.getGamemap().getMonster(), fightingForesee.getYidui().split("\\|").length));
			//设置遇怪数量
            fightingForesee.setCreepids(geListMoster(Util.mapmodel.getGamemap().getMonster(), new Random().nextInt(4)+1));
//            fightingForesee.setCreepids(Arrays.asList(ss.split("-")));
            try {
                fightingForesee.setType(0);
                ImageMixDeal.userimg.getRoleShow().getPlayer_Paths().clear();
//                for(int i=0;i<10000;i++){
					String sendMes = Agreement.FightingForeseeAgreement(GsonUtil.getGsonUtil().getgson().toJson(fightingForesee));
					SendMessageUntil.toServer(sendMes);
//				}
            } catch (Exception e) {
                // TODO: handle exception
				e.printStackTrace();
            }
	}

	/**
	 * 天兵抓人 拒绝行贿
	 */
	public static void getfight(int type) {
		// 判断是否在战斗
		if (ImageMixDeal.userimg.getRoleShow().getFighting() != 0)
			return;
		FightingForesee fightingForesee = new FightingForesee();
		if (ImageMixDeal.userimg.getRoleShow().getTeamInfo() != null && !ImageMixDeal.userimg.getRoleShow().getTeamInfo().equals("")) {
			fightingForesee.setYidui(ImageMixDeal.userimg.getRoleShow().getTeamInfo());
		} else {
			fightingForesee.setYidui(ImageMixDeal.userimg.getRoleShow().getRolename());
		}
		try {
			fightingForesee.setType(type);
			ImageMixDeal.userimg.getRoleShow().getPlayer_Paths().clear();
			String sendMes = Agreement.FightingForeseeAgreement(GsonUtil.getGsonUtil().getgson().toJson(fightingForesee));
			SendMessageUntil.toServer(sendMes);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	/**产生暗雷怪*/
	public static List<String> geListMoster(String monsterStr, int playerNum) {
		List<String> monsters = new ArrayList<>();
		List<String> monsterList = SplitStringTool.splitString(monsterStr);
		for (int i = 0; i < playerNum * 2; i++) {
			if (i > playerNum && Util.random.nextInt(2) == 1) {
				break;
			}
			monsters.add(monsterList.get(Util.random.nextInt(monsterList.size())));
		}
		return monsters;
	}
}
