package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.MsgJframe;
import org.come.Frame.TestChildJframe;
import org.come.Frame.ZhuFrame;
import org.come.bean.BabyResult;
import org.come.bean.Talent;
import org.come.entity.Baby;
import org.come.entity.Goodstable;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;

/**
 * 宝宝的天资
 * @author Administrator
 */
public class BabyTalentMouslisten implements MouseListener{
    //0 1 2基本技能  3 4 5强化按钮 6 7 8强化技能展示
	private int path;
	public BabyTalentMouslisten(int path) {
		super();
		this.path = path;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
	
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		//点击生效
		if (path<6)return;
		//判断是否有琼浆玉液
		int cx=GoodsListFromServerUntil.chaxuns(615);
		if (cx==-1){
			 ZhuFrame.getZhuJpanel().addPrompt2("你背包没有琼浆玉液");
			 return;
		}
		Goodstable goodstable=GoodsListFromServerUntil.getGoodslist()[cx];
        Baby baby=UserMessUntil.getbaby(TestChildJframe.getTestChildJframe().getTestChildJpanel().getBabyid());
		if (baby==null)return;
		String outcome=baby.getOutcome();
		if (outcome==null||outcome.equals("")){
			ZhuFrame.getZhuJpanel().addPrompt2("成年后才能强化技能");
			return;
		}
		BabyResult babyResult=UserMessUntil.getBabyResult(outcome);
		String Talents=baby.getTalents();
		if (Talents!=null&&!Talents.equals("")) {
			int weizhi=path-6;
			String[] v=Talents.split("\\|");
			if (weizhi>=0&&weizhi<3) {
			  String[] vs=v[weizhi].split("=");
              int id=Integer.parseInt(vs[0]);
              if (id<=3) {
              	ZhuFrame.getZhuJpanel().addPrompt2("该技能无法强化");
      			return;
			  }
            int lvl=Integer.parseInt(vs[1]);
            if (lvl>=10) {
            	ZhuFrame.getZhuJpanel().addPrompt2("该技能已经满级了");
				return;
			}
            Talent talent=UserMessUntil.getTalent(id);
            int camp=0;
            if (weizhi==0) {
            	camp=babyResult.getQ1();
			}else if (weizhi==1) {
				camp=babyResult.getQ2();
			}else if (weizhi==2) {
				camp=babyResult.getQ3();
			}
            if (!iscamp(camp, talent.getCamp())) {
            	ZhuFrame.getZhuJpanel().addPrompt2("此技能格子无法强化该天资");
  			    return;
			}
            String sendmes = Agreement.getAgreement().userbabyAgreement(goodstable.getRgid().toString()+"|"+baby.getBabyid()+"|"+weizhi);
    		SendMessageUntil.toServer(sendmes); 		
//            goodstable.goodxh(1);
//            GoodsMouslisten.gooduse(goodstable,1);
//            if (goodstable.getUsetime()<=0) GoodsListFromServerUntil.Deletebiaoid(goodstable.getRgid());	     
//            if (Util.random.nextInt(100)>talent.getFail()*lvl) {
//            	ZhuFrame.getZhuJpanel().addPrompt2("你孩子的"+talent.getTalentName()+"升级成功");
//  			    baby.ChangeTalent(path-6,id+"="+(lvl+1));
//  			    BabyGood.UpdaBaby(baby);
//			}else {
//			    ZhuFrame.getZhuJpanel().addPrompt2("你孩子的"+talent.getTalentName()+"升级失败");
//			}
			}
		}
	}
	//判断是否能够强化
	public boolean iscamp(int v1,int v2){
		if (v1==0) {
			return false;
		}
		if (v1==5) {
			if (v2>=1&&v2<=5) {
				return true;
			}
		}else if (v1==10) {
			if (v2>=6&&v2<=10) {
				return true;
			}
		}else if (v1==11) {
			return true;
		}else if (v1==v2) {
			return true;
		}
		return false;
	}
	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		if (path==3||path==4||path==5)return;
		Baby baby=UserMessUntil.getbaby(TestChildJframe.getTestChildJframe().getTestChildJpanel().getBabyid());
		if (baby!=null) {
			int type=path>3?1:0;
			int p=path;
			if (p>2)p-=6;
			String Talents=baby.getTalents();
			if (Talents!=null&&!Talents.equals("")) {
				String[] v=Talents.split("\\|");
				if (v.length>p) {
				    String[] vs=v[p].split("=");
                    int id=Integer.parseInt(vs[0]);
                    int lvl=Integer.parseInt(vs[1]);
                    MsgJframe.getJframe().getJapnel().talent(id,lvl,type, baby.getOutcome(),p);							
				}
			}
		}		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		FormsManagement.HideForm(46);
	}

}
