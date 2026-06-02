package org.come.control;

import java.math.BigDecimal;

import javax.swing.*;

import cn.hutool.json.JSONUtil;
import com.tool.role.RoleTX;
import org.apache.commons.lang.StringUtils;
import org.come.Frame.RaceChangeMainJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.ZhuJpanel;
import org.come.action.FromServerAction;
import org.come.bean.LoginResult;
import org.come.bean.RoleTransBean;
import org.come.kuaijiejian.HotKeyMouseListen;
import org.come.mouslisten.PetAddPointMouslisten;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.GsonUtil;

import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.role.RoleProperty;

public class RoleConversionControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
        // 依据协议头进行划分方法
		RoleTransBean roleTransBean=GsonUtil.getGsonUtil().getgson().fromJson(mes, RoleTransBean.class);
		LoginResult loginResult = roleTransBean.getLoginResult();
		ImageIcon icon = CutButtonImage.getImage("img/head/s" + loginResult.getSpecies_id() + ".png", -1, -1);
		ZhuJpanel.getLabroleimg().setIcon(icon);
		RoleData.getRoleData().setPrivateData(roleTransBean.getPrivateData());
		RoleProperty.Resetgrade(loginResult.getGrade(), loginResult.getRace_id());
		RoleProperty.Resetborn(null, roleTransBean.getPrivateData().getBorn());
		loginResult.setHp(new BigDecimal(RoleProperty.getHp(loginResult)));
		loginResult.setMp(new BigDecimal(RoleProperty.getMp(loginResult)));
		RoleData.getRoleData().setLoginResult(loginResult);
		ImageMixDeal.userimg.getRoleShow().init(loginResult);
		RoleTX.getRoleTX().initRole(loginResult.getSpecies_id());//修复转种族后没更新特效面板人物形象 313611232
		ImageMixDeal.userimg.changeskin(null);
		PetAddPointMouslisten.getplayerValue();
		GoodsListFromServerUntil.GoodExpansion(loginResult.getTurnAround());
        FormsManagement.HideForm(41);
        FormsManagement.HideForm(7);
		FormsManagement.HideForm(401);
	    RaceChangeMainJframe.getRaceChangeMainJframe().getRaceChangeMainJpanel().cleanView();
	    if (roleTransBean.getMounts()!=null) {
	    	ZhuJpanel.setListMount(roleTransBean.getMounts());
	    }   
	    if (roleTransBean.getFeixings()!=null) {
	    	ZhuJpanel.setListFeixing(roleTransBean.getFeixings());
	    }
		//快捷键
		ZhuJpanel zhuJpanel = ZhuFrame.getZhuJpanel();
		JLabel[] hotKeyGoodsListLabel = zhuJpanel.getHotKeyGoodsListLabel();
		for(int i=0;i<hotKeyGoodsListLabel.length;i++){
			String key = HotKeyMouseListen.keyMap.get(hotKeyGoodsListLabel[i].getName());
			if(StringUtils.isNotBlank(key)&&key.startsWith("s_")){
				HotKeyMouseListen.keyMap.remove(hotKeyGoodsListLabel[i].getName());
				zhuJpanel.getHotKeyGoodsListLabelNum()[i].setText("");
				zhuJpanel.getHotKeyGoodsListLabel()[i].setIcon(null);
				zhuJpanel.getHotKeyGoodsListLabelFID()[i].setIcon(null);
			}
		}
		HotKeyMouseListen.writeHotkey(ImageMixDeal.userimg.getRoleShow().getRole_id().toString(), JSONUtil.toJsonStr(HotKeyMouseListen.keyMap));
		zhuJpanel.hotKeyImg();
	}
}
