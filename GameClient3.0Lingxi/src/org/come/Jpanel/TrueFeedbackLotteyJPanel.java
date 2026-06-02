package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.come.Frame.ZhuFrame;
import org.come.bean.LaborRank;
import org.come.until.CutButtonImage;
import org.come.until.GoodsListFromServerUntil;

import com.tool.btn.TrueFeedbackBtn;
import com.tool.image.ImageMixDeal;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;

/**
 * @author HGC<br>
 * @time 2020年4月28日 上午10:02:27<br>
 * @class 类名:TrueFeedbackLotteyJPanel 五一真情回馈抽奖面板<br>
 */
public class TrueFeedbackLotteyJPanel extends JPanel {

    private TrueFeedbackBtn btnLottey;
    private JLabel[] labGoodsImg;
    private JLabel labRank;
    
    public TrueFeedbackLotteyJPanel() {
        setPreferredSize(new Dimension(430,450));
        setOpaque(false);
        setLayout(null);
        
        getBtnLottey();
        getLabGoodsImg();
        getLabRank();
    }

    /**展示面板*/
    public void showViewData(LaborRank laborRank){
        rank = laborRank.getRank();
        labRank.setText(String.valueOf(rank));
        String string = laborRank.getValue();
        if(string!=null){
            String[] split = string.split("\\|");
            int length = labGoodsImg.length;
            for (int i = 0; i < split.length; i++) {
                if(length>i){
                    labGoodsImg[i].setIcon(GoodsListFromServerUntil.imgpathAdaptive(split[i], 53, 53));
                }
            }
        }
    }
    /**抽奖*/
    public void lotteyGoods(LaborRank laborRank){
        int count = 14-time;
        num = laborRank.getRank()+count;
        value = laborRank.getValue();
    }
    
    private ImageIcon topImg,downImg,lotteyImg;
    
    private int num, time,count,imgX=0,imgY=121,rank;
    private boolean is;
    private String value;
//    private Sprite tcp = SpriteFactory.loadSprite("resource/mouse/flicker.tcp", null);
    private Sprite cjwrk = SpriteFactory.VloadSprite("resource/mouse/cjwrk.tcp", null);
    
    /**闲置抽奖转动*/
//    public void grawInIdleLotteyImg(Graphics g){
//        count++;
//        if(count>100){
//            time++;
//            if(time>=14){
//                time=0;
//            }
//            count=0;
//            if(time<=4){
//                imgX = 20+time*85;
//                imgY = 142;
//            }else if(time <=7){
//                imgX = 360;
//                imgY = 142+(time-4)*78;
//            }else if(time <=11){
//                imgX = 360-(time-7)*85;
//                imgY = 376;
//            }else if(time <=13){
//                imgX = 20;
//                imgY = 376-(time-11)*78;
//            }
//        }
//        g.drawImage(lotteyImg.getImage(), imgX, imgY, null);
//    }
    
    /**抽奖时*/
    public void grawLotteyImg(Graphics g){
        if(num == 0){
//            tcp.update(20);
//            tcp.draw(g, imgX+20, imgY-20);
            if(is){
                if(value!=null){
                    ZhuFrame.getZhuJpanel().addPrompt2(value);
                    value=null;                    
                }
                is = false;
            }
        }else{
            count++;
            if(count>(num>1?100/num:70)){
                num--;
                time++;
                if(time>=14){
                    time=0;
                }
                count=0;
                if(time<=4){
                    imgX = time*84;
                    imgY = 121;
                }else if(time <=7){
                    imgX = 335;
                    imgY = 121+(time-4)*77;
                }else if(time <=11){
                    imgX = 335-(time-7)*84;
                    imgY = 352;
                }else if(time <=13){
                    imgX = 0;
                    imgY = 352-(time-11)*77;
                }
                if(num == 0){
                     is= true; 
                }
            }
        }
        cjwrk.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        cjwrk.draw(g, imgX, imgY);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if(topImg == null){
            topImg = new ImageIcon("inkImg/background/S198.png");
        }   
        g.drawImage(topImg.getImage(), 0, 0, null);
        if(downImg == null){
            downImg = new ImageIcon("inkImg/background/S195.png");
        }   
        g.drawImage(downImg.getImage(), 0, 130, null);
        if(lotteyImg== null){
            lotteyImg = CutButtonImage.getImage("inkImg/background/S116.png", -1, -1);
        }
//        if(num!=null){
////            grawInIdleLotteyImg(g);
//        }else{
//        }
    }
    @Override
    protected void paintChildren(Graphics g) {
        super.paintChildren(g);
        grawLotteyImg(g);
    }

    public TrueFeedbackBtn getBtnLottey() {
        if(btnLottey == null){
            btnLottey = new TrueFeedbackBtn("inkImg/button/50.png", 1, 9, "抽奖", UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, this);
            btnLottey.setBounds(165, 272, 80, 26);
            this.add(btnLottey);
        }
        return btnLottey;
    }

    public void setBtnLottey(TrueFeedbackBtn btnLottey) {
        this.btnLottey = btnLottey;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public JLabel[] getLabGoodsImg() {
        if(labGoodsImg == null){
            labGoodsImg = new JLabel[14];
            for (int i = 0; i < labGoodsImg.length; i++) {
                labGoodsImg[i] = new JLabel();
                if(i<=4){
                    if(i>=3)
                        labGoodsImg[i].setBounds(187+(i-2)*84, 141, 53, 53);
                    else
                        labGoodsImg[i].setBounds(20+i*84, 141, 53, 53);
                }else if(i <=7){
                    labGoodsImg[i].setBounds(355, 141+(i-4)*77, 53, 53);
                }else if(i <=11){
                    if(i>=9)
                        labGoodsImg[i].setBounds(355-(i-7)*84+1, 372, 53, 53);
                    else
                        labGoodsImg[i].setBounds(355-(i-7)*84, 372, 53, 53);
                }else if(i <=13){
                    labGoodsImg[i].setBounds(20, 373-(i-11)*77, 53, 53);
                }
                labGoodsImg[i].setOpaque(false);
                this.add(labGoodsImg[i]);
            }
        }
        return labGoodsImg;
    }

    public void setLabGoodsImg(JLabel[] labGoodsImg) {
        this.labGoodsImg = labGoodsImg;
    }

    public JLabel getLabRank() {
        if(labRank == null){
            labRank = new JLabel("100",SwingConstants.CENTER);
            labRank.setBounds(233, 318, 40, 14);
            labRank.setForeground(Color.red);
            labRank.setFont(UIUtils.TEXT_FONT);
            this.add(labRank);
        }
        return labRank;
    }

    public void setLabRank(JLabel labRank) {
        this.labRank = labRank;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }
    

}
