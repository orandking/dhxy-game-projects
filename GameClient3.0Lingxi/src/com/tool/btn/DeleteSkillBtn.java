package com.tool.btn;

import java.awt.event.MouseEvent;

import javax.swing.SwingConstants;

import org.come.Frame.OptionsJframe;
import org.come.Frame.PetSkillsJframe;
import org.come.Frame.SupportListJframe;
import org.come.Frame.ZhuFrame;
import org.come.entity.RoleSummoning;
import org.come.until.FormsManagement;
import org.come.until.UserMessUntil;
import org.come.until.Util;

import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;

import come.tool.JDialog.TiShiUtil;

public class DeleteSkillBtn extends MoBanBtn {

	public DeleteSkillBtn(String iconpath, int type, String text) {
		// TODO Auto-generated constructor stub
		super(iconpath, type,UIUtils.COLOR_BTNTEXT);
		setText(text);
		setFont(UIUtils.TEXT_FONT);
		setVerticalTextPosition(SwingConstants.CENTER);
		setHorizontalTextPosition(SwingConstants.CENTER);
	}

	@Override
	public void chooseyes() {
		// TODO Auto-generated method stub

	}

	@Override
	public void chooseno() {
		// TODO Auto-generated method stub

	}

	@Override
	public void nochoose(MouseEvent e) {

		if (getText().equals("支援列表")) {
			RoleData roleData = RoleData.getRoleData();
			roleData.addHelpBb(roleData.getHelpBbId());
			SupportListJframe.getSupportListJframe().getSupportListJpanel().init(roleData.getHelpBbName(roleData.getHelpBb()));
			FormsManagement.showForm(62);
			// ZhuFrame.getZhuJpanel().addPrompt("此功能尚未开放");
		} else if (getText().equals("删除技能")) {
			//天生技能图片
			if(PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getPetskillNO()==-1){
				ZhuFrame.getZhuJpanel().addPrompt2("请选择你要删除的召唤兽技能！！！");
				return;
			}
			//宝宝技能锁
			if(UserMessUntil.getChosePetMes().getPetSkilllock()!=null && UserMessUntil.getChosePetMes().getPetSkilllock().contains(PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getPetskillID())) {
				ZhuFrame.getZhuJpanel().addPrompt2("该技能已被锁定无法删除！");
				return;
			}
		    /**判断是否解锁*/
            if(Util.isCanBuyOrno()){
                return;
            }
			if (PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getPetskillNO() == 8) {
				if (UserMessUntil.getChosePetMes().getBeastSkills() != null && !UserMessUntil.getChosePetMes().getBeastSkills().equals("")) {
					if (!PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getPetskillID().equals("")) {
						OptionsJframe.getOptionsJframe().getOptionsJpanel().
						showBox(TiShiUtil.DeleteSkill, 1,"#Y你确定要删除 #G"
								+ UserMessUntil.getSkillId(PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getPetskillID())
								.getSkillname() + "#Y这个技能吗?");
					
					} else {
						ZhuFrame.getZhuJpanel().addPrompt2("请选择你要删除的召唤兽技能！！！");
					}
				} else {
					ZhuFrame.getZhuJpanel().addPrompt2("这只召唤兽没有技能！！！");
				}
			} else {
				if (UserMessUntil.getChosePetMes().getPetSkills() != null && !UserMessUntil.getChosePetMes().getPetSkills().equals("")) {
					if (!PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getPetskillID().equals("")) {
						OptionsJframe.getOptionsJframe().getOptionsJpanel().
						showBox(TiShiUtil.DeleteSkill, 2,"#Y你确定要删除 #G"
								+ UserMessUntil.getSkillId(PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getPetskillID())
								.getSkillname() + "#Y这个技能吗?");
					} else {
						ZhuFrame.getZhuJpanel().addPrompt2("请选择你要删除的召唤兽技能！！！");
					}
				} else {
					ZhuFrame.getZhuJpanel().addPrompt2("这只召唤兽没有技能！！！");
				}
			}
		}else if (this.getText().equals("删除启灵")) {
			if (Util.isCanBuyOrno()) {
				return;
			}
			if (UserMessUntil.getChosePetMes().getPetQlSkills() != null && !UserMessUntil.getChosePetMes().getPetQlSkills().equals("")) {
				if (!PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getPetskillID().equals("") && UserMessUntil.getChosePetMes().getPetQlSkills().indexOf(PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getPetskillID()) != -1) {
					OptionsJframe.getOptionsJframe().getOptionsJpanel().showBox(TiShiUtil.DeleteQlSkill, 2, "#Y你确定要删除 #G" + UserMessUntil.getSkillId(PetSkillsJframe.getPetSkillsJframe().getPetSkillsJpanel().getPetskillID()).getSkillname() + "#Y这个启灵技能吗?");
				} else {
					ZhuFrame.getZhuJpanel().addPrompt2("请选择你要删除的召唤兽启灵技能！！！");
				}
			} else {
				ZhuFrame.getZhuJpanel().addPrompt2("这只召唤兽没有启灵技能！！！");
			}
		}

	}

}
