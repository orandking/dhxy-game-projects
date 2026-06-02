package com.tool.btn;

import java.awt.event.MouseEvent;
import java.util.Vector;

import javax.swing.SwingConstants;

import com.gl.util.Xy2Util;
import org.come.Frame.MountJframe;
import org.come.Frame.MountSkillsJframe;
import org.come.Frame.OptionsJframe;
import org.come.Frame.TestpackJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.MountSkillsJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.Jpanel.mountJPanel;
import org.come.bean.RoleShow;
import org.come.entity.Mount;
import org.come.entity.RoleSummoning;
import org.come.mouslisten.ChangeMouseSymbolMouslisten;
import org.come.socket.Agreement;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.until.ExpIncreaseUntil;
import org.come.until.FormsManagement;
import org.come.until.GsonUtil;
import org.come.until.UserMessUntil;
import org.come.until.Util;

import com.tool.image.ImageMixDeal;
import com.tool.tcpimg.UIUtils;
import come.tool.Fighting.FightingMixDeal;
import come.tool.JDialog.TiShiUtil;
import come.tool.handle.HandleState;

public class MountPanelBtn extends MoBanBtn {

	private mountJPanel mountJPanel;

	public MountPanelBtn(String iconpath, int type, String text,
			mountJPanel mountJPanel) {
		super(iconpath, type, UIUtils.COLOR_BTNPUTONG);
		this.setText(text);
		setFont(UIUtils.TEXT_HY16);
		setVerticalTextPosition(SwingConstants.CENTER);
		setHorizontalTextPosition(SwingConstants.CENTER);
		this.mountJPanel = mountJPanel;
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
		if (this.getText().equals("骑乘") && FightingMixDeal.State == HandleState.USUAL) {
			rideOrReset();
		} else if (this.getText().equals("休息") && FightingMixDeal.State == HandleState.USUAL) {
			rideOrReset();
		} else if (this.getText().equals("管制") && FightingMixDeal.State == HandleState.USUAL) {
			controlPet();
		} else if (this.getText().equals("喂养") && FightingMixDeal.State == HandleState.USUAL) {
			feedMount();
		} else if (this.getText().equals("技能") && FightingMixDeal.State == HandleState.USUAL) {
			mountSkill();
		} else if (this.getText().equals("放生") && FightingMixDeal.State == HandleState.USUAL) {
		    /**判断是否解锁*/
            if(Util.isCanBuyOrno()){
                return;
            }
		    releaseMount();
		}

	}

	/**
	 * 骑乘/休息
	 */
	public void rideOrReset() {
		mountJPanel mountJPanel=MountJframe.getMountjframe().getMountjpanel();
		RoleShow roleShow=ImageMixDeal.userimg.getRoleShow();
		
		if (roleShow.getMapid().intValue() == 1732 || roleShow.getMapid().intValue() == 1761) {
			ZhuFrame.getZhuJpanel().addPrompt2("当前地图不可以乘骑坐骑");
			return;
		}
		//飞行器校验
		if(roleShow.getFeixing_id()!=0){
			ZhuFrame.getZhuJpanel().addPrompt2("在飞行器上不能骑乘!");
			return;
		}
		if (mountJPanel.getListmount().getSelectedValue() != null) {
			int index = mountJPanel.getListmount().getSelectedIndex();
			if (mountJPanel.getBtnRiding().getText().equals("骑乘")) {
				if (roleShow.getMount_id() !=0) {
					mountJPanel.getModelmount().set(index,"( * ) "+mountJPanel.getModelmount().get(index));
					for (int i = 0; i < ZhuJpanel.getListMount().size(); i++)
						if (ZhuJpanel.getListMount().get(i).getMountid() == roleShow.getMount_id()){
							mountJPanel.getModelmount().set(i,ZhuJpanel.getListMount().get(i).getMountname());
							break;
					}
					roleShow.setMount_id(ZhuJpanel.getListMount().get(index).getMountid());
				} else {
					mountJPanel.getModelmount().set(index,"( * ) "+mountJPanel.getModelmount().get(index));
					roleShow.setMount_id(ZhuJpanel.getListMount().get(index).getMountid());
				}
				ExpIncreaseUntil.showMountValue(ZhuJpanel.getListMount().get(index));
				ImageMixDeal.userimg.changeskin(null);
				String mes = Agreement.getAgreement().rolechangeAgreement("M"+roleShow.getMount_id()+"="+ZhuJpanel.getListMount().get(index).getMid());
				SendMessageUntil.toServer(mes);
				MountJframe.getMountjframe().getMountjpanel().getBtnRiding().setText("休息");
			} else if (MountJframe.getMountjframe().getMountjpanel().getBtnRiding().getText().equals("休息")) {
				MountJframe.getMountjframe().getMountjpanel().getModelmount().set(index,ZhuJpanel.getListMount().get(index).getMountname());
				roleShow.setMount_id(0);
				ImageMixDeal.userimg.changeskin(null);
				String mes = Agreement.getAgreement().rolechangeAgreement("M");
				SendMessageUntil.toServer(mes);
				MountJframe.getMountjframe().getMountjpanel().getBtnRiding().setText("骑乘");
			}
		} else {
			ZhuFrame.getZhuJpanel().addPrompt2("请选择您要骑乘/休息的坐骑！");
		}
	}

