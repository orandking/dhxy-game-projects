package org.skill.panel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;

import org.come.until.SrcollPanelUI;

import com.tool.tcpimg.UIUtils;

/** 可选框背景 */

public class SkillSMSelectOptionJpanel extends JPanel {

    private String backPath;
    private int width, heigth;
    private JList<String> jlist;
    private DefaultListModel<String> listModel;

    public JList<String> getJlist() {
        if (jlist == null) {
            jlist = new JList<String>();
            jlist.setSelectionBackground(new Color(122, 117, 112));
            jlist.setSelectionForeground(Color.white);
            jlist.setForeground(Color.white);
            jlist.setFont(UIUtils.TEXT_HY16);
            jlist.setBackground(UIUtils.Color_BACK); // 设置列表框为透明背景
            jlist.setOpaque(false);
            jlist.setModel(getListModel());
        }
        return jlist;
    }

    public void setJlist(JList<String> jlist) {
        this.jlist = jlist;
    }

    public DefaultListModel<String> getListModel() {
        if (listModel == null) {
            listModel = new DefaultListModel<String>();
        }
        return listModel;
    }

    public void setListModel(DefaultListModel<String> listModel) {
        this.listModel = listModel;
    }

    public String getBackPath() {
        return backPath;
    }

    public void setBackPath(String backPath) {
        this.backPath = backPath;
    }

    @Override
	public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeigth() {
        return heigth;
    }

    public void setHeigth(int heigth) {
        this.heigth = heigth;
    }

    public SkillSMSelectOptionJpanel(int width, int heigth, String backPath, String[] rowData) {
        // TODO Auto-generated constructor stub
        this.width = width;
        this.heigth = heigth;
        this.backPath = backPath;
        this.setPreferredSize(new Dimension(width, heigth));
        this.setLayout(null);
        this.setOpaque(true);
        // 滚动条
        JScrollPane jScrollPane = new JScrollPane(getJlist());
        jScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane.getVerticalScrollBar().setUI(new SrcollPanelUI());
        jScrollPane.getViewport().setOpaque(false);
        jScrollPane.setOpaque(false);
        jScrollPane.setBounds(0, 0, width + 2, heigth - 1);
        jScrollPane.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        this.add(jScrollPane);
        if(rowData != null){
            for (int i = 0; i < rowData.length; i++) {
                getListModel().add(i, rowData[i]);
            }
        }
    }
    
    /**修改展示内容*/
    public void clearModelContent(String[] rowData){
        getListModel().clear();
        if(rowData != null){
            for (int i = 0; i < rowData.length; i++) {
                getListModel().add(i, rowData[i]);
            }
        }
    }

    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        if (icon == null) {
            icon = new ImageIcon(backPath);
        }
        g.drawImage(icon.getImage(), 0, 0, width, heigth, this);
    }
}
