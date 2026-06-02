package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.Map;

import com.tool.Stall.AssetUpdate;
import com.tool.role.RoleData;
import org.come.Frame.PetSkillsJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.PetSkillsJpanel;
import org.come.bean.Skill;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

public class ShowPetSkillsMouslisten implements MouseListener {

	private Skill skill;

	private int index;
	private int skillwl;
	public ShowPetSkillsMouslisten(int index) {

		this.index = index;

	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// 先判断这个表格是否有召唤兽技能信息
		if (skill != null) {// 有召唤兽技能
			//宝宝技能锁
			if (e.getButton() == MouseEvent.BUTTON1) {
				// 判断鼠标是否是加锁图标
				if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE10)) {
					MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
					// 判断是否已加锁
					boolean f = false;
					if (UserMessUntil.getChosePetMes().getPetSkilllock() == null) {
						UserMessUntil.getChosePetMes().setPetSkilllock("");
					} else {
						String[] lcnum = UserMessUntil.getChosePetMes().getPetSkilllock().split("\\|");
						if (lcnum.length > 3) {
							ZhuFrame.getZhuJpanel().addPrompt("最多只能锁定4个技能！");
							return;
						}
					}
					PetSkillsJpanel petSkillsJpanel = PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel();
					if (petSkillsJpanel.getShowPetSkills() != null && petSkillsJpanel.getShowPetSkills().length > 0) {
						for (int i = 0; i < petSkillsJpanel.getShowPetSkills().length; i++) {
							if (petSkillsJpanel.getShowPetSkills()[i].getSkill() != null) {
								if (skill.getSkillid().equals(petSkillsJpanel.getShowPetSkills()[i].getSkill().getSkillid())) {
									f = true;
								}
							}
						}
					}
					if (f) {
						if (UserMessUntil.getChosePetMes().getPetSkilllock() != null && UserMessUntil.getChosePetMes().getPetSkilllock().contains(skill.getSkillid())) {
							ZhuFrame.getZhuJpanel().addPrompt("该技能已加锁");
						} else {
							if (UserMessUntil.getChosePetMes().getPetSkilllock() != null && UserMessUntil.getChosePetMes().getPetSkilllock() != "") {
								String[] num = UserMessUntil.getChosePetMes().getPetSkilllock().split("\\|");
								//锁定消耗仙玉
								int lockNum = num.length + 1;
								int xyh = 0;
								if (lockNum == 1) {
									xyh = 100;
								} else if (lockNum == 2) {
									xyh = 200;
								} else if (lockNum == 3) {
									xyh = 300;
								} else if (lockNum == 4) {
									xyh = 400;
								}
								if (!isxy(Long.parseLong(xyh + ""))) {
									ZhuFrame.getZhuJpanel().addPrompt("仙玉不足无法锁定！");
									return;
								}
							}else{
								if (!isxy(Long.parseLong("100"))) {
									ZhuFrame.getZhuJpanel().addPrompt("仙玉不足无法锁定！");
									return;
								}
							}
							UserMessUntil.getChosePetMes().setPetSkilllock(UserMessUntil.getChosePetMes().getPetSkilllock() + skill.getSkillid() + "|");
							// 发送服务器
							try {
//									SendRoleAndRolesummingUntil.sendRoleSumming(UserMessUntil.getChosePetMes());
								SendRoleAndRolesummingUntil.sendRoleSumming("K"+GsonUtil.getGsonUtil().getgson().toJson(UserMessUntil.getChosePetMes()));
							} catch (Exception e1) {
								// TODO Auto-generated catch block
								e1.printStackTrace();
							}
							ZhuFrame.getZhuJpanel().addPrompt(" 加锁成功！");
						}
					} else {
						ZhuFrame.getZhuJpanel().addPrompt("只有学习的技能才可以锁定！");
					}
				}

				if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE11)) {
					// 判断是否已加锁
					if (UserMessUntil.getChosePetMes().getPetSkilllock().contains(skill.getSkillid())) {
						MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
						String lists = "";
						if (UserMessUntil.getChosePetMes().getPetSkilllock() != null && UserMessUntil.getChosePetMes().getPetSkilllock() != "") {
							String[] list = UserMessUntil.getChosePetMes().getPetSkilllock().split("\\|");
							if (list != null && list.length > 0) {
								for (String id : list) {
									if (!skill.getSkillid().equals(id)) {
										lists = lists + id + "|";
									}
								}
							}
						}
						UserMessUntil.getChosePetMes().setPetSkilllock(lists);
						// 发送服务器
						try {
							SendRoleAndRolesummingUntil.sendRoleSumming("K"+GsonUtil.getGsonUtil().getgson().toJson(UserMessUntil.getChosePetMes()));
						} catch (Exception e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
						ZhuFrame.getZhuJpanel().addPrompt("解锁成功");

						PetSkillsJpanel petSkillsJpanel = PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel();
						if (petSkillsJpanel.getShowPetSkills() != null && petSkillsJpanel.getShowPetSkills().length > 0) {
							for (int i = 0; i < petSkillsJpanel.getShowPetSkills().length; i++) {
								if (petSkillsJpanel.getShowPetSkills()[i].getSkill() != null) {
									if (skill.getSkillid().equals(petSkillsJpanel.getShowPetSkills()[i].getSkill().getSkillid())) {
										petSkillsJpanel.getLabPetskillslock()[i].setVisible(false);
									}
								}
							}
						}
					}
				}
			}

			if(index==-1){//天生技能图片
				PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().skillmsg(skill,this.skillwl);
				PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().setPetskillNO(index);
				//点击技能显示心猿成圣之路
				if("200193".equals(UserMessUntil.getChosePetMes().getSummoningid())&&skill.getSkillid().equals("25000")){
					FormsManagement.showForm(607);
				}

			}else{
				PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().skillmsg(skill,this.skillwl);
				PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().setPetskillID(skill.getSkillid());
				PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().setPetskillNO(index);
			}
		} else {

			PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getBox().setText(null);

		}
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	public Skill getSkill() {
		return skill;
	}

	public void setSkill(Skill skill) {
		this.skill = skill;
	}

	public int getSkillwl() {
		return skillwl;
	}

	public void setSkillwl(int skillwl) {
		this.skillwl = skillwl;
	}


	//仙玉 宝宝技能锁
	public static boolean isxy(Long tael) {
		if (tael > RoleData.getRoleData().getLoginResult().getCodecard().longValue()) {
			return false;
		} else {
			return true;
		}
	}
}
