package org.come.Jpanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.math.BigDecimal;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import org.come.Frame.ZhuFrame;
import org.come.bean.Bbuy;
import org.come.bean.GiveGoodsBean;
import org.come.entity.Goodstable;
import org.come.mouslisten.GiveGoodsMouslisten;
import org.come.mouslisten.GoodsMouslisten;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.*;

import com.tool.Document.InputNum;
import com.tool.Document.NumberDocument;
import com.tool.ModerateTask.Hero;
import com.tool.ModerateTask.Task;
import com.tool.ModerateTask.TaskMixDeal;
import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.RoleOperationPanelBtn;
import com.tool.btn.goodbtn;
import com.tool.image.ImageMixDeal;
import com.tool.image.ManimgAttribute;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;

import static org.come.until.GoodsListFromServerUntil.Pagenumber;

/**
 * @author Administrator
 * 
 */
public class GiveJpanel extends JPanel implements InputNum{
  
    private goodbtn[] btnrights;// 放置4个背包切换按钮
    private static JTextField textNumber,// 数量
            textMoney;// 银两

    private JLabel labplayer,// 玩家
            labplyername;// 要给予的玩家姓名
    
    private RoleOperationPanelBtn btnGive;// 给予按钮
    private JLabel[] GoodsListLabel;// 用来存放24个物品表格
    
    private Goodstable giveGood;// 选中的物品
    private ManimgAttribute attribute;//给予对象

