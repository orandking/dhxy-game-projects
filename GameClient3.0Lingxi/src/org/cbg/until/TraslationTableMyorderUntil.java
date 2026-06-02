package org.cbg.until;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.Border;

import org.cbg.entity.Roleorder;
import org.cbg.panel.TraslationMyMainMyorderModelJpanel;
import org.come.until.SrcollPanelUI;

public class TraslationTableMyorderUntil extends JPanel {

    /**
     * 我的收藏阁我的订单
     * 
     * @param jScrollPane
     * @param geshu
     *            多少条数据
     */
    public static void TableModel(JScrollPane jScrollPane, int geshu) {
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
        for (int i = 0; i < geshu; i++) {
            final TraslationMyMainMyorderModelJpanel traslationMyMainMyorderModelJpanel = new TraslationMyMainMyorderModelJpanel();
            traslationMyMainMyorderModelJpanel.setBounds(0, i * 50, 550, 50);
            traslationMyMainMyorderModelJpanel.addMouseListener(new MouseListener() {

                @Override
                public void mouseReleased(MouseEvent e) {
                    // TODO Auto-generated method stub

                }

                @Override
                public void mousePressed(MouseEvent e) {
                    // TODO Auto-generated method stub

                }

                @Override
                public void mouseExited(MouseEvent e) {
                    // TODO Auto-generated method stub
                    traslationMyMainMyorderModelJpanel.setBackground(null);
                    traslationMyMainMyorderModelJpanel.setOpaque(false);
                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    // TODO Auto-generated method stub
                    traslationMyMainMyorderModelJpanel.setBackground(Color.gray);
                    traslationMyMainMyorderModelJpanel.setOpaque(true);
                }

                @Override
                public void mouseClicked(MouseEvent e) {
                    // TODO Auto-generated method stub
                }
            });
            jPanel.add(traslationMyMainMyorderModelJpanel);
        }

        jPanel.setPreferredSize(new Dimension(565, 50 * geshu));
        jScrollPane.updateUI();
        jScrollPane.invalidate();
        jScrollPane.validate();
        jScrollPane.repaint();
    }

    /**
     * 我的收藏阁我的订单（数据修改）
     * 
     * @param jScrollPane
     * @param geshu
     *            多少条数据
     */
    public static void TableModel(JScrollPane jScrollPane, List<Roleorder> roleordersList) {

        /**
         * 设置监听
         */
        class MListener implements MouseListener {

            @Override
            public void mouseReleased(MouseEvent e) {
                // TODO Auto-generated method stub

            }

            @Override
            public void mousePressed(MouseEvent e) {
                // TODO Auto-generated method stub

            }

            @Override
            public void mouseExited(MouseEvent e) {
                // TODO Auto-generated method stub
                JPanel source = (JPanel) e.getSource();
                source.setBackground(null);
                source.setOpaque(false);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                // TODO Auto-generated method stub
                JPanel source = (JPanel) e.getSource();
                source.setBackground(Color.gray);
                source.setOpaque(true);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub
            }
        }

        /**
         * 表格
         */
        // JPanel jPanel = new JPanel();
        // jPanel.setBackground(null);
        // jPanel.setOpaque(false);
        // jPanel.setBorder(null);
        // jPanel.setLayout(null);
        JPanel view = (JPanel) jScrollPane.getViewport().getView();
        view.removeAll();
        view.repaint();
        jScrollPane.getVerticalScrollBar().setUI(new SrcollPanelUI());
        jScrollPane.setViewportView(view);
        jScrollPane.setOpaque(false);
        jScrollPane.setBorder(null);
        jScrollPane.getViewport().setOpaque(false);
        Border js = BorderFactory.createEmptyBorder();
        jScrollPane.setBorder(js);
        jScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        jScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        for (int i = 0; i < roleordersList.size(); i++) {
            TraslationMyMainMyorderModelJpanel traslationMyMainMyorderModelJpanel = new TraslationMyMainMyorderModelJpanel(
                    roleordersList.get(i));
            traslationMyMainMyorderModelJpanel.setBounds(0, i * 50, 550, 50);
            MListener m = new MListener();
            traslationMyMainMyorderModelJpanel.addMouseListener(m);
            view.add(traslationMyMainMyorderModelJpanel);
        }

        view.setPreferredSize(new Dimension(565, 50 * roleordersList.size()));
        jScrollPane.updateUI();
        jScrollPane.invalidate();
        jScrollPane.validate();
        jScrollPane.repaint();
    }
}
