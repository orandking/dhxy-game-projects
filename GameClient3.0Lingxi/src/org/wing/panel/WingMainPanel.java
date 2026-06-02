package org.wing.panel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.math.BigDecimal;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import org.come.entity.Goodstable;
import org.come.gltools.HuanPiConfig;
import org.come.until.AccessSuitMsgUntil;
import org.come.until.CutButtonImage;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.SrcollPanelUI;
import org.come.until.Util;
import org.wing.btn.WingBtn;
import org.wing.mouseListener.ChooseGoodsMouseListener;
import org.wing.mouseListener.ChooseRefiningCheckboxMouseListener;
import org.wing.mouseListener.ChooseWingGoodsMouseListener;
import org.wing.mouseListener.UpgradeGoodsMouseListener;
import org.wing.mouseListener.WingGoodsListMouseLitener;
import org.wing.mouseListener.WingUpStarMouseListener;

import com.tool.btn.FormsOnOffBtn;
import com.tool.image.ImageMixDeal;
import com.tool.tcp.GetTcpPath;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.RichLabel;
import com.tool.tcpimg.UIUtils;

/**
 * 翅膀主面板
 * 
 * @author 黄港昌 创建时间：2019-06-18
 */
public class WingMainPanel extends JPanel {

	private WingBtn wingMenuBtn, // 翅膀菜单按钮
			upgradeBtn, // 升级菜单按钮
			amtyuranusBtn, // 升星菜单按钮
			qualityBtn, // 品质菜单按钮
			recastMenuBtn, // 重铸菜单按钮
			refineryMenuBtn; // 炼化菜单按钮
	// 左侧面板
	private JLabel wingMinImg; // 翅膀小图
	private JLabel chooseWingLab;
	private WingBtn leftBtn, // 左选择按钮
			rightBtn; // 右选择按钮
	private JLabel wingLevel, // 翅膀等级
			wingQuality, // 翅膀品质
			wingStarLevel; // 翅膀星级
	private JLabel experience; // 经验

	// 升星左侧面板
	private JLabel[] starLab; // 星级展示

	// 升级面板右侧初始化控件
	private JLabel[] nowAttributeLab; // 当前属性控件
	private JScrollPane ruleWingScrollPane; // 翅膀规则说明
	// 升级面板右边为物品培养面板时
	// private JScrollPane ruleGoodsScrollPane; //物品培养规则说明
	private JLabel chooseGoodsImg; // 选中培养物品的图片
	private WingBtn cultivateBtn; // 培养按钮
	private WingBtn wingNextPageBtn; // 翅膀面板下一页翻页按钮
	private WingBtn wingLastPageBtn; // 翅膀面板上一页翻页按钮
	private JTextField textNumber; // 数量
	private JLabel numberLab;// 升星数量
	private JLabel[] goodsLab; // 物品培养15格子
	private BigDecimal money = new BigDecimal(0);
	// 升星面板
	private JLabel[] attributeLab, // 属性8个格子
			upStarMaterials, // 升星材料5个格子
			qualityLab, // 当前品质和下个阶段品质2个格子
			wingLab, // 翅膀面板25个格子
			recastAttrLab, // 重铸面板属性4个格子
			// refineryTopLab; // 炼化面板最顶上3个相同格子
			qualityNowLab, // 当前品质和下一阶段品质
			wingRefining; // 翅膀炼化勾选框
	private JLabel recastNowAttribute; // 重铸当前属性
	// recastConsumeImg; // 重铸消耗物品图片
	// recastChoiceLab; // 重铸勾选框
	// private JLabel refineryOneLab; // 炼化面板最顶上1个大格子
	private int pageNumber = 1; // 当前页数
	private BigDecimal wingGoods; // 当前选中的翅膀
	private Goodstable chosegoods; // 当前选中的物品
	private int wingGoodsType; // 当前选中的翅膀位置标识
	private boolean[] wingRefiningType; // 翅膀炼化勾选锁定标识
	private JLabel refiningTitle; // 炼化锁定花费仙玉说明
	FormsOnOffBtn offBtn;
	public WingMainPanel() {
		this.setPreferredSize(new Dimension(695, 598));
		this.setOpaque(false);
		this.setLayout(null);

		// 关闭按钮事件
		offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 86);
		offBtn.setBounds(695-25, 0, 25, 25);
		this.add(offBtn);

