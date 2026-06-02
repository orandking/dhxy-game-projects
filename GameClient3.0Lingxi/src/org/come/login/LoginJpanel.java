package org.come.login;

import java.awt.Dimension;
import java.awt.Graphics;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;

import org.come.bean.LoginResult;
import org.come.entity.RegionResult;
import org.come.entity.RoleTableList;
import org.come.entity.RoleTableNew;
import org.come.socket.Agreement;
import org.come.socket.DownLoadTxt;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.until.ControlNpcXmlUntil;
import org.come.until.GsonUtil;
import org.come.until.NewAESUtil;
import org.come.until.Util;

/**
 * 登录界面 选区界面 角色界面 种族界面 创建角色界面
 */
public class LoginJpanel extends JPanel {
    private LoginView loginView;// 登录界面
    private AreaView areaView;// 选区界面
    private RoleView roleView;// 角色界面
    private RaceView raceView;// 种族界面
    private CreateView createView;// 创建角色界面
    private int ViewId;// 当前所处界面

    private RoleTableList roleArr;
    private BigDecimal user_id;
    private String username;
    private String userpwd;
    private int Selected;// 选中的角色信息位置
    /** HGC-2020-03-02 */
    private String login_uid;// 登录成功后返回的userid
	private String ra_id;//区ID

