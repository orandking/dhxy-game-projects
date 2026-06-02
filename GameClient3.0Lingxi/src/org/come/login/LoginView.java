package org.come.login;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.*;

import com.tool.image.ImageMixDeal;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;
import org.come.bean.LoginUserBean;
import org.come.entity.ChooseArea;
import org.come.socket.Agreement;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.until.GsonUtil;
import org.come.until.UserData;
import org.come.until.Util;
import org.come.view.View;

import com.main.Main;

public class LoginView extends View {

	private SpriteBtn  btnLogopic,// Logo图片
			//btnLoginInfo,// 账号密码输入框
			btnLogin,// 登录按钮
			btnRegister,// 注册按钮
			btnRemId,// 记住账号
			btnPwdPro,// 密码保护
//			btnDropdown,// 下拉按钮
			btnChangePwd,// 改密按钮
					xxbtn1,xxbtn2,btnLoginInfo
					,minkey,ptdl,xieyi,
	xxbtn;
	private ImageIcon background;
	
	private SpriteBtn btngouzi1,// 勾选一
			btngouzi2;// 勾选二
	private JTextField userAccount;// 账号输入框
	private JPasswordField textPasswordField;// 密码输入框
	private int jiaodian;
	// 内部窗口
	private KeyView keyView;// 小键盘窗口
	private RegisterView registerView;// 注册窗口
	private GaiMiView gaiMiView;// 改密窗口
	private IphoneView iphoneView;// 手机验证码窗口
	private DownView downView;// 下拉框窗口
	private String msg;

