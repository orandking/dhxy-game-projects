package org.cbg.panel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.cbg.btn.TrslationBtn;
import org.cbg.entity.Roleorder;
import org.cbg.mouslisten.CBGmoveMouslisten;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;

import com.tool.tcpimg.UIUtils;

/**
 * 我的藏宝阁 我的订单Model面板
 * 
 * @author Administrator
 * 
 */
public class TraslationMyMainMyorderModelJpanel extends JPanel {
    // 订单号 展示底框 展示图标 大话币下 价格 单价
    private JLabel dingdanhao, zhanshidikuang, tupian, dahuabixia, danjia, price;

    // 购买button
    private TrslationBtn buy;

    // 是否被收藏标识(0表示被收藏，1表示没有被收藏)
    private int stateOrNo = 1;

    public TraslationMyMainMyorderModelJpanel() {
        this.setLayout(null);
        this.setPreferredSize(new Dimension(550, 50));
        this.setOpaque(false);
        dingdanhao = new JLabel("12312568411");
        tupian = new JLabel();
        zhanshidikuang = new JLabel();
        dahuabixia = new JLabel("四千八百万");
        danjia = new JLabel("48.6万两/元");

        zhanshidikuang.setBorder(null);
        zhanshidikuang.setBounds(70, 5, 39, 39);
        zhanshidikuang.setIcon(CutButtonImage.getImage("inkImg/background/10.png", 39, 39));
        zhanshidikuang.setOpaque(false);
        this.add(zhanshidikuang);

        price = new JLabel("￥100.0");
        buy = new TrslationBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "购买");
        dahuabixia.setFont(UIUtils.TEXT_FONT2);
        dahuabixia.setForeground(Color.white);
        danjia.setFont(UIUtils.TEXT_FONT2);
        danjia.setForeground(Color.white);
        price.setFont(UIUtils.TEXT_FONT2);
        price.setForeground(Color.white);

        dingdanhao.setBounds(2, 15, 70, 20);
        dingdanhao.setForeground(Color.white);
        dingdanhao.setFont(UIUtils.TEXT_FONT);
        tupian.setBounds(70, 5, 39, 39);
        dahuabixia.setBounds(155, 15, 100, 24);
        price.setBounds(280, 0, 125, 40);
        danjia.setBounds(380, 0, 125, 40);

        buy.setBounds(470, 10, 58, 30);
        buy.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub
                /**
                 * 打开购买详情界面
                 */
                FormsManagement.showForm(79);
            }
        });

        this.add(buy);
        this.add(dingdanhao);
        this.add(tupian);
        this.add(dahuabixia);
        this.add(danjia);
        this.add(price);
    }

    public TraslationMyMainMyorderModelJpanel(Roleorder roleorder) {
        this.setLayout(null);
        this.setPreferredSize(new Dimension(550, 50));
        this.setOpaque(false);
        dingdanhao = new JLabel(roleorder.getOrderid().toString());
        dingdanhao.setHorizontalAlignment(SwingConstants.CENTER);
        tupian = new JLabel();
        zhanshidikuang = new JLabel();
        dahuabixia = new JLabel(roleorder.getSalename());
        danjia = new JLabel(roleorder.getSaleprice().toString());

        zhanshidikuang.setBorder(null);
        zhanshidikuang.setBounds(70, 5, 39, 39);
        zhanshidikuang.setIcon(CutButtonImage.getImage("inkImg/background/10.png", -1, -1));
        zhanshidikuang.setOpaque(false);
        this.add(zhanshidikuang);

        price = new JLabel();
        buy = new TrslationBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "购买");
        // 状态（1未付钱 2超时 3已付钱 4已取货）
        switch (roleorder.getStatus()) {
        case 1:
            price.setText("未付钱");
            buy.setText("付 款");
            break;
        case 2:
            price.setText("超时");
            buy.setVisible(false);
            break;
        case 3:
            price.setText("已付钱");
            buy.setVisible(false);
            break;
        case 4:
            price.setText("已取货");
            buy.setVisible(false);
            break;
        default:
            break;
        }
        dahuabixia.setFont(UIUtils.TEXT_FONT2);
        dahuabixia.setForeground(Color.white);
        danjia.setFont(UIUtils.TEXT_FONT2);
        danjia.setForeground(Color.white);
        price.setFont(UIUtils.TEXT_FONT2);
        price.setForeground(Color.white);

        /**
         * 获取图片
         */
        tupian.setIcon(CutButtonImage.getCBG(roleorder.getSaletype(), roleorder.getSaleskin(), 39, 39));
        dingdanhao.setBounds(2, 15, 70, 20);
        dingdanhao.setForeground(Color.white);
        dingdanhao.setFont(UIUtils.TEXT_FONT);
        tupian.setBounds(70, 5, 39, 39);
        dahuabixia.setBounds(155, 5, 100, 24);
        price.setBounds(280, 0, 125, 40);
        danjia.setBounds(380, 0, 125, 40);

        buy.setBounds(470, 10, 58, 30);
        buy.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub
                /**
                 * 打开购买详情界面
                 */
                FormsManagement.showForm(79);
            }
        });

        this.add(buy);
        this.add(dingdanhao);
        this.add(tupian);
        this.add(dahuabixia);
        this.add(danjia);
        this.add(price);

        /**
         * 添加展示面板
         */
        tupian.addMouseListener(new CBGmoveMouslisten(roleorder.getSaletype(), roleorder.getOtherid()));
    }

    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null) {
            icon = CutButtonImage.getImage("inkImg/background/12.png", 548, 2);
        }
        g.drawImage(icon.getImage(), 0, 48, 548, 2, this);
    }
}
