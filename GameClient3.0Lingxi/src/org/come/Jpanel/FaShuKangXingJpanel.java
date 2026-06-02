package org.come.Jpanel;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.come.gltools.HuanPiConfig;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;

import com.tool.tcpimg.UIUtils;

public class FaShuKangXingJpanel extends JPanel {
    private DefaultListModel<String> dlm;
    private DefaultListModel<String> dlm1;

    public DefaultListModel<String> getDlm() {
        return dlm;
    }

    public void setDlm(DefaultListModel<String> dlm) {
        this.dlm = dlm;
    }

    public DefaultListModel<String> getDlm1() {
        return dlm1;
    }

    public void setDlm1(DefaultListModel<String> dlm1) {
        this.dlm1 = dlm1;
    }

    public JList<String> getListNo1() {
        return listNo1;
    }

    public void setListNo1(JList<String> listNo1) {
        this.listNo1 = listNo1;
    }

    public JList<String> getListNo2() {
        return listNo2;
    }

    public void setListNo2(JList<String> listNo2) {
        this.listNo2 = listNo2;
    }

    private JList<String> listNo1;
    private JList<String> listNo2;

    /** 1法术抗性 2法术增强 3物理属性 4五行属性 5其他属性 */
    private int type;

    public FaShuKangXingJpanel(int type) {
        this.type = type;
        this.setBackground(new Color(0, 0, 0, 0));
        // this.setPreferredSize(new Dimension(290, 200));
        this.setLayout(null);
        dlm = new DefaultListModel<String>();

        dlm1 = new DefaultListModel<String>();

        listNo1 = new JList<String>();
        // listNo1.setBounds(20, 26, 130, 300);
        listNo1.setForeground(Color.white);
        listNo1.setFont(UIUtils.TEXT_FONT);
        listNo1.setBackground(UIUtils.Color_BACK);
        listNo1.setModel(dlm);

        listNo1.addMouseListener(new MouseListener() {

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

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                // TODO Auto-generated method stub

            }

            @Override
            public void mouseClicked(MouseEvent e) {
                // 打开了窗体
                if (e.isMetaDown()) {// 检测鼠标右键单击
                    FormsManagement.HideForm(8);
                }

            }
        });
        this.add(listNo1);
        listNo2 = new JList<String>();
        // listNo2.setBounds(150, 26, 130, 100);
        listNo2.setOpaque(false);
        listNo2.setForeground(Color.white);
        listNo2.setFont(UIUtils.TEXT_FONT);
        listNo2.setBackground(UIUtils.Color_BACK);
        listNo2.setModel(dlm1);
        listNo2.addMouseListener(new MouseListener() {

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

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                // TODO Auto-generated method stub

            }

            @Override
            public void mouseClicked(MouseEvent e) {
                // 打开了窗体
                if (e.isMetaDown()) {// 检测鼠标右键单击
                    FormsManagement.HideForm(8);
                }

            }
        });
        this.add(listNo2);

        // this.pack();
    }

    private ImageIcon icon;
    private ImageIcon iconBack = new ImageIcon("inkImg/background/93.png");
    private ImageIcon iconBottom = CutButtonImage.getImage("inkImg/background/94.png", -1, -1);

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        if (icon == null) {
           switch (type) {
               case 1:
                   icon = CutButtonImage.getImage("inkImg/background/91.png", -1, -1);
                   break;
               case 2:
                   icon = CutButtonImage.getImage("inkImg/background/92.png", -1, -1);
                   break;
               case 3:
                   icon = CutButtonImage.getImage("inkImg/background/97.png", -1, -1);
                   break;
               case 4:
                   icon = CutButtonImage.getImage("inkImg/background/96.png", -1, -1);
                   break;
               case 5:
                   icon = CutButtonImage.getImage("inkImg/background/95.png", -1, -1);
                   break;
               default:
                   break;
           }
        }
        // 设置背景
        if (this.getHeight() > 34)
            g.drawImage(iconBack.getImage(), 0, 4, 290, this.getHeight() - 8, this);
        // 设置底框
        if (this.getHeight() > 34)
            g.drawImage(iconBottom.getImage(), 0, this.getHeight() - 4, 290, 4, this);

        g.drawImage(icon.getImage(), 0, 0, 290, 24, this);
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public ImageIcon getIconBack() {
        return iconBack;
    }

    public void setIconBack(ImageIcon iconBack) {
        this.iconBack = iconBack;
    }

    public ImageIcon getIconBottom() {
        return iconBottom;
    }

    public void setIconBottom(ImageIcon iconBottom) {
        this.iconBottom = iconBottom;
    }
}
