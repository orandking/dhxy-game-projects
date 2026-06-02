package org.come.good;

import org.come.Frame.NPCJfram;
import org.come.Frame.PetEquipmentJframe;
import org.come.Frame.ZhuFrame;
import org.come.bean.ColorScheme;
import org.come.entity.Goodstable;
import org.come.entity.RoleSummoning;
import org.come.mouslisten.GoodsMouslisten;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;

public class PetEquip {
	/** 召唤兽使用饰品 */
	public static void PetCJS(Goodstable goodstable) {
		RoleSummoning pet = UserMessUntil.getChosePetMes();
		String[] v = goodstable.getValue().split("\\|");
		String petid = null;
		for (int i = 0; i < v.length; i++) {
			String[] vs = v[i].split("=");
			if (vs[0].equals("召唤兽")) {
				petid = vs[1];
			}
		}
		if (petid != null) {
			if (!pet.getSummoningid().equals(petid)) {
				if (!WCSS(Integer.parseInt(pet.getSummoningid()), pet.getSummoningskin(), Integer.parseInt(petid))) {
					String tsm = "召唤兽无法佩戴该召唤兽装备";
					ZhuFrame.getZhuJpanel().addPrompt2(tsm);
					return;
				}
			}
		}
		PetEquipmentJframe.getPetEquipmentJframe().getEquipmentJpanel().Equip(pet, goodstable, -1);
	}

	/** 判断是否是5常转生召唤兽 */
	public static boolean WCSS(int petid, String skin, Integer id) {
		if (id == 200055 && (skin.equals("400050") || skin.equals("400066") || skin.equals("400024") || skin.equals("400073") || skin.equals("400081"))) {
			return true;
		}
		if ((petid >= 200102 && petid <= 200107) || (petid >= 200092 && petid <= 200096) || petid == 200076 || petid == 200068
				|| petid == 200060 || petid == 200075 || petid == 200065 || petid == 200043) {
			if (id == 200095 && skin.equals("400105")) {
				return true;
			} else if (id == 200093 && skin.equals("400103")) {
				return true;
			} else if (id == 200092 && skin.equals("400102")) {
				return true;
			} else if (id == 200065 && skin.equals("400079")) {
				return true;
			} else if (id == 200076 && skin.equals("400078")) {
				return true;
			}
		}
		if ((getIDSKIN(id) + "").equals(skin)) {
			return true;
		}
		return false;

	}

	/** 人物转换召唤兽饰品 */
	public static void RoleCJS(Goodstable goodstable) {
		// 召唤兽|皮肤|颜色
		// goodstable.setValue("召唤兽=200124|皮肤=400528|颜色=无|根骨=200|灵性=200|力量=200|敏捷=200|品质=3924");
		// GoodsMouslisten.gooduse(goodstable,2);
		if (goodstable.getGoodsname().equals("彩晶石")) {
			String[] vs = goodstable.getValue().split("\\|");
			int pz = 0;
			for (int i = 0; i < vs.length; i++) {
				String[] vss = vs[i].split("=");
				if (vss[0].equals("品质")) {
					pz = Integer.parseInt(vss[1]);
				}
			}
			if (pz < 250) {
				ZhuFrame.getZhuJpanel().addPrompt2("品质超过250时可以转为指定召唤兽饰品");
			} else {
				NPCJfram.getNpcJfram().getNpcjpanel().showCJS(goodstable);
			}
		} else {
			int pz = 0;
			String color = null;
			String[] vs = goodstable.getValue().split("\\|");
			for (int i = 0; i < vs.length; i++) {
				String[] vss = vs[i].split("=");
				if (vss[0].equals("品质")) {
					pz = Integer.parseInt(vss[1]);
				} else if (vss[0].equals("颜色")) {
					color = vs[i];
				}
			}
			if (pz >= 1200) {
				if (color!=null&&color.equals("颜色=无")) {
					ColorScheme colorScheme = UserMessUntil.getColors(0);
					if (colorScheme != null) {
						goodstable.setValue(goodstable.getValue().replace(color, "颜色=" + colorScheme.getName()));
						GoodsMouslisten.gooduse(goodstable, 2);
						return;
					}
				}
			}
		}
	}

