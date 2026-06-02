package org.come.tianti;

import com.tool.btn.MoBanBtn;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;
import org.come.Frame.ZhuFrame;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.Util;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;

public class LadderLotteryBtn extends MoBanBtn {
	private int caozuo;
	private LadderLotteryJpanel ladderLotteryJpanel;
	public LadderLotteryBtn(String iconpath, int type , String text , int caozuo , LadderLotteryJpanel ladderLotteryJpanel) {
		super(iconpath, type, (text.equals("积分兑换")||text.equals("?"))? UIUtils.COLOR_BTNTEXT: UIUtils.COLOR_BTNPUTONG);
		// TODO Auto-generated constructor stub
		this.caozuo = caozuo;
		this.ladderLotteryJpanel = ladderLotteryJpanel;
		this.setText(text);
		if (text.equals("积分兑换")||text.equals("?")) {
			setFont(UIUtils.TEXT_FONT);
		}else {
			setFont(UIUtils.TEXT_HY16);
		}
	    setVerticalTextPosition(SwingConstants.CENTER);
	    setHorizontalTextPosition(SwingConstants.CENTER);
	}

	@Override
	public void chooseyes() {
	}
	@Override
	public void chooseno() {
	}

	public void lottery(int type){
		if(ladderLotteryJpanel.getDrawGoods() != null){
			ZhuFrame.getZhuJpanel().addPrompt2("上一次奖都还没有抽完，请等一下吧！！");
			return;
		}
		type = type%10;
		if (RoleData.getRoleData().getLoginResult().getScoretype("天梯积分").compareTo(new BigDecimal(1))<0) {
			ZhuFrame.getZhuJpanel().addPrompt("你没有足够的天梯积分了！！");
			return;
		}
		int sum = GoodsListFromServerUntil.Surplussum("-1","-1",(type==0?1:12));
		if (sum <(type==0?1:12)) {
			ZhuFrame.getZhuJpanel().addPrompt2("你背包已满");
			return;
		}
		String sendMes = Agreement.getFiveMsgAgreement("C6|6|4");
		SendMessageUntil.toServer(sendMes);
		ladderLotteryJpanel.setDrawLottery(true);
		ladderLotteryJpanel.setTempGoodsid("2");
	}
	@Override
	public void nochoose(MouseEvent e) {
		// TODO Auto-generated method stub
		if (caozuo >= 1 && caozuo <= 6) {
			ladderLotteryJpanel.getlotteryTypeGoods(caozuo);
		} else if (caozuo == 10 || caozuo == 11) {
			/**判断是否解锁*/
			if (Util.isCanBuyOrno()) {
				return;
			}
			lottery(caozuo);
		}
	}
	public int getCaozuo() {
		return caozuo;
	}
	public void setCaozuo(int caozuo) {
		this.caozuo = caozuo;
	}
}
