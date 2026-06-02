package org.come.until;

import java.util.ArrayList;
import java.util.List;

import org.come.model.Eshop;

/**
 * @author 黄建彬
 * @date : 2017年12月13日 下午12:02:06
 * 
 * 
 *       区分在线商城的种类
 */
public class DeviceEshopUntil {
	//商城面板的
	private static List<Eshop> shopingMenuSkillJpanel = new ArrayList<Eshop>();// 在线商城技能商品面板
	private static List<Eshop> shopingMenuTreasures = new ArrayList<Eshop>();// 在线商品珍品商品面板
	private static List<Eshop> shopingMenuAccessoriesJpanel = new ArrayList<Eshop>();// 在线商城配饰面板
	private static List<Eshop> shopingMenuFairyDeviceJpanel = new ArrayList<Eshop>();// 在线商城仙器面板
	private static List<Eshop> shopingMenuGodBeastJpanel = new ArrayList<Eshop>();;// 神兽商城
	private static List<Eshop> shopingMenuPreferentialTreatmentJpanel = new ArrayList<Eshop>();// 在线商城优惠面板

	//商城新增加
	private static List<Eshop> shopingMenuRecommendJpanel = new ArrayList<Eshop>();// 推荐商城
	private static List<Eshop> shopingMenuNewJpanel = new ArrayList<Eshop>();// 上新商城
	private static List<Eshop> shopingMenuDiscountJpanel = new ArrayList<Eshop>();// 折扣商城
	private static List<Eshop> shopingMenuPharmaceuticalsJpanel = new ArrayList<Eshop>();// 药品商城
	private static List<Eshop> shopingMenuTreasureJpanel = new ArrayList<Eshop>();// 宝鉴商城
	//商城新增加

	//商城新增加
	private static List<Eshop> shopingMenuFlyJpanel = new ArrayList<Eshop>();// 推荐面板
	private static List<Eshop> shopingMenuFlyMaterialJpanel = new ArrayList<Eshop>();// 新品面板

    //多宝阁面板的
	private static List<Eshop> shopingTX = new ArrayList<Eshop>();// 特效面板
	private static List<Eshop> shopingZS = new ArrayList<Eshop>();// 装饰品面板
	private static List<Eshop> shopingZJ = new ArrayList<Eshop>();// 足迹面板
	public static void initEshopUntil(List<Eshop> eshopGoodsTable) {
		for (int i = 0; i < eshopGoodsTable.size(); i++) {
			Eshop eshop=eshopGoodsTable.get(i);
			if (!eshop.getEshoptype().equals("")) {
				int a = Integer.valueOf(eshop.getEshoptype());
				switch (a) {
				case 0:
					shopingMenuTreasures.add(eshop);
					break;
				case 1:
					shopingMenuSkillJpanel.add(eshop);
					break;
				case 2:
					shopingMenuGodBeastJpanel.add(eshop);
					break;
				case 3:
					shopingMenuFairyDeviceJpanel.add(eshop);
					break;
				case 4:
					shopingMenuAccessoriesJpanel.add(eshop);
					break;
				case 5:
					shopingMenuPreferentialTreatmentJpanel.add(eshop);
					break;
				case 11:
					shopingTX.add(eshop);
					break;
				case 12:
					shopingZS.add(eshop);
					break;
				case 13:
					shopingZJ.add(eshop);
					break;
				case 20:
					shopingMenuFlyJpanel.add(eshop);
					break;
				case 21:
					shopingMenuFlyMaterialJpanel.add(eshop);
					break;
				case 30:
					shopingMenuRecommendJpanel.add(eshop);
					break;
				case 31:
					shopingMenuNewJpanel.add(eshop);
					break;
				case 32:
					shopingMenuDiscountJpanel.add(eshop);
					break;
				case 33:
					shopingMenuPharmaceuticalsJpanel.add(eshop);
					break;
				case 34:
					shopingMenuTreasureJpanel.add(eshop);
					break;
				}
			}
		}
	}

