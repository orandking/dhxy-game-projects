package org.come.qiandao;

import com.tool.btn.FormsOnOffBtn;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;
import org.apache.commons.lang.StringUtils;
import org.come.Frame.TestSetupJframe;
import org.come.Jpanel.TestSetupJpanel;
import org.come.bean.LoginResult;
import org.come.entity.Goodstable;
import org.come.until.CutButtonImage;
import org.come.until.WebTimeUntil;
import org.dh.GodsForGodMouslisten;

import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;
import java.util.Map.Entry;
import java.util.stream.Stream;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class QianDaoJpanel extends JPanel {
    private JLabel leijiQiandao;
    private JLabel jieshao;
    private JLabel choujiangtianshu0,choujiangtianshu1,choujiangtianshu2,choujiangtianshu3,choujiangtianshu4;
    //日历列表
    private QianDaoBtn[] qiandaoday;
    private QianDaoJpanel qianDaoJpanel;
    //签到,补签
    private QianDaoBtn qiandao,buqian;
    public String chooseqiandao,daychoose;
    private JLabel[] imgs = new JLabel[30];
    private QianDaoBtn[] duihuan=null;

    Font f = new Font("宋体", 0, 16);
    public QianDaoJpanel() {
        this.setPreferredSize(new Dimension(666, 471));
        this.setLayout(null);
        this.setOpaque(false);
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkimg/button/1.png", 1, 125);
        offBtn.setBounds(660, 5, 25, 25);
        this.add(offBtn);

        qiandao = new QianDaoBtn("inkimg/button/50.png", 1, 1,"签到",this);
        qiandao.setBounds(560, 360, 80, 26);
        qiandao.setColors(UIUtils.COLOR_BTNPUTONG);
        qiandao.setFont(UIUtils.TEXT_HY88);
        add(qiandao);
        buqian = new QianDaoBtn("inkimg/button/50.png", 1, 2,"补签",this);
        buqian.setColors(UIUtils.COLOR_BTNPUTONG);
        buqian.setFont(UIUtils.TEXT_HY88);
        buqian.setBounds(560, 400, 80, 26);
        add(buqian);

        leijiQiandao = new JLabel("<html><body><p align=\"center\">已累计签到<br/><b color=\"red\">" + day1 + "</b><br/>&nbsp天！</p></body></html>" );
        leijiQiandao.setBounds(560, 280, 200, 70);
        leijiQiandao.setFont(f);
        leijiQiandao.setForeground(Color.black);
        this.add(leijiQiandao);
    }
    ImageIcon icon=new ImageIcon("inkimg/background/ss533.png");
    private int goodPosition=-1;
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(icon.getImage(), 0, 0,  this);
        if(goodPosition!=-1){
            int shop_x = goodPosition % 7;
            int shop_y = goodPosition / 7;
            g.setColor(new Color(239, 238, 12));
            //x47,96,y62,313
            //x2 上横向长度
            int w=77,h=37;
            int x1=65,x2=x1+w,y1=62,y2=y1+h;
            g.fillRect(x1 + shop_x * 78, y1 + shop_y * 42, 78, 38);
//            g.drawLine(x1 + shop_x * 51, y1 + shop_y * 51, x2 + shop_x * 51, y1 + shop_y * 51);// 上横线/
//            g.drawLine(x1 + shop_x * 51, y1 + shop_y * 51, x1 + shop_x * 51, y2 + shop_y * 51);// 左竖线
//            g.drawLine(x2 + shop_x * 51, y1 + shop_y * 51, x2 + shop_x * 51, y2 + shop_y * 51);// 右竖线
//            g.drawLine(x1 + shop_x * 51, y2 + shop_y * 51, x2 + shop_x * 51, y2 + shop_y * 51);// 下横线
        }
    }

    //初始化签到奖励
    public void initChoujiang(Map<Integer, List<Goodstable>>  choujianBean, String choujaing) {
        int temp=0;
        Set<Integer> integers = choujianBean.keySet();
        if(duihuan==null){
            duihuan=new QianDaoBtn[5];
            for (Integer key:integers){
                List<Goodstable> initgoods = choujianBean.get(key);
                for(int i = 0; i < initgoods.size(); ++i) {
                    Goodstable  goodstable = initgoods.get(i);
                    Double i1 = (double)i / 2d;
                    this.imgs[i] = new JLabel();
                    this.imgs[i].setBounds((i%2 * 41+67)+(temp*100), 38*i1.intValue()+307, 35, 35);
                    ImageIcon  image = CutButtonImage.getImage("img/item/" + goodstable.getSkin() + ".png", 35, 35);
                    this.imgs[i].setIcon(image);
                    this.imgs[i].addMouseListener(new GodsForGodMouslisten(goodstable));
                    this.add(this.imgs[i]);
                }
                duihuan[temp] = new QianDaoBtn("inkimg/button/B12.png", 1, "", 3, key-31);
                if(!duihuaninit(key,choujaing)){
                    try {
                        duihuan[temp].setIcon(CutButtonImage.getImage("inkImg/button/B29.png", -1, -1));
                        duihuan[temp].setBtn(-1);
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                }
                duihuan[temp].setColors(UIUtils.COLOR_BTNPUTONG);
                duihuan[temp].setFont(UIUtils.TEXT_HY88);
                duihuan[temp].setBounds(temp*100+73, 390, 70, 100);
                add(duihuan[temp]);
                temp++;
            }
        }else{
            for (Integer key:integers){
                try {
                    if(!duihuaninit(key,choujaing)){
                        duihuan[temp].setIcon(CutButtonImage.getImage("inkImg/button/B29.png", -1, -1));
                        duihuan[temp].setBtn(-1);
                    }else{
                        duihuan[temp].setIcons(CutButtonImage.cuts("inkImg/button/B12.png"));
                        duihuan[temp].setBtn(1);
                    }
                } catch (Exception e) {
                    System.out.println(e);
                }
                temp++;
            }
        }
    }

    public boolean duihuaninit(Integer dengji, String duijiang) {
        if (duijiang == null) {
            return true;
        } else {
            String[] days = duijiang.split("\\|");
            for(int i = 0; i < days.length; ++i) {
                if (Integer.valueOf(days[i]) == dengji - 31) {
                    return false;
                }
            }

            return true;
        }
    }
    int day1 = 0;//累计签到天数
    public void initQiandao(String darri) {
        String[] days = null;
        if (StringUtils.isNotEmpty(darri)) {
            days = darri.split("\\|");
            day1 = days.length;
        } else {
            day1 = 0;
        }
        leijiQiandao.setText("<html><body><p align=\"center\">已累计签到<br/><b color=\"red\">" + day1 + "</b><br/>&nbsp天！</p></body></html>");
        int nowday = getNowDay();//当天
        if(qiandaoday==null) {
            qiandaoday = new QianDaoBtn[getDayOfMonth()];//当前月有多少天
            for (int i = 0; i < qiandaoday.length; ++i) {
                if (!sureqiandaoOrno(days, i + 1) && nowday >= i + 1) {
                    qiandaoday[i] = new QianDaoBtn("inkimg/button/ss555.png", 1, String.valueOf(i + 1));
                } else if (nowday == i + 1) {
                    qiandaoday[i] = new QianDaoBtn("inkimg/button/ss556.png", -1, String.valueOf(i + 1));
                } else if (!sureqiandaoOrno(days, i + 1)) {
                    qiandaoday[i] = new QianDaoBtn("inkimg/button/ss554.png", -1, String.valueOf(i + 1));
                } else if (nowday == i - 1) {
                    qiandaoday[i] = new QianDaoBtn("inkimg/button/ss555.png", -1, String.valueOf(i + 1));
                } else {
                    qiandaoday[i] = new QianDaoBtn("inkimg/button/ss557.png", -1, String.valueOf(i + 1));
                }
                Double i1 = (double) i / 7d;
                //5行
                qiandaoday[i].setBounds(i % 7 * 78 + 67, 42 * i1.intValue() + 62, 75, 36);
                qiandaoday[i].setFont(f);
                qiandaoday[i].setForeground(Color.yellow);
                qiandaoday[i].addMouseListener(new QianDaoMouslisten(String.valueOf(i + 1), this));
                this.add(qiandaoday[i]);
            }
        }else{
            try {
                if(StringUtils.isNotEmpty(darri)||day1==0){
                    for(int i = 0; i < qiandaoday.length; ++i) {
                        if ((!sureqiandaoOrno(days, i + 1) && nowday >= i + 1)) {
                            qiandaoday[i].setIcons(CutButtonImage.cuts("inkimg/button/ss555.png"));
                        } else if (nowday == i + 1) {
                            qiandaoday[i].setIcons(CutButtonImage.cuts("inkimg/button/ss556.png"));
                            qiandaoday[i].setBtn(-1);
                        } else if (!sureqiandaoOrno(days, i + 1)) {
                            qiandaoday[i].setIcons(CutButtonImage.cuts("inkimg/button/ss554.png"));
                        } else if (nowday == i - 1) {
                            qiandaoday[i].setIcons(CutButtonImage.cuts("inkimg/button/ss555.png"));
                        }  else {
                            qiandaoday[i].setIcons(CutButtonImage.cuts("inkimg/button/ss557.png"));
                            qiandaoday[i].setBtn(-1);
                        }
                    }
                }
            }catch (Exception e){
                System.out.println("更新签到天数异常:"+e);
            }
        }
    }

    public static int getNowDay() {
        long networkTime = WebTimeUntil.getNetworkTime1();
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date(networkTime));
        int y = cal.get(1);
        int m = cal.get(2);
        int d = cal.get(5);
        int h = cal.get(11);
        int mi = cal.get(12);
        int s = cal.get(13);
        return d;
    }

    public boolean sureqiandaoOrno(String[] mes, int day1) {
        if (mes == null) {
            return false;
        } else {
            for(int i = 0; i < mes.length; ++i) {
                if (Integer.valueOf(mes[i]) == day1) {
                    return true;
                }
            }

            return false;
        }
    }

    public int getDayOfMonth() {
        Calendar aCalendar = Calendar.getInstance(Locale.CHINA);
        int day = aCalendar.getActualMaximum(5);
        return day;
    }

    public JLabel getChoujiangtianshu0() {
        return this.choujiangtianshu0;
    }

    public void setChoujiangtianshu0(JLabel choujiangtianshu0) {
        this.choujiangtianshu0 = choujiangtianshu0;
    }

    public JLabel getChoujiangtianshu1() {
        return this.choujiangtianshu1;
    }

    public void setChoujiangtianshu1(JLabel choujiangtianshu1) {
        this.choujiangtianshu1 = choujiangtianshu1;
    }

    public JLabel getChoujiangtianshu2() {
        return this.choujiangtianshu2;
    }

    public void setChoujiangtianshu2(JLabel choujiangtianshu2) {
        this.choujiangtianshu2 = choujiangtianshu2;
    }

    public JLabel getChoujiangtianshu3() {
        return this.choujiangtianshu3;
    }

    public void setChoujiangtianshu3(JLabel choujiangtianshu3) {
        this.choujiangtianshu3 = choujiangtianshu3;
    }

    public JLabel getChoujiangtianshu4() {
        return this.choujiangtianshu4;
    }

    public void setChoujiangtianshu4(JLabel choujiangtianshu4) {
        this.choujiangtianshu4 = choujiangtianshu4;
    }

    public QianDaoJpanel getQianDaoJpanel() {
        return this.qianDaoJpanel;
    }

    public void setQianDaoJpanel(QianDaoJpanel qianDaoJpanel) {
        this.qianDaoJpanel = qianDaoJpanel;
    }

    public String getDaychoose() {
        return this.daychoose;
    }

    public void setDaychoose(String daychoose) {
        this.daychoose = daychoose;
    }

    public JLabel getLeijiQiandao() {
        return this.leijiQiandao;
    }

    public void setLeijiQiandao(JLabel leijiQiandao) {
        this.leijiQiandao = leijiQiandao;
    }

    public JLabel getJieshao() {
        return jieshao;
    }

    public void setJieshao(JLabel jieshao) {
        this.jieshao = jieshao;
    }

    public QianDaoBtn[] getQiandaoday() {
        return qiandaoday;
    }

    public void setQiandaoday(QianDaoBtn[] qiandaoday) {
        this.qiandaoday = qiandaoday;
    }

    public Font getF() {
        return f;
    }

    public void setF(Font f) {
        this.f = f;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public int getDay1() {
        return day1;
    }

    public void setDay1(int day1) {
        this.day1 = day1;
    }


    public QianDaoBtn getQiandao() {
        return this.qiandao;
    }

    public void setQiandao(QianDaoBtn qiandao) {
        this.qiandao = qiandao;
    }

    public QianDaoBtn getBuqian() {
        return this.buqian;
    }

    public void setBuqian(QianDaoBtn buqian) {
        this.buqian = buqian;
    }

    public String getChooseqiandao() {
        return this.chooseqiandao;
    }

    public void setChooseqiandao(String chooseqiandao) {
        this.chooseqiandao = chooseqiandao;
    }

    public int getGoodPosition() {
        return goodPosition;
    }

    public void setGoodPosition(int goodPosition) {
        this.goodPosition = goodPosition;
    }
}
