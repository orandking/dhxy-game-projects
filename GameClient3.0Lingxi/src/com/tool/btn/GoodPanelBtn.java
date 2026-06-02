package com.tool.btn;

import java.awt.event.MouseEvent;

import javax.swing.SwingConstants;

import org.come.Frame.OptionsJframe;
import org.come.Jpanel.FrameMessageChangeJpanel;
import org.come.bean.LoginResult;
import org.come.until.FormsManagement;
import org.come.until.Util;

import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;

import come.tool.JDialog.TiShiUtil;

/**
 * 物品栏界面按钮
 * 
 * @author Administrator
 * 
 */
public class GoodPanelBtn extends MoBanBtn {
    public GoodPanelBtn(String iconpath, int type, String text) {
        // TODO Auto-generated constructor stub
        super(iconpath, type, UIUtils.COLOR_BTNPUTONG);
        this.setText(text);
        setFont(UIUtils.TEXT_HY17);
        setVerticalTextPosition(SwingConstants.CENTER);
        setHorizontalTextPosition(SwingConstants.CENTER);
    }

    @Override
    public void chooseyes() {
        // TODO Auto-generated method stub

    }

    @Override
    public void chooseno() {
        // TODO Auto-generated method stub

    }

    @Override
    public void nochoose(MouseEvent e) {
        // TODO Auto-generated method stub
        if (this.getText().equals("设置密码")) {
            FormsManagement.showForm(32);
        }if (this.getText().equals("回收")) {
            OptionsJframe.getOptionsJframe().getOptionsJpanel().
            showBox(TiShiUtil.HuiShouAllGood, null,"#W此功能为#R一键回收#W，会将#Y背包#W中的非加锁且可回收的物品全部回收成绑玉，你确定要这么操作吗? #R（注意，物品回收后无法找回！）");
        } else if (this.getText().equals("修改密码")) {
            FormsManagement.showForm(21);
        } else if (this.getText().equals("加锁") || this.getText().equals("解锁")) {
            if (Util.canBuyOrno) {
                Util.canBuyOrno = false;
                ImageMixDeal.userimg.Dialogue("背包已加锁！");
                FrameMessageChangeJpanel.addtext(5, "背包已加锁！", null, null);
                this.setText("解锁");
            } else if (RoleData.getRoleData().getLoginResult().getPassword() == null) {
                FormsManagement.showForm(32);
            } else {
                FormsManagement.showForm(33);
            }
        } else if (this.getText().equals("星录")) {
            FormsManagement.showForm(95);
        } else if (this.getText().equals("星盘")) { //星盘313611232
            LoginResult login=RoleData.getRoleData().getLoginResult();
//                if(login.getTurnAround() <3){
//                    ZhuFrame.getZhuJpanel().addPrompt2("三转以上才能修炼星盘");
//                    return;
//                }
            FormsManagement.showForm(122);
        }  else if(this.getText().equals("一键清包")){//全部丢弃
			OptionsJframe.getOptionsJframe().getOptionsJpanel().
			showBox(TiShiUtil.ClearAllGood, null,"#W此功能为#R一键清包#W，确定要将全部物品丢弃吗?               #R（注意，物品丢弃后无法找回！）");
		} else if (this.getText().equals("退出游戏")) {
			System.exit(0);
		}
    }

}
