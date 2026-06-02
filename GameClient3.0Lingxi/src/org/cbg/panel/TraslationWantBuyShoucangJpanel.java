package org.cbg.panel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

import org.cbg.bean.SearchGoodsBean;
import org.cbg.btn.TrslationBtn;
import org.cbg.frame.TrslationMainJframe;
import org.cbg.until.TraslationTableUntil;
import org.come.Frame.ZhuFrame;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;

import com.tool.tcpimg.UIUtils;

/**
 * 我要买收藏面板
 * 
 * @author Administrator
 * 
 */
public class TraslationWantBuyShoucangJpanel extends JPanel {

    /**
     * 页码
     */
    private JLabel yema;

    /**
     * 页码按钮，首页，末页 , 左箭头, 右箭头,刷新
     */
    private TrslationBtn shouye, moye, leftArrows, rightArrows, refurbish;
    /**
     * 当前页码 最大页码
     * 
     */
    private int dangqianyeshu = 1, zuidayema = 50;

    private JScrollPane jScrollPane;

    public TraslationWantBuyShoucangJpanel() {

        this.setPreferredSize(new Dimension(590, 380));
        this.setOpaque(false);
        this.setLayout(null);

        jScrollPane = new JScrollPane();
        jScrollPane.setOpaque(false);
        jScrollPane.setBounds(8, 47, 571, 302);
        jScrollPane.setBorder(null);

        /**
         * 生成并展示数据
         */
        TraslationTableUntil.TableModel(jScrollPane, 10);
        jScrollPane.getVerticalScrollBar().setUnitIncrement(50);

        this.add(jScrollPane);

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
                     * ) 4、传递当前页数 5、搜索条件的整合 6、转换为json字符串 7、上传给服务器
                     * 
                     * start
                     */
                    SearchGoodsBean searchGoodsBean = new SearchGoodsBean();
                    // searchGoodsBean.setSaletype(8);
                    // searchGoodsBean.setContiontype(0);// 根据第一个下拉框改变
                    // searchGoodsBean.setSalename("种类=" +
                    // chooseZbKind.getText()+"||要求=" +
                    // chooseZbAskOf.getText());
                    // searchGoodsBean.setPageNum(dangqianyeshu);
                    String sendmes = Agreement.getAgreement().searchCollectionQueryAgreement(dangqianyeshu + "");
                    SendMessageUntil.toServer(sendmes);
                    TrslationMainJframe.getTrslationMainJframe().setPanelOpen(8);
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
                     * ) 4、传递当前页数 5、搜索条件的整合 6、转换为json字符串 7、上传给服务器
                     * 
                     * start
                     */
                    SearchGoodsBean searchGoodsBean = new SearchGoodsBean();
                    // searchGoodsBean.setSaletype(8);
                    // searchGoodsBean.setContiontype(0);// 根据第一个下拉框改变
                    // searchGoodsBean.setSalename("种类=" +
                    // chooseZbKind.getText()+"||要求=" +
                    // chooseZbAskOf.getText());
                    String sendmes = Agreement.getAgreement().searchCollectionQueryAgreement(dangqianyeshu + "");
                    SendMessageUntil.toServer(sendmes);
                    TrslationMainJframe.getTrslationMainJframe().setPanelOpen(8);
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
                     * ) 4、传递当前页数 5、搜索条件的整合 6、转换为json字符串 7、上传给服务器
                     * 
                     * start
                     */
                    SearchGoodsBean searchGoodsBean = new SearchGoodsBean();
                    // searchGoodsBean.setSaletype(8);
                    // searchGoodsBean.setContiontype(0);// 根据第一个下拉框改变
                    // searchGoodsBean.setSalename("种类=" +
                    // chooseZbKind.getText()+"||要求=" +
                    // chooseZbAskOf.getText());
                    // searchGoodsBean.setPageNum(dangqianyeshu);
                    String sendmes = Agreement.getAgreement().searchCollectionQueryAgreement(dangqianyeshu + "");
                    SendMessageUntil.toServer(sendmes);
                    TrslationMainJframe.getTrslationMainJframe().setPanelOpen(8);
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
                     * ) 4、传递当前页数 5、搜索条件的整合 6、转换为json字符串 7、上传给服务器
                     * 
                     * start
                     */
                    SearchGoodsBean searchGoodsBean = new SearchGoodsBean();
                    // searchGoodsBean.setSaletype(8);
                    // searchGoodsBean.setContiontype(0);// 根据第一个下拉框改变
                    // searchGoodsBean.setSalename("种类=" +
                    // chooseZbKind.getText()+"||要求=" +
                    // chooseZbAskOf.getText());
                    // searchGoodsBean.setPageNum(dangqianyeshu);
                    String sendmes = Agreement.getAgreement().searchCollectionQueryAgreement(dangqianyeshu + "");
                    SendMessageUntil.toServer(sendmes);
                    TrslationMainJframe.getTrslationMainJframe().setPanelOpen(8);
                    /**
                     * end
                     */
                } else {
                    ZhuFrame.getZhuJpanel().addPrompt2("已经没有下一页了");
                }
            }
        });

        /**
         * 刷新
         */
        refurbish = new TrslationBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, "刷新");
        refurbish.setBounds(546, 8, 34, 17);
        this.add(refurbish);
        refurbish.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub

                /**
                 * 将搜索信息传给服务器 1、初始化协议
                 * 2、修改搜索类型(1为首页搜索,2为大话币搜索,3道具,4召唤兽,5装备,6灵宝,7公示期,8收藏)
                 * 3、确认是否有二级搜索( 1 全部 2 召唤兽装备 3 地煞星符 4 宝石 5 召唤兽饰品 6 孩子装备 7 其它 8
                 * 1-14称 9 特殊召唤兽 10 高级守护 11 神兽 12 常规装备 13 神兵 14 仙器 15 配饰 16 护身符
                 * 17 灵宝 18 符石 19 道具类 20 召唤兽类 21 装备类 22 灵宝类 0 没有二级分类 ) 4、传递当前页数
                 * 5、搜索条件的整合 6、转换为json字符串 7、上传给服务器
                 * 
                 * start
                 */
                SearchGoodsBean searchGoodsBean = new SearchGoodsBean();
                // searchGoodsBean.setSaletype(8);
                // searchGoodsBean.setContiontype(0);// 根据第一个下拉框改变
                // searchGoodsBean.setSalename("种类=" +
                // chooseZbKind.getText()+"||要求=" + chooseZbAskOf.getText());
                // searchGoodsBean.setPageNum(dangqianyeshu);
                String sendmes = Agreement.getAgreement().searchCollectionQueryAgreement(dangqianyeshu + "");
                SendMessageUntil.toServer(sendmes);
                TrslationMainJframe.getTrslationMainJframe().setPanelOpen(8);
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
        if (icon1 == null) {
            icon1 = new ImageIcon("inkImg/background/167.png");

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
        this.zuidayema = zuidayema;
        yema.setText(this.dangqianyeshu + "/" + this.zuidayema);
    }


    public JLabel getYema() {
        return yema;
    }

    public void setYema(JLabel yema) {
        this.yema = yema;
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

    public TrslationBtn getRefurbish() {
        return refurbish;
    }

    public void setRefurbish(TrslationBtn refurbish) {
        this.refurbish = refurbish;
    }

    public ImageIcon getIcon1() {
        return icon1;
    }

    public void setIcon1(ImageIcon icon1) {
        this.icon1 = icon1;
    }

    public JScrollPane getjScrollPane() {
        return jScrollPane;
    }

    public void setjScrollPane(JScrollPane jScrollPane) {
        this.jScrollPane = jScrollPane;
    }

}
