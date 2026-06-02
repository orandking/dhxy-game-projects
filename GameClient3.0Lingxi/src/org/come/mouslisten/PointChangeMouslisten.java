package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Frame.MsgJframe;
import org.come.Frame.TestPetJframe;
import org.come.Frame.Teststatejframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.GameJpanel;
import org.come.Jpanel.TestPetJpanel;
import org.come.Jpanel.TeststateJpanel;
import org.come.bean.LoginResult;
import org.come.bean.PathPoint;
import org.come.entity.RoleSummoning;
import org.come.shaung.Change_shuangJframe;
import org.come.shaung.Change_shuangJpanel;
import org.come.until.FormsManagement;
import org.come.until.UserMessUntil;

import com.tool.role.RoleData;
import com.tool.role.RoleProperty;

/**
 * 点数变化监听
 * @author Administrator
 */
public class PointChangeMouslisten implements MouseListener{
    //0减1加 以此类推
	//人物操作
	//01根骨23灵性45力量67敏捷89定力
	//召唤兽操作
	//1011根骨12\13灵性14\15力量16\17敏捷  18 19定力
	private int type;
	
	public PointChangeMouslisten(int type) {
		super();
		this.type = type;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		point(type,(e.isShiftDown()?10:1)*(type%2==0?-1:1));
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		PathPoint point=GameJpanel.getGameJpanel().mousepath();
		MsgJframe.getJframe().getJapnel().ewts("按Shift键加10点", point.getX(), point.getY());
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		FormsManagement.HideForm(46);
	}
	/**
	 * 加点 双属性
	 */
	public void point(int type,int point){
		if (type<10) {
			rolepoint(RoleData.getRoleData().getLoginResult(), type, point);
		}else if(type<20)  {
			petpoint(UserMessUntil.getChosePetMes(), type, point);
		}else if(type<30){//双属性
			rolepoint1(RoleData.getRoleData().getLoginResult(), type, point);
		}else{
			rolepoint2(RoleData.getRoleData().getLoginResult(), type, point);
		}
	}
	/**
	 * 人物加点
	 */
	public void rolepoint(LoginResult loginResult,int type,int point){
		type=type/2;
		TeststateJpanel jpanel=Teststatejframe.getTeststatejframe().getTeststateJpanel();
		point=addpoint(getdz(type, loginResult, null), jpanel.getdian(type),jpanel.getdian(5), point);
		if (point==0){
			ZhuFrame.getZhuJpanel().addPrompt2("已无法改变点数");
			return;
		} 
		jpanel.adddian(type, point);	
	}

	//双属性
	public void rolepoint1(LoginResult loginResult, int type, int point){
		type = (type - 20) / 2;
		Change_shuangJpanel jpanel = Change_shuangJframe.getChange_shuangjframe().getChange_shuangjpanel();
		point = addpoint(getdz1(type, loginResult, 1), jpanel.getdian(type), jpanel.getdian(5), point);
		if(point == 0) {
			ZhuFrame.getZhuJpanel().addPrompt2("已无法改变点数，请花费5亿重置");
			return;
		} else {
			jpanel.adddian(type, point);
			return;
		}
	}
	//双属性
	public void rolepoint2(LoginResult loginResult, int type, int point) {
		type = (type - 30) / 2;
		Change_shuangJpanel jpanel = Change_shuangJframe.getChange_shuangjframe().getChange_shuangjpanel();
		point = addpoint(getdz1(type, loginResult, 2), jpanel.getdian1(type), jpanel.getdian1(5), point);
		if(point == 0) {
			ZhuFrame.getZhuJpanel().addPrompt2("已无法改变点数，请花费5亿重置");
			return;
		} else {
			jpanel.adddian1(type, point);
			return;
		}
	}

	/**
	 * 召唤兽加点
	 */
	public void petpoint(RoleSummoning pet,int type,int point){
		if (pet==null) {
			ZhuFrame.getZhuJpanel().addPrompt2("没有选中的召唤兽");
			return;
		}
		type=type/2-5;
		TestPetJpanel jpanel=TestPetJframe.getTestPetJframe().getTestPetJpanel();
		point=addpoint(getdz(type, null, pet), jpanel.getdian(type),jpanel.getdian(5), point);
		if (point==0){
			ZhuFrame.getZhuJpanel().addPrompt2("已无法改变点数");
			return;
		} 
		jpanel.adddian(type, point);	
	}
	public PointChangeMouslisten() {
		// TODO Auto-generated constructor stub
	}
	/**
	 * 返回能够增加的点数
	 */
	public int addpoint(int d,int z,int f,int point){
		if (d>z+point) point=d-z;
		if (f-point<0) point=f;	
		return point;	
	}
	/**
	 * 获取d
	 */
	public int getdz(int type,LoginResult loginResult,RoleSummoning pet){
		if (loginResult!=null) {
			if (type==0) {
				type=RoleProperty.getBone(loginResult);
			}else if (type==1) {
				type=RoleProperty.getSpir(loginResult);
			}else if (type==2) {
				type=RoleProperty.getPower(loginResult);
			}else if (type==3) {
				type=RoleProperty.getSpeed(loginResult);
			}else if (type==4) {
				type=RoleProperty.getCalm(loginResult);
			}
		}else if (pet!=null) {
			if (type==0) {
				type=pet.getZBone();
			}else if (type==1) {
				type=pet.getZSpir();
			}else if (type==2) {
				type=pet.getZPower();
			}else if (type==3) {
				type=pet.getZSpeed();
			}else if (type==4) {
				type=pet.getZCalm();
			}
		}
		return type;
	}


	//双属性
	public int getdz1(int type, LoginResult loginResult, int shu) {
		if(loginResult != null) {
			int v1 = 0;
			int v2 = 0;
			int v3 = 0;
			int v4 = 0;
			int v5 = 0;
			int v11 = 0;
			int v22 = 0;
			int v33 = 0;
			int v44 = 0;
			int v55 = 0;
			if(loginResult.getShuangsx() != null) {
				String shuangsx = loginResult.getShuangsx();
				if(shuangsx.startsWith("S")){
					shuangsx=shuangsx.substring(1);
				}
				String vs[] = shuangsx.split("\\|");
				String vs1[] = vs[0].split("=");
				String vs2[] = vs[1].split("=");
				v1 = Integer.parseInt(vs1[0]);
				v2 = Integer.parseInt(vs1[1]);
				v3 = Integer.parseInt(vs1[2]);
				v4 = Integer.parseInt(vs1[3]);
				v5 = Integer.parseInt(vs1[4]);
				v11 = Integer.parseInt(vs2[0]);
				v22 = Integer.parseInt(vs2[1]);
				v33 = Integer.parseInt(vs2[2]);
				v44 = Integer.parseInt(vs2[3]);
				v55 = Integer.parseInt(vs2[4]);
			}
			if(shu == 1) {
				if(type == 0)
					type = v1;
				else
				if(type == 1)
					type = v2;
				else
				if(type == 2)
					type = v3;
				else
				if(type == 3)
					type = v4;
				else
				if(type == 4)
					type = v5;
			} else
			if(type == 0)
				type = v11;
			else
			if(type == 1)
				type = v22;
			else
			if(type == 2)
				type = v33;
			else
			if(type == 3)
				type = v44;
			else
			if(type == 4)
				type = v55;
		}
		return type;
	}
}
