package org.cbg.panel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.math.RoundingMode;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.cbg.btn.CBGDahuabiBuyBtn;
import org.cbg.btn.TrslationBtn;
import org.cbg.entity.Collection;
import org.cbg.entity.Salegoods;
import org.cbg.frame.TraslationCommodityJFrame;
import org.cbg.frame.TrslationMainJframe;
import org.cbg.mouslisten.CBGmoveMouslisten;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.GsonUtil;
import org.come.until.UserData;

import com.tool.tcpimg.UIUtils;

/**
 * 我要买大话币模型面板
 * 
 * @author Administrator
 * 
 */

public class TraslationWantBuyDahuabiModelJpanel extends JPanel {
    // 展示底框 展示图标 大话币上 大话币下 价格 单价
    private JLabel zhanshidikuang, tupian, dahuabishang, dahuabixia, danjia, price;

    /** 字段名:shoucang 收藏按钮 <br> */
    private TrslationBtn shoucang;
    // 购买button
    private CBGDahuabiBuyBtn buy;

    /**
     * 是否被收藏标识(0表示被收藏，1表示没有被收藏) 公示期标识(0 在公示期 ， 1上架)
     */
    private int stateOrNo = 1, gongshiqiBiaoshi = 0;

    public TraslationWantBuyDahuabiModelJpanel() {
        /**
         * 面板设置
         */
        this.setLayout(null);
        this.setPreferredSize(new Dimension(550, 50));
        this.setOpaque(false);
        shoucang = new TrslationBtn("inkImg/button/74.png", 1);
        tupian = new JLabel();
        zhanshidikuang = new JLabel();
        dahuabishang = new JLabel("大话币");
        dahuabixia = new JLabel("三亿九千九百九十九万");
        danjia = new JLabel("48.6万两/元");

        zhanshidikuang.setBorder(null);
        zhanshidikuang.setBounds(40, 5, 39, 39);
        zhanshidikuang.setIcon(CutButtonImage.getImage("inkImg/background/10.png", 39, 39));
        zhanshidikuang.setOpaque(false);
        this.add(zhanshidikuang);

        price = new JLabel("￥100000.0");
        dahuabishang.setFont(UIUtils.TEXT_FONT);
        dahuabishang.setForeground(Color.white);
        dahuabixia.setFont(UIUtils.TEXT_FONT);
        dahuabixia.setForeground(Color.white);
        dahuabixia.setHorizontalAlignment(SwingConstants.CENTER);
        danjia.setFont(UIUtils.TEXT_FONT);
        danjia.setForeground(Color.white);
        danjia.setHorizontalAlignment(SwingConstants.CENTER);
        price.setFont(UIUtils.TEXT_FONT);
        price.setForeground(Color.white);
        price.setHorizontalAlignment(SwingConstants.CENTER);

        shoucang.setBounds(5, 5, 29, 29);
        tupian.setBounds(40, 5, 39, 39);
        dahuabishang.setBounds(155, -5, 100, 24);
        dahuabixia.setBounds(100, 15, 150, 24);
        price.setBounds(230, 0, 125, 40);
        danjia.setBounds(350, 0, 125, 40);

        buy = new CBGDahuabiBuyBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, 2, "购买", this);
        buy.setBounds(470, 10, 60, 26);
        buy.setBorder(null);
        buy.setOpaque(false);

