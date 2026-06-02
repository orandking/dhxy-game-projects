package org.come.feixingqi;
import com.tool.image.ImageMixDeal;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.ZhuJpanel;
import org.come.Jpanel.mountJPanel;
import org.come.action.FromServerAction;
import org.come.feixingqi.Feixing;
import org.come.feixingqi.FeixingJPanel;
import org.come.feixingqi.FeixingJframe;
import org.come.feixingqi.FeixingResult;
import org.come.until.ExpIncreaseUntil;
import org.come.until.GsonUtil;


public class FeixingFunctionControl implements FromServerAction {

   public void controlMessFromServer(String mes, String type) {
     FeixingResult feixingResult =  GsonUtil.getGsonUtil().getgson().fromJson(mes, FeixingResult.class);
     FeixingJPanel feixingJPanel = FeixingJframe.getFeixingjframe().getFeixingJPanel();
     feixingJPanel.getModelfeixing().removeAllElements();
     if (feixingResult.getFeixings().size() != 0) {
         int index = -1;
         ZhuJpanel.getListFeixing().clear();
         for (int i = 0; i < feixingResult.getFeixings().size(); i++) {
             Feixing feixing = feixingResult.getFeixings().get(i);
             ZhuJpanel.getListFeixing().add(feixing);
             if (feixing.getFeixingid().intValue() == ImageMixDeal.userimg.getRoleShow().getFeixing_id() % 10) {
                 index = i;
             }
         }
         if (index != -1) {
             ExpIncreaseUntil.showFeixingValue(feixingResult.getFeixings().get(index));
             FeixingJPanel.feixingNO = index;
             FeixingJPanel.xuanzhong=index;
             feixingJPanel.getBtnRiding().setText("降落");
         } else {
             if (FeixingJPanel.feixingNO == -1) {
                 FeixingJPanel.feixingNO = 0;
                 FeixingJPanel.xuanzhong=0;
             }else{
                 FeixingJPanel.xuanzhong=FeixingJPanel.feixingNO;
             }
             ExpIncreaseUntil.showFeixingValue(feixingResult.getFeixings().get(0));
             feixingJPanel.getBtnRiding().setText("起飞");
         }
         feixingJPanel.shuaxin();
     } else {
         feixingJPanel.getLablingturong().setText("");
         feixingJPanel.getLabmounttili().setText("");
         feixingJPanel.getLabmountexp().setText("");
         ZhuFrame.getZhuJpanel().addPrompt2("你还没有飞行器！");
     }

   }
}
