package org.come.Jpanel;

import java.awt.*;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import com.tool.ModerateTask.TaskData;
import com.tool.btn.CommonBtn;
import com.tool.tcpimg.UIUtils;
import com.tool.time.Limit;
import com.tool.time.TimeLimit;
import com.tool.time.TimerUtil;
import org.come.bean.QuackGameBean;
import org.come.entity.Goodstable;
import org.come.tianti.LadderMouseListener;
import org.come.until.CutButtonImage;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;

/**
 * 月卡面板
 * 
 * @author zeng
 * 
 */
public class MonthlyCardJpanel extends JPanel {

    /** 剩余天数 */
    private JLabel dayNum;
    //月卡奖励
    private JLabel[] goods;
    private JLabel[] number;
    /**
     * 购买月卡按钮getMonthBtn<br>
     * 购买周卡按钮getMonthBtn<br>
     * 领取奖励按钮getMonthBtn<br>
     */
    private CommonBtn getMonthBtn, getWeekBtn, receiveAwardBtn;

    public MonthlyCardJpanel() {
        // TODO Auto-generated constructor stub
        this.setPreferredSize(new Dimension(600, 390));
        this.setLayout(null);
        this.setOpaque(false);

        getDayNum();
        getGetMonthBtn();
        getGetWeekBtn();
         getReceiveAwardBtn();
        //月卡奖励
        getGoods();
    }

    //月卡奖励
    public JLabel[] getGoods() {
        if (goods == null) {
            TaskData taskData = UserMessUntil.getTaskData(1);
            List<String> ids=new ArrayList<>();
            if(taskData!=null&&taskData.getTaskAward()!=null) {
                //物品=0&306-307-80483$1$100&81020-81021-727-990-991-992-210-211-171$1$100
                String[] split = taskData.getTaskAward().split("=");
                if(split!=null&&split[0].equals("物品")&&split.length==2){
                    String[] goods = split[1].split("&");
                    for (int i = 1; i < goods.length; i++) {
                        String[] canGetGoods = goods[i].split("\\$");
                        if(canGetGoods.length==3){
                            ids.add(canGetGoods[0]+"="+canGetGoods[1]);
                        }
                    }
                }
                goods = new JLabel[ids.size()];
                number=new JLabel[ids.size()];
                for (int i = 0; i < goods.length; i++) {
                    imageIconList.add(CutButtonImage.getImage("inkImg/background/8.png", 51, 51));
                    number[i]=new JLabel();
                    number[i].setForeground(Color.red);
                    number[i].setFont(new Font("楷体", Font.PLAIN, 16));
                    number[i].setText(ids.get(i).split("=")[1]);
                    goods[i] = new JLabel();
                    goods[i].addMouseListener(new LadderMouseListener(ids.get(i).split("=")[0]));
                    Goodstable good = UserMessUntil.getgoodstable(new BigDecimal(ids.get(i).split("=")[0]));
                    if (good != null) {
                        goods[i].setIcon(GoodsListFromServerUntil.imgpathAdaptive(good.getSkin(), 49, 49));
                        goods[i].setText(good.getGoodsid() + "");
                    }
                    if(i<6) {
                        if(i==4){
                            goods[i].setBounds(i % 6 * 71 + 92+xx, 257+yy, 40, 40);
                        }else{
                            goods[i].setBounds(i % 6 * 71 + 94+xx, 257+yy, 40, 40);
                        }
                        number[i].setBounds(i % 6 * 70 + 100+xx, 250+yy, 20, 20);
                    }else{
                        if(i==10){
                            goods[i].setBounds(i % 6 * 71 + 92+xx, 318+yy, 40, 40);
                        }else{
                            goods[i].setBounds(i % 6 * 71 + 94+xx, 318+yy, 40, 40);
                        }
                        number[i].setBounds(i % 6 * 70 + 100+xx, 295+yy, 50, 50);
                    }
                    this.add(number[i]);
                    this.add(goods[i]);
                }
            }
        }
        return goods;
    }
    int xx=120,yy=60;
    //月卡奖励
    public List<ImageIcon> imageIconList=new ArrayList<>();
    private ImageIcon iconBack;
    //总金额背景和积分背景框 313611232
    private ImageIcon icon1;
    private ImageIcon icon2;