        this.add(buy);
        this.add(shoucang);
        this.add(tupian);
        this.add(dahuabishang);
        this.add(dahuabixia);
        this.add(danjia);
        this.add(price);
        // 是否被收藏
        shoucang.addMouseListener(new MouseListener() {

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {

            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON1) {
                    JPanel source = (JPanel) e.getSource();
                    // source.getComponentAt(JButton);

                    try {
                        if (stateOrNo == 1) {
                            shoucang.setIcons(CutButtonImage.cuts("inkImg/button/73.png"));
                            stateOrNo = 0;
                        } else {
                            shoucang.setIcons(CutButtonImage.cuts("inkImg/button/74.png"));
                            stateOrNo = 1;
                        }
                    } catch (Exception e1) {
                        // TODO Auto-generated catch block
                        e1.printStackTrace();
                    }
                }
                /**
                 * 藏宝阁收藏-取消 1、初始化Collection对象 2、添加角色ID，商品ID 3、根据标识转为对应的json字符串
                 * 4、提交给服务器
                 */
                Collection collection = new Collection();
                collection.setRoleid(new BigDecimal(buy.getName()));
                collection.setSaleid(new BigDecimal(tupian.getName()));
                String sendmes = Agreement.getAgreement().searchCollectionAgreement(
                        GsonUtil.getGsonUtil().getgson().toJson(collection));
                SendMessageUntil.toServer(sendmes);
            }
        });
    }

    private Salegoods salegoods;

    /**
     * 添加数据
     * 
     * @param salegoods
     */
    public TraslationWantBuyDahuabiModelJpanel(Salegoods salegoods) {

        this.setLayout(null);
        this.setPreferredSize(new Dimension(550, 50));
        this.setOpaque(false);
        this.salegoods = salegoods;
        shoucang = new TrslationBtn("inkImg/button/74.png", 1);
        tupian = new JLabel();
        zhanshidikuang = new JLabel();
        dahuabishang = new JLabel("大话币");
        dahuabixia = new JLabel(UserData.getMS(salegoods.getOtherid()));
        danjia = new JLabel();
        if (salegoods.getSaleprice() != null && salegoods.getSalename() != null) {
            danjia.setText(salegoods.getOtherid().divide(salegoods.getSaleprice().multiply(new BigDecimal(10000)), 2,
                    RoundingMode.HALF_UP)
                    + "万两/仙玉");
        }

        zhanshidikuang.setBorder(null);
        zhanshidikuang.setBounds(40, 5, 39, 39);
        zhanshidikuang.setIcon(CutButtonImage.getImage("inkImg/background/10.png", 39, 39));
        zhanshidikuang.setOpaque(false);
        this.add(zhanshidikuang);

        price = new JLabel();
        if (salegoods.getSaleprice() != null) {
            price.setText(salegoods.getSaleprice() + "");
        }
        dahuabishang.setFont(UIUtils.TEXT_FONT2);
        dahuabishang.setForeground(Color.white);
        dahuabixia.setFont(UIUtils.TEXT_FONT2);
        dahuabixia.setForeground(Color.white);
        dahuabixia.setHorizontalAlignment(SwingConstants.CENTER);
        danjia.setFont(UIUtils.TEXT_FONT2);
        danjia.setForeground(Color.white);
        danjia.setHorizontalAlignment(SwingConstants.CENTER);
        price.setFont(UIUtils.TEXT_FONT2);
        price.setForeground(Color.white);
        price.setHorizontalAlignment(SwingConstants.CENTER);

        /**
         * 修改名字来添加数据
         */
        // 上架角色ID
        if (salegoods.getRoleid() != null) {
            price.setName(salegoods.getRoleid().toString());
        }
        // BUYROLE 绑定买家ID
        if (salegoods.getBuyrole() != null) {
            danjia.setName(salegoods.getBuyrole().toString());
        }
        // 表ID
        if (salegoods.getSaleid() != null) {
            tupian.setName(salegoods.getSaleid().toString());
        }
        // 对应数据库表ID
        if (salegoods.getOtherid() != null) {
            dahuabixia.setName(salegoods.getOtherid().toString());
        }

        buy = new CBGDahuabiBuyBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, 1, "购买",
                this);
        gongshiqiBiaoshi = 1;
        // 上架时间的转换
        if (salegoods.getUptime() != null) {
            String remainingTime = TrslationMainJframe.remainingTime(salegoods.getUptime(), 168);
            dahuabishang.setName(remainingTime);
        }

        // 类型
        if (salegoods.getSaletype() != null) {
            buy.setName(salegoods.getSaletype().toString());
        }

        // 收藏默认没收藏
        try {
            shoucang.setIcons(CutButtonImage.cuts("inkImg/button/74.png"));
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        stateOrNo = 1;
        if (salegoods.getSaleskin() != null) {
            tupian.setIcon(CutButtonImage.getImage("img/item/" + salegoods.getSaleskin() + ".png", 39, 39));
        }

        shoucang.setBounds(5, 5, 28, 28);
        tupian.setBounds(40, 5, 39, 39);
        dahuabishang.setBounds(165, 0, 100, 24);
        dahuabixia.setBounds(100, 20, 150, 24);
        price.setBounds(230, 0, 125, 40);
        danjia.setBounds(350, 0, 125, 40);

        buy.setBounds(470, 10, 60, 26);
        buy.setBorder(null);
        buy.setOpaque(false);

        this.add(buy);
        this.add(shoucang);
        this.add(tupian);
        this.add(dahuabishang);
        this.add(dahuabixia);
        this.add(danjia);
        this.add(price);
        // 是否被收藏
        shoucang.addMouseListener(new MouseListener() {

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
                // TODO Auto-generated method stub
                if (e.getButton() == MouseEvent.BUTTON1) {
                    try {
                        if (stateOrNo == 1) {
                            shoucang.setIcons(CutButtonImage.cuts("inkImg/button/73.png"));
                            stateOrNo = 0;
                        } else {
                            shoucang.setIcons(CutButtonImage.cuts("inkImg/button/74.png"));
                            stateOrNo = 1;
                        }
                    } catch (Exception e1) {
                        // TODO Auto-generated catch block
                        e1.printStackTrace();
                    }
                    if (tupian.getName().equals(
                            TraslationCommodityJFrame.getTraslationCommodityJFrame().getTraslationCommodityMainJPane()
                                    .getName())) {
                        TraslationCommodityJFrame.getTraslationCommodityJFrame().getTraslationCommodityMainJPane()
                                .getShoucang().setIcons(shoucang.getIcons());
                    }
                    /**
                     * 藏宝阁收藏-取消 1、初始化Collection对象 2、添加角色ID，商品ID
                     * 3、根据标识转为对应的json字符串 4、提交给服务器
                     */
                    // Collection collection = new Collection();
                    // collection.setRoleid(new BigDecimal(price.getName()));
                    // collection.setSaleid(new BigDecimal(tupian.getName()));
                    String sendmes = Agreement.getAgreement().searchCollectionAgreement(tupian.getName());
                    SendMessageUntil.toServer(sendmes);
                }

            }
        });

        /**
         * 添加展示面板
         */
        tupian.addMouseListener(new CBGmoveMouslisten(salegoods.getSaletype(), salegoods.getOtherid()));

    }

    /**
     * 添加数据(指定购买)
     * 
     * @param salegoods
     */
    public TraslationWantBuyDahuabiModelJpanel(Salegoods salegoods, int i) {

        this.setLayout(null);
        this.setPreferredSize(new Dimension(550, 50));
        this.setOpaque(false);
        this.salegoods = salegoods;
        shoucang = new TrslationBtn("inkImg/button/74.png", 1);
        tupian = new JLabel();
        zhanshidikuang = new JLabel();
        dahuabishang = new JLabel("大话币");
        dahuabixia = new JLabel(UserData.getMS(salegoods.getOtherid()));
        danjia = new JLabel();
        // if (salegoods.getSaleprice() != null && salegoods.getSalename() !=
        // null) {
        // danjia.setText(salegoods.getOtherid().divide(salegoods.getSaleprice().multiply(new
        // BigDecimal(10000)), 2,
        // RoundingMode.HALF_UP)
        // + "万两/元");
        // }

        zhanshidikuang.setBorder(null);
        zhanshidikuang.setBounds(40, 5, 39, 39);
        zhanshidikuang.setIcon(CutButtonImage.getImage("inkImg/background/10.png", 39, 39));
        zhanshidikuang.setOpaque(false);
        this.add(zhanshidikuang);

        price = new JLabel();
        if (salegoods.getSaleprice() != null) {
            price.setText(salegoods.getSaleprice() + "");
        }
        dahuabishang.setFont(UIUtils.TEXT_FONT2);
        dahuabishang.setForeground(Color.white);
        dahuabixia.setFont(UIUtils.TEXT_FONT2);
        dahuabixia.setForeground(Color.white);
        dahuabixia.setHorizontalAlignment(SwingConstants.CENTER);
        danjia.setFont(UIUtils.TEXT_FONT2);
        danjia.setForeground(Color.white);
        price.setFont(UIUtils.TEXT_FONT2);
        price.setForeground(Color.white);

        /**
         * 修改名字来添加数据
         */
        // 上架角色ID
        if (salegoods.getRoleid() != null) {
            price.setName(salegoods.getRoleid().toString());
        }
        // BUYROLE 绑定买家ID
        if (salegoods.getBuyrole() != null) {
            danjia.setName(salegoods.getBuyrole().toString());
        }
        // 表ID
        if (salegoods.getSaleid() != null) {
            tupian.setName(salegoods.getSaleid().toString());
        }
        // 对应数据库表ID
        if (salegoods.getOtherid() != null) {
            dahuabixia.setName(salegoods.getOtherid().toString());
        }

        buy = new CBGDahuabiBuyBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, 1, "购 买",
                this);
        gongshiqiBiaoshi = 1;
        // 上架时间的转换
        if (salegoods.getUptime() != null) {
            String remainingTime = TrslationMainJframe.remainingTime(salegoods.getUptime(), 168);
            dahuabishang.setName(remainingTime);
            danjia.setText(remainingTime);
        }

        // 类型
        if (salegoods.getSaletype() != null) {
            buy.setName(salegoods.getSaletype().toString());
        }

        // 收藏默认没收藏
        try {
            shoucang.setIcons(CutButtonImage.cuts("inkImg/button/74.png"));
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        stateOrNo = 1;
        if (salegoods.getSaleskin() != null) {
            tupian.setIcon(CutButtonImage.getCBG(salegoods.getSaletype(), salegoods.getSaleskin(), 39, 39));
        }

        shoucang.setBounds(5, 5, 28, 28);
        tupian.setBounds(40, 5, 39, 39);
        dahuabishang.setBounds(165, 0, 100, 24);
        dahuabixia.setBounds(100, 20, 150, 24);
        price.setBounds(280, 0, 150, 40);
        danjia.setBounds(350, 0, 150, 40);

        // buy.setName(salegoods.getRoleid().toString());
        buy.setBounds(470, 10, 60, 26);
        buy.setBorder(null);
        buy.setOpaque(false);

        this.add(buy);
        this.add(shoucang);
        this.add(tupian);
        this.add(dahuabishang);
        this.add(dahuabixia);
        this.add(danjia);
        this.add(price);
        // 是否被收藏
        shoucang.addMouseListener(new MouseListener() {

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
                // TODO Auto-generated method stub
                if (e.getButton() == MouseEvent.BUTTON1) {
                    try {
                        if (stateOrNo == 1) {
                            shoucang.setIcons(CutButtonImage.cuts("inkImg/button/73.png"));
                            stateOrNo = 0;
                        } else {
                            shoucang.setIcons(CutButtonImage.cuts("inkImg/button/74.png"));
                            stateOrNo = 1;
                        }
                    } catch (Exception e1) {
                        // TODO Auto-generated catch block
                        e1.printStackTrace();
                    }
                    if (tupian.getName().equals(
                            TraslationCommodityJFrame.getTraslationCommodityJFrame().getTraslationCommodityMainJPane()
                                    .getName())) {
                        TraslationCommodityJFrame.getTraslationCommodityJFrame().getTraslationCommodityMainJPane()
                                .getShoucang().setIcons(shoucang.getIcons());
                    }
                    /**
                     * 藏宝阁收藏-取消 1、初始化Collection对象 2、添加角色ID，商品ID
                     * 3、根据标识转为对应的json字符串 4、提交给服务器
                     */
                    // Collection collection = new Collection();
                    // collection.setRoleid(new BigDecimal(price.getName()));
                    // collection.setSaleid(new BigDecimal(tupian.getName()));
                    String sendmes = Agreement.getAgreement().searchCollectionAgreement(tupian.getName());
                    SendMessageUntil.toServer(sendmes);
                }

            }
        });

        /**
         * 添加展示面板
         */
        tupian.addMouseListener(new CBGmoveMouslisten(salegoods.getSaletype(), salegoods.getOtherid()));

    }

    private Collection collection;

    /**
     * 添加数据(收藏)
     * 
     * @param salegoods
     */
    public TraslationWantBuyDahuabiModelJpanel(Collection salegoods) {

        this.setLayout(null);
        this.setPreferredSize(new Dimension(550, 50));
        this.setOpaque(false);
        this.collection = salegoods;
        shoucang = new TrslationBtn("inkImg/button/74.png", 1);
        tupian = new JLabel();
        zhanshidikuang = new JLabel();
        dahuabishang = new JLabel("大话币");
        dahuabixia = new JLabel(UserData.getMS(salegoods.getOtherid()));
        danjia = new JLabel();

        zhanshidikuang.setBorder(null);
        zhanshidikuang.setBounds(40, 5, 39, 39);
        zhanshidikuang.setIcon(CutButtonImage.getImage("inkImg/background/10.png", 39, 39));
        zhanshidikuang.setOpaque(false);
        this.add(zhanshidikuang);

        price = new JLabel();
        if (salegoods.getSaleprice() != null) {
            price.setText(salegoods.getSaleprice() + "");
        }
        dahuabishang.setFont(UIUtils.TEXT_FONT2);
        dahuabishang.setForeground(Color.white);
        dahuabixia.setFont(UIUtils.TEXT_FONT2);
        dahuabixia.setForeground(Color.white);
        dahuabixia.setHorizontalAlignment(SwingConstants.CENTER);
        danjia.setFont(UIUtils.TEXT_FONT2);
        danjia.setForeground(Color.white);
        // danjia.setHorizontalAlignment(JLabel.CENTER);
        price.setFont(UIUtils.TEXT_FONT2);
        price.setForeground(Color.white);
        // price.setHorizontalAlignment(JLabel.CENTER);

        /**
         * 修改名字来添加数据
         */
        // 上架角色ID
        if (salegoods.getRoleid() != null) {
            price.setName(salegoods.getRoleid().toString());
        }
        // BUYROLE 绑定买家ID
        if (salegoods.getBuyrole() != null) {
            danjia.setName(salegoods.getBuyrole().toString());
        }
        // 表ID
        if (salegoods.getSaleid() != null) {
            tupian.setName(salegoods.getSaleid().toString());
        }
        // 对应数据库表ID
        // if (salegoods.getOtherid() != null) {
        // dahuabixia.setName(salegoods.getOtherid().toString());
        // }

        buy = new CBGDahuabiBuyBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, 1, "购 买",
                this);

        gongshiqiBiaoshi = 1;
        // 上架时间的转换
        if (salegoods.getUptime() != null) {
            String remainingTime = TrslationMainJframe.remainingTime(salegoods.getUptime(), 168);
            dahuabishang.setName(remainingTime);
            danjia.setText(remainingTime);
        }

        // 收藏默认没收藏
        try {
            shoucang.setIcons(CutButtonImage.cuts("inkImg/button/73.png"));
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        stateOrNo = 0;
        if (salegoods.getSaleskin() != null) {
            tupian.setIcon(CutButtonImage.getCBG(salegoods.getSaletype(), salegoods.getSaleskin(), 39, 39));
        }

        shoucang.setBounds(5, 5, 28, 28);
        tupian.setBounds(40, 5, 39, 39);
        dahuabishang.setBounds(165, 0, 100, 24);
        dahuabixia.setBounds(100, 20, 150, 24);
        price.setBounds(280, 0, 150, 40);
        danjia.setBounds(350, 0, 150, 40);

        // buy.setName(salegoods.getRoleid().toString());
        buy.setBounds(470, 10, 60, 26);
        buy.setBorder(null);
        buy.setOpaque(false);

        this.add(buy);
        this.add(shoucang);
        this.add(tupian);
        this.add(dahuabishang);
        this.add(dahuabixia);
        this.add(danjia);
        this.add(price);
        // 是否被收藏
        shoucang.addMouseListener(new MouseListener() {

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {

            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON1) {
                    try {
                        if (stateOrNo == 1) {
                            shoucang.setIcons(CutButtonImage.cuts("inkImg/button/73.png"));
                            stateOrNo = 0;
                        } else {
                            shoucang.setIcons(CutButtonImage.cuts("inkImg/button/74.png"));
                            stateOrNo = 1;
                        }
                    } catch (Exception e1) {
                        e1.printStackTrace();
                    }
                    if (tupian.getName().equals(
                            TraslationCommodityJFrame.getTraslationCommodityJFrame().getTraslationCommodityMainJPane()
                                    .getName())) {
                        TraslationCommodityJFrame.getTraslationCommodityJFrame().getTraslationCommodityMainJPane()
                                .getShoucang().setIcons(shoucang.getIcons());
                    }
                    /**
                     * 藏宝阁收藏-取消 1、初始化Collection对象 2、添加角色ID，商品ID
                     * 3、根据标识转为对应的json字符串 4、提交给服务器
                     */
                    // Collection collection = new Collection();
                    // collection.setRoleid(new BigDecimal(price.getName()));
                    // collection.setSaleid(new BigDecimal(tupian.getName()));
                    String sendmes = Agreement.getAgreement().searchCollectionAgreement(tupian.getName());
                    SendMessageUntil.toServer(sendmes);
                }

            }
        });

        /**
         * 添加展示面板
         */
        tupian.addMouseListener(new CBGmoveMouslisten(salegoods.getSaletype(), salegoods.getOtherid()));

    }

    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(245, 245, 245));
        if (icon == null) {
            icon = CutButtonImage.getImage("inkImg/background/12.png", 548, 2);
        }
        g.drawImage(icon.getImage(), 0, 48, 548, 2, this);
    }

    public TrslationBtn getShoucang() {
        return shoucang;
    }

    public void setShoucang(TrslationBtn shoucang) {
        this.shoucang = shoucang;
    }

    public JLabel getZhanshidikuang() {
        return zhanshidikuang;
    }

    public void setZhanshidikuang(JLabel zhanshidikuang) {
        this.zhanshidikuang = zhanshidikuang;
    }

    public JLabel getTupian() {
        return tupian;
    }

    public void setTupian(JLabel tupian) {
        this.tupian = tupian;
    }

    public JLabel getDahuabishang() {
        return dahuabishang;
    }

    public void setDahuabishang(JLabel dahuabishang) {
        this.dahuabishang = dahuabishang;
    }

    public JLabel getDahuabixia() {
        return dahuabixia;
    }

    public void setDahuabixia(JLabel dahuabixia) {
        this.dahuabixia = dahuabixia;
    }

    public JLabel getDanjia() {
        return danjia;
    }

    public void setDanjia(JLabel danjia) {
        this.danjia = danjia;
    }

    public JLabel getPrice() {
        return price;
    }

    public void setPrice(JLabel price) {
        this.price = price;
    }

    public CBGDahuabiBuyBtn getBuy() {
        return buy;
    }

    public void setBuy(CBGDahuabiBuyBtn buy) {
        this.buy = buy;
    }

    public int getGongshiqiBiaoshi() {
        return gongshiqiBiaoshi;
    }

    public void setGongshiqiBiaoshi(int gongshiqiBiaoshi) {
        this.gongshiqiBiaoshi = gongshiqiBiaoshi;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public int getStateOrNo() {
        return stateOrNo;
    }

    public void setStateOrNo(int stateOrNo) {
        this.stateOrNo = stateOrNo;
    }

    public Salegoods getSalegoods() {
        return salegoods;
    }

    public void setSalegoods(Salegoods salegoods) {
        this.salegoods = salegoods;
    }

    public Collection getCollection() {
        return collection;
    }

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

}