	/**
	 * 管制
	 */
	public void controlPet() {

		if (MountJframe.getMountjframe().getMountjpanel().getListmount().getSelectedValue() == null) {
			ZhuFrame.getZhuJpanel().addPrompt2("请选择坐骑！");
			return;
		} else if (MountJframe.getMountjframe().getMountjpanel().getTableMsg().getSelectedRow()==-1) {
			ZhuFrame.getZhuJpanel().addPrompt2("请选择你要管制的召唤兽！");
			return;
		}
		int index1 = MountJframe.getMountjframe().getMountjpanel().getListmount().getSelectedIndex();
		int index2 = MountJframe.getMountjframe().getMountjpanel().getTableMsg().getSelectedRow();
		RoleSummoning pet = UserMessUntil.getPetListTable().get(index2);
		Mount mount = ZhuJpanel.getListMount().get(index1);
		Mount mount2=ZhuJpanel.getPetMount(pet.getSid());
		if (mount2!=null&&mount!=mount2) {
			ZhuFrame.getZhuJpanel().addPrompt2("该召唤兽已被其他坐骑管制");
			return;
		}
		// 判断是取消管制还是 管制 坐骑管制 313611232
		int type = 0;
		if (mount.getSid()!=null&&pet.getSid().compareTo(mount.getSid()) == 0) {
			type = -1;
			mount.setSid(null);
		} else if (mount.getOthrersid()!=null&&pet.getSid().compareTo(mount.getOthrersid()) == 0) {
			type = -2;
			mount.setOthrersid(null);
		} else if (mount.getSid3()!=null&&pet.getSid().compareTo(mount.getSid3()) == 0) {
			type = -3;
			mount.setSid3(null);
		} else if (mount.getSid4()!=null&&pet.getSid().compareTo(mount.getSid4()) == 0) {
			type = -4;
			mount.setSid4(null);
		}  else if (mount.getSid5()!=null&&pet.getSid().compareTo(mount.getSid5()) == 0) {
			type = -5;
			mount.setSid5(null);
		}  else if (mount.getSid6()!=null&&pet.getSid().compareTo(mount.getSid6()) == 0) {
			type = -6;
			mount.setSid6(null);
		}  else if (mount.getSid7()!=null&&pet.getSid().compareTo(mount.getSid7()) == 0) {
			type = -7;
			mount.setSid7(null);
		}  else if (mount.getSid8()!=null&&pet.getSid().compareTo(mount.getSid8()) == 0) {
			type = -8;
			mount.setSid8(null);
		}  else if (mount.getSid9()!=null&&pet.getSid().compareTo(mount.getSid9()) == 0) {
			type = -9;
			mount.setSid9(null);
		}  else if (mount.getSid10()!=null&&pet.getSid().compareTo(mount.getSid10()) == 0) {
			type = -10;
			mount.setSid10(null);
		}  else if (mount.getSid11()!=null&&pet.getSid().compareTo(mount.getSid11()) == 0) {
			type = -11;
			mount.setSid11(null);
		}  else if (mount.getSid12()!=null&&pet.getSid().compareTo(mount.getSid12()) == 0) {
			type = -12;
			mount.setSid12(null);
		}  else if (mount.getSid13()!=null&&pet.getSid().compareTo(mount.getSid13()) == 0) {
			type = -13;
			mount.setSid13(null);
		}  else if (mount.getSid14()!=null&&pet.getSid().compareTo(mount.getSid14()) == 0) {
			type = -14;
			mount.setSid14(null);
		}  else if (mount.getSid15()!=null&&pet.getSid().compareTo(mount.getSid15()) == 0) {
			type = -15;
			mount.setSid15(null);
		}  else if (mount.getSid() == null) {
			mount.setSid(pet.getSid());
			type = 1;
		} else if (mount.getOthrersid() == null) {
			mount.setOthrersid(pet.getSid());
			type = 2;
		} else if (mount.getMountlvl()>=100&&mount.getSid3() == null) {
			mount.setSid3(pet.getSid());
			type = 3;
		}else if (mount.getMountlvl()>=100&&mount.getSid4() == null) {
			mount.setSid4(pet.getSid());
			type = 4;
		}else if (mount.getMountlvl()>=100&&mount.getSid5() == null) {
			mount.setSid5(pet.getSid());
			type = 5;
		}else if (mount.getMountlvl()>=100&&mount.getSid6() == null) {
			mount.setSid6(pet.getSid());
			type = 6;
		}else if (mount.getMountlvl()>=100&&mount.getSid7() == null) {
			mount.setSid7(pet.getSid());
			type = 7;
		}else if (mount.getMountlvl()>=100&&mount.getSid8() == null) {
			mount.setSid8(pet.getSid());
			type = 8;
		}else if (mount.getMountlvl()>=100&&mount.getSid9() == null) {
			mount.setSid9(pet.getSid());
			type = 9;
		}else if (mount.getMountlvl()>=100&&mount.getSid10() == null) {
			mount.setSid10(pet.getSid());
			type = 10;
		}else if (mount.getMountlvl()>=100&&mount.getSid11() == null) {
			mount.setSid11(pet.getSid());
			type = 11;
		}else if (mount.getMountlvl()>=100&&mount.getSid12() == null) {
			mount.setSid12(pet.getSid());
			type = 12;
		}else if (mount.getMountlvl()>=100&&mount.getSid13() == null) {
			mount.setSid13(pet.getSid());
			type = 13;
		}else if (mount.getMountlvl()>=100&&mount.getSid14() == null) {
			mount.setSid14(pet.getSid());
			type = 14;
		}else if (mount.getMountlvl()>=100&&mount.getSid15() == null) {
			mount.setSid15(pet.getSid());
			type = 15;
		}
		if (type == 0) {
			ZhuFrame.getZhuJpanel().addPrompt2("目前坐骑管制上限!");
			return;
		} else if (type < 0) {
			ChangeMouseSymbolMouslisten.clearPropertie(pet);
			Vector<String> list=MountJframe.getMountjframe().getMountjpanel().getVerVectors().get(index2);
			list.set(1, "");
		} else {
			ChangeMouseSymbolMouslisten.addProperties(pet, mount);
			Vector<String> list=MountJframe.getMountjframe().getMountjpanel().getVerVectors().get(index2);
			//坐骑新旧素材处理
			if( GameClient.roleType==1){
				if(Xy2Util.MODEL.containsKey(mount.getMountname())){
					list.set(1, Xy2Util.MODEL.get(mount.getMountname()));
				}else{
					list.set(1, mount.getMountname());
				}
			}else{
				list.set(1, mount.getMountname());
			}

		}
		String sendmes = Agreement.getAgreement().changeMountValue(GsonUtil.getGsonUtil().getgson().toJson(mount));
		SendMessageUntil.toServer(sendmes);
	}

