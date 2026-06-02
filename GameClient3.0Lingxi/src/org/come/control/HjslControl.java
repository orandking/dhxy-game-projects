package org.come.control;

import org.come.Frame.DreamlandTrialMainJframe;
import org.come.action.FromServerAction;
import org.come.until.FormsManagement;

public class HjslControl implements FromServerAction {

    

    @Override
    public void controlMessFromServer(String mes, String type) {
        if(mes.startsWith("S")){
            String substring = mes.substring(1);//最高奖励数据
            DreamlandTrialMainJframe.getDreamlandTrialMainJframe().getDreamlandTrialMainJpanel().showView(substring);
            FormsManagement.showForm(111);
        }
    }

}
