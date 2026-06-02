package org.come.control;

import java.math.BigDecimal;

import org.come.Frame.NPCJfram;
import org.come.action.NpcMenuAction;
import org.come.entity.RoleSummoning;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.SendRoleAndRolesummingUntil;
import org.come.until.UserMessUntil;

public class SelectOptionControl implements NpcMenuAction {

	@Override
	public void menuControl(String type) {
		if (type.equals("HP")) {
			selectValue("HP");
		} else if (type.equals("MP")) {
			selectValue("MP");
		} else if (type.equals("AP")) {
			selectValue("AP");
		} else if (type.equals("SP")) {
			selectValue("SP");
		} else if (type.equals("是")) {
			selectChange("是");
		} else if (type.equals("否")) {
			selectChange("否");
		}
	}

	// 选择属性的方法
	public void selectValue(String flag) {
		String[] mes = NPCJfram.getNpcJfram().getNpcjpanel().getPettype().split("\\|");
		int value = 0;
		if (flag.equals("HP")) {
			value = 0;
		} else if (flag.equals("MP")) {
			value = 1;
		} else if (flag.equals("AP")) {
			value = 2;
		} else if (flag.equals("SP")) {
			value = 3;
		}
		String sendmes = Agreement.getAgreement().userpetAgreement("N|" + mes[0] + "|" + value);
		SendMessageUntil.toServer(sendmes);
	}

	// 选择是否变化造型的方法
	public void selectChange(String flag) {
		if (!flag.equals("是")) {
			return;
		}
		String[] mes = NPCJfram.getNpcJfram().getNpcjpanel().getPettype().split("\\|");
		BigDecimal sid = new BigDecimal(mes[0]);
		RoleSummoning pet = null;
		if (sid != null) {
			for (int i = 0; i < UserMessUntil.getPetListTable().size(); i++) {
				if (UserMessUntil.getPetListTable().get(i).getSid().longValue() == sid.longValue()) {
					pet = UserMessUntil.getPetListTable().get(i);
					break;
				}
			}
		}
		if (pet == null) {
			return;
		}
		changePifu(pet);
		//修复召唤兽刷属性
		SendRoleAndRolesummingUntil.sendRoleSumming("D|"+pet.getSid()+"|"+pet.getSummoningskin());
	}

	// 变换造型
	public void changePifu(RoleSummoning pet) {
		if (pet.getSummoningid().equals("200102")) {
			pet.setSummoningskin("400105");
		} else if (pet.getSummoningid().equals("200103")) {
			pet.setSummoningskin("400102");
		} else if (pet.getSummoningid().equals("200104")) {
			pet.setSummoningskin("400106");
		} else if (pet.getSummoningid().equals("200105")) {
			pet.setSummoningskin("400105");
		} else if (pet.getSummoningid().equals("200106")) {
			pet.setSummoningskin("400103");
		} else if (pet.getSummoningid().equals("200107")) {
			pet.setSummoningskin("400104");
		}
	}
}
