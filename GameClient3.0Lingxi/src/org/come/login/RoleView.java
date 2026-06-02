package org.come.login;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.ImageIcon;

import com.tool.role.RoleData;
import org.come.entity.RoleSummoning;
import org.come.entity.RoleTableList;
import org.come.entity.RoleTableNew;
import org.come.until.AnalysisString;
import org.come.until.UserMessUntil;
import org.come.view.View;

import com.tool.tcp.NewPart;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;

public class RoleView extends View {

	// 11返回
	SpriteBtn fanghui;
	// 选择角色背景
	private ImageIcon rolebeijing;
	private SpriteBtn btnEntergame,// 进入游戏
			btnCreateRole,
			deleteRole,
//			ChoseSpirtn, 
			rolebtn[];
	// 选中的角色名字和等级
	public String ShowRoleNameAndGrade, ShowRoleGrade;
	// 设置等级名字颜色
	public Color nameAndGradeColor;
	public RoleView(LoginJpanel loginJpanel) {
		// TODO Auto-generated constructor stub
		this.setBounds(0, 0, 800, 600);
		rolebeijing = new ImageIcon("resource/NewUi/ABFB1982.png");
		fanghui = new SpriteBtn("resource/NewUi/返回按钮", 10, 560, false);
		fanghui.setBounds(10, 560, 60, 30);
		fanghui.addMouseListener(new RoleMouslisten(11, fanghui, loginJpanel));
		this.add(fanghui);
		// 进入游戏
		btnEntergame = new SpriteBtn("resource/NewUi/按钮_进入游戏2", 300, 525, false);
		btnEntergame.setBounds(300, 525, 188, 35);
		btnEntergame.addMouseListener(new RoleMouslisten(12, btnEntergame,loginJpanel));
		this.add(btnEntergame);
		rolebtn = new SpriteBtn[5];
		// 创建新角色
		btnCreateRole = new SpriteBtn("resource/NewUi/创建新角色", 520, 34,false);
		btnCreateRole.setBounds(650, 34, 150, 73);
		btnCreateRole.addMouseListener(new RoleMouslisten(13, btnCreateRole,loginJpanel));
		this.add(btnCreateRole);
		//删除角色
//		deleteRole = new SpriteBtn("resource/NewUi/返回按钮", 700, 560, false);
//		deleteRole.setBounds(700, 560, 60, 30);
//		deleteRole.addMouseListener(new RoleMouslisten(14, deleteRole, loginJpanel));
//		this.add(deleteRole);

		sx(loginJpanel.getRoleArr(), loginJpanel);
	}
    /**刷新*/
	public void sx(RoleTableList roleArr, LoginJpanel loginJpanel){
		if (roleArr != null && roleArr.getRoleList() != null) {
			for (int i = 0; i < roleArr.getRoleList().size(); i++) {
				RoleTableNew roleTableNew = roleArr.getRoleList().get(i);
				if (rolebtn[i]==null) {
					rolebtn[i] = new SpriteBtn("resource/NewRoleUi/36角色/角色按钮_"+ roleTableNew.getLocalname(), 800, (120 + i * 75),true, 1, 120, 120);
					rolebtn[i].setBounds(630, (90 + i * 75), 200, 73);
					rolebtn[i].addMouseListener(new RoleMouslisten(14 + i,rolebtn[i], loginJpanel));
				}else {
					rolebtn[i].setSprite("resource/NewRoleUi/36角色/角色按钮_"+ roleTableNew.getLocalname());
				}
				this.add(rolebtn[i]);
				rolebtn[0].btn(2);
				if (i == 0) {
					// 等级// 角色名// 颜色
					ShowRoleGrade = AnalysisString.lvl(roleTableNew.getGrade());
					ShowRoleNameAndGrade = roleTableNew.getRolename();
					nameAndGradeColor = UIUtils.getcolor(roleTableNew.getTurnaround());
					part=SpriteFactory.createPart(roleTableNew.getSpecies_id().toString(), 2, 1, null);
				}
			}
			btnCreateRole.setSy(roleArr.getRoleList().size() * 75 + 54);
			btnCreateRole.setBounds(650, (roleArr.getRoleList().size() * 75 + 54),150, 73);
		}else {	
			btnCreateRole.setBounds(650, 34, 150, 73);
		}
		for (int i = (roleArr != null && roleArr.getRoleList() != null)?roleArr.getRoleList().size():0; i < rolebtn.length; i++) {
			if (rolebtn[i]!=null) {
				remove(rolebtn[i]);
				rolebtn[i]=null;
			}
		}
	}
	/**选中*/
	public void xz(RoleTableNew login, int i){
		//取消选中的
		LoginJpanel.quxiao(rolebtn, i);
		ShowRoleGrade = AnalysisString.lvl(login.getGrade());
		ShowRoleNameAndGrade = login.getRolename();
		nameAndGradeColor = UIUtils.getcolor(login.getTurnaround());
		part=SpriteFactory.createPart(login.getSpecies_id().toString(), 2, 1, null);
	}
	private NewPart part;
	private long time;



	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
		g.drawImage(rolebeijing.getImage(), 0, 0, 800, 600, null);
		btnEntergame.draw(g);
		btnCreateRole.draw(g);
		for (int i = 0; i < rolebtn.length; i++) {
			if (rolebtn[i] != null) {
				rolebtn[i].draw(g);
			}
		}
		// 返回按钮
		fanghui.draw(g);
		if (part!=null) {
			time+=20;
			part.draw(g, 350, 300, 4, time);
			Font f5 = UIUtils.nameFont;
			g.setFont(f5);
			// 设置角色名字// 设置等级
			// 根据名字长度计算位置
			int middle = 350; //中心点
			int size = 4;//一个字节占10像素
			int nameX = middle - String_length(ShowRoleNameAndGrade) * size;
			int levelX = middle - String_length(ShowRoleGrade) * size;
			g.setColor(UIUtils.COLOR_NAME8);
			g.drawString(ShowRoleNameAndGrade, nameX + 1, 330 + 1);
			g.setColor(nameAndGradeColor);
			g.drawString(ShowRoleNameAndGrade, nameX , 330);
			g.setColor(UIUtils.COLOR_NAME8);
			g.drawString(ShowRoleGrade, levelX + 1, 360 + 1);
			g.setColor(nameAndGradeColor);
			g.drawString(ShowRoleGrade, levelX, 360);
		}
		//删除角色 313611232
//		deleteRole.draw(g);
	}
	/**
	 * 返回字符串的字符长度
	 * @param value 
	 * @return
	 */
	public static int String_length(String value) {
		int valueLength = 0;
		String chinese = "[\u4e00-\u9fa5]";
		for (int i = 0; i < value.length(); i++) {
			String temp = value.substring(i, i + 1);
			if (temp.matches(chinese)) {
				valueLength += 2;
			} else {
				valueLength += 1;
			}
		}
		return valueLength;
	}

	public NewPart getPart() {
		return part;
	}

	public void setPart(NewPart part) {
		this.part = part;
	}
}