    public GiveJpanel() throws Exception {
        this.setPreferredSize(new Dimension(393, 375));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);
        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 12);
        offBtn.setBounds(393 - 37, 10, 25, 25);
        this.add(offBtn);
        GoodsListLabel = new JLabel[24];

        for (int i = 0; i < 24; i++) {
            GoodsListLabel[i] = new JLabel();
            GoodsListLabel[i].setBounds(46 + i%6 * 51, 48 + i/6 * 51, 50, 50);
            GoodsListLabel[i].addMouseListener(new GiveGoodsMouslisten(i, this));
            this.add(GoodsListLabel[i]);
        }
        btnrights = new goodbtn[6];
        for (int i = 0; i < btnrights.length; i++) {
            btnrights[i] = new goodbtn("inkImg/button/40-" + (i+1) + ".png", 0, this, i);
            btnrights[i].setBounds(353, 54 + i * 35, 39, 31);
            this.add(btnrights[i]);
        }
        // 数量
        textNumber = new JTextField();
        textNumber.setBounds(102, 267, 151, 16);
        textNumber.setText("0");
        textNumber.setForeground(Color.white);
        textNumber.setBackground(UIUtils.Color_BACK);
        textNumber.setBorder(BorderFactory.createEmptyBorder());
        textNumber.setFont(UIUtils.TEXT_FONT1);
        textNumber.setDocument(new NumberDocument(textNumber, 1<<2,this));
        this.add(textNumber);
        // 银两
        textMoney = new JTextField();
        textMoney.setBounds(102, 295, 151, 16);
        textMoney.setText("0");
        textMoney.setForeground(Color.white);
        textMoney.setBackground(UIUtils.Color_BACK);
        textMoney.setBorder(BorderFactory.createEmptyBorder());
        textMoney.setDocument(new NumberDocument(textMoney, 1<<2));
        textMoney.setFont(UIUtils.TEXT_FONT1);
        this.add(textMoney);
        // 玩家
        labplayer = new JLabel();
        labplayer.setText("玩家:");
        labplayer.setBounds(36, 339, 40, 20);
        labplayer.setForeground(Color.black);
        labplayer.setFont(UIUtils.TEXT_FONT1);
        this.add(labplayer);
        // 要给予的玩家姓名
        labplyername = new JLabel();
        labplyername.setBounds(36 + 40, 339, 130, 20);
        labplyername.setForeground(Color.red);
        labplyername.setFont(UIUtils.TEXT_FONT1);
        this.add(labplyername);
        // 给予按钮
        btnGive = new RoleOperationPanelBtn("inkImg/button/32.png", 1, "给予", null);
        btnGive.setBounds(240, 335, 60, 26);
        this.add(btnGive);

    }

    private ImageIcon icon;
	public static ImageIcon xzImg = new ImageIcon("img/lingbao/msg/lf_g.png");
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // 技能
        if (icon == null)
            icon = new ImageIcon("inkImg/background/S140.png");

        g.drawImage(icon.getImage(), 0, 0, 393, 375, this);
        //可回收物品的标识
		if (attribute!=null&&attribute.getNpc()!=null&&(attribute.getNpc().getNpctable().getNpctype().equals("90")||attribute.getNpc().getNpctable().getNpctype().equals("89"))) {//拾破烂
			Goodstable[] goodslist = GoodsListFromServerUntil.getGoodslist();
			for (int i = 0; i < 24; i++) {
				if (goodslist[i + GoodsListFromServerUntil.Pagenumber * 24] != null) {
					Goodstable goodstable = goodslist[i + GoodsListFromServerUntil.Pagenumber * 24];
					Bbuy bbuy = UserMessUntil.getBbuy(goodstable.getGoodsid());
					if (bbuy!=null&&bbuy.getPrice1()!=0&&attribute.getNpc().getNpctable().getNpctype().equals("90")) {
						g.drawImage(xzImg.getImage(),GoodsListLabel[i].getX()+30,GoodsListLabel[i].getY(),20,20,null);
					}
					if (bbuy!=null&&bbuy.getPrice2()!=0&&attribute.getNpc().getNpctable().getNpctype().equals("89")) {
						g.drawImage(xzImg.getImage(),GoodsListLabel[i].getX()+30,GoodsListLabel[i].getY(),20,20,null);
					}
				}
			}
		}

        GoodsListFromServerUntil.draw(g, 46, 48);
    }

    private int xz = -1;// 当前要购买的物品位置
    /**给予结束清除*/
    public void qingchu() {
        xuanzhong(null, 0);
        textMoney.setText("0");
    }
    /**画出预选边框*/
    public void PaintingText(int shopPlace) {
        GoodsListLabel[shopPlace].setBorder(BorderFactory.createLineBorder(Color.red));
    }
    /**清除预选边框*/
    public void ClearText(int shopPlace) {
        if (xz != shopPlace) {
            GoodsListLabel[shopPlace].setBorder(null);
        }
    }

	public RoleOperationPanelBtn getBtnGive() {
		return btnGive;
	}

	public void setBtnGive(RoleOperationPanelBtn btnGive) {
		this.btnGive = btnGive;
	}

	public static JTextField getTextNumber() {
		return textNumber;
	}

	public static void setTextNumber(JTextField textNumber) {
		GiveJpanel.textNumber = textNumber;
	}

	public static JTextField getTextMoney() {
		return textMoney;
	}

	public static void setTextMoney(JTextField textMoney) {
		GiveJpanel.textMoney = textMoney;
	}

	public JLabel getLabplayer() {
		return labplayer;
	}

	public void setLabplayer(JLabel labplayer) {
		this.labplayer = labplayer;
	}

	public JLabel getLabplyername() {
		return labplyername;
	}

	public void setLabplyername(JLabel labplyername) {
		this.labplyername = labplyername;
	}

	/**显示*/
    public void giveShow(ManimgAttribute attribute){
    	btnGive.setText("给予");
    	this.attribute=null;this.giveGood=null;
    	((NumberDocument)textNumber.getDocument()).replace("0");
    	((NumberDocument)textMoney.getDocument()).replace("0");
		textNumber.setEditable(true);textMoney.setEditable(true);
		if (attribute.getRoleShow()!=null) {
			labplayer.setText("玩家:");
			labplyername.setText(attribute.getRoleShow().getRolename());
		}else if (attribute.getNpc()!=null) {
			String type=attribute.getNpc().getNpctable().getNpctype();
			if (!(type.equals("71") || type.equals("89") ||type.equals("90") || TaskMixDeal.isgive(attribute.getNpc().getNpctable().getNpcname()))) {
				ImageMixDeal.userimg.Dialogue("他好像不想理你");
				return;
			}
			textMoney.setEditable(true);//称谓剧情允许给予金钱
			labplayer.setText("NPC:");
			labplyername.setText(attribute.getNpc().getNpctable().getNpcname());
		}else if (attribute.getMapMonsterBean()!=null) {
			textMoney.setEditable(false);
			labplayer.setText("限时收购:");
			labplyername.setText(attribute.getMapMonsterBean().getRobotname());
		}else {
			return;
		}
		this.attribute=attribute;
		FormsManagement.showForm(12);// 显示给予框体
    }
    /**选中*/
    public void xuanzhong(Goodstable goodstable, int shopPlace) {
    	if (goodstable==null) {
    		if (xz != -1)GoodsListLabel[xz].setBorder(null);
    		xz=-1;
    		((NumberDocument)textNumber.getDocument()).replace("0");
    		giveGood=null;
    		if (!(attribute!=null&&attribute.getRoleShow()!=null)) {((NumberDocument)textMoney.getDocument()).replace("0");}
		}else if (giveGood!=null&&giveGood.getRgid().compareTo(goodstable.getRgid())==0) {
			long sum = textNumber.getText().equals("")?0:((NumberDocument)textNumber.getDocument()).getNum().longValue();
			sum=goodstable.getUsetime()>sum?(sum+1):goodstable.getUsetime();
			((NumberDocument)textNumber.getDocument()).replace(sum + "");
			upMoney(sum);
		}else {
			if (xz != -1)GoodsListLabel[xz].setBorder(null);
			xz = shopPlace;
			GoodsListLabel[xz].setBorder(BorderFactory.createLineBorder(Color.red));
			giveGood=goodstable;
			((NumberDocument)textNumber.getDocument()).replace("1");
			upMoney(1);
		}
    }
    /**刷新回收价钱*/
    public void upMoney(long sum){
    	if (attribute==null||attribute.getNpc()==null||giveGood==null) {return;}
    	String text=null;
    	if (attribute.getNpc().getNpctable().getNpctype().equals("90")) {//拾破烂
    		Bbuy bbuy = UserMessUntil.getBbuy(giveGood.getGoodsid());
    		if (bbuy!=null&&bbuy.getPrice1()!=0) {text=(bbuy.getPrice1()*sum)+"";}
    		else {text="0";}
		}else if (attribute.getNpc().getNpctable().getNpctype().equals("89")) {//绑玉回收
			Bbuy bbuy = UserMessUntil.getBbuy(giveGood.getGoodsid());
    		if (bbuy!=null&&bbuy.getPrice2()!=0) {text=(bbuy.getPrice2()*sum)+"";}
    		else {text="0";}
		}
    	if (text!=null) {((NumberDocument)textMoney.getDocument()).replace(text);}
    }
    /** 给予的方法 */
	public void giveMethod() {
		if (attribute == null) {return;}
		int count=0;
		if (giveGood!= null) {
			if (GoodsListFromServerUntil.isExist(giveGood)) {return;}
			if (attribute.getRoleShow()!=null&&GoodsListFromServerUntil.isJY(giveGood)) {ZhuFrame.getZhuJpanel().addPrompt("物品无法给予");return;}
			count=((NumberDocument)textNumber.getDocument()).getNum().intValue();
			if (count<=0) {
        		ZhuFrame.getZhuJpanel().addPrompt2("给与的数量不能为0");
        		return;
        	}
			if (count > giveGood.getUsetime()){
        		count=giveGood.getUsetime();
        		ZhuFrame.getZhuJpanel().addPrompt2("您给与的物品个数超出你拥有的物品数,将给与的数量调整为你拥有的数量");
        	}
		}
		if (attribute.getRoleShow()!=null) {//给与玩家
			givePlayer(count);
			return;
		}
		//给予npc游戏币 称谓剧情
		if (attribute.getNpc()!=null&&count==0&&getqian().compareTo(new BigDecimal(0))==1) {//给与npc
			if (TaskMixDeal.isgive(attribute.getNpc().getNpctable().getNpcname())) {
				giveTask(getqian().intValue());
			}
			UserData.uptael((getqian()).longValue());
			return;
		}
		if (count==0) {
			ZhuFrame.getZhuJpanel().addPrompt2("没有选中的物品");
			return;
		}
		if (count > giveGood.getUsetime())count=giveGood.getUsetime();
		if (attribute.getNpc()!=null) {
			if (TaskMixDeal.isgive(attribute.getNpc().getNpctable().getNpcname())) {
				giveTask(count);
			}else if (attribute.getNpc().getNpctable().getNpctype().equals("71")) {
				giveshipolan(1, count);
			}else if (attribute.getNpc().getNpctable().getNpctype().equals("89")) {
				giveshipolan(2, count);
			}else if (attribute.getNpc().getNpctable().getNpctype().equals("90")) {
				giveshipolan(1, count);
			}else {
				ZhuFrame.getZhuJpanel().addPrompt2("对你的物品丝毫不感兴趣");
				return;
			}
		}else if (attribute.getMapMonsterBean()!=null) {
			giveshipolan(count);
		}
	}
	/** 给与玩家 */
	public void givePlayer(int count) {
		BigDecimal money=getqian();
		if (money==null) {ZhuFrame.getZhuJpanel().addPrompt2("金钱不足");return;}
		GiveGoodsBean givebean = new GiveGoodsBean();
		givebean.setType(0);
		givebean.setOtherID(attribute.getRoleShow().getRole_id());
		givebean.setOtherName(attribute.getRoleShow().getRolename());
		givebean.setRgid(giveGood!=null?giveGood.getRgid():null);
		givebean.setSum(count);
		givebean.setGold(money);
		String senmes=Agreement.getAgreement().giveAgreement(GsonUtil.getGsonUtil().getgson().toJson(givebean));
		SendMessageUntil.toServer(senmes);//向服务器发送信息
		qingchu();
	}
	/**回收1 金钱 2绑玉回收 */
	public void giveshipolan(int type,int count) {
		//设置给与的时候获取的金钱
		Bbuy bbuy = UserMessUntil.getBbuy(giveGood.getGoodsid());//|| (bbuy.getPrice2() == 0 && type == 2)
		if (bbuy == null || (bbuy.getPrice1() == 0 && type == 1) ) {
			ZhuFrame.getZhuJpanel().addPrompt2("不属于回收范围");
			return;
		}
		GiveGoodsBean givebean = new GiveGoodsBean();
		givebean.setType(type);
		givebean.setRgid(giveGood.getRgid());
		givebean.setSum(count);
		String senmes = Agreement.getAgreement().giveAgreement(GsonUtil.getGsonUtil().getgson().toJson(givebean));
		SendMessageUntil.toServer(senmes);// 向服务器发送信息	
		qingchu();
	}
	/**给与任务人物  称谓剧情 */
	public void giveTask(int count) {
		Task task=null;
		if(giveGood==null){
			task=Hero.getHero().PartFinish("给予物品","金钱");
		}else{
			task=Hero.getHero().PartFinish("给予物品",giveGood.getGoodsname());
		}
		if (task==null) {
			ZhuFrame.getZhuJpanel().addPrompt2("对你的物品丝毫不感兴趣");
			return;
		}
		//称谓剧情
		String mes = Agreement.getAgreement().TaskNAgreement("G"+task.getTaskId()+"|"+(giveGood!=null?giveGood.getRgid():99999)+"|"+count);
		SendMessageUntil.toServer(mes);
		qingchu();
		FormsManagement.HideForm(12);
	}
	/**限时回收 */
	public void giveshipolan(int count) {
		GiveGoodsBean givebean = new GiveGoodsBean();
		givebean.setOtherID(new BigDecimal(attribute.getMapMonsterBean().getI()));
		givebean.setType(3);
		givebean.setRgid(giveGood.getRgid());
		givebean.setSum(count);
		String senmes = Agreement.getAgreement().giveAgreement(GsonUtil.getGsonUtil().getgson().toJson(givebean));
		SendMessageUntil.toServer(senmes);// 向服务器发送信息
		qingchu();
	}
	/** 获取给予的金钱数量 */
	public static BigDecimal getqian() {
		try {
			long x = ((NumberDocument)textMoney.getDocument()).getNum().longValue();
			if (x<=0){return new BigDecimal(0);}
			if (RoleData.getRoleData().getLoginResult().getGold().longValue() < x) {return null;}
			return new BigDecimal(x);
		} catch (Exception e) {
			// TODO: handle exception
			return null;
		}
	}
