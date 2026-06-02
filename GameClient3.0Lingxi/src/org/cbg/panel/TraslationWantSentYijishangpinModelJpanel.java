package org.cbg.panel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.cbg.btn.CBGMySaleBtn;
import org.cbg.entity.Salegoods;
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

public class TraslationWantSentYijishangpinModelJpanel extends JPanel {
    // 展示底框 展示图标 大话币上 大话币下 价格 详情
    private JLabel zhanshidikuang, tupian, dahuabishang, dahuabixia, danjia, price,shijian;//shijian设置被拍后的过期时间
    private Salegoods salegoods;
    private CBGMySaleBtn  mySaleBtn2; //mySaleBtn1
    private CBGmoveMouslisten cbGmoveMouslisten;

    /**
     * 将商品信息整合到界面
     * 
     * @param salegoods
     */
    public TraslationWantSentYijishangpinModelJpanel(Salegoods salegoods) {
        this.setLayout(null);
        this.setPreferredSize(new Dimension(550, 50));
        this.setOpaque(false);
        tupian = new JLabel();
        // buy=new JButton();
        zhanshidikuang = new JLabel();
        dahuabishang = new JLabel();
        dahuabixia = new JLabel();
        danjia = new JLabel();
        zhanshidikuang.setBorder(null);
        zhanshidikuang.setBounds(40, 5, 39, 39);
        zhanshidikuang.setIcon(CutButtonImage.getImage("inkImg/background/10.png", -1, -1));
        zhanshidikuang.setOpaque(false);
        this.add(zhanshidikuang);

        price = new JLabel();
        dahuabixia.setFont(UIUtils.TEXT_FONT2);
        dahuabixia.setForeground(Color.white);
        dahuabixia.setHorizontalAlignment(SwingConstants.CENTER);
        dahuabishang.setFont(UIUtils.TEXT_FONT2);
        dahuabishang.setForeground(Color.white);
        dahuabishang.setHorizontalAlignment(SwingConstants.CENTER);
        danjia.setFont(UIUtils.TEXT_FONT2);
        danjia.setForeground(Color.white);
        danjia.setHorizontalAlignment(SwingConstants.CENTER);
        price.setFont(UIUtils.TEXT_FONT2);
        price.setForeground(Color.white);
        price.setHorizontalAlignment(SwingConstants.CENTER);
        cbGmoveMouslisten = new CBGmoveMouslisten(salegoods.getSaletype(), salegoods.getOtherid());
        tupian.addMouseListener(cbGmoveMouslisten);
        tupian.setBounds(40, 5, 39, 39);
        dahuabixia.setBounds(110, 25, 150, 24);
        dahuabishang.setBounds(110, 5, 150, 24);
        price.setBounds(230, 0, 125, 40);
        danjia.setBounds(350, 0, 125, 40);

       // mySaleBtn1 = new CBGMySaleBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, 5, "上架", this);
       // mySaleBtn1.setName("上架");
       // mySaleBtn1.setBounds(455, 15, 43, 17);
        mySaleBtn2 = new CBGMySaleBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, UIUtils.TEXT_FONT, 5, "下架", this);
        mySaleBtn2.setBounds(500, 15, 43, 17);
        mySaleBtn2.setName("下架");
        //this.add(mySaleBtn1);
        this.add(mySaleBtn2);
        this.add(tupian);
        this.add(dahuabixia);
        this.add(dahuabishang);
        this.add(danjia);
        this.add(price);
//设置被拍后的过期时间
        shijian = new JLabel();
        shijian.setFont(UIUtils.TEXT_FONT2);
        shijian.setForeground(Color.white);
        shijian.setBounds(500, 35, 80, 17);
        shijian.setVisible(false);
        this.add(shijian);
        SX(salegoods);
    }

    /** 面板刷新 */
    public void SX(Salegoods salegoods) {
        this.salegoods = salegoods;
        tupian.setIcon(CutButtonImage.getCBG(salegoods.getSaletype(), salegoods.getSaleskin(), 39, 39));
        dahuabishang.setText(salegoods.getSalename());
        cbGmoveMouslisten.qh(salegoods.getSaletype(), salegoods.getOtherid());
        if (salegoods.getSaletype() == 2) {
            dahuabixia.setText(UserData.getMS(salegoods.getOtherid()));
        } else {
            dahuabixia.setText(null);
        }
        //设置被拍后的过期时间
        if(salegoods.getFlag()==3){
            shijian.setVisible(true);
        }else{
            shijian.setVisible(false);
        }

        if (salegoods.getFlag() == 1) {
            danjia.setText("已下架");
        } else if (salegoods.getFlag() == 2) {
            danjia.setText("已上架");
        } else if (salegoods.getFlag() == 3) {
            danjia.setText("被下单");
            //设置被拍后的过期时间
            shijian.setText(TrslationMainJframe.remainingTime(salegoods.getUptime(), 6));
        } else if (salegoods.getFlag() == 4) {
            danjia.setText("已售出");
        } else if (salegoods.getFlag() == 5) {
            danjia.setText("已取出");
        } else {
            danjia.setText(null);
        }
        price.setText(salegoods.getSaleprice() + "");
        //mySaleBtn1.setVisible(salegoods.getFlag() == 1 ? true : false);
        if (salegoods.getFlag() == 2) {
            try {
                mySaleBtn2.setText("下架");
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            mySaleBtn2.setName("下架");
            mySaleBtn2.setVisible(true);
        } else if (salegoods.getFlag() == 1) {
            try {
                mySaleBtn2.setText("取回");
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            mySaleBtn2.setName("取回");
            mySaleBtn2.setVisible(true);
        }  else if (salegoods.getFlag() == 3) {//藏宝阁下单
            try {
                mySaleBtn2.setText("发货");
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            mySaleBtn2.setName("发货");
            mySaleBtn2.setVisible(true);
        } else {
            mySaleBtn2.setVisible(false);
        }
    }

    /** 上架下架取回操作 */
    public void caozuo(String type) {
        Salegoods salegoods = new Salegoods();
        salegoods.setSaleid(this.salegoods.getSaleid());
        if (type.equals("上架")) {
            //mySaleBtn1.setVisible(false);
            try {
                mySaleBtn2.setText("下架");
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            mySaleBtn2.setName("下架");
            salegoods.setFlag(2);
        } else if (type.equals("下架")) {
            try {
                mySaleBtn2.setText("取回");
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            mySaleBtn2.setName("取回");
            //mySaleBtn1.setVisible(true);
            salegoods.setFlag(1);
        } else if (type.equals("取回")) {
            TraslationWantSendCardJpanel traslationWantSendCardJpanel = TrslationMainJframe.getTrslationMainJframe().getTrslationMainJpanel().getTranslationMainCardJpanel().getTraslationWantSentJpanel().getTraslationWantSendCardJpanel();
            traslationWantSendCardJpanel.getTraslationWantSentYijishangpinJpanel().removeJpanel(this);
            salegoods.setFlag(5);
        } else if (type.equals("发货")) {
            //修改订单状态为完成,然后让卖家取货  藏宝阁下单
            salegoods.setFlag(4);
            String sendmes = Agreement.getAgreement().fahuoAgreement(
                    GsonUtil.getGsonUtil().getgson().toJson(salegoods));
            SendMessageUntil.toServer(sendmes);
            danjia.setText("已发货");
            mySaleBtn2.setVisible(false);
            return;
        }
        String sendmes = Agreement.getAgreement().searchOperationGoodAgreement(
                GsonUtil.getGsonUtil().getgson().toJson(salegoods));
        SendMessageUntil.toServer(sendmes);
    }

    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        g.setColor(new Color(245, 245, 245));
        if (icon == null) {
            icon = CutButtonImage.getImage("inkImg/background/12.png", 548, 2);
        }
        g.drawImage(icon.getImage(), 0, 48, 548, 2, this);
    }
}
