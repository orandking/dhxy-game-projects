package org.come.until;

import com.tool.btn.DazaoBtn;
import org.come.Frame.ForgeJframe;
import org.come.Frame.ShuxingzhuanyiJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.ForgeJpanel;
import org.come.Jpanel.GoodsMsgJpanel;
import org.come.Jpanel.ShuxingzhuanyiJpanel;
import org.come.bean.Skill;
import org.come.entity.Goodstable;
import org.come.entity.RefiningValue;
import org.come.mouslisten.TransmuteMouslisten;

import java.math.BigDecimal;

/**
 * 合成配方
 * 
 * @author Administrator
 * 
 */
public class SynthesisFormulation {

    public SynthesisFormulation() {
        // TODO Auto-generated constructor stub
    }

    private static SynthesisFormulation synthesisFormulation;

    public static SynthesisFormulation getSynthesisFormulation() {
        if (synthesisFormulation == null) {
            synthesisFormulation = new SynthesisFormulation();
        }
        return synthesisFormulation;
    }

    static {
        getSynthesisFormulation();
    }

    /**
     * 判断调用那个合成方法
     */
    public static void type(String type, TransmuteMouslisten transmuteMouslisten) {

        if (type != null) {
            if (type.equals("我要合成仙器")) {
                synthesisFormulation.GoodItem_1(transmuteMouslisten, TransmuteMouslisten.goods2);
            } else if (type.equals("我要升级仙器")) {
                synthesisFormulation.GoodItem_2(transmuteMouslisten, TransmuteMouslisten.goods2);
            } else if (type.equals("我要洗炼仙器")) {
                synthesisFormulation.GoodItem_3(transmuteMouslisten, TransmuteMouslisten.goods2);
            } else if (type.equals("打造11-16级装备")) {
                synthesisFormulation.GoodItem_4(transmuteMouslisten, TransmuteMouslisten.goods2);
            } else if (type.equals("我要打造普通装备")) {
                synthesisFormulation.GoodItem_5(transmuteMouslisten, TransmuteMouslisten.goods2);
            } else if (type.equals("我要升级神兵")) {
                synthesisFormulation.GoodItem_6(transmuteMouslisten, TransmuteMouslisten.goods2);
            } else if (type.equals("我要合成炼妖石")) {
                synthesisFormulation.GoodItem_7(transmuteMouslisten, TransmuteMouslisten.goods2);
            } else if (type.equals("我要培养饰品")) {
                synthesisFormulation.GoodItem_9(transmuteMouslisten, TransmuteMouslisten.goods2);
            } else if (type.equals("我要重铸饰品")) {
                synthesisFormulation.GoodItem_10(transmuteMouslisten, TransmuteMouslisten.goods2);
            } else if (type.equals("我要合成符石")) {
                synthesisFormulation.GoodItem_11(transmuteMouslisten, TransmuteMouslisten.goods4);
            } else if (type.equals("我要洗练符石")) {
                synthesisFormulation.GoodItem_12(transmuteMouslisten, TransmuteMouslisten.goods3);
            } else if (type.equals("我要上神兵石") || type.equals("炼化神兵")) {
                synthesisFormulation.GoodItem_14(transmuteMouslisten, TransmuteMouslisten.goods2);
            } else if (type.equals("我要培养护身符")) {
                synthesisFormulation.GoodItem_15(transmuteMouslisten, TransmuteMouslisten.goods2);
            } else if (type.equals("我要重铸护身符")) {
                synthesisFormulation.GoodItem_16(transmuteMouslisten, TransmuteMouslisten.goods2);
            } else if (type.equals("炼化仙器")) {
                synthesisFormulation.GoodItem_17(transmuteMouslisten, TransmuteMouslisten.goods2);
            } else if (type.equals("培养彩晶石")) {
                synthesisFormulation.GoodItem_18(transmuteMouslisten, TransmuteMouslisten.goods2);
            } else if (type.equals("精炼神兵")) {
                synthesisFormulation.GoodItem_19(transmuteMouslisten, TransmuteMouslisten.goods2);
            }else if (type.equals("炼化属性转移")||type.equals("炼器属性转移")) {
                synthesisFormulation.GoodItem_20(transmuteMouslisten, TransmuteMouslisten.goods2);
            }

        }
    }

