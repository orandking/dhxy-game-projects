package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import org.come.Frame.TestpackJframe;
import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.until.CutButtonImage;
import org.come.until.EquipTool;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.Goodtype;
import org.come.until.Util;

import com.tool.btn.GemRefineryBtn;
import com.tool.role.RoleProperty;
import com.tool.tcpimg.RichLabel;
import com.tool.tcpimg.UIUtils;

/**
 * @author HGC<br>
 * @time 2020年4月1日 下午5:00:11<br>
 * @class 类名:GemRefineryMainJpanel 宝石炼化面板主面板<br>
 */
public class GemRefineryMainJpanel extends JPanel {

    private GemRefineryBtn btnCompound, btnDisassembly, btnTrepanning, btnCaozuo, btnLock, btnUnlock, btnLastPage,
            btnNextPage, btnCaozuoCompound, btnCaozuoDisassembly;
    private JLabel[] labsGoods;// 21
    private JLabel labMaterials, labProduct;
    private JTextField textNum;
    private BigDecimal money;// 消耗的金额
    private RichLabel richMsg;
    /** 选中的物品 */
    private Goodstable chooseGoodstable, twoGoodstable;

    /** GemNum宝石数量,GemBackNum开孔数量,lvlNum宝石等级 */
    private int gemNum, gemBackNum, lvlNum;

    /** 0合成 1镶嵌/拆卸 2开孔 */
    private int type = -1;

    public GemRefineryMainJpanel() {
        this.setPreferredSize(new Dimension(562, 520));
        this.setLayout(null);
        this.setOpaque(false);

        getBtnCompound();
        getBtnDisassembly();
        getLabsGoods();
        getTextNum();
        getLabProduct();
        getLabMaterials();
        getRichMsg();
        getBtnTrepanning();
        getBtnNextPage();
        getBtnLastPage();
        getBtnLock();
        getBtnUnlock();
        getBtnCaozuoDisassembly();
        getBtnCaozuoCompound();
    }

    /** 展示面板 */
    public void initView(int num) {
        if (num == -1) {
            if (type == -1) {
                type = 0;
            }
            changeMainView(true);
            return;
        }
        changeMainView(false);
        type = num;
        changeMainView(true);
    }

    /** 切换面板 */
    public void changeMainView(boolean bo) {
        if (bo) {
            page = 0;
            textNum.setText("0");
            chooseGoodstable = null;
            richMsg.setText(null);
            gemBackNum = 0;
            gemNum = 0;
            refreshLeftGoods();
        }
        if (type == 0) {
            changeCompoundView(bo);
        } else if (type == 1) {
            changeForgeView(bo);
        } else if (type == 2) {
            changeTrepanningView(bo);
        }
    }

