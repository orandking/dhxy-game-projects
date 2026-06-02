package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.math.BigDecimal;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.come.Frame.ImpactGradeJframe;
import org.come.Frame.ZhuFrame;
import org.come.bean.ChongjipackBean;
import org.come.bean.LoginResult;
import org.come.bean.XXGDBean;
import org.come.entity.Goodstable;
import org.come.mouslisten.VipGoodsMouselistener;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;

import com.tool.btn.VipShopBtn;
import com.tool.role.RoleData;
import com.tool.tcpimg.RichLabel;
import com.tool.tcpimg.UIUtils;

public class ImpactGradeGoodsJpanel extends JPanel {

    private VipShopBtn getBtn;
    /**
     * 充值条件nameRich<br>
     * 返还金额moneyRich<br>
     * 
     */
    private RichLabel nameRich, moneyRich;

    private ChongjipackBean chongjipackBean;

    /** 领取的总数量 */
    private int numMax;
    private JLabel libao;
    public ImpactGradeGoodsJpanel() {
        setPreferredSize(new Dimension(108, 150));
        setOpaque(false);
        setLayout(null);
        libao = new JLabel();
        libao.setIcon(CutButtonImage.getImage("inkImg/new/gift-icon.png", -1, -1));
        libao.setBounds(30 , 10, 69, 96);
        this.add(libao);
        getGetBtn();
        getNameRich();
        getMoneyRich();
    }

