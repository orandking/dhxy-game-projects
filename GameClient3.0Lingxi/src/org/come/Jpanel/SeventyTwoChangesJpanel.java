package org.come.Jpanel;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import org.come.model.aCard;
import org.come.until.CutButtonImage;
import org.come.until.SrcollPanelUI;
import org.come.until.UserMessUntil;
import org.come.until.Util;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.SevenTwoChangesBtn;
import com.tool.role.RoleData;
import com.tool.tcpimg.RichLabel;
import com.tool.tcpimg.UIUtils;

/**
 * 人物七十二变面板
 * 
 * @author Administrator
 * 
 */
public class SeventyTwoChangesJpanel extends JPanel {

    private String[] transformationName = { "变身造型", "不变造型" };

    private SevenTwoChangesBtn[] menuBtn = new SevenTwoChangesBtn[2],// 菜单项
            transformationBtn = new SevenTwoChangesBtn[2];// 变身按钮

    private JScrollPane scrollPaneAttribute, // 属性滚动条
            scrollPaneTrans; // 变身卡滚动条

    private JLabel changeImg, // 变身造型图片
            changImgBack; // 变身造型图片底框
    // 变身卡信息表格
    private JTable tablePankList;
    // 变身卡信息表格中的对象
    private DefaultTableModel tableModel;
    // 常用的卡片
    private JLabel[] commonLab;

    private JTextField selectNameText; // 搜索框
    private SevenTwoChangesBtn selectBtn; // 搜索按钮

    private Vector<Vector<String>> verVectors;// 设置所有变身卡信息的集合
    private Vector<String> verStrings;// 放置变身卡信息的集合
    private List<aCard> aCardList = new ArrayList<>(); // 七十二变卡List
    private aCard chooseCard; // 选中的卡片
    private int chooseMoneyType = 0; // 选中的花费金额类型

    /**
	 * 
	 */
    /**
	 * 
	 */
    public SeventyTwoChangesJpanel() {
        this.setPreferredSize(new Dimension(800, 445));
        this.setOpaque(false);
        this.setLayout(null);

        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 89);
        offBtn.setBounds(800 - 37, 10, 25, 25);
        this.add(offBtn);

