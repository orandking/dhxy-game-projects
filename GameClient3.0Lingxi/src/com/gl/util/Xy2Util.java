package com.gl.util;

import java.io.File;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

import org.come.entity.Good;
import org.come.entity.Goodstable;
import org.come.gltools.HuanPiConfig;
import org.come.until.DDGoodUntil;
import org.come.until.GoodsListFromServerUntil;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import com.tool.role.RoleData;

import sun.misc.BASE64Decoder;
import sun.misc.BASE64Encoder;

public class Xy2Util {

	public static Map<String, String> MODEL;
	//新老素材  起这老鼠的猫
	static {
		MODEL = new HashMap<String, String>();
		MODEL.put("20001", "11101");
		MODEL.put("20002", "11102");
		MODEL.put("20003", "11103");
		MODEL.put("20004", "12102");
		MODEL.put("20005", "12103");
		MODEL.put("20006", "12101");
		MODEL.put("20007", "11104");
		MODEL.put("20008", "12104");
		MODEL.put("20009", "11105");
		MODEL.put("20010", "12105");
		MODEL.put("21001", "21101");
		MODEL.put("21002", "21103");
		MODEL.put("21003", "21102");
		MODEL.put("21004", "22103");
		MODEL.put("21005", "22102");
		MODEL.put("21006", "22101");
		MODEL.put("21007", "21104");
		MODEL.put("21008", "22104");
		MODEL.put("21009", "21105");
		MODEL.put("21010", "22105");
		MODEL.put("22001", "31101");
		MODEL.put("22002", "31102");
		MODEL.put("22003", "31103");
		MODEL.put("22004", "32103");
		MODEL.put("22005", "32101");
		MODEL.put("22006", "32102");
		MODEL.put("22007", "31104");
		MODEL.put("22008", "32104");
		MODEL.put("22009", "31105");
		MODEL.put("22010", "32105");
		MODEL.put("23001", "41101");
		MODEL.put("23002", "41103");
		MODEL.put("23003", "41102");
		MODEL.put("23004", "42101");
		MODEL.put("23005", "42102");
		MODEL.put("23006", "42103");
		//坐骑
		//男人逍遥生
		MODEL.put("1099511647777", "1110101");//男人1阶
		MODEL.put("2199023275553", "1110102");//男人2阶
		MODEL.put("3298534903329", "1110103");//男人3阶
		MODEL.put("4398046531105", "1110104");//男人4阶
		MODEL.put("5497558158881", "1110105");//男人5阶
		MODEL.put("6597069786657", "1110106");//男人6阶
		MODEL.put("7696581414433", "1110107");//男人7阶
		//男人剑侠客
		MODEL.put("1099511647778", "1110201");//男人1阶
		MODEL.put("2199023275554", "1110202");//男人2阶
		MODEL.put("3298534903330", "1110203");//男人3阶
		MODEL.put("4398046531106", "1110204");//男人4阶
		MODEL.put("5497558158882", "1110205");//男人5阶
		MODEL.put("6597069786658", "1110206");//男人6阶
		MODEL.put("7696581414434", "1110207");//男人7阶
		//男人猛壮士
		MODEL.put("1099511647779", "1110301");//男人1阶
		MODEL.put("2199023275555", "1110302");//男人2阶
		MODEL.put("3298534903331", "1110303");//男人3阶
		MODEL.put("4398046531107", "1110304");//男人4阶
		MODEL.put("5497558158883", "1110305");//男人5阶
		MODEL.put("6597069786659", "1110306");//男人6阶
		MODEL.put("7696581414435", "1110307");//男人7阶
		//男人飞剑侠
		MODEL.put("1099511647783", "1110401");//男人1阶
		MODEL.put("2199023275559", "1110402");//男人2阶
		MODEL.put("3298534903335", "1110403");//男人3阶
		MODEL.put("4398046531111", "1110404");//男人4阶
		MODEL.put("5497558158887", "1110405");//男人5阶
		MODEL.put("6597069786663", "1110406");//男人6阶
		MODEL.put("7696581414439", "1110407");//男人7阶
        //男人纯阳子
        MODEL.put("1099511647785", "1110501");//男人1阶
        MODEL.put("2199023275561", "1110502");//男人2阶
        MODEL.put("3298534903337", "1110503");//男人3阶
        MODEL.put("4398046531113", "1110504");//男人4阶
        MODEL.put("5497558158889", "1110505");//男人5阶
        MODEL.put("6597069786665", "1110506");//男人6阶
		MODEL.put("7696581414441", "1110507");//男人7阶
		//女人飞燕女
		MODEL.put("1099511647780", "1210201");
		MODEL.put("2199023275556", "1210202");
		MODEL.put("3298534903332", "1210203");
		MODEL.put("4398046531108", "1210204");
		MODEL.put("5497558158884", "1210205");
		MODEL.put("6597069786660", "1210206");
		MODEL.put("7696581414436", "1210207");
		//女人英女侠
		MODEL.put("1099511647781", "1210301");
		MODEL.put("2199023275557", "1210302");
		MODEL.put("3298534903333", "1210303");
		MODEL.put("4398046531109", "1210304");
		MODEL.put("5497558158885", "1210305");
		MODEL.put("6597069786661", "1210306");
		MODEL.put("7696581414437", "1210307");
		//女人俏千金
		MODEL.put("1099511647782", "1210101");
		MODEL.put("2199023275558", "1210102");
		MODEL.put("3298534903334", "1210103");
		MODEL.put("4398046531110", "1210104");
		MODEL.put("5497558158886", "1210105");
		MODEL.put("6597069786662", "1210106");
		MODEL.put("7696581414438", "1210107");
		//女人燕山雪
		MODEL.put("1099511647784", "1210401");
		MODEL.put("2199023275560", "1210402");
		MODEL.put("3298534903336", "1210403");
		MODEL.put("4398046531112", "1210404");
		MODEL.put("5497558158888", "1210405");
		MODEL.put("6597069786664", "1210406");
		MODEL.put("7696581414440", "1210407");
		//女人红佛女
		MODEL.put("1099511647786", "1210501");
		MODEL.put("2199023275562", "1210502");
		MODEL.put("3298534903338", "1210503");
		MODEL.put("4398046531114", "1210504");
		MODEL.put("5497558158890", "1210505");
		MODEL.put("6597069786666", "1210506");
		MODEL.put("7696581414442", "1210507");
		//男魔虎头怪
		MODEL.put("1099511648777", "2110101");
		MODEL.put("2199023276553", "2110102");
		MODEL.put("3298534904329", "2110103");
		MODEL.put("4398046532105", "2110104");
		MODEL.put("5497558159881", "2110105");
		MODEL.put("6597069787657", "2110106");
		MODEL.put("7696581415433", "2110107");
		//男魔巨魔王
		MODEL.put("1099511648779", "2110201");
		MODEL.put("2199023276555", "2110202");
		MODEL.put("3298534904331", "2110203");
		MODEL.put("4398046532107", "2110204");
		MODEL.put("5497558159883", "2110205");
		MODEL.put("6597069787659", "2110206");
		MODEL.put("7696581415435", "2110207");
		//男魔夺命妖
		MODEL.put("1099511648778", "2110301");
		MODEL.put("2199023276554", "2110302");
		MODEL.put("3298534904330", "2110303");
		MODEL.put("4398046532106", "2110304");
		MODEL.put("5497558159882", "2110305");
		MODEL.put("6597069787658", "2110306");
		MODEL.put("7696581415434", "2110307");
		//男魔逆天魔
		MODEL.put("1099511648783", "2110401");
		MODEL.put("2199023276559", "2110402");
		MODEL.put("3298534904335", "2110403");
		MODEL.put("4398046532111", "2110404");
		MODEL.put("5497558159887", "2110405");
		MODEL.put("6597069787663", "2110406");
		MODEL.put("7696581415439", "2110407");
        //男魔混天魔
        MODEL.put("1099511648785", "2110501");
        MODEL.put("2199023276561", "2110502");
        MODEL.put("3298534904337", "2110503");
        MODEL.put("4398046532113", "2110504");
        MODEL.put("5497558159889", "2110505");
        MODEL.put("6597069787665", "2110506");
		MODEL.put("7696581415441", "2110507");
        //女魔狐美人
        MODEL.put("1099511648782", "2210101");
        MODEL.put("2199023276558", "2210102");
        MODEL.put("3298534904334", "2210103");
        MODEL.put("4398046532110", "2210104");
        MODEL.put("5497558159886", "2210105");
        MODEL.put("6597069787662", "2210106");
		MODEL.put("7696581415438", "2210107");
        //女魔骨精灵
        MODEL.put("1099511648781", "2210201");
        MODEL.put("2199023276557", "2210202");
        MODEL.put("3298534904333", "2210203");
        MODEL.put("4398046532109", "2210204");
        MODEL.put("5497558159885", "2210205");
        MODEL.put("6597069787661", "2210206");
		MODEL.put("7696581415437", "2210207");
        //女魔小蛮妖
        MODEL.put("1099511648780", "2210301");
        MODEL.put("2199023276556", "2210302");
        MODEL.put("3298534904332", "2210303");
        MODEL.put("4398046532108", "2210304");
        MODEL.put("5497558159884", "2210305");
        MODEL.put("6597069787660", "2210306");
		MODEL.put("7696581415436", "2210307");
        //女魔媚灵狐
        MODEL.put("1099511648784", "2210401");
        MODEL.put("2199023276560", "2210402");
        MODEL.put("3298534904336", "2210403");
        MODEL.put("4398046532112", "2210404");
        MODEL.put("5497558159888", "2210405");
        MODEL.put("6597069787664", "2210406");
		MODEL.put("7696581415440", "2210407");
        //女魔九尾狐
        MODEL.put("1099511648786", "2210501");
        MODEL.put("2199023276562", "2210502");
        MODEL.put("3298534904338", "2210503");
        MODEL.put("4398046532114", "2210504");
        MODEL.put("5497558159890", "2210505");
        MODEL.put("6597069787666", "2210506");
		MODEL.put("7696581415442", "2210507");
        //男仙神天兵
        MODEL.put("1099511649777", "3110101");
        MODEL.put("2199023277553", "3110102");
        MODEL.put("3298534905329", "3110103");
        MODEL.put("4398046533105", "3110104");
        MODEL.put("5497558160881", "3110105");
        MODEL.put("6597069788657", "3110106");
		MODEL.put("7696581416433", "3110107");
        //男仙智圣仙
        MODEL.put("1099511649778", "3110201");
        MODEL.put("2199023277554", "3110202");
        MODEL.put("3298534905330", "3110203");
        MODEL.put("4398046533106", "3110204");
        MODEL.put("5497558160882", "3110205");
        MODEL.put("6597069788658", "3110206");
		MODEL.put("7696581416434", "3110207");
        //男仙龙战将
        MODEL.put("1099511649779", "3110301");
        MODEL.put("2199023277555", "3110302");
        MODEL.put("3298534905331", "3110303");
        MODEL.put("4398046533107", "3110304");
        MODEL.put("5497558160883", "3110305");
        MODEL.put("6597069788659", "3110306");
		MODEL.put("7696581416435", "3110307");
        //男仙武尊神
        MODEL.put("1099511649783", "3110401");
        MODEL.put("2199023277559", "3110402");
        MODEL.put("3298534905335", "3110403");
        MODEL.put("4398046533111", "3110404");
        MODEL.put("5497558160887", "3110405");
        MODEL.put("6597069788663", "3110406");
		MODEL.put("7696581416439", "3110407");
        //男仙紫薇神
        MODEL.put("1099511649785", "3110501");
        MODEL.put("2199023277561", "3110502");
        MODEL.put("3298534905337", "3110503");
        MODEL.put("4398046533113", "3110504");
        MODEL.put("5497558160889", "3110505");
        MODEL.put("6597069788665", "3110506");
		MODEL.put("7696581416441", "3110507");
        //女仙舞天姬
        MODEL.put("1099511649781", "3210101");
        MODEL.put("2199023277557", "3210102");
        MODEL.put("3298534905333", "3210103");
        MODEL.put("4398046533109", "3210104");
        MODEL.put("5497558160885", "3210105");
        MODEL.put("6597069788661", "3210106");
		MODEL.put("7696581416437", "3210107");
        //女仙玄剑娥
        MODEL.put("1099511649782", "3210201");
        MODEL.put("2199023277558", "3210202");
        MODEL.put("3298534905334", "3210203");
        MODEL.put("4398046533110", "3210204");
        MODEL.put("5497558160886", "3210205");
        MODEL.put("6597069788662", "3210206");
		MODEL.put("7696581416438", "3210207");
        //女仙精灵仙
        MODEL.put("1099511649780", "3210301");
        MODEL.put("2199023277556", "3210302");
        MODEL.put("3298534905332", "3210303");
        MODEL.put("4398046533108", "3210304");
        MODEL.put("5497558160884", "3210305");
        MODEL.put("6597069788660", "3210306");
		MODEL.put("7696581416436", "3210307");
        //女仙玄天姬
        MODEL.put("1099511649784", "3210401");
        MODEL.put("2199023277560", "3210402");
        MODEL.put("3298534905336", "3210403");
        MODEL.put("4398046533112", "3210404");
        MODEL.put("5497558160888", "3210405");
        MODEL.put("6597069788664", "3210406");
		MODEL.put("7696581416440", "3210407");
        //女仙霓裳仙
        MODEL.put("1099511649786", "3210501");
        MODEL.put("2199023277562", "3210502");
        MODEL.put("3298534905338", "3210503");
        MODEL.put("4398046533114", "3210504");
        MODEL.put("5497558160890", "3210505");
        MODEL.put("6597069788666", "3210506");
		MODEL.put("7696581416442", "3210507");
        //男鬼祭剑魂
        MODEL.put("1099511650777", "4110101");
        MODEL.put("2199023278553", "4110102");
        MODEL.put("3298534906329", "4110103");
        MODEL.put("4398046534105", "4110104");
        MODEL.put("5497558161881", "4110105");
        MODEL.put("6597069789657", "4110106");
		MODEL.put("7696581417433", "4110107");
        //男鬼无崖子
        MODEL.put("1099511650779", "4110201");
        MODEL.put("2199023278555", "4110202");
        MODEL.put("3298534906331", "4110203");
        MODEL.put("4398046534107", "4110204");
        MODEL.put("5497558161883", "4110205");
        MODEL.put("6597069789659", "4110206");
		MODEL.put("7696581417435", "4110207");
        //男鬼猎魂引
        MODEL.put("1099511650778", "4110301");
        MODEL.put("2199023278554", "4110302");
        MODEL.put("3298534906330", "4110303");
        MODEL.put("4398046534106", "4110304");
        MODEL.put("5497558161882", "4110305");
        MODEL.put("6597069789658", "4110306");
		MODEL.put("7696581417434", "4110307");
        //女鬼墨衣行
        MODEL.put("1099511650780", "4210101");
        MODEL.put("2199023278556", "4210102");
        MODEL.put("3298534906332", "4210103");
        MODEL.put("4398046534108", "4210104");
        MODEL.put("5497558161884", "4210105");
        MODEL.put("6597069789660", "4210106");
		MODEL.put("7696581417436", "4210107");
        //女鬼夜溪灵
        MODEL.put("1099511650781", "4210201");
        MODEL.put("2199023278557", "4210202");
        MODEL.put("3298534906333", "4210203");
        MODEL.put("4398046534109", "4210204");
        MODEL.put("5497558161885", "4210205");
        MODEL.put("6597069789661", "4210206");
		MODEL.put("7696581417437", "4210207");
        //女鬼幽梦影
        MODEL.put("1099511650782", "4210301");
        MODEL.put("2199023278558", "4210302");
        MODEL.put("3298534906334", "4210303");
        MODEL.put("4398046534110", "4210304");
        MODEL.put("5497558161886", "4210305");
        MODEL.put("6597069789662", "4210306");
		MODEL.put("7696581417438", "4210307");
		//新旧坐骑名字切换
		MODEL.put("飞剑", "骆驼");
		MODEL.put("大象", "鸵鸟");
		MODEL.put("熊猫", "大象");
		MODEL.put("黄金猊", "喷火牛");
		MODEL.put("黑豹", "豹");
		MODEL.put("魔獜", "老虎");
		MODEL.put("巨魔狮", "鸟嘴兽");
		MODEL.put("奔雷", "古代瑞兽");
		MODEL.put("大风鸟", "独角蜥蜴");
		MODEL.put("葫芦", "仙鹿");
		MODEL.put("青驴", "白虎");
		MODEL.put("麒麟", "银狐");
		MODEL.put("莲花", "三尾兽");
		MODEL.put("仙车", "神龟");
		MODEL.put("凤凰", "麒麟");


		MODEL.put("150051", "150051");
	}
	public static void main(String[] args) throws Exception {
		System.out.println((long)1<<40|new BigDecimal(20002).longValue());
		System.out.println((long)2<<40|new BigDecimal(20002).longValue());
		System.out.println((long)3<<40|new BigDecimal(20002).longValue());
		System.out.println((long)4<<40|new BigDecimal(20002).longValue());
		System.out.println((long)5<<40|new BigDecimal(20002).longValue());
		System.out.println((long)6<<40|new BigDecimal(20002).longValue());
		System.out.println((long)7<<40|new BigDecimal(20002).longValue());
	}

