package org.come.good;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.come.Frame.TestChildJframe;
import org.come.Frame.ZhuFrame;
import org.come.bean.BabyResult;
import org.come.entity.Baby;
import org.come.entity.Goodstable;
import org.come.mouslisten.GoodsMouslisten;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.GsonUtil;
import org.come.until.UserMessUntil;
import org.come.until.Util;

import com.tool.pet.BabyProperty;

/**
 * 孩子类物品使用
 * @author Administrator
 */
public class BabyGood {

	public static void BabyGoods(Goodstable goodstable, long type){
		Baby baby=UserMessUntil.getbaby(TestChildJframe.getTestChildJframe().getTestChildJpanel().getBabyid());
		if (baby==null) {
			ZhuFrame.getZhuJpanel().addPrompt2("你没有选中的孩子");
			return;
		}
		if (type==50) {
			training(baby,goodstable);
		}else if (type==51) {
			babySkill(baby,goodstable);
		}else if (type>=54&&type<=61) {
			babyParts(baby,goodstable);
		}else if (type==53) {
			ageReturn(baby,goodstable);
		}
	}	
	/**
	 * 培养类使用
	 */
	public static void training(Baby baby,Goodstable goodstable){
		String[] v=goodstable.getValue().split("\\|");
		v=v[Util.random.nextInt(v.length)].split("=");
		String k=v[0];
		v=v[1].split("-");
		int min=Integer.parseInt(v[0]);
		int max=Integer.parseInt(v[1]);
		int ch=max-min+1;
		int value=Util.random.nextInt(ch)+min;
		if (value<=min+1||value>=max-1) {
			value=Util.random.nextInt(ch)+min;
		}
		switch (k) {
		case "气质":
			baby.setQizhi(baby.getQizhi()+value);
			break;
		case "内力":
			baby.setNeili(baby.getNeili()+value);
			break;
		case "智力":
			baby.setZhili(baby.getZhili()+value);
			break;
		case "耐力":
			baby.setNaili(baby.getNaili()+value);
			break;
		case "名气":
			baby.setMingqi(baby.getMingqi()+value);
			break;
		case "道德":
			baby.setDaode(baby.getDaode()+value);
			break;
		case "叛逆":
			baby.setPanni(baby.getPanni()+value);
			break;
		case "玩性":
			baby.setWanxing(baby.getWanxing()+value);
			break;
		case "孝心":
			baby.setXiaoxin(baby.getXiaoxin()+value);
			break;
		}
	 	baby.setBabyage(baby.getBabyage()+10);
		adult(baby);
		UpdaBaby(baby);
		if (FormsManagement.getframe(1).isVisible())
			TestChildJframe.getTestChildJframe().getTestChildJpanel().ShowBaby(baby);	
		String msg="孩子在#G "+k+" #Y上增加了#G "+value+" #Y点属性";
		ZhuFrame.getZhuJpanel().addPrompt2(msg);
		goodstable.goodxh(1);
		GoodsMouslisten.gooduse(goodstable,1);
		
	}
	/**
	 * 判断是否成年
	 */
	public static void adult(Baby baby){
		if (baby.getBabyage()<6480)return;
		if (!(baby.getOutcome()==null||baby.getOutcome().equals("")))return;
		
		List<BabyResult> babyResults=UserMessUntil.getAllBabyResult().getAllBabyResults();
		Map<String,Integer> maps=BabyProperty.getBabyProperty().getProperty(baby,baby!=null?baby.getpartAll():null);
		int size=0;
		int max=0;
		String maxtype = "";
		String key; 
		Iterator<String> it = maps.keySet().iterator();
		while(it.hasNext()) {
		key=it.next();
		int value=maps.get(key);
		size+=value;
		if (value>=max) {
			max    =value;
			maxtype=key;
		}
		}
		BabyResult babyResult=null;
		ss:for (int i = babyResults.size()-1; i >=0; i--) {
			babyResult=babyResults.get(i);
			if (babyResult.getT1().equals("无")||babyResult.getT1().equals(maxtype)) {
				String[] t2s=babyResult.getT2().split("\\|");
				for (int j = 0; j < t2s.length; j++) {
					String[] vs=t2s[j].split("=");
					int value=size;
					if (!vs[0].equals("总")) {
						value=maps.get(vs[0]);
					}
					vs=vs[1].split("\\-");
					int bmin=Integer.parseInt(vs[0]);					
					int bmax=Integer.parseInt(vs[1]);
					if (value<bmin||value>bmax) {
						continue ss; 
					}
				}
				break ss; 
			}
		}
		if (baby.getChildSex()==0) {
		baby.setOutcome(babyResult.getNan());	
	    }else {
		baby.setOutcome(babyResult.getNv());
	    }
		ZhuFrame.getZhuJpanel().addPrompt2("孩子获得#G"+baby.getOutcome()+"结局");
	}
	/**
	 * 倒退类使用
	 */
    public static void ageReturn(Baby baby,Goodstable goodstable){
    	if (baby.getBabyage()<360) {
    		ZhuFrame.getZhuJpanel().addPrompt2("孩子太小不能使用");
    		return;
		}else if (baby.getBabyage()>=6480) {
			ZhuFrame.getZhuJpanel().addPrompt2("回不去了#15");
    		return;
		}
    	String[] v=goodstable.getValue().split("-");
		int min=Integer.parseInt(v[0]);
		int max=Integer.parseInt(v[1]);
		int ch=max-min+1;
		int value=Util.random.nextInt(ch)+min;
		int[] vs=new int[9];
		vs[0]=baby.getQizhi();
		vs[1]=baby.getNeili();
		vs[2]=baby.getZhili();
		vs[3]=baby.getNaili();
		vs[4]=baby.getMingqi();
		vs[5]=baby.getDaode();
		vs[6]=baby.getPanni();
		vs[7]=baby.getWanxing();
		vs[8]=baby.getXiaoxin();
		int pin=value/5;
		while (value>0) {
			int a=0;
			for (int i = 0; i < vs.length; i++) {
			if (vs[i]>0)continue;
			a++;
			}
			if (a>=9)break;
			int j=pin;
		    if (j>value)j=value;
			int p=Util.random.nextInt(9);
			while (vs[p]==0) {
				p=Util.random.nextInt(9);
			}
			if (j>vs[p])j=vs[p];
			vs[p]-=j;
			value-=j;
		}
		baby.setQizhi(vs[0]);
		baby.setNeili(vs[1]);
		baby.setZhili(vs[2]);
		baby.setNaili(vs[3]);
		baby.setMingqi(vs[4]);
		baby.setDaode(vs[5]);
		baby.setPanni(vs[6]);
		baby.setWanxing(vs[7]);
		baby.setXiaoxin(vs[8]);
		baby.setBabyage(baby.getBabyage()-360);
		UpdaBaby(baby);
		if (FormsManagement.getframe(1).isVisible())
			TestChildJframe.getTestChildJframe().getTestChildJpanel().ShowBaby(baby);	
		ZhuFrame.getZhuJpanel().addPrompt2("孩子回到了一年前");
		goodstable.goodxh(1);
		GoodsMouslisten.gooduse(goodstable,1);
		
	}
	/**
	 * 金丹
	 * 技能获取类使用
	 */
    public static void babySkill(Baby baby,Goodstable goodstable){
    	String sendmes = Agreement.getAgreement().userbabyAgreement(goodstable.getRgid().toString()+"|"+baby.getBabyid());
		SendMessageUntil.toServer(sendmes);
//    	int path=-1;
//    	if (goodstable.getValue()!=null&&!goodstable.getValue().equals("")) {
//			path=Integer.parseInt(goodstable.getValue());
//		}
//        int talentid=1+Util.random.nextInt(51);
//        if (goodstable.getGoodsname().indexOf("高级")!=-1) {
//        	talentid=5+Util.random.nextInt(24)*2;
//		}
//        if (talentid>=3)talentid+=997;
//        Talent talent=UserMessUntil.getTalent(talentid);
//        if (talent==null)return;
//        if (baby.ChangeTalent(path==-1?Util.random.nextInt(3):path,talentid+"")) {
//        	UpdaBaby(baby);
//         	BigDecimal big=ImageMixDeal.userimg.getLoginResult().getBabyId();
//    		if (big==null)big=new BigDecimal(-1);
//    		if (big.compareTo(baby.getBabyid())==0)
//    			RoleProperty.ResetBaby(baby);
//    		if (FormsManagement.getframe(1).isVisible())
//    			TestChildJframe.getTestChildJframe().getTestChildJpanel().ShowBaby(baby);	
//    		ZhuFrame.getZhuJpanel().addPrompt2("孩子学会了"+talent.getTalentName());
//		}else {
//			ZhuFrame.getZhuJpanel().addPrompt2("孩子已经学会了"+talent.getTalentName());
//		}
//		goodstable.goodxh(1);
//		GoodsMouslisten.gooduse(goodstable,1);
	}
	/**
	 * 强化天资类使用
	 */
    public static void babySkillUP(Baby baby,Goodstable goodstable){
		
	}
	/**
	 * 54男孩衣服   55女孩衣服   
       56男孩帽子   57女孩帽子   
       58男孩鞋子   59女孩鞋子
       60男孩武器   61女孩武器
                     帽子衣服武器鞋子
	 * 装备类使用
	 */
    public static void babyParts(Baby baby,Goodstable good2){
    	int type=(int) (good2.getType()-54)/2;
    	if (type<0)type=0;
    	else if(type>3)type=3;
    	if (baby.getChildSex()==0&&good2.getType()%2!=0) {
    		ZhuFrame.getZhuJpanel().addPrompt2("这是女孩子用的");
    		return;
		}else if (baby.getChildSex()==1&&good2.getType()%2==0) {
			ZhuFrame.getZhuJpanel().addPrompt2("这是男孩子用的");
			return;
		}
    	Goodstable good1=GoodsListFromServerUntil.fushis.get(baby.ChangePart(good2.getRgid(),type));
    	if (TestChildJframe.getTestChildJframe().getTestChildJpanel().ChangeParts(baby,good1,good2,type)) {
        	UpdaBaby(baby);	
		}else {
			if (good1==null)baby.ChangePart(new BigDecimal(-1),type);	
			else baby.ChangePart(good1.getRgid(),type);	
		}
	}
    /**
     * 更新宝宝数据
     */
    public static void UpdaBaby(Baby baby){
    	String serverMes = null;
		try {
			serverMes = Agreement.getAgreement().updababy(GsonUtil.getGsonUtil().getgson().toJson(baby));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		SendMessageUntil.toServer(serverMes);
    }
}
