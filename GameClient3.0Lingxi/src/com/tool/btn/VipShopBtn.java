package com.tool.btn;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.*;

import com.tool.time.Limit;
import com.tool.time.TimeLimit;
import org.come.Frame.*;
import org.come.Jpanel.*;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;

import com.tool.tcpimg.UIUtils;

public class VipShopBtn extends MoBanBtn {

	private int caozuo;

	/** VIP反馈面板 */
	private VipGoodsJpanel vipGoodsJpanel;
	private VIPShopJpanel vipShopJpanel;
    private String vicon;

	public VipShopBtn(String iconpath, int type, int caozuo) {
		super(iconpath, type);
		this.caozuo = caozuo;
	}
	public VipShopBtn(String iconpath, int type,int caozuo, String vicon) {
        super(iconpath, type);
        this.vicon = vicon;
        this.caozuo = caozuo;
    }
	boolean is;

	public VipShopBtn(String iconpath, int type, int caozuo, boolean is) {
		super(iconpath, type);
		this.caozuo = caozuo;
		this.is = is;
	}

	/** VIP反馈面板1 */
	public VipShopBtn(String iconpath, int type, int caozuo, VipGoodsJpanel vipGoodsJpanel) {
		super(iconpath, type);
		this.caozuo = caozuo;
		this.vipGoodsJpanel = vipGoodsJpanel;
	}
	public VipShopBtn(String iconpath, int type, int caozuo, VIPShopJpanel vipShopJpanel) {
		super(iconpath, type);
		this.caozuo = caozuo;
		this.vipShopJpanel = vipShopJpanel;
	}

	/** 连续充值面板 */
	private ContinuousRechargeGoodsJpanel continuousRechargeGoodsJpanel;
	private ContinuousRechargeJpanel continuousRechargeJpanel;

	/** 连续充值面板2 */
	public VipShopBtn(String iconpath, int type, int caozuo, ContinuousRechargeGoodsJpanel continuousRechargeGoodsJpanel) {
		super(iconpath, type);
		this.caozuo = caozuo;
		this.continuousRechargeGoodsJpanel = continuousRechargeGoodsJpanel;
	}
	//连续充值
	public VipShopBtn(String iconpath, int type, int caozuo, ContinuousRechargeJpanel continuousRechargeJpanel) {
		super(iconpath, type);
		this.caozuo = caozuo;
		this.continuousRechargeJpanel = continuousRechargeJpanel;
	}
	/** 每日充值面板 */
	private EverydayRechargeGoodsJpanel everydayRechargeGoodsJpanel;
	private EverydayRechargeJpanel everydayRechargeJpanel;

	public VipShopBtn(String iconpath, int type, int caozuo, EverydayRechargeGoodsJpanel everydayRechargeGoodsJpanel) {
		super(iconpath, type);
		this.caozuo = caozuo;
		this.everydayRechargeGoodsJpanel = everydayRechargeGoodsJpanel;
	}
	public VipShopBtn(String iconpath, int type, int caozuo, EverydayRechargeJpanel everydayRechargeJpanel) {
		super(iconpath, type);
		this.caozuo = caozuo;
		this.everydayRechargeJpanel = everydayRechargeJpanel;
	}

	/** 每日特惠面板 */
	private EveryDayOddsJpanel everyDayOddsJpanel;

	public VipShopBtn(String iconpath, int type, int caozuo, String text, EveryDayOddsJpanel everyDayOddsJpanel) {
		super(iconpath, type);
		this.caozuo = caozuo;
		setText(text);
		setForeground(Color.white);
		setFont(UIUtils.TEXT_FONT);
		setVerticalTextPosition(SwingConstants.CENTER);
		setHorizontalTextPosition(SwingConstants.CENTER);
		this.everyDayOddsJpanel = everyDayOddsJpanel;
	}

	/** 冲级主面板5-7 */
	private ImpactGradeJpanel impactGradeJpanel;

	public VipShopBtn(String iconpath, int type, int caozuo, ImpactGradeJpanel impactGradeJpanel) {
		super(iconpath, type);
		this.caozuo = caozuo;
		this.impactGradeJpanel = impactGradeJpanel;
	}

	/** 冲级领取面板8 */
	private ImpactGradeGoodsJpanel impactGradeGoodsJpanel;

