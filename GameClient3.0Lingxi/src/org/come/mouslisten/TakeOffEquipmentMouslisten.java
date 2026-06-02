package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JTextField;
import javax.swing.text.BadLocationException;

import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.MessagrFlagUntil;
import org.come.until.Util;

import com.tool.Document.RichDocument;

import come.tool.Fighting.FightingMixDeal;
import come.tool.handle.HandleState;

/**
 * @author 黄建彬
 * @date : 2017年12月5日 下午4:21:06
 * 
 *       用来装备脱下的监听使用
 */
public class TakeOffEquipmentMouslisten implements MouseListener {
    // 0武器 1头盔 2项链 3衣服 4护身符 5鞋子
    // * 6面具 7腰带 8披风 9挂件 10 11戒指
    private int goodPlace;// 装备的位置

    public TakeOffEquipmentMouslisten(int goodPlace) {
        super();
        this.goodPlace = goodPlace;
    }

    public TakeOffEquipmentMouslisten() {
        // TODO Auto-generated constructor stub
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        /** 判断是否解锁 */
        if (Util.isCanBuyOrno()) {
            return;
        }
        if (e.isShiftDown() && e.getButton() == MouseEvent.BUTTON1) {
            Goodstable goodstable = GoodsListFromServerUntil.getChoseGoodsList()[goodPlace];
            if (goodstable != null) {
                try {
                    JTextField SendMes = ZhuFrame.getZhuJpanel().getSendMes();
                    ((RichDocument) SendMes.getDocument()).insertRich(SendMes.getCaretPosition(), 2,
                            goodstable.getRgid(), "[" + goodstable.getGoodsname() + "]", "G", null);
                } catch (BadLocationException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
            }
            return;
        }
        // 右键脱下装备
        if (e.getButton() == MouseEvent.BUTTON3 && FightingMixDeal.State == HandleState.USUAL) {
            // 判断是否是加锁或者解锁状态
            if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE10)
                    || MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE11)) {
                return;
            }
            // 判断当前装备不为空
            if (GoodsListFromServerUntil.getChoseGoodsList()[goodPlace] != null) {
                try {
                    GoodsListFromServerUntil.MutualChange(goodPlace, -1);
                } catch (Exception e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
            }

        }
        // 左键加锁/解锁
        if (e.getButton() == MouseEvent.BUTTON1 && FightingMixDeal.State == HandleState.USUAL) {
            // 判断当前装备不为空
            if (GoodsListFromServerUntil.getChoseGoodsList()[goodPlace] != null) {
                if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE10)) {
                    MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
                    // 判断物品是否加锁
                    if (GoodsListFromServerUntil.getChoseGoodsList()[goodPlace].getGoodlock() == 1) {// 已加锁
                        ZhuFrame.getZhuJpanel().addPrompt("该物品已加锁");
                        return;
                    } else {// 未加锁
                        GoodsListFromServerUntil.getChoseGoodsList()[goodPlace].setGoodlock(1);
                        // 发送服务器
                        GoodsMouslisten.gooduse(GoodsListFromServerUntil.getChoseGoodsList()[goodPlace], 0);
                        ZhuFrame.getZhuJpanel().addPrompt("加锁成功");
                    }
                }
                if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE11)) {
                    // 判断物品是否加锁
                    if (GoodsListFromServerUntil.getChoseGoodsList()[goodPlace].getGoodlock() == 1) {// 已加锁
                        GoodsListFromServerUntil.getChoseGoodsList()[goodPlace].setGoodlock(0);
                        // 发送服务器
                        GoodsMouslisten.gooduse(GoodsListFromServerUntil.getChoseGoodsList()[goodPlace], 0);
                        ZhuFrame.getZhuJpanel().addPrompt("解锁成功");
                        MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
                    }
                }
            }
        }
        // //刷新血量线条
        // Article.manxie(ImageRunable.userimg.getLoginResult());
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
	
        Goodstable goodstable = GoodsListFromServerUntil.getChoseGoodsList()[goodPlace];
       if (goodstable !=null) { 	      
       ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
	}
}

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

        ZhuFrame.getZhuJpanel().cleargoodtext();

    }

    // 头盔脱装
    public void takeOffHelmet() {

    }

    // 项链脱
    public void takeOffNecklaces() {

    }

    // 衣服脱妆
    public void takeOffHCloths() {

    }

    // 护身符脱妆
    public void takeOffamulet() {

    }

    // 武器脱妆
    public void takeOffweapons() {

    }

    // 鞋子脱妆
    public void takeOffShooes() {

    }

    // 面具脱妆
    public void takeOffmasks() {

    }

    // 戒指脱妆(一框和二框)
    public void takeOffRing() {

    }

    // 腰带

    public void takeOffBelts() {

    }

    // 披风
    public void takeOffCapes() {

    }

    // 挂件
    public void takeOffPendant() {

    }

}
