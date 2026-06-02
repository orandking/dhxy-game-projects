package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.tool.PanelDisplay.RolePanelShow;
import com.tool.role.GetExp;
import org.come.Frame.MsgJframe;
import org.come.Jpanel.GameJpanel;
import org.come.bean.LoginResult;
import org.come.bean.PathPoint;
import org.come.entity.RoleSummoning;
import org.come.good.Medicine;
import org.come.until.AnalysisString;
import org.come.until.FormsManagement;
import org.come.until.UserMessUntil;

import com.tool.pet.PetProperty;
import com.tool.role.RoleData;
import com.tool.role.RoleProperty;

import come.tool.Fighting.FightingMixDeal;
import come.tool.handle.HandleState;

public class ZDCYMouslisten implements MouseListener{

	private int i;
	public ZDCYMouslisten(int i) {
		super();
		this.i = i;
	}
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		if (FightingMixDeal.State!=HandleState.USUAL) return;
		Medicine.zdchiyao(i);
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		int z = 0;
		long d = 0;
		if(i>=0&&i<=3) {
			if (i == 0) {
				z = RoleProperty.getHp(RoleData.getRoleData().getLoginResult());
				d = RoleData.getRoleData().getLoginResult().getHp().intValue();
			} else if (i == 1) {
				z = RoleProperty.getMp(RoleData.getRoleData().getLoginResult());
				d = RoleData.getRoleData().getLoginResult().getMp().intValue();
			} else if (i == 2) {
				if (RoleData.getRoleData().getLoginResult().getSummoning_id() == null) {
					return;
				}
				RoleSummoning rs = UserMessUntil.getPetRgid(RoleData.getRoleData().getLoginResult().getSummoning_id());
				if(rs==null){
					return;
				}
				int[] pets = PetProperty.getPetHMASp(rs);
				z = pets[0];
				d = rs.getBasishp();
			} else if (i == 3) {
				if (RoleData.getRoleData().getLoginResult().getSummoning_id() == null) {
					return;
				}
				RoleSummoning rs = UserMessUntil.getPetRgid(RoleData.getRoleData().getLoginResult().getSummoning_id());
				if(rs==null){
					return;
				}
				int[] pets = PetProperty.getPetHMASp(rs);
				z = pets[1];
				d = rs.getBasismp();
			}
			MsgJframe.getJframe().getJapnel().showXF((i % 2 == 0 ? "HP:" : "MP:") + d + "/" + z, i % 2 == 0 ? "7fb80e" : "009ad6");
		}else if(i==4){
			if (RoleData.getRoleData().getLoginResult().getSummoning_id() == null) {
				return;
			}
			RoleSummoning rs = UserMessUntil.getPetRgid(RoleData.getRoleData().getLoginResult().getSummoning_id());
			if(rs==null){
				return;
			}
			String max = GetExp.getBBExp(rs.getTurnRount(), AnalysisString.petLvlint(rs.getGrade().intValue())) + "";
			String curr = rs.getExp().toString();
			curr = curr.length() > 7&&curr.length() < 9 ? BigDecimal.valueOf(Double.valueOf(curr)/10000).setScale(2, RoundingMode.HALF_UP) + "万" :curr.length() > 8 ? BigDecimal.valueOf(Double.valueOf(curr)/100000000).setScale(2, RoundingMode.HALF_UP) + "亿": curr;
			max = max.length() > 7&&max.length()<9 ? BigDecimal.valueOf(Double.valueOf(max)/10000).setScale(2, RoundingMode.HALF_UP) + "万" :max.length() > 8 ? BigDecimal.valueOf(Double.valueOf(max)/100000000).setScale(2, RoundingMode.HALF_UP) + "亿": max;
			MsgJframe.getJframe().getJapnel().showXF("EXE:" + curr + "/" + max, "7FFF00");
		}else if(i==5){
			LoginResult loginResult = RoleData.getRoleData().getLoginResult();
			String max = RolePanelShow.accessMaxValue(loginResult.getGrade().intValue()).toString();
			String curr=RoleData.getRoleData().getLoginResult().getExperience().toString();
			curr = curr.length() > 7&&curr.length() < 9 ? BigDecimal.valueOf(Double.valueOf(curr)/10000).setScale(2, RoundingMode.HALF_UP) + "万" :curr.length() > 8 ? BigDecimal.valueOf(Double.valueOf(curr)/100000000).setScale(2, RoundingMode.HALF_UP) + "亿": curr;
			max = max.length() > 7&&max.length()<9 ? BigDecimal.valueOf(Double.valueOf(max)/10000).setScale(2, RoundingMode.HALF_UP) + "万" :max.length() > 8 ? BigDecimal.valueOf(Double.valueOf(max)/100000000).setScale(2, RoundingMode.HALF_UP) + "亿": max;

			MsgJframe.getJframe().getJapnel().showXF("EXE:" + curr + "/" + max, "7FFF00");
		}else if(i==10){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().showMsg("宝宝(Alt+Y)", point.getX(), point.getY());
		}else if(i==11){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().showMsg("道具(Alt+E)", point.getX(), point.getY());
		}else if(i==12){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().showMsg("组队(Alt+T)", point.getX(), point.getY());
		}else if(i==13){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().showMsg("攻击(Alt+A)", point.getX(), point.getY());
		}else if(i==14){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().showMsg("给予(Alt+G)", point.getX(), point.getY());
		}else if(i==15){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().showMsg("交易(Alt+X)", point.getX(), point.getY());
		}else if(i==16){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().showMsg("坐骑(Alt+R)", point.getX(), point.getY());
		}else if(i==17){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().showMsg("任务(Alt+Q)", point.getX(), point.getY());
		}else if(i==18){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().showMsg("交友(Alt+F)", point.getX(), point.getY());
		}else if(i==19){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().showMsg("帮派(Alt+B)", point.getX(), point.getY());
		}else if(i==20){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().showMsg("系统(Alt+S)", point.getX(), point.getY());
		}else if(i==21){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().shuangbei("双倍加成", point.getX()+80, point.getY()+50);
		}else if(i==22){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			Date date = new Date();
			DateFormat df = new SimpleDateFormat("HH:mm:ss");
			String format = df.format(date);
			MsgJframe.getJframe().getJapnel().showXFD6(format, point.getX(), point.getY()-40);
		}else if(i==23){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().shuangbei("当前仙玉", point.getX()+80, point.getY()+50);
		}else if(i==24){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().shuangbei("累计充值", point.getX()+80, point.getY()+50);
		}else if(i==25){
			PathPoint point = GameJpanel.getGameJpanel().mousepath();
			MsgJframe.getJframe().getJapnel().shuangbei("当前积分", point.getX()+80, point.getY()+50);
		}else if(i==26){//快捷键
//			PathPoint point = GameJpanel.getGameJpanel().mousepath();
//			MsgJframe.getJframe().getJapnel().showXFDS("点击缩放", point.getX(), point.getY());
		}
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		FormsManagement.HideForm(46);
	}

}
