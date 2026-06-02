package org.come.Jpanel;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.GoodsCompoundBtn;
import com.tool.btn.SummoningCompoundBtn;
import com.tool.image.ImageMixDeal;
import com.tool.tcp.NewPart;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.RichLabel;
import com.tool.tcpimg.UIUtils;
import com.tool.time.TimeLimit;
import org.come.Frame.TestpackJframe;
import org.come.Frame.ZhuFrame;
import org.come.bean.RoleTxBean;
import org.come.bean.Skill;
import org.come.entity.Goodstable;
import org.come.model.ItemExchange;
import org.come.model.petExchange;
import org.come.until.*;

import javax.swing.*;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.plaf.basic.BasicTreeUI;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.TreePath;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

/**
 * 物品兑换面板 编号:603     313611232
 *
 */
public class GoodsCompoundJpanel extends JPanel {

    /**
     * 字段名:labOne 第一个框<br>
     * 字段名:labTwo 第二个框<br>
     * 字段名:labiicon 兑换目标框<br>
     *
     * @time 2020年1月10日 下午2:09:54<br>
     */
    private JLabel labOne, labTwo ,labiicon;

    /**
     * 字段名:scpGoodsList 可兑换的物品名单<br>
     * 字段名:scpGoodsInitialValue 初值属性<br>
     * 字段名:scpGoodsEndValue 天生技能<br>
     */
    private JScrollPane scpGoodsList, scpGoodsInitialValue, scpGoodsEndValue;
    private JTree jTreeGoodsList; // 套装列表
    private DefaultMutableTreeNode nodeGoodsList; // 总节点
    /**
     * 字段名:richInitialValue 初始属性<br>
     * 字段名:richEndValue 天生技能<br>
     */
    private RichLabel richInitialValue, richEndValue, richOneNum, richTwoNum;
    private BigDecimal money;
    private List<Goodstable> goodsList;

    /**
     * 字段名:itemExchange 选中的物品<br>
     */
    private ItemExchange itemExchange;

    private GoodsCompoundBtn btnCompound;

    private MLintener mlrOne, mlrTwo ,mlrThree;

    public GoodsCompoundJpanel() {
        setPreferredSize(new Dimension(525, 408));
        setOpaque(false);
        setLayout(null);

        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 603);
        offBtn.setBounds(525 - 37, 10, 25, 25);
        this.add(offBtn);

