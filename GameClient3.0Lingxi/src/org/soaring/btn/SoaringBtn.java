package org.soaring.btn;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;

import javax.swing.SwingConstants;

import org.come.Frame.ZhuFrame;
import org.come.bean.LoginResult;
import org.come.mouslisten.PetAddPointMouslisten;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.AnalysisString;
import org.come.until.ExpIncreaseUntil;
import org.soaring.panel.SoaringPanel;

import com.tool.btn.MoBanBtn;
import com.tool.role.RoleData;
import com.tool.role.RoleProperty;
import com.tool.tcpimg.UIUtils;

public class SoaringBtn extends MoBanBtn {

    // 1转换 2升级 3兑换
    private int leixing;
    private SoaringPanel soaringPanel;

    // public SoaringBtn(String iconpath, int type, int leixing, SoaringPanel
    // soaringPanel) {
    // super(iconpath, type);
    // // TODO Auto-generated constructor stub
    // // TODO Auto-generated constructor stub
    // this.leixing = leixing;
    // this.soaringPanel = soaringPanel;
    // }
    public SoaringBtn(String iconpath, int type, Color[] colors, String text, int leixing, SoaringPanel soaringPanel) {
        super(iconpath, type, colors);
        setText(text);
        setFont(UIUtils.TEXT_HY16);
        setVerticalTextPosition(SwingConstants.CENTER);
        setHorizontalTextPosition(SwingConstants.CENTER);
        this.leixing = leixing;
        this.soaringPanel = soaringPanel;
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
        LoginResult loginResult = RoleData.getRoleData().getLoginResult();
        if (loginResult.getTurnAround() <= 3) {
            return;
        }
        if (leixing == 1) {
            zhuanhuan();
        } else if (leixing == 2) {
            upLvl();
        } else if (leixing == 3) {
            duihuan();
        }
    }

    /** 转换 */
    public void zhuanhuan() {
        LoginResult loginResult = RoleData.getRoleData().getLoginResult();
        long exp = loginResult.getExperience().longValue();
        if (exp < 1000000000) {
            ZhuFrame.getZhuJpanel().addPrompt2("当前经验不足10E");
            return;
        }
        int up = AnalysisString.xwUP(AnalysisString.lvlint(loginResult.getGrade()));
        if (loginResult.getXiuwei() >= up) {
            ZhuFrame.getZhuJpanel().addPrompt2("修为点以达到上限,无法继续转换");
            return;
        }
        exp -= 1000000000;
        loginResult.setExperience(new BigDecimal(exp));
        loginResult.setXiuwei(loginResult.getXiuwei() + 1);
        // SendRoleAndRolesummingUntil.sendRole(loginResult);
        String mes = Agreement.getAgreement().rolechangeAgreement("3");
        SendMessageUntil.toServer(mes);
        ZhuFrame.getZhuJpanel().addPrompt2("修为值加1");
        soaringPanel.SoaringExprience(loginResult.getGrade(), loginResult.getExperience(),
                loginResult.getExtraPointInt("F"), loginResult.getXiuwei());
    }

    /** 升级 */
    public void upLvl() {
        LoginResult loginResult = RoleData.getRoleData().getLoginResult();
        int lvl = AnalysisString.lvlint(loginResult.getGrade());
        if (lvl >= 200) {
            ZhuFrame.getZhuJpanel().addPrompt2("已达到等级上限");
            return;
        }
        int sxXW = AnalysisString.xiuwei(lvl);
        if (sxXW > loginResult.getXiuwei()) {
            ZhuFrame.getZhuJpanel().addPrompt2("不够修为点升级");
            return;
        }
        lvl++;
        ZhuFrame.getZhuJpanel().addPrompt2("升级成功");
        loginResult.setXiuwei(loginResult.getXiuwei() - sxXW);
        ExpIncreaseUntil.increasePointAndValue();
        // SendRoleAndRolesummingUntil.sendRole(loginResult);
        String msg = Agreement.getAgreement().rolechangeAgreement("4");
        SendMessageUntil.toServer(msg);
        RoleProperty.Resetgrade(loginResult.getGrade(), loginResult.getRace_id());
        // 更新面板
        PetAddPointMouslisten.getplayerValue();
        String mes = Agreement.getAgreement().RoleLevelUpAgreement(
                loginResult.getRolename() + "|" + loginResult.getGrade());
        SendMessageUntil.toServer(mes);
        soaringPanel.SoaringExprience(loginResult.getGrade(), loginResult.getExperience(),
                loginResult.getExtraPointInt("F"), loginResult.getXiuwei());

    }

    /** 兑换 */
    public void duihuan() {
        LoginResult loginResult = RoleData.getRoleData().getLoginResult();
        int E = loginResult.getExtraPointInt("F") + 1;
        if (E > loginResult.getXiuwei()) {
            ZhuFrame.getZhuJpanel().addPrompt2("修为点不够兑换");
            return;
        }
        if (E >= 41) {
            ZhuFrame.getZhuJpanel().addPrompt2("属性点兑换达到上限");
            return;
        }
        ZhuFrame.getZhuJpanel().addPrompt2("兑换了一点属性点");
        loginResult.setXiuwei(loginResult.getXiuwei() - E);
        loginResult.setExtraPoint("F", 1);
        // SendRoleAndRolesummingUntil.sendRole(loginResult);
        String mes = Agreement.getAgreement().rolechangeAgreement("5");
        SendMessageUntil.toServer(mes);
        // 更新面板
        PetAddPointMouslisten.getplayerValue();
        soaringPanel.SoaringExprience(loginResult.getGrade(), loginResult.getExperience(),
                loginResult.getExtraPointInt("F"), loginResult.getXiuwei());

    }

}
