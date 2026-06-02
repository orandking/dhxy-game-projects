package org.come.Jpanel;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.PetOperationPanelBtn;
import com.tool.btn.goodbtn;
import com.tool.image.ImageMixDeal;
import com.tool.tcpimg.UIUtils;
import org.come.Frame.ZhuFrame;
import org.come.mouslisten.ChoseAlchemyGoodsMouslisten;
import org.come.mouslisten.PetAddPointMouslisten;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.SrcollPanelUI;
import org.come.until.UserMessUntil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class AlchemyJpanel extends JPanel {
    // 列表
    private JList<String> listpet;
    // 列表中的对象
    private DefaultListModel<String> listModel;// 对象

    // 列表中对象的名字颜色
    private Color fontcolor;
    // 滚动条
    private JScrollPane jScrollPane;
    private PetOperationPanelBtn btnalchemy;
    private JLabel labRefined;// 放置炼化石的框框
    private JLabel[] GoodsListLabel = new JLabel[24];// 用来存放24个物品表格
    // 放置4个背包切换按钮
    private goodbtn[] btnrights;
    private ChoseAlchemyGoodsMouslisten[] GoodsListListen = new ChoseAlchemyGoodsMouslisten[24];// 用来存放对方给予自己的表格的监听
    private int Flag = 0;
    private int count = 1;

    public AlchemyJpanel() throws Exception {
        this.setPreferredSize(new Dimension(562, 475));
        this.setLayout(null);
        this.setOpaque(false);
        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 17);
        offBtn.setBounds(562 - 37, 10, 25, 25);
        this.add(offBtn);
        // 添加组件
        // 宠物列表对象
        listModel = new DefaultListModel<String>();
        // labgundong.setBounds(123, 268, 17, 152);
        // this.add(labgundong);
        // 宠物列表
        listpet = new JList<String>();
        listpet.setOpaque(false);
        listpet.setSelectionBackground(new Color(33, 42, 52));
        fontcolor = Color.GREEN;
        listpet.setSelectionForeground(fontcolor);
        listpet.setForeground(fontcolor);
        listpet.setFont(new Font("微软雅黑", 0, 14));
        listpet.setBackground(UIUtils.Color_BACK); // 设置列表框为透明背景
        listpet.setOpaque(false);
        listpet.setModel(listModel);
        listpet.addMouseListener(new MouseListener() {
            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mousePressed(MouseEvent e) {
                if (listpet.getSelectedIndex() != -1) {
                    UserMessUntil.setChosePetMes(UserMessUntil.getPetListTable().get(listpet.getSelectedIndex()));
                    PetAddPointMouslisten.showPetValue();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {

                ZhuFrame.getZhuJpanel().pettext();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                if (UserMessUntil.getChosePetMes() != null) {
                    ZhuFrame.getZhuJpanel().creatpettext(UserMessUntil.getChosePetMes());
                }
            }

            @Override
            public void mouseClicked(MouseEvent e) {

                // 打开了窗体
                if (e.isMetaDown()) {// 检测鼠标右键单击
                    FormsManagement.HideForm(17);
                }

            }
        });

        // 宠物列表滚动条
        jScrollPane = new JScrollPane(listpet);
        jScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane.getVerticalScrollBar().setUI(new SrcollPanelUI());
        jScrollPane.getVerticalScrollBar().setUnitIncrement(30);
        jScrollPane.getViewport().setOpaque(false);
        jScrollPane.setOpaque(false);
        jScrollPane.setBounds(23 + 23, 250 + 20, 117 + 52, 186);
        // jScrollPane.setBorder(BorderFactory.createLineBorder(new Color(31, 7,
        // 8)));
        jScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        this.add(jScrollPane);

        // 放置炼化石
        labRefined = new JLabel();
        labRefined.setBounds(260, 93, 50, 51);
        labRefined.addMouseListener(new ChoseAlchemyGoodsMouslisten(24));
        this.add(labRefined);

        // 炼妖按钮
        btnalchemy = new PetOperationPanelBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16,"炼妖");
        btnalchemy.setBounds(202 + 54, 160, 60, 26);
        this.add(btnalchemy);

        // 存放物品的表格1~24
        for (int i = 0; i < 24; i++) {
            GoodsListLabel[i] = new JLabel();
            GoodsListListen[i] = new ChoseAlchemyGoodsMouslisten(i);
            GoodsListLabel[i].addMouseListener(GoodsListListen[i]);
            if ((Flag < 6) && (count == 1)) {
                GoodsListLabel[i].setBounds(223 + Flag * 50, 250, 49, 49);
                Flag++;// 用来标记行s
                this.add(GoodsListLabel[i]);
            }
            if ((Flag < 6) && (count == 2)) {
                GoodsListLabel[i].setBounds(223 + Flag * 50, 299, 49, 49);
                Flag++;// 用来标记行
                this.add(GoodsListLabel[i]);
            }
            if ((Flag < 6) && (count == 3)) {
                GoodsListLabel[i].setBounds(223 + Flag * 50, 348, 49, 49);
                Flag++;// 用来标记行
                this.add(GoodsListLabel[i]);
            }
            if ((Flag < 6) && (count == 4)) {
                GoodsListLabel[i].setBounds(223 + Flag * 50, 397, 49, 49);
                Flag++;// 用来标记行
                this.add(GoodsListLabel[i]);

            } else if (Flag == 6) {
                Flag = 0;
                count++;
            }
        }

        // 背包四个页数的按钮
        btnrights = new goodbtn[6];
        for (int i = 0; i < btnrights.length; i++) {
            btnrights[i] = new goodbtn("inkImg/button/40-" + (i+1) + ".png", 0, this, i);
            btnrights[i].setBounds(525, 257 + i * 35, 39, 31);
            this.add(btnrights[i]);
        }
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    private ImageIcon icon;
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null)
            icon = new ImageIcon("inkImg/background/104.png");
        // 炼妖
        g.drawImage(icon.getImage(), 0, 0, 562, 475, this);
        if (UserMessUntil.getChosePetMes() != null) {
        	if (TestPetJpanel.part==null) {
        		TestPetJpanel.part=UserMessUntil.getChosePetMes().getPart();
        	}
        	TestPetJpanel.part.draw(g, 120, 190, 0, ImageMixDeal.userimg.getTime());
		}
        // 画物品的图片和数量
        GoodsListFromServerUntil.draw(g, 223, 250);
    }

    public JList<String> getListpet() {
        return listpet;
    }

    public void setListpet(JList<String> listpet) {
        this.listpet = listpet;
    }

    public DefaultListModel<String> getListModel() {
        return listModel;
    }

    public void setListModel(DefaultListModel<String> listModel) {
        this.listModel = listModel;
    }

    public Color getFontcolor() {
        return fontcolor;
    }

    public void setFontcolor(Color fontcolor) {
        this.fontcolor = fontcolor;
    }

    public JScrollPane getjScrollPane() {
        return jScrollPane;
    }

    public void setjScrollPane(JScrollPane jScrollPane) {
        this.jScrollPane = jScrollPane;
    }

    public PetOperationPanelBtn getBtnalchemy() {
        return btnalchemy;
    }

    public void setBtnalchemy(PetOperationPanelBtn btnalchemy) {
        this.btnalchemy = btnalchemy;
    }

    public JLabel getLabRefined() {
        return labRefined;
    }

    public void setLabRefined(JLabel labRefined) {
        this.labRefined = labRefined;
    }

    public JLabel[] getGoodsListLabel() {
        return GoodsListLabel;
    }

    public void setGoodsListLabel(JLabel[] goodsListLabel) {
        GoodsListLabel = goodsListLabel;
    }

    public int getFlag() {
        return Flag;
    }

    public void setFlag(int flag) {
        Flag = flag;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public goodbtn[] getBtnrights() {
        return btnrights;
    }

    public void setBtnrights(goodbtn[] btnrights) {
        this.btnrights = btnrights;
    }

}
