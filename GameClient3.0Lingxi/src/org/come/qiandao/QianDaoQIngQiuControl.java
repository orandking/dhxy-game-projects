package org.come.qiandao;

import com.tool.role.RoleData;
import org.come.Frame.ZhuFrame;
import org.come.action.FromServerAction;
import org.come.bean.ApplyQianDao;
import org.come.until.FormsManagement;
import org.come.until.GsonUtil;
import org.come.until.UserMessUntil;

public class QianDaoQIngQiuControl implements FromServerAction {
    public void controlMessFromServer(String mes, String type) {
        ApplyQianDao applyQianDao = GsonUtil.getGsonUtil().getgson().fromJson(mes, ApplyQianDao.class);
        if (applyQianDao.getType() == 2) {
            ZhuFrame.getZhuJpanel().addPrompt2("签到成功!!");
        }
        if (applyQianDao.getType() == 3) {
            ZhuFrame.getZhuJpanel().addPrompt2("补签成功!!");
        }
        if (applyQianDao.getType() == 4) {
            ZhuFrame.getZhuJpanel().addPrompt2("领取成功!!");
        }

        RoleData.getRoleData().getLoginResult().setQIANDAO(applyQianDao.getQiandaoday());
        RoleData.getRoleData().getLoginResult().setQIANDAOCHOUJIANG(applyQianDao.getChpujiangjihe());

        QianDaoJframe.qianDaoJframeJframe().getQianDaoJpanel().initChoujiang(applyQianDao.getChoujianBean(), applyQianDao.getChpujiangjihe());
        QianDaoJframe.qianDaoJframeJframe().getQianDaoJpanel().initQiandao(applyQianDao.getQiandaoday());
    }
}
