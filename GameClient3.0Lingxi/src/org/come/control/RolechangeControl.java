package org.come.control;

import org.come.action.FromServerAction;
import org.come.until.FormsManagement;
import org.skill.frame.SkillMainFrame;
import org.skill.panel.SkillMainPanel;

import com.tool.role.BaseMeridians;
import com.tool.role.RoleData;
import com.tool.role.RoleProperty;

/**
 * @author HGC<br>
 * @time 2020年5月13日 下午5:06:14<br>
 * @class 类名:RolechangeControl 人物经脉修炼返回数据<br>
 */
public class RolechangeControl implements FromServerAction{

    @Override
    public void controlMessFromServer(String mes, String type) {
        //修改LoginResult 中的数据
        BaseMeridians upMeridians = RoleProperty.getRoleProperty().upMeridians(mes.replaceAll("\"", ""));
        RoleProperty.ResetEw();
//        (如果经脉界面打开的话)
//        刷新经脉界面
        if(upMeridians !=null){
        	RoleData.getRoleData().getLoginResult().setMeridians(upMeridians);
            if(FormsManagement.getInternalForm2(82)!=null){
                if(FormsManagement.getframe(82).isVisible()){
                    SkillMainPanel skillMainPanel = SkillMainFrame.getSkillMainFrame().getSkillMainPanel();
                    if(skillMainPanel.getTypeBtn() == 2){
                        skillMainPanel.getMeridiansMainJpanel().serverRefreshView(upMeridians);
                    }
                }
            }
        }
    }
}
