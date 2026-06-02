package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.HashMap;
import java.util.Map;

import org.come.Frame.ForgeJframe;
import org.come.Frame.ShuxingzhuanyiJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.ForgeJpanel;
import org.come.Jpanel.RuneOperateJpanel;
import org.come.Jpanel.ShuxingzhuanyiJpanel;
import org.come.entity.Goodstable;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.SynthesisFormulation;

/** 合成的物品格子监听 */
public class TransmuteMouslisten implements MouseListener {
    // 预合成物品 对应背包那个位置的物品 等于-1 表示没有物品
    private int goodPlace;// 物品的位置0-26 24 25属于预合成物品
    private ForgeJpanel forgeJpanel;
    // 0是主物品 1是副物品
    public static Goodstable[] goods2 = new Goodstable[2];
    public static Goodstable[] goods3 = new Goodstable[2];// 符石重铸
    public static Goodstable[] goods4 = new Goodstable[5];// 符石升级
    public static Map<Goodstable,Integer> ss=new HashMap<>();//属性转移 313611232
    public TransmuteMouslisten(int goodPlace, ForgeJpanel forgeJpanel) {
        super();
        this.goodPlace = goodPlace;
        this.forgeJpanel = forgeJpanel;
    }

    private RuneOperateJpanel runeOperateJpanel;
    private ShuxingzhuanyiJpanel shuxingzhuanyiJpanel;

    public TransmuteMouslisten(int goodPlace, RuneOperateJpanel runeOperateJpanel) {
        super();
        this.goodPlace = goodPlace;
        this.runeOperateJpanel = runeOperateJpanel;
    }
    //属性转移 313611232
    public TransmuteMouslisten(int goodPlace, ShuxingzhuanyiJpanel shuxingzhuanyiJpanel) {
        super();
        this.goodPlace = goodPlace;
        this.shuxingzhuanyiJpanel = shuxingzhuanyiJpanel;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub鼠标点击
        if (goodPlace <= 23) {
            if (GoodsListFromServerUntil.getGoodslist()[goodPlace + GoodsListFromServerUntil.Pagenumber * 24] == null) {
                return;
            }
        }
        if (forgeJpanel != null) {
            SynthesisFormulation.type(ForgeJframe.getForgejframe().getForgejpanel().getType(), this);
        } else if (runeOperateJpanel != null && runeOperateJpanel.getRuneType() == 1) {
            SynthesisFormulation.type("我要洗练符石", this);
        } else if (runeOperateJpanel != null && runeOperateJpanel.getRuneType() == 2) {
            SynthesisFormulation.type("我要合成符石", this);
        }else if (shuxingzhuanyiJpanel != null) {//属性转移 313611232
            SynthesisFormulation.type(ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().getType(), this);
        }

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub鼠标移入

        if (goodPlace < 24) {
            Goodstable goodstable = GoodsListFromServerUntil.getGoodslist()[goodPlace
                    + GoodsListFromServerUntil.Pagenumber * 24];
            if (goodstable != null) {
                ForgeJframe.getForgejframe().getForgejpanel().PaintingText(goodPlace);
                ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().PaintingText(goodPlace);//属性转移 313611232
                ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);

            }

        } else {
            if (forgeJpanel != null && goods2[goodPlace - 24] != null) {
                Goodstable goodstable = goods2[goodPlace - 24];
                if (goodstable != null) {
                    ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
                }
            }else if (shuxingzhuanyiJpanel != null && goods2[goodPlace - 24] != null) { //属性转移313611232
                Goodstable goodstable = goods2[goodPlace - 24];
                if (goodstable != null) {
                    ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
                }
            } else if (runeOperateJpanel != null && runeOperateJpanel.getRuneType() == 1 && goodPlace < 26
                    && goods3[goodPlace - 24] != null) {
                Goodstable goodstable = goods3[goodPlace - 24];
                if (goodstable != null) {
                    ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
                }
            } else if (runeOperateJpanel != null && runeOperateJpanel.getRuneType() == 2 && goodPlace > 25
                    && goods4[goodPlace - 26] != null) {
                Goodstable goodstable = goods4[goodPlace - 26];
                if (goodstable != null) {
                    ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
                }
            }

        }

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub鼠标离开
        ForgeJframe.getForgejframe().getForgejpanel().ClearText();
        //属性转移 313611232
        ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().ClearText();
        ZhuFrame.getZhuJpanel().cleargoodtext();
    }

    public int getGoodPlace() {
        return goodPlace;
    }

    public void setGoodPlace(int goodPlace) {
        this.goodPlace = goodPlace;
    }

    public ForgeJpanel getForgeJpanel() {
        return forgeJpanel;
    }

    public void setForgeJpanel(ForgeJpanel forgeJpanel) {
        this.forgeJpanel = forgeJpanel;
    }

    public RuneOperateJpanel getRuneOperateJpanel() {
        return runeOperateJpanel;
    }

    public void setRuneOperateJpanel(RuneOperateJpanel runeOperateJpanel) {
        this.runeOperateJpanel = runeOperateJpanel;
    }

}