	/** 冲级领取面板8 */
	public VipShopBtn(String iconpath, int type, int caozuo, ImpactGradeGoodsJpanel impactGradeGoodsJpanel) {
		super(iconpath, type);
		this.caozuo = caozuo;
		this.impactGradeGoodsJpanel = impactGradeGoodsJpanel;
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
		if (caozuo == 1) {
			vipGoodsJpanel.exchangeGoods();
		} else if (caozuo == 2) {

			continuousRechargeGoodsJpanel.exchangeGoods();
		} else if (caozuo == 3) {
			everydayRechargeGoodsJpanel.exchangeGoods();
		} else if (caozuo == 4) {
			if (GoodsListFromServerUntil.Surplussum("-1", "-1", 1) < 1) {
				ZhuFrame.getZhuJpanel().addPrompt2("你的背包不够");
				return;
			}
			everyDayOddsJpanel.exchangeGoods();
		} else if (caozuo >= 5 && caozuo <= 7) {
			impactGradeJpanel.changeMenuBtn(caozuo - 4);
		} else if (caozuo == 8) {
			impactGradeGoodsJpanel.exchangeGoods();
		} else if (caozuo == 48) {//QieHuan面板 FormsManagement.showForm(114);
			if (!QieHuanJframe.getQieHuanJfroam().isVisible()) {
				FormsManagement.showForm(114);
			}else{
				FormsManagement.HideForm(114);
			}
		} else if (caozuo == 49) {
			VIPShopJframe.getVIPShopJframe().getVipShopJpanel().getShop();//累充面板 FormsManagement.showForm(113);
		} else if (caozuo == 50) {
			ImpactGradeJframe.getImpactGradeJframe().getImpactGradeJpanel().changeMenuBtn(-1);//冲级奖励
		} else if (caozuo == 51) {
			ContinuousRechargeJframe.getContinuousRechargeJframe().getContinuousRechargeJpanel().getGoods();//连续充值 FormsManagement.showForm(101);
		} else if (caozuo == 52) {
			EverydayRechargeJframe.getEverydayRechargeJframe().getEverydayRechargeJpanel().getGoods();//每日充值 FormsManagement.showForm(100);
		} else if (caozuo == 53) {
			EveryDayOddsJframe.getEveryDayOddsJframe().getEveryDayOddsJpanel().getGoods();//每日特惠
		} else if (caozuo == 54) {
			changeVie();
		}else if(caozuo == 55){
            if(vicon==null)return;
            String sendmes = Agreement.getAgreement().viconAgreement(vicon);
            SendMessageUntil.toServer(sendmes);
        }else if(caozuo==56){
			continuousRechargeJpanel.getShuiPing().leftmove();
		}else if(caozuo==57){
			continuousRechargeJpanel.getShuiPing().rightmove();
		}else if(caozuo==58){
			continuousRechargeJpanel.getShuiPing1().leftmove();
		}else if(caozuo==59){
			continuousRechargeJpanel.getShuiPing1().rightmove();
		}else if(caozuo==60){
			impactGradeJpanel.getShuiPing().leftmove();
		}else if(caozuo==61){
			impactGradeJpanel.getShuiPing().rightmove();
		}else if(caozuo==62){
			impactGradeJpanel.getShuiPing1().leftmove();
		}else if(caozuo==63){
			impactGradeJpanel.getShuiPing1().rightmove();
		}else if(caozuo==64){
			everydayRechargeJpanel.getShuiPing().leftmove();
		}else if(caozuo==65){
			everydayRechargeJpanel.getShuiPing().rightmove();
		}else if(caozuo==66){
			everydayRechargeJpanel.getShuiPing1().leftmove();
		}else if(caozuo==67){
			everydayRechargeJpanel.getShuiPing1().rightmove();
		}else if(caozuo==68){
			vipShopJpanel.getShuiPing().leftmove();
		}else if(caozuo==69){
			vipShopJpanel.getShuiPing().rightmove();
		}else if(caozuo==70){
			vipShopJpanel.getShuiPing1().leftmove();
		}else if(caozuo==71){
			vipShopJpanel.getShuiPing1().rightmove();
		}else if(caozuo==72){
			//时效图标控制
			List<Limit> limits = TimeLimit.timeLimit.limits;
			for(Limit limit:limits){
				limit.getjLabel().setVisible(is);
			}
			try {
				if (is) {
					ZhuFrame.getZhuJpanel().getShixiaoBtn().setIcons(CutButtonImage.cuts("inkImg/button/B25.png"));
				} else {
					ZhuFrame.getZhuJpanel().getShixiaoBtn().setIcons(CutButtonImage.cuts("inkImg/button/B24.png"));
				}
			}catch (Exception ee){
				ee.printStackTrace();
			}
			is=!is;
		}
	}

	public void changeVie() {
		if (ZhuFrame.getZhuJpanel().getchongjiBtn() != null) {
			ZhuFrame.getZhuJpanel().getchongjiBtn().setVisible(is);
		}
		if (ZhuFrame.getZhuJpanel().getcontinuousBtn() != null) {
			ZhuFrame.getZhuJpanel().getcontinuousBtn().setVisible(is);
		}
		if (ZhuFrame.getZhuJpanel().getOddsBtn() != null) {
			ZhuFrame.getZhuJpanel().getOddsBtn().setVisible(is);
		}
		if (ZhuFrame.getZhuJpanel().getRechargeBtn() != null) {
			ZhuFrame.getZhuJpanel().getRechargeBtn().setVisible(is);
		}
		if (ZhuFrame.getZhuJpanel().getShopingMenu() != null) {
			ZhuFrame.getZhuJpanel().getShopingMenu().setVisible(is);
		}
		if (ZhuFrame.getZhuJpanel().getDrawMenu() != null) {
			ZhuFrame.getZhuJpanel().getDrawMenu().setVisible(is);
		}
		if (ZhuFrame.getZhuJpanel().getQiehuan() != null) {
			ZhuFrame.getZhuJpanel().getQiehuan().setVisible(is);
		}
//		if (ZhuFrame.getZhuJpanel().getLadderPanelBtn() != null) {
//			ZhuFrame.getZhuJpanel().getLadderPanelBtn().setVisible(is);
//		}
		List<VipShopBtn> btnListVicon = ZhuFrame.getZhuJpanel().getBtnListVicon();
        if(btnListVicon!=null){
            for (int i = 0; i < btnListVicon.size(); i++) {
                btnListVicon.get(i).setVisible(is);
            }
        }
		try {
			if (is) {
				ZhuFrame.getZhuJpanel().getShowVipBtn().setIcons(CutButtonImage.cuts("inkImg/button/B24.png"));
			} else {
				ZhuFrame.getZhuJpanel().getShowVipBtn().setIcons(CutButtonImage.cuts("inkImg/button/B25.png"));
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		is = !is;
	}
	
    public boolean isIs() {
        return is;
    }
    public void setIs(boolean is) {
        this.is = is;
    }
    public String getVicon() {
        return vicon;
    }
    public void setVicon(String vicon) {
        this.vicon = vicon;
    }
	
}