	// 唯一商品名称
	static final String[] ONLY = new String[] { "元气蛋" };

	/**
	 * 判断商品是否是唯一商品， 唯一商品不允许拥有两件
	 * 
	 * @param goodsName
	 */
	public static boolean isOnly(String goodsName) {
		for (int i = 0; i < ONLY.length; i++) {
			if (ONLY[i].equals(goodsName)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * 判断物品玩家是否拥有（背包+当铺）
	 * 
	 * @param goodsName
	 * @return
	 */
	public static boolean isExist(String goodsName) {
		if (goodsName == null || goodsName.length() == 0) {
			return false;
		}
		List<Good> list2 = DDGoodUntil.ddgood;
		for (Good goods : list2) {
			if (goods == null) {
				continue;
			}
			if (goods.getGoodstable().getGoodsname().equals(goodsName)) {
				return true;
			}
		}
		Goodstable[] list = GoodsListFromServerUntil.getGoodslist();
		for (Goodstable goods : list) {
			if (goods == null) {
				continue;
			}
			if (goods.getGoodsname().equals(goodsName)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * 判断玩家背包是否已满
	 * 
	 * @return
	 */
	public static boolean isFull() {
		Goodstable[] goods = GoodsListFromServerUntil.getGoodslist();
		for (int j = 0; j < goods.length; j++) {
			if (goods[j] == null) {
				return false;
			}
		}
		return true;
	}

	/**
	 * 召唤兽装备技能替换公式<br>
	 * 公式一 value*星级/5* 等级开根号 <br>
	 * 公式二 value*星级/5* 等级开根号*0.8 <br>
	 * 公式三 value*星级/5* 等级开根号*0.7<br>
	 * 公式四 value*星级/5* 等级开根号*0.3 <br>
	 * 公式五 100- value*星级/5* 等级开根号<br>
	 * 公式六 value*星级/5* 等级开根号*0.25<br>
	 * 公式七 100+value*星级/5* 等级开根号 <br>
	 * 公式八 1+value*星级/5* 等级开根号*0.07 <br>
	 * 公式九 value*星级/5* 等级开根号*0.5<br>
	 * 公式十 value*星级/5* 等级开根号*0.05
	 * 
	 * @param remark
	 * @return
	 */
//	public static void main(String[] args) {

//		long a = 100;
//		a = a / 4;
//		a += a*1.25;
//		System.out.println(a);
//		System.out.println();
//		String remark = "{公式一}%,{公式二}% ,{公式三}% , {公式四}% , {公式五}% , {公式六}%  ,{公式七}%  ,{公式八}% , {公式九}% , {公式十}%";
//		String sv = "12"; //系数
//		String sld = "5"; //星级
//		String lvl = "20"; //兽装等级
//		
//		System.out.println(Arith.mul(Double.parseDouble(sv), Double.parseDouble(sld)));
//		System.out.println(Arith.div(Arith.mul(Double.parseDouble(sv), Double.parseDouble(sld)), 5, 0));
//		System.out.println(Math.sqrt(Double.parseDouble(lvl)));
//		
//		System.out.println();
//		System.out.println();
//		System.out.println(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(sv), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))));
//		
//		remark = remark.replace("{公式一}", "" + (int) Arith.mul(Arith.div(Arith.mul(Double.parseDouble(sv), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))) + "");
//		remark = remark.replace("{公式二}", "" + (int) Arith.mul(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(sv), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))), Double.parseDouble("0.8")) + "");
//		remark = remark.replace("{公式三}", "" + (int) Arith.mul(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(sv), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))), Double.parseDouble("0.7")) + "");
//		remark = remark.replace("{公式四}", "" + (int) Arith.mul(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(sv), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))), Double.parseDouble("0.3")) + "");
//		remark = remark.replace("{公式五}", "" + (int) Arith.sub(Double.parseDouble("100"), Arith.mul(Arith.div(Arith.mul(Double.parseDouble(sv), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl)))) + "");
//		remark = remark.replace("{公式六}", "" + (int) Arith.mul(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(sv), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))), Double.parseDouble("0.25")) + "");
//		remark = remark.replace("{公式七}", "" + (int) Arith.add(Double.parseDouble("100"), Arith.mul(Arith.div(Arith.mul(Double.parseDouble(sv), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl)))) + "");
//		remark = remark.replace("{公式八}", "" + (int) Arith.add(Double.parseDouble("1"), Arith.mul(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(sv), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))), Double.parseDouble("0.07"))) + "");
//		remark = remark.replace("{公式九}", "" + (int) Arith.mul(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(sv), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))), Double.parseDouble("0.5")) + "");
//		remark = remark.replace("{公式十}", "" + (int) Arith.mul(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(sv), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))), Double.parseDouble("0.05")) + "");
//		System.out.println(remark);

//	}

	/**
	 * 判断字符串是数字
	 * 
	 * @param str
	 * @return
	 */
	public static boolean isNumeric(String str) {
		for (int i = 0; i < str.length(); i++) {
			if (!Character.isDigit(str.charAt(i))) {
				return false;
			}
		}
		return true;
	}

	/**
	 * 根据转生次数计算技能当前熟练度
	 * 
	 * @return
	 */
	public static long getProficiency(int lvltrue) {
		int shulian = (int)RoleData.getRoleData().getLoginResult().getMeridiansValue("法术熟练");
		switch (lvltrue) {
		case 0:
			return 10000 + shulian;
		case 1:
			return 15000 + shulian;
		case 2:
			return 20000 + shulian;
		case 3:
		case 4:
			return 25000 + shulian;
		default:
			return 0;
		}
	}

	private static Map<String, Configrue> CONFIGURE;
	
	public static final String CLIENT = "netty";
	public static final String DOWNLOAD = "download";

	static {
		CONFIGURE = new HashMap<String, Configrue>();
	}

	public static Map<String, Configrue> getConfigure() {
		if (CONFIGURE.size() != 0) {
			return CONFIGURE;
		}
		SAXReader reader = new SAXReader();
		try {
			Document document = reader.read(new File("resource/other/configure.xml"));
			Element root = document.getRootElement();
			for (Iterator iterator = root.elementIterator(); iterator.hasNext();) {
				Configrue config = new Configrue();
				Element peopleElement = (Element) iterator.next();
				for (Iterator childIterator = peopleElement.elementIterator(); childIterator.hasNext();) {
					Element childPeopleElement = (Element) childIterator.next();
					if (childPeopleElement.getName().equals("address")) {
						config.setAddress(decrypt(childPeopleElement.getText()));
					} else if (childPeopleElement.getName().equals("port")) {
						config.setPort(Integer.valueOf(childPeopleElement.getText()));
					}
				}
				CONFIGURE.put(peopleElement.attribute("type").getValue(), config);
			}

		} catch (DocumentException e) {
			e.printStackTrace();
		}
		return CONFIGURE;
	}
	static BASE64Encoder base64Encodr = new BASE64Encoder();
	static BASE64Decoder base64Decoder = new BASE64Decoder();
//	public static void main(String[] args) throws Exception {
//		System.out.println(encrypt("127.0.0.1".getBytes()));
//	}
	
	private static final String AES = "AES";  
	  
    private static final String CRYPT_KEY = "BIGGREEN45977309";  
  
    /** 
     * 加密 
     *  
     * @return
     */  
    public static String encrypt(byte[] src) throws Exception {  
        Cipher cipher = Cipher.getInstance(AES);  
        SecretKeySpec securekey = new SecretKeySpec(CRYPT_KEY.getBytes(), AES);  
        cipher.init(Cipher.ENCRYPT_MODE, securekey);//设置密钥和加密形式  
        return base64Encodr.encode(cipher.doFinal(src));  
    }  
  
    /** 
     * 解密 
     *  
     * @return
     * @throws Exception 
     */  
    public static String decrypt(String mm) {  
    	byte[] src;
		try {
			src = base64Decoder.decodeBuffer(mm);
	        Cipher cipher = Cipher.getInstance(AES);  
	        SecretKeySpec securekey = new SecretKeySpec(CRYPT_KEY.getBytes(), AES);//设置加密Key  
	        cipher.init(Cipher.DECRYPT_MODE, securekey);//设置密钥和解密形式  
	        return new String(cipher.doFinal(src));  
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
    }  

}
