package org.come.summonequip;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import org.come.Frame.TestpackJframe;
import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.Goodtype;

/**
 * 召唤兽主面板十二个格子监听
 * <p>
 * Title : MouseListenerSummonEquipMain
 * </p>
 * 
 * @author : HGC
 * @date : 2019年7月25日 上午9:34:59
 * @version : 1.0.0
 */
public class MouseListenerSummonEquipMain extends MouseAdapter {
    private int i;
    private JpanelSummonEquipMain jpanelSummonEquipMain;

    public MouseListenerSummonEquipMain(int i, JpanelSummonEquipMain jpanelSummonEquipMain) {
        this.i = i;
        this.jpanelSummonEquipMain = jpanelSummonEquipMain;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON3) {
            Goodstable goodstable = GoodsListFromServerUntil.getSummonGoods(i);
            if (goodstable == null) {
                return;
            }
            if (Goodtype.isSummonEquip(goodstable.getType())) {
                if (JframeReclaimSkillMain.getJframeReclaimSkillMain().isVisible()) {
                    ZhuFrame.getZhuJpanel().addPrompt2("请先做完更换技能操作");
                    return;
                }
                jpanelSummonEquipMain.chooseEquip(goodstable);
                jpanelSummonEquipMain.getAwakenSkill();
            } else {
                if (jpanelSummonEquipMain.getSummonEquipMenuType() == 1 && jpanelSummonEquipMain.getRadioBtnType() == 1) {
                    cultivate(goodstable);
                } else if (jpanelSummonEquipMain.getSummonEquipMenuType() == 1
                        && jpanelSummonEquipMain.getRadioBtnType() == 2) {
                    ZhuFrame.getZhuJpanel().addPrompt2("选中的物品必须为召唤兽装备");
                } else if (jpanelSummonEquipMain.getSummonEquipMenuType() == 2
                        && jpanelSummonEquipMain.getRadioBtnType() == 1) {
                    washSkill(goodstable);
                } else if (jpanelSummonEquipMain.getSummonEquipMenuType() == 2
                        && jpanelSummonEquipMain.getRadioBtnType() == 2) {
                    anewSkill(goodstable);
                } else if (jpanelSummonEquipMain.getSummonEquipMenuType() == 3
                        && jpanelSummonEquipMain.getRadioBtnType() == 1) {
                    ZhuFrame.getZhuJpanel().addPrompt2("请选择召唤兽装备");
                    return;
                } else if (jpanelSummonEquipMain.getSummonEquipMenuType() == 3
                        && jpanelSummonEquipMain.getRadioBtnType() == 2) {
                    openSkill(goodstable);
                }
            }
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        Goodstable goodstable = GoodsListFromServerUntil.getSummonGoods(i);
        if (goodstable != null) {
            ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        TestpackJframe.getTestpackJframe().getJpac().ClearText();
        ZhuFrame.getZhuJpanel().cleargoodtext();
    }

    /** 选中召唤兽材料 */
    public void chooseGoods(Goodstable goodstable) {
        // 选中物品
        jpanelSummonEquipMain.setChooseGoods(goodstable.getRgid());
        jpanelSummonEquipMain.getEquipImgTwo().setText("");
        jpanelSummonEquipMain.getEquipImgTwo().setIcon(
                GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(), 55, 53));
    }

    /**
     * 培养界面选中材料
     */
    public void cultivate(Goodstable goodstable) {

        if (goodstable.getType() == 513) {
            chooseGoods(goodstable);
        } else {
            ZhuFrame.getZhuJpanel().addPrompt2("选中的物品必须是玄铁晶石或者召唤兽装备");
        }
    }

    /** 重洗技能选中材料 */
    public void washSkill(Goodstable goodstable) {
        if (goodstable.getType() == 513) {
            getWashGoodsLabsGoods(goodstable, 0);
        } else if (goodstable.getType() == 497) {
            getWashGoodsLabsGoods(goodstable, 1);
        } else if (goodstable.getType() == 498) {
            getWashGoodsLabsGoods(goodstable, 2);
        }
    }

    /**
     * 选中重洗技能的材料时<br>
     * i=0玄铁晶石<br>
     * i=1内丹精华<br>
     * 当i>1时为九彩
     */
    public void getWashGoodsLabsGoods(Goodstable goodstable, int i) {
        if (i > 1) {
            int num = 0;
            for (int j = 2; j < jpanelSummonEquipMain.getChooseWashGoods().length; j++) {
                jpanelSummonEquipMain.recoverWashGoodsLabs(j);
            }
            for (int j = 2; j < jpanelSummonEquipMain.getChooseWashGoods().length; j++) {
                if (jpanelSummonEquipMain.getChooseWashGoods()[j] == null) {
                    if (goodstable.getUsetime() > num) {
                        jpanelSummonEquipMain.getWashGoodsLabs()[j].setText("");
                        jpanelSummonEquipMain.getChooseWashGoods()[j] = goodstable;
                        jpanelSummonEquipMain.getWashGoodsLabs()[j].setIcon(GoodsListFromServerUntil.imgpathAdaptive(
                                goodstable.getSkin(), 39, 39));
                        num++;
                    }
                }
            }
        } else {
            jpanelSummonEquipMain.getWashGoodsLabs()[i].setText("");
            jpanelSummonEquipMain.getChooseWashGoods()[i] = goodstable;
            jpanelSummonEquipMain.getWashGoodsLabs()[i].setIcon(GoodsListFromServerUntil.imgpathAdaptive(
                    goodstable.getSkin(), 39, 39));
        }
    }

    /** 重悟技能 */
    public void anewSkill(Goodstable goodstable) {
        if (515 == goodstable.getType()) {
            chooseGoods(goodstable);
        } else {
            ZhuFrame.getZhuJpanel().addPrompt2("选中的物品必须是隐月神石或者召唤兽装备");
        }
    }

    /** 开启觉醒 */
    public void openSkill(Goodstable goodstable) {
        if (514 == goodstable.getType()) {
            chooseGoods(goodstable);
        } else {
            ZhuFrame.getZhuJpanel().addPrompt2("选中的物品必须是千年魂石或者召唤兽装备");
        }
    }

}
