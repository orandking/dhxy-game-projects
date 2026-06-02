package org.come.Jpanel;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import org.come.gltools.HuanPiConfig;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.SrcollPanelUI;
import org.come.until.Util;

import com.tool.ModerateTask.TaskRoleData;
import com.tool.btn.FormsOnOffBtn;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;

public class RankingListJpanel extends JPanel {

    // 滚动条
    private JScrollPane jScrollPane1, jScrollPane2;
    // 排行榜类型
    private JList<String> listPank;
    // 排行榜类型中的对象
    private DefaultListModel<String> pankModel;
    // 排行榜信息表格
    private JTable tablePankList;
    // 排行榜信息表格中的对象
    private DefaultTableModel tableModel;

    private Vector<Vector<String>> verVectors;// 设置所有排行榜信息的集合
    private Vector<String> verStrings;// 放置排行榜信息的集合

    private JLabel labtext1, labtext2, labtext3,// 当前排名
            labtext4;// 当前排行榜排名

    public  JLabel labgundong = new JLabel(CutButtonImage.getImage("inkImg/button/23.png", 17, 336));
    FormsOnOffBtn offBtn; //皮肤切换 313611232

    public FormsOnOffBtn getOffBtn() {
        return offBtn;
    }

    public void setOffBtn(FormsOnOffBtn offBtn) {
        this.offBtn = offBtn;
    }

    public RankingListJpanel() {

        this.setPreferredSize(new Dimension(642, 420));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);