	public static Sprite back1= SpriteFactory.VloadSprite("resource/NewUi/back1.tcp", null);;//背景图1
	public static Sprite back2=SpriteFactory.VloadSprite("resource/NewUi/back2.tcp", null);;//背景图2
	public static Sprite wk= SpriteFactory.VloadSprite("resource/NewUi/wk.tcp", null);;//悟空
	public static Sprite chuan=SpriteFactory.VloadSprite("resource/NewUi/chuan.tcp", null);;//船
	public static Sprite guang=SpriteFactory.VloadSprite("resource/NewUi/guang.tcp", null);;//光晕
	public static Sprite shangk=SpriteFactory.VloadSprite("resource/NewUi/上边框1.tcp", null);;//上边框
	public static Sprite xiak=SpriteFactory.VloadSprite("resource/NewUi/下边框.tcp", null);;//下边框
	public LoginView(LoginJpanel loginJpanel) {
		// TODO Auto-generated constructor stub
		this.setBounds(0, 0, 800, 600);

		background = new ImageIcon("resource/NewUi/11.png");
		xxbtn = new SpriteBtn("resource/NewUi/烟花", 80, 80, false);
		this.add(xxbtn);
		xxbtn1 = new SpriteBtn("resource/NewUi/烟花", 240, 50, false);
		this.add(xxbtn1);
		xxbtn2 = new SpriteBtn("resource/NewUi/烟花", 500, 160, false);
		this.add(xxbtn2);


		// Logo图片
		btnLogopic = new SpriteBtn("resource/NewUi/dahua2.tcp", 290, 60, false);
		btnLogopic.setBounds(290, 60, 800, 600);
		this.add(btnLogopic);
		// 记住账号
		btnRemId = new SpriteBtn("resource/NewUi/新多选框.tcp", 253, 297, true);
		btnRemId.setBounds(253, 297, 80, 20);
		btnRemId.addMouseListener(new LoginMouslisten(0, btnRemId, loginJpanel));
		btnRemId.btn(2);
		this.add(btnRemId);
		//协议
		xieyi = new SpriteBtn("resource/NewUi/协议框.tcp", 253, 318, true);
		xieyi.setBounds(253, 318, 80, 20);
		xieyi.addMouseListener(new LoginMouslisten(14, xieyi, loginJpanel));
		xieyi.btn(2);
		this.add(xieyi);
		// 密码保护
		btnPwdPro = new SpriteBtn("resource/NewUi/新多选框.tcp", 347, 297, true);
		btnPwdPro.setBounds(347, 297, 80, 20);
		btnPwdPro.addMouseListener(new LoginMouslisten(1, btnPwdPro, loginJpanel));
		this.add(btnPwdPro);
		// 注册
		btnRegister = new SpriteBtn("resource/NewRoleUi/注册按钮", 551, 236, false);
		btnRegister.setBounds(546, 236, 26, 14);
		btnRegister.addMouseListener(new LoginMouslisten(2, btnRegister, loginJpanel));
		this.add(btnRegister);
		// 改密
		btnChangePwd = new SpriteBtn("resource/NewRoleUi/changepwd", 551, 268, false);
		btnChangePwd.setBounds(546, 268, 31, 19);
		btnChangePwd.addMouseListener(new LoginMouslisten(3, btnChangePwd, loginJpanel));
		this.add(btnChangePwd);
		// 下拉按钮
//		btnDropdown = new SpriteBtn("resource/NewUi/下拉按钮", 523, 236, false);
//		btnDropdown.setBounds(523, 236, 31, 19);
//		btnDropdown.addMouseListener(new LoginMouslisten(4, btnDropdown, loginJpanel));
//		this.add(btnDropdown);
		// 账号密码输入框
//		btnLoginInfo = new SpriteBtn("resource/NewUi/输入框_账号密码2", 133, 255, false);
//		btnLoginInfo.setBounds(110, 250, 580, 130);
		btnLoginInfo = new SpriteBtn("resource/NewUi/pwd.tcp", 180, 200, false);
		btnLoginInfo.setBounds(180, 200, 354, 57);
		this.add(btnLoginInfo);
		// 登录按钮
//		btnLogin = new SpriteBtn("resource/NewUi/按钮_登陆2", 305, 415, false);
		btnLogin = new SpriteBtn("resource/NewUi/denglu1.tcp", 345, 350, false);
		btnLogin.setBounds(345, 350, 117, 35);
		btnLogin.addMouseListener(new LoginMouslisten(5, btnLogin, loginJpanel));
		this.add(btnLogin);
		//普通登录
		ptdl = new SpriteBtn("resource/NewUi/ptdl.tcp", 230, 192, true);
		ptdl.setBounds(230, 192, 117, 35);
		ptdl.addMouseListener(new LoginMouslisten(13, ptdl, loginJpanel));
		ptdl.btn(2);
		this.add(ptdl);
		//小键盘
		minkey = new SpriteBtn("resource/NewUi/minkey.tcp", 590, 268, true);
		minkey.setBounds(590, 268, 31, 19);
		minkey.addMouseListener(new LoginMouslisten(1, minkey, loginJpanel));
		this.add(minkey);
		userAccount = new JTextField();
		userAccount.setBounds(303, 233, 240, 23);
		userAccount.setOpaque(false);
		userAccount.setBorder(BorderFactory.createEmptyBorder());
		userAccount.setForeground(Color.WHITE);
		userAccount.setFont(new Font("楷体", 0, 16));
		userAccount.setCaretColor(Color.WHITE);// 设置光标颜色为白色
		userAccount.addFocusListener(new FocusListener() {
			@Override
			public void focusLost(FocusEvent e) {
			}

			@Override
			public void focusGained(FocusEvent e) {
				// TODO Auto-generated method stub
				jiaodian = 1;
			}
		});
		userAccount.addKeyListener(new KeyListener() {
			@Override//
			public void keyTyped(KeyEvent e) {
			}

			@Override
			public void keyPressed(KeyEvent e) {
			}

			@Override
			public void keyReleased(KeyEvent e) {
				if(e.getKeyCode()==KeyEvent.VK_BACK_SPACE){
					if (downView == null) {
						downView = new DownView(loginJpanel);
						downView.setBounds(298, 260, 340, 122);
						loginJpanel.getLoginView().setDownView(downView);
						loginJpanel.getLoginView().add(downView, 0);
					} else {
						downView.setVisible(!downView.isVisible());
					}
				}
			}
		});
		this.add(userAccount);
		textPasswordField = new JPasswordField();
		textPasswordField.setBounds(303, 265, 240, 23);
		textPasswordField.setOpaque(false);
		textPasswordField.setBorder(BorderFactory.createEmptyBorder());
		textPasswordField.setForeground(Color.WHITE);
		textPasswordField.setFont(new Font("楷体", 0, 16));
		textPasswordField.setEchoChar('*');// 设置以‘ * ’来显示密码信息
		textPasswordField.setCaretColor(Color.WHITE);// 设置光标颜色为白色
		textPasswordField.addFocusListener(new FocusListener() {
			@Override
			public void focusLost(FocusEvent e) {
			}

			@Override
			public void focusGained(FocusEvent e) {
				// TODO Auto-generated method stub
				jiaodian = 2;
			}
		});
		this.add(textPasswordField);
		cshtext();
	}

