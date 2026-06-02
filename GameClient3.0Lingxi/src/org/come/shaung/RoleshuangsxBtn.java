package org.come.shaung;

import com.tool.btn.MoBanBtn;
import com.tool.role.RoleData;
import com.tool.role.RoleProperty;
import com.tool.tcpimg.UIUtils;
import org.come.Frame.ZhuFrame;
import org.come.bean.LoginResult;
import org.come.entity.Goodstable;
import org.come.mouslisten.PetAddPointMouslisten;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.AnalysisString;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserData;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;

public class RoleshuangsxBtn extends MoBanBtn {
    private Change_shuangJpanel change_shuangJpanel;
    private int caozuo;
    public RoleshuangsxBtn(String iconpath, int type, int caozuo, Change_shuangJpanel change_shuangJpanel) {
        super(iconpath, type);
        this.caozuo = caozuo;
        setFont(UIUtils.nameFont);
        setForeground(Color.orange);
        setVerticalTextPosition(0);
        setHorizontalTextPosition(0);
        this.change_shuangJpanel = change_shuangJpanel;
    }

    public RoleshuangsxBtn(String iconpath, int type, Color colors[], Font font, String text, int caozuo, Change_shuangJpanel change_shuangJpanel) {
        super(iconpath, type, colors);
        this.caozuo = caozuo;
        setText(text);
        setFont(font);
        setVerticalTextPosition(0);
        setHorizontalTextPosition(0);
        this.change_shuangJpanel = change_shuangJpanel;
    }

    public void chooseyes() { }

    public void chooseno() {  }

