package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.*;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.RoleCaoZuoBtn;
import com.tool.tcpimg.UIUtils;
import org.ColoredTextPane;
import org.come.until.SrcollPanelUI;

public class NedanJpanel extends JPanel {

    private JTextArea areaMsg;// 内丹介绍
    ColoredTextPane  areaMsg1 = new ColoredTextPane();
    private JLabel labNedanName,// 内丹名称
            labLevel,// 内丹等级
            labnumber,// 转生次数
            labExp,// 当前经验
            labTotalExp;// 升级经验

    private RoleCaoZuoBtn btnSpitOut,// 吐出内丹
            btnConversion;// 转换经验

    public ColoredTextPane getAreaMsg1() {
        return areaMsg1;
    }

    public void setAreaMsg1(ColoredTextPane areaMsg1) {
        this.areaMsg1 = areaMsg1;
    }

    public NedanJpanel() throws Exception {

        this.setPreferredSize(new Dimension(282, 323));
        this.setLayout(null);
        this.setOpaque(false);

        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 47);
        offBtn.setBounds(282 - 37, 10, 25, 25);
        this.add(offBtn);

        Font font2 = new Font("微软雅黑", 0, 13);
        // 内丹介绍
        areaMsg = new JTextArea();
        areaMsg.setBounds(57, 125, 191, 96);
        areaMsg.setLineWrap(true);
        areaMsg.setForeground(Color.WHITE);
        areaMsg.setFont(font2);
        areaMsg.setEnabled(false);
        areaMsg.setOpaque(false);
//        this.add(areaMsg);
//        areaMsg1.setBounds(57, 125, 191, 96);
        JScrollPane scrollPane = new JScrollPane(areaMsg1);
        scrollPane.getVerticalScrollBar().setUI(new SrcollPanelUI());
        scrollPane.getVerticalScrollBar().setUnitIncrement(30);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setOpaque(false);
        scrollPane.setBounds(57, 125, 194, 98);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        this.add(scrollPane);
        // 内丹名称
        labNedanName = new JLabel();
        labNedanName.setBounds(133, 51, 116, 16);
        labNedanName.setForeground(Color.WHITE);
        labNedanName.setFont(font2);
        this.add(labNedanName);

        // 内丹等级
        labLevel = new JLabel();
        labLevel.setBounds(133, 74, 116, 16);
        labLevel.setForeground(Color.WHITE);
        labLevel.setFont(font2);
        this.add(labLevel);

        // 转生次数
        labnumber = new JLabel();
        labnumber.setBounds(133, 97, 116, 16);
        labnumber.setForeground(Color.WHITE);
        labnumber.setFont(font2);
        this.add(labnumber);

        // 当前经验
        labExp = new JLabel();
        labExp.setBounds(133, 231, 116, 16);
        labExp.setForeground(Color.WHITE);
        labExp.setFont(font2);
        this.add(labExp);

        // 升级经验
        labTotalExp = new JLabel();
        labTotalExp.setBounds(133, 254, 116, 16);
        labTotalExp.setForeground(Color.WHITE);
        labTotalExp.setFont(font2);
        this.add(labTotalExp);

        // 吐出内丹
        btnSpitOut = new RoleCaoZuoBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "吐出内丹", 0);
        btnSpitOut.setBounds(158, 280, 100, 26);
        this.add(btnSpitOut);

        // 转换经验
        btnConversion = new RoleCaoZuoBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16,
                "转换经验", 0);
        btnConversion.setBounds(38, 280, 100, 26);
        this.add(btnConversion);

    }

    ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // 召唤兽技能
        if (icon == null)
            icon = new ImageIcon("inkImg/background/108.png");

        g.drawImage(icon.getImage(), 0, 0, 282, 323, this);

    }

    public JTextArea getAreaMsg() {
        return areaMsg;
    }

    public void setAreaMsg(JTextArea areaMsg) {
        this.areaMsg = areaMsg;
    }

    public JLabel getLabNedanName() {
        return labNedanName;
    }

    public void setLabNedanName(JLabel labNedanName) {
        this.labNedanName = labNedanName;
    }

    public JLabel getLabLevel() {
        return labLevel;
    }

    public void setLabLevel(JLabel labLevel) {
        this.labLevel = labLevel;
    }

    public JLabel getLabnumber() {
        return labnumber;
    }

    public void setLabnumber(JLabel labnumber) {
        this.labnumber = labnumber;
    }

    public JLabel getLabExp() {
        return labExp;
    }

    public void setLabExp(JLabel labExp) {
        this.labExp = labExp;
    }

    public JLabel getLabTotalExp() {
        return labTotalExp;
    }

    public void setLabTotalExp(JLabel labTotalExp) {
        this.labTotalExp = labTotalExp;
    }

    public RoleCaoZuoBtn getBtnSpitOut() {
        return btnSpitOut;
    }

    public void setBtnSpitOut(RoleCaoZuoBtn btnSpitOut) {
        this.btnSpitOut = btnSpitOut;
    }

    public RoleCaoZuoBtn getBtnConversion() {
        return btnConversion;
    }

    public void setBtnConversion(RoleCaoZuoBtn btnConversion) {
        this.btnConversion = btnConversion;
    }

}
