package org.cbg.until;

import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.Border;

import org.come.until.SrcollPanelUI;

public class TraslationTableRuleUntil extends JPanel {

    public TraslationTableRuleUntil() {
        // TODO Auto-generated constructor stub
    }

    /**
     * 
     * @param jScrollPane
     * @param geshu
     *            多少条数据
     */
    public static void TableModel(JScrollPane jScrollPane, JTextArea geshu) {
        /**
         * 表格
         */
        JPanel jPanel = new JPanel();
        jPanel.setBackground(null);
        jPanel.setOpaque(false);
        jPanel.setBorder(null);
        jPanel.setLayout(null);
        jScrollPane.getVerticalScrollBar().setUI(new SrcollPanelUI());
        jScrollPane.setViewportView(jPanel);
        jScrollPane.setOpaque(false);
        jScrollPane.setBorder(null);
        jScrollPane.getViewport().setOpaque(false);
        Border js = BorderFactory.createEmptyBorder();
        jScrollPane.setBorder(js);
        jScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        jScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jPanel.add(geshu);
        // for (int i = 0; i < geshu; i++) {
        // final TraslationWantSendJishoushangpinFenleiZhaohuanshouModelJpanel
        // traslationWantSendJishoushangpinFenleiZhaohuanshouModelJpanel = new
        // TraslationWantSendJishoushangpinFenleiZhaohuanshouModelJpanel();
        // traslationWantSendJishoushangpinFenleiZhaohuanshouModelJpanel.setBounds(0,
        // i * 50, 550, 50);
        // traslationWantSendJishoushangpinFenleiZhaohuanshouModelJpanel.addMouseListener(new
        // MouseListener() {
        //
        // @Override
        // public void mouseReleased(MouseEvent e) {
        // // TODO Auto-generated method stub
        //
        // }
        //
        // @Override
        // public void mousePressed(MouseEvent e) {
        // // TODO Auto-generated method stub
        //
        // }
        //
        // @Override
        // public void mouseExited(MouseEvent e) {
        // // TODO Auto-generated method stub
        // traslationWantSendJishoushangpinFenleiZhaohuanshouModelJpanel.setBackground(null);
        // traslationWantSendJishoushangpinFenleiZhaohuanshouModelJpanel.setOpaque(false);
        // }
        //
        // @Override
        // public void mouseEntered(MouseEvent e) {
        // // TODO Auto-generated method stub
        // traslationWantSendJishoushangpinFenleiZhaohuanshouModelJpanel.setBackground(Color.gray);
        // traslationWantSendJishoushangpinFenleiZhaohuanshouModelJpanel.setOpaque(true);
        // }
        //
        // @Override
        // public void mouseClicked(MouseEvent e) {
        // // TODO Auto-generated method stub
        // }
        // });
        // jPanel.add(traslationWantSendJishoushangpinFenleiZhaohuanshouModelJpanel);
        // }

        jPanel.setPreferredSize(new Dimension(geshu.getWidth(), geshu.getHeight()));
        jScrollPane.updateUI();
        jScrollPane.invalidate();
        jScrollPane.validate();
        jScrollPane.repaint();
    }

}
