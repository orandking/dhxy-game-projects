package org.come.xingpan;

import com.tool.btn.FormsOnOffBtn;
import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;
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

public class XingBoxJpanel extends JPanel {
    private ImgZoom imgZoom,imgZoom1,imgZoom2;
    FormsOnOffBtn offBtn;

    //来源,0:激活星魂
    int sourceType=-1;
    String text1="",text2="";

    JLabel num;
    //星盘星魂编号
    int ChooseNum=-1;

    //文字坐标
    int text1x=0,text1y=0;
    int text2x=0,text2y=0;
    //激活星魂
    private BtnStarCard yesBtn;

    /**
     * item  物品显示
     * icon 蒙版
     * shuliang 有用星魂数
     */
    public JLabel item,shuliang,shuliang1;
    String name="";
    public XingBoxJpanel() {
        this.setPreferredSize(new Dimension(870, 800));
        this.setBackground(UIUtils.Color_BACK);
        this.setLayout(null);
        offBtn= new FormsOnOffBtn("inkImg/button/1.png", 1, 126);
        offBtn.setBounds(210, 5, 25, 25);
        this.add(offBtn);
        this.imgZoom= CutButtonImage.cuts("img/xy2uiimg/88_png.xy2uiimg.png", 6,6, true);
        imgZoom.setMiddlew(226);
        imgZoom.setMiddleh(160);
        yesBtn = new BtnStarCard("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16, "镶嵌", 30,
                this);
        yesBtn.setBounds(90, 135, 65, 24);
        this.add(yesBtn);
        shuliang=new JLabel();
        shuliang.setVisible(false);
        this.add(shuliang);
        shuliang1=new JLabel();
        shuliang1.setVisible(false);
        this.add(shuliang1);
        item=new JLabel();
        item.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
            }

            @Override
            public void mousePressed(MouseEvent e) {
            }

            @Override
            public void mouseReleased(MouseEvent e) {
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                String[] names = JframeXingCardMain.getJframeSummonEquipMain().getJpanelXingCardMain().getNames();
                name = names[ChooseNum];
                PathPoint point = GameJpanel.getGameJpanel().mousepath();
                mousex=point.getX()-410;
                mousey=point.getY()-225;
                if(imgZoom1==null){
                    imgZoom1= CutButtonImage.cuts("img/xy2uiimg/88_png.xy2uiimg.png", 6,6, true);
                }
                imgZoom1.setMiddlew(35);
                imgZoom1.setMiddleh(20);
                kk1=SpriteFactory.VloadSprite("resource/mouse/flicker.tcp", null);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                name="";
                imgZoom1=null;
                kk1=null;
            }
        });
        this.add(item);

        yesBtn.setVisible(false);
        item.setVisible(false);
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
        if(sourceType==0){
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
    }
    ImageIcon image =null;
    ImageIcon icon=null;
    public void initbtn(int x,int y,int w,int h) {
        if(sourceType==0) {
            if (yesBtn != null) {
                yesBtn.setVisible(true);
            }
            if (item != null) {
                icon = CutButtonImage.getImage("inkImg/button/蒙版.png", 55, 55);
                item.setBounds(70, 17, 75, 70);
                item.setVisible(true);
                image = CutButtonImage.getImage("inkImg/button/xp" + (ChooseNum + 1) + ".png", 107, 100);

            }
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

    public JLabel getItem() {
        return item;
    }

    public void setItem(JLabel item) {
        this.item = item;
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

    public int getSourceType() {
        return sourceType;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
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

    public FormsOnOffBtn getOffBtn() {
        return offBtn;
    }

    public void setOffBtn(FormsOnOffBtn offBtn) {
        this.offBtn = offBtn;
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

    public BtnStarCard getYesBtn() {
        return yesBtn;
    }

    public void setYesBtn(BtnStarCard yesBtn) {
        this.yesBtn = yesBtn;
    }

}
