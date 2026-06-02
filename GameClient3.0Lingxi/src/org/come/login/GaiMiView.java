package org.come.login;

import com.tool.tcpimg.UIUtils;
import org.apache.commons.lang.StringUtils;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.view.View;

import javax.swing.*;
import java.awt.*;

public class GaiMiView extends View {
	private JLabel labMsgTip;
	private JTextField textAcc;// 账号
	private JPasswordField Oldpassword,// 旧密码框
			Newpassword;// 新密码框
	private SpriteBtn btnChangepwd;// 修改密码按钮
	public GaiMiView(LoginJpanel loginJpanel) {
		super(-1);
		this.setPreferredSize(new Dimension(362, 335));
		this.setLayout(null);
		this.setBackground(UIUtils.Color_BACK);

		labMsgTip = new JLabel();
		labMsgTip.setBounds(65, 40, 300, 30);
		labMsgTip.setFont(new Font("楷体", 1, 16));
		labMsgTip.setForeground(Color.red);
		this.add(labMsgTip);

		textAcc = new JTextField();
		textAcc.setBounds(105, 50, 194, 16);
		textAcc.setOpaque(false);
		textAcc.setBorder(BorderFactory.createEmptyBorder());
		textAcc.setForeground(Color.WHITE);
		textAcc.setFont(new Font("宋体", 0, 14));
		textAcc.setCaretColor(Color.WHITE);// 设置光标颜色为白色
		this.add(textAcc);

		Oldpassword = new JPasswordField();
		Oldpassword.setBounds(105, 89, 194, 16);
		Oldpassword.setForeground(Color.white);
		Oldpassword.setBackground(UIUtils.Color_BACK);
		Oldpassword.setCaretColor(Color.white);
		Oldpassword.setBorder(BorderFactory.createEmptyBorder());
		Oldpassword.setFont(new Font("微软雅黑", 1, 14));
		Oldpassword.setCaretColor(Color.WHITE);// 设置光标颜色为白色
		Oldpassword.setEchoChar('*');// 设置以‘ * ’来显示密码信息
		this.add(Oldpassword);

		Newpassword = new JPasswordField();
		Newpassword.setBounds(105, 127, 194, 16);
		Newpassword.setForeground(Color.white);
		Newpassword.setBackground(UIUtils.Color_BACK);
		Newpassword.setCaretColor(Color.white);
		Newpassword.setBorder(BorderFactory.createEmptyBorder());
		Newpassword.setFont(new Font("微软雅黑", 1, 14));
		Newpassword.setCaretColor(Color.WHITE);// 设置光标颜色为白色
		Newpassword.setEchoChar('*');// 设置以‘ * ’来显示密码信息
		this.add(Newpassword);
		btnChangepwd = new SpriteBtn("resource/NewRoleUi/changepwd", 125, 168, false);
		btnChangepwd.setBounds(125, 168, 100, 26);
		btnChangepwd.addMouseListener(new LoginMouslisten(12, btnChangepwd, loginJpanel));
		this.add(btnChangepwd);
	}

	public void zc() {
		String accText = textAcc.getText();
		if(StringUtils.isEmpty(accText)){
			labMsgTip.setText("账号不能为空！");
			return;
		}
		String oldpassword = Oldpassword.getText();
		if(StringUtils.isEmpty(oldpassword)){
			labMsgTip.setText("原始密码不能为空！");
			return;
		}
		String newpassword = Newpassword.getText();
		if(StringUtils.isEmpty(newpassword)){
			labMsgTip.setText("新密码不能为空！");
			return;
		}
		if (oldpassword.equals(newpassword)) {
			labMsgTip.setText("两次输入的密码不相等！");
			return;
		}
		if (oldpassword.length() <= 6 || oldpassword.length() > 12||newpassword.length() <= 6 || newpassword.length() > 12) {
			labMsgTip.setText("密码长度需要7-12位字符！");
			return;
		}
		labMsgTip.setText("");
		String serverMes = Agreement.getAgreement().gaimiAgreement(accText+"&"+oldpassword+"&"+newpassword);
		SendMessageUntil.toServer(serverMes);
        /***/
	}
	private ImageIcon icon=new ImageIcon("inkImg/background/密码修改.png");
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.drawImage(icon.getImage(), 0, 0, 300, 210, this);
		btnChangepwd.draw(g);
	}


	public ImageIcon getIcon() {
		return icon;
	}

	public void setIcon(ImageIcon icon) {
		this.icon = icon;
	}


}