	/** 根据本地记录初始化密码输入框 */
	public void cshtext() {
		String v = Util.readUserPwd();
		String[] vs = v.split("\\|");
		String[] vs1 = vs[0].split("=");
		if (vs1.length == 2) {
			userAccount.setText(vs1[0]);
			textPasswordField.setText(vs1[1]);
		}
	}

	/** 根据帐号初始化密码输入框 */
	public void cshtext(String text) {
		String[] vs = text.split("=");
		userAccount.setText(vs[0]);
		textPasswordField.setText(vs[1]);
		downView.setVisible(false);
	}

	/** 将输入的字符输入到指定的输入框内 */
	public void addtext(String sr) {
		if (jiaodian == 1) {
			userAccount.setText(userAccount.getText() + sr);
		} else if (jiaodian == 2) {
			textPasswordField.setText(textPasswordField.getText() + sr);
		}
	}

	/** 将帐号密码记录下来 user=pwd */
	public void jilu(String userandpwd) {
		if (btngouzi1 != null) {
			String v = Util.readUserPwd();
			String[] vs = v.split("\\|");
			if (vs.length >= 6) {
				v = UserData.Splice(v, vs[0], 4);
			}
			Util.writeUserPwd(UserData.Splice(UserData.Splice(v, userandpwd, 4), userandpwd, 0));
		}
	}

	/** 登录 */
	public void login() {
		msg = null;
		LoginUserBean loginUserBean = new LoginUserBean();
		loginUserBean.setUsername(userAccount.getText());// 设置用户名
		String pwd = new String(textPasswordField.getText());
		loginUserBean.setPassword(pwd);// 设置密码
		if (loginUserBean.getUsername().equals("")) {
			JOptionPane.showMessageDialog(null, "请先注册激活", "提示！", JOptionPane.ERROR_MESSAGE);
			return;
		} else if (loginUserBean.getPassword().equals("")) {
			return;
		}
		Main.frame.getLoginJpanel().setUserpwd(pwd);
		GameClient.userpasw=pwd;
		jilu(userAccount.getText() + "=" + textPasswordField.getText());
//		if (GameClient.potAndIpStrings.length > 6) {
//			loginUserBean.setServerMeString(GameClient.potAndIpStrings[6]);
//		}
		// 向服务器发送信息
		/** zrikka 2020 0414 */
        // 向服务器发送信息
//        String mesage = Agreement.getAgreement().Account_LoginAgreement(GsonUtil.getGsonUtil().getgson().toJson(loginUserBean));
//        SendMessageUntil.loginToServer(mesage);

		String mesage = Agreement.getAgreement().LoginAgreement(GsonUtil.getGsonUtil().getgson().toJson(loginUserBean));
		SendMessageUntil.toServer(mesage);
        /***/
	}
	long time=1;
	int i =0;
	int j =-800;
	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);

