package org.come.login;

import come.tool.JDialog.TiShiUtil;
import org.come.Frame.ExitGameTipJframe;
import org.come.Frame.OptionsJframe;
import org.come.action.FromServerAction;
import org.come.bean.LoginResult;
import org.come.entity.AreaQuery;
import org.come.entity.ChooseArea;
import org.come.entity.RoleTableList;
import org.come.entity.RoleTableNew;
import org.come.socket.Agreement;
import org.come.socket.AgreementUtil;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.until.GsonUtil;

import com.main.Main;

import io.netty.util.internal.StringUtil;
import org.come.until.Util;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class LoginControl implements FromServerAction {
    @Override
    public void controlMessFromServer(String mes, String type) {
        // TODO Auto-generated method stub
        if (AgreementUtil.rigistersuccess.equals(type)) {// 注册成功
            RegisterSuccess();
        } else if (AgreementUtil.rigistererror.equals(type)) {// 注册失败
            RegisterError(mes);
        } else if (AgreementUtil.loginsuccess.equals(type)) {// 登录成功
            loginSuccess(mes);
        } else if (AgreementUtil.loginerror.equals(type)) {// 登录失败
            loginError(mes);
        } else if (AgreementUtil.createsuccess.equals(type)) {// 创建角色成功
            createRoleSuccess(mes);
        } else if (AgreementUtil.createerror.equals(type)) {// 创建角色失败
            createRoleError(mes);
        }else if ("deleteRole".equals(type)) {// 删除角色
            deleteRoleSuccess(mes);
        }else if ("gaimi".equals(type)) {// 修改密码 改密
            if("0".equals(mes)){
                Main.frame.getLoginJpanel().getLoginView().setMsg("修改密码成功");
                GaiMiView gaiMiView = LoginFrame.getLoginJpanel().getLoginView().getGaiMiView();
                gaiMiView.setVisible(!gaiMiView.isVisible());
            }else{
                Main.frame.getLoginJpanel().getLoginView().setMsg("原始密码错误!");
                GaiMiView gaiMiView = LoginFrame.getLoginJpanel().getLoginView().getGaiMiView();
                gaiMiView.setVisible(!gaiMiView.isVisible());
            }

        }
    }

    private void deleteRoleSuccess(String mse) {
        OptionsJframe.getOptionsJframe().getOptionsJpanel().
        showBox(TiShiUtil.ShanchuRole, mse,"#W此功能为#R角色删除#W，会将#Y当前操作的角色彻底删除!，你确定要这么操作吗? #R（注意，角色删除后无法找回！）");

//        Main.frame.getLoginJpanel().getRoleView().setMsg("删除角色成功!");
//        List<RoleTableNew> roleTableList = Main.frame.getLoginJpanel().getRoleArr().getRoleList();
//        Iterator<RoleTableNew> iterator = roleTableList.iterator();
//        while (iterator.hasNext()){
//            RoleTableNew next = iterator.next();
//            if(next.getRole_id().compareTo(new BigDecimal(mse))==0){
//                iterator.remove();
//            }
//        }
//        Main.frame.getLoginJpanel().getRoleView().sx(Main.frame.getLoginJpanel().getRoleArr(),Main.frame.getLoginJpanel());
//        if(roleTableList.size()>0){
//            Main.frame.getLoginJpanel().getRoleView().xz(Main.frame.getLoginJpanel().getRoleArr().getRoleList().get(0),0);
//        }else{
//            Main.frame.getLoginJpanel().getRoleView().setPart(null);
//        }
    }

    /** 用户注册成功 */
    public void RegisterSuccess() {
    	Main.frame.getLoginJpanel().getLoginView().getRegisterView().setVisible(false);
		Main.frame.getLoginJpanel().getLoginView().setMsg("注册成功");
    }

    /** 用户注册失败 */
    public void RegisterError(String mes) {
        Main.frame.getLoginJpanel().getLoginView().getRegisterView().getLabMsgTip().setText(mes);
    }

    /** 用户登陆成功 */
    public void loginSuccess(String info) {
        /** zrikka 2020 0415 */
//        RoleTableList roleTableList = GsonUtil.getGsonUtil().getgson().fromJson(info, RoleTableList.class);
//        GameClient.atid = roleTableList.getAtid();
//        GameClient.userid = roleTableList.getUserid();
//        GameClient.username = roleTableList.getUsername();
//        GameClient.userpasw = roleTableList.getPasw();
//        
//        Main.frame.getLoginJpanel().setLogin_uid(GameClient.userid);
//        Main.frame.getLoginJpanel().loginSuccess(roleTableList);
        /** zrikka 2020 0415 */
        
		String[] mesArr = info.split("\\|");
		String atid = mesArr[1];
		String mes = mesArr[0];
		GameClient.atid = atid;
		// System.out.println("登录成功返回代理id: " + atid);
		/** HGC-2019-12-31 */
        Main.frame.getLoginJpanel().setLogin_uid(mes);
		//取消登录获取大区信息
//		AreaQuery areaQuery = new AreaQuery();
//		areaQuery.setRe_id("");
//		areaQuery.setReName("");
//		areaQuery.setUserId(mes);
//		String sendmes = Agreement.getAgreement().getareaAgreement(GsonUtil.getGsonUtil().getgson().toJson(areaQuery));
//		SendMessageUntil.toServer(sendmes);
        //原登录后返回区服信息改成登录后直接请求获取角色信息 313611232
        ChooseArea chooseArea = new ChooseArea();
        chooseArea.setQid(GameClient.tempreId.toString());
        chooseArea.setUid(Main.frame.getLoginJpanel().getLogin_uid());
        Main.frame.getLoginJpanel().setRa_id(GameClient.tempreId.toString());
        String sendmes = Agreement.getAgreement().uidAndQidForRoleAgreement(GsonUtil.getGsonUtil().getgson().toJson(chooseArea));
        SendMessageUntil.toServer(sendmes);
	}

    /** 用户登陆失败 */
    public void loginError(String mes) {
    	if(StringUtil.isNullOrEmpty(mes)) {
    		Main.frame.getLoginJpanel().getLoginView().setMsg("登录失败，请检查你的用户名密码是否正确");
    	} else {
    		Main.frame.getLoginJpanel().getLoginView().setMsg(mes);
    	}
    }

    /** 创建角色成功 */
    public void createRoleSuccess(String mes) {
		Main.frame.getLoginJpanel().getCreateView().setMsg("创建成功，正在进入游戏");
		LoginResult loginResult = GsonUtil.getGsonUtil().getgson().fromJson(mes, LoginResult.class);
		String sendmes = Agreement.getAgreement().enterGameAgreement(loginResult.getRole_id().toString());
		SendMessageUntil.toServer(sendmes);

        new Timer().schedule(new TimerTask() {
					@Override
					public void run() {
                        //上线新手任务
                        SendMessageUntil.toServer(Agreement.getAgreement().TaskNAgreement("L2300"));
					}
				}, 2000L);
	}

    /** 创建角色失败 */
    public void createRoleError(String mes) {
        Main.frame.getLoginJpanel().getCreateView().setMsg(mes);
    }
}
