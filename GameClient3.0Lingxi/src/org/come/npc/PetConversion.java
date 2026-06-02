package org.come.npc;

import java.math.BigDecimal;
import java.util.List;

import org.come.Frame.ZhuFrame;
import org.come.Jpanel.ZhuJpanel;
import org.come.action.NpcMenuAction;
import org.come.entity.Mount;
import org.come.entity.RoleSummoning;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.AnalysisString;
import org.come.until.UserMessUntil;

import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;

public class PetConversion implements NpcMenuAction {

	@Override
	public void menuControl(String type) {
		if(type.equals("转生当前召唤兽")){
			petTurnaround();
		}else if (type.equals("点化当前坐骑")) {
			dianhuaMount();
		}else if (type.equals("点化当前召唤兽")) {
			dianhuaPet();
		}else if(type.equals("飞升当前参战神兽")){
			revealPet();
		}else if(type.equals("神兽学习技能")){
			petLearnSkill();
		}
	}
	/**神兽学习技能*/
	public void petLearnSkill(){
		//判断当前是否有携带召唤兽
		if (RoleData.getRoleData().getLoginResult().getSummoning_id() ==null) {
			ZhuFrame.getZhuJpanel().addPrompt2("您并没有携带召唤兽!!!");
			return;
		}
		RoleSummoning pet=null;			
		for (int i = 0; i < UserMessUntil.getPetListTable().size(); i++) {
			if(UserMessUntil.getPetListTable().get(i).getSid().compareTo(RoleData.getRoleData().getLoginResult().getSummoning_id()) == 0){
				pet=UserMessUntil.getPetListTable().get(i);
				break;
			}
		}
		if (pet==null)return;
		//判断携带的召唤兽是否是神兽313611232
		if (!pet.getSsn().equals("2")&&!pet.getSsn().equals("3")&&!pet.getSsn().equals("4")&&!pet.getSsn().equals("7")) {
			ZhuFrame.getZhuJpanel().addPrompt2("您携带的召唤兽并不是神兽!!!");
			return;
		}
        if (RoleData.getRoleData().getLoginResult().getGold().compareTo(new BigDecimal(50000000))<0) {
    		ZhuFrame.getZhuJpanel().addPrompt2("金币不足!!!");
    		return;
		}
        if (pet.getFriendliness()<500000) {
        	ZhuFrame.getZhuJpanel().addPrompt2("您的神兽亲密值不足500000!!!");
        	return;
		}
        if (pet.getOpenSeal()!=9) {
    		ZhuFrame.getZhuJpanel().addPrompt2("您的神兽技能格子还未解封!!!");
    		return;
		}
    	String sendmes = Agreement.getAgreement().userpetAgreement("SS|"+pet.getSid());
		SendMessageUntil.toServer(sendmes);	
	}
	/**飞升当前参战神兽*/
	public void revealPet(){
		//判断当前是否有携带召唤兽
		if (RoleData.getRoleData().getLoginResult().getSummoning_id() ==null) {
			ZhuFrame.getZhuJpanel().addPrompt2("您并没有携带召唤兽!!!");
			return;
		}
		RoleSummoning pet=null;			
		for (int i = 0; i < UserMessUntil.getPetListTable().size(); i++) {
			if(UserMessUntil.getPetListTable().get(i).getSid().compareTo(RoleData.getRoleData().getLoginResult().getSummoning_id()) == 0){
				pet=UserMessUntil.getPetListTable().get(i);
				break;
			}
		}
		if (pet==null)return;
		//3次飞升且没有点属性
		if(pet.getRevealNum()>2&&pet.getIsThree()==0){
			String sendmes = Agreement.getAgreement().userpetAgreement("ISTHREE|"+pet.getSid());
			SendMessageUntil.toServer(sendmes);
			return;
		}

		//判断携带的召唤兽是否是神兽
		if (!pet.getSsn().equals("3")&&!pet.getSsn().equals("4")) {
			ZhuFrame.getZhuJpanel().addPrompt2("您携带的召唤兽不是可飞升的神兽!!!");
			return;
		}
		//先判断金币是否足够
		if(RoleData.getRoleData().getLoginResult().getGold().compareTo(new BigDecimal(5000000)) <0){
			ZhuFrame.getZhuJpanel().addPrompt2("金币不足5000000两!");
			return;
		}	
		boolean bool = false;
		//判断条件是否够
		if(pet.getRevealNum() == 0){//第1次飞升
			if(pet.getGrade() >= 50)bool = true;
		}else if(pet.getRevealNum() == 1){//第2次飞升
		    if(pet.getGrade() >= 188)bool = true;
		}else if(pet.getRevealNum() == 2){//第3次飞升
			if(pet.getGrade() >= 316)bool = true;
		}
		if (!bool) {
			ZhuFrame.getZhuJpanel().addPrompt2("您的神兽 "+pet.getSummoningname()+" 不符合飞升的条件!");
			return;
		}		
		String sendmes = Agreement.getAgreement().userpetAgreement("FS|"+pet.getSid());
		SendMessageUntil.toServer(sendmes);
	}
	/**召唤兽点化*/
	public void dianhuaPet(){
        if (AnalysisString.lvltrue(RoleData.getRoleData().getLoginResult().getGrade())<=3) {
        	ZhuFrame.getZhuJpanel().addPrompt2("人物飞升后才能点化召唤兽");	
			return;
		}
		BigDecimal sid=RoleData.getRoleData().getLoginResult().getSummoning_id();
		RoleSummoning pet=null;
		if (sid!=null) {
			for (int i = 0; i < UserMessUntil.getPetListTable().size(); i++) {
				if (UserMessUntil.getPetListTable().get(i).getSid().longValue()==sid.longValue()) {
					pet=UserMessUntil.getPetListTable().get(i);
					break;
				}
			}
		}
		if (pet==null) {
			ZhuFrame.getZhuJpanel().addPrompt2("你没有参战的召唤兽！");	
			return;
		}
		if (pet.getGrade()!=543) {
			ZhuFrame.getZhuJpanel().addPrompt2("召唤兽等级不够");	
			return;
		}
		if (pet.getFriendliness()<2000000) {
			ZhuFrame.getZhuJpanel().addPrompt2("召唤兽亲密不够200万");	
			return;
		}
		String sendmes = Agreement.getAgreement().userpetAgreement("DH|"+pet.getSid());
		SendMessageUntil.toServer(sendmes);
	}
	/**转生当前召唤兽*/
	public void petTurnaround(){
		BigDecimal sid=RoleData.getRoleData().getLoginResult().getSummoning_id();
		RoleSummoning pet=null;
		if (sid!=null) {
			for (int i = 0; i < UserMessUntil.getPetListTable().size(); i++) {
				if (UserMessUntil.getPetListTable().get(i).getSid().longValue()==sid.longValue()) {
					pet=UserMessUntil.getPetListTable().get(i);
					break;
				}
			}
		}
		if (pet==null) {
			ZhuFrame.getZhuJpanel().addPrompt2("你没有参战的召唤兽！");	
			return;
		}
        if (pet.getTurnRount()>=RoleData.getRoleData().getLoginResult().getTurnAround()) {
    		ZhuFrame.getZhuJpanel().addPrompt2("快去升级吧!你快驾驭不你的召唤兽了");	
        	return;
		}
        if (pet.getTurnRount()>=3) {
        	ZhuFrame.getZhuJpanel().addPrompt2("最高到3转");	
			return;
		}
        if (RoleData.getRoleData().getLoginResult().getGold().compareTo(new BigDecimal(200000)) < 0) {
        	ZhuFrame.getZhuJpanel().addPrompt2("金币不足！");
        	return;
		}
        int lvl=pet.getGrade();
        int petTurn=pet.getTurnRount();
        if (petTurn==0) {
			if (lvl!=100) {
				ZhuFrame.getZhuJpanel().addPrompt2("你的召唤兽"+pet.getSummoningname()+"等级不够,还需多加历练!");
				return;
			}
			if(pet.getFriendliness()<100000){
				ZhuFrame.getZhuJpanel().addPrompt2("您的召唤兽与您的亲密值不足10万");
				return;
			}
		}else if (petTurn==1) {
			if (lvl!=221) {
				ZhuFrame.getZhuJpanel().addPrompt2("你的召唤兽"+pet.getSummoningname()+"等级不够,还需多加历练!");
				return;
			}
			if(pet.getFriendliness()<200000){
				ZhuFrame.getZhuJpanel().addPrompt2("您的召唤兽与您的亲密值不足20万");
				return;
			}
		}else if (petTurn==2) {
			if (lvl!=362) {
				ZhuFrame.getZhuJpanel().addPrompt2("你的召唤兽"+pet.getSummoningname()+"等级不够,还需多加历练!");
				return;
			}
			if(pet.getFriendliness()<500000){
				ZhuFrame.getZhuJpanel().addPrompt2("您的召唤兽与您的亲密值不足50万");
				return;
			}
		}
        String sendmes = Agreement.getAgreement().userpetAgreement("ZS|"+pet.getSid());
		SendMessageUntil.toServer(sendmes);
	}
	/**点化当前坐骑*/
	public void dianhuaMount(){
		if (ImageMixDeal.userimg.getRoleShow().getMount_id()==0) {ZhuFrame.getZhuJpanel().addPrompt2("你当前未骑坐骑");return;}
		int mount_id=ImageMixDeal.userimg.getRoleShow().getMount_id();
		Mount mount=null;
		List<Mount> mounts=ZhuJpanel.getListMount();
		if (mounts!=null) {
			for (int i = 0; i < mounts.size(); i++) {
				if (mounts.get(i).getMountid()==mount_id) {
					mount=mounts.get(i);
					break;
				}
			}
		}
//		坐骑点化功能，点化要求当前坐骑要求必须满等级，满熟练，
//		点化后等级将退回0级，熟练度清0，坐骑点化后，管制加1，各项初值均提升3，熟练度上限增加为150000,管制范围扩大，能力更强。
		if (mount==null) {
			ZhuFrame.getZhuJpanel().addPrompt2("你当前未骑坐骑");	
			return;
		}
		if (mount.getMountlvl()!=100||mount.getProficiency()<100000) {
			ZhuFrame.getZhuJpanel().addPrompt2("坐骑不符合点化要求");	
			return;
		}//坐骑管制313611232
		if (mount.getSid()!=null||mount.getOthrersid()!=null||mount.getSid3()!=null||mount.getSid4()!=null||mount.getSid5()!=null||mount.getSid6()!=null
				||mount.getSid7()!=null||mount.getSid8()!=null||mount.getSid9()!=null||mount.getSid10()!=null||mount.getSid11()!=null||mount.getSid12()!=null
				||mount.getSid13()!=null||mount.getSid14()!=null||mount.getSid15()!=null) {
			ZhuFrame.getZhuJpanel().addPrompt2("坐骑还管制着召唤兽");	
			return;
		}
		String sendmes = Agreement.getAgreement().usermountAgreement("DH|"+mount.getMid());
		SendMessageUntil.toServer(sendmes);
	}
}