//  /** 投放的方法 */
	public  void throwinMethod() {
		if (giveGood != null && giveGood.getQuality() != 1 && giveGood.getQuality() != 3) {
			if (GoodsListFromServerUntil.isExist(giveGood)) {
				return;
			}
			if (giveGood.getUsetime() <= 0) {
				return;
			}
//			int count =((NumberDocument)textNumber.getDocument()).getNum().intValue();
			int count =1;
			Goodstable goodstable = (Goodstable) giveGood.clone();
			goodstable.setUsetime(1);
			// 发送服务器
			String senmes = Agreement.getAgreement().throwinarticleAgreement(GsonUtil.getGsonUtil().getgson().toJson(goodstable));
			SendMessageUntil.toServer(senmes);
			// 从自己的物品中删除
			if (count > giveGood.getUsetime())count = giveGood.getUsetime();
			giveGood.setUsetime(giveGood.getUsetime() - count);
			GoodsMouslisten.gooduse(giveGood, 1);
			if (giveGood.getUsetime() <= 0) {
				GoodsListFromServerUntil.Delete(xz);
			}
			qingchu();
		}else{
			ZhuFrame.getZhuJpanel().addPrompt2("对你的物品丝毫不感兴趣");
			return;
		}
	}
	@Override
	public void upNum() {
		 BigDecimal j1 = ((NumberDocument)textNumber.getDocument()).getNum();
		 upMoney(j1.intValue());
	}
	@Override
	public boolean isChange() {
		return false;
	}
    public goodbtn[] getBtnrights() {
        return btnrights;
    }
    public void setBtnrights(goodbtn[] btnrights) {
        this.btnrights = btnrights;
    }
}
