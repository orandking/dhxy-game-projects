package org.come.tianti;

import com.tool.btn.FormsOnOffBtn;
import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;
import org.come.Frame.ZhuFrame;
import org.come.bean.QuackGameBean;
import org.come.entity.Goodstable;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseListener;
import java.math.BigDecimal;

public class LadderLotteryJpanel extends JPanel {

    // 背景图片
    private ImageIcon beijing;
    private JLabel[] prizeLab;
    private LadderLotteryBtn oneLotteryBtn, // 单次抽奖按钮
            tenLotteryBtn; // 十连抽抽奖按钮

    private String[] drawGoods; // 抽奖信息

    private JLabel integralLab;
    private JLabel consumePoints;
    private boolean drawLottery=false; // 开奖标识
    private Boolean lotteryMarker = true;
    private int[] drawLotteryType;
    private static Sprite tcp1 = SpriteFactory.VloadSprite("resource/mouse/flicker.tcp", null);
    private static Sprite tcp = SpriteFactory.VloadSprite("resource/mouse/cjwrk.tcp", null);
    private int time = 0;
    private int time1 = 0;
    private Integer a = null;
    private Integer b = 30;
    public JLabel getIntegralLab() {
        if (integralLab == null) {
            integralLab = new JLabel(RoleData.getRoleData().getLoginResult().getScoretype("天梯积分").toString());
            getIntegralLab().setBounds(360, 170, 260, 17);
            integralLab.setFont(UIUtils.TEXT_FONT6);
            integralLab.setOpaque(false);
            integralLab.setForeground(UIUtils.COLOR_NAME3);
            this.add(integralLab);
        }
        return integralLab;
    }

    public int[] getDrawLotteryType() {
        if (this.drawLotteryType == null) {
            this.drawLotteryType = new int[16];

            for (int i = 0; i < this.drawLotteryType.length; ++i) {
                this.drawLotteryType[i] = 0;
                if (i == 5)
                    this.drawLotteryType[i] = 1;
            }
        }

        return this.drawLotteryType;
    }


    public JLabel getConsumePoints() {
        if (consumePoints == null) {
            consumePoints = new JLabel();
            getConsumePoints().setBounds(360, 198, 260, 17);
            consumePoints.setFont(UIUtils.TEXT_FONT6);
            consumePoints.setOpaque(false);
            consumePoints.setForeground(UIUtils.COLOR_NAME3);
            this.add(consumePoints);
        }
        return consumePoints;
    }

