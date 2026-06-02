package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.math.BigDecimal;

import javax.swing.BorderFactory;
import javax.swing.GrayFilter;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import org.come.mouslisten.CancelStallMouslisten;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.Util;

import com.tool.Stall.Commodity;
import com.tool.Stall.Stall;
import com.tool.Stall.StallBean;
import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.StallBuyBtn;
import com.tool.tcpimg.UIUtils;

public class StallBuyJpanel extends JPanel {
    // 记录当前窗体的摊位id
    private int id;
    private Stall stall;
    private JTextField textNumber;// 放置摆摊的物品数量
    private String Boothname;
    private BigDecimal GoodsPrice, GoodsTotalPrice;
    private StallBuyBtn btnBuy;// 购买按钮
    public JLabel[] GoodsListLabel = new JLabel[24];// 用来存放24个物品表格
    public String[] Usetime = new String[24];// 用来存放24个物品的数量
    public JLabel[] PetsListLabel = new JLabel[5];// 用来存放5个宠物表格
    final ImageIcon imageIcon = new ImageIcon("img/123_副本.png");

    public StallBuyJpanel() throws Exception {
        this.setPreferredSize(new Dimension(378, 477));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);
        GoodsPrice = new BigDecimal(0);
        GoodsTotalPrice = new BigDecimal(0);
        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 35);
        offBtn.setBounds(378 - 37, 10, 25, 25);
        this.add(offBtn);
        // 放置出售的物品数量
        textNumber = new JTextField() {
            Image image = imageIcon.getImage();
            Image grayImage = GrayFilter.createDisabledImage(image);
            {
                setOpaque(false);
            } // instance initializer

            @Override
            public void paint(Graphics g) {
                // 背景图片
                g.drawImage(grayImage, 0, 0, this);
                super.paint(g);
            }
        };
        textNumber.setBounds(85, 376, 153, 16);
        textNumber.setText("0");
        textNumber.setForeground(Color.WHITE);
        textNumber.setFont(new Font("微软雅黑", 0, 14));
        textNumber.setBackground(UIUtils.Color_BACK);
        textNumber.setCaretColor(Color.white);
        textNumber.setBorder(BorderFactory.createEmptyBorder());
        textNumber.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void removeUpdate(DocumentEvent e) {
                // TODO Auto-generated method stub
                String s = textNumber.getText();
                try {
                    if (btnBuy.getCommodity() != null) {
                        if (btnBuy.getCommodity().getGood() != null) {
                            BigDecimal number = new BigDecimal(s);
                            GoodsTotalPrice = (GoodsPrice.multiply(number));
                        } else if (btnBuy.getCommodity().getPet() != null) {
                            GoodsTotalPrice = GoodsPrice;
                        }
                    } else {
                        GoodsTotalPrice = new BigDecimal(0);
                        GoodsPrice = GoodsTotalPrice;
                    }
                } catch (NumberFormatException e1) {
                }
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                // TODO Auto-generated method stub
                String s = textNumber.getText();
                try {
                    if (btnBuy.getCommodity() != null) {
                        if (btnBuy.getCommodity().getGood() != null) {
                            BigDecimal number = new BigDecimal(s);
                            GoodsTotalPrice = (GoodsPrice.multiply(number));
                        } else if (btnBuy.getCommodity().getPet() != null) {
                            GoodsTotalPrice = GoodsPrice;
                        }
                    } else {
                        GoodsTotalPrice = new BigDecimal(0);
                        GoodsPrice = GoodsTotalPrice;
                    }
                } catch (NumberFormatException e1) {
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                // TODO Auto-generated method stub
            }
        });
        textNumber.addKeyListener(new KeyListener() {
            // 键盘监听
            @Override
            public void keyTyped(KeyEvent e) {
                // 让该输入框只能输入数字
                int keyChar = e.getKeyChar();
                if (!(keyChar >= KeyEvent.VK_0 && keyChar <= KeyEvent.VK_9)) {
                    e.consume();
                    return;
                }
                if (btnBuy.getCommodity() == null) {
                    e.consume();
                    return;
                }
                if (btnBuy.getCommodity().getPet() != null) {
                    e.consume();
                    return;
                }
                if (btnBuy.getCommodity().getGood() != null) {
                    String key = textNumber.getText();
                    String value = getLimit(key, btnBuy.getCommodity().getGood().getUsetime()); // 该框只能输入这个物品的最大数量
                    if (value.indexOf(e.getKeyChar()) < 0)
                        e.consume();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }

            @Override
            public void keyPressed(KeyEvent e) {
                // TODO Auto-generated method stub
            }
        });
        this.add(textNumber);
        int Flag = 0;
        int count = 1;
        for (int i = 0; i < 24; i++) {
            Flag = i % 6;
            count = i / 6;
            GoodsListLabel[i] = new JLabel();
            GoodsListLabel[i].addMouseListener(new CancelStallMouslisten(i, 0, this));
            GoodsListLabel[i].setBounds(47 + Flag * 51, 58 + 51 * count, 48, 48);
            this.add(GoodsListLabel[i]);
        }
        // 存放宠物头像的五个表格框
        for (int j = 0; j < 5; j++) {
            PetsListLabel[j] = new JLabel();
            PetsListLabel[j].addMouseListener(new CancelStallMouslisten(j, 1, this));
            PetsListLabel[j].setBounds(49 + j * 63, 275, 50, 51);
            this.add(PetsListLabel[j]);
        }
        // 购买
        btnBuy = new StallBuyBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "购买", this);
        btnBuy.setBounds(267, 407, 60, 26);
        this.add(btnBuy);
    }

    ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null)
            icon = new ImageIcon("inkImg/background/S147.png");
        // 道具栏
        g.drawImage(icon.getImage(), 0, 0, 378, 477, this);
        g.setFont(UIUtils.TEXT_MSG);
        g.setColor(Color.CYAN);
        if (Boothname != null) {
            g.drawString(Boothname, 85, 32 + 13);
        }
        g.setColor(Color.white);
        for (int i = 0; i < Usetime.length; i++) {
            int row = i % 6;
            int col = i / 6;
            // 判断如果数量值不为空
            if (Usetime[i] != null) {
                g.drawString(Usetime[i], 47 + row * 51, 58 + 13 + col * 51);
            }
        }
        Util.drawMoney(g, 85, 426 + 13);
        Util.drawPrice(g, GoodsPrice, 85, 351 + 13);
        Util.drawPrice(g, GoodsTotalPrice, 85, 401 + 13);
    }

    public JTextField getTextNumber() {
        return textNumber;
    }

    public void setTextNumber(JTextField textNumber) {
        this.textNumber = textNumber;
    }

    public BigDecimal getGoodsPrice() {
        return GoodsPrice;
    }

    public void setGoodsPrice(BigDecimal goodsPrice) {
        GoodsPrice = goodsPrice;
    }

    public BigDecimal getGoodsTotalPrice() {
        return GoodsTotalPrice;
    }

    public void setGoodsTotalPrice(BigDecimal goodsTotalPrice) {
        GoodsTotalPrice = goodsTotalPrice;
    }

    // 重置价格
    public void reset(Commodity commodity) {
        btnBuy.setCommodity(commodity);
        textNumber.setText("1");
        GoodsPrice = new BigDecimal(commodity.getMoney());
        GoodsTotalPrice = GoodsPrice;
    }

    // 是否关闭
    public void no(StallBean bean) {
        if (id == bean.getId()) {
            for (int i = 0; i < GoodsListLabel.length; i++) {
                GoodsListLabel[i].setIcon(null);
                Usetime[i] = null;
            }
            for (int i = 0; i < PetsListLabel.length; i++) {
                PetsListLabel[i].setIcon(null);
            }
            Boothname = "";
            FormsManagement.HideForm(35);
        }
    }

    // 初始化
    public void initstall(Stall stall) {
        id = stall.getId();
        this.stall = stall;
        Boothname = stall.getStall();
        for (int i = 0; i < stall.getGoodstables().length; i++) {
            Commodity commodity = stall.getGoodstables()[i];
            if (commodity == null) {
                GoodsListLabel[i].setIcon(null);
                Usetime[i] = null;
            } else {
                ImageIcon image = GoodsListFromServerUntil.imgpathAdaptive(commodity.getGood().getSkin(),49,49);
                // 将物品图片放入物品栏中
                GoodsListLabel[i].setIcon(image);
                Usetime[i] = commodity.getGood().getUsetime().toString();
            }
        }
        for (int i = 0; i < stall.getPets().length; i++) {
            Commodity commodity = stall.getPets()[i];
            if (commodity == null) {
                PetsListLabel[i].setIcon(null);
            } else {
                ImageIcon img = new ImageIcon("img/xy2uiimg/101_png.xy2uiimg.pet_def.png");
                img.setImage(img.getImage().getScaledInstance(49, 49, 10));
                // 将物品图片放入物品栏中
                PetsListLabel[i].setIcon(img);
            }
        }

    }

    private String getLimit(String key, int num) {
        // 示例讲解：key = "13" count = 135
        String value = String.valueOf(num); // value = "135";
        int a[] = { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 }, b = num;
        // b = 135,a[] = {0,……};
        int len = key.length(), length = value.length();
        // len = 2,length = 3;
        for (int i = 0; b > 0; i++, b /= 10)
            a[length - 1 - i] = b % 10;
        // a[] = {1,3,5,0,……};
        int in;
        if (key.equals(""))
            in = 0;
        else
            in = Integer.valueOf(key) * 10;
        // in = 130;
        if (len < length - 1) {
            if (len == 0)
                value = string(1, 9); // 限制第一位不能输入0
            else
                value = string(0, 9);
        } else if (len == length - 1) {
            // 进入这里 in = 130 < num = 135
            if (in <= num)
                if (in == 0)
                    value = string(1, a[len]);
                else
                    value = string(0, a[len]); // 所以：value = "012345";
            else
                value = "";
        } else {
            value = "";
        }
        // 返回的字符串为："0123456"
        return value;
    }

    private static String string(int a, int b) {
        String value = "";
        for (int i = a; i <= b; i++)
            value += String.valueOf(i);
        return value;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Stall getStall() {
        return stall;
    }

    public void setStall(Stall stall) {
        this.stall = stall;
    }

}
