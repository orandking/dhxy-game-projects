package org.cbg.until;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.Border;

import org.cbg.entity.Message;
import org.cbg.panel.TraslationMyMessageModelJpanel;
import org.come.until.SrcollPanelUI;

public class TraslationTableMyMessageUntil extends JPanel {

    public TraslationTableMyMessageUntil() {
        // TODO Auto-generated constructor stub
    }

    /**
     * 藏宝阁之消息面板
     * 
     * @param jScrollPane
     * @param geshu
     *            多少条数据
     */
    public static void TableModel(JScrollPane jScrollPane, int geshu) {

        /**
         * 创建监听
         */
        class MListener extends MouseAdapter {
            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub
                // 获取当前鼠标所在的组件
                JPanel source = (JPanel) e.getSource();

                // /**
                // * 展示消息变动详细框
                // */
                // FormsManagement.showForm(80);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                // TODO Auto-generated method stub
                // 获取当前鼠标所在的组件
                JPanel source = (JPanel) e.getSource();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                // TODO Auto-generated method stub
                // 获取当前鼠标所在的组件
                JPanel source = (JPanel) e.getSource();
                source.setBackground(Color.gray);
                source.setOpaque(true);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                // TODO Auto-generated method stub
                // 获取当前鼠标所在的组件
                JPanel source = (JPanel) e.getSource();

                source.setBackground(Color.gray);
                source.setOpaque(true);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // TODO Auto-generated method stub
                // 获取当前鼠标所在的组件
                JPanel source = (JPanel) e.getSource();
                source.setBackground(null);
                source.setOpaque(false);

            }
        }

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
            final TraslationMyMessageModelJpanel traslationMyMessageModelJpanel = new TraslationMyMessageModelJpanel();
            traslationMyMessageModelJpanel.setBounds(0, i * 50, 550, 50);
            MListener m = new MListener();
            traslationMyMessageModelJpanel.addMouseListener(m);
            jPanel.add(traslationMyMessageModelJpanel);
        }

        jPanel.setPreferredSize(new Dimension(565, 50 * geshu));
        jScrollPane.updateUI();
        jScrollPane.invalidate();
        jScrollPane.validate();
        jScrollPane.repaint();
    }

    /**
     * 藏宝阁之消息面板
     * 
     * @param jScrollPane
     * @param geshu
     *            多少条数据
     */
    public static void TableModel(JScrollPane jScrollPane, List<Message> messageList) {

        /**
         * 创建监听
         */
        class MListener extends MouseAdapter {
            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub
                // 获取当前鼠标所在的组件
                JPanel source = (JPanel) e.getSource();
                // /**
                // * 展示消息变动详细框
                // */
                // FormsManagement.showForm(80);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                // TODO Auto-generated method stub
                // 获取当前鼠标所在的组件
                JPanel source = (JPanel) e.getSource();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                // TODO Auto-generated method stub
                // 获取当前鼠标所在的组件
                JPanel source = (JPanel) e.getSource();
                source.setBackground(Color.gray);
                source.setOpaque(true);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                // TODO Auto-generated method stub
                // 获取当前鼠标所在的组件
                JPanel source = (JPanel) e.getSource();

                source.setBackground(Color.gray);
                source.setOpaque(true);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // TODO Auto-generated method stub
                // 获取当前鼠标所在的组件
                JPanel source = (JPanel) e.getSource();
                source.setBackground(null);
                source.setOpaque(false);

            }
        }

        /**
         * 表格
         */
        // JPanel jPanel = new JPanel();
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
        for (int i = 0; i < messageList.size(); i++) {
            final TraslationMyMessageModelJpanel traslationMyMessageModelJpanel = new TraslationMyMessageModelJpanel(
                    messageList.get(i));
            traslationMyMessageModelJpanel.setBounds(0, i * 50, 550, 50);
            MListener m = new MListener();
            traslationMyMessageModelJpanel.addMouseListener(m);
            view.add(traslationMyMessageModelJpanel);
        }

        view.setPreferredSize(new Dimension(565, 50 * messageList.size()));
        jScrollPane.updateUI();
        jScrollPane.invalidate();
        jScrollPane.validate();
        jScrollPane.repaint();
    }

}
