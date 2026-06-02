package org.cbg.panel;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import org.cbg.btn.CBGSellBtn;
import org.cbg.btn.TrslationBtn;
import org.cbg.entity.Salegoods;
import org.cbg.until.TraslationTableRuleUntil;
import org.come.entity.RoleSummoning;
import org.come.until.CutButtonImage;

import com.tool.Document.NumberDocument;
import com.tool.tcpimg.UIUtils;

/**
 * 我要卖 寄售商品面板
 * 
 * @author Administrator
 * 
 */
public class TraslationWantSendJishoushangpinJpanel extends JPanel {
    /** 物品 ， 灵宝， 召唤兽,图片 */
    private JLabel tupian;
    private TrslationBtn wupin, lingbao, zhaohuanshou;
    /** 寄售价格，价格确认，指定ID购买 */
    private JTextField sale, confirm, assignID;
    /** 多选框 上架7天 ,指定ID购买 */
    private JLabel time, buyId;
    /** 确认寄售按钮 */
    private CBGSellBtn sendOk;
    private JScrollPane jScrollPane;
    private JTextArea area;
    private TraslationWantSendJishoushangpinFenleiJpanel traslationWantSendJishoushangpinFenleiJpanel;
    private Salegoods salegoods;

    public TraslationWantSendJishoushangpinJpanel() {
        // TODO Auto-generated constructor stub
        this.setBackground(null);
        this.setOpaque(false);
        this.setLayout(null);
        traslationWantSendJishoushangpinFenleiJpanel = new TraslationWantSendJishoushangpinFenleiJpanel();
        this.add(traslationWantSendJishoushangpinFenleiJpanel);

        wupin = new TrslationBtn("inkImg/button/B157.png", 1);
        wupin.setBounds(10, 10, 30, 63);
        this.add(wupin);

        lingbao = new TrslationBtn("inkImg/button/B156.png", 1);
        lingbao.setBounds(10, 75, 30, 63);
        this.add(lingbao);

        zhaohuanshou = new TrslationBtn("inkImg/button/B160.png", 1);
        zhaohuanshou.setBounds(10, 140, 30, 63);
        this.add(zhaohuanshou);

        tupian = new JLabel();
        tupian.setBackground(null);
        tupian.setBounds(437, 13, 54, 53);
        tupian.setOpaque(false);
        tupian.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub
                thGood(null);
            }
        });
        this.add(tupian);

        /** 输入框 */
        wupin.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    wupin.setIcons(CutButtonImage.cuts("inkImg/button/B157.png"));
                    lingbao.setIcons(CutButtonImage.cuts("inkImg/button/B156.png"));
                    zhaohuanshou.setIcons(CutButtonImage.cuts("inkImg/button/B160.png"));
                } catch (Exception e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
                traslationWantSendJishoushangpinFenleiJpanel.change(0);
            }
        });
        lingbao.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    wupin.setIcons(CutButtonImage.cuts("inkImg/button/B158.png"));
                    lingbao.setIcons(CutButtonImage.cuts("inkImg/button/B155.png"));
                    zhaohuanshou.setIcons(CutButtonImage.cuts("inkImg/button/B160.png"));
                } catch (Exception e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
                traslationWantSendJishoushangpinFenleiJpanel.change(1);

            }
        });
        zhaohuanshou.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    wupin.setIcons(CutButtonImage.cuts("inkImg/button/B158.png"));
                    lingbao.setIcons(CutButtonImage.cuts("inkImg/button/B156.png"));
                    zhaohuanshou.setIcons(CutButtonImage.cuts("inkImg/button/B159.png"));
                } catch (Exception e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
                traslationWantSendJishoushangpinFenleiJpanel.change(2);
            }
        });
        /** 多选框设计sale , confirm ,assignID */
        sale = new JTextField();
        sale.setBounds(456, 75, 70, 18);
        sale.setOpaque(false);
        sale.setBorder(null);
        sale.setForeground(Color.white);
        sale.setCaretColor(Color.white);
        sale.setFont(UIUtils.TEXT_FONT1);
        sale.setDocument(new NumberDocument(sale, 7));
        this.add(sale);

        confirm = new JTextField();
        confirm.setBounds(456, 137, 70, 18);
        confirm.setOpaque(false);
        confirm.setBorder(null);
        confirm.setForeground(Color.white);
        confirm.setCaretColor(Color.white);
        confirm.setFont(UIUtils.TEXT_FONT1);
        confirm.setDocument(new NumberDocument(confirm, 7));
        this.add(confirm);

        assignID = new JTextField();
        assignID.setBounds(474, 204, 90, 18);
        assignID.setOpaque(false);
        assignID.setBorder(null);
        assignID.setForeground(Color.white);
        assignID.setCaretColor(Color.white);
        assignID.setFont(UIUtils.TEXT_FONT1);
        assignID.setDocument(new NumberDocument(assignID, 7));
        this.add(assignID);

        /** 多选框 time，buyId */
        time = new JLabel();
        time.setBounds(361, 180, 13, 13);
        time.setBorder(null);
        time.setOpaque(false);
        time.setIcon(CutButtonImage.getImage("inkImg/button/13.png", -1, -1));
        this.add(time);

        buyId = new JLabel();
        buyId.setBounds(361, 204, 13, 13);
        buyId.setBorder(null);
        buyId.setOpaque(false);
        buyId.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub
                if (buyId.getIcon() == null) {
                    buyId.setIcon(CutButtonImage.getImage("inkImg/button/13.png", -1, -1));
                } else {
                    buyId.setIcon(null);
                }
            }
        });
        this.add(buyId);

        sendOk = new CBGSellBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "确定销售", this);
        sendOk.setBounds(417, 240, 100, 26);
        this.add(sendOk);

        jScrollPane = new JScrollPane();
        area = new JTextArea();
        area.append("1、上架需要缴纳寄售价格的2%的仙玉;\n");
        area.append("2、寄售价格在100仙玉-100000000仙玉之间。");
        area.setBounds(0, 0, 588, 120);
        area.setForeground(Color.white);
        area.setFont(UIUtils.TEXT_FONT_17);
        area.setOpaque(false);
        TraslationTableRuleUntil.TableModel(jScrollPane, area);
        jScrollPane.getVerticalScrollBar().setUnitIncrement(30);
        jScrollPane.setBounds(2, 296, 590, 82);
        this.add(jScrollPane);
    }

    /***/
    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        if (icon == null) {
            icon = new ImageIcon("inkImg/background/170.png");
        }
        g.drawImage(icon.getImage(), 0, 0, 590, 380, this);
    }

    /** 替换上架商品 */
    public void thGood(Salegoods salegoods) {
        this.salegoods = salegoods;
        if (salegoods == null) {
            tupian.setIcon(null);
        } else {// 2大话币，3道具，5装备，6灵宝，4召唤兽
            tupian.setIcon(CutButtonImage.getCBG(salegoods.getSaletype(), salegoods.getSaleskin(), 49, 49));
        }
        sale.setText("");
        confirm.setText("");
        assignID.setText("");
    }

    public Salegoods getSalegoods() {
        return salegoods;
    }

    public void setSalegoods(Salegoods salegoods) {
        this.salegoods = salegoods;
    }

    public BigDecimal getJG() {
        BigDecimal j1 = ((NumberDocument) sale.getDocument()).getNum();
        BigDecimal j2 = ((NumberDocument) confirm.getDocument()).getNum();
        if (j1.compareTo(j2) == 0) {
            return j1;
        }
        return null;
    }

    public BigDecimal getZD() {
        if (buyId.getIcon() != null) {
            BigDecimal j1 = ((NumberDocument) assignID.getDocument()).getNum();
            return j1;
        }
        return new BigDecimal(0);
    }

    public void qkPet(RoleSummoning pet) {
        traslationWantSendJishoushangpinFenleiJpanel.getTraslationWantSendJishoushangpinFenleiZhaohuanshouJpanel()
                .chang(pet, false);
    }
}
