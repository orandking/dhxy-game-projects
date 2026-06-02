package org.come.zdlh;

import com.tool.tcpimg.UIUtils;
import org.come.until.ScrollUI;
import org.come.until.SrcollPanelUI;

import javax.swing.*;
import java.awt.*;
import java.awt.image.ImageObserver;



public class ZdlhOptionJpanel extends JPanel
{
    private String backPath;
    private int width;
    private int heigth;
    private JList<String> jlist;
    private DefaultListModel<String> listModel;
    public static JScrollPane jScrollPane;
    private ImageIcon iconS;
    private ImageIcon iconH;
    private ImageIcon iconD;

    public JList<String> getJlist() {
        if (this.jlist == null) {
            (this.jlist = new JList()).setSelectionBackground(new Color(122, 117, 112));
            this.jlist.setSelectionForeground(Color.white);
            this.jlist.setForeground(Color.white);
            this.jlist.setFont(UIUtils.TEXT_FONT1);
            this.jlist.setBackground(UIUtils.Color_BACK);
            this.jlist.setOpaque(false);
            this.jlist.setModel(this.getListModel());
        }
        return this.jlist;
    }

    public void setJlist(final JList<String> jlist) {
        this.jlist = jlist;
    }

    public DefaultListModel<String> getListModel() {
        if (this.listModel == null) {
            this.listModel = new DefaultListModel();
        }
        return this.listModel;
    }

    public void setListModel(final DefaultListModel<String> listModel) {
        this.listModel = listModel;
    }

    public String getBackPath() {
        return this.backPath;
    }

    public void setBackPath(final String backPath) {
        this.backPath = backPath;
    }

    @Override
    public int getWidth() {
        return this.width;
    }

    public void setWidth(final int width) {
        this.width = width;
    }

    public int getHeigth() {
        return this.heigth;
    }

    public void setHeigth(final int heigth) {
        this.heigth = heigth;
    }

    public ZdlhOptionJpanel(final int width, final int heigth, final String[] rowData) {
        this.width = width;
        this.heigth = heigth;
        this.setPreferredSize(new Dimension(width, heigth));
        this.setLayout(null);
        this.setOpaque(true);
        (ZdlhOptionJpanel.jScrollPane = new JScrollPane(this.getJlist())).setVerticalScrollBarPolicy(22);
        ZdlhOptionJpanel.jScrollPane.getVerticalScrollBar().setUI(new ScrollUI());
        ZdlhOptionJpanel.jScrollPane.getViewport().setOpaque(false);
        ZdlhOptionJpanel.jScrollPane.setOpaque(false);
        ZdlhOptionJpanel.jScrollPane.setBounds(0, 0, width, heigth - 1);
        ZdlhOptionJpanel.jScrollPane.setBorder(BorderFactory.createEmptyBorder());
        ZdlhOptionJpanel.jScrollPane.setHorizontalScrollBarPolicy(31);
        this.add((Component) ZdlhOptionJpanel.jScrollPane);
        if (rowData != null) {
            int i = 0;
            while (i < rowData.length) {
                this.getListModel().add(i, rowData[i]);
                ++i;
            }
        }
    }

    public void clearModelContent(final String[] rowData) {
        this.getListModel().clear();
        if (rowData != null) {
            int i = 0;
            while (i < rowData.length) {
                this.getListModel().add(i, rowData[i]);
                ++i;
            }
        }
    }

    @Override
    protected void paintComponent(final Graphics g) {
        super.paintComponent(g);

            ZdlhOptionJpanel.jScrollPane.getVerticalScrollBar().setUI(new SrcollPanelUI());
            ZdlhOptionJpanel.jScrollPane.getViewport().setViewSize(new Dimension(this.jlist.getWidth(), this.jlist.getHeight() + 1));
            ZdlhOptionJpanel.jScrollPane.setBounds(2, 4, this.width, this.heigth - 6);
            this.iconH = new ImageIcon("inkImg/button/xln100x.png");
            g.drawImage(this.iconH.getImage(), 0, 0, this.width, this.heigth, (ImageObserver)this);
    }

    public static JScrollPane getjScrollPane() {
        return ZdlhOptionJpanel.jScrollPane;
    }

}
