package org.come.Jpanel;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.RoleCaoZuoBtn;
import com.tool.tcpimg.UIUtils;
import org.come.Frame.BatchUseGoodsJframe;
import org.come.Frame.TestpackJframe;
import org.come.bean.PathPoint;
import org.come.entity.Goodstable;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.ScrenceUntil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class BatchUseGoodsJpanel extends JPanel {
    public int useType=-1;
    int index=0;
    int x=0;
    int y=0;
    public JTextField textNumber;
    public Goodstable goodstable;
    public JLabel name;
    public JLabel num;
    FormsOnOffBtn offBtn;
    private RoleCaoZuoBtn useGoods;
    public BatchUseGoodsJpanel() {
        setPreferredSize(new Dimension(196, 128));
        setOpaque(false);
        setLayout(null);
        offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 912);
        offBtn.setBounds(133, 0, 25, 25);
//        offBtn = new FormsOnOffBtn("inkImg/hongmu/s74.png", 1, 912);
//        offBtn.setBounds(170, 0, 25, 25);
        this.add(offBtn);
        name=new JLabel();
        name.setBounds(40,20, 114, 16);
//        name.setBounds(30,40, 114, 16);
        name.setForeground(Color.black);
        this.add(name);
        JLabel ss=new JLabel();
        ss.setBounds(50,35, 114, 16);
        ss.setText("数量:");
        this.add(ss);
        num=new JLabel();
        num.setBounds(90,35, 114, 16);
//        num.setBounds(150,40, 114, 16);
        num.setForeground(Color.black);
        this.add(num);
        textNumber = new JTextField();
        textNumber.setBounds(30,56, 114, 16);
//        textNumber.setBounds(40,70, 114, 16);
        textNumber.setText("1");
        textNumber.setOpaque(false);
        textNumber.setCaretColor(Color.WHITE);
        textNumber.setForeground(Color.WHITE);
        textNumber.setBorder(BorderFactory.createEmptyBorder());
        textNumber.addKeyListener(new KeyListener() {
            // 键盘监听
            @Override
            public void keyTyped(KeyEvent e) {
                int keyChar = e.getKeyChar();
                if (keyChar < KeyEvent.VK_0 || keyChar > KeyEvent.VK_9) {
                    e.consume();
                    return;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                Goodstable getgood = GoodsListFromServerUntil.Getgood(index);
                if (textNumber.getText() != null && textNumber.getText().length() > 0) {
                    if(getgood.getUsetime()<Long.valueOf(textNumber.getText())) {
                        textNumber.setFont(new Font("宋体",Font.PLAIN,15));
                        textNumber.setText(getgood.getUsetime().toString());
                    } else {
                        textNumber.setForeground(Color.white);
                        if(textNumber.getText().length() > 1) {
                            textNumber.setForeground(Color.YELLOW);
                        }
                        if(textNumber.getText().length() > 2) {
                            textNumber.setForeground(Color.GREEN);
                        }
                        if(textNumber.getText().length() > 3) {
                            textNumber.setForeground(Color.RED);
                        }
                    }
                }
            }
            @Override
            public void keyPressed(KeyEvent e) {
            }
        });
        this.add(textNumber);

        useGoods = new RoleCaoZuoBtn("inkImg/button/B59.png", 1, "使用", 601, UIUtils.COLOR_BTNPUTONG);
        useGoods.setBounds(55, 95, 100, 26);
//        useGoods = new RoleCaoZuoBtn("inkImg/hongmu/1_png.button.btn_xy.png", 1, "批量使用", 601, UIUtils.COLOR_BTNPUTONG1);
//        useGoods.setBounds(55, 95, 100, 26);
        this.add(useGoods);
    }
    private ImageIcon icon;
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null) {
//            icon = new ImageIcon("inkImg/background/diejia.png");
            icon = new ImageIcon("inkImg/background/S105-1.png");
        }
        g.drawImage(icon.getImage(), 0, 0,  this);
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
        goodstable=GoodsListFromServerUntil.Getgood(index);
        name.setText(goodstable.getGoodsname());
        num.setText(goodstable.getUsetime()+"");
        x=TestpackJframe.getTestpackJframe().getJpac().getGoodsListLabel()[index].getX()+TestpackJframe.getTestpackJframe().getX();
        y=TestpackJframe.getTestpackJframe().getJpac().getGoodsListLabel()[index].getY()+TestpackJframe.getTestpackJframe().getY();
        BatchUseGoodsJframe.getBatchUseGoodsJframe().setBounds(x+30, y-100,BatchUseGoodsJframe.getBatchUseGoodsJframe().getWidth(),BatchUseGoodsJframe.getBatchUseGoodsJframe().getHeight());
        textNumber.setText("1");
    }



    public JTextField getTextNumber() {
        return textNumber;
    }

    public void setTextNumber(JTextField textNumber) {
        this.textNumber = textNumber;
    }

    public Goodstable getGoodstable() {
        return goodstable;
    }

    public void setGoodstable(Goodstable goodstable) {
        this.goodstable = goodstable;
    }


    public void setName(JLabel name) {
        this.name = name;
    }

    public JLabel getNum() {
        return num;
    }

    public void setNum(JLabel num) {
        this.num = num;
    }

    public FormsOnOffBtn getOffBtn() {
        return offBtn;
    }

    public void setOffBtn(FormsOnOffBtn offBtn) {
        this.offBtn = offBtn;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public int getUseType() {
        return useType;
    }

    public void setUseType(int useType) {
        this.useType = useType;
    }
}
