package org.come.feixingqi;


import com.tool.image.ImageMixDeal;
import com.tool.image.ManimgAttribute;
import come.tool.Fighting.FightingMixDeal;
import come.tool.handle.HandleState;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.ZhuJpanel;
import org.come.feixingqi.Feixing;
import org.come.feixingqi.FeixingJPanel;
import org.come.feixingqi.FeixingJframe;
import org.come.socket.Agreement;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;

public class RanLingRunnable implements Runnable {
	public RanLingRunnable() {
	}
	@Override
	public void run() {
		while (true){
			try {
				Thread.sleep(60000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			if(GameClient.ff&& FightingMixDeal.State == HandleState.USUAL) {
				System.out.println("燃灵线程开启");
				FeixingJPanel feixingJPanel1 = FeixingJframe.getFeixingjframe().getFeixingJPanel();
				//扣除当前飞行器燃灵
				if (ImageMixDeal.userimg.getRoleShow().getFeixing_id()!=0){
					Feixing feixing = ZhuJpanel.getListFeixing().get(feixingJPanel1.getFeixingNO());
					if(feixing.getFeixingtili()<=feixing.getFeixinglorder()*3){
						ZhuFrame.getZhuJpanel().addPrompt2("燃灵值不足,无法继续飞行!");
						GameClient.ff=false;
						ManimgAttribute.fxbj=false;
						ImageMixDeal.userimg.getRoleShow().setFeixing_id(0);
						ImageMixDeal.userimg.getRoleShow().setFeixinglorder(0);
						ImageMixDeal.userimg.changeskin(null);
						String mes = Agreement.getAgreement().rolechangeAgreement("F");
						SendMessageUntil.toServer(mes);
						FeixingJframe.getFeixingjframe().getFeixingJPanel().getBtnRiding().setText("起飞");
						continue;
					}
					String mes = Agreement.getAgreement().rolechangeAgreement("A3" + "=" +  feixing.getMid());
					SendMessageUntil.toServer(mes);
				}
			}
		}
	}
}
