package com.tool.btn;

import java.awt.event.MouseEvent;

import org.come.Jpanel.ImageDressJpanel;
import org.come.gltools.HuanPiConfig;
import org.come.until.CutButtonImage;

import com.tool.role.RoleTX;

public class ImageDressBtn extends MoBanBtn {

	private int caozuo;
	private ImageDressJpanel imageDressJpanel;

	public ImageDressBtn(String iconpath, int type, int caozuo, String text, ImageDressJpanel imageDressJpanel) {
		super(iconpath, type);
		this.caozuo = caozuo;
		this.imageDressJpanel = imageDressJpanel;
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
		// TODO Auto-generated method stub

		try {
			if(HuanPiConfig.pifuType==1) {//形象面板皮肤切换 313611232
				// 人物面板点击
				if (caozuo == 1) {// 特效
					imageDressJpanel.getBtnTx().setIcons(CutButtonImage.cuts("inkImg/button/B120.png"));
					imageDressJpanel.getBtnZsp().setIcons(CutButtonImage.cuts("inkImg/button/B121.png"));
					imageDressJpanel.getBtnZj().setIcons(CutButtonImage.cuts("inkImg/button/B123.png"));
					imageDressJpanel.getBtnWing().setIcons(CutButtonImage.cuts("inkImg/button/B125.png"));
				} else if (caozuo == 2) {// 装饰品
					imageDressJpanel.getBtnTx().setIcons(CutButtonImage.cuts("inkImg/button/B119.png"));
					imageDressJpanel.getBtnZsp().setIcons(CutButtonImage.cuts("inkImg/button/B122.png"));
					imageDressJpanel.getBtnZj().setIcons(CutButtonImage.cuts("inkImg/button/B123.png"));
					imageDressJpanel.getBtnWing().setIcons(CutButtonImage.cuts("inkImg/button/B125.png"));
				} else if (caozuo == 3) {// 足迹
					imageDressJpanel.getBtnTx().setIcons(CutButtonImage.cuts("inkImg/button/B119.png"));
					imageDressJpanel.getBtnZsp().setIcons(CutButtonImage.cuts("inkImg/button/B121.png"));
					imageDressJpanel.getBtnZj().setIcons(CutButtonImage.cuts("inkImg/button/B124.png"));
					imageDressJpanel.getBtnWing().setIcons(CutButtonImage.cuts("inkImg/button/B125.png"));
				} else if (caozuo == 4) {// 翅膀
					imageDressJpanel.getBtnTx().setIcons(CutButtonImage.cuts("inkImg/button/B119.png"));
					imageDressJpanel.getBtnZsp().setIcons(CutButtonImage.cuts("inkImg/button/B121.png"));
					imageDressJpanel.getBtnZj().setIcons(CutButtonImage.cuts("inkImg/button/B123.png"));
					imageDressJpanel.getBtnWing().setIcons(CutButtonImage.cuts("inkImg/button/B126.png"));
				}
			}else{
				if (caozuo == 1) {
					imageDressJpanel.getBtnTx().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_0.png"));
					imageDressJpanel.getBtnZsp().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_3.png"));
					imageDressJpanel.getBtnZj().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_5.png"));
					imageDressJpanel.getBtnWing().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_7.png"));
				} else if (caozuo == 2) {
					imageDressJpanel.getBtnTx().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_1.png"));
					imageDressJpanel.getBtnZsp().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_2.png"));
					imageDressJpanel.getBtnZj().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_5.png"));
					imageDressJpanel.getBtnWing().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_7.png"));
				} else if (caozuo == 3) {
					imageDressJpanel.getBtnTx().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_1.png"));
					imageDressJpanel.getBtnZsp().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_3.png"));
					imageDressJpanel.getBtnZj().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_4.png"));
					imageDressJpanel.getBtnWing().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_7.png"));
				} else if (caozuo == 4) {
					imageDressJpanel.getBtnTx().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_1.png"));
					imageDressJpanel.getBtnZsp().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_3.png"));
					imageDressJpanel.getBtnZj().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_5.png"));
					imageDressJpanel.getBtnWing().setIcons(CutButtonImage.cuts("img/xy2uiimg/imagedress_6.png"));
				}
			}
			RoleTX.getRoleTX().Toggle(caozuo - 1, 0);
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

	}

}