	/**
	 * 喂养
	 */
	public void feedMount() {

		// 将使用物品的状态改为坐骑喂养状态
		ZhuJpanel.setUseGoodsType(2);
		TestpackJframe.getTestpackJframe().setLocation(500, 80);
		FormsManagement.upgradForm(2);

	}

	/**
	 * 技能
	 */
	public void mountSkill() {

		// 先判断是否有坐骑
		if (ZhuJpanel.getListMount() != null) {

			// 判断是否有选中坐骑
			if (MountJframe.getMountjframe().getMountjpanel().getListmount().getSelectedIndex() != -1) {

				int index = MountJframe.getMountjframe().getMountjpanel().getListmount().getSelectedIndex();
				//将召唤兽技能熟练度展示出来
				MountSkillsJframe.getMountSkillsJframe().getMountSkillsJpanel().getLabProficiency().setText(ZhuJpanel.getListMount().get(index).getProficiency()+"");
				// 先判断这只召唤兽是否有技能
				if (ZhuJpanel.getListMount().get(index).getMountskill().size() != 0) {

					refreshMountSkills(index);

				} else {

					MountSkillsJframe.getMountSkillsJframe()
							.getMountSkillsJpanel().getModelskilleffect()
							.removeAllElements();
					MountSkillsJframe.getMountSkillsJframe()
							.getMountSkillsJpanel().getModelmountskill()
							.removeAllElements();

					// 提示信息
					ZhuFrame.getZhuJpanel().addPrompt2("该坐骑还没有技能，赶紧去学习吧！");

				}

				FormsManagement.showForm(20);
			} else {

				// 提示信息
				ZhuFrame.getZhuJpanel().addPrompt2("您还没有坐骑，赶快去获取吧！");

			}
		}

	}
	