    @Override
    public void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponents(g);
        if (iconBack == null) {
            iconBack = new ImageIcon("inkImg/cbg/ykmb.png");
        }
        g.drawImage(iconBack.getImage(), 163, 50, 600, 395, this);
//        if (icon1 == null) {
//            icon1 = CutButtonImage.getImage("inkImg/background/S7.png", -1, -1);
//        }
//        g.drawImage(icon1.getImage(), 270, 365, 85, 19, this);
//        if (icon2 == null) {
//            icon2 = CutButtonImage.getImage("inkImg/background/S7.png", -1, -1);
//        }
//        g.drawImage(icon2.getImage(), 270, 385, 85, 19, this);
        for (int i = 0; i < goods.length; i++) {
            if(i<6) {
                g.drawImage(imageIconList.get(i).getImage(),i % 6 * 70 + 92+xx, 250+yy,55, 55,null);
            }else{
                g.drawImage(imageIconList.get(i).getImage(),i % 6 * 70 + 92+xx, 310+yy,55, 55,null);
            }
        }
    }

    /**
     * 展示剩余时间
     */
    public void changeTime() {
        Limit limit = TimeLimit.getLimits().getLimit("VIP");
        if (limit != null) {
            int residueDay = TimerUtil.residueDay(limit.getTime());
            if (residueDay >= 0) {
                dayNum.setText(residueDay + "");
                return;
            }
        }
        dayNum.setText("--");
    }

    public JLabel getDayNum() {
        if (dayNum == null) {
            dayNum = new JLabel("30", SwingConstants.CENTER);
            dayNum.setFont(UIUtils.TEXT_FONT3);
            dayNum.setForeground(Color.white);
            dayNum.setBounds(523 + 44+xx-22, 347 + 29+yy-15, 50, 16);
            dayNum.setOpaque(false);
            this.add(dayNum);
        }
        return dayNum;
    }

    public void setDayNum(JLabel dayNum) {
        this.dayNum = dayNum;
    }

    public ImageIcon getIconBack() {
        return iconBack;
    }

    public void setIconBack(ImageIcon iconBack) {
        this.iconBack = iconBack;
    }

    public CommonBtn getGetMonthBtn() {
        if (getMonthBtn == null) {
            getMonthBtn = new CommonBtn("inkImg/button/32.png", 1, "购买", 21, this);
            getMonthBtn.setBounds(566+xx, 299+yy, 60, 26);
//            this.add(getMonthBtn);
        }
        return getMonthBtn;
    }

    public void setGetMonthBtn(CommonBtn getMonthBtn) {
        this.getMonthBtn = getMonthBtn;
    }

    public CommonBtn getGetWeekBtn() {
        if (getWeekBtn == null) {
            getWeekBtn = new CommonBtn("inkImg/button/32.png", 1, "购买", 22, this);
            getWeekBtn.setBounds(566+xx, 199+yy, 60, 26);
            this.add(getWeekBtn);
        }
        return getWeekBtn;
    }

    public void setGetWeekBtn(CommonBtn getWeekBtn) {
        this.getWeekBtn = getWeekBtn;
    }

    public CommonBtn getReceiveAwardBtn() {
        if (receiveAwardBtn == null) {
            receiveAwardBtn = new CommonBtn("inkImg/button/18.png", 1, "领取奖励", 20, this);
            receiveAwardBtn.setBounds(535+xx, 299+yy, 100, 26);
            this.add(receiveAwardBtn);
        }
        return receiveAwardBtn;
    }

    public void setReceiveAwardBtn(CommonBtn receiveAwardBtn) {
        this.receiveAwardBtn = receiveAwardBtn;
    }

}
