package org.cbg.panel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

import org.cbg.bean.SearchGoodsBean;
import org.cbg.btn.TrslationBtn;
import org.cbg.frame.TrslationMainJframe;
import org.cbg.until.TraslationTableUntil;
import org.cbg.until.TreasurePavilionSearchUntil;
import org.come.Frame.ZhuFrame;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.GsonUtil;

import com.tool.tcpimg.UIUtils;

/**
 * 我要买公示期面板
 * 
 * @author Administrator
 * 
 */
public class TraslationWantBuyGongshiqiJpanel extends JLayeredPane {
    private static TraslationWantBuyGongshiqiJpanel traslationWantBuyGongshiqiJpanel;

    /**
     * 下拉框,页码,上排序,下排序
     */
    private JLabel chooseLeft, yema, upSort, downSort;
    /**
     * 下拉框列表
     */
    private TraslationSelectOptionJpanel chooseLeftModel;

    /**
     * 下拉框是否下拉（0是下拉，1是没下拉）排序标识（0为默认排序， 1 为升序 ，2 为降序）
     */
    private int leftFlag = 1, showOrder = 0;

    /**
     * 页码按钮，首页，末页 , 左箭头, 右箭头
     */
    private TrslationBtn shouye, moye, leftArrows, rightArrows, chooseLeftArrows;

    /**
     * 当前页码 最大页码
     * 
     */
    private int dangqianyeshu = 1, zuidayema = 50;

    private JScrollPane jScrollPane;

