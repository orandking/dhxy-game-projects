package org.come.Jpanel;

import com.tool.tcpimg.UIUtils;
import org.come.bean.XXGDBean;
import org.come.entity.Goodstable;
import org.come.mouslisten.VipGoodsMouselistener;
import org.come.until.CutButtonImage;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;

import javax.swing.*;
import java.awt.*;

public class ImpactGradeGoodsJpanel1 extends JPanel {
    private JLabel goodsImgs;
    private JLabel GoodsListkuang;
    private JLabel goodsNums;
    private VipGoodsMouselistener mouselistener;
    public ImpactGradeGoodsJpanel1() {
        setPreferredSize(new Dimension(62, 85));
        setOpaque(false);
        setLayout(null);
        getGoodsNums();
        getGoodsImgs();
    }


    public void showGoods(XXGDBean bean) {
        goodsImgsClear();
        Goodstable goodstable = UserMessUntil.getgoodstable(bean.getId());
        goodsNums.setVisible(true);
        goodsNums.setText(bean.getSum() + "");
        goodsImgs.setIcon(GoodsListFromServerUntil.imgpathAdaptive(goodstable.getSkin(), 40, 40));
        mouselistener.setGoodstable(goodstable);
    }

    public void goodsImgsClear() {
        goodsNums.setText("");
        goodsNums.setVisible(false);
        goodsImgs.setIcon(null);
    }

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
    }

    public JLabel getGoodsImgs() {
        if (goodsImgs == null) {
            goodsImgs = new JLabel();
            mouselistener= new VipGoodsMouselistener();
            goodsImgs.setBounds(5, 36, 50, 50);
            goodsImgs.addMouseListener(mouselistener);
            this.add(goodsImgs);
            GoodsListkuang = new JLabel();
            GoodsListkuang.setIcon(CutButtonImage.getImage("inkImg/new/gift-item-border.png", 55, 55));
            GoodsListkuang.setBounds(0, 30, 55, 55);
            this.add(GoodsListkuang);
        }
        return goodsImgs;
    }

    public void setGoodsImgs(JLabel goodsImgs) {
        this.goodsImgs = goodsImgs;
    }

    public JLabel getGoodsNums() {
        if (goodsNums == null) {
            goodsNums = new JLabel();
            goodsNums.setBounds(35, 33, 16, 16);
            goodsNums.setIcon(CutButtonImage.getImage("inkImg/background/S24.png", -1, -1));
            goodsNums.setVerticalTextPosition(SwingConstants.CENTER);
            goodsNums.setHorizontalTextPosition(SwingConstants.CENTER);
            goodsNums.setForeground(Color.GREEN);
            goodsNums.setFont(UIUtils.TEXT_FONT10);
            this.add(goodsNums);
        }
        return goodsNums;
    }

    public void setGoodsNums(JLabel goodsNums) {
        this.goodsNums = goodsNums;
    }

    public VipGoodsMouselistener getMouselistener() {
        return mouselistener;
    }

    public void setMouselistener(VipGoodsMouselistener mouselistener) {
        this.mouselistener = mouselistener;
    }


}
