package come.tool.FightingEffect;

import java.awt.event.KeyEvent;

import org.come.Frame.ZhuFrame;
import org.come.socket.GameClient;
import org.come.until.ScrenceUntil;

import com.tool.tcp.GetTcpPath;
import com.tool.tcp.NewPart;
import com.tool.tcp.SpriteFactory;

import come.tool.Fighting.FightingMixDeal;
import come.tool.Fighting.FightingState;
import come.tool.Fighting.Fightingimage;
import come.tool.Fighting.ShadowMode;
import come.tool.Fighting.SkillSpell;
import come.tool.Fighting.StateProgress;

/**
 * 
 * @author Administrator
 *
 */
public enum  EffectType {
     
	/**0  none*/
	Null(null),
	/** 1 移动  */
	Move(new MoveEffect()),
	/** 2 动画效果  */
	Attack(new AttackEffect()),
	/** 3 召唤召回闪现处理  */
	Pet(new Pet()),
	/** 4逃跑效果  */
	Escape(new EscapeEffect()),
	/** 5捕捉效果  */
	PetCatch(new PetCatch()),
	/** 6技能移动效果  */
	MoveSkill(new MoveSkillEffect()),
	/** 7灵宝技能修复 支援*/
	Ling(new Ling()),
	;
    private Effect action;
	
	private EffectType (Effect action){
		this.action = action;
	}
	public Effect getTarget() {
		return action;
	}
	public static Effect getEffectById(int effectId){
		EffectType[] values = EffectType.values();
		EffectType effectType = values[effectId];
		return effectType.getTarget();
	}
	/** 方向调整 
	 *      71  35
		    53  17*/
	public static int getdir(int dir,int camp){
		if (camp==FightingMixDeal.camp||(camp==1&&FightingMixDeal.camp==-1)) {
          if (dir==7)dir=3;
          else if (dir==3)dir=7;
          else if (dir==5)dir=1;
          else if (dir==1)dir=5;}
		return dir;
	}
	/**
	 * 数据显示
	 */
	public static StateProgress getProgress(FightingState State,int path){
		StateProgress progress=new StateProgress();
		progress.setMan(path);
		progress.setData2(State.getStartState());
		progress.setData(State.getProcessState());
		progress.setBuff(State.getBuff());
		if (State.getHp_Change()!=null)progress.setHp_Change(State.getHp_Change().longValue());
		if (State.getMp_Change()!=null)progress.setMp_Change(State.getMp_Change().longValue());
		if (State.getYq_c()!=null)progress.setYq_Change(State.getYq_c().intValue());
		if (State.getNq_c()!=null)progress.setNq_Change(State.getNq_c().intValue());
		progress.setAddchixu(State.getEndState_1());
		progress.setDeletechixu(State.getEndState_2());
		progress.setMusic(State.getSkillsy());
		progress.setText(State.getText());
		Fightingimage image=FightingMixDeal.CurrentData.get(path);
		if (State.getUp()!=null&&!State.getUp().equals("")) {
			String[] vs=State.getUp().split("\\|");
			for (int i = 0; i < vs.length; i++) {
				if (vs[i].startsWith("HP")) {
					image.getFightingManData().setHp_Total(Integer.parseInt(vs[i].split("=")[1]));
				}else if (vs[i].startsWith("MP")) {
					image.getFightingManData().setMp_Total(Integer.parseInt(vs[i].split("=")[1]));
				}
			}
		}
		if (State.getSkin()!=null&&!State.getSkin().equals("")) {
			image.getFightingManData().setModel(State.getSkin());
			NewPart part=image.getFightingManData().getPart();
			if (image.getFightingManData().getHp_Current()<=0) {part.setAct(8);}
			else {part.setAct(7);}
			image.setPart(part);
		}
        if (State.getSkillskin()!=null&&!State.getSkillskin().equals("4000")) {
        	SkillSpell skill=new SkillSpell();
        	String skin=State.getSkillskin();
        	int skinID=0;
        	try {
        		if (skin.charAt(0)>=KeyEvent.VK_0&&skin.charAt(0)<=KeyEvent.VK_9) {
        			skinID=Integer.parseInt(skin);
        		}		
			} catch (Exception e) {
				// TODO: handle exception
			}
        	
        	if (skinID==1830||skinID==1867||skinID==1090||(skinID>=3036&&skinID<=3044)) {
				if (State.getCamp()==FightingMixDeal.camp) {
					skill.setX(ScrenceUntil.Screen_x/4*3);
					skill.setDir(1);
				}else {
					skill.setX(ScrenceUntil.Screen_x/4*1);		
				}
				skill.setY(ScrenceUntil.Screen_y/2);	
				skill.setSkinpath(1);
			}else if (skinID==1075||skinID==1070||skinID==1065||skinID==1035||skinID==1085||
					  skinID==1095||skinID==1100||skinID==1234||skinID==1236||skinID==7012||skin.equals("捕捉")) {
                skill.setX(ScrenceUntil.Screen_x/2);
				skill.setY(ScrenceUntil.Screen_y/2);	
				skill.setSkinpath(1);
			}else if (skinID==4001||skinID==4002||skinID==4003||skinID==4004) {
				int dir=EffectType.getdir(3,image.getFightingManData().getCamp());	
				NewPart part=SpriteFactory.createPart(skin, -1, 0, null);
				ShadowMode shadowMode=new ShadowMode(part, dir==3?image.getX()+70:image.getX()-70,  dir==3?image.getY()+30:image.getY()-30, null, dir==3?1:0);
				skill.setShadowMode(shadowMode);
			}else if(skinID==1005||skinID==1010||skinID==1015||skinID==1020||skinID==1025||skinID==1030||skinID==1035||skinID==1040||skinID==1045||skinID==1050||skinID==1055||skinID==1060||skinID==1065||skinID==1070||skinID==1075||skinID==1080){
				//全屏法术 313611232
        		if(GameClient.quanpin==1){
					skill.setX(ScrenceUntil.Screen_x/2);
					skill.setY(ScrenceUntil.Screen_y/2);
					skill.setSkinpath(1);
				}else if(GameClient.quanpin==0){
					skin=skin+"新";
					skill.setX(image.getX());
					skill.setY(image.getY());
					skill.setSkinpath(0);
				}
			}else if(skinID==1255||skinID==1257||skinID==1260||skinID==60003||skinID==60004) {//心猿
				skill.setX(image.getX());
				skill.setY(image.getY());
				skill.setSkinpath(0);
				skill.setDir(2);
			}else  if(skinID==1259||(skinID>=1263&&skinID<=1266)) {//心猿
				skill.setX(image.getX()+50);
				skill.setY(image.getY()+25);
				skill.setSkinpath(0);
				skill.setDir(2);
			}else  if(skinID==1262) {//心猿
				skill.setX(image.getX()+50);
				skill.setY(image.getY()+25);
				skill.setSkinpath(0);
				skill.setDir(1);
			}else {
				skill.setX(image.getX());
				skill.setY(image.getY());
				skill.setSkinpath(0);
			}
        	skill.setSkillid(GetTcpPath.getSkillTcp(skin));
        	progress.setSpell(skill);
		}
		if (State.getMsg()!=null&&State.getCamp()==FightingMixDeal.camp&&FightingMixDeal.myman()==State.getMan()) {
			ZhuFrame.getZhuJpanel().addPrompt2(State.getMsg());
		}
		return progress;	
	}
}