    /**
     * (packgrade 1 代表免费， 2 代表小资，3 代表土豪；number 为对应的领取等级 礼包序号为 1-10)
     */
    public void exchangeGoods() {
        if (chongjipackBean == null)
            return;
        //处理背包不够问题,
        String[] split = chongjipackBean.getPackgoods().split("=")[1].split("&");
        for(String ss:split){
            Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(ss.split("\\$")[0]));
            if(goodstable==null){
                continue;
            }
            if (GoodsListFromServerUntil.Surplussum(goodstable.getType().toString(), goodstable.getGoodsid().toString(), numMax) < numMax) {
                ZhuFrame.getZhuJpanel().addPrompt2("你的背包不够");
                return;
            }
        }
        String sendmes = Agreement.getAgreement().ChongjipacksureAgreement(
                chongjipackBean.getPacktype() + "|" + chongjipackBean.getPackgradetype());
        SendMessageUntil.toServer(sendmes);
    }

    public void showGoods(ChongjipackBean bean) {
        this.chongjipackBean = bean;
        if (bean != null) {
            List<XXGDBean> goods = ChongjipackBean.getGoodsImpactGrade(bean.getPackgoods());
            LoginResult loginResult = RoleData.getRoleData().getLoginResult();
            int level = getRoleGradeReward(loginResult.getGrade());
            int typeMenu = ImpactGradeJframe.getImpactGradeJframe().getImpactGradeJpanel().getTypeMenu();
            if (level >= Integer.valueOf(bean.getPackgradetype())) {
                int lvl = -1;
                if (typeMenu == 1) {
                    lvl = 4;
                } else if ((typeMenu - 1) == loginResult.getLowOrHihtpack()) {
                    lvl = 5;
                }
                if (lvl != -1) {
                    String[] split = null;
                    if (loginResult.getVipget() != null) {
                        split = loginResult.getVipget().split("&&");
                    }
                    if (checkYesOrNo(split, lvl + "", bean.getPackgradetype() + "")) {
                        moneyRich.setText("#G已领取");
                    } else {
                        moneyRich.setText("#Y未领取");
                    }
                } else {
                    moneyRich.setText("#R暂不可领取");
                }
            } else {
                moneyRich.setText("#R暂不可领取");
            }
            numMax = 0;
            for (int i = 0; i < goods.size(); i++) {
                Goodstable goodstable = UserMessUntil.getgoodstable(goods.get(i).getId());
                if (goodstable == null) {
                	continue;
                }
                numMax += goods.get(i).getSum();
                changeName(bean.getPackgradetype() + "级奖励");
            }
        }
    }


    /**
     * 判断是否已领取对应奖励
     * 
     * @param action
     *            操作类型 (1=表示 vip特权,2=表示每日充值领取等级包,3=表示连续充值,4=表示免费冲级礼包,5=表示小资或者土豪)
     * @param grade
     *            奖励等级 (1,2,3,...)
     * @return false 未领取 / true 已领取
     */
    public static boolean checkYesOrNo(String[] infoArr, String action, String grade) {
        if (infoArr == null) {
            return false;
        }
        // 遍历
        // 根据 = 切割获得 ( [0]操作类型 , [1]奖励等级集合 )
        action+="=";
        for (int i = 0; i < infoArr.length; i++) {   
            if (infoArr[i].startsWith(action)) {
            	String[] arr = infoArr[i].split("=");	
            	if (arr.length == 1) {
            		return false;
            	}
            	String[] gradeArr = arr[1].split("\\|");
            	for (int j = 0; j < gradeArr.length; j++) {
            		if (gradeArr[j].equals(grade)) {
                        return true;
                    }	
            	}   
			}
        }
        return false;
    }

    /**
     * 根据等级获取奖励等级
     * 
     * @param grade
     * @return
     */
    public static int getRoleGradeReward(int grade) {
    	 if (grade >= 480) {
             return 10;
         }else if (grade >= 459) {		//3转180
             return 9;
         } else if (grade >= 419) {		//3转140
             return 8;
         } else if (grade >= 336) {		//2转140
             return 7;
         } else if (grade >= 296) { //2转100
             return 6;
         } else if (grade >= 208) { //1转120
             return 5;
         } else if (grade >= 188) { //1转100
             return 4;
         } else if (grade >= 102) {
             return 3;
         } else if (grade >= 70) {
             return 2;
         } else if (grade >= 0 && grade < 70) {
             return 1;
         } 
        return 0;
    }


    public static int getlevel(String grade) {
        String[] ss =grade.split("转");
        int level =0;
        if(ss.length>1){
            if(Integer.valueOf(ss[0])==1){
                level+=103;
                level=level+Integer.valueOf(ss[1])-15;
            }
            if(Integer.valueOf(ss[0])==2){
                level+=211;
                level=level+Integer.valueOf(ss[1])-15;
            }
            if(Integer.valueOf(ss[0])==3){
                level+=339;
                level=level+Integer.valueOf(ss[1])-60;
            }
        }else{
            level+=Integer.valueOf(ss[0]);
        }
        return level;
    }

    /**
     * 修改条件
     * 
     * @param text
     */
    public void changeName(String text) {
        nameRich = new RichLabel(text, UIUtils.TEXT_FONT1);
        Dimension d = nameRich.computeSize(136);
        nameRich.setSize(d);
        nameRich.setPreferredSize(d);
    }

    private ImageIcon iconBack;
    private int goodPosition=-1;
    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        if(goodPosition!=-1){
            g.setColor(Color.red);
            int w=moneyRich.getWidth()+30,h=142;
            int x1=5,x2=moneyRich.getX()+w-90,y1=this.getY(),y2=y1+h;
            x1=moneyRich.getX()-10;
            g.drawLine(x1, y1, x2, y1);// 上横线/
            g.drawLine(x1, y1, x1, y2);// 左竖线
            g.drawLine(x2, y1, x2, y2);// 右竖线
            g.drawLine(x1, y2, x2, y2);// 下横线
        }
    }


    public VipShopBtn getGetBtn() {
        if (getBtn == null) {
            getBtn = new VipShopBtn("inkImg/button/B19.png", 1, 8, this);
            getBtn.setBounds(this.getX()+30, this.getY()+120, 69, 24);
            this.add(getBtn);
        }
        return getBtn;
    }

    public void setGetBtn(VipShopBtn getBtn) {
        this.getBtn = getBtn;
    }

    public RichLabel getNameRich() {
        if (nameRich == null) {
            nameRich = new RichLabel("1级奖励", UIUtils.TEXT_FONT1);
            Dimension d = nameRich.computeSize(136);
            nameRich.setSize(d);
            nameRich.setPreferredSize(d);
            nameRich.setBounds(this.getX()+30, this.getY()+80, 136, 20);
            this.add(nameRich);
        }
        return nameRich;
    }

    public void setNameRich(RichLabel nameRich) {
        this.nameRich = nameRich;
    }

    public RichLabel getMoneyRich() {
        if (moneyRich == null) {
            moneyRich = new RichLabel("#R暂不可领取", UIUtils.TEXT_FONT1);
            Dimension d = moneyRich.computeSize(136);
            moneyRich.setSize(d);
            moneyRich.setPreferredSize(d);
            moneyRich.setBounds(this.getX()+30, this.getY()+100, 136, 20);
            this.add(moneyRich);
        }
        return moneyRich;
    }

    public void setMoneyRich(RichLabel moneyRich) {
        this.moneyRich = moneyRich;
    }

    public ImageIcon getIconBack() {
        return iconBack;
    }

    public void setIconBack(ImageIcon iconBack) {
        this.iconBack = iconBack;
    }

    public ChongjipackBean getChongjipackBean() {
        return chongjipackBean;
    }

    public void setChongjipackBean(ChongjipackBean chongjipackBean) {
        this.chongjipackBean = chongjipackBean;
    }


    public int getNumMax() {
        return numMax;
    }

    public void setNumMax(int numMax) {
        this.numMax = numMax;
    }

    public int getGoodPosition() {
        return goodPosition;
    }

    public void setGoodPosition(int goodPosition) {
        this.goodPosition = goodPosition;
    }
}