    // 根据不同的类型调用不同的合成方法
    /** 我要合成仙器 */
    public void GoodItem_1(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (type == 7099) { // 判断是否是瓶子
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (Goodtype.GodEquipment_xian(type)) {// 判断是否是仙器
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }

    /**
     * 我要升级仙器
     */
    public void GoodItem_2(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (type == 7099) { // 判断是否是瓶子
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (Goodtype.Ore(type)) {// 判断是否是矿石
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }

    /**
     * 我要洗炼仙器
     */
    public void GoodItem_3(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (Goodtype.GodEquipment_xian(type)) { // 判断是否是仙器
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (type == 212) {// 判断是否是悔梦石
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }

    /**
     * 我要打造11-16级装备
     */
    public void GoodItem_4(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (Goodtype.OrdinaryEquipment(type)) {// 合成普通装备
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (Goodtype.Ore(type)) {// 矿石
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }

    /**
     * 我要打造普通装备
     */
    public void GoodItem_5(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (Goodtype.OrdinaryEquipment(type)) {// 合成普通装备
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (Goodtype.Ore(type)) {// 矿石
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }

    /**
     * 我要升级神兵
     */
    public void GoodItem_6(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (Goodtype.GodEquipment_God(type)) { // 判断是否是神兵
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (Goodtype.Ore(type)) {// 判断是否是矿石
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }

    /** 我要合成炼妖石 */
    public void GoodItem_7(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (Goodtype.ExerciseMonsterOre(type) && goods[0] == null) { // 判断是否是炼妖石
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (Goodtype.ExerciseMonsterOre(type) && goods[0].getType() == type && goods[0] != goodstable) { // 判断2个炼妖石是否相同
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }

    /**
     * 我要培养饰品
     */
    public void GoodItem_9(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (Goodtype.Accessories(type) && goods[0] == null) { // 判断是否是配饰
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (type == 1008 || (Goodtype.Accessories(type) && goods[0] != goodstable)) {
                // 判断是否是配饰 或者是配饰
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }

    /**
     * 我要重铸饰品
     */
    public void GoodItem_10(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (Goodtype.Accessories(type) && goods[0] == null) { // 判断是否是配饰
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (Goodtype.Ore(type)) { // 判断是否是矿石
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }

    /** 我要合成符石 */
    public void GoodItem_11(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (type != 188) {
                return;
            }
            int k = 0;
            for (int i = goods.length - 1; i >= 0; i--) {
                if (goods[i] == null) {
                    k = i;
                } else if (goodstable == goods[i]) {
                    return;
                }
            }
            if (k == 0) {
                int ore_1 = DazaoBtn.Numerical(Goodtype.StringParsing(goodstable.getValue())[0]);
                transmuteMouslisten.getRuneOperateJpanel().setMoney(new BigDecimal(1000000 * ore_1));
            }
            TransmuteMouslisten.goods4[k] = goodstable;
            transmuteMouslisten.getRuneOperateJpanel().getGoodsListLabel()[26 + k].setIcon(GoodsListFromServerUntil
                    .imgpathAdaptive(goodstable.getSkin(),49,49));
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods4[transmuteMouslisten.getGoodPlace() - 26] = null;
            transmuteMouslisten.getRuneOperateJpanel().getGoodsListLabel()[transmuteMouslisten.getGoodPlace()]
                    .setIcon(null);
        }
    }

    /** 我要洗练符石 */
    public void GoodItem_12(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (type != 188) {
                return;
            }
            int k = 0;
            for (int i = goods.length - 1; i >= 0; i--) {
                if (goods[i] == null) {
                    k = i;
                } else if (goodstable == goods[i]) {
                    return;
                }
            }
            if (k == 0) {
                transmuteMouslisten.getRuneOperateJpanel().setMoney(new BigDecimal(1000000));
            }
            TransmuteMouslisten.goods3[k] = goodstable;
            transmuteMouslisten.getRuneOperateJpanel().getGoodsListLabel()[24 + k].setIcon(GoodsListFromServerUntil
                    .imgpathAdaptive(goodstable.getSkin(),49,49));
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods3[transmuteMouslisten.getGoodPlace() - 24] = null;
            transmuteMouslisten.getRuneOperateJpanel().getGoodsListLabel()[transmuteMouslisten.getGoodPlace()]
                    .setIcon(null);
        }
    }

    /** 我要上神兵石 */
    private void GoodItem_14(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (Goodtype.GodEquipment_God(type)) { // 判断是否是神兵
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (type == 191) {// 判断是否是神兵石
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }

    /** 我要培养护身符 */
    private void GoodItem_15(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (Goodtype.Amulet2(type) && goods[0] == null) { // 判断是否是护身符
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (Goodtype.Amulet2(type) && goodstable != goods[0]) {// 判断是否是护身符
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }

    /** 我要重铸护身符 */
    private void GoodItem_16(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (Goodtype.Amulet2(type) && goods[0] == null) { // 判断是否是护身符
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (Goodtype.Ore(type)) {// 判断是否是矿石
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }

    /** 炼化仙器 */
    private void GoodItem_17(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        // TODO Auto-generated method stub
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (Goodtype.GodEquipment_xian(type) && goods[0] == null) {// 判断是否是仙器
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (type == 7005 || (Goodtype.GodEquipment_xian(type) && goodstable != goods[0])) {// 判断是否是仙器
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }

    /** 培养彩晶石 */
    private void GoodItem_18(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        // TODO Auto-generated method stub
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (type == 729 && goods[0] == null) {// 判断是否是仙器
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (type == 729 && goodstable != goods[0]) {// 判断是否是仙器
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }

    private void GoodItem_19(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ForgeJpanel forgejpanel = ForgeJframe.getForgejframe().getForgejpanel();
        // TODO Auto-generated method stub
        if (transmuteMouslisten.getGoodPlace() < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
            long type = goodstable.getType();
            if (Goodtype.GodEquipment_God(type) && goods[0] == null) {// 判断是否是神兵
                forgejpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[0] = goodstable;
            } else if (Goodtype.GodEquipment_God(type) && goodstable != goods[0]) {// 判断是否是神兵
                forgejpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(),49,49));
                TransmuteMouslisten.goods2[1] = goodstable;
            }
        } else {// 属于合成物品的点击
            TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
            forgejpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
        }
    }
    /** 炼化属性转移 313611232*/
    private void GoodItem_20(TransmuteMouslisten transmuteMouslisten, Goodstable[] goods) {
        ShuxingzhuanyiJpanel shuxingzhuanyiJpanel = ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel();
        if (ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().getType().equals("炼化属性转移")) {
            if (transmuteMouslisten.getGoodPlace() < 24) {
                Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
                long type = goodstable.getType();
                //饰品和非装备无法转移
                if(Goodtype.EquipmentType(type)==-1||Goodtype.EquipmentType(type)==6||Goodtype.EquipmentType(type)==7||Goodtype.EquipmentType(type)==8||Goodtype.EquipmentType(type)==9||Goodtype.EquipmentType(type)==10){
                    ZhuFrame.getZhuJpanel().addPrompt2("请投放正确的装备!");
                    return;
                }
                if (goods[0] == null) {
                    shuxingzhuanyiJpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(), 49, 49));
                    shuxingzhuanyiJpanel.getGoodsListLabel()[24].setBounds(54, 36, 49, 49);
                    TransmuteMouslisten.goods2[0] = goodstable;
                    TransmuteMouslisten.ss.put(goodstable,0);
                    String value1 = AccessSuitMsgUntil.getExtra(goodstable.getValue(), "炼化属性");
                    ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().show(value1, 0, 0, true);
                } else if (goodstable != goods[0]) {
                    //第二件装备根据第一件装备判断 必须同种装备
                    if(Goodtype.EquipmentType(goods[0].getType())!= Goodtype.EquipmentType(goodstable.getType())){
                        ZhuFrame.getZhuJpanel().addPrompt2("必须同种装备才能转移属性!");
                        return;
                    }
                    //第一件如果是普通装备,第二件必须是神兵
                    if(Goodtype.OrdinaryEquipment(goods[0].getType()) && !Goodtype.GodEquipment_God(goodstable.getType())){
                        ZhuFrame.getZhuJpanel().addPrompt2("普通装备只能转移属性到神兵装备上!");
                        return;
                    }
                    //第一件如果是神兵,第二件必须是仙器
                    if(Goodtype.GodEquipment_God(goods[0].getType()) && !Goodtype.GodEquipment_xian(goodstable.getType())){
                        ZhuFrame.getZhuJpanel().addPrompt2("神兵装备只能转移属性到仙器装备上!");
                        return;
                    }
                    //第一件如果是仙器,第二件必须是仙器
                    if(Goodtype.GodEquipment_xian(goods[0].getType()) && !Goodtype.GodEquipment_xian(goodstable.getType())){
                        ZhuFrame.getZhuJpanel().addPrompt2("仙器装备只能转移属性到仙器装备上!");
                        return;
                    }
                    shuxingzhuanyiJpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(), 49, 49));
                    shuxingzhuanyiJpanel.getGoodsListLabel()[25].setBounds(292, 36, 49, 49);
                    TransmuteMouslisten.goods2[1] = goodstable;
                    TransmuteMouslisten.ss.put(goodstable,1);
                    String value1 = AccessSuitMsgUntil.getExtra(goodstable.getValue(), "炼化属性");
                    ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().show(value1, 0, 1, true);
                }
            } else {
                Integer   goodstable=TransmuteMouslisten.ss.get(TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24]);
                if(goodstable!=null && goodstable==0){
                    String value1 = AccessSuitMsgUntil.getExtra(TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24].getValue(), "炼化属性");
                    ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().ren(value1, 0,  false);
                }else if(goodstable!=null && goodstable==1){
                    String value1 = AccessSuitMsgUntil.getExtra(TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24].getValue(), "炼化属性");
                    ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().ren(value1, 1,  false);
                }
                TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
                shuxingzhuanyiJpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
            }
        }else if(ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().getType().equals("炼器属性转移")){
            if (transmuteMouslisten.getGoodPlace() < 24) {
                Goodstable goodstable = GoodsListFromServerUntil.Getgood(transmuteMouslisten.getGoodPlace());
                long type = goodstable.getType();
                if(Goodtype.EquipmentType(type)!=0){
                    ZhuFrame.getZhuJpanel().addPrompt2("炼器属性转移只限武器!");
                    return;
                }
                if (goods[0] == null) {
                    shuxingzhuanyiJpanel.getGoodsListLabel()[24].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(), 49, 49));
                    shuxingzhuanyiJpanel.getGoodsListLabel()[24].setBounds(54, 36, 49, 49);
                    TransmuteMouslisten.goods2[0] = goodstable;
                    TransmuteMouslisten.ss.put(goodstable,0);
                    String value1 = AccessSuitMsgUntil.getExtra(goodstable.getValue(), "炼器属性");
                    ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().show(value1, 1, 0, true);
                } else if (goodstable != goods[0]) {
                    //第二件装备根据第一件装备判断
                    //第一件如果是普通装备,第二件必须是神兵
                    if(Goodtype.OrdinaryEquipment(goods[0].getType()) && !Goodtype.GodEquipment_God(goodstable.getType())){
                        ZhuFrame.getZhuJpanel().addPrompt2("普通装备只能转移属性到神兵装备上!");
                        return;
                    }
                    //第一件如果是神兵,第二件必须是仙器
                    if(Goodtype.GodEquipment_God(goods[0].getType()) && !Goodtype.GodEquipment_xian(goodstable.getType())){
                        ZhuFrame.getZhuJpanel().addPrompt2("神兵装备只能转移属性到仙器装备上!");
                        return;
                    }
                    //第一件如果是仙器,第二件必须是仙器
                    if(Goodtype.GodEquipment_xian(goods[0].getType()) && !Goodtype.GodEquipment_xian(goodstable.getType())){
                        ZhuFrame.getZhuJpanel().addPrompt2("仙器装备只能转移属性到仙器装备上!");
                        return;
                    }
                    shuxingzhuanyiJpanel.getGoodsListLabel()[25].setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(), 49, 49));
                    shuxingzhuanyiJpanel.getGoodsListLabel()[25].setBounds(292, 36, 49, 49);
                    TransmuteMouslisten.goods2[1] = goodstable;
                    TransmuteMouslisten.ss.put(goodstable,1);
                    String value1 = AccessSuitMsgUntil.getExtra(goodstable.getValue(), "炼器属性");
                    ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().show(value1, 1, 1, true);
                }
            } else {// 属于合成物品的点击
                Integer   goodstable=TransmuteMouslisten.ss.get(TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24]);
                if(goodstable!=null && goodstable==0){
                    String value1 = AccessSuitMsgUntil.getExtra(TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24].getValue(), "炼器属性");
                    ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().ren(value1, 0,  false);
                }else if(goodstable!=null && goodstable==1){
                    String value1 = AccessSuitMsgUntil.getExtra(TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24].getValue(), "炼器属性");
                    ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().ren(value1, 1,  false);
                }
                TransmuteMouslisten.goods2[transmuteMouslisten.getGoodPlace() - 24] = null;
                shuxingzhuanyiJpanel.getGoodsListLabel()[transmuteMouslisten.getGoodPlace()].setIcon(null);
            }
        }
    }
}
