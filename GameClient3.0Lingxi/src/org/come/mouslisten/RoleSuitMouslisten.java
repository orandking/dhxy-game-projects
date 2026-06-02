package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;

import javax.swing.ImageIcon;

import org.come.Frame.ZhuFrame;
import org.come.Jpanel.UpgradeJpanel;
import org.come.Jpanel.WashJpanel;
import org.come.entity.Goodstable;
import org.come.entity.PartJade;
import org.come.until.AccessSuitMsgUntil;
import com.tool.role.RoleData;

public class RoleSuitMouslisten implements MouseListener {

    private int index;
    private WashJpanel washJpanel;
    private UpgradeJpanel upgradeJpanel;
    private int page;

    public RoleSuitMouslisten(int index, WashJpanel washJpanel, UpgradeJpanel upgradeJpanel) {
        this.index = index;
        this.washJpanel = washJpanel;
        this.upgradeJpanel = upgradeJpanel;
        this.page = page;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON3) {
            List<Goodstable> listrolesuit = AccessSuitMsgUntil.accessIdlEqu(2);// 获取套装
            if (listrolesuit == null) {
                return;
            }
            if ((index + WashJpanel.page * 21 + 1) > listrolesuit.size()) {
                return;
            }
            Goodstable goodstable = null;
            if (listrolesuit.get(index + WashJpanel.page * 21) != null) {
                goodstable = listrolesuit.get(index + WashJpanel.page * 21);
            }
            if (goodstable == null) {
                return;
            }
            if (goodstable.getGoodlock() == 1) {
                ZhuFrame.getZhuJpanel().addPrompt("套装 " + goodstable.getGoodsname() + " 处于加锁状态");
                return;
            }
            // 洗炼面板
            if (washJpanel != null) {
                WashJpanel.getLabSet().setIcon(
                        new ImageIcon(new ImageIcon("img/item/" + goodstable.getSkin() + ".png").getImage()
                                .getScaledInstance(50, 50, 10)));
                WashJpanel.getGoodstableBean().setGoodstable(goodstable);
                for (int i = 0; i < 4; i++) {
                    WashJpanel.getLabsx()[i].setText("");
                }
                // 将原属性放上去
                List<String> attr = AccessSuitMsgUntil.getSuitAttr(AccessSuitMsgUntil.getExtra(goodstable.getValue(),
                        "套装属性"));
                if (attr == null)
                    return;
                int index = attr.size() >= 4 ? 4 : attr.size();
                for (int i = 0; i < index; i++) {
                    WashJpanel.getLabsx()[i].setText(attr.get(i));
                }
            }
            // 套装升级面板
            if (upgradeJpanel != null) {
                // 还原界面
                UpgradeJpanel.setGoodstable(null);
                UpgradeJpanel.getLabtz2().setIcon(null);
                // 先判断这个套装是否已是最高级别的套装
                UpgradeJpanel.getLabtz1().setIcon(
                        new ImageIcon(new ImageIcon("img/item/" + goodstable.getSkin() + ".png").getImage()
                                .getScaledInstance(50, 50, 10)));
                // 查找自己是否有高等级的玉符
                String suitname = goodstable.getGoodsname().split("\\·")[0];
                // int partid = Goodtype.EquipmentType(goodstable.getType());
                int partid = -1;
                partid = Integer.parseInt(goodstable.getValue().split("\\|")[1].split("=")[1]);
                if (partid != -1) {
                    PartJade jade = RoleData.getRoleData().getPackRecord()
                            .getPartJade(AccessSuitMsgUntil.returnSuitID(suitname), partid);
                    if (!jade.isJade()) {
                        // 获取当前套装品质
                        int pz = AccessSuitMsgUntil.returnJadeType(AccessSuitMsgUntil.returnnewEx(0,
                                AccessSuitMsgUntil.getExtra(goodstable.getValue(), "套装属性")));// 获取套装当前品质
                        if (pz < 5 && jade.getJade(pz + 1) > 0) {// 有高等级的玉符
                            UpgradeJpanel.getGoodstableBean().setPartJade(jade);
                            UpgradeJpanel.getGoodstableBean().setType((pz + 1));
                            // 将玉符图片展示出来
                            UpgradeJpanel.getLabyf().setIcon(
                                    new ImageIcon(new ImageIcon("img/item/tzyf" + (pz + 1) + ".png").getImage()
                                            .getScaledInstance(50, 50, 10)));
                        }
                    }
                }
                UpgradeJpanel.getGoodstableBean().setGoodstable(goodstable);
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
        List<Goodstable> listrolesuit = AccessSuitMsgUntil.accessIdlEqu(2);// 获取套装
        Goodstable goodstable = null;
        if (washJpanel != null) {
            if ((index + WashJpanel.page * 21 + 1) > listrolesuit.size()) {
                return;
            }
            if (listrolesuit.get(index + WashJpanel.page * 21) != null) {
                goodstable = listrolesuit.get(index + WashJpanel.page * 21);
            }
        }
        if (upgradeJpanel != null) {
            if ((index + UpgradeJpanel.page * 21 + 1) > listrolesuit.size()) {
                return;
            }
            if (listrolesuit.get(index + UpgradeJpanel.page * 21) != null) {
                goodstable = listrolesuit.get(index + UpgradeJpanel.page * 21);
            }
        }
        if (goodstable != null) {
            ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub
        ZhuFrame.getZhuJpanel().cleargoodtext();
    }

}
