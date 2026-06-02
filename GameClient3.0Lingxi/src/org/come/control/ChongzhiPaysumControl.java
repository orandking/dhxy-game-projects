package org.come.control;

import com.tool.role.RoleData;
import org.come.Frame.QieHuanJframe;
import org.come.action.FromServerAction;
import org.come.bean.LoginResult;
import org.come.until.GsonUtil;

public class ChongzhiPaysumControl implements FromServerAction {
    @Override
    public void controlMessFromServer(String mes, String type) {
        LoginResult loginResult = RoleData.getRoleData().getLoginResult();
        LoginResult info = GsonUtil.getGsonUtil().getgson().fromJson(mes, LoginResult.class);
        loginResult.setVipget(info.getVipget());
        loginResult.setTempPaysum(info.getTempPaysum());
        //累充金额奖励重置
        if(QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().isVisible()){
            QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getVipShopJpanel().refreshPanel();
            QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getchongzhi().setText(loginResult.getTempPaysum()+"");
        }
    }
}