//		time+=20;
		back1.updateToTime(time, 0);
		back1.draw(g, i++, 0);
		if(i==800){
			i=-800;
		}
		back2.updateToTime(time, 0);
		back2.draw(g, j++, 0);
		if(j==800){
			j=-800;
		}

		chuan.updateToTime(time, 0);
		chuan.draw(g, 465, 522);
		wk.updateToTime(time, 0);
		wk.draw(g, 135, 150);
		guang.updateToTime(time, 0);
		guang.draw(g, 555, 85);
		shangk.updateToTime(time, 0);
		shangk.draw(g, 0, 0);
		xiak.updateToTime(time, 0);
		xiak.draw(g, 0, 540);
//		ptdl.updateToTime(-1, 0);
//		ptdl.draw(g, 230, 192);
		// 登陆
//		g.drawImage(background.getImage(), 0, 0, 800, 600, null);
//烟花
//		xxbtn.draw(g);
//		time+=20;
//		xxbtn.getSprite().updateToTime(time, 3);
//老账号密码框
		btnLogopic.draw(g);
		btnLoginInfo.draw(g);
		btnRegister.draw(g);
		btnChangePwd.draw(g);
		btnLogin.draw(g);
		btnRemId.draw(g);
		btnPwdPro.draw(g);
//		btnDropdown.draw(g);
		ptdl.draw(g);
		minkey.draw(g);
		xieyi.draw(g);
		if (btngouzi1 != null) {
//			btngouzi1.draw(g);
		}
		if (btngouzi2 != null) {
//			btngouzi2.draw(g);
		}
		if (msg != null) {
			// g.setFont(UIUtils.TEXT_FONT2);
			g.setColor(Color.red);
			g.drawString(msg, 250, 220);
		}
//		g.setFont(new Font("楷体", Font.BOLD, 24));
//		g.setColor(Color.white);
//		g.drawString("登录", 380, 380);

		g.setFont(UIUtils.TEXT_HYK14);
		g.setColor(Color.black);
		g.drawString("记住账号", 275, 307);
		g.setFont(UIUtils.TEXT_HYK14);
		g.setColor(Color.black);
		g.drawString("密码保护", 369, 307);
		g.setFont(UIUtils.TEXT_HYK14);
		g.setColor(Color.black);
		g.drawString("账号被盗找回", 485, 307);
		g.setFont(UIUtils.TEXT_HYK14);
		g.setColor(Color.black);
		g.drawString("我已详细阅读并同意", 275, 330);
		g.setColor(new Color(41, 191, 107));
		g.setFont(UIUtils.TEXT_HYK14_line);
		g.drawString("用户协议与隐私政策", 415, 330);
	}

	public SpriteBtn getBtngouzi1() {
		return btngouzi1;
	}

	public void setBtngouzi1(SpriteBtn btngouzi1) {
		this.btngouzi1 = btngouzi1;
	}

	public SpriteBtn getBtngouzi2() {
		return btngouzi2;
	}

	public void setBtngouzi2(SpriteBtn btngouzi2) {
		this.btngouzi2 = btngouzi2;
	}

	public KeyView getKeyView() {
		return keyView;
	}

	public void setKeyView(KeyView keyView) {
		this.keyView = keyView;
	}

	public RegisterView getRegisterView() {
		return registerView;
	}

	public void setRegisterView(RegisterView registerView) {
		this.registerView = registerView;
	}
//改密
	public GaiMiView getGaiMiView() {
		return gaiMiView;
	}

	public void setGaiMiView(GaiMiView gaiMiView) {
		this.gaiMiView = gaiMiView;
	}

	public DownView getDownView() {
		return downView;
	}

	public void setDownView(DownView downView) {
		this.downView = downView;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public IphoneView getIphoneView() {
		return iphoneView;
	}

	public void setIphoneView(IphoneView iphoneView) {
		this.iphoneView = iphoneView;
	}

}