        for (int i = 0; i < menuBtn.length; i++) {
            menuBtn[i] = new SevenTwoChangesBtn((i == 0 ? "inkImg/button/B85.png" : "inkImg/button/B86.png"), 1, "", i,
                    this);
            menuBtn[i].setBounds(380 + i * 98, 21, 96, 26);
            menuBtn[i].setOpaque(false);
            this.add(menuBtn[i]);

            transformationBtn[i] = new SevenTwoChangesBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG,
                    UIUtils.TEXT_HY16, transformationName[i], 10 + i, this);
            transformationBtn[i].setBounds(235, 370 + i * 30, 100, 26);
            transformationBtn[i].setOpaque(false);
            this.add(transformationBtn[i]);

        }

        this.add(getScrollPaneAttribute());
        this.add(getScrollPaneTrans());
        this.add(getChangImgBack());
        this.add(getChangeImg());

        getCommonLab();
        getSelectNameText();
        getSelectBtn();

    }

    /**
     * 获取七十二变卡的数据
     */
    public void getACardDatas(Map<Integer, aCard> aCardMap, int moneyType, String selectName) {
        tableModel.getDataVector().clear();
        aCardList.clear();
        for (Integer cardId : aCardMap.keySet()) {
            aCard aCard = aCardMap.get(cardId);
            if (moneyType != aCard.getType()) {
                continue;
            }
            if (selectName != null && !"".equals(selectName)) {
                if (aCard.getName().indexOf(selectName) != -1) {
                    Vector<String> vector = new Vector<String>();
                    vector.add(aCard.getGn());
                    vector.add(aCard.getName());
                    vector.add(aCard.getTime() + "分");
                    vector.add(aCard.getMoney() + (aCard.getType() == 0 ? "大话币" : "仙玉"));
                    aCardList.add(aCard);
                    tableModel.addRow(vector);
                }
            } else {
                Vector<String> vector = new Vector<String>();
                vector.add(aCard.getGn());
                vector.add(aCard.getName());
                vector.add(aCard.getTime() + "分");
                vector.add(aCard.getMoney() + (aCard.getType() == 0 ? "大话币" : "仙玉"));
                aCardList.add(aCard);
                tableModel.addRow(vector);
            }

        }
    }

    // 根据功能分配颜色
    public Color getColorGn(String cardGn) {
        if (cardGn.equals("强法")) {
            return Color.red;
        } else if (cardGn.equals("抗性")) {
            return UIUtils.COLOR_TBule;
        } else {
            return Color.green;
        }
    }

    // 展示卡片
    public void showCard(aCard card) {
        chooseCard = card;
        if (chooseCard == null) {
            return;
        }
        changeImg.setIcon(CutButtonImage.getImage("img/head/" + chooseCard.getSkin() + ".png", 158, 218));
        RichLabel view = (RichLabel) scrollPaneAttribute.getViewport().getView();
        StringBuffer buffer = new StringBuffer();
        buffer.append("#cffffff名称:" + chooseCard.getName() + "#r");
        buffer.append("#cff0000消耗:" + chooseCard.getMoney() + (chooseCard.getType() == 0 ? "大话币" : "仙玉") + "#r");
        buffer.append("#cffff00持续时间:" + chooseCard.getTime() + "分#r");
        String valueAll = chooseCard.getValue();
        if (valueAll != null && !"".equals(valueAll)) {
            String[] values = chooseCard.getValue().split("\\|");
            for (int i = 0; i < values.length; i++) {
                String[] valueOne = values[i].split("=");
                buffer.append("#cffffff" + valueOne[0] + ":" + valueOne[1] + "#r");
            }
        }

        view = new RichLabel(buffer.toString(), UIUtils.TEXT_FONT2);
        Dimension d = view.computeSize(130);
        view.setSize(d);
        view.setPreferredSize(d);
        scrollPaneAttribute.setViewportView(view);
    }

    /**
     * 人物七十二变面板切换
     * 
     * @throws Exception
     */
    public void changeMenuBtnSeventyTwoChanges(int caozuo) {
        chooseMoneyType = caozuo;
        try {
            if (0 == caozuo) {
                menuBtn[0].setIcons(CutButtonImage.cuts("inkImg/button/B85.png"));
                menuBtn[1].setIcons(CutButtonImage.cuts("inkImg/button/B86.png"));
            } else {
                menuBtn[0].setIcons(CutButtonImage.cuts("inkImg/button/B84.png"));
                menuBtn[1].setIcons(CutButtonImage.cuts("inkImg/button/B87.png"));
            }
            String getlCard = RoleData.getRoleData().getPackRecord().getlCard();
            if (getlCard != null) {
                String[] split = getlCard.split("\\|");
                for (int i = 0; i < commonLab.length; i++) {
                    if (split.length >= (i + 1)) {
                        aCard card = UserMessUntil.getaCardMap().get(Integer.decode(split[i]));
                        commonLab[i].setIcon(CutButtonImage.getImage("img/head/" + card.getSkin() + ".png", 40, 40));
                        commonLab[i].setName(split[i]);
                    } else {
                        commonLab[i].setIcon(null);
                        commonLab[i].setName(null);
                    }
                }
            }
            getACardDatas(UserMessUntil.getaCardMap(), caozuo, "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** 背景图片 */
    private ImageIcon iconBack;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (iconBack == null) {
            iconBack = new ImageIcon("inkImg/background/60.png");
        }
        g.drawImage(iconBack.getImage(), 0, 0, 800, 445, this);
    }

    public String[] getTransformationName() {
        return transformationName;
    }

    public void setTransformationName(String[] transformationName) {
        this.transformationName = transformationName;
    }

    public SevenTwoChangesBtn[] getMenuBtn() {
        return menuBtn;
    }

    public void setMenuBtn(SevenTwoChangesBtn[] menuBtn) {
        this.menuBtn = menuBtn;
    }

    public SevenTwoChangesBtn[] getTransformationBtn() {
        return transformationBtn;
    }

    public void setTransformationBtn(SevenTwoChangesBtn[] transformationBtn) {
        this.transformationBtn = transformationBtn;
    }

    public ImageIcon getIconBack() {
        return iconBack;
    }

    public void setIconBack(ImageIcon iconBack) {
        this.iconBack = iconBack;
    }

    /** 属性滚动栏 */
    public JScrollPane getScrollPaneAttribute() {
        if (scrollPaneAttribute == null) {
            // 属性滚动条
            scrollPaneAttribute = new JScrollPane();
            scrollPaneAttribute.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
            scrollPaneAttribute.getVerticalScrollBar().setUI(new SrcollPanelUI());
            scrollPaneAttribute.getVerticalScrollBar().setUnitIncrement(20);
            scrollPaneAttribute.getViewport().setOpaque(false);
            scrollPaneAttribute.setOpaque(false);
            scrollPaneAttribute.setBounds(48, 69, 148, 329 + 15);
            scrollPaneAttribute.setBorder(BorderFactory.createEmptyBorder());
            scrollPaneAttribute.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        }
        return scrollPaneAttribute;
    }

    public void setScrollPaneAttribute(JScrollPane scrollPaneAttribute) {
        this.scrollPaneAttribute = scrollPaneAttribute;
    }

    /** 变身卡滚动栏 */
    public JScrollPane getScrollPaneTrans() {
        if (scrollPaneTrans == null) {
            scrollPaneTrans = new JScrollPane();
            scrollPaneTrans.setViewportView(getTablePankList());
            scrollPaneTrans.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
            scrollPaneTrans.getVerticalScrollBar().setUI(new SrcollPanelUI());
            scrollPaneTrans.getVerticalScrollBar().setUnitIncrement(30);
            scrollPaneTrans.getViewport().setOpaque(false);
            scrollPaneTrans.setOpaque(false);
            scrollPaneTrans.setBounds(382, 69, 398, 329 + 15);
            scrollPaneTrans.setBorder(BorderFactory.createEmptyBorder());
            scrollPaneTrans.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        }
        return scrollPaneTrans;
    }

    public void setScrollPaneTrans(JScrollPane scrollPaneTrans) {
        this.scrollPaneTrans = scrollPaneTrans;
    }

    public JTable getTablePankList() {
        if (tablePankList == null) {

            tablePankList = new JTable() {
                {
                    setOpaque(false);
                }

                // public void paint(Graphics g) {
                // // 背景图片
                // g.drawImage(grayImage, 0, 0, this);
                // super.paint(g);
                // }
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            // 帮派成员信息表格
            tablePankList.setShowGrid(false);

            DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {

                @Override
                public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                        boolean hasFocus, int row, int column) {
                    if (column == 0) {
                        if (value instanceof String) {
                            String gn = (String) value;
                            setForeground(getColorGn(gn));
                        }
                    } else if (column == 1) {
                        if (aCardList == null || aCardList.size() == 0) {
                            setForeground(Color.white);
                        } else {
                            aCard aCard = aCardList.get(row);
                            if (aCard.getCardType() == 2) {
                                setForeground(Color.yellow);
                            } else if (aCard.getCardType() == 1) {
                                setForeground(UIUtils.COLOR_TBule);
                            } else {
                                setForeground(Color.white);
                            }
                        }
                    } else {
                        setForeground(Color.white);
                    }
                    // if (column < 3)
                    // setForeground(Color.yellow);
                    // else
                    // setForeground(Color.white);
                    return super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                }

            };
            renderer.setHorizontalAlignment(SwingConstants.CENTER);
            tablePankList.setDefaultRenderer(Object.class, renderer);

            JTableHeader header = tablePankList.getTableHeader();

            // 设置表头的高度
            header.setPreferredSize(new Dimension(header.getWidth(), 0));
            tablePankList.getTableHeader().setBackground(new Color(0, 0, 0, 0));
            tablePankList.getTableHeader().setVisible(true);
            tablePankList.getTableHeader().setBorder(BorderFactory.createLineBorder(Color.ORANGE));

            tablePankList.setSelectionBackground(new Color(0, 0, 0, 0));
            tablePankList.setSelectionForeground(Color.white);
            tablePankList.setForeground(Color.white);
            tablePankList.setFont(UIUtils.TEXT_FONT1);
            tablePankList.setBackground(UIUtils.Color_BACK);
            tablePankList.setModel(getTableModel());
            tablePankList.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    int selectedRow = tablePankList.getSelectedRow();
                    if (selectedRow == -1) {
                        return;
                    }
                    if (aCardList == null || aCardList.size() == 0) {
                        return;
                    }
                    showCard(aCardList.get(selectedRow));
                }
            });
            // 设置列间距428
            tablePankList.getColumnModel().getColumn(0).setPreferredWidth(60);
            tablePankList.getColumnModel().getColumn(1).setPreferredWidth(120);
            tablePankList.getColumnModel().getColumn(2).setPreferredWidth(70);
            tablePankList.getColumnModel().getColumn(3).setPreferredWidth(120);
            // 设置行宽
            tablePankList.setRowHeight(20);
            tablePankList.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
            tablePankList.isCellEditable(1, 1);
            tablePankList.setEnabled(true);

        }
        return tablePankList;
    }

    public void setTablePankList(JTable tablePankList) {
        this.tablePankList = tablePankList;
    }

    public DefaultTableModel getTableModel() {
        if (tableModel == null) {
            tableModel = new DefaultTableModel();

            verVectors = new Vector<Vector<String>>();
            verStrings = new Vector<String>();
            for (int i = 0; i < 20; i++) {
                verStrings.add("第一" + i + 1);
                verStrings.add("第一" + i + 2);
                verStrings.add("第一" + i + 3);
                verStrings.add("第一" + i + 4);
                verVectors.add(verStrings);
            }
            tableModel.setDataVector(verVectors, Util.vector3);
        }
        return tableModel;
    }

    public void setTableModel(DefaultTableModel tableModel) {
        this.tableModel = tableModel;
    }

    public Vector<Vector<String>> getVerVectors() {
        return verVectors;
    }

    public void setVerVectors(Vector<Vector<String>> verVectors) {
        this.verVectors = verVectors;
    }

    public Vector<String> getVerStrings() {
        return verStrings;
    }

    public void setVerStrings(Vector<String> verStrings) {
        this.verStrings = verStrings;
    }

    public JLabel getChangeImg() {
        if (changeImg == null) {
            changeImg = new JLabel();
            changeImg.setOpaque(false);
            changeImg.setBounds(209, 54, 158, 218);
            // changeImg.setIcon(CutButtonImage.getImage("inkImg/changeCard/0B851A4D0000.png",
            // 158, 218));
        }
        return changeImg;
    }

    public void setChangeImg(JLabel changeImg) {
        this.changeImg = changeImg;
    }

    public JLabel getChangImgBack() {
        if (changImgBack == null) {
            changImgBack = new JLabel();
            changImgBack.setOpaque(false);
            changImgBack.setBounds(206, 45, 165, 240);
            changImgBack.setIcon(CutButtonImage.getImage("inkImg/background/76.png", 165, 240));
        }
        return changImgBack;
    }

    public void setChangImgBack(JLabel changImgBack) {
        this.changImgBack = changImgBack;
    }

    public List<aCard> getaCardList() {
        return aCardList;
    }

    public void setaCardList(List<aCard> aCardList) {
        this.aCardList = aCardList;
    }

    public aCard getChooseCard() {
        return chooseCard;
    }

    public void setChooseCard(aCard chooseCard) {
        this.chooseCard = chooseCard;
    }

    public JLabel[] getCommonLab() {
        if (commonLab == null) {
            class MListener extends MouseAdapter {
                private int i;
                private SeventyTwoChangesJpanel seventyTwoChangesJpanel;

                public MListener(int i, SeventyTwoChangesJpanel seventyTwoChangesJpanel) {
                    this.i = i;
                    this.seventyTwoChangesJpanel = seventyTwoChangesJpanel;
                }

                @Override
                public void mousePressed(MouseEvent e) {
                    if (commonLab[i].getName() == null) {
                        return;
                    }
                    aCard card = UserMessUntil.getACard(Integer.decode(commonLab[i].getName()));
                    if (card == null) {
                        return;
                    }
                    showCard(card);
                }
            }
            commonLab = new JLabel[3];
            for (int i = 0; i < commonLab.length; i++) {
                commonLab[i] = new JLabel();
                commonLab[i].setBounds(209 + i * 58, 308, 40, 40);
                commonLab[i].setOpaque(false);
                commonLab[i].addMouseListener(new MListener(i, this));
                this.add(commonLab[i]);
            }
        }
        return commonLab;
    }

    public void setCommonLab(JLabel[] commonLab) {
        this.commonLab = commonLab;
    }

    public JTextField getSelectNameText() {
        if (selectNameText == null) {
            selectNameText = new JTextField();
            selectNameText.setBorder(null);
            selectNameText.setOpaque(false);
            selectNameText.setCaretColor(Color.white);
            selectNameText.setForeground(Color.white);
            selectNameText.setBounds(655 + 11, 37 - 12, 109, 16);
            this.add(selectNameText);
        }
        return selectNameText;
    }

    public void setSelectNameText(JTextField selectNameText) {
        this.selectNameText = selectNameText;
    }

    public SevenTwoChangesBtn getSelectBtn() {
        if (selectBtn == null) {
            selectBtn = new SevenTwoChangesBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT,
                    "搜索", 20, this);
            selectBtn.setBounds(740 - 151, 23, 34, 17);
            selectBtn.setOpaque(false);
            this.add(selectBtn);
        }
        return selectBtn;
    }

    public void setSelectBtn(SevenTwoChangesBtn selectBtn) {
        this.selectBtn = selectBtn;
    }

    public int getChooseMoneyType() {
        return chooseMoneyType;
    }

    public void setChooseMoneyType(int chooseMoneyType) {
        this.chooseMoneyType = chooseMoneyType;
    }

}