    public LadderLotteryJpanel() {
        this.setPreferredSize(new Dimension(652, 446));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);
        beijing = new ImageIcon("inkImg/background/tt-cj.png");
        getIntegralLab();
        getOneLotteryBtn();
        getPrizeLab();
        getConsumePoints();
        getDrawLotteryType();
        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 606);
        offBtn.setBounds(684 - 37, 10, 25, 25);
        this.add(offBtn);
    }

    // 发送切换面板信息给服务器
    public void getlotteryTypeGoods(int type) {
        String sendMes = Agreement.getFiveMsgAgreement("CC" + type);
        SendMessageUntil.toServer(sendMes);
        drawLottery = false;
    }

    public String[] getDrawGoods() {
        return drawGoods;
    }
    public void setDrawGoods(String[] drawGoods) {
        this.drawGoods = drawGoods;
    }
    public void getMenuImg(QuackGameBean gameBean) {
        {
            if (gameBean.getType() == 7)
                return;
            String menuType = gameBean.getPetmsg();
            String[] split = menuType.split("\\|");
            JLabel consumePoints = getConsumePoints();
            consumePoints.setText(gameBean.getMoney().toString());
            int j = 0;
            for (int i = 0; i < split.length ; i++) {
                if (split[i].startsWith("Y")||split[i].startsWith("N")) continue;
                else {
                    Goodstable good = UserMessUntil.getgoodstable(new BigDecimal(split[i]));
                    if (good != null) {
                        this.getPrizeLab()[j].setIcon(GoodsListFromServerUntil.imgpathAdaptive(good.getSkin(), 49, 49));
                        this.getPrizeLab()[j].setText(good.getGoodsid()+"");
                        MouseListener[] mouseListeners = this.getPrizeLab()[j].getMouseListeners();
                        LadderMouseListener listener = (LadderMouseListener) mouseListeners[0];
                        listener.setGoodsId(split[i]);
                        j++;
                    }
                }

            }
        }
    }

    public LadderLotteryBtn getOneLotteryBtn() {
        if (oneLotteryBtn == null) {
            oneLotteryBtn = new LadderLotteryBtn("inkImg/button/B59.png", 1, "抽奖", 10, this);
            oneLotteryBtn.setBounds(291, 393, 68, 26);
            this.add(oneLotteryBtn);
        }
        return oneLotteryBtn;
    }

    public JLabel[] getPrizeLab() {
        if (prizeLab == null) {
            prizeLab = new JLabel[16];
            for (int i = 0; i < prizeLab.length; i++) {
                prizeLab[i] = new JLabel();
                prizeLab[i].setBounds(i % 6 * 95 + 65, 55, 50, 50);
                if (i >= 6 && i <= 7)
                    prizeLab[i].setBounds(i % 2 * 470 + 65, 148, 50, 50);
                if (i >= 8 && i <= 9)
                    prizeLab[i].setBounds(i % 2 * 470 + 65, 238, 50, 50);
                if (i >= 10)
                    prizeLab[i].setBounds(i % 6 * 95 + 65, 330, 50, 50);

                prizeLab[i].addMouseListener(new LadderMouseListener(null));
                prizeLab[i].setOpaque(false);
                this.add(prizeLab[i]);
            }

        }
        return prizeLab;
    }
    String tempGoodsid="1";
    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        g.drawImage(beijing.getImage(), 0, 0, 652, 446, null);
        this.integralLab.setText(RoleData.getRoleData().getLoginResult().getScoretype("天梯积分").toString());
        // 抽奖信息处理
        if (drawGoods != null) {
            if (time % 16 == 0) {
                int i = time / 16;
                String[] goods = drawGoods[i].split("_");
                Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(goods[0]));
                if (goodstable!=null) {
                    if (Integer.parseInt(goods[2]) == 1) {
                        ZhuFrame.getZhuJpanel().addPrompt2("你获得了数量为" + goods[1] + "的" + goodstable.getGoodsname());
                        tempGoodsid=goods[0];
                    }
                }
                if (i >= drawGoods.length - 1) {
                    drawGoods = null;
                    time=0;
                }
            }
            time++;
        }
        tcp.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp1.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        if(tempGoodsid.equals("1")){
            for (int j = 0; j < prizeLab.length; j++) {
                tcp.draw(g, prizeLab[j].getX() - 22, prizeLab[j].getY() - 22);
            }
        }else if(tempGoodsid.equals("2")){
            if(time1<10) {
                tcp.draw(g, prizeLab[0].getX() - 22, prizeLab[0].getY() - 22);
            }
            if(time1<20 && time1>=10) {
                tcp.draw(g, prizeLab[14].getX() - 22, prizeLab[14].getY() - 22);
            }
            if(time1<30&& time1>=20) {
                tcp.draw(g, prizeLab[2].getX() - 22, prizeLab[2].getY() - 22);
            }
            if(time1<40 && time1>=30) {
                tcp.draw(g, prizeLab[7].getX() - 22, prizeLab[7].getY() - 22);
            }
            if(time1<50 && time1>=40) {
                tcp.draw(g, prizeLab[4].getX() - 22, prizeLab[4].getY() - 22);
            }
            if(time1<60 && time1>=50) {
                tcp.draw(g, prizeLab[5].getX() - 22, prizeLab[5].getY() - 22);
            }
            if(time1<70 && time1>=60) {
                tcp.draw(g, prizeLab[8].getX() - 22, prizeLab[8].getY() - 22);
            }
            if(time1<80 && time1>=70) {
                tcp.draw(g, prizeLab[12].getX() - 22, prizeLab[12].getY() - 22);
            }
            if(time1<90 && time1>=80) {
                tcp.draw(g, prizeLab[1].getX() - 22, prizeLab[1].getY() - 22);
            }
            if(time1<100 && time1>=90) {
                tcp.draw(g, prizeLab[9].getX() - 22, prizeLab[9].getY() - 22);
            }
            if(time1<110 && time1>=100) {
                tcp.draw(g, prizeLab[3].getX() - 22, prizeLab[3].getY() - 22);
            }
            if(time1<120 && time1>=110) {
                tcp.draw(g, prizeLab[11].getX() - 22, prizeLab[11].getY() - 22);
            }
            if(time1<130 && time1>=120) {
                tcp.draw(g, prizeLab[15].getX() - 22, prizeLab[15].getY() - 22);
            }
            if(time1<140 && time1>=130) {
                tcp.draw(g, prizeLab[6].getX() - 22, prizeLab[6].getY() - 22);
            }
            if(time1<150 && time1>=140) {
                tcp.draw(g, prizeLab[10].getX() - 22, prizeLab[10].getY() - 22);
            }
            if(time1<160 && time1>=150) {
                tcp.draw(g, prizeLab[13].getX() - 22, prizeLab[13].getY() - 22);
            }
            if(time1==160){
                time1=0;
            }
            time1++;
        }else{
            for (int j = 0; j < prizeLab.length; j++) {
                if (prizeLab[j].getText().equals(tempGoodsid)) {
                    tcp.draw(g, prizeLab[j].getX() - 22, prizeLab[j].getY() - 22);
                }
            }
        }
    }

    public ImageIcon getBeijing() {
        return beijing;
    }

    public void setBeijing(ImageIcon beijing) {
        this.beijing = beijing;
    }

    public void setPrizeLab(JLabel[] prizeLab) {
        this.prizeLab = prizeLab;
    }

    public void setOneLotteryBtn(LadderLotteryBtn oneLotteryBtn) {
        this.oneLotteryBtn = oneLotteryBtn;
    }

    public LadderLotteryBtn getTenLotteryBtn() {
        return tenLotteryBtn;
    }

    public void setTenLotteryBtn(LadderLotteryBtn tenLotteryBtn) {
        this.tenLotteryBtn = tenLotteryBtn;
    }

    public void setIntegralLab(JLabel integralLab) {
        this.integralLab = integralLab;
    }

    public void setConsumePoints(JLabel consumePoints) {
        this.consumePoints = consumePoints;
    }

    public boolean isDrawLottery() {
        return drawLottery;
    }

    public void setDrawLottery(boolean drawLottery) {
        this.drawLottery = drawLottery;
    }

    public Boolean getLotteryMarker() {
        return lotteryMarker;
    }

    public void setLotteryMarker(Boolean lotteryMarker) {
        this.lotteryMarker = lotteryMarker;
    }

    public void setDrawLotteryType(int[] drawLotteryType) {
        this.drawLotteryType = drawLotteryType;
    }

    public static Sprite getTcp() {
        return tcp;
    }

    public static void setTcp(Sprite tcp) {
        LadderLotteryJpanel.tcp = tcp;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public Integer getA() {
        return a;
    }

    public void setA(Integer a) {
        this.a = a;
    }

    public Integer getB() {
        return b;
    }

    public void setB(Integer b) {
        this.b = b;
    }

    public int getTime1() {
        return time1;
    }

    public void setTime1(int time1) {
        this.time1 = time1;
    }

    public String getTempGoodsid() {
        return tempGoodsid;
    }

    public void setTempGoodsid(String tempGoodsid) {
        this.tempGoodsid = tempGoodsid;
    }
}