	/** 转为指定召唤兽的物品 */
	public static void getChangeCJS(Goodstable goodstable, String pet) {
		if (!goodstable.getGoodsname().equals("彩晶石")) {
			return;
		}
		String[] vs = goodstable.getValue().split("\\|");
		int pz = 0;
		for (int i = 0; i < vs.length; i++) {
			String[] vss = vs[i].split("=");
			if (vss[0].equals("品质")) {
				pz = Integer.parseInt(vss[1]);
			}
		}
		if (pz < 250) {
			return;
		}
		int petid = getPetId(pet.substring(0, pet.length() - 2));
		StringBuffer buffer = new StringBuffer();
		buffer.append("召唤兽=");
		buffer.append(petid);
		buffer.append("|皮肤=");
		buffer.append(getCJSID(petid));
		buffer.append("|颜色=无|");
		buffer.append(goodstable.getValue());
		goodstable.setValue(buffer.toString());
		goodstable.setGoodsname(pet);
		goodstable.setSkin("pets" + petid);
		GoodsMouslisten.gooduse(goodstable, 2);
		GoodsListFromServerUntil.PageNumberChange(GoodsListFromServerUntil.Pagenumber);
	}

	public static int getCJSID(int id) {
		switch (id) {
		case 200095:
			return 400527;
		case 200124:
			return 400528;
		case 200126:
			return 400529;
		case 200127:
			return 400530;
		case 200156:
			return 400531;
		case 200134:
			return 400532;
		case 200154:
			return 400533;
		case 200092:
			return 400526;
		case 200141:
			return 400548;
		case 200132:
			return 400547;
		case 200138:
			return 400546;
		case 200135:
			return 400545;
		case 200093:
			return 400544;
		case 200085:
			return 400543;
		case 200087:
			return 400542;
		case 200090:
			return 400541;
		case 200065:
			return 400540;
		case 200076:
			return 400539;
		case 200061:
			return 400538;
		case 200009:
			return 400537;
		case 200055:
			return 400536;
		case 200182:
			return 400535;
		case 200147:
			return 400534;
		case 200077:
			return 400549;
		case 200149:
			return 400550;
		case 200148:
			return 400551;
		case 200155:
			return 400552;
		case 200158:
			return 400553;
		case 200183:
			return 400559;
		case 200184:
			return 400576;
		case 200185:
			return 400557;
		case 506:
			return 500013;
		case 508:
			return 400319;	
		case 512:
			return 500105;
		}
		return -1;
	}

	public static int getIDSKIN(int id) {
		switch (id) {
		case 200095:
			return 400105;
		case 200124:
			return 400135;
		case 200126:
			return 400142;
		case 200127:
			return 400145;
		case 200156:
			return 400147;
		case 200134:
			return 400151;
		case 200154:
			return 400311;
		case 200092:
			return 400102;
		case 200141:
			return 400181;
		case 200132:
			return 400148;
		case 200138:
			return 400140;
		case 200135:
			return 400138;
		case 200093:
			return 400103;
		case 200085:
			return 400095;
		case 200087:
			return 400092;
		case 200090:
			return 400091;
		case 200065:
			return 400079;
		case 200076:
			return 400078;
		case 200061:
			return 400077;
		case 200009:
			return 400051;
		case 200055:
			return 400024;
		case 200182:
			return 400509;
		case 200147:
			return 400316;
		case 200077:
			return 400088;
		case 200149:
			return 400134;
		case 200148:
			return 400150;
		case 200155:
			return 400304;
		case 200158:
			return 400506;
		case 200183:
			return 400558;
		case 200184:
			return 400575;
		case 200185:
			return 400556;
		case 506:
			return 500012;
		case 508:
			return 400318;	
		case 512:
			return 500104;
		}
		return -1;
	}

	public static int getPetId(String pet) {
		switch (pet) {
		case "罗刹鬼姬":
			return 200095;
		case "龙马":
			return 200124;
		case "冥雷":
			return 200126;
		case "西域响马":
			return 200127;
		case "金不换":
			return 200156;
		case "松鼠":
			return 200134;
		case "拨浪鼓":
			return 200154;
		case "哥俩好":
			return 200092;
		case "孔雀明王":
			return 200141;
		case "赭炎":
			return 200132;
		case "画皮娘子":
			return 200138;
		case "冥灵妃子":
			return 200135;
		case "黄金兽":
			return 200085;
		case "剑精灵":
			return 200093;
		case "泥石怪":
			return 200087;
		case "冰雪魔":
			return 200090;
		case "蝴蝶仙子":
			return 200065;
		case "凤凰":
			return 200076;
		case "冲冲虫":
			return 200061;
		case "猪怪":
			return 200009;
		case "符咒女娲":
			return 200055;
		case "棕小仙":
			return 200182;
		case "精卫":
			return 200147;
		case "猴精":
			return 200077;
		case "天龙女":
			return 200149;
		case "吉祥果":
			return 200148;
		case "狮虎兽":
			return 200155;
		case "妙音鸾女":
			return 200158;
		case "碧水精魄":
			return 200183;
		case "俏娘子":
			return 200184;
		case "木甲人":
			return 200185;
		case "瀚威猫将的":
			return 506;
		case "孙小圣":
			return 508;
		case "白龙帝":
			return 512;
		}
		return -1;
	}
}