	/**
	 * 放生
	 */
	public void releaseMount(){
		//先判断是否有选择坐骑
		if(MountJframe.getMountjframe().getMountjpanel().getListmount().getSelectedIndex() == -1){
			ZhuFrame.getZhuJpanel().addPrompt("请选择您要放生的坐骑！");
			return;
		}
		int index = MountJframe.getMountjframe().getMountjpanel().getListmount().getSelectedIndex();
		Mount mount=ZhuJpanel.getListMount().get(index);
		//判断这只坐骑是否有骑乘
		if(ImageMixDeal.userimg.getRoleShow().getMount_id() != 0 && ImageMixDeal.userimg.getRoleShow().getMount_id() == mount.getMountid()){
			ZhuFrame.getZhuJpanel().addPrompt("您的坐骑还被您骑着呢！");
			return;
		}
		//判断这只坐骑是否有管制召唤兽 坐骑管制313611232
		if(mount.getSid() != null || mount.getOthrersid() != null || mount.getSid3()!=null||mount.getSid4()!=null||mount.getSid5()!=null||mount.getSid6()!=null
				||mount.getSid7()!=null||mount.getSid8()!=null||mount.getSid9()!=null||mount.getSid10()!=null||mount.getSid11()!=null||mount.getSid12()!=null
				||mount.getSid13()!=null||mount.getSid14()!=null||mount.getSid15()!=null){
			ZhuFrame.getZhuJpanel().addPrompt("您的坐骑管制着召唤兽呢！");
			return;
		}
		// 出现放生的界面
		OptionsJframe.getOptionsJframe().getOptionsJpanel().
		showBox(TiShiUtil.Release, mount,"#W确定要将坐骑:#G"+mount.getMountname()+"#W放生吗?");  
	}

	// 刷新坐骑技能的方法
	public static void refreshMountSkills(int index) {
		MountSkillsJpanel jpanel=MountSkillsJframe.getMountSkillsJframe().getMountSkillsJpanel();
		jpanel.getModelmountskill().removeAllElements();
		jpanel.getListmountskill().removeAll();
		// 将技能展示出来
		for (int i = 0; i < ZhuJpanel.getListMount().get(index).getMountskill().size(); i++) {
			jpanel.getModelmountskill().add(i,ZhuJpanel.getListMount().get(index).getMountskill().get(i).getSkillname());
		}
		//将第一个技能的技能效果展示出来
		jpanel.getListmountskill().setSelectedIndex(0);
		//修复坐骑最后一个技能遗忘报错 313611232
		if (ZhuJpanel.getListMount().get(index).getMountskill().size()>0&&Util.calculateAddition(ZhuJpanel.getListMount().get(index), ZhuJpanel.getListMount().get(index).getMountskill().get(0).getSkillname()) != null) {
			String[] mountaut = Util.calculateAddition(ZhuJpanel.getListMount().get(index), ZhuJpanel.getListMount().get(index).getMountskill().get(0).getSkillname()).split("\\|");
			jpanel.getModelskilleffect().removeAllElements();
			// 将技能属性一个个展示出来
			for (int j = 0; j < mountaut.length; j++) {
				jpanel.getModelskilleffect().add(j, Util.changeToPercentage(mountaut[j]));
			}
		}
	}
}