    /** 刷新左侧翻页按钮 */
    public void refreshLeftGoods() {
        try {
            if (getChooseGoods(21) == null) {
                if (btnNextPage.getBtn() != -1) {
                    btnNextPage.setIcon(CutButtonImage.getImage("inkImg/button/60.png", -1, -1));
                    btnNextPage.setBtn(-1);
                }
            } else {
                if (btnNextPage.getBtn() != 1) {
                    btnNextPage.setBtn(1);
                    btnNextPage.setIcons(CutButtonImage.cuts("inkImg/button/9.png"));
                }
            }
            if (page <= 0) {
                if (btnLastPage.getBtn() != -1) {
                    btnLastPage.setBtn(-1);
                    btnLastPage.setIcon(CutButtonImage.getImage("inkImg/button/61.png", -1, -1));
                }
            } else {
                if (btnLastPage.getBtn() != 1) {
                    btnLastPage.setBtn(1);
                    btnLastPage.setIcons(CutButtonImage.cuts("inkImg/button/10.png"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** 获取选择的物品 */
    public Goodstable getChooseGoods(int numPlace) {
        Goodstable[] goodslist = GoodsListFromServerUntil.getGoodslist();
        int num = 0;
        for (int i = 0; i < goodslist.length; i++) {
            Goodstable goodstable = goodslist[i];
            if (goodstable == null) {
                continue;
            }
            if (type == 0) {
                if (!Goodtype.isGemRefining(goodstable.getType())) {
                    continue;
                }
            } else {
                if (!Goodtype.EquipGem(goodstable.getType())) {
                    continue;
                }
            }
            if (page * 21 > num) {
                num++;
                continue;
            }
            if ((num - page * 21) == numPlace) {
                return goodstable;
            }
            num++;
        }
        return null;
    }

    /** 页码 */
    private int page = 0;

    /** 展示装备 */
    public void drawGoodsImg(Graphics g) {
        Goodstable[] goodslist = GoodsListFromServerUntil.getGoodslist();
        int num = 0;
        for (int i = 0; i < goodslist.length; i++) {
            Goodstable goodstable = goodslist[i];
            if (goodstable == null) {
                continue;
            }
            if (type == 0) {
                if (!Goodtype.isGemRefining(goodstable.getType())) {
                    continue;
                }
            } else {
                if (!Goodtype.EquipGem(goodstable.getType())) {
                    continue;
                }
            }
            if (page * 21 > num) {
                num++;
                continue;
            }
            g.drawImage(GoodsListFromServerUntil.imgpath2(goodstable.getSkin()).getImage(),
                    64 + (num - page * 21) % 3 * 51, 114 + (num - page * 21) / 3 * 51, 43, 43, null);
            if (!EquipTool.isEquip(goodstable.getType())) {
                g.drawString(goodstable.getUsetime().toString(), 64 + (num - page * 21) % 3 * 51,
                        124 + (num - page * 21) / 3 * 51);
            }

            num++;
            if (num >= (page + 1) * 21) {
                break;
            }
        }
        if (chooseGoodstable != null) {
            if (type == 0) {
                g.drawImage(GoodsListFromServerUntil.imgpath2(chooseGoodstable.getSkin()).getImage(), 122 + 230,
                        51 + 110, 43, 43, null);
                g.drawString(chooseGoodstable.getUsetime().toString(), 120 + 230, 61 + 110);
                g.drawImage(
                        GoodsListFromServerUntil.imgpath2((chooseGoodstable.getSkin().substring(0, 4)) + (lvlNum + 1))
                                .getImage(), 122 + 230, 151 + 110, 43, 43, null);
            } else {
                g.drawImage(GoodsListFromServerUntil.imgpath2(chooseGoodstable.getSkin()).getImage(), 122 + 230,
                        51 + 110, 43, 43, null);
            }
            if (twoGoodstable != null) {
                g.drawImage(GoodsListFromServerUntil.imgpath2(twoGoodstable.getSkin()).getImage(), 122 + 230,
                        151 + 110, 43, 43, null);
                g.drawString(twoGoodstable.getUsetime().toString(), 120 + 230, 161 + 110);
            }
        }

    }

    /** 切换为合成面板 */
    public void changeCompoundView(boolean bo) {
        if (bo) {
            rightIcon = CutButtonImage.getImage("inkImg/background/S188.png", -1, -1);
            btnCaozuoCompound.setText("合成");
            btnCaozuoCompound.setBounds(334, 412, 80, 78);
            richMsg.setBounds(10 + 230, 110 + 203, 260, 20);

        }
        textNum.setVisible(bo);
    }

    /** 镶嵌/拆卸 */
    public void changeForgeView(boolean bo) {
        if (bo) {
            rightIcon = CutButtonImage.getImage("inkImg/background/S187.png", -1, -1);
            btnCaozuoCompound.setText("镶嵌");
            btnCaozuoCompound.setBounds(280, 412, 80, 78);
            richMsg.setBounds(25 + 230, 245 + 110, 250, 20);
        }
        btnCaozuoDisassembly.setVisible(bo);
    }

    /** 开孔面板 */
    public void changeTrepanningView(boolean bo) {
        if (bo) {
            rightIcon = CutButtonImage.getImage("inkImg/background/S187.png", -1, -1);
            btnCaozuoCompound.setText("十连开");
            btnCaozuoCompound.setBounds(334, 412, 80, 78);
        }
    }

    /** 画宝石开孔背景 */
    public void drawGemBackImg(Graphics g, int num, int gemNum) {//宝石镶嵌优化
        if (gemBackImg == null) {
            gemBackImg = CutButtonImage.getImage("inkImg/background/gemBackImg.png", -1, -1);
        }
        if (gemImg1 == null) {
            gemImg1 = CutButtonImage.getImage("inkImg/background/gemImg1.png", -1, -1);
        }
        if (gemImg2 == null) {
            gemImg2 = CutButtonImage.getImage("inkImg/background/gemImg2.png", -1, -1);
        }
        if (gemImg3 == null) {
            gemImg3 = CutButtonImage.getImage("inkImg/background/gemImg3.png", -1, -1);
        }
        if (gemImg4 == null) {
            gemImg4 = CutButtonImage.getImage("inkImg/background/gemImg4.png", -1, -1);
        }
        for (int i = 0; i < num; i++) {
            g.drawImage(gemBackImg.getImage(), 230 + 144 - num / 2 * 13 + (i * 13), 326, 10, 16, null);
            if (i < gemNum)
                if(i<5){
                    g.drawImage(gemImg1.getImage(), 230 + 145 - num / 2 * 13 + (i * 13), 327, 8, 14, null);
                }else if(i<10){
                    g.drawImage(gemImg2.getImage(), 230 + 145 - num / 2 * 13 + (i * 13), 327, 8, 14, null);
                }else if(i<15){
                    g.drawImage(gemImg3.getImage(), 230 + 145 - num / 2 * 13 + (i * 13), 327, 8, 14, null);
                }else if(i<20){
                    g.drawImage(gemImg4.getImage(), 230 + 145 - num / 2 * 13 + (i * 13), 327, 8, 14, null);
                }

        }
    }

    /** 获取第二个格子所需的物品 */
    public Goodstable getLvlGem(int lvlGem) {
        Goodstable[] goodslist = GoodsListFromServerUntil.getGoodslist();
        for (int i = 0,length = goodslist.length; i < length; i++) {
            Goodstable goodstable = goodslist[i];
            if (type == 1) {
                int equipmentType = Goodtype.EquipmentType(chooseGoodstable.getType());
                if (equipmentType < 0)
                    return null;
//                if (goodstable != null && (Goodtype.isGemRefiningType(goodstable.getType()) == equipmentType)) {
                if (goodstable != null && (goodstable.getType()==123)) {//宝石镶嵌优化
                    if (Integer.parseInt(goodstable.getValue().substring(3)) == lvlGem&&lvlGem<5) {
                        return goodstable;
                    }
                }
            } else if (type == 2) {
                if (goodstable != null && Goodtype.isGemTapanning(goodstable.getType())) {
                    return goodstable;
                }
            } else {
                return null;
            }
        }
        return null;
    }

    /** 左侧物品选中 */
    public void addChooseGoods(Goodstable goodstable) {
        if (goodstable != null) {
            if (type == 0) {
                lvlNum = Integer.parseInt(goodstable.getValue().substring(3));
                Integer usetime = goodstable.getUsetime();
                if (lvlNum == 5) {
                    ZhuFrame.getZhuJpanel().addPrompt2("已经是最高级宝石了");
                    return;
                }
                int con = (10 - (lvlNum - 1) * 2);
                StringBuffer buffer = new StringBuffer();
                buffer.append("#K合成一个#R");
                buffer.append(lvlNum + 1);
                buffer.append("级#K的宝石需要#R");
                buffer.append(con);
                buffer.append("#K颗的#R");
                buffer.append(lvlNum);
                buffer.append("级#K的宝石");
                richMsg.setText(buffer.toString());
                int num = usetime / con;
                chooseGoodstable = goodstable;
                textNum.setText(String.valueOf(num));
            } else if (type == 1) {
                Integer qht = goodstable.getQht();
                qht = qht == null ? 0 : qht;
                Integer qhv = goodstable.getQhv();
                qhv = qhv == null ? 0 : qhv;
                gemBackNum = qht;
                gemNum = qhv;
                chooseGoodstable = goodstable;
                richMsg.setText(getrichMsgStr(gemNum, gemBackNum));
                money = new BigDecimal((gemNum / 5 + 1) * 1000000);//宝石镶嵌优化
            } else if (type == 2) {
                if (Goodtype.isGemTapanning(goodstable.getType())) {
                    if (chooseGoodstable != null)
                        twoGoodstable = goodstable;
                    return;
                }
                Integer qht = goodstable.getQht();
                qht = qht == null ? 0 : qht;
                Integer qhv = goodstable.getQhv();
                qhv = qhv == null ? 0 : qhv;
                if (qht >= 20) {//宝石镶嵌优化
                    ZhuFrame.getZhuJpanel().addPrompt2("开孔已经抵达上限");
                    return;
                }
                chooseGoodstable = goodstable;
                gemBackNum = qht;
                gemNum = qhv;
                money = new BigDecimal(1000000);
            }
            twoGoodstable = getLvlGem(gemNum / 5 + 1);//宝石镶嵌优化 3改5
        }
    }

    /** 刷新物品 */
    public void refreshChooseGoodstable(Goodstable goodstable, int oneTwo) {
        if (oneTwo == 1) {
            if (goodstable.getUsetime() <= 0) {
                chooseGoodstable = null;
                twoGoodstable = null;
                gemBackNum = 0;
                gemNum = 0;
                richMsg.setText(null);
                textNum.setText("0");
                return;
            }
            chooseGoodstable = goodstable;
            if (type == 0) {
                int num = goodstable.getUsetime() / (10 - (lvlNum - 1) * 2);
                ;
                textNum.setText(String.valueOf(num));
            } else if (type == 1) {
                gemBackNum = chooseGoodstable.getQht() == null ? 0 : chooseGoodstable.getQht();
                gemNum = chooseGoodstable.getQhv() == null ? 0 : chooseGoodstable.getQhv();
                richMsg.setText(getrichMsgStr(gemNum, gemBackNum));
                money = new BigDecimal((gemNum / 5 + 1) * 1000000);//宝石镶嵌优化
            } else if (type == 2) {
                gemBackNum = chooseGoodstable.getQht() == null ? 0 : chooseGoodstable.getQht();
                gemNum = chooseGoodstable.getQhv() == null ? 0 : chooseGoodstable.getQhv();
            }
            twoGoodstable = getLvlGem(gemNum / 5 + 1);//宝石镶嵌优化
        } else if (oneTwo == 2) {
            if (chooseGoodstable != null) {
                if (type == 1) {
//                    if (Goodtype.EquipmentType(chooseGoodstable.getType()) == Goodtype.isGemRefiningType(goodstable.getType())) {
                    if ((goodstable.getType()==123)) {//宝石镶嵌优化
                        if ((gemNum / 5 + 1) == Integer.parseInt(goodstable.getValue().substring(3))) { //宝石镶嵌优化
                            twoGoodstable = goodstable;
                        }
                    }
                } else if (type == 2) {
                    if (Goodtype.isGemTapanning(goodstable.getType())) {
                        if (goodstable.getUsetime() <= 0) {
                            twoGoodstable = null;
                        } else {
                            twoGoodstable = goodstable;
                        }
                    }
                }
            } else {
                twoGoodstable = null;
            }
        }
        refreshLeftGoods();
    }


    /** 展示镶嵌属性 */
    public String getrichMsgStr(int gemNum, int gemBackNum) {
        StringBuffer buffer = new StringBuffer();
        buffer.append("#R基础属性+");
        buffer.append(String.format("%.2f", RoleProperty.getQHGemXS(gemNum)));
        if (gemNum >= 20) {//宝石镶嵌优化
            buffer.append("%,已达到最高等级");
        } else if (gemNum >= gemBackNum) {
            buffer.append("%,开孔后可继续强化");
        } else {
            buffer.append("%,下一阶段属性#B+");
            buffer.append(String.format("%.2f", RoleProperty.getQHGemXS(gemNum + 1)));
            buffer.append("%");
        }
        return buffer.toString();
    }

    private ImageIcon icon;
    private ImageIcon rightIcon;
    private ImageIcon gemBackImg;
    private ImageIcon gemImg1;
    private ImageIcon gemImg2;
    private ImageIcon gemImg3;
    private ImageIcon gemImg4;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null) {
            icon = new ImageIcon("inkImg/background/S186.png");
        }
        g.drawImage(icon.getImage(), 46, 74, this);

        if (rightIcon != null)
            g.drawImage(rightIcon.getImage(), 230, 110, this);
        if (type == 0) {
            if (money != null)
                Util.drawPrice(g, money, 357, 387);
            Util.drawMoney(g, 357, 413);
        } else {
            if (money != null)
                Util.drawPrice(g, money, 357, 398);
            Util.drawMoney(g, 354, 424);
            drawGemBackImg(g, gemBackNum, gemNum);
        }
        drawGoodsImg(g);
    }

    /** 物品监听 */
    class MListener implements MouseListener {

        private int numPlace;

        public MListener(int numPlace) {
            this.numPlace = numPlace;
        }

        @Override
        public void mouseClicked(MouseEvent e) {
        }

        @Override
        public void mousePressed(MouseEvent e) {
            if (numPlace < 0) {
                if (numPlace == -1) {
                    if (chooseGoodstable != null) {
                        chooseGoodstable = null;
                        twoGoodstable = null;
                    }
                }
            } else {
                Goodstable goodstable = getChooseGoods(numPlace);
                if (goodstable != null) {
                    addChooseGoods(goodstable);
                }
            }
        }

        @Override
        public void mouseReleased(MouseEvent e) {
        }

        @Override
        public void mouseEntered(MouseEvent e) {
            if (numPlace < 0) {
                if (numPlace == -1) {
                    if (chooseGoodstable != null) {
                        ZhuFrame.getZhuJpanel().creatgoodtext(chooseGoodstable);
                    }
                } else if (numPlace == -2) {
                    if (twoGoodstable != null) {
                        ZhuFrame.getZhuJpanel().creatgoodtext(twoGoodstable);
                    }
                }
            } else {
                Goodstable goodstable = getChooseGoods(numPlace);
                if (goodstable != null) {
                    ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
                }
            }
        }

        @Override
        public void mouseExited(MouseEvent e) {
            TestpackJframe.getTestpackJframe().getJpac().ClearText();
            ZhuFrame.getZhuJpanel().cleargoodtext();
        }
    }

    public GemRefineryBtn getBtnCompound() {
        if (btnCompound == null) {
            btnCompound = new GemRefineryBtn("inkImg/button/B101.png", 1, 0, this);
            btnCompound.setBounds(55, 49, 96, 26);
            this.add(btnCompound);
        }
        return btnCompound;
    }

    public void setBtnCompound(GemRefineryBtn btnCompound) {
        this.btnCompound = btnCompound;
    }

    public GemRefineryBtn getBtnDisassembly() {
        if (btnDisassembly == null) {
            btnDisassembly = new GemRefineryBtn("inkImg/button/B313.png", 1, 1, this);
            btnDisassembly.setBounds(55 + 98, 49, 96, 26);
            this.add(btnDisassembly);
        }
        return btnDisassembly;
    }

    public void setBtnDisassembly(GemRefineryBtn btnDisassembly) {
        this.btnDisassembly = btnDisassembly;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public GemRefineryBtn getBtnCaozuo() {
        return btnCaozuo;
    }

    public void setBtnCaozuo(GemRefineryBtn btnCaozuo) {
        this.btnCaozuo = btnCaozuo;
    }

    public GemRefineryBtn getBtnLock() {
        if (btnLock == null) {
            btnLock = new GemRefineryBtn("inkImg/button/56.png", 1, 5, this);
            btnLock.setBounds(72, 469, 18, 18);
            this.add(btnLock);
        }
        return btnLock;
    }

    public void setBtnLock(GemRefineryBtn btnLock) {
        this.btnLock = btnLock;
    }

    public GemRefineryBtn getBtnUnlock() {
        if (btnUnlock == null) {
            btnUnlock = new GemRefineryBtn("inkImg/button/57.png", 1, 6, this);
            btnUnlock.setBounds(98, 469, 18, 18);
            this.add(btnUnlock);
        }
        return btnUnlock;
    }

    public void setBtnUnlock(GemRefineryBtn btnUnlock) {
        this.btnUnlock = btnUnlock;
    }

    public GemRefineryBtn getBtnLastPage() {
        if (btnLastPage == null) {
            btnLastPage = new GemRefineryBtn("inkImg/button/10.png", 1, 3, this);
            btnLastPage.setBounds(158, 469, 18, 18);
            this.add(btnLastPage);
        }
        return btnLastPage;
    }

    public void setBtnLastPage(GemRefineryBtn btnLastPage) {
        this.btnLastPage = btnLastPage;
    }

    public GemRefineryBtn getBtnNextPage() {
        if (btnNextPage == null) {
            btnNextPage = new GemRefineryBtn("inkImg/button/9.png", 1, 4, this);
            btnNextPage.setBounds(185, 469, 18, 18);
            this.add(btnNextPage);
        }
        return btnNextPage;
    }

    public void setBtnNextPage(GemRefineryBtn btnNextPage) {
        this.btnNextPage = btnNextPage;
    }

    public JLabel[] getLabsGoods() {
        if (labsGoods == null) {
            labsGoods = new JLabel[21];
            for (int i = 0; i < labsGoods.length; i++) {
                labsGoods[i] = new JLabel();
                labsGoods[i].setBounds(61 + i % 3 * 51, 111 + i / 3 * 51, 50, 50);
                labsGoods[i].addMouseListener(new MListener(i));
                this.add(labsGoods[i]);
            }
        }
        return labsGoods;
    }

    public void setLabsGoods(JLabel[] labsGoods) {
        this.labsGoods = labsGoods;
    }

    public JLabel getLabMaterials() {
        if (labMaterials == null) {
            labMaterials = new JLabel();
            labMaterials.setBounds(122 + 230, 51 + 110, 43, 43);
            labMaterials.addMouseListener(new MListener(-1));
            this.add(labMaterials);
        }
        return labMaterials;
    }

    public void setLabMaterials(JLabel labMaterials) {
        this.labMaterials = labMaterials;
    }

    public JLabel getLabProduct() {
        if (labProduct == null) {
            labProduct = new JLabel();
            labProduct.setBounds(122 + 230, 151 + 110, 43, 43);
            labProduct.addMouseListener(new MListener(-2));
            this.add(labProduct);
        }
        return labProduct;
    }

    public void setLabProduct(JLabel labProduct) {
        this.labProduct = labProduct;
    }

    public JTextField getTextNum() {
        if (textNum == null) {
            // 可输入数量
            textNum = new JTextField("0");
            textNum.setBounds(230 + 127, 237 + 110, 115, 16);
            textNum.setFont(UIUtils.TEXT_FONT1);
            textNum.setOpaque(false);
            textNum.setBorder(BorderFactory.createEmptyBorder());
            textNum.setCaretColor(Color.white);
            textNum.setForeground(Color.white);
            textNum.addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {
                    int charstr = e.getKeyChar();
                    String str = textNum.getText();
                    if (str.length() == 0) {
                        textNum.setText(0 + "");
                        return;
                    }
                    // control the value between 0 and 9
                    if (charstr < KeyEvent.VK_0 || charstr > KeyEvent.VK_9) {
                        e.consume();
                    }
                    if (str.length() == 1) {
                        if (str.equals("0")) {
                            textNum.setText("");
                        }
                    }
                    int num = 0;
                    if (chooseGoodstable != null) {
                        num = chooseGoodstable.getUsetime() / (10 - (lvlNum - 1) * 2);
                    }
                    long parseLong = Long.parseLong(str);
                    if (str.length() > 0) {
                        if (parseLong > num) {
                            textNum.setText(String.valueOf(num));
                        }
                    }
                }

                @Override
                public void keyPressed(KeyEvent e) {
                }

                @Override
                public void keyReleased(KeyEvent e) {
                    String str = textNum.getText();
                    if (str != null && !"".equals(str)) {
                        long parseLong = Long.parseLong(str);
                        int num = 0;
                        if (chooseGoodstable != null) {
                            num = chooseGoodstable.getUsetime() / (10 - (lvlNum - 1) * 2);
                        }
                        if (parseLong == num) {
                            return;
                        }
                        if (str.length() > 0) {
                            if (parseLong > num) {
                                textNum.setText(String.valueOf(num));
                            }
                        }
                    }
                }
            });
            (textNum.getDocument()).addDocumentListener(new DocumentListener() {
                BigDecimal a = new BigDecimal(0);

                @Override
                public void removeUpdate(DocumentEvent e) {
                    String str = textNum.getText();
                    if (str != null && !str.equals("")) {
                        long parseLong = Long.parseLong(str);
                        if (parseLong > 0) {
                            if (chooseGoodstable != null) {
                                int com = chooseGoodstable.getUsetime() / (10 - (lvlNum - 1) * 2);
                                if (parseLong <= com) {
                                    money = new BigDecimal(parseLong * 1000000 * lvlNum);
                                } else {
                                    money = new BigDecimal(com * 1000000 * lvlNum);
                                }
                            }
                        }
                    } else {
                        money = a;
                    }
                }

                @Override
                public void insertUpdate(DocumentEvent e) {
                    String str = textNum.getText();
                    if (str != null && !str.equals("")) {
                        long parseLong = Long.parseLong(str);
                        if (parseLong > 0) {
                            if (chooseGoodstable != null) {
                                int com = chooseGoodstable.getUsetime() / (10 - (lvlNum - 1) * 2);
                                if (parseLong <= com) {
                                    money = new BigDecimal(parseLong * 1000000 * lvlNum);
                                } else {
                                    money = new BigDecimal(com * 1000000 * lvlNum);
                                }
                            }
                        }
                    } else {
                        money = a;
                    }
                }

                @Override
                public void changedUpdate(DocumentEvent e) {
                    String str = textNum.getText();
                    if (str != null && !str.equals("")) {
                        long parseLong = Long.parseLong(str);
                        if (Long.parseLong(str) > 0) {
                            if (chooseGoodstable != null) {
                                int com = chooseGoodstable.getUsetime() / (10 - (lvlNum - 1) * 2);
                                if (parseLong <= com) {
                                    money = new BigDecimal(parseLong * 1000000 * lvlNum);
                                } else {
                                    money = new BigDecimal(com * 1000000 * lvlNum);
                                }
                            }
                        }
                    } else {
                        money = a;
                    }
                }
            });
            this.add(textNum);
        }
        return textNum;
    }

    public void setTextNum(JTextField textNum) {
        this.textNum = textNum;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public ImageIcon getRightIcon() {
        return rightIcon;
    }

    public void setRightIcon(ImageIcon rightIcon) {
        this.rightIcon = rightIcon;
    }

    public BigDecimal getMoney() {
        return money;
    }

    public void setMoney(BigDecimal money) {
        this.money = money;
    }

    public RichLabel getRichMsg() {
        if (richMsg == null) {
            richMsg = new RichLabel("#R基础属性+0%，下一阶段属性#B+3%", UIUtils.TEXT_FONT1);
            richMsg.setBounds(45 + 230, 245 + 110, 230, 20);
            this.add(richMsg);
        }
        return richMsg;
    }

    public void setRichMsg(RichLabel richMsg) {
        this.richMsg = richMsg;
    }

    public ImageIcon getGemBackImg() {
        return gemBackImg;
    }

    public void setGemBackImg(ImageIcon gemBackImg) {
        this.gemBackImg = gemBackImg;
    }

    public GemRefineryBtn getBtnTrepanning() {
        if (btnTrepanning == null) {
            btnTrepanning = new GemRefineryBtn("inkImg/button/B315.png", 1, 2, this);
            btnTrepanning.setBounds(55 + 2 * 98, 49, 96, 26);
            this.add(btnTrepanning);
        }
        return btnTrepanning;
    }

    public void setBtnTrepanning(GemRefineryBtn btnTrepanning) {
        this.btnTrepanning = btnTrepanning;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public ImageIcon getGemImg1() {
        return gemImg1;
    }

    public void setGemImg1(ImageIcon gemImg1) {
        this.gemImg1 = gemImg1;
    }

    public ImageIcon getGemImg2() {
        return gemImg2;
    }

    public void setGemImg2(ImageIcon gemImg2) {
        this.gemImg2 = gemImg2;
    }

    public ImageIcon getGemImg3() {
        return gemImg3;
    }

    public void setGemImg3(ImageIcon gemImg3) {
        this.gemImg3 = gemImg3;
    }

    public ImageIcon getGemImg4() {
        return gemImg4;
    }

    public void setGemImg4(ImageIcon gemImg4) {
        this.gemImg4 = gemImg4;
    }

    public Goodstable getChooseGoodstable() {
        return chooseGoodstable;
    }

    public void setChooseGoodstable(Goodstable chooseGoodstable) {
        this.chooseGoodstable = chooseGoodstable;
    }

    public int getLvlNum() {
        return lvlNum;
    }

    public void setLvlNum(int lvlNum) {
        this.lvlNum = lvlNum;
    }

    public GemRefineryBtn getBtnCaozuoCompound() {
        if (btnCaozuoCompound == null) {
            btnCaozuoCompound = new GemRefineryBtn("inkImg/button/50.png", 1, 7, "合成", UIUtils.COLOR_BTNPUTONG,
                    UIUtils.TEXT_HY16, this);
            btnCaozuoCompound.setBounds(334, 412, 80, 78);
            this.add(btnCaozuoCompound);
        }
        return btnCaozuoCompound;
    }

    public void setBtnCaozuoCompound(GemRefineryBtn btnCaozuoCompound) {
        this.btnCaozuoCompound = btnCaozuoCompound;
    }

    public GemRefineryBtn getBtnCaozuoDisassembly() {
        if (btnCaozuoDisassembly == null) {
            btnCaozuoDisassembly = new GemRefineryBtn("inkImg/button/50.png", 1, 8, "拆卸", UIUtils.COLOR_BTNPUTONG,
                    UIUtils.TEXT_HY16, this);
            btnCaozuoDisassembly.setVisible(false);
            btnCaozuoDisassembly.setBounds(396, 412, 80, 78);
            this.add(btnCaozuoDisassembly);
        }
        return btnCaozuoDisassembly;
    }

    public void setBtnCaozuoDisassembly(GemRefineryBtn btnCaozuoDisassembly) {
        this.btnCaozuoDisassembly = btnCaozuoDisassembly;
    }

    public Goodstable getTwoGoodstable() {
        return twoGoodstable;
    }

    public void setTwoGoodstable(Goodstable twoGoodstable) {
        this.twoGoodstable = twoGoodstable;
    }

    public int getGemNum() {
        return gemNum;
    }

    public void setGemNum(int gemNum) {
        this.gemNum = gemNum;
    }

    public int getGemBackNum() {
        return gemBackNum;
    }

    public void setGemBackNum(int gemBackNum) {
        this.gemBackNum = gemBackNum;
    }

}
