package org.come.control;

import org.come.Frame.TrueFeedbackMainJframe;
import org.come.Jpanel.TrueFeedbackLotteyJPanel;
import org.come.Jpanel.TrueFeedbackMainJpanel;
import org.come.action.FromServerAction;
import org.come.bean.LaborRank;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;
import org.come.until.GsonUtil;

/**
 * @author HGC<br>
 * @time 2020年4月28日 下午4:59:44<br>
 * @class 类名:LaborControl<br>
 */
public class LaborControl implements FromServerAction {

    @Override
    public void controlMessFromServer(String mes, String type) {
        LaborRank laborRank = GsonUtil.getGsonUtil().getgson().fromJson(mes, LaborRank.class);
        int type2 = laborRank.getType();
        if (type2 <= 2) {
            TrueFeedbackMainJpanel trueFeedbackMainJpanel = TrueFeedbackMainJframe.getTrueFeedbackMainJframe()
                    .getTrueFeedbackMainJpanel();
            trueFeedbackMainJpanel.getTrueFeedbackCardJPanel().showViewData(laborRank);
            if (FormsManagement.getInternalForm2(109) == null) {
                FormsManagement.showForm(109);
            } else {
                if (!FormsManagement.getframe(109).isVisible()) {
                    FormsManagement.showForm(109);
                }
            }
            try {
                if (type2 == 0) {
                    trueFeedbackMainJpanel.getBtnAddRecharge().setIcons(CutButtonImage.cuts("inkImg/button/B318.png"));
                    trueFeedbackMainJpanel.getBtnLottey().setIcons(CutButtonImage.cuts("inkImg/button/B319.png"));
                    trueFeedbackMainJpanel.getTrueFeedbackCardJPanel().changeShowView(type2);
                } else if (type2 == 1) {
                    trueFeedbackMainJpanel.getBtnAddRecharge().setIcons(CutButtonImage.cuts("inkImg/button/B317.png"));
                    trueFeedbackMainJpanel.getBtnLottey().setIcons(CutButtonImage.cuts("inkImg/button/B319.png"));
                    trueFeedbackMainJpanel.getTrueFeedbackCardJPanel().changeShowView(type2);
                } else if (type2 == 2) {
                    trueFeedbackMainJpanel.getBtnAddRecharge().setIcons(CutButtonImage.cuts("inkImg/button/B317.png"));
                    trueFeedbackMainJpanel.getBtnLottey().setIcons(CutButtonImage.cuts("inkImg/button/B320.png"));
                    trueFeedbackMainJpanel.getTrueFeedbackCardJPanel().changeShowView(type2);
                }
            } catch (Exception e) {
            }
        } else if (type2 == 10) {

        } else if (type2 == 11) {

        } else if (type2 == 12) {
            TrueFeedbackLotteyJPanel trueFeedbackLotteyJPanel = TrueFeedbackMainJframe.getTrueFeedbackMainJframe()
                    .getTrueFeedbackMainJpanel().getTrueFeedbackCardJPanel().getTrueFeedbackLotteyJPanel();
            trueFeedbackLotteyJPanel.lotteyGoods(laborRank);
        }
    }

}