    public void nochoose(MouseEvent e) {
        if(caozuo == 1) {
            if(RoleData.getRoleData().getLoginResult().getGold().compareTo(new BigDecimal(200000000)) < 0) {
                ZhuFrame.getZhuJpanel().addPrompt("需要2E大话币才能切换属性");
                return;
            }
            UserData.uptael((new BigDecimal(200000000)).longValue());
            LoginResult loginResult = RoleData.getRoleData().getLoginResult();
            int lvl = AnalysisString.lvlint(loginResult.getGrade().intValue());
            loginResult.setBone(Integer.valueOf(lvl + Integer.valueOf(change_shuangJpanel.getLabrootbone().getText()).intValue()));
            loginResult.setSpir(Integer.valueOf(lvl + Integer.valueOf(change_shuangJpanel.getLabintelligence().getText()).intValue()));
            loginResult.setPower(Integer.valueOf(lvl + Integer.valueOf(change_shuangJpanel.getLabpower().getText()).intValue()));
            loginResult.setSpeed(Integer.valueOf(lvl + Integer.valueOf(change_shuangJpanel.getLabspeed().getText()).intValue()));
            if(loginResult.getTurnAround() >= 4)
                loginResult.setCalm(Integer.valueOf(lvl + Integer.valueOf(change_shuangJpanel.getLabability().getText()).intValue()));
            loginResult.setHp(new BigDecimal(RoleProperty.getHp(loginResult)));
            loginResult.setMp(new BigDecimal(RoleProperty.getMp(loginResult)));
//            PetAddPointMouslisten.getplayerValue();
            RoleProperty.getRoleProperty().equipWearOff();
            String mes = Agreement.getAgreement().rolechangeAgreement((new StringBuilder("D")).append(loginResult.getBone()).append("=").append(loginResult.getSpir()).append("=").append(loginResult.getPower()).append("=").append(loginResult.getSpeed()).append("=").append(loginResult.getCalm()).toString());
            SendMessageUntil.toServer(mes);
        } else if(caozuo == 2) {
            if(RoleData.getRoleData().getLoginResult().getGold().compareTo(new BigDecimal(200000000)) < 0) {
                ZhuFrame.getZhuJpanel().addPrompt("需要2E大话币才能切换属性");
                return;
            }
            UserData.uptael((new BigDecimal(200000000)).longValue());
            LoginResult loginResult = RoleData.getRoleData().getLoginResult();
            int lvl = AnalysisString.lvlint(loginResult.getGrade().intValue());
            loginResult.setBone(Integer.valueOf(lvl + Integer.valueOf(change_shuangJpanel.getLabrootbone1().getText()).intValue()));
            loginResult.setSpir(Integer.valueOf(lvl + Integer.valueOf(change_shuangJpanel.getLabintelligence1().getText()).intValue()));
            loginResult.setPower(Integer.valueOf(lvl + Integer.valueOf(change_shuangJpanel.getLabpower1().getText()).intValue()));
            loginResult.setSpeed(Integer.valueOf(lvl + Integer.valueOf(change_shuangJpanel.getLabspeed1().getText()).intValue()));
            if(loginResult.getTurnAround() >= 4)
                loginResult.setCalm(Integer.valueOf(lvl + Integer.valueOf(change_shuangJpanel.getLabability1().getText()).intValue()));
            loginResult.setHp(new BigDecimal(RoleProperty.getHp(loginResult)));
            loginResult.setMp(new BigDecimal(RoleProperty.getMp(loginResult)));
            RoleProperty.getRoleProperty().equipWearOff();
//            PetAddPointMouslisten.getplayerValue();
            String mes = Agreement.getAgreement().rolechangeAgreement((new StringBuilder("D")).append(loginResult.getBone()).append("=").append(loginResult.getSpir()).append("=").append(loginResult.getPower()).append("=").append(loginResult.getSpeed()).append("=").append(loginResult.getCalm()).toString());
            SendMessageUntil.toServer(mes);
        } else if(caozuo == 3){
            String g1 = change_shuangJpanel.getLabrootbone().getText();
            int f1 = Integer.parseInt(change_shuangJpanel.getLabintelligence().getText());
            int l1 = Integer.parseInt(change_shuangJpanel.getLabpower().getText());
            int m1 = Integer.parseInt(change_shuangJpanel.getLabspeed().getText());
            int d1 = Integer.parseInt(change_shuangJpanel.getLabability().getText());
            int g2 = Integer.parseInt(change_shuangJpanel.getLabrootbone1().getText());
            int f2 = Integer.parseInt(change_shuangJpanel.getLabintelligence1().getText());
            int l2 = Integer.parseInt(change_shuangJpanel.getLabpower1().getText());
            int m2 = Integer.parseInt(change_shuangJpanel.getLabspeed1().getText());
            int d2 = Integer.parseInt(change_shuangJpanel.getLabability1().getText());
            RoleData.getRoleData().getLoginResult().setShuangsx("S"+g1+"="+f1+"="+l1+"="+m1+"="+d1+"|"+g2+"="+f2+"="+l2+"="+m2+"="+d2);
            String mes = Agreement.getAgreement().rolechangeAgreement((new StringBuilder("S")).append(g1).append("=").append(f1).append("=").append(l1).append("=").append(m1).append("=").append(d1).append("|").append(g2).append("=").append(f2).append("=").append(l2).append("=").append(m2).append("=").append(d2).toString());
            SendMessageUntil.toServer(mes);
        } else if(caozuo == 4) {
            if(RoleData.getRoleData().getLoginResult().getGold().compareTo(new BigDecimal(500000000)) < 0) {
                ZhuFrame.getZhuJpanel().addPrompt("需要5E大话币才能重置");
                return;
            }
            Goodstable[] Goodstables = GoodsListFromServerUntil.getChoseGoodsList();
            for (int i = 0; i < Goodstables.length; i++) {
                if (Goodstables[i] != null) {
                    ZhuFrame.getZhuJpanel().addPrompt2("请脱下装备");
                    return;
                }
            }
            UserData.uptael((new BigDecimal(500000000)).longValue());
            change_shuangJpanel.getLabrootbone().setText("0");
            change_shuangJpanel.getLabintelligence().setText("0");
            change_shuangJpanel.getLabpower().setText("0");
            change_shuangJpanel.getLabspeed().setText("0");
            change_shuangJpanel.getLabability().setText("0");
            change_shuangJpanel.getLabrootbone1().setText("0");
            change_shuangJpanel.getLabintelligence1().setText("0");
            change_shuangJpanel.getLabpower1().setText("0");
            change_shuangJpanel.getLabspeed1().setText("0");
            change_shuangJpanel.getLabability1().setText("0");
            RoleData.getRoleData().getLoginResult().setShuangsx("S0=0=0=0=0|0=0=0=0=0");
            LoginResult loginResult = RoleData.getRoleData().getLoginResult();
            change_shuangJpanel.getLabpointnumber().setText(loginResult.getCanpoint1().toString());
            change_shuangJpanel.getLabpointnumber1().setText(loginResult.getCanpoint2().toString());
            String mes = Agreement.getAgreement().rolechangeAgreement("S0=0=0=0=0|0=0=0=0=0");
            SendMessageUntil.toServer(mes);

        }
    }
}