	public static void clear() {
		DeviceEshopUntil.shopingMenuTreasures.clear();
		DeviceEshopUntil.shopingMenuSkillJpanel.clear();
		DeviceEshopUntil.shopingMenuGodBeastJpanel.clear();
		DeviceEshopUntil.shopingMenuFairyDeviceJpanel.clear();
		DeviceEshopUntil.shopingMenuAccessoriesJpanel.clear();
		DeviceEshopUntil.shopingMenuPreferentialTreatmentJpanel.clear();
		DeviceEshopUntil.shopingTX.clear();
		DeviceEshopUntil.shopingZS.clear();
		DeviceEshopUntil.shopingZJ.clear();
	}
	public static List<Eshop> getShopingMenuSkillJpanel() {
		return shopingMenuSkillJpanel;
	}
	public static void setShopingMenuSkillJpanel(
			List<Eshop> shopingMenuSkillJpanel) {
		DeviceEshopUntil.shopingMenuSkillJpanel = shopingMenuSkillJpanel;
	}
	public static List<Eshop> getShopingMenuTreasures() {
		return shopingMenuTreasures;
	}
	public static void setShopingMenuTreasures(List<Eshop> shopingMenuTreasures) {
		DeviceEshopUntil.shopingMenuTreasures = shopingMenuTreasures;
	}
	public static List<Eshop> getShopingMenuAccessoriesJpanel() {
		return shopingMenuAccessoriesJpanel;
	}
	public static void setShopingMenuAccessoriesJpanel(
			List<Eshop> shopingMenuAccessoriesJpanel) {
		DeviceEshopUntil.shopingMenuAccessoriesJpanel = shopingMenuAccessoriesJpanel;
	}
	public static List<Eshop> getShopingMenuFairyDeviceJpanel() {
		return shopingMenuFairyDeviceJpanel;
	}
	public static void setShopingMenuFairyDeviceJpanel(
			List<Eshop> shopingMenuFairyDeviceJpanel) {
		DeviceEshopUntil.shopingMenuFairyDeviceJpanel = shopingMenuFairyDeviceJpanel;
	}
	public static List<Eshop> getShopingMenuGodBeastJpanel() {
		return shopingMenuGodBeastJpanel;
	}
	public static void setShopingMenuGodBeastJpanel(
			List<Eshop> shopingMenuGodBeastJpanel) {
		DeviceEshopUntil.shopingMenuGodBeastJpanel = shopingMenuGodBeastJpanel;
	}
	public static List<Eshop> getShopingMenuPreferentialTreatmentJpanel() {
		return shopingMenuPreferentialTreatmentJpanel;
	}
	public static void setShopingMenuPreferentialTreatmentJpanel(
			List<Eshop> shopingMenuPreferentialTreatmentJpanel) {
		DeviceEshopUntil.shopingMenuPreferentialTreatmentJpanel = shopingMenuPreferentialTreatmentJpanel;
	}
	public static List<Eshop> getShopingTX() {
		return shopingTX;
	}
	public static void setShopingTX(List<Eshop> shopingTX) {
		DeviceEshopUntil.shopingTX = shopingTX;
	}
	public static List<Eshop> getShopingZS() {
		return shopingZS;
	}
	public static void setShopingZS(List<Eshop> shopingZS) {
		DeviceEshopUntil.shopingZS = shopingZS;
	}
	public static List<Eshop> getShopingZJ() {
		return shopingZJ;
	}
	public static void setShopingZJ(List<Eshop> shopingZJ) {
		DeviceEshopUntil.shopingZJ = shopingZJ;
	}

	public static List<Eshop> getShopingMenuRecommendJpanel() {
		return shopingMenuRecommendJpanel;
	}

	public static void setShopingMenuRecommendJpanel(List<Eshop> shopingMenuRecommendJpanel) {
		DeviceEshopUntil.shopingMenuRecommendJpanel = shopingMenuRecommendJpanel;
	}

	public static List<Eshop> getShopingMenuNewJpanel() {
		return shopingMenuNewJpanel;
	}

	public static void setShopingMenuNewJpanel(List<Eshop> shopingMenuNewJpanel) {
		DeviceEshopUntil.shopingMenuNewJpanel = shopingMenuNewJpanel;
	}

	public static List<Eshop> getShopingMenuDiscountJpanel() {
		return shopingMenuDiscountJpanel;
	}

	public static void setShopingMenuDiscountJpanel(List<Eshop> shopingMenuDiscountJpanel) {
		DeviceEshopUntil.shopingMenuDiscountJpanel = shopingMenuDiscountJpanel;
	}

	public static List<Eshop> getShopingMenuPharmaceuticalsJpanel() {
		return shopingMenuPharmaceuticalsJpanel;
	}

	public static void setShopingMenuPharmaceuticalsJpanel(List<Eshop> shopingMenuPharmaceuticalsJpanel) {
		DeviceEshopUntil.shopingMenuPharmaceuticalsJpanel = shopingMenuPharmaceuticalsJpanel;
	}

	public static List<Eshop> getShopingMenuTreasureJpanel() {
		return shopingMenuTreasureJpanel;
	}

	public static void setShopingMenuTreasureJpanel(List<Eshop> shopingMenuTreasureJpanel) {
		DeviceEshopUntil.shopingMenuTreasureJpanel = shopingMenuTreasureJpanel;
	}

	public static List<Eshop> getShopingMenuFlyJpanel() {
		return shopingMenuFlyJpanel;
	}

	public static void setShopingMenuFlyJpanel(List<Eshop> shopingMenuFlyJpanel) {
		DeviceEshopUntil.shopingMenuFlyJpanel = shopingMenuFlyJpanel;
	}

	public static List<Eshop> getShopingMenuFlyMaterialJpanel() {
		return shopingMenuFlyMaterialJpanel;
	}

	public static void setShopingMenuFlyMaterialJpanel(List<Eshop> shopingMenuFlyMaterialJpanel) {
		DeviceEshopUntil.shopingMenuFlyMaterialJpanel = shopingMenuFlyMaterialJpanel;
	}
}