        // 关闭按钮事件
        offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 60);
        offBtn.setBounds(642 - 37, 10, 25, 25);
        this.add(offBtn);

        Font font = new Font("宋体", 0, 14);
        labtext1 = new JLabel();
        labtext1.setForeground(Color.yellow);
        labtext1.setFont(font);
        labtext1.setBounds(255, 33, 85, 20);
        labtext1.setText("你的金钱：");
        this.add(labtext1);

        labtext2 = new JLabel();
        labtext2.setForeground(Color.white);
        labtext2.setFont(font);
        labtext2.setBounds(340, 33, 100, 20);
        this.add(labtext2);

        labtext3 = new JLabel();
        labtext3.setForeground(Color.yellow);
        labtext3.setFont(font);
        labtext3.setBounds(255, 53, 100, 20);
        labtext3.setText("你目前的排行：");
        this.add(labtext3);

        labtext4 = new JLabel();
        labtext4.setForeground(Color.white);
        labtext4.setFont(font);
        labtext4.setBounds(360, 53, 200, 20);
        labtext4.setText("暂时未能上榜，请继续加油");
        this.add(labtext4);

        labgundong.setBounds(220, 45, 17, 336);
        this.add(labgundong);

        // 申请列表对象
        pankModel = new DefaultListModel<String>();
        pankModel.addElement("  超级富豪榜");
        pankModel.addElement("  练功狂人榜");
        pankModel.addElement("  帮派战功榜");
        pankModel.addElement("  水陆积分榜");
        pankModel.addElement("  擂台积分榜");
        pankModel.addElement("  全民竞技榜");
        pankModel.addElement("  试炼幻境榜");
        pankModel.addElement("  天梯榜");

        // 申请列表
        listPank = new JList<String>();
        listPank.setSelectionBackground(new Color(33, 42, 52));
        listPank.setSelectionForeground(Color.white);
        listPank.setForeground(Color.white);
        listPank.setFont(new Font("楷体", 1, 16));
        listPank.setBackground(new Color(0, 0, 0, 0)); // 设置列表框为透明背景
        listPank.setFixedCellHeight(25);
        listPank.setModel(pankModel);
        listPank.addMouseListener(new MouseListener() {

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

                if (listPank.getSelectedIndex() != -1) {
                    int index = listPank.getSelectedIndex();
                    if(HuanPiConfig.pifuType==1) {//皮肤切换 313611232
                        if (index == 0) {// 超级富豪榜
                            icon1 = CutButtonImage.getImage("inkImg/background/69.png", -1, -1);
                            labtext1.setText("你的金钱:");
                            labtext2.setText(RoleData.getRoleData().getLoginResult().getGold().toString());
                            String mes = Agreement.getAgreement().pankinglistAgreement("1");
                            SendMessageUntil.toServer(mes);
                        } else if (index == 1) {// 练功狂人榜
                            icon1 = CutButtonImage.getImage("inkImg/background/70.png", -1, -1);
                            labtext1.setText("");
                            labtext2.setText("");
                            String mes = Agreement.getAgreement().pankinglistAgreement("2");
                            SendMessageUntil.toServer(mes);
                        } else if (index == 2) {// 帮派战功榜
                            icon1 = CutButtonImage.getImage("inkImg/background/71.png", -1, -1);
                            labtext1.setText("你的功绩值:");
                            BigDecimal big = RoleData.getRoleData().getLoginResult().getScoretype("帮派积分") != null ? RoleData
                                    .getRoleData().getLoginResult().getScoretype("帮派积分")
                                    : new BigDecimal(0);
                            labtext2.setText(big.toString());
                            String mes = Agreement.getAgreement().pankinglistAgreement("3");
                            SendMessageUntil.toServer(mes);
                        } else if (index == 3) {// 水陆积分榜
                            icon1 = CutButtonImage.getImage("inkImg/background/68.png", -1, -1);
                            labtext1.setText("你的积分:");
                            BigDecimal big = RoleData.getRoleData().getLoginResult().getScoretype("水陆积分") != null ? RoleData
                                    .getRoleData().getLoginResult().getScoretype("水陆积分")
                                    : new BigDecimal(0);
                            labtext2.setText(big.toString());
                            String mes = Agreement.getAgreement().pankinglistAgreement("4");
                            SendMessageUntil.toServer(mes);
                        } else if (index == 4) {// 擂台积分榜
                            icon1 = CutButtonImage.getImage("inkImg/background/68.png", -1, -1);
                            labtext1.setText("你的积分:");
                            BigDecimal big = RoleData.getRoleData().getLoginResult().getScoretype("水陆积分") != null ? RoleData
                                    .getRoleData().getLoginResult().getScoretype("水陆积分")
                                    : new BigDecimal(0);
                            labtext2.setText(big.toString());
                            String mes = Agreement.getAgreement().pankinglistAgreement("5");
                            SendMessageUntil.toServer(mes);
                        } else if (index == 5) {//TODO 全民竞技榜
                            icon1 = CutButtonImage.getImage("inkImg/background/68.png", -1, -1);
                            labtext1.setText("你的积分:");
                            BigDecimal big = RoleData.getRoleData().getLoginResult().getPkrecord() != null ? RoleData.getRoleData().getLoginResult().getPkrecord() : new BigDecimal(0);
                            String pk = getPk(big);
                            labtext2.setText(pk + big + "点");
                            String mes = Agreement.getAgreement().pankinglistAgreement("6");
                            SendMessageUntil.toServer(mes);
                        } else if (index == 6) {//TODO 试炼幻境榜
                            icon1 = CutButtonImage.getImage("inkImg/background/68.png", -1, -1);
                            labtext1.setText("你的层数:");
                            int sumReceive = TaskRoleData.SumReceive(6, 3);
                            int num = 0;
                            int lvl = 0;
                            if (sumReceive != 0) {
                                num = sumReceive % 6 != 0 ? sumReceive / 6 + 1 : sumReceive / 6;
                                lvl = sumReceive % 6 == 0 ? 6 : sumReceive % 6;
                            }
                            labtext2.setText(num + "层" + lvl + "关");
                            String mes = Agreement.getAgreement().pankinglistAgreement("7");
                            SendMessageUntil.toServer(mes);
                        } else if (index == 7) {//TODO 天梯榜
                            icon1 = CutButtonImage.getImage("inkImg/background/68.png", -1, -1);
                            labtext1.setText("你的积分:");
                            BigDecimal big = RoleData.getRoleData().getLoginResult().getTtRecord() != null ? RoleData.getRoleData().getLoginResult().getTtRecord() : new BigDecimal(0);
                            String pk = getttPk(big);
                            labtext2.setText(pk + big + "点");
                            String mes = Agreement.getAgreement().pankinglistAgreement("8");
                            SendMessageUntil.toServer(mes);
                        }
                    }else{
                        if (index == 0) {// 超级富豪榜
                            icon1 = CutButtonImage.getImage("img/xy2uiimg/SuperRichList.png", -1, -1);
                            labtext1.setText("你的金钱:");
                            labtext2.setText(RoleData.getRoleData().getLoginResult().getGold().toString());
                            String mes = Agreement.getAgreement().pankinglistAgreement("1");
                            SendMessageUntil.toServer(mes);
                        } else if (index == 1) {// 练功狂人榜
                            icon1 = CutButtonImage.getImage("img/xy2uiimg/Trainerlist.png", -1, -1);
                            labtext1.setText("");
                            labtext2.setText("");
                            String mes = Agreement.getAgreement().pankinglistAgreement("2");
                            SendMessageUntil.toServer(mes);
                        } else if (index == 2) {// 帮派战功榜
                            icon1 = CutButtonImage.getImage("img/xy2uiimg/Gangbattlelist.png", -1, -1);
                            labtext1.setText("你的功绩值:");
                            BigDecimal big = RoleData.getRoleData().getLoginResult().getScoretype("帮派积分") != null ? RoleData .getRoleData().getLoginResult().getScoretype("帮派积分") : new BigDecimal(0);
                            labtext2.setText(big.toString());
                            String mes = Agreement.getAgreement().pankinglistAgreement("3");
                            SendMessageUntil.toServer(mes);
                        } else if (index == 3) {// 水陆积分榜
                            icon1 = CutButtonImage.getImage("img/xy2uiimg/Waterwaystandings.png", -1, -1);
                            labtext1.setText("你的积分:");
                            BigDecimal big = RoleData.getRoleData().getLoginResult().getScoretype("水陆积分") != null ? RoleData
                                    .getRoleData().getLoginResult().getScoretype("水陆积分")
                                    : new BigDecimal(0);
                            labtext2.setText(big.toString());
                            String mes = Agreement.getAgreement().pankinglistAgreement("4");
                            SendMessageUntil.toServer(mes);
                        } else if (index == 4) {// 擂台积分榜
                            icon1 = CutButtonImage.getImage("img/xy2uiimg/Waterwaystandings.png", -1, -1);
                            labtext1.setText("你的积分:");
                            BigDecimal big = RoleData.getRoleData().getLoginResult().getScoretype("水陆积分") != null ? RoleData
                                    .getRoleData().getLoginResult().getScoretype("水陆积分")
                                    : new BigDecimal(0);
                            labtext2.setText(big.toString());
                            String mes = Agreement.getAgreement().pankinglistAgreement("5");
                            SendMessageUntil.toServer(mes);
                        } else if (index == 5) {//TODO 全民竞技榜
                            icon1 = CutButtonImage.getImage("img/xy2uiimg/Waterwaystandings.png", -1, -1);
                            labtext1.setText("你的积分:");
                            BigDecimal big = RoleData.getRoleData().getLoginResult().getPkrecord() != null ? RoleData.getRoleData().getLoginResult().getPkrecord() : new BigDecimal(0);
                            String pk = getPk(big);
                            labtext2.setText(pk + big + "点");
                            String mes = Agreement.getAgreement().pankinglistAgreement("6");
                            SendMessageUntil.toServer(mes);
                        } else if (index == 6) {//TODO 试炼幻境榜
                            icon1 = CutButtonImage.getImage("img/xy2uiimg/Waterwaystandings.png", -1, -1);
                            labtext1.setText("你的层数:");
                            int sumReceive = TaskRoleData.SumReceive(6, 3);
                            int num = 0;
                            int lvl = 0;
                            if (sumReceive != 0) {
                                num = sumReceive % 6 != 0 ? sumReceive / 6 + 1 : sumReceive / 6;
                                lvl = sumReceive % 6 == 0 ? 6 : sumReceive % 6;
                            }
                            labtext2.setText(num + "层" + lvl + "关");
                            String mes = Agreement.getAgreement().pankinglistAgreement("7");
                            SendMessageUntil.toServer(mes);
                        }else if (index == 7) {//TODO 天梯榜
                            icon1 = CutButtonImage.getImage("img/xy2uiimg/Waterwaystandings.png", -1, -1);
                            labtext1.setText("你的积分:");
                            BigDecimal big = RoleData.getRoleData().getLoginResult().getTtRecord() != null ? RoleData.getRoleData().getLoginResult().getTtRecord() : new BigDecimal(0);
                            String pk = getttPk(big);
                            labtext2.setText(pk + big + "点");
                            String mes = Agreement.getAgreement().pankinglistAgreement("8");
                            SendMessageUntil.toServer(mes);
                        }
                    }
                }
            }
        });
        // 申请列表滚动条
        jScrollPane1 = new JScrollPane(listPank);
        jScrollPane1.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane1.getVerticalScrollBar().setUI(new SrcollPanelUI());
        jScrollPane1.getViewport().setOpaque(false);
        jScrollPane1.setOpaque(false);
        jScrollPane1.setBounds(48, 28, 190, 373);
        jScrollPane1.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane1.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        this.add(jScrollPane1);

        tableModel = new DefaultTableModel();

        verVectors = new Vector<Vector<String>>();
        verStrings = new Vector<String>();
        verVectors.add(verStrings);
        tableModel.setDataVector(verVectors, Util.vector3);

        tablePankList = new JTable() {

            @Override
            public boolean isCellEditable(int row, int column) {
                // TODO Auto-generated method stub
                return false;
            }
        };
        tablePankList.setOpaque(false);

        // 帮派成员信息表格
        tablePankList.setShowGrid(false);

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                if (row < 3)
                    setForeground(Color.yellow);
                else
                    setForeground(Color.white);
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
        tablePankList.setFont(new Font("宋体", 0, 14));
        tablePankList.setBackground(UIUtils.Color_BACK);
        tablePankList.setModel(tableModel);

        // 设置列间距
        tablePankList.getColumnModel().getColumn(0).setPreferredWidth(60);
        tablePankList.getColumnModel().getColumn(1).setPreferredWidth(100);
        tablePankList.getColumnModel().getColumn(2).setPreferredWidth(105);
        tablePankList.getColumnModel().getColumn(3).setPreferredWidth(90);
        // 设置行宽
        tablePankList.setRowHeight(20);
        tablePankList.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tablePankList.isCellEditable(1, 1);
        tablePankList.setEnabled(true);

        // 帮派成员信息表格滚动条
        jScrollPane2 = new JScrollPane();
        jScrollPane2.setViewportView(tablePankList);
        jScrollPane2.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane2.getVerticalScrollBar().setUI(new SrcollPanelUI());
        jScrollPane2.getViewport().setOpaque(false);
        jScrollPane2.setOpaque(false);
        jScrollPane2.setBounds(239, 98, 383, 301);
        jScrollPane2.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane2.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        this.add(jScrollPane2);

    }
  //入门/进阶/精锐/英杰/豪侠/宗师/武圣/王者
    public String getPk(BigDecimal pkrecord){
        int intValue = pkrecord.divide(new BigDecimal(100)).intValue();
        if(intValue <=0){
            return "入门";
        }else if (intValue == 1){
            return "进阶";
        }else if (intValue == 2){
            return "精锐";
        }else if (intValue == 3){
            return "英杰";
        }else if (intValue == 4){
            return "豪侠";
        }else if (intValue == 5){
            return "宗师";
        }else if (intValue == 6){
            return "武圣";
        }else {
            return "王者";
        }
    }
    public String getttPk(BigDecimal pkrecord){
        int intValue = pkrecord.divide(new BigDecimal(100)).intValue();
        if(intValue <=0){
            return "倔强青铜";
        }else if (intValue == 1){
            return "秩序白银";
        }else if (intValue == 2){
            return "荣耀黄金";
        }else if (intValue == 3){
            return "尊贵铂金";
        }else if (intValue == 4){
            return "永恒钻石";
        }else if (intValue == 5){
            return "至尊星耀";
        }else if (intValue == 6){
            return "最强王者";
        }else {
            return "荣耀王者";
        }
    }

    private ImageIcon icon = CutButtonImage.getImage("inkImg/background/59.png", 642, 420);
    private ImageIcon icon1 = new ImageIcon("inkImg/background/69.png");

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        if(HuanPiConfig.pifuType==1) { //皮肤切换 313611232
            g.drawImage(icon.getImage(), 0, 0, 642, 420, this);
            g.drawImage(icon1.getImage(), 239, 77, 380, 21, this);
        }else{
            g.drawImage(icon.getImage(), 0, 0, 616, 442, this);
            g.drawImage(icon1.getImage(), 214, 89, 381, 21, this);
        }
        if (pankModel.size() > 14) {
            this.remove(labgundong);
        }
    }

    public ImageIcon getIcon1() {
        return icon1;
    }

    public void setIcon1(ImageIcon icon1) {
        this.icon1 = icon1;
    }

    public JList<String> getListPank() {
        return listPank;
    }

    public void setListPank(JList<String> listPank) {
        this.listPank = listPank;
    }

    public DefaultListModel<String> getPankModel() {
        return pankModel;
    }

    public void setPankModel(DefaultListModel<String> pankModel) {
        this.pankModel = pankModel;
    }

    public JTable getTablePankList() {
        return tablePankList;
    }

    public void setTablePankList(JTable tablePankList) {
        this.tablePankList = tablePankList;
    }

    public DefaultTableModel getTableModel() {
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

    public JLabel getLabtext1() {
        return labtext1;
    }

    public void setLabtext1(JLabel labtext1) {
        this.labtext1 = labtext1;
    }

    public JLabel getLabtext2() {
        return labtext2;
    }

    public void setLabtext2(JLabel labtext2) {
        this.labtext2 = labtext2;
    }

    public JLabel getLabtext3() {
        return labtext3;
    }

    public void setLabtext3(JLabel labtext3) {
        this.labtext3 = labtext3;
    }

    public JLabel getLabtext4() {
        return labtext4;
    }

    public void setLabtext4(JLabel labtext4) {
        this.labtext4 = labtext4;
    }

    public JScrollPane getjScrollPane1() {
        return jScrollPane1;
    }

    public void setjScrollPane1(JScrollPane jScrollPane1) {
        this.jScrollPane1 = jScrollPane1;
    }

    public JScrollPane getjScrollPane2() {
        return jScrollPane2;
    }

    public void setjScrollPane2(JScrollPane jScrollPane2) {
        this.jScrollPane2 = jScrollPane2;
    }

    public  JLabel getLabgundong() {
        return labgundong;
    }

    public  void setLabgundong(JLabel labgundong) {
        this.labgundong = labgundong;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }
}
