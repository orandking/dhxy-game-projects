package org.come.mouslisten;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.List;

import javax.swing.BorderFactory;

import org.come.Jpanel.AlreadyRecordedJpanel;
import org.come.bean.IncludedPart;
import org.come.entity.PartJade;
import org.come.until.AccessSuitMsgUntil;
import org.come.until.CutButtonImage;
import org.come.until.UserMessUntil;

public class IncludedPartsMpuslisten implements MouseListener {

    private int index;
    private AlreadyRecordedJpanel recordedJpanel;

    public IncludedPartsMpuslisten(int index, AlreadyRecordedJpanel recordedJpanel) {
        this.index = index;
        this.recordedJpanel = recordedJpanel;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (recordedJpanel.getSuitid() <= 0) {
            return;
        }
        // 清空界面
        recordedJpanel.getTextField().setText("");
        recordedJpanel.setMoney(null);
        recordedJpanel.setSxlxz(null);
        // 选中醒目框
        for (int i = 0, size = recordedJpanel.getLabSuitParts().length; i < size; i++) {
            recordedJpanel.getLabSuitParts()[i].setBorder(BorderFactory.createEmptyBorder());
        }
        recordedJpanel.getLabSuitParts()[index].setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
        // 激活图标
        recordedJpanel.getLabAct().setBtn(-1);
        recordedJpanel.getLabAct().setForeground(Color.GRAY);
        recordedJpanel.getLabAct().setIcon(CutButtonImage.getImage("inkImg/button/36.png", -1, -1));
        // 获取已收录套装的信息
        List<IncludedPart> parts = AccessSuitMsgUntil.getIncludedMsg(recordedJpanel.getSuitid());
        if (parts != null && parts.size() > 0 && (index < parts.size())) {
            // 判断是否已有符录
            if (parts.get(index).getNumber() == 1) {
                recordedJpanel.getTextField().setText("1");
                List<String> partlist = AccessSuitMsgUntil.returnPartsList(UserMessUntil.getAllSuit().getRolesuit()
                        .get(recordedJpanel.getSuitid()).getHaveParts());
                // 该套装有多少个部件
                int num = partlist.size();
                recordedJpanel.setMoney(new BigDecimal(10000000));
                recordedJpanel.setSxlxz(new BigDecimal(10));
                PartJade jade = new PartJade(recordedJpanel.getSuitid(), Integer.parseInt(parts.get(index).getPartid()));
                jade.setJade(1, 1);
                recordedJpanel.getGoodstableBean().setPartJade(jade);
            } else {
                // 判断是否仅剩这个部件未得到
                if (AccessSuitMsgUntil.isActivate(parts, index)) {
                    // 激活图标
                    recordedJpanel.getLabAct().setBtn(1);
                    recordedJpanel.getLabAct().setForeground(Color.WHITE);
                    try {
                        recordedJpanel.getLabAct().setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                    } catch (Exception e1) {
                        // TODO Auto-generated catch block
                        e1.printStackTrace();
                    }
                    PartJade jade = new PartJade(recordedJpanel.getSuitid(), Integer.parseInt(parts.get(index).getPartid()));
                    recordedJpanel.getGoodstableBean().setPartJade(jade);
                }
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

}
