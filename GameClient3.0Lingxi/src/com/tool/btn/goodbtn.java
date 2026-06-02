package com.tool.btn;

import java.awt.event.MouseEvent;

import javax.swing.JPanel;

import org.come.Frame.*;
import org.come.Jpanel.*;
import org.come.until.GoodsListFromServerUntil;

public class goodbtn extends MoBanBtn {

    private JPanel jpanel;
    // 按钮位置
    private int path;

    public goodbtn(String iconpath, int type, JPanel jpanel, int path) {
        super(iconpath, type);
        this.jpanel = jpanel;
        this.path = path;
    }

    /**
     * 点击设置
     * 
     * @return
     */
    public void dianjisz(int leixing) {

        type = 2;
        btnchange(2);
        if (jpanel instanceof TestpackJapnel) {
            TestpackJapnel testpackJapnel = (TestpackJapnel) jpanel;
            BtnUtil.btnBinding(testpackJapnel.getBtnrights(), path);
        } else if (jpanel instanceof ForgeJpanel) {
            ForgeJpanel testpackJapnel = (ForgeJpanel) jpanel;
            BtnUtil.btnBinding(testpackJapnel.getBtnrights(), path);
        } else if (jpanel instanceof GiveJpanel) {
            GiveJpanel testpackJapnel = (GiveJpanel) jpanel;
            BtnUtil.btnBinding(testpackJapnel.getBtnrights(), path);
        } else if (jpanel instanceof TradeJpanel) {
            TradeJpanel testpackJapnel = (TradeJpanel) jpanel;
            BtnUtil.btnBinding(testpackJapnel.getBtnrights(), path);
        } else if (jpanel instanceof RefinersJpanel) {
            RefinersJpanel refinersJpanel = (RefinersJpanel) jpanel;
            BtnUtil.btnBinding(refinersJpanel.getBtnrights(), path);
        } else if (jpanel instanceof ExchangeValueJpanel) {
            ExchangeValueJpanel valueJpanel = (ExchangeValueJpanel) jpanel;
            BtnUtil.btnBinding(valueJpanel.getBtnrights(), path);
        } else if (jpanel instanceof CollectionJadeJpanel) {
            CollectionJadeJpanel collectionJadeJpanel = (CollectionJadeJpanel) jpanel;
            BtnUtil.btnBinding(collectionJadeJpanel.getBtnrights(), path);
        } else if (jpanel instanceof PetEquipmentJpanel) {
            PetEquipmentJpanel equipmentJpanel = (PetEquipmentJpanel) jpanel;
            BtnUtil.btnBinding(equipmentJpanel.getBtnrights(), path);
        } else if (jpanel instanceof RefiningEquiJpanel) {
            RefiningEquiJpanel equiJpanel = (RefiningEquiJpanel) jpanel;
            BtnUtil.btnBinding(equiJpanel.getBtnrights(), path);
        } else if (jpanel instanceof TransJpanel) {
            TransJpanel transJpanel = (TransJpanel) jpanel;
            BtnUtil.btnBinding(transJpanel.getBtnrights(), path);
        } else if (jpanel instanceof AlchemyJpanel) {
            AlchemyJpanel alchemyJpanel = (AlchemyJpanel) jpanel;
            BtnUtil.btnBinding(alchemyJpanel.getBtnrights(), path);
        } else if (jpanel instanceof RuneOperateJpanel) {
            RuneOperateJpanel runeOperateJpanel = (RuneOperateJpanel) jpanel;
            BtnUtil.btnBinding(runeOperateJpanel.getBtnrights(), path);
        } else if (jpanel instanceof PawnJfpanel) {
        	PawnJfpanel pawnJfpanel = (PawnJfpanel) jpanel;
            BtnUtil.btnBinding(pawnJfpanel.getBtnrights(), path);
        }else if (jpanel instanceof ShuxingzhuanyiJpanel) { //属性转移 313611232
            ShuxingzhuanyiJpanel shuxingzhuanyiJpanel = (ShuxingzhuanyiJpanel) jpanel;
            BtnUtil.btnBinding(shuxingzhuanyiJpanel.getBtnrights(), path);
        }
    }

    @Override
    public void chooseyes() {
        // TODO Auto-generated method stub
        // 选择类生效
        TestpackJframe.getTestpackJframe().getJpac().getBtnrights()[path].dianjisz(2);
        ForgeJframe.getForgejframe().getJpanel().getBtnrights()[path].dianjisz(2);
        GiveJframe.getGivejframe().getGivejpanel().getBtnrights()[path].dianjisz(2);
        TradeJframe.getTradejframe().getTradejpanel().getBtnrights()[path].dianjisz(2);
        WorkshopRefiningJframe.getWorkshopRefiningJframe().getWorkshopRefiningJpanel().getCardJpanel().getRefinersJpanel().getBtnrights()[path].dianjisz(2);
        ExchangeValueJframe.getExchangeValueJframe().getValueJpanel().getBtnrights()[path].dianjisz(2);
        PetEquipmentJframe.getPetEquipmentJframe().getEquipmentJpanel().getBtnrights()[path].dianjisz(2);
        CollectionJadeJframe.getCollectionJadeJframe().getJadeJpanel().getBtnrights()[path].dianjisz(2);
        WorkshopRefiningJframe.getWorkshopRefiningJframe().getWorkshopRefiningJpanel().getCardJpanel().getEquiJpanel().getBtnrights()[path].dianjisz(2);
        TransJframe.getTransJframe().getTransJpanel().getBtnrights()[path].dianjisz(2);
        RuneOperateJframe.getRuneOperateJframe().getOperateJpanel().getBtnrights()[path].dianjisz(2);
        AlchemyJframe.getAlchemyjframe().getalchemyJpanel().getBtnrights()[path].dianjisz(2);
        //属性转移313611232
        ShuxingzhuanyiJframe.getShuxingzhuanyiJframe().getShuxingzhuanyiJpanel().getBtnrights()[path].dianjisz(2);
        PawnJfram.getPawnJfram().getPawnjpanel().getBtnrights()[path].dianjisz(2);

        GoodsListFromServerUntil.PageNumberChange(path);
        ZhuFrame.getZhuJpanel().requestFocus();//切换快捷键失效
    }

    @Override
    public void chooseno() {
        // TODO Auto-generated method stub

    }

    @Override
    public void nochoose(MouseEvent e) {
        // TODO Auto-generated method stub

    }

}
