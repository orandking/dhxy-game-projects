package org.lottery.panel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.come.Frame.ZhuFrame;
import org.come.bean.QuackGameBean;
import org.come.entity.Goodstable;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserMessUntil;
import org.lottery.btn.LotteryMainBtn;
import org.lottery.frame.LotteryMainFrame;
import org.lottery.mouseListener.PrizeMouseListener;

import com.tool.btn.FormsOnOffBtn;
import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;

/**
 * 抽奖主面板
 * 
 * @author Administrator
 * 
 */
public class LotteryMainPanel extends JPanel {

    private JLabel[] prizeLab, // 最高奖池奖励5个格子
            luckyDrawImg, // 抽奖区12个格子
            luckyDrawNumber, // 抽奖区数量12个格子
            luckyDrawName; // 抽奖区名称12个格子
    private JLabel consumeGoodsImg, // 消耗物品图片展示
            consumeGoodsNumber; // 消耗物品数量展示
    private LotteryMainBtn oneLotteryBtn, // 单次抽奖按钮
            tenLotteryBtn, // 十连抽抽奖按钮
            helpBtn; // 规则按钮

    private List<LotteryMainBtn> menuBtn; // 菜单按钮
    private JLabel hintCheckbox, // 提示勾选框
            hintContent; // 提示内容
    
    
    private int lotteryType=1; // 奖池ID
    private int moenyType=0;//价格类型 0仙玉 1大话币
    private BigDecimal goodid;//抵扣的物品id
    private BigDecimal xianyuDraw; // 抽奖券仙玉定价
    private String drawName;
    private boolean hintType=false; // 提示勾选框标识
    private boolean drawLottery=false; // 开奖标识
    private boolean xxww=true; // 开奖标识

    private int[] drawLotteryType; // 抽没抽中标号
    private String[] drawGoods; // 抽奖信息
    
    private JLabel integralLab; // 当前积分展示
    private LotteryMainBtn integralBtn; // 积分兑换按钮
    public LotteryMainPanel() {
        this.setPreferredSize(new Dimension(653, 479));
        this.setOpaque(false);
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);
        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 87);
        offBtn.setBounds(653 - 23, 0, 25, 25);
        this.add(offBtn);

        getPrizeLab();
        getLuckyDrawNumber();
        getLuckyDrawImg();
        getLuckyDrawName();
        getHelpBtn();
        getConsumeGoodsImg();
        getConsumeGoodsNumber();
        getOneLotteryBtn();
        getHintCheckbox();
        getHintContent();
        getTenLotteryBtn();
        getDrawLotteryType();
        getIntegralLab();
        getIntegralBtn();
        getMenuBtn();
    }

    private ImageIcon iconBack;
    static Sprite tcp = SpriteFactory.VloadSprite("resource/mouse/flicker.tcp", null);
    private int time;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
