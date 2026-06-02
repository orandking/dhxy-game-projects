package org.come.Jpanel;

import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.come.gltools.HuanPiConfig;
import org.come.mouslisten.LingFaFanYeMouslisten;

import com.tool.tcpimg.UIUtils;

public class LingbaoEquipmentJpanel extends JPanel {
    private JLabel labLingbao,// 放置灵宝
            labMagicOne,// 放置法宝一
            labMagicTwo;// 放置法宝二

    // private LingbaoPagingBtn btnLast1,// 灵宝上一页按钮
    // btnNext1,// 灵宝下一页按钮
    // btnLast2,// 法宝上一页按钮
    // btnNext2;// 法宝下一页按钮
    //
    // private JLabel[] LingbaoListLabel = new JLabel[8];// 用来存放8个灵宝表格
    // private JLabel[] MagicListLabel = new JLabel[8];// 用来存放8个法宝表格
    //
    // private int Flag = 0;
    // private int count = 1;

    public LingbaoEquipmentJpanel() {

        this.setPreferredSize(new Dimension(440, 295));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);

        // 放置灵宝
        labLingbao = new JLabel();
        labLingbao.setBounds(196, 80, 40, 40);
        // labLingbao.setIcon(new ImageIcon("img/测试.jpg"));
        labLingbao.addMouseListener(new LingFaFanYeMouslisten(true, -1));
        this.add(labLingbao);

        // 放置法宝一
        labMagicOne = new JLabel();
        labMagicOne.setBounds(146, 142, 37, 36);
        // labMagicOne.setIcon(new ImageIcon("img/测试.jpg"));
        labMagicOne.addMouseListener(new LingFaFanYeMouslisten(false, -1));

        this.add(labMagicOne);

        // 放置法宝二
        labMagicTwo = new JLabel();
        labMagicTwo.setBounds(251, 142, 37, 36);
        // labMagicTwo.setIcon(new ImageIcon("img/测试.jpg"));
        labMagicTwo.addMouseListener(new LingFaFanYeMouslisten(false, -2));

        this.add(labMagicTwo);

        // // 灵宝上一页按钮
        // btnLast1 = new
        // LingbaoPagingBtn("img/xy2uiimg/29_png.button.btn_8.png", 1, 0, null);
        // btnLast1.setBounds(215, 450, 19, 20);
        // this.add(btnLast1);
        //
        // // 灵宝下一页按钮
        // btnNext1 = new
        // LingbaoPagingBtn("img/xy2uiimg/36_png.button.btn_7.png", 1, 1, null);
        // btnNext1.setBounds(235, 450, 19, 20);
        // this.add(btnNext1);
        //
        // // 法宝上一页按钮
        // btnLast2 = new
        // LingbaoPagingBtn("img/xy2uiimg/29_png.button.btn_8.png", 1, 2, null);
        // btnLast2.setBounds(447, 450, 19, 20);
        // this.add(btnLast2);
        //
        // // 法宝下一页按钮
        // btnNext2 = new
        // LingbaoPagingBtn("img/xy2uiimg/36_png.button.btn_7.png", 1, 3, null);
        // btnNext2.setBounds(467, 450, 19, 20);
        // this.add(btnNext2);
        //
        // // 存放灵宝的表格1~8
        // // 存放法宝的表格1~8
        // for (int i = 0; i < 8; i++) {
        //
        // LingbaoListLabel[i] = new JLabel();
        // MagicListLabel[i] = new JLabel();
        //
        // if ((Flag < 4) && (count == 1)) {
        // LingbaoListLabel[i].setBounds(48 + Flag * 51, 346, 48, 48);
        // LingbaoListLabel[i].addMouseListener(new LingFaFanYeMouslisten(true,
        // i));
        // MagicListLabel[i].setBounds(282 + Flag * 51, 346, 48, 48);
        // MagicListLabel[i].addMouseListener(new LingFaFanYeMouslisten(false,
        // i));
        // Flag++;// 用来标记行
        // this.add(LingbaoListLabel[i]);
        // this.add(MagicListLabel[i]);
        //
        // }
        // if ((Flag < 4) && (count == 2)) {
        // LingbaoListLabel[i].setBounds(48 + Flag * 51, 397, 48, 48);
        // LingbaoListLabel[i].addMouseListener(new LingFaFanYeMouslisten(true,
        // i));
        // MagicListLabel[i].setBounds(282 + Flag * 51, 397, 48, 48);
        // MagicListLabel[i].addMouseListener(new LingFaFanYeMouslisten(false,
        // i));
        // Flag++;// 用来标记行
        // this.add(LingbaoListLabel[i]);
        // this.add(MagicListLabel[i]);
        // } else if (Flag == 4) {
        // Flag = 0;
        // count++;
        // }
        // }

    }

    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null)
            icon = new ImageIcon("inkImg/background/79.png");
        if(HuanPiConfig.pifuType==1){
            g.drawImage(icon.getImage(), 0, 0, 440, 295, this);
        }else{
            g.drawImage(icon.getImage(), 0, 0, 440, 295, this);
        }
        // RoleLingFa.getRoleLingFa().drawL(g, 48, 346);
        // RoleLingFa.getRoleLingFa().drawF(g, 282, 346);
    }

    public JLabel getLabLingbao() {
        return labLingbao;
    }

    public void setLabLingbao(JLabel labLingbao) {
        this.labLingbao = labLingbao;
    }

    public JLabel getLabMagicOne() {
        return labMagicOne;
    }

    public void setLabMagicOne(JLabel labMagicOne) {
        this.labMagicOne = labMagicOne;
    }

    public JLabel getLabMagicTwo() {
        return labMagicTwo;
    }

    public void setLabMagicTwo(JLabel labMagicTwo) {
        this.labMagicTwo = labMagicTwo;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }
}
