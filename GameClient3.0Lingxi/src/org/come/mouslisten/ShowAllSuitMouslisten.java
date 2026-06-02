package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.tree.DefaultTreeModel;

import org.come.Jpanel.CollectionJadeJpanel;
import org.come.Jpanel.ExchangeValueJpanel;
import org.come.Jpanel.JadeUpJpanel;
import org.come.Jpanel.SynthesisJpanel;
import org.come.until.AccessSuitMsgUntil;

public class ShowAllSuitMouslisten implements MouseListener {

    private ExchangeValueJpanel valueJpanel;// 兑换灵修值面板
    private CollectionJadeJpanel jadeJpanel;// 收录玉符面板
    private SynthesisJpanel synthesisJpanel;// 套装合成面板
    private JadeUpJpanel jadeUpJpanel;// 玉符升级面板

    public ShowAllSuitMouslisten(ExchangeValueJpanel valueJpanel, CollectionJadeJpanel jadeJpanel,
            SynthesisJpanel synthesisJpanel, JadeUpJpanel jadeUpJpanel) {
        this.valueJpanel = valueJpanel;
        this.jadeJpanel = jadeJpanel;
        this.synthesisJpanel = synthesisJpanel;
        this.jadeUpJpanel = jadeUpJpanel;
    }

    @Override
    public void mouseClicked(MouseEvent e) {

        if (valueJpanel != null) {
            // 改变展示出来的套装
            ExchangeValueJpanel.showAll = !ExchangeValueJpanel.showAll;
            AccessSuitMsgUntil.showSuitMethod(valueJpanel.getTop(), ExchangeValueJpanel.showAll);
            DefaultTreeModel treeModel = (DefaultTreeModel) valueJpanel.getjTree().getModel();
            treeModel.reload();
        }

        if (jadeJpanel != null) {
            // 改变展示出来的套装
            CollectionJadeJpanel.showAll = !CollectionJadeJpanel.showAll;
            AccessSuitMsgUntil.showSuitMethod(jadeJpanel.getTop(), CollectionJadeJpanel.showAll);
            DefaultTreeModel treeModel = (DefaultTreeModel) jadeJpanel.getjTree().getModel();
            treeModel.reload();
        }

        if (synthesisJpanel != null) {
            // 改变展示出来的套装
            SynthesisJpanel.showAll = !SynthesisJpanel.showAll;
            AccessSuitMsgUntil.showSuitMethod(SynthesisJpanel.getTop(), SynthesisJpanel.showAll);
            DefaultTreeModel treeModel = (DefaultTreeModel) synthesisJpanel.getjTree().getModel();
            treeModel.reload();
        }

        if (jadeUpJpanel != null) {
            // 改变展示出来的套装
            JadeUpJpanel.showAll = !JadeUpJpanel.showAll;
            AccessSuitMsgUntil.showSuitMethod(JadeUpJpanel.getTop(), JadeUpJpanel.showAll);
            DefaultTreeModel treeModel = (DefaultTreeModel) jadeUpJpanel.getjTree().getModel();
            treeModel.reload();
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
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

    }

}