//        if (iconBack == null) {
//                iconBack = new ImageIcon("inkImg/background/S272.png");
//                iconBack = new ImageIcon("inkImg/background/S79.png");
//        }
        g.drawImage(iconBack.getImage(), 0, 0, 653, 479, this);

        if (drawLottery) {
            tcp.updateToTime(ImageMixDeal.userimg.getTime(), 0);
            for (int i = 0; i < luckyDrawImg.length; i++) {
                if (drawLotteryType[i] == 1) {
                    tcp.draw(g, luckyDrawImg[i].getX() - 5, luckyDrawImg[i].getY() - 5);

                }
            }
        }
        // 抽奖信息处理
        if (drawGoods != null) {
            if (time % 15 == 0) {
                int i = time / 15;
                String[] goods = drawGoods[i].split("_");
                Goodstable goodstable = UserMessUntil.getgoodstable(new BigDecimal(goods[0]));
                if (goodstable!=null) {
                    MouseListener[] mouseListeners = LotteryMainFrame.getLotteryMainFrame().getLotteryMainPanel().getLuckyDrawImg()[i].getMouseListeners();
                    PrizeMouseListener listener = (PrizeMouseListener) mouseListeners[0];
                    listener.setGoodsId(goods[0]);
                    LotteryMainFrame.getLotteryMainFrame().getLotteryMainPanel().getLuckyDrawImg()[i].setIcon(GoodsListFromServerUntil.imgpath2(goodstable.getSkin()));
                    LotteryMainFrame.getLotteryMainFrame().getLotteryMainPanel().getLuckyDrawName()[i].setText(goodstable .getGoodsname());
                    LotteryMainFrame.getLotteryMainFrame().getLotteryMainPanel().getLuckyDrawNumber()[i].setText(goods[1]);
                    LotteryMainFrame.getLotteryMainFrame().getLotteryMainPanel().getDrawLotteryType()[i] = Integer .parseInt(goods[2]);
                    if (Integer.parseInt(goods[2]) == 1) {
                        ZhuFrame.getZhuJpanel().addPrompt2("你获得了数量为" + goods[1] + "的" + goodstable.getGoodsname());
                    }	
				}
                if (i >= drawGoods.length - 1) {
                    drawGoods = null;
                }
            }
            time++;
        }
    }

    // 发送切换面板信息给服务器 取消抽奖仙玉不足
    public void getlotteryTypeGoods(int type) {
        if(1==type){
            iconBack = new ImageIcon("inkImg/background/S272.png");
            hintCheckbox.setIcon(null);
            hintType=false;
        }else{
            iconBack = new ImageIcon("inkImg/background/S79.png");
            if(hintType){
                hintType=true;
            }else{
                hintType=false;
            }
        }


        if (drawGoods == null) {
            String sendMes = Agreement.getFiveMsgAgreement("CC" + type);
            SendMessageUntil.toServer(sendMes);
            clearView();
            drawLottery = false;
        } else {
            ZhuFrame.getZhuJpanel().addPrompt2("正在抽奖，请勿切换面板！！");
            return;
        }
    }

    // 获取奖池菜单图片
    public void getImg(int i, int num, String imgPath) {
        try {
            if (menuBtn.size() > i) {
                menuBtn.get(i).setIcons(CutButtonImage.cuts(imgPath));
                menuBtn.get(i).setCaozuo(num);
            } else {
                menuBtn.add(new LotteryMainBtn(imgPath, 1, "", num, this));
                this.add(menuBtn.get(i));
            }
            menuBtn.get(i).setVisible(true);
            menuBtn.get(i).setBounds(48 + i * 113, 26, 113, 35);
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public void getMenuImg(QuackGameBean gameBean) {
    	for (int k = 0; k < menuBtn.size(); k++) {menuBtn.get(k).setVisible(false);}
        String menuType = gameBean.getPetmsg();
        String[] split = menuType.split("\\|");
        int j = 0;
        lotteryType=1;
        drawName=null;
        for (int i = 0; i < split.length; i++) {
            if(split[i].startsWith("N6")){
                continue;
            }
        	if (split[i].startsWith("Y")) {
				int path=split[i].indexOf("-");
				drawName=split[i].substring(path+1)+"积分";
				lotteryType=Integer.parseInt(split[i].substring(1, path));
				getImg(i, lotteryType, lotteryType==1?"inkImg/button/B177.png":"inkImg/button/B306.png");//306
			}
			else if (split[i].startsWith("N")) {
				int path=split[i].indexOf("-");
				path=Integer.parseInt(split[i].substring(1, path));
				getImg(i, path, path==1?"inkImg/button/B178.png":"inkImg/button/B307.png");
			}
			else {
				Goodstable good=UserMessUntil.getgoodstable(new BigDecimal(split[i]));
				if (good!=null) {
					this.getPrizeLab()[j].setIcon(GoodsListFromServerUntil.imgpathAdaptive(good.getSkin(),49, 49));
					MouseListener[] mouseListeners = this.getPrizeLab()[j].getMouseListeners();
					PrizeMouseListener listener = (PrizeMouseListener) mouseListeners[0];
					listener.setGoodsId(split[i]);
					j++;
				}
			}
        }
        integralLab.setText("当前积分:" + RoleData.getRoleData().getLoginResult().getScoretype(drawName));
        xianyuDraw = gameBean.getMoney();
        moenyType=0;
        goodid=null;
        if (gameBean.getPetmsg2()!=null) {
        	int path=gameBean.getPetmsg2().indexOf("|");
        	moenyType=Integer.parseInt(gameBean.getPetmsg2().substring(0, path));
        	String msg=gameBean.getPetmsg2().substring(path+1, gameBean.getPetmsg2().length());
        	goodid=!msg.equals("null")?new BigDecimal(msg):null;
        	StringBuffer buffer=new StringBuffer();
        	buffer.append("当物品不足时消耗");
        	buffer.append(xianyuDraw);
        	buffer.append(moenyType==0?"仙玉":"大话币");
        	buffer.append("代替");
        	if(moenyType==0){
                hintContent.setText("祝君好运!");
            }else{
                hintContent.setText(buffer.toString());
            }
		}else {
            hintContent.setText("祝君好运!");
//			hintContent.setText("当物品不足时消耗" + gameBean.getMoney() + "仙玉代替");
		}
        Goodstable good =goodid!=null?UserMessUntil.getgoodstable(goodid):null;
        if (good!=null) {
        	this.getConsumeGoodsImg().setIcon(GoodsListFromServerUntil.imgpathAdaptive(good.getSkin(),49,49));
        	int num = 0;
        	for (int k = 0; k < GoodsListFromServerUntil.getGoodslist().length; k++) {
        		Goodstable goodstable = GoodsListFromServerUntil.getGoodslist()[k];
				if (goodstable!=null&&goodstable.getGoodsid().compareTo(goodid) == 0) {
					num += goodstable.getUsetime();
				}
        	}
        	this.getConsumeGoodsNumber().setText(num + "");
		}else {
			this.getConsumeGoodsImg().setIcon(null);
			this.getConsumeGoodsNumber().setText("");
		}
    }

    // 清空数据
    public void clearView() {
        for (int i = 0; i < luckyDrawNumber.length; i++) {
            luckyDrawNumber[i].setText("");
            luckyDrawName[i].setText("");
            luckyDrawImg[i].setIcon(CutButtonImage.getImage("img/xy2uiimg/101_png.xy2uiimg.pet_def.png", 43, 43));
            drawLotteryType[i] = 0;

        }
        for (int j = 0; j < luckyDrawImg.length; j++) {
            MouseListener[] mouseListeners1 = luckyDrawImg[j].getMouseListeners();
            PrizeMouseListener listener1 = (PrizeMouseListener) mouseListeners1[0];
            listener1.setGoodsId(null);
        }
        time = 0;
    }

    public JLabel[] getPrizeLab() {
        if (prizeLab == null) {
            prizeLab = new JLabel[5];
            for (int i = 0; i < prizeLab.length; i++) {
                prizeLab[i] = new JLabel();
                prizeLab[i].setBounds(302 + i % 5 * 65, 91, 50, 50);
                prizeLab[i].addMouseListener(new PrizeMouseListener(null));
                prizeLab[i].setOpaque(false);
                this.add(prizeLab[i]);
            }
        }
        return prizeLab;
    }

    public void setPrizeLab(JLabel[] prizeLab) {
        this.prizeLab = prizeLab;
    }

    public JLabel getConsumeGoodsImg() {
        if (consumeGoodsImg == null) {
            consumeGoodsImg = new JLabel();
            consumeGoodsImg.setOpaque(false);
            consumeGoodsImg.setBounds(212, 381, 43, 43);
            this.add(consumeGoodsImg);
        }
        return consumeGoodsImg;
    }

    public void setConsumeGoodsImg(JLabel consumeGoodsImg) {
        this.consumeGoodsImg = consumeGoodsImg;
    }

    public JLabel getConsumeGoodsNumber() {
        if (consumeGoodsNumber == null) {
            consumeGoodsNumber = new JLabel();
            consumeGoodsNumber.setBounds(350, 375, 113, 16);
            consumeGoodsNumber.setOpaque(false);
            consumeGoodsNumber.setForeground(Color.white);
            this.add(consumeGoodsNumber);
        }
        return consumeGoodsNumber;
    }

    public void setConsumeGoodsNumber(JLabel consumeGoodsNumber) {
        this.consumeGoodsNumber = consumeGoodsNumber;
    }

    public LotteryMainBtn getOneLotteryBtn() {
        if (oneLotteryBtn == null) {
            oneLotteryBtn = new LotteryMainBtn("inkImg/button/B59.png", 1, "抽奖", 10, this);
            oneLotteryBtn.setBounds(291, 393, 68, 26);
            this.add(oneLotteryBtn);
        }
        return oneLotteryBtn;
    }

    public void setOneLotteryBtn(LotteryMainBtn oneLotteryBtn) {
        this.oneLotteryBtn = oneLotteryBtn;
    }

    public LotteryMainBtn getTenLotteryBtn() {
        if (tenLotteryBtn == null) {
            tenLotteryBtn = new LotteryMainBtn("inkImg/button/B60.png", 1, "十连抽奖", 11, this);
            tenLotteryBtn.setBounds(365, 393, 92, 26);
            this.add(tenLotteryBtn);
        }
        return tenLotteryBtn;
    }

    public void setTenLotteryBtn(LotteryMainBtn tenLotteryBtn) {
        this.tenLotteryBtn = tenLotteryBtn;
    }

    public ImageIcon getIconBack() {
        return iconBack;
    }

    public void setIconBack(ImageIcon iconBack) {
        this.iconBack = iconBack;
    }

    public LotteryMainBtn getHelpBtn() {
        if (helpBtn == null) {
            helpBtn = new LotteryMainBtn("inkImg/button/19.png", 1, "?", 20, this);
            helpBtn.setBounds(604, 195, 17, 17);
            this.add(helpBtn);
        }
        return helpBtn;
    }

    public void setHelpBtn(LotteryMainBtn helpBtn) {
        this.helpBtn = helpBtn;
    }

    public JLabel getHintCheckbox() {
        if (hintCheckbox == null ) {
            hintCheckbox = new JLabel();
//            hintCheckbox.setIcon(CutButtonImage.getImage("img/xy2uiimg/showjadesuit.png", 15, 15));
            hintCheckbox.setBounds(289, 424, 15, 15);
            hintCheckbox.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    // TODO Auto-generated method stub
                    if (0 != moenyType){
                        if (!hintType) {
                            hintCheckbox.setIcon(CutButtonImage.getImage("img/xy2uiimg/showjadesuit.png", 15, 15));
                        } else {
                            hintCheckbox.setIcon(null);
                        }
                    hintType = !hintType;
                 }
                }
            });
            this.add(hintCheckbox);
        }
        return hintCheckbox;
    }

    public void setHintCheckbox(JLabel hintCheckbox) {
        this.hintCheckbox = hintCheckbox;
    }

    public JLabel getHintContent() {
        if (hintContent == null) {
            hintContent = new JLabel("");
            hintContent.setBounds(308, 424, 300, 17);
            hintContent.setOpaque(false);
            hintContent.setFont(UIUtils.TEXT_FONT);
            hintContent.setForeground(UIUtils.COLOR_NAME8);
            this.add(hintContent);
        }
        return hintContent;
    }

    public void setHintContent(JLabel hintContent) {
        this.hintContent = hintContent;
    }

    public JLabel[] getLuckyDrawImg() {
        if (luckyDrawImg == null) {
            luckyDrawImg = new JLabel[12];
            for (int i = 0; i < luckyDrawImg.length; i++) {
                luckyDrawImg[i] = new JLabel();
                luckyDrawImg[i].setOpaque(false);
                luckyDrawImg[i].setBounds(91 + i % 6 * 90, 222 + i / 6 * 79, 43, 43);
                luckyDrawImg[i].addMouseListener(new PrizeMouseListener(null));
                this.add(luckyDrawImg[i]);
            }
        }
        return luckyDrawImg;
    }

    public JLabel[] getLuckyDrawNumber() {
        if (luckyDrawNumber == null) {
            luckyDrawNumber = new JLabel[12];
            for (int i = 0; i < luckyDrawNumber.length; i++) {
                luckyDrawNumber[i] = new JLabel(i * 7 + "", SwingConstants.RIGHT);
                luckyDrawNumber[i].setOpaque(false);
                luckyDrawNumber[i].setForeground(Color.red);
                luckyDrawNumber[i].setBounds(120 + i % 6 * 90, 222 + i / 6 * 79, 17, 8);
                this.add(luckyDrawNumber[i]);
            }
        }
        return luckyDrawNumber;
    }

    public JLabel[] getLuckyDrawName() {
        if (luckyDrawName == null) {
            luckyDrawName = new JLabel[12];
            for (int i = 0; i < luckyDrawName.length; i++) {
                luckyDrawName[i] = new JLabel("九彩云龙珠", SwingConstants.CENTER);
                luckyDrawName[i].setOpaque(false);
                luckyDrawName[i].setForeground(UIUtils.COLOR_Wing1);
                luckyDrawName[i].setBounds(75 + i % 6 * 90, 273 + i / 6 * 79, 75, 20);
                this.add(luckyDrawName[i]);
            }
        }
        return luckyDrawName;
    }

    public void setLuckyDrawName(JLabel[] luckyDrawName) {
        this.luckyDrawName = luckyDrawName;
    }

    public int getLotteryType() {
        return lotteryType;
    }

    public void setLotteryType(int lotteryType) {
        this.lotteryType = lotteryType;
    }

    public boolean isHintType() {
        return hintType;
    }

    public void setHintType(boolean hintType) {
        this.hintType = hintType;
    }

    public BigDecimal getXianyuDraw() {
        if (xianyuDraw == null) {
            xianyuDraw = new BigDecimal(0);
        }
        return xianyuDraw;
    }

    public void setXianyuDraw(BigDecimal xianyuDraw) {
        this.xianyuDraw = xianyuDraw;
    }

    public boolean isDrawLottery() {
        return drawLottery;
    }
    public void setDrawLottery(boolean drawLottery) {
        this.drawLottery = drawLottery;
    }

    public int[] getDrawLotteryType() {
        if (drawLotteryType == null) {
            drawLotteryType = new int[12];
            for (int i = 0; i < drawLotteryType.length; i++) {
                drawLotteryType[i] = 0;
            }
        }
        return drawLotteryType;
    }

    public void setDrawLotteryType(int[] drawLotteryType) {
        this.drawLotteryType = drawLotteryType;
    }

     public JLabel getIntegralLab() {
     if (integralLab == null) {
     integralLab = new JLabel("当前积分：0", SwingConstants.RIGHT);
     integralLab.setBounds(287, 68, 260, 17);
     integralLab.setFont(UIUtils.TEXT_FONT);
     integralLab.setOpaque(false);
     //integralLab.setForeground(UIUtils.COLOR_Draw1);
     integralLab.setForeground(UIUtils.COLOR_NAME8);
     this.add(integralLab);
     }
     return integralLab;
     }

     public void setIntegralLab(JLabel integralLab) {
     this.integralLab = integralLab;
     }

     public LotteryMainBtn getIntegralBtn() {
     if (integralBtn == null) {
     integralBtn = new LotteryMainBtn("inkImg/button/49.png", 1, "积分兑换", 21,
     this);
     integralBtn.setBounds(550, 68, 68, 17);
     integralBtn.setOpaque(false);
     this.add(integralBtn);
     }
     return integralBtn;
     }

     public void setIntegralBtn(LotteryMainBtn integralBtn) {
     this.integralBtn = integralBtn;
     }

    public String[] getDrawGoods() {
        return drawGoods;
    }

    public void setDrawGoods(String[] drawGoods) {
        this.drawGoods = drawGoods;
    }

    public List<LotteryMainBtn> getMenuBtn() {
        if (menuBtn == null) {
            menuBtn = new ArrayList<>();// 30, 25, 104, 40
        }
        return menuBtn;
    }

    public void setMenuBtn(List<LotteryMainBtn> menuBtn) {
        this.menuBtn = menuBtn;
    }
	public int getMoenyType() {
		return moenyType;
	}
	public void setMoenyType(int moenyType) {
		this.moenyType = moenyType;
	}
	public BigDecimal getGoodid() {
		return goodid;
	}
	public void setGoodid(BigDecimal goodid) {
		this.goodid = goodid;
	}
	public String getDrawName() {
		return drawName;
	}
	public void setDrawName(String drawName) {
		this.drawName = drawName;
	}
}
