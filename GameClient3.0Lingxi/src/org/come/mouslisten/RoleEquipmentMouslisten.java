package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.List;

import javax.swing.ImageIcon;

import org.come.Frame.ZhuFrame;
import org.come.Jpanel.SynthesisJpanel;
import org.come.entity.Goodstable;
import org.come.until.AccessSuitMsgUntil;

public class RoleEquipmentMouslisten implements MouseListener {

    private int index;
    private SynthesisJpanel synthesisJpanel;

    public RoleEquipmentMouslisten(int index, SynthesisJpanel synthesisJpanel) {
        this.index = index;
        this.synthesisJpanel = synthesisJpanel;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON3) {
            List<Goodstable> listroleequi = AccessSuitMsgUntil.accessIdlEqu(1);// 获取空闲的装备
            if (listroleequi == null) {
                return;
            }
            if ((index + 1 + SynthesisJpanel.page * 18) > listroleequi.size()) {
                return;
            }
            // 获取要合成的装备
            Goodstable goodstable = listroleequi.get(index + SynthesisJpanel.page * 18);
            if (goodstable == null) {
                return;
            }
            if (goodstable.getGoodlock() == 1) {
                ZhuFrame.getZhuJpanel().addPrompt("装备 " + goodstable.getGoodsname() + " 处于加锁状态");
                return;
            }
            SynthesisJpanel.getGoodstableBean().setGoodstable(goodstable);
            // 展示装备的照片
            SynthesisJpanel.getLabzb().setIcon(
                    new ImageIcon(new ImageIcon("img/item/" + goodstable.getSkin() + ".png").getImage()
                            .getScaledInstance(50, 50, 10)));

            BigDecimal big = AccessSuitMsgUntil.returnMoney(SynthesisJpanel.getGoodstableBean(), 1);
            if (big != null) {// 消耗的金钱
                SynthesisJpanel.setMoney(big);
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        List<Goodstable> listroleequi = AccessSuitMsgUntil.accessIdlEqu(1);// 获取空闲的装备
        if ((index + 1 + SynthesisJpanel.page * 18) > listroleequi.size()) {
            return;
        }
        if (listroleequi.get(index + SynthesisJpanel.page * 18) != null) {
            Goodstable goodstable = listroleequi.get(index + SynthesisJpanel.page * 18);
            ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        ZhuFrame.getZhuJpanel().cleargoodtext();
    }

}
