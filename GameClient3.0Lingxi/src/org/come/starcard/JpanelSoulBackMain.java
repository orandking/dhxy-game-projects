package org.come.starcard;

import java.awt.Dimension;
import java.awt.Graphics;
import java.math.BigDecimal;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.come.entity.Goodstable;
import org.come.until.GoodsListFromServerUntil;

import com.tool.btn.FormsOnOffBtn;
import com.tool.tcpimg.UIUtils;

/**
 * 魂归主面板
 * <p>
 * Title : JpanelSoulBackMain
 * </p>
 * 
 * @author : HGC
 * @date : 2019年8月7日 下午2:11:17
 * @version : 1.0.0
 */
public class JpanelSoulBackMain extends JPanel {

    /**
     * cardLab卡牌24个格子<br>
     */
    private JLabel[] cardLab;

    /**
     * yesBtn确认按钮30<br>
     * noBtn取消按钮31<br>
     */
    private BtnStarCard yesBtn, noBtn;

    private ArrayList<BigDecimal> starCardList;

    public JpanelSoulBackMain() {
        setPreferredSize(new Dimension(377, 311));
        setLayout(null);
        setOpaque(false);

        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 96);
        offBtn.setBounds(377 - 37, 10, 25, 25);
        this.add(offBtn);

        getCardLab();
        getNoBtn();
        getYesBtn();
        getStarCardList();
    }

    /** 修改待魂归的星卡 */
    public void addListNum(Goodstable goodstable) {
        BigDecimal rgid = goodstable.getRgid();
        if (starCardList.contains(rgid)) {
            starCardList.remove(rgid);
        } else {
            starCardList.add(rgid);
        }
    }

    private ImageIcon iconBack;

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        if (iconBack == null) {
            iconBack = new ImageIcon("inkImg/background/S114.png");
        }
        g.drawImage(iconBack.getImage(), 0, 0, 377, 311, this);
        GoodsListFromServerUntil.drawStarCardImg(g, 47, 57, starCardList);
    }

    public ImageIcon getIconBack() {
        return iconBack;
    }

    public void setIconBack(ImageIcon iconBack) {
        this.iconBack = iconBack;
    }

    public JLabel[] getCardLab() {
        if (cardLab == null) {
            cardLab = new JLabel[24];
            for (int i = 0; i < cardLab.length; i++) {
                cardLab[i] = new JLabel();
                cardLab[i].setBounds(47 + i % 6 * 51, 57 + i / 6 * 51, 50, 50);
                cardLab[i].setOpaque(false);
                cardLab[i].addMouseListener(new MouseListenerSoulBack(i, this));
                this.add(cardLab[i]);
            }
        }
        return cardLab;
    }

    public void setCardLab(JLabel[] cardLab) {
        this.cardLab = cardLab;
    }

    public BtnStarCard getYesBtn() {
        if (yesBtn == null) {
            yesBtn = new BtnStarCard("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "确 认", 30,
                    this);
            yesBtn.setBounds(70, 270, 65, 24);
            this.add(yesBtn);
        }
        return yesBtn;
    }

    public void setYesBtn(BtnStarCard yesBtn) {
        this.yesBtn = yesBtn;
    }

    public BtnStarCard getNoBtn() {
        if (noBtn == null) {
            noBtn = new BtnStarCard("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "取 消", 31,
                    this);
            noBtn.setBounds(220, 270, 65, 24);
            this.add(noBtn);
        }
        return noBtn;
    }

    public void setNoBtn(BtnStarCard noBtn) {
        this.noBtn = noBtn;
    }

    public ArrayList<BigDecimal> getStarCardList() {
        if (starCardList == null) {
            starCardList = new ArrayList<>();
        }
        return starCardList;
    }

    public void setStarCardList(ArrayList<BigDecimal> starCardList) {
        this.starCardList = starCardList;
    }

}