    public LoginJpanel() {
        // 键盘监听
        this.setLayout(null);
        this.setPreferredSize(new Dimension(800, 600));
        /** HGC-2020-03-02 */
//        framechange(0, null);
        List<RegionResult> regionResultList = new ArrayList<>();
        //读取大区信息
        String mes = Util.readTxt("resource/other/server.txt");
        try {
//            mes = NewAESUtil.AESJDKDncode_utf8(mes).substring(13);
            mes="42.193.179.189=7100=8083=100=微变区|42.193.179.189=7101=8084=100=中变区|127.0.0.1=7100=8083=100=本地1区|127.0.0.1=7101=8084=100=本地2区";
//            mes="42.193.179.189=7100=8083=100=测试区";
//            mes="148.70.201.251=7100=8084=100=龙城西游";
//            mes="123.99.199.34=7100=8083=100=缘定三生";
//            mes="43.227.222.164=7612=8694=100=情义怀安";
//            mes="124.222.246.135=7100=8080=100=假人";
        } catch (Exception e) {
            e.printStackTrace();
        }
        String[] server=mes.split("\\|");
        for(int i =0;i<server.length;i++){
            RegionResult r = new RegionResult();
            r.setRA_ID(new BigDecimal(server[i].split("=")[3]));//区id
            r.setRA_NAME(server[i].split("=")[4]);//大区名字
            r.setRE_NAME("天界");
            r.setIp(server[i].split("=")[0]);//ip
            r.setPort(Integer.parseInt(server[i].split("=")[1]));//netty服务端口
            r.setDowPort(server[i].split("=")[2]);//tomcat端口
            regionResultList.add(r);
        }
        framechange(1, regionResultList);
        try {
            /** zrikka 2020 0414 **/
            // 连接账号服务器
//            SendMessageUntil.accServerKey = SendMessageUntil.loginIp + "|" + SendMessageUntil.loginPort;
//            SendMessageUntil.getClientUntil(SendMessageUntil.loginIp, SendMessageUntil.loginPort, "login");
            /**
             * 注释掉进游戏就连接服务 313611232
             * **/
//			SendMessageUntil.getClientUntil();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }

    /** 进入游戏 */
    public void intoGame() {
		if (roleArr == null) {
			return;
		}
		RoleTableNew tableNew = null;
		if (Selected >= roleArr.getRoleList().size()) {
			if (roleArr.getRoleList().size() != 0) {
				tableNew = roleArr.getRoleList().get(0);
			}
		} else {
			tableNew = roleArr.getRoleList().get(Selected);
		}
		if (tableNew == null) {
			return;
		}
		System.out.println("111");
		String sendmes = Agreement.getAgreement().enterGameAgreement(tableNew.getRole_id().toString());
		System.out.println("111"+sendmes);

		SendMessageUntil.toServer(sendmes);
		
	}

    /** 创建角色 */
    public void createRole() {

		if (roleArr.getRoleList().size() >= 5) {
			createView.setMsg("你角色已经有5个了");
			return;
		}
		String roleName = createView.getTextAccount().getText();
		if (!Util.special(roleName)) {
			createView.setMsg("角色名字不能包含特殊字符!!");
			return;
		} else if (!Util.isIllegal(roleName)) {
			createView.setMsg("名称中包含非法字符！！");
			return;
		} else if (roleName.equals("")) {
			createView.setMsg("你没有输入名称");
			return;
		}
		for (int i = 0; i < roleArr.getRoleList().size(); i++) {
			if (roleName.equals(roleArr.getRoleList().get(i).getRolename())) {
				createView.setMsg("你名称已重复");
				return;
			}
		}
		int size = 0;
		char[] nz = roleName.toCharArray();
		for (int i = 0; i < nz.length; i++) {
			String a = nz[i] + "";
			if (a.getBytes().length == 1) {
				size++;
			} else {
				size += 2;
			}
		}
		if (size > 14) {
			createView.setMsg("角色名字超长了!!！");
			return;
		}
		createView.setMsg(null);
		BigDecimal SpeciesId = getSpeciesId(createView.SelectedRole());
		// 实例化返回的信息// 进行查询
		ControlNpcXmlUntil.setSpeciesId(SpeciesId.toString());
		ControlNpcXmlUntil.GetXmlPath("roleState.xml");
		LoginResult loginResult = ControlNpcXmlUntil.getLoginResult();
		
		loginResult.setUser_id(new BigDecimal(login_uid));// 创建用户id
		// loginResult.setUserName(username);// 创建用户名
		// loginResult.setUserPwd(userpwd);// 创建密码
		loginResult.setSpecies_id(SpeciesId);// 设置选中的角色id
		loginResult.setRolename(roleName);
		// 设置角色称谓
		 loginResult.setTitle(GameClient.BT+"一员");
		// loginResult.setTitle(GameClient.potAndIpStrings[3]);
		// 设置创建的服务区
		loginResult.setServerMeString(ra_id);
		// 设置返回服务器的信息
		String serverMes = Agreement.getAgreement().createRoleAgreement(GsonUtil.getGsonUtil().getgson().toJson(loginResult));
		// 向服务器发送信息
		SendMessageUntil.toServer(serverMes);
	}

    /** 选中 */
    public void loginSelected(int i) {
        this.Selected = i;
        roleView.xz(roleArr.getRoleList().get(i), i);
    }

    /** 登录成功 */
    public void loginSuccess(RoleTableList roleArr) {
		this.roleArr = roleArr;
		if (this.roleArr.getRoleList().size() != 0) {
			this.user_id = this.roleArr.getRoleList().get(0).getUser_id();
			if (this.roleArr.getRoleList().get(0).getGrade() == null) {
				this.roleArr.getRoleList().remove(0);
			}
		}
		this.Selected = 0;
		framechange(2, null);
	}

    /** 种族选中 */
    public void raceSelected(int i) {
        quxiao(raceView.getLeis(), -1);
        if (createView == null) {
            createView = new CreateView(this, i);
        } else {
            createView.xzRace(i, this);
            createView.xzRole(0);
        }
		framechange(4, null);
    }

    /** 切换界面 -1回退 0登录 1选区 2角色 3种族 4创建角色 */
    public void framechange(int id, List<RegionResult> regionResultList) {
		if (id == -1) {
			if (ViewId == 2) {
				framechange(0, null);
			} else if (ViewId == 3) {
				framechange(2, null);
			} else if (ViewId == 4) {
				framechange(3, null);
			}
			return;
		}
		this.ViewId = id;
		if (ViewId == 0) {
			if (loginView == null) {
				loginView = new LoginView(this);
			} else {
				remove(loginView);
			}
			if (areaView != null) {
				remove(areaView);
			}
			if (roleView != null) {
				remove(roleView);
			}
			if (raceView != null) {
				remove(raceView);
			}
			if (createView != null) {
				remove(createView);
			}
			add(loginView);
		} else if (ViewId == 1) {
			if (areaView == null) {
				areaView = new AreaView(regionResultList, this);
			} else {
				remove(areaView);
			}
			if (loginView != null) {
				remove(loginView);
			}
			if (roleView != null) {
				remove(roleView);
			}
			if (raceView != null) {
				remove(raceView);
			}
			if (createView != null) {
				remove(createView);
			}
			add(areaView);
		} else if (ViewId == 2) {
			if (roleView == null) {
				roleView = new RoleView(this);
			} else {
				remove(roleView);
				roleView.sx(roleArr, this);
			}
			if (loginView != null) {
				remove(loginView);
			}
			if (areaView != null) {
				remove(areaView);
			}
			if (raceView != null) {
				remove(raceView);
			}
			if (createView != null) {
				remove(createView);
			}
			add(roleView);
		} else if (ViewId == 3) {
			if (raceView == null) {
				raceView = new RaceView(this);
			} else {
				remove(raceView);
			}
			if (loginView != null) {
				remove(loginView);
			}
			if (areaView != null) {
				remove(areaView);
			}
			if (roleView != null) {
				remove(roleView);
			}
			if (createView != null) {
				remove(createView);
			}
			add(raceView);
		} else if (ViewId == 4) {
			if (createView == null) {
				createView = new CreateView(this);
			} else {
				remove(createView);
			}
			if (loginView != null) {
				remove(loginView);
			}
			if (areaView != null) {
				remove(areaView);
			}
			if (roleView != null) {
				remove(roleView);
			}
			if (raceView != null) {
				remove(raceView);
			}
			add(createView);
		}
	}

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        try {
            if (ViewId == 0 && loginView.getRegisterView() != null && loginView.getRegisterView().isVisible()) {
                Thread.sleep(100);
            } else {
                Thread.sleep(20);
            }
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        repaint();
    }

    public LoginView getLoginView() {
        return loginView;
    }

    public void setLoginView(LoginView loginView) {
        this.loginView = loginView;
    }

    public AreaView getAreaView() {
        return areaView;
    }

    public void setAreaView(AreaView areaView) {
        this.areaView = areaView;
    }

    public RoleView getRoleView() {
        return roleView;
    }

    public void setRoleView(RoleView roleView) {
        this.roleView = roleView;
    }

    public RaceView getRaceView() {
        return raceView;
    }

    public void setRaceView(RaceView raceView) {
        this.raceView = raceView;
    }

    public CreateView getCreateView() {
        return createView;
    }

    public void setCreateView(CreateView createView) {
        this.createView = createView;
    }

    public RoleTableList getRoleArr() {
        return roleArr;
    }

    public void setRoleArr(RoleTableList roleArr) {
        this.roleArr = roleArr;
    }

    public String getLogin_uid() {
		return login_uid;
	}

	public void setLogin_uid(String login_uid) {
		this.login_uid = login_uid;
	}

	public String getRa_id() {
		return ra_id;
	}

	public void setRa_id(String ra_id) {
		this.ra_id = ra_id;
	}

	public String getUserpwd() {
		return userpwd;
	}

	public void setUserpwd(String userpwd) {
		this.userpwd = userpwd;
	}

	/** 将指定按钮为选中 取消其他按钮的点击效果 */
    public static void quxiao(SpriteBtn[] btns, int zhi) {
        if (btns != null) {
            for (int i = 0; i < btns.length; i++) {
                if (btns[i] != null) {
                    if (i == zhi) {
                        btns[i].btn(2);
                    } else {
                        btns[i].btn(0);
                    }
                }
            }
        }
    }

    /** 获取族按钮的路径 */
    public static String leipath(int i) {
        if (i == 0) {
            return "人";
        } else if (i == 1) {
            return "魔";
        } else if (i == 2) {
            return "仙";
        } else if (i == 3) {
            return "鬼";
        } else {
            return "龙";
        }
    }

    /** 根据名称获取种族id */
    public static BigDecimal getSpeciesId(String name) {
        if (name.equals("逍遥生")) {
            return new BigDecimal(20001);
        } else if (name.equals("剑侠客")) {
            return new BigDecimal(20002);
        } else if (name.equals("猛壮士")) {
            return new BigDecimal(20003);
        } else if (name.equals("飞燕女")) {
            return new BigDecimal(20004);
        } else if (name.equals("英女侠")) {
            return new BigDecimal(20005);
        } else if (name.equals("俏千金")) {
            return new BigDecimal(20006);
        } else if (name.equals("飞剑侠")) {
            return new BigDecimal(20007);
        } else if (name.equals("燕山雪")) {
            return new BigDecimal(20008);
        } else if (name.equals("纯阳子")) {
            return new BigDecimal(20009);
        } else if (name.equals("红拂女")) {
            return new BigDecimal(20010);
        }

        else if (name.equals("虎头怪")) {
            return new BigDecimal(21001);
        } else if (name.equals("夺命妖")) {
            return new BigDecimal(21002);
        } else if (name.equals("巨魔王")) {
            return new BigDecimal(21003);
        } else if (name.equals("小蛮妖")) {
            return new BigDecimal(21004);
        } else if (name.equals("骨精灵")) {
            return new BigDecimal(21005);
        } else if (name.equals("狐美人")) {
            return new BigDecimal(21006);
        } else if (name.equals("逆天魔")) {
            return new BigDecimal(21007);
        } else if (name.equals("媚灵狐")) {
            return new BigDecimal(21008);
        } else if (name.equals("混天魔")) {
            return new BigDecimal(21009);
        } else if (name.equals("九尾狐")) {
            return new BigDecimal(21010);
        }

        else if (name.equals("神天兵")) {
            return new BigDecimal(22001);
        } else if (name.equals("智圣仙")) {
            return new BigDecimal(22002);
        } else if (name.equals("龙战将")) {
            return new BigDecimal(22003);
        } else if (name.equals("精灵仙")) {
            return new BigDecimal(22004);
        } else if (name.equals("舞天姬")) {
            return new BigDecimal(22005);
        } else if (name.equals("玄剑娥")) {
            return new BigDecimal(22006);
        } else if (name.equals("武尊神")) {
            return new BigDecimal(22007);
        } else if (name.equals("玄天姬")) {
            return new BigDecimal(22008);
        } else if (name.equals("紫薇神")) {
            return new BigDecimal(22009);
        } else if (name.equals("霓裳仙")) {
            return new BigDecimal(22010);
        }

        else if (name.equals("祭剑魂")) {
            return new BigDecimal(23001);
        } else if (name.equals("猎魂引")) {
            return new BigDecimal(23002);
        } else if (name.equals("无崖子")) {
            return new BigDecimal(23003);
        } else if (name.equals("墨衣行")) {
            return new BigDecimal(23004);
        } else if (name.equals("夜溪灵")) {
            return new BigDecimal(23005);
        } else if (name.equals("幽梦影")) {
            return new BigDecimal(23006);
        }

        else if (name.equals("沧浪君")) {
            return new BigDecimal(24001);
        } else if (name.equals("龙渊客")) {
            return new BigDecimal(24002);
        } else if (name.equals("忘忧子")) {
            return new BigDecimal(24003);
        } else if (name.equals("骊珠儿")) {
            return new BigDecimal(24004);
        } else if (name.equals("木兰行")) {
            return new BigDecimal(24005);
        } else if (name.equals("莫解语")) {
            return new BigDecimal(24006);
        }
        return new BigDecimal(20001);
    }

    //删除角色 313611232
    public void deleteRole() {
        RoleTableNew tableNew = null;
        if (Selected >= roleArr.getRoleList().size()) {
            if (roleArr.getRoleList().size() != 0) {
                tableNew = roleArr.getRoleList().get(0);
            }
        } else {
            tableNew = roleArr.getRoleList().get(Selected);
        }
        if (tableNew == null) {
            return;
        }
        String sendmes = Agreement.getAgreement().deleteRoleAgreement(tableNew.getRole_id().toString());
        SendMessageUntil.toServer(sendmes);
    }
}
