package org.come.control;

import javax.swing.JLabel;

import org.come.Frame.QuackGameJframe;
import org.come.action.FromServerAction;
import org.come.bean.QuackGameBean;
import org.come.daily.JframeDailyMain;
import org.come.tianti.LadderLotteryJframe;
import org.come.until.FormsManagement;
import org.come.until.GsonUtil;
import org.lottery.frame.LotteryMainFrame;

import com.tool.role.RoleData;

public class QuackGameControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		// 获取通灵宝券信息
		QuackGameBean gameBean = GsonUtil.getGsonUtil().getgson().fromJson(mes, QuackGameBean.class);
		if (gameBean.getType() == 1) { // 5个
			String[] picmsg = gameBean.getPetmsg().split("\\|");
			QuackGameJframe.getQuackGameJframe().getGameJpanel().resetGuard(picmsg);
			// 打开呱呱乐面板
			FormsManagement.showForm(71);
		} else if (gameBean.getType() == 2) { // 21个
			if (gameBean.getMoney() != null) {
				RoleData.getRoleData().getLoginResult().setGold(RoleData.getRoleData().getLoginResult().getGold().add(gameBean.getMoney()));
			}
			String[] picmsg = gameBean.getPetmsg().split("\\|");
			QuackGameJframe.getQuackGameJframe().getGameJpanel().drawLottery(picmsg, gameBean.getMoney());
		} else if (gameBean.getType()==3) {
			LotteryMainFrame.getLotteryMainFrame().getLotteryMainPanel().getMenuImg(gameBean);
		} else if (gameBean.getType()==4) {
			String[] drawGoods = gameBean.getPetmsg().split("\\|");
			LotteryMainFrame.getLotteryMainFrame().getLotteryMainPanel().setDrawGoods(drawGoods);
			LotteryMainFrame.getLotteryMainFrame().getLotteryMainPanel().getIntegralLab().setText("当前积分:" + gameBean.getMoney());
		} else if (gameBean.getType()==5) {
			String[] teams = gameBean.getPetmsg().split("\\|");
			JLabel[] firstTeams = JframeDailyMain.getJframeDailyMain().getJpanelDailyMain().getFirstTeams();
			for (int i = 0; i < firstTeams.length; i++) {
				firstTeams[i].setText((i + 1) <= teams.length ? teams[i] : "");
			}
		}else if(gameBean.getType()==6){
			LadderLotteryJframe.getLadderLotteryJframe().getLadderLotteryJpanel().getMenuImg(gameBean);
		}else if(gameBean.getType()==7){
			String[] drawGoods = gameBean.getPetmsg().split("\\|");
			LadderLotteryJframe.getLadderLotteryJframe().getLadderLotteryJpanel().setDrawGoods(drawGoods);
			LadderLotteryJframe.getLadderLotteryJframe().getLadderLotteryJpanel().getIntegralLab().setText("当前积分:" + gameBean.getMoney());
		}
	}

}
