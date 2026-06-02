package com.tool.PanelDisplay;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;

import com.tool.role.RoleData;
import org.come.Frame.MsgJframe;
import org.come.Frame.Teststatejframe;
import org.come.Jpanel.GameJpanel;
import org.come.Jpanel.TeststateJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.bean.LoginResult;
import org.come.bean.PathPoint;
import org.come.mouslisten.PetAddPointMouslisten;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.image.ImageMixDeal;
import com.tool.role.GetExp;

/**人物状态窗口*/
public class RolePanelShow implements MouseListener {
	public static void Show() {
		PetAddPointMouslisten.getplayerValue1();//修复血条显示bug 313611232
//		changeGrade(ImageMixDeal.userimg.getRoleShow().getGrade());
		FormsManagement.showForm(0);
		// 打开面板
		Music.addyinxiao("开关窗口.mp3");
	}
	/** 召唤兽等级的展示 */
	public static void changeGrade(int grade) {
		TeststateJpanel teststateJpanel = Teststatejframe.getTeststatejframe().getTeststateJpanel();
		// 判断人物的等级
		if (grade <= 102) {
			teststateJpanel.getLabrolelevel().setForeground(new Color(0, 255, 0));
			teststateJpanel.getLabrolelevel().setText("0转" + grade + "级");
		} else if (grade > 102 && grade <= 210) {
			teststateJpanel.getLabrolelevel().setForeground(new Color(255, 140, 0));
			teststateJpanel.getLabrolelevel().setText("1转" + (grade - 102 + 14) + "级");
		} else if (grade > 210 && grade <= 338) {
			teststateJpanel.getLabrolelevel().setForeground(new Color(0, 245, 255));
			teststateJpanel.getLabrolelevel().setText("2转" + (grade - 210 + 14) + "级");
		} else if (grade > 338 && grade <= 459) {
			teststateJpanel.getLabrolelevel().setForeground(new Color(238, 44, 44));
			teststateJpanel.getLabrolelevel().setText("3转" + (grade - 338 + 59) + "级");
		} else if (grade > 459) {
			teststateJpanel.getLabrolelevel().setForeground(new Color(238, 44, 44));
			teststateJpanel.getLabrolelevel().setText("飞升" + (grade - 459 + 139) + "级");
		}
	}
	/** 获取人物当前等级最大经验的方法 */
	public static BigDecimal accessMaxValue(int grade) {
		BigDecimal MaxExp = null;
		// 判断人物的等级
		if (grade <= 102) {
			MaxExp = new BigDecimal(GetExp.getRoleExp(0, grade));
		} else if (grade > 102 && grade <= 210) {
			MaxExp = new BigDecimal(GetExp.getRoleExp(1, grade - 102 + 15));
		} else if (grade > 210 && grade <= 338) {
			MaxExp = new BigDecimal(GetExp.getRoleExp(2, grade - 210 + 15));
		} else if (grade > 338 && grade <= 459) {
			MaxExp = new BigDecimal(GetExp.getRoleExp(3, grade - 338 + 59));
		} else if (grade > 459) {
			MaxExp = new BigDecimal(GetExp.getRoleExp(4, grade - 459 + 139));
		}
		return MaxExp;
	}
	@Override
	public void mouseClicked(MouseEvent e) {
	}

	@Override
	public void mousePressed(MouseEvent e) {
		Show();
		ZhuJpanel.getLabroleimg().setBounds(ZhuJpanel.getLabroleimg().getX()+1, ZhuJpanel.getLabroleimg().getY()+1, 40, 40);//人物头像回弹效果
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		ZhuJpanel.getLabroleimg().setBounds(ZhuJpanel.getLabroleimg().getX()-1, ZhuJpanel.getLabroleimg().getY()-1, 40, 40);//人物头像回弹效果
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		LoginResult loginResult = RoleData.getRoleData().getLoginResult();
		Integer grade = loginResult.getGrade();
		String temp=";";
		if (grade <= 102) {
			temp="0转" + grade + "级";
		} else if (grade > 102 && grade <= 210) {
			temp="1转" + (grade - 102 + 14) + "级";
		} else if (grade > 210 && grade <= 338) {
			temp="2转" + (grade - 210 + 14) + "级";
		} else if (grade > 338 && grade <= 459) {
			temp="3转" + (grade - 338 + 59) + "级";
		} else if (grade > 459) {
			temp="飞升" + (grade - 459 + 139) + "级";
		}
		PathPoint point = GameJpanel.getGameJpanel().mousepath();
		MsgJframe.getJframe().getJapnel().rolename(loginResult.getRolename()+" 等级: "+temp, "FFFFFF",point.getX(),point.getY());
	}

	@Override
	public void mouseExited(MouseEvent e) {
		FormsManagement.HideForm(46);
	}

}
