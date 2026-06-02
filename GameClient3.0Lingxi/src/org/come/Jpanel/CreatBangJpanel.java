package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import org.come.Frame.CreatBangJframe;

import com.tool.btn.CreatBangBtn;
import com.tool.btn.FormsOnOffBtn;
import com.tool.tcpimg.UIUtils;

/**
 * @author 郑天宇
 * @date : 2017年12月05日 下午05:00:00
 */
public class CreatBangJpanel extends JPanel {
    private JTextArea setword1;
    private JTextField setword2;
    private CreatBangJframe creatBangjframe;
    private JLabel // 放置金额
    labtrade;
    private CreatBangBtn btnbang;// 创建帮派按钮
    private Color fontcolor;// 列表中对象的名字颜色

    public CreatBangJpanel(CreatBangJframe creatBangjframe) throws Exception {
        this.creatBangjframe = creatBangjframe;
        this.setPreferredSize(new Dimension(351, 316));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);
        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 25);
        offBtn.setBounds(326, 0, 25, 25);
        this.add(offBtn);

        // 输入框1
        setword1 = new JTextArea();
        setword1.setLineWrap(true);
        setword1.setBounds(53, 78, 270, 88);
        setword1.setForeground(Color.white);
        setword1.setCaretColor(Color.white);
        setword1.setBackground(new Color(0, 0, 0, 0));
        setword1.setBorder(BorderFactory.createEmptyBorder());// password.setBorder(BorderFactory.createLineBorder(new
                                                              // color(x,y,z)));
        setword1.setFont(UIUtils.TEXT_TIP);
        this.add(setword1);

        // 输入框2
        setword2 = new JTextField();
        setword2.setBounds(130, 31, 200, 16);
        setword2.setForeground(Color.white);
        setword2.setCaretColor(Color.white);
        setword2.setBackground(new Color(0, 0, 0, 0));
        setword2.setBorder(BorderFactory.createEmptyBorder());// password.setBorder(BorderFactory.createLineBorder(new
                                                              // color(x,y,z)));
        setword2.setFont(UIUtils.TEXT_TIP);
        this.add(setword2);

        btnbang = new CreatBangBtn("inkImg/button/B60.png", 1, "创建帮派", this);
        btnbang.setBounds(140, 180, 92, 26);
        this.add(btnbang);
    }

    ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null)
            icon = new ImageIcon("inkImg/background/S60.png");
        g.drawImage(icon.getImage(), 0, 0, 351, 316, this);

    }

    public CreatBangJframe getcreatBangjframe() {
        return creatBangjframe;
    }

    public void creatBangjframe(CreatBangJframe creatBangjframe) {
        this.creatBangjframe = creatBangjframe;
    }

    public JLabel getLabtrade() {
        return labtrade;
    }

    public void setLabtrade(JLabel labtrade) {
        this.labtrade = labtrade;
    }

    public Color getFontcolor() {
        return fontcolor;
    }

    public void setFontcolor(Color fontcolor) {
        this.fontcolor = fontcolor;
    }

    public JTextArea getSetword1() {
        return setword1;
    }

    public void setSetword1(JTextArea setword1) {
        this.setword1 = setword1;
    }

    public JTextField getSetword2() {
        return setword2;
    }

    public void setSetword2(JTextField setword2) {
        this.setword2 = setword2;
    }

}