    public TraslationWantBuyGongshiqiJpanel() {
        // TODO Auto-generated constructor stub
        traslationWantBuyGongshiqiJpanel = this;
        this.setPreferredSize(new Dimension(590, 380));
        this.setOpaque(false);
        this.setLayout(null);

        jScrollPane = new JScrollPane();
        jScrollPane.setBounds(8, 60, 571, 289);
        TraslationTableUntil.TableModel(jScrollPane, 10);
        jScrollPane.getVerticalScrollBar().setUnitIncrement(50);

        chooseLeftArrows = new TrslationBtn("inkImg/button/8.png", 1);
        chooseLeftArrows.setBounds(120, 13, 18, 18);
        chooseLeftArrows.setOpaque(false);
        this.add(chooseLeftArrows);
        /**
         * 左下拉框设置
         */
        chooseLeft = new JLabel("全部");
        chooseLeft.setBounds(24, 10, 118, 20);
        chooseLeft.setForeground(Color.white);
        chooseLeft.setOpaque(false);
        this.add(chooseLeft);
        String[] rowDataLeft = { "全部", "道具类", "召唤兽类", "装备类", "灵宝类" };
        chooseLeftModel = new TraslationSelectOptionJpanel(118, 120, "inkImg/background/19.png", rowDataLeft);
        chooseLeftModel.setBounds(19, 30, 118, 120);
        chooseLeftModel.setVisible(false);
        this.add(chooseLeftModel, 10, 1);

        chooseLeftArrows.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub
                if (leftFlag == 1) {
                    chooseLeftModel.setVisible(true);
                    leftFlag = 0;
                } else {
                    chooseLeftModel.setVisible(false);
                    leftFlag = 1;
                }
            }

        });
        chooseLeftModel.getJlist().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // int count = chooseLeftModel.getJlist().getSelectedIndex();
                String getname = chooseLeftModel.getJlist().getSelectedValue();
                chooseLeft.setText(getname);
                chooseLeftModel.setVisible(false);
                leftFlag = 1;
                dangqianyeshu = 1;
                /**
                 * 将搜索信息传给服务器 1、初始化协议
                 * 2、修改搜索类型(1为首页搜索,2为大话币搜索,3道具,4召唤兽,5装备,6灵宝,7公示期,8收藏)
                 * 3、确认是否有二级搜索( 1 全部 2 召唤兽装备 3 地煞星符 4 宝石 5 召唤兽饰品 6 孩子装备 7 其它 8
                 * 1-14称 9 特殊召唤兽 10 高级守护 11 神兽 12 常规装备 13 神兵 14 仙器 15 配饰 16 护身符
                 * 17 灵宝 18 符石 19 道具类 20 召唤兽类 21 装备类 22 灵宝类 0 没有二级分类 ) 4、传当前页码
                 * 5、搜索条件的整合 6、转换为json字符串 7、上传给服务器
                 * 
                 * start
                 */
                SearchGoodsBean searchGoodsBean = new SearchGoodsBean();

                searchGoodsBean.setSaletype(TreasurePavilionSearchUntil.GetPublicNoticePeriod(chooseLeft.getText()));
                searchGoodsBean.setPageNum(dangqianyeshu);
                searchGoodsBean.setShow(2);
                searchGoodsBean.setOrder(showOrder);
                String sendmes = Agreement.getAgreement().searchGoodsAgreement(
                        GsonUtil.getGsonUtil().getgson().toJson(searchGoodsBean));
                SendMessageUntil.toServer(sendmes);
                TrslationMainJframe.getTrslationMainJframe().setPanelOpen(7);
                /**
                 * end
                 */
            }
        });

        this.add(jScrollPane, 10, -1);

        /**
         * 页码设置
         */
        yema = new JLabel(dangqianyeshu + "/" + zuidayema);
        yema.setBounds(258, 356, 58, 17);
        yema.setForeground(Color.white);
        yema.setOpaque(false);

        yema.setHorizontalAlignment(SwingConstants.CENTER);
        this.add(yema);

        shouye = new TrslationBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "首页");
        shouye.setBounds(200 - 4, 354, 34, 17);
        this.add(shouye);
        shouye.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub
                if (dangqianyeshu != 1) {
                    dangqianyeshu = 1;
                    yema.setText(dangqianyeshu + "/" + zuidayema);
                    /**
                     * 将搜索信息传给服务器 1、初始化协议
                     * 2、修改搜索类型(1为首页搜索,2为大话币搜索,3道具,4召唤兽,5装备,6灵宝,7公示期,8收藏)
                     * 3、确认是否有二级搜索( 1 全部 2 召唤兽装备 3 地煞星符 4 宝石 5 召唤兽饰品 6 孩子装备 7 其它
                     * 8 1-14称 9 特殊召唤兽 10 高级守护 11 神兽 12 常规装备 13 神兵 14 仙器 15 配饰
                     * 16 护身符 17 灵宝 18 符石 19 道具类 20 召唤兽类 21 装备类 22 灵宝类 0 没有二级分类
                     * ) 4、传当前页码 5、搜索条件的整合 6、转换为json字符串 7、上传给服务器
                     * 
                     * start
                     */
                    SearchGoodsBean searchGoodsBean = new SearchGoodsBean();
                    searchGoodsBean.setSaletype(TreasurePavilionSearchUntil.GetPublicNoticePeriod(chooseLeft.getText()));
                    // searchGoodsBean.setContiontype(TreasurePavilionSearchUntil
                    // .GetPublicNoticePeriod(chooseLeft.getText()));//
                    // 根据第一个下拉框改变
                    searchGoodsBean.setPageNum(dangqianyeshu);
                    searchGoodsBean.setShow(2);
                    searchGoodsBean.setOrder(showOrder);
                    String sendmes = Agreement.getAgreement().searchGoodsAgreement(
                            GsonUtil.getGsonUtil().getgson().toJson(searchGoodsBean));
                    SendMessageUntil.toServer(sendmes);
                    TrslationMainJframe.getTrslationMainJframe().setPanelOpen(7);
                    /**
                     * end
                     */
                } else {
                    ZhuFrame.getZhuJpanel().addPrompt2("已在首页");
                }
            }
        });

        leftArrows = new TrslationBtn("inkImg/button/10.png", 1);
        leftArrows.setBounds(235, 354, 19, 20);
        this.add(leftArrows);
        leftArrows.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub
                if (dangqianyeshu > 1) {
                    dangqianyeshu--;
                    yema.setText(dangqianyeshu + "/" + zuidayema);

                    /**
                     * 将搜索信息传给服务器 1、初始化协议
                     * 2、修改搜索类型(1为首页搜索,2为大话币搜索,3道具,4召唤兽,5装备,6灵宝,7公示期,8收藏)
                     * 3、确认是否有二级搜索( 1 全部 2 召唤兽装备 3 地煞星符 4 宝石 5 召唤兽饰品 6 孩子装备 7 其它
                     * 8 1-14称 9 特殊召唤兽 10 高级守护 11 神兽 12 常规装备 13 神兵 14 仙器 15 配饰
                     * 16 护身符 17 灵宝 18 符石 19 道具类 20 召唤兽类 21 装备类 22 灵宝类 0 没有二级分类
                     * ) 4、传当前页码 5、搜索条件的整合 6、转换为json字符串 7、上传给服务器
                     * 
                     * start
                     */
                    SearchGoodsBean searchGoodsBean = new SearchGoodsBean();
                    searchGoodsBean.setSaletype(TreasurePavilionSearchUntil.GetPublicNoticePeriod(chooseLeft.getText()));
                    // searchGoodsBean.setContiontype(TreasurePavilionSearchUntil
                    // .GetPublicNoticePeriod(chooseLeft.getText()));//
                    // 根据第一个下拉框改变
                    searchGoodsBean.setPageNum(dangqianyeshu);
                    searchGoodsBean.setShow(2);
                    searchGoodsBean.setOrder(showOrder);
                    String sendmes = Agreement.getAgreement().searchGoodsAgreement(
                            GsonUtil.getGsonUtil().getgson().toJson(searchGoodsBean));
                    SendMessageUntil.toServer(sendmes);
                    TrslationMainJframe.getTrslationMainJframe().setPanelOpen(7);
                    /**
                     * end
                     */
                } else {
                    ZhuFrame.getZhuJpanel().addPrompt2("已经没有上一页了");
                }
            }
        });

        moye = new TrslationBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "末页");
        moye.setBounds(342, 354, 34, 17);
        this.add(moye);

        moye.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub
                if (dangqianyeshu != zuidayema) {
                    dangqianyeshu = zuidayema;
                    yema.setText(dangqianyeshu + "/" + zuidayema);
                    /**
                     * 将搜索信息传给服务器 1、初始化协议
                     * 2、修改搜索类型(1为首页搜索,2为大话币搜索,3道具,4召唤兽,5装备,6灵宝,7公示期,8收藏)
                     * 3、确认是否有二级搜索( 1 全部 2 召唤兽装备 3 地煞星符 4 宝石 5 召唤兽饰品 6 孩子装备 7 其它
                     * 8 1-14称 9 特殊召唤兽 10 高级守护 11 神兽 12 常规装备 13 神兵 14 仙器 15 配饰
                     * 16 护身符 17 灵宝 18 符石 19 道具类 20 召唤兽类 21 装备类 22 灵宝类 0 没有二级分类
                     * ) 4、传当前页码 5、搜索条件的整合 6、转换为json字符串 7、上传给服务器
                     * 
                     * start
                     */
                    SearchGoodsBean searchGoodsBean = new SearchGoodsBean();
                    searchGoodsBean.setSaletype(TreasurePavilionSearchUntil.GetPublicNoticePeriod(chooseLeft.getText()));
                    // searchGoodsBean.setContiontype(TreasurePavilionSearchUntil
                    // .GetPublicNoticePeriod(chooseLeft.getText()));//
                    // 根据第一个下拉框改变
                    searchGoodsBean.setPageNum(dangqianyeshu);
                    searchGoodsBean.setShow(2);
                    searchGoodsBean.setOrder(showOrder);
                    String sendmes = Agreement.getAgreement().searchGoodsAgreement(
                            GsonUtil.getGsonUtil().getgson().toJson(searchGoodsBean));
                    SendMessageUntil.toServer(sendmes);
                    TrslationMainJframe.getTrslationMainJframe().setPanelOpen(7);
                    /**
                     * end
                     */

                } else {
                    ZhuFrame.getZhuJpanel().addPrompt2("已在末页");
                }
            }
        });

        rightArrows = new TrslationBtn("inkImg/button/9.png", 1);
        rightArrows.setBounds(320, 354, 19, 20);
        this.add(rightArrows);
        rightArrows.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub
                if (dangqianyeshu < zuidayema) {
                    dangqianyeshu++;
                    yema.setText(dangqianyeshu + "/" + zuidayema);
                    /**
                     * 将搜索信息传给服务器 1、初始化协议
                     * 2、修改搜索类型(1为首页搜索,2为大话币搜索,3道具,4召唤兽,5装备,6灵宝,7公示期,8收藏)
                     * 3、确认是否有二级搜索( 1 全部 2 召唤兽装备 3 地煞星符 4 宝石 5 召唤兽饰品 6 孩子装备 7 其它
                     * 8 1-14称 9 特殊召唤兽 10 高级守护 11 神兽 12 常规装备 13 神兵 14 仙器 15 配饰
                     * 16 护身符 17 灵宝 18 符石 19 道具类 20 召唤兽类 21 装备类 22 灵宝类 0 没有二级分类
                     * ) 4、传当前页码 5、搜索条件的整合 6、转换为json字符串 7、上传给服务器
                     * 
                     * start
                     */
                    SearchGoodsBean searchGoodsBean = new SearchGoodsBean();
                    searchGoodsBean.setSaletype(TreasurePavilionSearchUntil.GetPublicNoticePeriod(chooseLeft.getText()));
                    // searchGoodsBean.setContiontype(TreasurePavilionSearchUntil
                    // .GetPublicNoticePeriod(chooseLeft.getText()));//
                    // 根据第一个下拉框改变
                    searchGoodsBean.setPageNum(dangqianyeshu);
                    searchGoodsBean.setShow(2);
                    searchGoodsBean.setOrder(showOrder);
                    String sendmes = Agreement.getAgreement().searchGoodsAgreement(
                            GsonUtil.getGsonUtil().getgson().toJson(searchGoodsBean));
                    SendMessageUntil.toServer(sendmes);
                    TrslationMainJframe.getTrslationMainJframe().setPanelOpen(7);
                    /**
                     * end
                     */
                } else {
                    ZhuFrame.getZhuJpanel().addPrompt2("已经没有下一页了");
                }
            }
        });

        /**
         * 排序
         */
        upSort = new JLabel();
        upSort.setBounds(333, 44, 6, 11);
        upSort.setBorder(null);
        upSort.setBackground(null);
        upSort.setOpaque(false);
        upSort.setIcon(CutButtonImage.getImage("img/xy2uiimg/↑(白色)w6,h11px.png", 6, 11));
        this.add(upSort);
        upSort.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                upSort.setIcon(CutButtonImage.getImage("img/xy2uiimg/↑(红色)w6,h11px.png", 6, 11));
                downSort.setIcon(CutButtonImage.getImage("img/xy2uiimg/↓(白色)w6,h11px.png", 6, 11));
                dangqianyeshu = 1;
                showOrder = 1;
                /**
                 * 将搜索信息传给服务器 1、初始化协议
                 * 2、修改搜索类型(1为首页搜索,2为大话币搜索,3道具,4召唤兽,5装备,6灵宝,7公示期,8收藏)
                 * 3、确认是否有二级搜索( 1 全部 2 召唤兽装备 3 地煞星符 4 宝石 5 召唤兽饰品 6 孩子装备 7 其它 8
                 * 1-14称 9 特殊召唤兽 10 高级守护 11 神兽 12 常规装备 13 神兵 14 仙器 15 配饰 16 护身符
                 * 17 灵宝 18 符石 19 道具类 20 召唤兽类 21 装备类 22 灵宝类 0 没有二级分类 ) 4、传当前页码
                 * 5、搜索条件的整合 6、转换为json字符串 7、上传给服务器
                 * 
                 * start
                 */
                SearchGoodsBean searchGoodsBean = new SearchGoodsBean();
                searchGoodsBean.setSaletype(TreasurePavilionSearchUntil.GetPublicNoticePeriod(chooseLeft.getText()));
                // searchGoodsBean.setContiontype(TreasurePavilionSearchUntil
                // .GetPublicNoticePeriod(chooseLeft.getText()));// 根据第一个下拉框改变
                searchGoodsBean.setPageNum(dangqianyeshu);
                searchGoodsBean.setShow(2);
                searchGoodsBean.setOrder(showOrder);
                String sendmes = Agreement.getAgreement().searchGoodsAgreement(
                        GsonUtil.getGsonUtil().getgson().toJson(searchGoodsBean));
                SendMessageUntil.toServer(sendmes);
                TrslationMainJframe.getTrslationMainJframe().setPanelOpen(7);
                /**
                 * end
                 */
            }
        });

        downSort = new JLabel();
        downSort.setBounds(343, 44, 6, 11);
        downSort.setBorder(null);
        downSort.setBackground(null);
        downSort.setOpaque(false);
        downSort.setIcon(CutButtonImage.getImage("img/xy2uiimg/↓(白色)w6,h11px.png", 6, 11));
        this.add(downSort);
        downSort.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                upSort.setIcon(CutButtonImage.getImage("img/xy2uiimg/↑(白色)w6,h11px.png", 6, 11));
                downSort.setIcon(CutButtonImage.getImage("img/xy2uiimg/↓(红色)w6,h11px.png", 6, 11));
                dangqianyeshu = 1;
                showOrder = 2;
                /**
                 * 将搜索信息传给服务器 1、初始化协议
                 * 2、修改搜索类型(1为首页搜索,2为大话币搜索,3道具,4召唤兽,5装备,6灵宝,7公示期,8收藏)
                 * 3、确认是否有二级搜索( 1 全部 2 召唤兽装备 3 地煞星符 4 宝石 5 召唤兽饰品 6 孩子装备 7 其它 8
                 * 1-14称 9 特殊召唤兽 10 高级守护 11 神兽 12 常规装备 13 神兵 14 仙器 15 配饰 16 护身符
                 * 17 灵宝 18 符石 19 道具类 20 召唤兽类 21 装备类 22 灵宝类 0 没有二级分类 ) 4、传当前页码
                 * 5、搜索条件的整合 6、转换为json字符串 7、上传给服务器
                 * 
                 * start
                 */
                SearchGoodsBean searchGoodsBean = new SearchGoodsBean();
                searchGoodsBean.setSaletype(TreasurePavilionSearchUntil.GetPublicNoticePeriod(chooseLeft.getText()));
                // searchGoodsBean.setContiontype(TreasurePavilionSearchUntil
                // .GetPublicNoticePeriod(chooseLeft.getText()));// 根据第一个下拉框改变
                searchGoodsBean.setPageNum(dangqianyeshu);
                searchGoodsBean.setShow(2);
                searchGoodsBean.setOrder(showOrder);
                String sendmes = Agreement.getAgreement().searchGoodsAgreement(
                        GsonUtil.getGsonUtil().getgson().toJson(searchGoodsBean));
                SendMessageUntil.toServer(sendmes);
                TrslationMainJframe.getTrslationMainJframe().setPanelOpen(7);
                /**
                 * end
                 */

            }
        });
    }

    private ImageIcon icon1;

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);

        if (icon1 == null) {
            icon1 = new ImageIcon("inkImg/background/27.png");

        }
        g.drawImage(icon1.getImage(), 0, 0, 590, 380, this);

    }

    /**
     * 刷新页面的页码
     * 
     * @param dangqianyema
     * @param zuidayema
     * 
     */
    public void setPage(int zuidayema) {
        // if(dangqianyeshu >zuidayema){
        // dangqianyeshu = zuidayema -1;
        // }
        this.zuidayema = zuidayema;
        yema.setText(this.dangqianyeshu + "/" + this.zuidayema);
    }

    public static TraslationWantBuyGongshiqiJpanel getTraslationWantBuyGongshiqiJpanel() {
        return traslationWantBuyGongshiqiJpanel;
    }

    public static void setTraslationWantBuyGongshiqiJpanel(
            TraslationWantBuyGongshiqiJpanel traslationWantBuyGongshiqiJpanel) {
        TraslationWantBuyGongshiqiJpanel.traslationWantBuyGongshiqiJpanel = traslationWantBuyGongshiqiJpanel;
    }

    public JLabel getChooseLeft() {
        return chooseLeft;
    }

    public void setChooseLeft(JLabel chooseLeft) {
        this.chooseLeft = chooseLeft;
    }

    public JLabel getYema() {
        return yema;
    }

    public void setYema(JLabel yema) {
        this.yema = yema;
    }

    public JLabel getUpSort() {
        return upSort;
    }

    public void setUpSort(JLabel upSort) {
        this.upSort = upSort;
    }

    public JLabel getDownSort() {
        return downSort;
    }

    public void setDownSort(JLabel downSort) {
        this.downSort = downSort;
    }

    public TraslationSelectOptionJpanel getChooseLeftModel() {
        return chooseLeftModel;
    }

    public void setChooseLeftModel(TraslationSelectOptionJpanel chooseLeftModel) {
        this.chooseLeftModel = chooseLeftModel;
    }

    public int getLeftFlag() {
        return leftFlag;
    }

    public void setLeftFlag(int leftFlag) {
        this.leftFlag = leftFlag;
    }

    public TrslationBtn getShouye() {
        return shouye;
    }

    public void setShouye(TrslationBtn shouye) {
        this.shouye = shouye;
    }

    public TrslationBtn getMoye() {
        return moye;
    }

    public void setMoye(TrslationBtn moye) {
        this.moye = moye;
    }

    public TrslationBtn getLeftArrows() {
        return leftArrows;
    }

    public void setLeftArrows(TrslationBtn leftArrows) {
        this.leftArrows = leftArrows;
    }

    public TrslationBtn getRightArrows() {
        return rightArrows;
    }

    public void setRightArrows(TrslationBtn rightArrows) {
        this.rightArrows = rightArrows;
    }

    public TrslationBtn getChooseLeftArrows() {
        return chooseLeftArrows;
    }

    public void setChooseLeftArrows(TrslationBtn chooseLeftArrows) {
        this.chooseLeftArrows = chooseLeftArrows;
    }

    public ImageIcon getIcon1() {
        return icon1;
    }

    public void setIcon1(ImageIcon icon1) {
        this.icon1 = icon1;
    }

    public int getDangqianyeshu() {
        return dangqianyeshu;
    }

    public void setDangqianyeshu(int dangqianyeshu) {
        this.dangqianyeshu = dangqianyeshu;
    }

    public int getZuidayema() {
        return zuidayema;
    }

    public void setZuidayema(int zuidayema) {
        this.zuidayema = zuidayema;
    }

    public JScrollPane getjScrollPane() {
        return jScrollPane;
    }

    public void setjScrollPane(JScrollPane jScrollPane) {
        this.jScrollPane = jScrollPane;
    }

    public int getShowOrder() {
        return showOrder;
    }

    public void setShowOrder(int showOrder) {
        this.showOrder = showOrder;
    }

}