		this.add(getWingMenuBtn());
		this.add(getUpgradeBtn());
		this.add(getAmtyuranusBtn());
		this.add(getRecastMenuBtn());
		this.add(getRefineryMenuBtn());
		this.add(getQualityBtn());
		this.add(getChooseWingLab());
		this.add(getWingMinImg());
		this.add(getLeftBtn());
		this.add(getRightBtn());
		this.add(getWingLevel());
		this.add(getWingQuality());
		this.add(getWingStarLevel());
		this.add(getExperience());
		// this.add(getWingMaxImg());
		// this.add(getShowImg());
		// this.add(getChooseCultivateLab());
		// this.add(getGoodsCultivateBtn());
		// this.add(getDahuabiCultivateBtn());
		// this.add(getXianyuCultivateBtn());
		// this.add(getSummonCultivateBtn());
		this.add(getRuleWingScrollPane());
		// this.add(getRuleGoodsScrollPane());
		this.add(getTextNumber());
		this.add(getCultivateBtn());
		this.add(getChooseGoodsImg());
		getNowAttributeLab();
		getWingNextPageBtn();
		getWingLastPageBtn();
		getGoodsLab();
		getAttributeLab();
		getUpStarMaterials();
		getStarLab();
		getQualityLab();
		getWingLab();
		getRecastAttrLab();
		getRecastNowAttribute();
//		getRecastBtn();
		// getRecastConsumeImg();
		// getRecastChoiceLab();
		// getRefineryBtn();
		// getRefineryOneLab();
		// getRefineryTopLab();
		getNumberLab();
		getQualityNowLab();
		getWingRefining();
		getWingRefiningType();
		getRefiningTitle();

	}

	/**更换左侧面板标识*/
	public void changLeftType(int type) {
		if (type == -1) {
			if (leftType == -1) {
				type = 1;
			} else {
				return;
			}
		}
		leftType = type;
		switch (leftType) {
		case 1:
			changRightType(5);
			break;
		case 2:
			changRightType(2);
			break;
		case 3:
			changRightType(3);
			break;
		case 4:
			changRightType(4);
			break;
		case 5:
			changRightType(6);
			break;
		case 6://炼化面板
			changRightType(7);
			break;
		default:
			break;
		}
	}
	/**更换右侧面板标识*/
	public void changRightType(int type) {
		if (type == rightType) {
			if (type == 2 && rightType == 2) {

			} else if (type == 3 && rightType == 3) {
				getWingAttribute(1);
			} else if (type == 4 && rightType == 4) {
				getGoodsConsumeNumber();
				getWingAttribute(2);
			} else if (type == 5 && rightType == 5) {

			} else if (type == 6 && rightType == 6) {
				getWingRecastAttribute();
			} else if (type == 7 && rightType == 7) {
				getRefiningAttr();
				refreshwingRefiningLab();
			}
			return;
		}
		rightType = type;
		//皮肤切换 313611232
		if(HuanPiConfig.pifuType==1) {
			switch (rightType) {
				// case 1:
				// iconBackRight =
				// CutButtonImage.getImage("img/wing/翅膀_升级_属性框_w278,h431.png", 278,
				// 431);
				// goodsCultivateView(false);
				// upSatrView(false);
				// wingViewControl(false);
				// qualityViewControl(false);
				// recastViewControl(false);
				// refineryViewControl(false);
				// initView(true);
				// break;
				case 2:
					iconBackRight = CutButtonImage.getImage("inkImg/background/S85.png", -1, -1);
					// initView(false);
					upSatrView(false);
					qualityViewControl(false);
					wingViewControl(false);
					recastViewControl(false);
					refineryViewControl(false);
					goodsCultivateView(true);
					break;
				case 3:
					iconBackRight = CutButtonImage.getImage("inkImg/background/S86.png", -1, -1);
					// initView(false);
					goodsCultivateView(false);
					wingViewControl(false);
					qualityViewControl(false);
					recastViewControl(false);
					refineryViewControl(false);
					upSatrView(true);
					break;
				case 4:
					iconBackRight = CutButtonImage.getImage("inkImg/background/S87.png", -1, -1);
					// initView(false);
					goodsCultivateView(false);
					upSatrView(false);
					wingViewControl(false);
					recastViewControl(false);
					refineryViewControl(false);
					qualityViewControl(true);
					break;
				case 5:
					iconBackRight = CutButtonImage.getImage("inkImg/background/S84.png", -1, -1);
					// initView(false);
					goodsCultivateView(false);
					upSatrView(false);
					qualityViewControl(false);
					recastViewControl(false);
					refineryViewControl(false);
					wingViewControl(true);
					break;
				case 6:
					iconBackRight = CutButtonImage.getImage("inkImg/background/S89.png", -1, -1);
					// initView(false);
					goodsCultivateView(false);
					upSatrView(false);
					qualityViewControl(false);
					wingViewControl(false);
					refineryViewControl(false);
					recastViewControl(true);
					break;
				case 7:
					iconBackRight = CutButtonImage.getImage("inkImg/background/S88.png", -1, -1);
					// initView(false);
					goodsCultivateView(false);
					upSatrView(false);
					qualityViewControl(false);
					wingViewControl(false);
					recastViewControl(false);
					refineryViewControl(true);
				default:
					break;
			}
		}else{
			switch (rightType) {
				// case 1:
				// iconBackRight =
				// CutButtonImage.getImage("img/wing/翅膀_升级_属性框_w278,h431.png", 278,
				// 431);
				// goodsCultivateView(false);
				// upSatrView(false);
				// wingViewControl(false);
				// qualityViewControl(false);
				// recastViewControl(false);
				// refineryViewControl(false);
				// initView(true);
				// break;
				case 2:
					iconBackRight = CutButtonImage.getImage("img/wing/翅膀_升级_物品培养_w278,h431.png", 278, 431);
					// initView(false);
					upSatrView(false);
					qualityViewControl(false);
					wingViewControl(false);
					recastViewControl(false);
					refineryViewControl(false);
					goodsCultivateView(true);
					break;
				case 3:
					iconBackRight = CutButtonImage.getImage("img/wing/翅膀_升级_属性_w278,h431.png", 278, 431);
					// initView(false);
					goodsCultivateView(false);
					wingViewControl(false);
					qualityViewControl(false);
					recastViewControl(false);
					refineryViewControl(false);
					upSatrView(true);
					break;
				case 4:
					iconBackRight = CutButtonImage.getImage("img/wing/翅膀_品质_属性_w278,h431.png", 278, 431);
					// initView(false);
					goodsCultivateView(false);
					upSatrView(false);
					wingViewControl(false);
					recastViewControl(false);
					refineryViewControl(false);
					qualityViewControl(true);
					break;
				case 5:
					iconBackRight = CutButtonImage.getImage("img/wing/翅膀_翅膀_w278,h431.png", 278, 431);
					// initView(false);
					goodsCultivateView(false);
					upSatrView(false);
					qualityViewControl(false);
					recastViewControl(false);
					refineryViewControl(false);
					wingViewControl(true);
					break;
				case 6:
					iconBackRight = CutButtonImage.getImage("img/wing/翅膀_重铸_w278,h431.png", 278, 431);
					// initView(false);
					goodsCultivateView(false);
					upSatrView(false);
					qualityViewControl(false);
					wingViewControl(false);
					refineryViewControl(false);
					recastViewControl(true);
					break;
				case 7:
					iconBackRight = CutButtonImage.getImage("img/wing/翅膀_炼化_w278,h431.png", 278, 431);
					// initView(false);
					goodsCultivateView(false);
					upSatrView(false);
					qualityViewControl(false);
					wingViewControl(false);
					recastViewControl(false);
					refineryViewControl(true);
				default:
					break;
			}
		}
	}

	/** 规则说明切换 */
	public void changeRule() {
		RichLabel view = (RichLabel) ruleWingScrollPane.getViewport().getView();
		StringBuffer buffer = new StringBuffer();
		if (rightType == 2) {// 升级
			buffer.append("#Y翅膀升级培养功能玩法明细#r1，#Y翅膀经验影响翅膀加成属性值，等级越高属性增加越多。#r2，#R全局所有物品#Y均可作为培养材料，每次培养费用为1000万。#r3，#R普通物品培养经验为1点，#Y稀有掉落，商城内物资培养值2-10点浮动。#r4，#R唯一性翅膀培养材料，#Y新副本掉落，商城购买，及向玩家手里收购。#r");
		} else if (rightType == 3) {// 升星
			buffer.append("#Y翅膀升星玩法说明#r1，#G使用唯一材料#R秘羽灵石#Y对翅膀进行升星#r2，#R秘羽灵石#Y共分5级，每个等级对应3颗星级，例（1-3级需要1级秘羽灵石，4-6需要2级，每三级递增一个秘羽灵石）。#r3，#R秘羽灵石#Y合成公式，打开套装面板，点击炼化配饰，#G每4个相同等级秘羽灵石，合成下一个等级得秘羽灵石。");
		} else if (rightType == 4) {// 品质
			buffer.append("#Y品质提升玩法说明#r1，#Y使用唯一材料#R翅膀品质石#Y对翅膀进行品质提升#r2，#Y每个品质对应不同外观，品质越高翅膀外观越炫酷，#R增加四围成长越高，（初始翅膀四围成长为1）。#r3，#Y每个级别提升品质得概率均为20%，翅膀品质提升必须满足当前星级已满，品质提后成功后星级清空。#r4，#Y翅膀提升品质时，不考虑等级，不管等级多少都可以对翅膀进行品质提醒，前提是要满星噢！");
		} else if (rightType == 5) {// 翅膀
			buffer.append("#Y翅膀功能简介 #r1，#Y翅膀等级，#G（全局物品可以培养）。#r2，#Y翅膀升星，#G（提升当前属性成长，提升品质前置需求）。#r3，#Y翅膀品质，#G（提升增加四围对人物得成长比）（例1点成长为1点属性）。#r4，#Y翅膀重铸，#G（对应当前属性进行重铸，获得新得属性分配）#r5，#Y翅膀炼化，#G（对应当前翅膀，进行翅膀炼化，炼化数值参照炼器数值）#r");
		} else if (rightType == 6) {// 重铸
			buffer.append("#Y翅膀重铸玩法说明#r1，#Y对当前翅膀产生翅膀重铸功能，对当前属性做出洗练#r2，#R翅膀重铸石，#Y初始最大属性为属性当前等级10点，（1级最大属性获得是4项总和10点）。");
		} else if (rightType == 7) {// 炼化
			buffer.append("#Y翅膀炼化玩法说明#r1，#Y对当前装备进行炼化，增强翅膀属性。#r2，#R翅膀炼化石#Y通过新副本掉落，商城购买，每次使用消耗3个。");
		}
		view = new RichLabel(buffer.toString(), UIUtils.TEXT_FONT2);
		Dimension d = view.computeSize(130);
		view.setSize(d);
		view.setPreferredSize(d);
		ruleWingScrollPane.setViewportView(view);
	}
	// 翅膀面板右侧控件
	public void wingViewControl(boolean type) {
		if (type) {
			if(HuanPiConfig.pifuType==1) {
				ruleWingScrollPane.setBounds(354, 379, 279, 188);
				wingNextPageBtn.setBounds(633, 283 + 25, 18, 18);
				wingLastPageBtn.setBounds(633, 283, 18, 18);
				changeRule();
			}else{
				ruleWingScrollPane.setBounds(253, 387, 274, 125);
				wingNextPageBtn.setBounds(520, 308, 19, 20);
				wingLastPageBtn.setBounds(520, 283, 19, 20);
				changeRule();
			}
			pageNumber = 1;
			chosegoods = null;
			chooseGoodsImg.setIcon(null);
		}
		for (int i = 0; i < wingLab.length; i++) {
			wingLab[i].setVisible(type);
		}
		wingLastPageBtn.setVisible(type);
		wingNextPageBtn.setVisible(type);
		ruleWingScrollPane.setVisible(type);
	}
	// 升级右侧面板控件展示与否
	public void goodsCultivateView(boolean type) {
		if (type) {
			//翅膀皮肤切换 313611232
			if(HuanPiConfig.pifuType==1) {
				chooseGoodsImg.setBounds(365, 305, 58, 56);
				textNumber.setBounds(520, 345, textNumber.getWidth(), textNumber.getHeight());
				cultivateBtn.setBounds(580, 345, cultivateBtn.getWidth(), cultivateBtn.getHeight());
				ruleWingScrollPane.setBounds(353, 104, 281, 188);
				wingNextPageBtn.setBounds(631, 493, 18, 18);
				wingLastPageBtn.setBounds(631, 460, 18, 18);
				cultivateBtn.setText("培养");
			}else{
				chooseGoodsImg.setBounds(253, 275, 58, 56);
				textNumber.setBounds(413, 315, this.textNumber.getWidth(), this.textNumber.getHeight());
				ruleWingScrollPane.setBounds(253, 104, 274, 160);
				wingNextPageBtn.setBounds(508, 493, 19, 20);
				wingLastPageBtn.setBounds(508, 460, 19, 20);
				cultivateBtn.setText("");
				cultivateBtn.setBounds(458, 315, 71, 24);
			}
			pageNumber = 1;
			chosegoods = null;
			chooseGoodsImg.setIcon(null);
			money = new BigDecimal(0);
			changeRule();
		}
		textNumber.setText("0");
		wingNextPageBtn.setVisible(type);
		wingLastPageBtn.setVisible(type);
		ruleWingScrollPane.setVisible(type);
		chooseGoodsImg.setVisible(type);
		cultivateBtn.setVisible(type);
		textNumber.setVisible(type);
		for (int i = 0; i < goodsLab.length; i++) {
			goodsLab[i].setVisible(type);
		}
	}

	// 升星面板控件展示与否
	public void upSatrView(boolean type) {
		if (type) {
			//翅膀皮肤切换 313611232
			if(HuanPiConfig.pifuType==1) {
				for (int i = 0; i < attributeLab.length; i++) {
					attributeLab[i].setBounds(399 + i % 2 * 156, 113 + i / 2 * 22, 64, 14);
				}
				for (int i = 0; i < upStarMaterials.length; i++) {
					upStarMaterials[i].setBounds(357 + i % 5 * 54, 317, 50, 50);
				}
				chooseGoodsImg.setBounds(365, 225, 58, 56);
				numberLab.setBounds(520, 261, numberLab.getWidth(), numberLab.getHeight());
				cultivateBtn.setBounds(580, 261, cultivateBtn.getWidth(), cultivateBtn.getHeight());
				ruleWingScrollPane.setBounds(353, 396, 280, 170);
				cultivateBtn.setText("培养");
			}else{
				for (int i = 0; i < attributeLab.length; i++) {
					attributeLab[i].setBounds(275 + i % 2 * 156 + 21, 45 + i / 2 * 22 + 70, 64, 14);
				}
				for (int i = 0; i < upStarMaterials.length; i++) {
					upStarMaterials[i].setBounds(232 + i % 5 * 51 + 21, 308, 50, 50);
				}
				chooseGoodsImg.setBounds(253, 221, 58, 56);
				numberLab.setBounds(412, 260, this.numberLab.getWidth(), this.numberLab.getHeight());
				ruleWingScrollPane.setBounds(253, 387, 274, 125);
				cultivateBtn.setText("");
				cultivateBtn.setBounds(458, 261, 71, 24);
			}
			numberLab.setText("0");
			money = new BigDecimal(0);
			chooseGoodsImg.setIcon(null);
			chosegoods = null;
			getWingAttribute(1);
			changeRule();
		}
		money = new BigDecimal(0);
		chooseGoodsImg.setVisible(type);
		cultivateBtn.setVisible(type);
		numberLab.setVisible(type);
		ruleWingScrollPane.setVisible(type);
		for (int i = 0; i < attributeLab.length; i++) {
			attributeLab[i].setVisible(type);
		}
		for (int i = 0; i < upStarMaterials.length; i++) {
			upStarMaterials[i].setVisible(type);
		}
	}
	// 品质面板右侧控件展示
	public void qualityViewControl(boolean type) {
		if (type) {
			//翅膀皮肤切换 313611232
			if(HuanPiConfig.pifuType==1) {
				for (int i = 0; i < attributeLab.length; i++) {
					attributeLab[i].setBounds(399 + i % 2 * 156, 174 + i / 2 * 22, 64, 14);
				}
				for (int i = 0; i < qualityLab.length; i++) {
					qualityLab[i].setBounds(383 + i * 156, 111, 55, 53);
				}
				chooseGoodsImg.setBounds(365, 287, 58, 56);
				numberLab.setBounds(520, 325, numberLab.getWidth(), numberLab.getHeight());
				cultivateBtn.setBounds(580, 324, cultivateBtn.getWidth(), cultivateBtn.getHeight());
				ruleWingScrollPane.setBounds(351, 394, 282, 171);
				cultivateBtn.setText("培养");
			}else{
				for (int i = 0; i < attributeLab.length; i++) {
					attributeLab[i].setBounds(275 + i % 2 * 156 + 21, 180 + i / 2 * 22, 64, 14);
				}
				for (int i = 0; i < qualityLab.length; i++) {
					qualityLab[i].setBounds(262 + i * 156, 119, 55, 53);
				}
				chooseGoodsImg.setBounds(253, 284, 58, 56);
				numberLab.setBounds(412, 323, this.numberLab.getWidth(), this.numberLab.getHeight());
				ruleWingScrollPane.setBounds(253, 387, 274, 125);
				cultivateBtn.setText("");
				cultivateBtn.setBounds(458, 324, 71, 24);
			}
			chooseGoodsImg.setIcon(GoodsListFromServerUntil.imgpathAdaptive("cbpzs", 58, 56));
			numberLab.setText("0");
			money = new BigDecimal(0);
			chosegoods = null;
			getGoodsConsumeNumber();
			getWingAttribute(2);
			changeRule();
		}
		for (int i = 0; i < attributeLab.length; i++) {
			attributeLab[i].setVisible(type);
		}
		for (int i = 0; i < qualityLab.length; i++) {
			qualityLab[i].setVisible(type);
		}
		for (int i = 0; i < qualityNowLab.length; i++) {
			qualityNowLab[i].setVisible(type);
		}
		chooseGoodsImg.setVisible(type);
		cultivateBtn.setVisible(type);
		numberLab.setVisible(type);
		ruleWingScrollPane.setVisible(type);
	}

	// 拆分获取翅膀value获取数据
	public String getGoodsValue(String[] values, String type) {
		for (int i = 0; i < values.length; i++) {
			if (values[i].startsWith(type)) {
				return values[i].split("=")[1];
			}
		}
		return null;
	}

	// 重铸面板右侧控件
	public void recastViewControl(boolean type) {
		if (type) {
			//翅膀皮肤切换 313611232
			if(HuanPiConfig.pifuType==1) {
				for (int i = 0; i < recastAttrLab.length; i++) {
					recastAttrLab[i].setBounds(460, 173 + i * 22, 64, 14);
				}
				ruleWingScrollPane.setBounds(353, 395, 281, 171);
				chooseGoodsImg.setBounds(367, 295, 49, 49);
				qualityLab[0].setBounds(459, 112, 55, 53);
				cultivateBtn.setBounds(450, 335, cultivateBtn.getWidth(), cultivateBtn.getHeight());
				cultivateBtn.setText("重铸");
			}else{
				for (int i = 0; i < recastAttrLab.length; i++) {
					recastAttrLab[i].setBounds(368, 121 + i * 22, 64, 14);
				}
				this.ruleWingScrollPane.setBounds(253, 339, 274, 173);
				this.chooseGoodsImg.setBounds(253, 229, 55, 53);
				this.qualityLab[0].setBounds(262, 121, 55, 53);
				cultivateBtn.setBounds(416, 283, 71, 24);
				cultivateBtn.setText("");
			}
			chooseGoodsImg.setIcon(GoodsListFromServerUntil.imgpathAdaptive("cbczs", 49, 49));
			money = new BigDecimal(10000000);
			changeRule();
			getWingRecastAttribute();

		}
		for (int i = 0; i < recastAttrLab.length; i++) {
			recastAttrLab[i].setVisible(type);
		}
		qualityLab[0].setVisible(type);
		cultivateBtn.setVisible(type);
		recastNowAttribute.setVisible(type);
		ruleWingScrollPane.setVisible(type);
		chooseGoodsImg.setVisible(type);
	}

	// 炼化面板右侧控件
	public void refineryViewControl(boolean type) {
		if (type) {
			//翅膀皮肤切换 313611232
			if(HuanPiConfig.pifuType==1) {
				ruleWingScrollPane.setBounds(354, 330, 280, 236);
				numberLab.setBounds(533, 270, numberLab.getWidth(), numberLab.getHeight());
				cultivateBtn.setText("炼化");
				cultivateBtn.setBounds(590,270, cultivateBtn.getWidth(), cultivateBtn.getHeight());
				chooseGoodsImg.setBounds(358, 235, 49, 49);
				chooseGoodsImg.setIcon(GoodsListFromServerUntil.imgpathAdaptive("cblhs", 49, 49));
			}else{
				ruleWingScrollPane.setBounds(253, 349, 274, 163);
				numberLab.setBounds(412, 301, this.numberLab.getWidth(), this.numberLab.getHeight());
				cultivateBtn.setText("");
				cultivateBtn.setBounds(455, 300, 71, 24);
				chooseGoodsImg.setBounds(253, 262, 58, 56);
				chooseGoodsImg.setIcon(GoodsListFromServerUntil.imgpathAdaptive("cblhs", 58, 56));
			}
			money = new BigDecimal(500000);
			numberLab.setText("3");
			changeRule();
			getRefiningAttr();
			refreshwingRefiningLab();

		}
		for (int i = 0; i < nowAttributeLab.length; i++) {
			nowAttributeLab[i].setVisible(type);
		}	
		for (int i = 0; i < wingRefining.length; i++) {
		    wingRefining[i].setVisible(type);
		}	
		cultivateBtn.setVisible(type);
		ruleWingScrollPane.setVisible(type);
		numberLab.setVisible(type);
		chooseGoodsImg.setVisible(type);
		refiningTitle.setVisible(type);
	}

	/**升星面板左侧控件展示与否*/
	public void upStarViewControl(boolean type) {
		for (int i = 0; i < starLab.length; i++) {
			starLab[i].setVisible(type);
		}
	}

	/**界面的属性数据获取*/
	public static int getUpStarData(String DataStr, int starLvl, String qualityAttr) {
		double parseDouble = Double.parseDouble(DataStr);
		if (qualityAttr == null) {
			return 0;
		}
		return (int) (parseDouble * (1 + starLvl * 0.1) * (1 + getQualityAttr(qualityAttr)));
	}

	// 获取品质对应的属性加成
	public static double getQualityAttr(String qualityAttr) {
		switch (qualityAttr) {
		case "把玩":
			return 0;
		case "贴身":
			return 0.2;
		case "珍藏":
			return 0.4;
		case "无价":
			return 0.8;
		case "传世":
			return 1.6;
		case "神迹":
			return 3.2;
		default:
			return -1;
		}
	}

	// 品质界面获取物品消耗的数量
	public void getGoodsConsumeNumber() {
		if (wingGoods == null) {
			return;
		}
		Goodstable goodstable = GoodsListFromServerUntil.getRgid(wingGoods);
		if (goodstable == null) {
			return;
		}
		String[] split = goodstable.getValue().split("\\|");
		String goodsQuality = getGoodsValue(split, "品质");
		switch (goodsQuality) {
		case "把玩":
			numberLab.setText("1");
			qualityNowLab[0].setForeground(getQualityColor(goodsQuality));
			qualityNowLab[1].setForeground(getQualityColor("贴身"));
			qualityNowLab[0].setText(goodsQuality);
			qualityNowLab[1].setText("贴身");
			break;
		case "贴身":
			numberLab.setText("2");
			qualityNowLab[0].setForeground(getQualityColor(goodsQuality));
			qualityNowLab[1].setForeground(getQualityColor("珍藏"));
			qualityNowLab[0].setText(goodsQuality);
			qualityNowLab[1].setText("珍藏");
			break;
		case "珍藏":
			numberLab.setText("4");
			qualityNowLab[0].setForeground(getQualityColor(goodsQuality));
			qualityNowLab[1].setForeground(getQualityColor("无价"));
			qualityNowLab[0].setText(goodsQuality);
			qualityNowLab[1].setText("无价");
			break;
		case "无价":
			qualityNowLab[0].setForeground(getQualityColor(goodsQuality));
			qualityNowLab[1].setForeground(getQualityColor("传世"));
			numberLab.setText("6");
			qualityNowLab[0].setText(goodsQuality);
			qualityNowLab[1].setText("传世");
			break;
		case "传世":
			qualityNowLab[0].setForeground(getQualityColor(goodsQuality));
			qualityNowLab[1].setForeground(getQualityColor("神迹"));
			numberLab.setText("10");
			qualityNowLab[0].setText(goodsQuality);
			qualityNowLab[1].setText("神迹");
			break;
		case "神迹":
			numberLab.setText("0");
			qualityNowLab[0].setForeground(getQualityColor(goodsQuality));
			qualityNowLab[0].setText(goodsQuality);
			qualityNowLab[1].setText("");
			break;
		default:
			break;
		}
		money = new BigDecimal(10000000);
	}

	/** 获取下一个品质名称 */
	public String getQualityName(String name) {
		switch (name) {
		case "把玩":
			return "贴身";
		case "贴身":
			return "珍藏";
		case "珍藏":
			return "无价";
		case "无价":
			return "传世";
		case "传世":
			return "神迹";
		case "神迹":
			return null;
		}
		return null;

	}

	/** 根据品质获取对应翅膀 */
	public String getWingSkin(String name) {
		if (wingGoods == null) {
			return null;
		}
		Goodstable goodstable = GoodsListFromServerUntil.getRgid(wingGoods);
		if (goodstable == null) {
			return null;
		}
		String substring = goodstable.getSkin().substring(0, goodstable.getSkin().length() - 1);
		switch (name) {
		case "把玩":
			return substring + 1;
		case "贴身":
			return substring + 2;
		case "珍藏":
			return substring + 3;
		case "无价":
			return substring + 4;
		case "传世":
			return substring + 5;
		case "神迹":
			return substring + 6;
		}
		return null;
	}

	// 经验转换为等级
	public static int getWingLevel(String exp) {
		int parseInt = Integer.parseInt(exp);
		int i = 1;
		while (true) {
			if (parseInt < i * i * 100) {
				return i - 1;
			}
			i++;
		}
	}

	// 当前等级总经验
	public static BigDecimal getLevelNowExp(int level) {
		return new BigDecimal(level * level * 100);
	}

	// 当前等级当前经验
	public static BigDecimal getLevelLastExp(String exp) {
		return new BigDecimal(exp).subtract(getLevelNowExp(getWingLevel(exp)));
	}

	// 升星界面获取当前翅膀的属性 1是升星 2是品质
	public void getWingAttribute(int type) {
		if (wingGoods == null) {
			return;
		}
		Goodstable goodstable = GoodsListFromServerUntil.getRgid(wingGoods);
		if (goodstable == null) {
			return;
		}
		String[] split = goodstable.getValue().split("\\|");
		int goodsStar = Integer.parseInt(getGoodsValue(split, "星级"));
		int goodsStarUp = 0;
		String goodsQualityUp = null;
		String goodsQuality = getGoodsValue(split, "品质");
		if (type == 1) {
			goodsStarUp = goodsStar + 1;
			goodsQualityUp = goodsQuality;
		} else if (type == 2) {
			goodsStarUp = goodsStar;
			goodsQualityUp = getQualityName(goodsQuality);
			if (getWingSkin(goodsQuality) != null)
				qualityLab[0].setIcon(GoodsListFromServerUntil.imgpathAdaptive(getWingSkin(goodsQuality), 55, 53));
			if (goodsQualityUp != null && getWingSkin(goodsQualityUp) != null) {
				qualityLab[1].setIcon(GoodsListFromServerUntil.imgpathAdaptive(getWingSkin(goodsQualityUp), 55, 53));
			} else {
				qualityLab[1].setIcon(null);
			}
		}
		String intelligence = getGoodsValue(split, "灵性");
		String bone = getGoodsValue(split, "根骨");
		String strength = getGoodsValue(split, "力量");
		String agility = getGoodsValue(split, "敏捷");
		attributeLab[2].setText(intelligence == null ? "0" : "" + getUpStarData(intelligence, goodsStar, goodsQuality));
		attributeLab[0].setText(bone == null ? "0" : "" + getUpStarData(bone, goodsStar, goodsQuality));
		attributeLab[4].setText(strength == null ? "0" : "" + getUpStarData(strength, goodsStar, goodsQuality));
		attributeLab[6].setText(agility == null ? "0" : "" + getUpStarData(agility, goodsStar, goodsQuality));
		if (goodsStarUp > 15 || goodsQualityUp == null) {
			attributeLab[1].setText("");
			attributeLab[3].setText("");
			attributeLab[5].setText("");
			attributeLab[7].setText("");
		} else {
			attributeLab[3].setText(intelligence == null ? "0" : "" + getUpStarData(intelligence, goodsStarUp, goodsQualityUp));
			attributeLab[1].setText(bone == null ? "0" : "" + getUpStarData(bone, goodsStarUp, goodsQualityUp));
			attributeLab[5].setText(strength == null ? "0" : "" + getUpStarData(strength, goodsStarUp, goodsQualityUp));
			attributeLab[7].setText(agility == null ? "0" : "" + getUpStarData(agility, goodsStarUp, goodsQualityUp));
		}
	}

	// 重铸界面获取当前翅膀的属性
	public void getWingRecastAttribute() {
		if (wingGoods == null) {
			return;
		}
		Goodstable goodstable = GoodsListFromServerUntil.getRgid(wingGoods);
		if (goodstable == null) {
			return;
		}
		String[] split = goodstable.getValue().split("\\|");
		String intelligence = getGoodsValue(split, "灵性");
		int goodsStar = Integer.parseInt(getGoodsValue(split, "星级"));
		String goodsQuality = getGoodsValue(split, "品质");
		qualityLab[0].setIcon(GoodsListFromServerUntil.imgpathAdaptive(getWingSkin(goodsQuality), 55, 53));
		recastAttrLab[1].setText(intelligence == null ? "0" : "" + getUpStarData(intelligence, goodsStar, goodsQuality));
		String bone = getGoodsValue(split, "根骨");
		recastAttrLab[0].setText(bone == null ? "0" : "" + getUpStarData(bone, goodsStar, goodsQuality));
		String strength = getGoodsValue(split, "力量");
		recastAttrLab[2].setText(strength == null ? "0" : "" + getUpStarData(strength, goodsStar, goodsQuality));
		String agility = getGoodsValue(split, "敏捷");
		recastAttrLab[3].setText(agility == null ? "0" : "" + getUpStarData(agility, goodsStar, goodsQuality));
	}

	// 获取品质对应的颜色
	public Color getQualityColor(String qualityName) {
		switch (qualityName) {
		case "把玩":
			return UIUtils.COLOR_PLAY;
		case "贴身":
			return UIUtils.COLOR_PERSONAL;
		case "珍藏":
			return UIUtils.COLOR_TREASURE;
		case "无价":
			return UIUtils.COLOR_NONVALENT;
		case "传世":
			return UIUtils.COLOR_CHENS;
		case "神迹":
			return UIUtils.COLOR_SIGN;
		default:
			return null;
		}
	}

	// 获取品质对应的颜色
	public static String getQualityColorOx(String qualityName) {
		switch (qualityName) {
		case "把玩":
			return "#c29BF6B";
		case "贴身":
			return "#c01FBF9";
		case "珍藏":
			return "#cEFEE0C";
		case "无价":
			return "#cDB0ACD";
		case "传世":
			return "#cF35E01";
		case "神迹":
			return "#cFB0001";
		default:
			return null;
		}
	}

	// //画出当前选择的翅膀
	public void changeChooseWingGoods(Goodstable goodstable, int type) {
		wingGoods = goodstable.getRgid();
		changRightType(rightType);
		wingGoodsType = type;
		if (wingGoods == null) {
			return;
		}
		// MouseListener[] mouseListeners = wingMinImg.getMouseListeners();
		// ChooseGoodsMouseListener mouse = (ChooseGoodsMouseListener)
		// mouseListeners[0];
		wingMinImg.setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(), 60, 60));
		// wingMaxImg.setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),
		// 120, 120));
		// 品质=xxx|星级=xxx|经验=xxx|颜色=xxx|...........................
		String[] values = goodstable.getValue().split("\\|");
		for (int i = 0; i < values.length; i++) {
			String[] split = values[i].split("=");
			switch (split[0]) {
			case "品质":
				wingQuality.setForeground(getQualityColor(split[1]));
				wingQuality.setText(split[0] + ":" + split[1]);
				break;
			case "星级":
				wingStarLevel.setText(split[0] + ":" + split[1] + "/15");
				for (int j = 0; j < starLab.length; j++) {
					if (j <= (Integer.parseInt(split[1]) - 1)) {
						starLab[j].setIcon(CutButtonImage.getImage("img/xy2uiimg/收藏w28px,h28px.png", 20, 20));
					} else {
						starLab[j].setIcon(CutButtonImage.getImage("img/xy2uiimg/收藏(未)w28px,h28px.png", 20, 20));
					}
				}
				break;
			case "经验":
				wingLevel.setText("等级:" + getWingLevel(split[1]));
				int divide = getLevelLastExp(split[1])
						.multiply(new BigDecimal(106))
						.divide(getLevelNowExp(getWingLevel(split[1]) + 1).subtract(getLevelNowExp(getWingLevel(split[1]))), 2,
								BigDecimal.ROUND_HALF_UP).intValue();
				experience.setIcon(CutButtonImage.getImage("inkImg/background/S22.png", divide == 0 ? 1 : divide, 10));

				break;
			// case "颜色":
			///
			// break;
			default:
				break;
			}
		}
	}

	// 获取当前炼化的属性
	public void getRefiningAttr() {
		if (wingGoods == null) {
			return;
		}
		Goodstable goodstable = GoodsListFromServerUntil.getRgid(wingGoods);
		if (goodstable == null) {
			return;
		}
		// 炼化属性&xxx=xxx&xxx=xxx&特技=技能id=技能id
		String value = AccessSuitMsgUntil.getExtra(goodstable.getValue(), "炼化属性");
		if (value == null || value.equals("")) {
			return;
		}
		String[] split = value.split("&");

		int num = 1;
		for (int i = 0; i < nowAttributeLab.length; i += 2) {
			if ((split.length - 1) >= num) {
				if (!split[num].startsWith("特技")) {
					nowAttributeLab[i].setText(split[num].split("=")[0]);
					nowAttributeLab[i + 1].setText(split[num].split("=")[1]);
					num++;
				}
			} else {
				nowAttributeLab[i].setText("");
				nowAttributeLab[i + 1].setText("");
			}
		}
	}

	/** 获取锁定值 */
	public int getlock() {
		int lock = 0;
		int size = 0;
		for (int i = 0; i < wingRefiningType.length; i++) {
			if (wingRefiningType[i]) {
				lock += Math.pow(10, i);
				size++;
			}
		}
		return lock * 10 + size;
	}

	// 炼化花费金额
	public int getRefiningMoney(int num) {
		switch (num) {
		case 1:
			return 1000;
		case 2:
			return 3000;
		case 3:
			return 6000;
		default:
			return 0;
		}
	}

	/** 炼化刷新勾选框 */
	public void refreshwingRefiningLab() {
		for (int i = 0; i < wingRefiningType.length; i++) {
			if (wingRefiningType[i]) {
				for (int j = 0; j < i; j++) {
					if (!wingRefiningType[j]) {
						wingRefiningType[j] = wingRefiningType[i];
						wingRefining[j].setIcon(CutButtonImage.getImage("img/xy2uiimg/showjadesuit.png", 15, 15));
						wingRefining[i].setIcon(null);
						wingRefiningType[i] = false;
					}
				}
			}
		}
	}

	private ImageIcon iconBack;
	private ImageIcon iconBackLeft;
	private int leftType = -1; // 左侧面板更换标识 2升级面板
	private ImageIcon iconBackRight;
	private int rightType = 1; // 右边面板展示标识

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if (iconBack == null) {
			iconBack = new ImageIcon("inkImg/background/S75.png");
		}
		if (iconBackLeft == null) {
			iconBackLeft = new ImageIcon("inkImg/background/S76.png");
		}
		//皮肤切换 313611232
		if(HuanPiConfig.pifuType==1){
			g.drawImage(iconBack.getImage(), 0, 0, 695, 598, this);
			g.drawImage(iconBackLeft.getImage(), 57, 85, iconBackLeft.getIconWidth(), iconBackLeft.getIconHeight(), this);
			if (iconBackRight != null) {
				g.drawImage(iconBackRight.getImage(), 350, 85, 281, 480, this);
			}
			if (rightType == 2) {
				Util.drawMoney(g, 520, 318);
				if (money != null)
					Util.drawPrice(g, money, 520, 339);
				GoodsListFromServerUntil.getUpgrade(g, this, 360, 403);
			} else if (rightType == 3) {
				Util.drawMoney(g, 520, 234);
				if (money != null)
					Util.drawPrice(g, money, 520, 255);
				GoodsListFromServerUntil.getGoodsUpStar(g, this, 357, 317);
			} else if (rightType == 4) {
				Util.drawMoney(g, 520, 297);
				if (money != null)
					Util.drawPrice(g, money, 520, 317);
				GoodsListFromServerUntil.getQualityGoods(g, this, 366, 288);
			} else if (rightType == 5) {
				GoodsListFromServerUntil.drawWingImg(g, this, 360, 92);
			} else if (rightType == 6) {
				Util.drawMoney(g, 517, 307);
				if (money != null)
					Util.drawPrice(g, money, 517, 327);
				GoodsListFromServerUntil.getRecastGoods(g, this, 367, 295);
			} else if (rightType == 7) {
				Util.drawMoney(g, 533, 239);
				if (money != null)
					Util.drawPrice(g, money, 533, 259);
				GoodsListFromServerUntil.getRefiningGoods(g, this, 355, 232);
			}

			if (wingGoods != null) {
				Goodstable goodstable = GoodsListFromServerUntil.getRgid(wingGoods);
				if (goodstable == null) {
					return;
				}
				Sprite sprite = SpriteFactory.Prepare(GetTcpPath.getMouseTcp("tx/" + goodstable.getSkin() + "1"));
				if (sprite != null) {
					sprite.updateToTime(ImageMixDeal.userimg.getTime(),4);
					sprite.draw(g, 50 + 21 + 60, 180 + 70 + 140);
				}
			}
		}else{
			g.drawImage(iconBack.getImage(), 0, 0, 561, 537, this);
			g.drawImage(iconBackLeft.getImage(), 23, 85, iconBackLeft.getIconWidth(), iconBackLeft.getIconHeight(), this);
			if (iconBackRight != null) {
				g.drawImage(iconBackRight.getImage(), 251, 85, 278, 431, this);
			}
			if (rightType == 2) {
				Util.drawMoney(g, 413, 288);
				if (money != null)
					Util.drawPrice(g, money, 413, 308);
				GoodsListFromServerUntil.getUpgrade(g, this, 255, 363);
			} else if (rightType == 3) {
				Util.drawMoney(g, 413, 233);
				if (money != null)
					Util.drawPrice(g, money, 413, 254);
				GoodsListFromServerUntil.getGoodsUpStar(g, this, 255, 311);
			} else if (rightType == 4) {
				Util.drawMoney(g, 413, 297);
				if (money != null)
					Util.drawPrice(g, money, 413, 317);
				GoodsListFromServerUntil.getQualityGoods(g, this, 255, 287);
			} else if (rightType == 5) {
				GoodsListFromServerUntil.drawWingImg(g, this, 265, 100);
			} else if (rightType == 6) {
				Util.drawMoney(g, 396, 251);
				if (money != null)
					Util.drawPrice(g, money, 396, 271);
				GoodsListFromServerUntil.getRecastGoods(g, this, 255, 232);
			} else if (rightType == 7) {
				Util.drawMoney(g, 416, 274);
				if (money != null)
					Util.drawPrice(g, money, 416, 294);
				GoodsListFromServerUntil.getRefiningGoods(g, this, 255, 265);
			}
			if (wingGoods != null) {
				Goodstable goodstable = GoodsListFromServerUntil.getRgid(wingGoods);
				if (goodstable == null) {
					return;
				}
				Sprite sprite = SpriteFactory.Prepare(GetTcpPath.getMouseTcp("tx/" + goodstable.getSkin() + "1"));
				if (sprite != null) {
					sprite.updateToTime(ImageMixDeal.userimg.getTime(),4);
					sprite.draw(g, 131, 390);
				}
			}
		}



		

	}

	public WingBtn getWingMenuBtn() {
		if (wingMenuBtn == null) {
			wingMenuBtn = new WingBtn("inkImg/button/B163.png", 1, 1, this);
			wingMenuBtn.setOpaque(false);
			wingMenuBtn.setBounds(58, 30, 100, 35);
		}
		return wingMenuBtn;
	}

	public void setWingMenuBtn(WingBtn wingMenuBtn) {
		this.wingMenuBtn = wingMenuBtn;
	}

	public WingBtn getUpgradeBtn() {
		if (upgradeBtn == null) {
			upgradeBtn = new WingBtn("inkImg/button/B170.png", 1,  2, this);
			upgradeBtn.setOpaque(false);
			upgradeBtn.setBounds(158 , 30, 100, 35);
		}
		return upgradeBtn;
	}

	public void setUpgradeBtn(WingBtn upgradeBtn) {
		this.upgradeBtn = upgradeBtn;
	}

	public WingBtn getAmtyuranusBtn() {
		if (amtyuranusBtn == null) {
			amtyuranusBtn = new WingBtn("inkImg/button/B171.png", 1, 3, this);
			amtyuranusBtn.setOpaque(false);
			amtyuranusBtn.setBounds(258, 30, 100, 35);
		}
		return amtyuranusBtn;
	}

	public void setAmtyuranusBtn(WingBtn amtyuranusBtn) {
		this.amtyuranusBtn = amtyuranusBtn;
	}

	public WingBtn getQualityBtn() {
		if (qualityBtn == null) {
			qualityBtn = new WingBtn("inkImg/button/B172.png", 1, 4, this);
			qualityBtn.setOpaque(false);
			qualityBtn.setBounds(358, 30, 100, 35);
		}
		return qualityBtn;
	}

	public void setQualityBtn(WingBtn qualityBtn) {
		this.qualityBtn = qualityBtn;
	}
	public JLabel getChooseWingLab() {
		if (this.chooseWingLab == null) {
			this.chooseWingLab = new JLabel("选择翅膀");
			this.chooseWingLab.setFont(UIUtils.TEXT_HY16);
			this.chooseWingLab.setForeground(UIUtils.COLOR_Wing1);
			this.chooseWingLab.setBounds(86, 107, 100, 18);
			this.chooseWingLab.setHorizontalAlignment(0);
		}

		return this.chooseWingLab;
	}
	public WingBtn getRecastMenuBtn() {
		if (recastMenuBtn == null) {
			recastMenuBtn = new WingBtn("inkImg/button/B173.png", 1,  5, this);
			recastMenuBtn.setOpaque(false);
			recastMenuBtn.setBounds(458, 30, 100, 35);
		}
		return recastMenuBtn;
	}

	public void setRecastMenuBtn(WingBtn recastBtn) {
		this.recastMenuBtn = recastBtn;
	}

	public WingBtn getRefineryMenuBtn() {
		if (refineryMenuBtn == null) {
			refineryMenuBtn = new WingBtn("inkImg/button/B174.png", 1, 6, this);
			refineryMenuBtn.setOpaque(false);
			refineryMenuBtn.setBounds(558, 30, 100, 35);
		}
		return refineryMenuBtn;
	}

	public void setRefineryMenuBtn(WingBtn refineryMenuBtn) {
		this.refineryMenuBtn = refineryMenuBtn;
	}

	public ImageIcon getIconBack() {
		return iconBack;
	}

	public void setIconBack(ImageIcon iconBack) {
		this.iconBack = iconBack;
	}

	public JLabel getWingMinImg() {
		if (wingMinImg == null) {
			wingMinImg = new JLabel();
			wingMinImg.setOpaque(false);
			wingMinImg.setBounds(109, 140, 60, 60);
			wingMinImg.addMouseListener(new ChooseWingGoodsMouseListener(this));
		}
		return wingMinImg;
	}

	public void setWingMinImg(JLabel wingMinImg) {
		this.wingMinImg = wingMinImg;
	}

	public WingBtn getLeftBtn() {
		if (leftBtn == null) {
			leftBtn = new WingBtn("inkImg/button/B175.png", 1,  10, this);
			leftBtn.setBounds(71, 130, 16, 82);
		}
		return leftBtn;
	}

	public void setLeftBtn(WingBtn leftBtn) {

		this.leftBtn = leftBtn;
	}

	public WingBtn getRightBtn() {
		if (rightBtn == null) {
			rightBtn = new WingBtn("inkImg/button/B176.png", 1,  11, this);
			rightBtn.setBounds(298, 130, 16, 82);
		}
		return rightBtn;
	}

	public void setRightBtn(WingBtn rightBtn) {
		this.rightBtn = rightBtn;
	}

	public JLabel getWingLevel() {
		if (wingLevel == null) {
			wingLevel = new JLabel("等级:0");
			wingLevel.setFont(UIUtils.TEXT_FONT1);
			wingLevel.setForeground(Color.white);
			wingLevel.setBounds(180, 140, 80, 20);
			wingLevel.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return wingLevel;
	}

	public void setWingLevel(JLabel wingLevel) {
		this.wingLevel = wingLevel;
	}

	public JLabel getWingQuality() {
		if (wingQuality == null) {
			wingQuality = new JLabel("品质:把玩");
			wingQuality.setFont(UIUtils.TEXT_FONT1);
			wingQuality.setForeground(UIUtils.COLOR_PLAY);
			wingQuality.setBounds(180, 162, 80, 20);
			wingQuality.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return wingQuality;
	}

	public void setWingQuality(JLabel wingQuality) {
		this.wingQuality = wingQuality;
	}

	public JLabel getWingStarLevel() {
		if (wingStarLevel == null) {
			wingStarLevel = new JLabel("星级:0/15");
			wingStarLevel.setFont(UIUtils.TEXT_FONT1);
			wingStarLevel.setForeground(Color.yellow);
			wingStarLevel.setBounds(180, 184, 80, 20);
			wingStarLevel.setHorizontalAlignment(SwingConstants.CENTER);
		}
		return wingStarLevel;
	}

	public void setWingStarLevel(JLabel wingStarLevel) {
		this.wingStarLevel = wingStarLevel;
	}

	public JLabel getExperience() {
		if (experience == null) {
			experience = new JLabel();
			experience.setBounds(168, 216, 98, 14);
			experience.setOpaque(false);

		}
		return experience;
	}

	public void setExperience(JLabel experience) {
		this.experience = experience;
	}

	public ImageIcon getIconBackLeft() {
		return iconBackLeft;
	}

	public void setIconBackLeft(ImageIcon iconBackLeft) {
		this.iconBackLeft = iconBackLeft;
	}

	public int getLeftType() {
		return leftType;
	}

	public void setLeftType(int leftType) {
		this.leftType = leftType;
	}
 
//	175 5012
	public JLabel[] getStarLab() {
		if (starLab == null) {
			starLab = new JLabel[15];
			for (int i = 0; i < starLab.length; i++) {
				starLab[i] = new JLabel();
				starLab[i].setBounds(130 + i % 5 * 25, 460 + i / 5 * 25, 20, 20);
				starLab[i].setIcon(CutButtonImage.getImage("img/xy2uiimg/收藏(未)w28px,h28px.png", 20, 20));
				this.add(starLab[i]);
			}
		}
		return starLab;
	}

	public void setStarLab(JLabel[] starLab) {
		this.starLab = starLab;
	}

	public ImageIcon getIconBackRight() {
		return iconBackRight;
	}

	public void setIconBackRight(ImageIcon iconBackRight) {
		this.iconBackRight = iconBackRight;
	}

	public JLabel[] getNowAttributeLab() {
		if (nowAttributeLab == null) {
			nowAttributeLab = new JLabel[8];
			for (int i = 0; i < nowAttributeLab.length; i++) {
				nowAttributeLab[i] = new JLabel();
				nowAttributeLab[i].setBounds(366 + i % 2 * 131, 114+i/2*22,  i % 2 ==0?127:65, 20);
				nowAttributeLab[i].setForeground(Color.white);
				nowAttributeLab[i].setFont(UIUtils.TEXT_FONT1);
				this.add(nowAttributeLab[i]);
			}
		}
		return nowAttributeLab;
	}

	public void setNowAttributeLab(JLabel[] nowAttributeLab) {
		this.nowAttributeLab = nowAttributeLab;
	}

	public JScrollPane getRuleWingScrollPane() {
		if (ruleWingScrollPane == null) {
			ruleWingScrollPane = new JScrollPane();
			ruleWingScrollPane.getVerticalScrollBar().setUI(new SrcollPanelUI());
			ruleWingScrollPane.setOpaque(false);
			ruleWingScrollPane.getViewport().setOpaque(false);
			ruleWingScrollPane.setBorder(BorderFactory.createEmptyBorder());
			ruleWingScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
			ruleWingScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			ruleWingScrollPane.setBounds(232 + 21, 290 + 70, 274, 153);
		}
		return ruleWingScrollPane;
	}

	public void setRuleWingScrollPane(JScrollPane ruleWingScrollPane) {
		this.ruleWingScrollPane = ruleWingScrollPane;
	}

	public int getRightType() {
		return rightType;
	}

	public void setRightType(int rightType) {
		this.rightType = rightType;
	}

	public JLabel getChooseGoodsImg() {
		if (chooseGoodsImg == null) {
			chooseGoodsImg = new JLabel();
			chooseGoodsImg.setBounds(253, 205 + 70, 58, 56);
			chooseGoodsImg.addMouseListener(new ChooseGoodsMouseListener(this));
		}
		return chooseGoodsImg;
	}

	public void setChooseGoodsImg(JLabel chooseGoodsImg) {
		this.chooseGoodsImg = chooseGoodsImg;
	}

	public JTextField getTextNumber() {
		if (textNumber == null) {
			textNumber = new JTextField("0");
			textNumber.setFont(UIUtils.TEXT_FONT1);
			textNumber.setOpaque(false);
			textNumber.setBorder(null);
			textNumber.setCaretColor(Color.white);
			textNumber.setForeground(Color.white);
			textNumber.setBounds(232 + 160 + 21, 185 + 60 + 70, 35, 17);
			textNumber.getDocument().addDocumentListener(new DocumentListener() {
				@Override
				public void removeUpdate(DocumentEvent e) {
					String s = textNumber.getText();
					try {
						int sum = Integer.parseInt(s);
						long price = Long.parseLong("10000000");
						// labTotalsum.setText(price*sum+"");
						money = new BigDecimal((price * sum));
					} catch (NumberFormatException e1) {
					}
				}

				@Override
				public void insertUpdate(DocumentEvent e) {
					String s = textNumber.getText();
					try {
						int sum = Integer.parseInt(s);
						long price = Long.parseLong("10000000");
						// labTotalsum.setText(price*sum+"");
						money = new BigDecimal((price * sum));
					} catch (NumberFormatException e1) {
					}

				}

				@Override
				public void changedUpdate(DocumentEvent e) {
				}
			});
			// 限制输入内容为数字切数字不大于100
			textNumber.addKeyListener(new KeyListener() {
				@Override
				public void keyTyped(KeyEvent e) {
					int charstr = e.getKeyChar();
					String str = textNumber.getText();
					if (str.length() == 0) {
						textNumber.setText(0 + "");
					}

					// control the value between 0 and 9
					if (charstr < KeyEvent.VK_0 || charstr > KeyEvent.VK_9) {
						e.consume();
					}
					if (str.length() == 1) {
						if (str.equals("0")) {
							textNumber.setText("");
						}
					}
					if (str.length() > 0) {
						if (str.length() > 1) {
							if (str.length() > 2) {
								e.consume();
								textNumber.setText(999 + "");
								int sum = Integer.parseInt(textNumber.getText());
								long price = Long.parseLong("10000000");
								// labTotalsum.setText(price*sum+"");
								money = new BigDecimal((price * sum));
							}
						}
					}
				}

				@Override
				public void keyPressed(KeyEvent e) {
				}

				@Override
				public void keyReleased(KeyEvent e) {
				}
			});
		}
		return textNumber;
	}

	public void setTextNumber(JTextField textNumber) {
		this.textNumber = textNumber;
	}

	public BigDecimal getMoney() {
		return money;
	}

	public void setMoney(BigDecimal money) {
		this.money = money;
	}

	public WingBtn getCultivateBtn() {
		if (cultivateBtn == null) {
			cultivateBtn = new WingBtn("inkImg/button/B59.png", 1,"培养",  18, this);
			cultivateBtn.setBounds(580, 345, 68, 26);
			cultivateBtn.setOpaque(false);
		}
		return cultivateBtn;
	}

	public void setCultivateBtn(WingBtn cultivateBtn) {
		this.cultivateBtn = cultivateBtn;
	}

	public JLabel[] getGoodsLab() {
		if (goodsLab == null) {
			goodsLab = new JLabel[15];
			for (int i = 0; i < goodsLab.length; i++) {
				goodsLab[i] = new JLabel();
				// goodsLab[i].setOpaque(false);
				goodsLab[i].setBounds(350 + i % 5 * 52, 396 + i / 5 * 52, 52, 52);
				goodsLab[i].addMouseListener(new UpgradeGoodsMouseListener(i, this));
				this.add(goodsLab[i]);
			}
		}
		return goodsLab;
	}

	public void setGoodsLab(JLabel[] goodsLab) {
		this.goodsLab = goodsLab;
	}

	public JLabel[] getAttributeLab() {
		if (attributeLab == null) {
			attributeLab = new JLabel[8];
			for (int i = 0; i < attributeLab.length; i++) {
				attributeLab[i] = new JLabel();
				attributeLab[i].setBounds(45 + 230 + i % 2 * 156 + 21, 30 + 15 + i / 2 * 22 + 70, 64, 14);
				attributeLab[i].setOpaque(false);
				attributeLab[i].setHorizontalAlignment(SwingConstants.RIGHT);
				attributeLab[i].setFont(UIUtils.TEXT_FONT1);
				attributeLab[i].setForeground(Color.white);
				this.add(attributeLab[i]);
			}
		}
		return attributeLab;
	}

	public void setAttributeLab(JLabel[] attributeLab) {
		this.attributeLab = attributeLab;
	}

	public JLabel[] getUpStarMaterials() {
		if (upStarMaterials == null) {
			upStarMaterials = new JLabel[5];
			for (int i = 0; i < upStarMaterials.length; i++) {
				upStarMaterials[i] = new JLabel();
				upStarMaterials[i].setOpaque(false);
				upStarMaterials[i].setBounds(253 + i % 5 * 51, 308, 50, 50);
				upStarMaterials[i].addMouseListener(new WingUpStarMouseListener(i, this));
				this.add(upStarMaterials[i]);
			}

		}
		return upStarMaterials;
	}

	public void setUpStarMaterials(JLabel[] upStarMaterials) {
		this.upStarMaterials = upStarMaterials;
	}

	public JLabel[] getQualityLab() {
		if (qualityLab == null) {
			qualityLab = new JLabel[2];
			for (int i = 0; i < qualityLab.length; i++) {
				qualityLab[i] = new JLabel();
				qualityLab[i].setBounds(262 + i * 156, 119, 55, 53);
				qualityLab[i].setOpaque(false);
				qualityLab[i].setVisible(false);
				this.add(qualityLab[i]);
			}
		}
		return qualityLab;
	}

	public void setQualityLab(JLabel[] qualityLab) {
		this.qualityLab = qualityLab;
	}

	public JLabel[] getWingLab() {
		if (wingLab == null) {
			wingLab = new JLabel[25];
			for (int i = 0; i < wingLab.length; i++) {
				wingLab[i] = new JLabel();
				wingLab[i].setBounds(360 + i % 5 * 51, 92 + i / 5 * 51, 50, 50);
				wingLab[i].addMouseListener(new WingGoodsListMouseLitener(i, this));
				this.add(wingLab[i]);
			}
		}
		return wingLab;
	}

	public void setWingLab(JLabel[] wingLab) {
		this.wingLab = wingLab;
	}

	public JLabel[] getRecastAttrLab() {
		if (recastAttrLab == null) {
			recastAttrLab = new JLabel[4];
			for (int i = 0; i < recastAttrLab.length; i++) {
				recastAttrLab[i] = new JLabel();
				recastAttrLab[i].setBounds(368, 121 + i * 22, 64, 14);
				recastAttrLab[i].setOpaque(false);
				recastAttrLab[i].setFont(UIUtils.TEXT_FONT1);
				recastAttrLab[i].setForeground(Color.white);
				recastAttrLab[i].setHorizontalAlignment(SwingConstants.RIGHT);
				this.add(recastAttrLab[i]);
			}
		}
		return recastAttrLab;
	}

	public void setRecastAttrLab(JLabel[] recastAttrLab) {
		this.recastAttrLab = recastAttrLab;
	}

	public JLabel getRecastNowAttribute() {
		if (recastNowAttribute == null) {
			recastNowAttribute = new JLabel();
			recastNowAttribute.setBounds(262, 121, 55, 53);
			recastNowAttribute.setOpaque(false);
			this.add(recastNowAttribute);
		}
		return recastNowAttribute;
	}

	public void setRecastNowAttribute(JLabel recastNowAttribute) {
		this.recastNowAttribute = recastNowAttribute;
	}

//	public WingBtn getRecastBtn() {
//		if (recastBtn == null) {
//			recastBtn = new WingBtn("img/wing/按钮_重铸_w71,h72.png", 1,  19, this);
//			recastBtn.setBounds(450, 335, 71, 24);
//			this.add(recastBtn);
//		}
//		return recastBtn;
//	}
//	public void setRecastBtn(WingBtn recastBtn) {
//		this.recastBtn = recastBtn;
//	}

	public WingBtn getWingNextPageBtn() {
		if (wingNextPageBtn == null) {
			wingNextPageBtn = new WingBtn("inkImg/button/8.png", 1,  21, this);
			wingNextPageBtn.setBounds(520, 283 + 25, 18, 18);
			this.add(wingNextPageBtn);
		}
		return wingNextPageBtn;
	}

	public void setWingNextPageBtn(WingBtn wingNextPageBtn) {
		this.wingNextPageBtn = wingNextPageBtn;
	}

	public WingBtn getWingLastPageBtn() {
		if (wingLastPageBtn == null) {
			wingLastPageBtn = new WingBtn("inkImg/button/7.png", 1,  22, this);
			wingLastPageBtn.setBounds(520, 283, 18, 18);
			this.add(wingLastPageBtn);
		}
		return wingLastPageBtn;
	}

	public void setWingLastPageBtn(WingBtn wingLastPageBtn) {
		this.wingLastPageBtn = wingLastPageBtn;
	}

	public int getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(int pageNumber) {
		this.pageNumber = pageNumber;
	}

	public JLabel getNumberLab() {
		if (numberLab == null) {
			numberLab = new JLabel();
			numberLab.setBounds(412, 315, 36, 16);
			// numberLab.setOpaque(false);
			numberLab.setForeground(Color.white);
			numberLab.setVisible(false);
			this.add(numberLab);

		}
		return numberLab;
	}

	public void setNumberLab(JLabel numberLab) {
		this.numberLab = numberLab;
	}

	public BigDecimal getWingGoods() {
		return wingGoods;
	}

	public void setWingGoods(BigDecimal wingGoods) {
		this.wingGoods = wingGoods;
	}

	public Goodstable getChosegoods() {
		return chosegoods;
	}

	public void setChosegoods(Goodstable chosegoods) {
		this.chosegoods = chosegoods;
	}

	public JLabel[] getQualityNowLab() {
		if (qualityNowLab == null) {
			qualityNowLab = new JLabel[2];
			for (int i = 0; i < qualityNowLab.length; i++) {
				qualityNowLab[i] = new JLabel();
				qualityNowLab[i].setBounds(432 + i * 159, 119, 46, 18);
				qualityNowLab[i].setFont(UIUtils.TEXT_FONT1);
				qualityNowLab[i].setForeground(Color.white);
				qualityNowLab[i].setHorizontalAlignment(SwingConstants.CENTER);
				this.add(qualityNowLab[i]);
			}
		}
		return qualityNowLab;
	}

	public void setQualityNowLab(JLabel[] qualityNowLab) {
		this.qualityNowLab = qualityNowLab;
	}

	public int getWingGoodsType() {
		return wingGoodsType;
	}

	public void setWingGoodsType(int wingGoodsType) {
		this.wingGoodsType = wingGoodsType;
	}

	public JLabel[] getWingRefining() {
		if (wingRefining == null) {
			wingRefining = new JLabel[4];
			for (int i = 0; i < wingRefining.length; i++) {
				wingRefining[i] = new JLabel();
				wingRefining[i].setBounds(474, 115 + i * 22, 15, 15);
				wingRefining[i].addMouseListener(new ChooseRefiningCheckboxMouseListener(i, this));
				this.add(wingRefining[i]);
			}
		}
		return wingRefining;
	}

	public void setWingRefining(JLabel[] wingRefining) {
		this.wingRefining = wingRefining;
	}

	public boolean[] getWingRefiningType() {
		if (wingRefiningType == null) {
			wingRefiningType = new boolean[4];
			for (int i = 0; i < wingRefiningType.length; i++) {
				wingRefiningType[i] = false;
			}
		}
		return wingRefiningType;
	}

	public void setWingRefiningType(boolean[] wingRefiningType) {
		this.wingRefiningType = wingRefiningType;
	}

	public JLabel getRefiningTitle() {
		if (refiningTitle == null) {
			refiningTitle = new JLabel();
			refiningTitle.setBounds(351, 210, 278, 20);
//			refiningTitle.setOpaque(true);
			refiningTitle.setFont(UIUtils.TEXT_FONT1);
			refiningTitle.setForeground(Color.BLACK);
			this.add(refiningTitle);
		}
		return refiningTitle;
	}

	public void setRefiningTitle(JLabel refiningTitle) {
		this.refiningTitle = refiningTitle;
	}

	public FormsOnOffBtn getOffBtn() {
		return offBtn;
	}

	public void setOffBtn(FormsOnOffBtn offBtn) {
		this.offBtn = offBtn;
	}
}
