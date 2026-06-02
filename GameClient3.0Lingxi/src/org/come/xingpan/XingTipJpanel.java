package org.come.xingpan;

import com.tool.btn.FormsOnOffBtn;
import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.GameJpanel;
import org.come.bean.ImgZoom;
import org.come.bean.LoginResult;
import org.come.bean.PathPoint;
import org.come.entity.Goodstable;
import org.come.until.CutButtonImage;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;
import org.come.until.Util;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;

public class XingTipJpanel extends JPanel {
    private ImgZoom imgZoom,imgZoom1,imgZoom2;
    String text1="",text2="";
    int sourceType=-1;//提示信息来源
    JLabel num;
    int ChooseNum=-1;

    //文字坐标
    int text1x=0,text1y=0;
    int text2x=0,text2y=0;

    public JLabel shuliang,shuliang1;
    String name="";
    public XingTipJpanel() {
        this.setPreferredSize(new Dimension(50, 50));
        this.setBackground(UIUtils.Color_BACK);
        this.setLayout(null);
        this.imgZoom= CutButtonImage.cuts("img/xy2uiimg/88_png.xy2uiimg.png", 6,6, true);
        imgZoom.setMiddlew(226);
        imgZoom.setMiddleh(160);
        shuliang=new JLabel();
        shuliang.setVisible(false);
        this.add(shuliang);
        shuliang1=new JLabel();
        shuliang1.setVisible(false);
        this.add(shuliang1);

    }
    int mousex=0,mousey=0;
    long money=0;
    private Sprite kk1=null;
    public ImageIcon kuanggoods = CutButtonImage.getImage("inkImg/background/8.png", 51, 51);
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imgZoom != null) {
            imgZoom.draw(g);
        }
            if(text1!=""){
                g.setFont(new Font("楷体", Font.PLAIN, 16));
                g.setColor(Color.white);
                g.drawString(text1,text1x,text1y);
            }
            if(text2!=""){
                g.setFont(new Font("楷体", Font.PLAIN, 16));
                g.setColor(Color.white);
                g.drawString(text2,text2x,text2y);
            }
            if(money>0){
                Util.drawPrice(g, new BigDecimal(money+""), text1x+80, text1y);
            }
            LoginResult login = RoleData.getRoleData().getLoginResult();
            Util.drawPrice(g, login.getGold(), text2x+80, text2y);
            if(ChooseNum!= -1&&kuanggoods!=null) {
                g.drawImage(kuanggoods.getImage(),93, 25, 55, 55,null);
            }
            if(image!=null){
                g.drawImage(image.getImage(),70, 2, 107, 100,null);
            }
            if(ChooseNum!= -1&&kk1!=null) {
                kk1.updateToTime(ImageMixDeal.userimg.getTime(), 0);
                kk1.draw(g, text1x+60, text1y-75);
            }
            if(icon!=null){
                g.drawImage(icon.getImage(),93, 25, 55, 55,null);
            }
            if(imgZoom1!=null){
                Graphics g3 = (Graphics2D) g.create();
                g3.translate(mousex,mousey);
                imgZoom1.draw(g3);
            }
            if(name!=""){
                g.setFont(new Font("宋体", Font.PLAIN, 15));
                g.setColor(Color.yellow);
                g.drawString(name,mousex+5,mousey+20);
            }
    }
    ImageIcon image =null;
    ImageIcon icon=null;
    public void initbtn(int x,int y,int w,int h) {
            if (shuliang != null) {
                Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(51000 + ChooseNum));
                int goodNum = GoodsListFromServerUntil.getGoodNum(goodstable.getGoodsid());
                shuliang.setBounds(95, 0, 75, 70);
                shuliang.setFont(new Font("宋体", Font.BOLD, 13));
                if (goodNum > 0) {
                    shuliang.setForeground(Color.white);
                    icon = null;
                } else {
                    shuliang.setForeground(Color.red);
                }
                shuliang.setText(goodNum + "");
                shuliang.setVisible(true);
                shuliang1.setBounds(102, 0, 75, 70);
                shuliang1.setFont(new Font("宋体", Font.BOLD, 13));
                shuliang1.setForeground(Color.white);
                shuliang1.setText("/1");
                shuliang1.setVisible(true);
            }
            if (ChooseNum < 6) {
                money = 100000000 * 1;
            } else if (ChooseNum < 12) {
                money = 100000000 * 2;
            } else if (ChooseNum < 18) {
                money = 100000000 * 3;
            } else if (ChooseNum < 24) {
                money = 100000000 * 4;
            } else if (ChooseNum < 30) {
                money = 100000000 * 5;
            } else if (ChooseNum < 36) {
                money = 100000000 * 6;
            }
    }
    public ImgZoom getImgZoom1() {
        return imgZoom1;
    }

    public void setImgZoom1(ImgZoom imgZoom1) {
        this.imgZoom1 = imgZoom1;
    }

    public ImgZoom getImgZoom2() {
        return imgZoom2;
    }

    public void setImgZoom2(ImgZoom imgZoom2) {
        this.imgZoom2 = imgZoom2;
    }


    public JLabel getShuliang() {
        return shuliang;
    }

    public void setShuliang(JLabel shuliang) {
        this.shuliang = shuliang;
    }

    public JLabel getShuliang1() {
        return shuliang1;
    }

    public void setShuliang1(JLabel shuliang1) {
        this.shuliang1 = shuliang1;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    public int getMousex() {
        return mousex;
    }

    public void setMousex(int mousex) {
        this.mousex = mousex;
    }

    public int getMousey() {
        return mousey;
    }

    public void setMousey(int mousey) {
        this.mousey = mousey;
    }

    public Sprite getKk1() {
        return kk1;
    }

    public void setKk1(Sprite kk1) {
        this.kk1 = kk1;
    }

    public ImageIcon getKuanggoods() {
        return kuanggoods;
    }

    public void setKuanggoods(ImageIcon kuanggoods) {
        this.kuanggoods = kuanggoods;
    }

    public ImageIcon getImage() {
        return image;
    }

    public void setImage(ImageIcon image) {
        this.image = image;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }


    public long getMoney() {
        return money;
    }

    public void setMoney(long money) {
        this.money = money;
    }
    public int getText1x() {
        return text1x;
    }

    public void setText1x(int text1x) {
        this.text1x = text1x;
    }

    public int getText1y() {
        return text1y;
    }

    public void setText1y(int text1y) {
        this.text1y = text1y;
    }

    public int getText2x() {
        return text2x;
    }

    public void setText2x(int text2x) {
        this.text2x = text2x;
    }

    public int getText2y() {
        return text2y;
    }

    public void setText2y(int text2y) {
        this.text2y = text2y;
    }


    public String getText1() {
        return text1;
    }

    public void setText1(String text1) {
        this.text1 = text1;
    }

    public String getText2() {
        return text2;
    }

    public void setText2(String text2) {
        this.text2 = text2;
    }

    public ImgZoom getImgZoom() {
        return imgZoom;
    }

    public void setImgZoom(ImgZoom imgZoom) {
        this.imgZoom = imgZoom;
    }

    public JLabel getNum() {
        return num;
    }

    public void setNum(JLabel num) {
        this.num = num;
    }

    public int getChooseNum() {
        return ChooseNum;
    }

    public void setChooseNum(int chooseNum) {
        ChooseNum = chooseNum;
    }


}
