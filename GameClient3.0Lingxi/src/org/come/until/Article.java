package org.come.until;

import java.awt.Image;
import java.math.BigDecimal;

import javax.swing.ImageIcon;

import come.tool.handle.HandleState;
import org.come.Frame.ZhuFrame;
import org.come.bean.LoginResult;
import org.come.entity.RoleSummoning;

import com.tool.pet.PetProperty;
import com.tool.role.GetExp;
import com.tool.role.RoleData;
import com.tool.role.RoleProperty;
import com.tool.time.TimeLimit;
import come.tool.Fighting.FightingManData;
import come.tool.Fighting.FightingMixDeal;

/**
 * 血条 蓝条 经验条控制
 * 
 * @author Administrator
 * 
 */
public class Article {

	/**
	 * 根据战斗数据绘制人物血条蓝条
	 * 
	 * @param hpchange
	 */
	public static void fightingarticlehp(FightingManData data, long hpchange) {
		try {
			if (data.getType() == 0) {
				if (FightingMixDeal.isFightType()) {//pk不掉血法,显示数据还是满的
					RoleData.getRoleData().getLoginResult().setHp(new BigDecimal(hpchange));
				}
				ZhuFrame.getZhuJpanel().getRolehp().setIcon(articlesize(hpchange, data.getHp_Total(), 0, 0));
			} else if (data.getType() == 1) {
				// 绘制召唤兽
				RoleSummoning bb = bb(data.getId());
				if (bb != null) {
					if (FightingMixDeal.isFightType() && TimeLimit.getLimits().getLimit("VIP") == null) {
						xiugaibb(bb, hpchange, data.getMp_Current());
					}
					//战斗中点击召唤兽血条显示错误
//					if (FightingMixDeal.isFightType()) {
//						xiugaibb(bb, hpchange, data.getMp_Current());
//					}
					ZhuFrame.getZhuJpanel().getBbhp().setIcon(articlesize(hpchange, data.getHp_Total(), 0, 1));
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}

	public static void fightingarticlemp(FightingManData data, long mpchange) {
		try {
			if (data.getType() == 0) {
				// 绘制人物
				if (FightingMixDeal.isFightType()) {
					RoleData.getRoleData().getLoginResult().setMp(new BigDecimal(mpchange));
				}
				ZhuFrame.getZhuJpanel().getRolemp().setIcon(articlesize(mpchange, data.getMp_Total(), 1, 0));
			} else if (data.getType() == 1) {
				// 绘制召唤兽
				RoleSummoning bb = bb(data.getId());
				if (bb != null) {
					if (FightingMixDeal.isFightType() && TimeLimit.getLimits().getLimit("VIP") == null) {
						xiugaibb(bb, data.getHp_Current(), mpchange);
					}
					ZhuFrame.getZhuJpanel().getBbmp().setIcon(articlesize(mpchange, data.getMp_Total(), 1, 1));
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * 根据id找到指定的召唤兽
	 */
	public static RoleSummoning bb(int id) {
		for (int i = 0; i < UserMessUntil.getPetListTable().size(); i++) {
			if (UserMessUntil.getPetListTable().get(i).getSid().intValue() == id) {
				return UserMessUntil.getPetListTable().get(i);
			}
		}
		return null;
	}

	/**
	 * 修改召唤兽血量 蓝量
	 */
	public static void xiugaibb(RoleSummoning bb, long hp, long mp) {
		if (bb != null) {
			int[] pets = PetProperty.getPetHMASp(bb);
			if (hp >= pets[0]) {
				bb.setBasishp(pets[0]);
			} else if (hp <= 0) {
				bb.setBasishp(0);
			} else {
				bb.setBasishp(hp);
			}
			if (mp >= pets[1]) {
				bb.setBasismp(pets[1]);
			} else if (mp <= 0) {
				bb.setBasismp(0);
			} else {
				bb.setBasismp(mp);
			}

		}
	}

	/**
	 * 数据修改 总 当 变
	 */
	public static long xiugai(long z, long d, long c) {
		if (d + c > z) {
			return z;
		} else if (d + c < 0) {
			return 0;
		} else {
			return d + c;
		}
	}

	/**
	 * 绘制人物血条蓝条经验条
	 */
	public static void manxie(LoginResult loginResult) {
		try {
			ZhuFrame.getZhuJpanel().getRoleexe().setIcon(articlesize(loginResult.getExperience().longValue(), GetExp.getRoleExp(loginResult.getTurnAround(), AnalysisString.lvlint(loginResult.getGrade())), 2, 0));
			ZhuFrame.getZhuJpanel().getRolehp().setIcon(articlesize(loginResult.getHp().longValue(), RoleProperty.getHp(loginResult), 0, 0));
			ZhuFrame.getZhuJpanel().getRolemp().setIcon(articlesize(loginResult.getMp().longValue(), RoleProperty.getMp(loginResult), 1, 0));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * 召唤兽血条蓝条经验条初始化 召唤兽信息为空 是休息清空条
	 */
	public static void souxie(RoleSummoning pet) {
		try {
			if (pet != null) {
				ZhuFrame.getZhuJpanel().getBbexe().setIcon(articlesize(pet.getExp().longValue(), GetExp.getBBExp(pet.getTurnRount(), AnalysisString.petLvlint(pet.getGrade())), 2, 1));
				//战斗中点击召唤兽血条显示错误
				if(FightingMixDeal.State == HandleState.USUAL) {
					int[] pets = PetProperty.getPetHMASp(pet);
					ZhuFrame.getZhuJpanel().getBbhp().setIcon(articlesize(pet.getBasishp(), pets[0], 0, 1));
					ZhuFrame.getZhuJpanel().getBbmp().setIcon(articlesize(pet.getBasismp(), pets[1], 1, 1));
				}
			} else {
				ZhuFrame.getZhuJpanel().getBbexe().setIcon(articlesize(0, 100, 2, 1));
				ZhuFrame.getZhuJpanel().getBbhp().setIcon(articlesize(0, 100, 0, 1));
				ZhuFrame.getZhuJpanel().getBbmp().setIcon(articlesize(0, 0, 1, 1));
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * 0血条 1蓝条 2经验条 min=当前值 max=最大值
	 * 
	 * @throws Exception
	 *             leixing=0 表示人物120 15 1表示召唤兽 100 13
	 */
	private static ImageIcon[] xuelans;
	static {
		xuelans = new ImageIcon[3];
//		// 底
//		xuelans[0] = new ImageIcon("img/xy2uiimg/75_png.xy2uiimg.sempty.png");
		// hp
		xuelans[0] = new ImageIcon("inkImg/background/S29.png");
		// mp
		xuelans[1] = new ImageIcon("inkImg/background/S28.png");
		// exp
		xuelans[2] = new ImageIcon("inkImg/background/S27.png");
	}
	public static ImageIcon articlesize(long min, long max, int type, int leixing) throws Exception {
		int size = (int) ((leixing == 0?80:65) * ((double) min /(double) max));
		if (size<=0 || max == 0) {
			return null;	
		}
		ImageIcon shang = xuelans[type];
		Image ima = shang.getImage().getScaledInstance(size, leixing == 0?12:10, Image.SCALE_DEFAULT);
		return new ImageIcon(ima);	
		
	}
}