        getRichTwoNum();
        getRichOneNum();
        getLabOne();
        getLabTwo();
        getLabiicon();
        getScpGoodsList();
        getScpGoodsEndValue();
        getScpGoodsInitialValue();
        getBtnCompound();
    }

    /** 初始化物品 */
    public void reGoodsList(Map<Integer, ItemExchange> map) {

        nodeGoodsList.removeAllChildren();
        List<ItemExchange> mapList = new ArrayList<>();
        Set<Entry<Integer, ItemExchange>> entrySet = map.entrySet();
        S: for (Entry<Integer, ItemExchange> entry : entrySet) {
            ItemExchange itemExchange = entry.getValue();
            for (int i = 0; i < mapList.size(); i++) {
                if (mapList.get(i).geteId() > itemExchange.geteId()) {
                    mapList.add(i, itemExchange);
                    continue S;
                }
            }
            mapList.add(itemExchange);
        }

        S: for (int i = 0; i < mapList.size(); i++) {
            ItemExchange itemExchange = mapList.get(i);
            int childCount = nodeGoodsList.getChildCount();
            for (int j = 0; j < childCount; j++) {
                DefaultMutableTreeNode childAt = (DefaultMutableTreeNode) nodeGoodsList.getChildAt(j);
                if (itemExchange.getType().equals(childAt.toString())) {
                    DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode(new JTreeData(
                            itemExchange.getItemName(), String.valueOf(itemExchange.geteId())));
                    childAt.add(defaultMutableTreeNode);
                    continue S;
                }
            }
            DefaultMutableTreeNode defaultMutableTreeNode = new DefaultMutableTreeNode(itemExchange.getType());
            defaultMutableTreeNode.add(new DefaultMutableTreeNode(new JTreeData(itemExchange.getItemName(), String
                    .valueOf(itemExchange.geteId()))));
            nodeGoodsList.add(defaultMutableTreeNode);
        }
    }

    /** 展示初始数据 */
    public void ShowInitialValue(ItemExchange exchange) {

        StringBuffer buffer = new StringBuffer();
        if (exchange != null) {
//            buffer.append(exchange.getValue());
            buffer.append(exchange.getInstruction());
            buffer.append("#r");
        }
        richInitialValue.setText(buffer.toString());
        Dimension d = richInitialValue.computeSize(123);
        richInitialValue.setSize(d);
        richInitialValue.setPreferredSize(d);
    }


    /** 展示消耗物品金钱 */
    public void ShowConsume(ItemExchange exchange) {
        // D=消耗绑玉|G=物品id=数量|G=物品id=数量
        clearConsume();
        if (exchange != null) {
            String consume = exchange.getConsume();
            if (consume != null && !"".equals(consume)) {
                String[] split = consume.split("\\|");
                int num = 0;
                for (int i = 0; i < split.length; i++) {
                    if (split[i].startsWith("D")) {
                        String[] arrMoney = split[i].split("=");
                        money = new BigDecimal(arrMoney[1]);
                    } else if (split[i].startsWith("G")) {
                        String[] arrMoney = split[i].split("=");
                        Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(arrMoney[1]));
                        int needMum = Integer.parseInt(arrMoney[2]);
                        if (num == 0) {
                            labOne.setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(), 49, 49));
                            mlrOne.setGrid(goodstable.getGoodsid());
                            mlrOne.setNeedNum(needMum);
                            int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                            if (needMum > goodNum) {
                                richOneNum.setText("#R" + goodNum + "#c228B22/" + needMum);
                            } else {
                                richOneNum.setText("#c228B22" + goodNum + "/" + needMum);
                            }
                            kk1=SpriteFactory.VloadSprite("resource/mouse/flicker.tcp", null);
//                            kk1=SpriteFactory.VloadSprite("resource/mouse/装备框.tcp", null);
                            kk2=null;
                        } else if (num == 1) {
                            labTwo.setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(), 49, 49));
                            int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                            mlrTwo.setGrid(goodstable.getGoodsid());
                            mlrTwo.setNeedNum(needMum);
                            if (needMum > goodNum) {
                                richTwoNum.setText("#R" + goodNum + "#c228B22/" + needMum);
                            } else {
                                richTwoNum.setText("#c228B22" + goodNum + "/" + needMum);
                            }
                            kk2=SpriteFactory.VloadSprite("resource/mouse/flicker.tcp", null);
                        }
                        labiicon.setIcon(GoodsListFromServerUntil.imgpathAdaptive(exchange.getSkin(), 49, 49));
                        mlrThree.setGrid(exchange.getItemId());
                        mlrThree.setValue(exchange.getValue());
                        num++;
                    }
                }
            }
        }
    }

    /** 清空消耗物品金额 */
    public void clearConsume() {
        labOne.setIcon(null);
        labTwo.setIcon(null);
        labiicon.setIcon(null);
        richOneNum.setText("");
        richTwoNum.setText("");
        mlrTwo.setGrid(null);
        mlrTwo.setNeedNum(0);
        mlrOne.setGrid(null);
        mlrOne.setNeedNum(0);
        mlrThree.setGrid(null);
        money = null;
    }

    /** 物品移入移出监听 */
    class MLintener implements MouseListener {

        private BigDecimal grid;
        private int needNum;
        private String value;

        public MLintener(BigDecimal grid) {
            this.grid = grid;
        }

        @Override
        public void mouseClicked(MouseEvent e) {
            // TODO Auto-generated method stub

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
            Goodstable goodstable = UserMessUntil.getgoodstable(grid);
            if (goodstable != null){
                goodstable.setValue(value);
                ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
            }
        }

        @Override
        public void mouseExited(MouseEvent e) {
            TestpackJframe.getTestpackJframe().getJpac().ClearText();
            ZhuFrame.getZhuJpanel().cleargoodtext();
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public BigDecimal getGrid() {
            return grid;
        }

        public void setGrid(BigDecimal grid) {
            this.grid = grid;
        }

        public int getNeedNum() {
            return needNum;
        }

        public void setNeedNum(int needNum) {
            this.needNum = needNum;
        }

    }

    private ImageIcon icon;
    private NewPart part;//
    static Sprite kk;
    static Sprite kk1;
    static Sprite kk2;
    private int oneNum, twoNum, num;

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        if (icon == null) {
//            icon = new ImageIcon("inkImg/background/S165.png");
            icon = new ImageIcon("img/background/888.png");
        }
        g.drawImage(icon.getImage(), 0, 0, 525, 408, null);
        Util.drawbangyu(g, 398, 332);
        if (money != null)
            Util.drawPrice(g, money, 398, 298);
        if (part != null)
            part.draw(g, 290, 280, 0, ImageMixDeal.userimg.getTime());
        if(kk!=null) {
//            kk.updateToTime(ImageMixDeal.userimg.getTime(), 0);
//            kk.draw(g, 270, 280);
        }
        //兑换流光特效 313611232
        if(kk1!=null) {
            kk1.updateToTime(ImageMixDeal.userimg.getTime(), 0);
            kk1.draw(g, 364, 214);
//            kk1.draw(g, 360, 209);
        }
        if(kk2!=null) {
            kk2.updateToTime(ImageMixDeal.userimg.getTime(), 0);
            kk2.draw(g, 436, 214);
        }
        if (num > 100) {
            num = 0;
            if (mlrOne.getGrid() != null) {
                int goodNum = GoodsListFromServerUntil.getGoodNum(mlrOne.getGrid());
                if (goodNum != oneNum) {
                    oneNum = goodNum;
                    int needNum = mlrOne.getNeedNum();
                    if (needNum > goodNum) {
                        richOneNum.setText("#R" + goodNum + "#c228B22/" + needNum);
                    } else {
                        richOneNum.setText("#c228B22" + goodNum + "/" + needNum);
                    }
                }
            }
            if (mlrTwo.getGrid() != null) {
                int goodNum = GoodsListFromServerUntil.getGoodNum(mlrTwo.getGrid());
                if (goodNum != twoNum) {
                    twoNum = goodNum;
                    int needNum = mlrTwo.getNeedNum();
                    if (needNum > goodNum) {
                        richTwoNum.setText("#R" + goodNum + "#c228B22/" + needNum);
                    } else {
                        richTwoNum.setText("#c228B22" + goodNum + "/" + needNum);
                    }
                }
            }
        }
        num++;
    }

    public JLabel getLabOne() {
        if (labOne == null) {
            labOne = new JLabel();
            labOne.setBounds(365, 215, 50, 50);
            mlrOne = new MLintener(null);
            labOne.addMouseListener(mlrOne);
            this.add(labOne);
        }
        return labOne;
    }

    public void setLabOne(JLabel labOne) {

        this.labOne = labOne;
    }

    public JLabel getLabTwo() {
        if (labTwo == null) {
            labTwo = new JLabel();
            labTwo.setBounds(438, 215, 50, 50);
            mlrTwo = new MLintener(null);
            labTwo.addMouseListener(mlrTwo);
            this.add(labTwo);
        }
        return labTwo;
    }

    public void setLabTwo(JLabel labTwo) {
        this.labTwo = labTwo;
    }

    public JLabel getLabiicon() {
        if (labiicon == null) {
            labiicon = new JLabel();
            labiicon.setBounds(265, 250, 50, 50);
            mlrThree = new MLintener(null);
            labiicon.addMouseListener(mlrThree);
            this.add(labiicon);
        }
        return labiicon;
    }
    public void setLabiicon(JLabel labiicon) {
        this.labiicon = labiicon;
    }

    public JScrollPane getScpGoodsList() {
        if (scpGoodsList == null) {
            // 属性滚动条
            scpGoodsList = new JScrollPane(getjTreeGoodsList());
            scpGoodsList.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
            scpGoodsList.getVerticalScrollBar().setUI(new SrcollPanelUI());
            scpGoodsList.getVerticalScrollBar().setUnitIncrement(20);
            scpGoodsList.getViewport().setOpaque(false);
            scpGoodsList.setOpaque(false);
            scpGoodsList.setBounds(49, 51, 161 + 3, 333);
            scpGoodsList.setBorder(BorderFactory.createEmptyBorder());
            scpGoodsList.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            this.add(scpGoodsList);
        }
        return scpGoodsList;
    }

    public void setScpGoodsList(JScrollPane scpGoodsList) {
        this.scpGoodsList = scpGoodsList;
    }

    public JScrollPane getScpGoodsInitialValue() {
        if (scpGoodsInitialValue == null) {
            // 属性滚动条
            scpGoodsInitialValue = new JScrollPane(getRichInitialValue());
            scpGoodsInitialValue.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
            scpGoodsInitialValue.getVerticalScrollBar().setUI(new SrcollPanelUI());
            scpGoodsInitialValue.getVerticalScrollBar().setUnitIncrement(20);
            scpGoodsInitialValue.getViewport().setOpaque(false);
            scpGoodsInitialValue.setOpaque(false);
            scpGoodsInitialValue.setBounds(225, 53, 277, 119);
            scpGoodsInitialValue.setBorder(BorderFactory.createEmptyBorder());
            scpGoodsInitialValue.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            this.add(scpGoodsInitialValue);
        }
        return scpGoodsInitialValue;
    }

    public void setScpGoodsInitialValue(JScrollPane scpGoodsInitialValue) {
        this.scpGoodsInitialValue = scpGoodsInitialValue;
    }

    public JScrollPane getScpGoodsEndValue() {
        if (scpGoodsEndValue == null) {
            // 属性滚动条
            scpGoodsEndValue = new JScrollPane(getRichEndValue());
            scpGoodsEndValue.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
            scpGoodsEndValue.getVerticalScrollBar().setUI(new SrcollPanelUI());
            scpGoodsEndValue.getVerticalScrollBar().setUnitIncrement(20);
            scpGoodsEndValue.getViewport().setOpaque(false);
            scpGoodsEndValue.setOpaque(false);
            scpGoodsEndValue.setBounds(366, 2651, 138, 119);
            scpGoodsEndValue.setBorder(BorderFactory.createEmptyBorder());
            scpGoodsEndValue.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
            this.add(scpGoodsEndValue);
        }
        return scpGoodsEndValue;
    }

    public void setScpGoodsEndValue(JScrollPane scpGoodsEndValue) {
        this.scpGoodsEndValue = scpGoodsEndValue;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public JTree getjTreeGoodsList() {
        if (jTreeGoodsList == null) {
            jTreeGoodsList = new JTree(getNodeGoodsList());
            jTreeGoodsList.setOpaque(false);
            jTreeGoodsList.putClientProperty("JTree.lineStyle", "None"); // 去除jtree的线条
            ((BasicTreeUI) jTreeGoodsList.getUI()).setLeftChildIndent(0); // 设置父节点与子节点左对齐，并去除缩进
            DefaultTreeCellRenderer cellRenderer = new DefaultTreeCellRenderer() {
                @Override
                public Component getTreeCellRendererComponent(JTree tree, Object value, boolean selected,
                        boolean expanded, boolean leaf, int row, boolean hasFocus) {
                    DefaultMutableTreeNode node = (DefaultMutableTreeNode) value;
                    super.getTreeCellRendererComponent(tree, value, selected, expanded, leaf, row, hasFocus);

                    // 判断是几级的叶子
                    if (node.getLevel() == 2) {
                        JTreeData jtd = (JTreeData) node.getUserObject();
                        setText(jtd.getString());
                    }
                    return this;
                }
            };

            cellRenderer.setLeafIcon(null); // 设置叶子图标
            try {
                cellRenderer.setOpenIcon(CutButtonImage.cuts("inkImg/button/B108.png")[0]);
                cellRenderer.setClosedIcon(CutButtonImage.cuts("inkImg/button/B109.png")[0]); // 设置关闭子节点图标
//                cellRenderer.setOpenIcon(new ImageIcon("img/xy2uiimg/33_png.button.btn_6_副本.png"));// 设置打开子节点图标
//                cellRenderer.setClosedIcon(new ImageIcon("img/xy2uiimg/55_png.button.btn_12(2).png")); // 设置关闭子节点图标
            } catch (Exception e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
            }
            cellRenderer.setFont(UIUtils.TEXT_FONT1);// 设置字体.
            cellRenderer.setBackgroundNonSelectionColor(UIUtils.Color_BACK);// 设置非选定节点的背景色
            cellRenderer.setBackgroundSelectionColor(new Color(99, 93, 90));// 设置节点在选中状态下的背景色
            cellRenderer.setBorderSelectionColor(UIUtils.Color_BACK);// 设置选中状态下节点边框的颜色

            /*
             * 设置选时或不选时，文字的变化颜色
             */
            cellRenderer.setTextNonSelectionColor(Color.white);// 设置绘制未选中状态下节点文本的颜色
            cellRenderer.setTextSelectionColor(Color.white);// 设置绘制选中状态下节点文本的颜色
            jTreeGoodsList.setCellRenderer(cellRenderer);
            jTreeGoodsList.setRootVisible(false); // 隐藏根节点
            jTreeGoodsList.setRowHeight(20); // 设置节点行高
            // 单击展开子节点
            jTreeGoodsList.addMouseListener(new MouseAdapter() { // 添加鼠标事件处理
                        @Override
                        public void mousePressed(MouseEvent e) {
                            if (SwingUtilities.isLeftMouseButton(e)) { // 点击了鼠标左键
                                TreePath path = jTreeGoodsList.getSelectionPath();
                                if (path != null) {
                                    if (jTreeGoodsList.isExpanded(path)) {
                                        jTreeGoodsList.collapsePath(path);// 关闭节点
                                    } else {
                                        jTreeGoodsList.expandPath(path);// 展开节点
                                    }
                                }
                            }
                        }
                    });
            jTreeGoodsList.addTreeSelectionListener(new TreeSelectionListener() {

                @Override
                public void valueChanged(TreeSelectionEvent e) {

                    JTree tree = (JTree) e.getSource();
                    // 利用JTree的getLastSelectedPathComponent()方法取得目前选取的节点.
                    DefaultMutableTreeNode selectionNode = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
                    if (selectionNode == null) {
                        scpGoodsList.setViewportView(null);
                        return;
                    }
                    String nodeName = selectionNode.toString();
                    if (selectionNode.isLeaf()) {// 判断是否是叶子节点
                        JTreeData treeData = (JTreeData) selectionNode.getUserObject();
                        int parseInt = Integer.parseInt(treeData.getPath());
                        ItemExchange exchange = UserMessUntil.getItemExchange(parseInt);
                        itemExchange = exchange;
//                        int skin=1058;

//                        RoleTxBean txBean = UserMessUntil.getTxBean(skin);
//                        if (txBean != null) {
//                            part = SpriteFactory.createPart("tx/tx" + txBean.getRdId(), -2, txBean.getRdStatues() - txBean.getRdType(), null);
//                        }else{
//                            part = SpriteFactory.createPart(skin, 7, 1, null);
//                        }
                        kk=SpriteFactory.VloadSprite("resource/mouse/cjwrk.tcp", null);
//                        ShowEndValue(exchange);
                        ShowInitialValue(exchange);
                        ShowConsume(exchange);
                    } else {
                    }
                }
            });
        }
        return jTreeGoodsList;
    }

    public void setjTreeGoodsList(JTree jTreeGoodsList) {
        this.jTreeGoodsList = jTreeGoodsList;
    }

    public DefaultMutableTreeNode getNodeGoodsList() {
        if (nodeGoodsList == null) {
            nodeGoodsList = new DefaultMutableTreeNode("");
            reGoodsList(UserMessUntil.getAllItemExchange().getAllItemExchange());
        }
        return nodeGoodsList;
    }

    public void setNodeGoodsList(DefaultMutableTreeNode nodeGoodsList) {
        this.nodeGoodsList = nodeGoodsList;
    }

    public RichLabel getRichInitialValue() {
        if (richInitialValue == null) {
            richInitialValue = new RichLabel();
        }
        return richInitialValue;
    }

    public void setRichInitialValue(RichLabel richInitialValue) {
        this.richInitialValue = richInitialValue;
    }

    public RichLabel getRichEndValue() {
        if (richEndValue == null) {
            richEndValue = new RichLabel();
        }
        return richEndValue;
    }

    public void setRichEndValue(RichLabel richEndValue) {
        this.richEndValue = richEndValue;
    }

    public RichLabel getRichOneNum() {
        if (richOneNum == null) {
            richOneNum = new RichLabel();
            richOneNum.setBounds(373, 265, 50, 16);
            this.add(richOneNum);
        }
        return richOneNum;
    }

    public void setRichOneNum(RichLabel richOneNum) {
        this.richOneNum = richOneNum;
    }

    public RichLabel getRichTwoNum() {
        if (richTwoNum == null) {
            richTwoNum = new RichLabel();
            richTwoNum.setBounds(448, 265, 50, 16);
            this.add(richTwoNum);
        }
        return richTwoNum;
    }

    public void setRichTwoNum(RichLabel richTwoNum) {
        this.richTwoNum = richTwoNum;
    }

    public BigDecimal getMoney() {
        return money;
    }

    public void setMoney(BigDecimal money) {
        this.money = money;
    }

    public List<Goodstable> getGoodsList() {
        return goodsList;
    }

    public void setGoodsList(List<Goodstable> goodsList) {
        this.goodsList = goodsList;
    }

    public NewPart getPart() {
        return part;
    }

    public void setPart(NewPart part) {
        this.part = part;
    }

    public ItemExchange getItemExchange() {
        return itemExchange;
    }

    public void setItemExchange(ItemExchange itemExchange) {
        this.itemExchange = itemExchange;
    }

    public GoodsCompoundBtn getBtnCompound() {
        if (btnCompound == null) {
            btnCompound = new GoodsCompoundBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, "兑换",
                    UIUtils.TEXT_HY16, 1, this);
            btnCompound.setBounds(392, 348, 60, 26);
            this.add(btnCompound);
        }
        return btnCompound;
    }

    public void setBtnCompound(GoodsCompoundBtn btnCompound) {
        this.btnCompound = btnCompound;
    }

}
