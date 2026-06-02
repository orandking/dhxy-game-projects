package org.come.Jpanel;

import java.awt.Dimension;
import java.awt.Graphics;
import java.math.BigDecimal;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import org.come.Frame.ZhuFrame;
import org.come.until.GsonUtil;
import org.come.until.ScrenceUntil;

import com.tool.btn.SmallIconBtn;
import com.tool.tcpimg.ChatBox;
import com.tool.tcpimg.InputBean;
import com.tool.tcpimg.UIUtils;

public class FrameMessageChangeJpanel extends JPanel{


	private SmallIconBtn lableft,// 向左图标
			labbottom,// 向下图标
			labtop,// 向上图标
			clear;// 清屏
	private SmallIconBtn lableft2,// 向左图标
			labbottom2,// 向下图标
			labtop2,// 向上图标
			clear2;// 清屏

	private SmallIconBtn shouqi,// 收起聊天框
			fangda,//放大聊天框,// 向下图标
			suoxiao,// 向上图标
			tm;// 透明
	final ImageIcon imageIcon = new ImageIcon("img/123_副本.png");
	
	public static ChatBox chatbox=new ChatBox(); 
	static{
		chatbox.setW(ScrenceUntil.ChatFram_X-10);
		chatbox.setH(ScrenceUntil.ChatFram_y-20);
	}
	public static ChatBox chatbox1=new ChatBox(); 
	static{
		chatbox1.setW(ScrenceUntil.ChatFram_X-10);
		chatbox1.setH(ScrenceUntil.ChatFram_y/10*5-20);
	}
	public static ChatBox chatbox2=new ChatBox(); 
	static{
		chatbox2.setW(ScrenceUntil.ChatFram_X-10);
		chatbox2.setH(ScrenceUntil.ChatFram_y/10*5-20);
	}
	public FrameMessageChangeJpanel() {
		
		//键盘监听
		this.setPreferredSize(new Dimension(ScrenceUntil.ChatFram_X, ScrenceUntil.ChatFram_y));
		this.setLayout(null);
		// 左按钮   * 0 上  1下  2清屏 3禁言 4左  5调大聊天框  6调小聊天框大小  7透明度改变
		lableft = new SmallIconBtn("inkImg/button/57.png", 1, 6, "锁定1", null);
		lableft.setBounds(2, ScrenceUntil.ChatFram_y/10*5-16, 17, 17);
		this.add(lableft);

		// 下按钮
		labbottom = new SmallIconBtn("inkImg/button/B43.png", 1, 1, "向下1", null);
		labbottom.setBounds(21, ScrenceUntil.ChatFram_y/10*5-17, 17, 17);
		this.add(labbottom);

		// 上按钮
		labtop = new SmallIconBtn("inkImg/button/B42.png", 1, 0, "向上1", null);
		labtop.setBounds(40, ScrenceUntil.ChatFram_y/10*5-17, 17, 17);
		this.add(labtop);
		
		// 清屏
		clear = new SmallIconBtn("inkImg/button/B39.png", 1, 2, "清屏1", null);
		clear.setBounds(59, ScrenceUntil.ChatFram_y/10*5-17, 17, 17);
		this.add(clear);
		
		// 左按钮   * 0 上  1下  2清屏 3禁言 4左  5调大聊天框  6调小聊天框大小  7透明度改变 
		lableft2 = new SmallIconBtn("inkImg/button/57.png", 1, 4, "锁定2", null);
		lableft2.setBounds(2, ScrenceUntil.ChatFram_y-17, 17, 17);
		this.add(lableft2);	
		
		// 下按钮
		labbottom2 = new SmallIconBtn("inkImg/button/B43.png", 1, 1, "向下2", null);
		labbottom2.setBounds(21, ScrenceUntil.ChatFram_y-18, 17, 17);
		this.add(labbottom2);

		// 上按钮
		labtop2 = new SmallIconBtn("inkImg/button/B42.png", 1, 0, "向上2", null);
		labtop2.setBounds(40, ScrenceUntil.ChatFram_y-18, 17, 17);
		this.add(labtop2);
		
		// 清屏
		clear2 = new SmallIconBtn("inkImg/button/B39.png", 1, 2, "清屏2", null);
		clear2.setBounds(59, ScrenceUntil.ChatFram_y-18, 17, 17);
		this.add(clear2);
	}
		

	
	 public  ImageIcon icon=new ImageIcon("img/chat/11D068FD.png");
	public  ImageIcon icon1=new ImageIcon("img/xy2uiimg/chatjpanel_tmt.png");
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		// 背景图片
		g.drawImage(icon.getImage(), 0, 0, ScrenceUntil.ChatFram_X - 3, ScrenceUntil.ChatFram_y, this);
		g.drawImage(icon1.getImage(), 0, ScrenceUntil.ChatFram_y/10*5-20, ScrenceUntil.ChatFram_X - 3, 20, this);
		g.drawImage(icon1.getImage(), 0, ScrenceUntil.ChatFram_y-20, ScrenceUntil.ChatFram_X - 3, 20, this);
		Graphics g22 = g.create(5, 0, ScrenceUntil.ChatFram_X-5, ScrenceUntil.ChatFram_y/10*5-20);
		g.translate(3,0);
		chatbox1.paint(g22);
		g22.dispose();
		Graphics g23 = g.create(5, ScrenceUntil.ChatFram_y/10*5, ScrenceUntil.ChatFram_X-5, ScrenceUntil.ChatFram_y/10*5-20);
		chatbox2.paint(g23);
		g23.dispose();
	}
	/**
	 * 添加聊天信息
	 * 0当前 1队伍 2帮派 3世界 4传音 5系统 6消息
	 * @return
	 */
	public static void addtext(int type,String text,BigDecimal id,String name){
		//0当前 1队伍 2帮派 3世界 4传音 5系统 6消息 7系统加传音,10//回合操作提示
		StringBuffer buffer=new StringBuffer();
		if (type==4) {
			if (id!=null) {
				InputBean inputBean=new InputBean();
				inputBean.setType(1);
				inputBean.setId(id);
				inputBean.setName("["+name+"]");
				inputBean.setColor("cFFFF00");
				buffer.append("#V");
				buffer.append(GsonUtil.getGsonUtil().getgson().toJson(inputBean));
				buffer.append("#L#W");	
			}	
			buffer.append(text);
			GameJpanel.getGameJpanel().addNotice(buffer.toString());
			return;
		}else if (type==7){
//			GameJpanel.getGameJpanel().addNotice("#T"+text);
			//获取物品提示 注释
//			GameJpanel.getGameJpanel().addBox("#T"+text, 8, null);
		}
		if (type==0) {
			buffer.append("#Q");	
		}else if (type==1) {
			buffer.append("#D");	
		}else if (type==2) {
			buffer.append("#P");	
		}else if (type==3) {
			buffer.append("#J");	
		}else if (type==5||type==7) {
			buffer.append("#T");	
		}else if (type==6) {
			buffer.append("#X");	
		}else if (type==10||type==11) {//回合操作提示
			buffer.append("#Z");
		}else if (type==12) {
			buffer.append("#A");
		}
		//#T 系统* #X 信息* #J 世界* #Q 当前* #D 队伍* #P 帮派
		if (type==5||type==6||type==7) {
			buffer.append("#Y");
			buffer.append(text);
		}else {
			if (id!=null) {
				InputBean inputBean=new InputBean();
				inputBean.setType(1);
				inputBean.setId(id);
				if(type==10||type==11){//回合操作提示
					inputBean.setName("");
				}else{
					inputBean.setName("["+name+"]");
				}
				inputBean.setColor("G");
				buffer.append("#V");
				buffer.append(GsonUtil.getGsonUtil().getgson().toJson(inputBean));
				buffer.append("#L");	
			}else if (name!=null) {
				buffer.append("["+name+"]");		
			}
			buffer.append(text);
		}
		if (FrameMessageChangeJpanel.chatbox.isDisplay()) {
			chatbox.addtext(buffer.toString(),  ScrenceUntil.ChatFram_X - 20,UIUtils.TEXT_FONT1);	
		}else {
			if(type==5||type==6||type==12||type==7){
				chatbox1.addtext(buffer.toString(),ScrenceUntil.ChatFram_X - 20,UIUtils.TEXT_FONT1);
			} else{
				chatbox2.addtext(buffer.toString(),ScrenceUntil.ChatFram_X - 20,UIUtils.TEXT_FONT1);
			}
			if(type==12||type==7) {
				ZhuFrame.getZhuJpanel().addPrompt4(buffer.toString());
			}
		}
	}
	/**
	 * 按钮位置切换
	 */
	public void BtnChange(){
		lableft.setBounds(2, ScrenceUntil.ChatFram_y/10*5-19, 20, 20);	
		labbottom.setBounds(21, ScrenceUntil.ChatFram_y/10*5-20, 20, 20);
		labtop.setBounds(40, ScrenceUntil.ChatFram_y/10*5-20, 20, 20);
		clear.setBounds(59, ScrenceUntil.ChatFram_y/10*5-20, 20, 20);	
		if (!chatbox1.isDisplay()) {
			chatbox1.setW(ScrenceUntil.ChatFram_X - 10);
			chatbox1.setH(ScrenceUntil.ChatFram_y/10*5-20);              
		}
		lableft2.setBounds(2, ScrenceUntil.ChatFram_y-20, 20, 20);	
		labbottom2.setBounds(21, ScrenceUntil.ChatFram_y-21, 20, 20);
		labtop2.setBounds(40, ScrenceUntil.ChatFram_y-21, 20, 20);	
		clear2.setBounds(59, ScrenceUntil.ChatFram_y-21, 20, 20);	
		if (!chatbox2.isDisplay()) {
			chatbox2.setW(ScrenceUntil.ChatFram_X - 10);
			chatbox2.setH(ScrenceUntil.ChatFram_y/10*5-20);              
		}
	}

	public SmallIconBtn getClear() {
		return clear;
	}

	public void setClear(SmallIconBtn clear) {
		this.clear = clear;
	}

	public SmallIconBtn getClear2() {
		return clear2;
	}

	public void setClear2(SmallIconBtn clear2) {
		this.clear2 = clear2;
	}

	public SmallIconBtn getLableft() {
		return lableft;
	}

	public void setLableft(SmallIconBtn lableft) {
		this.lableft = lableft;
	}

	public SmallIconBtn getLabbottom() {
		return labbottom;
	}

	public void setLabbottom(SmallIconBtn labbottom) {
		this.labbottom = labbottom;
	}

	public SmallIconBtn getLabtop() {
		return labtop;
	}

	public void setLabtop(SmallIconBtn labtop) {
		this.labtop = labtop;
	}

	public SmallIconBtn getLableft2() {
		return lableft2;
	}

	public void setLableft2(SmallIconBtn lableft2) {
		this.lableft2 = lableft2;
	}

	public SmallIconBtn getLabbottom2() {
		return labbottom2;
	}

	public void setLabbottom2(SmallIconBtn labbottom2) {
		this.labbottom2 = labbottom2;
	}

	public SmallIconBtn getLabtop2() {
		return labtop2;
	}

	public void setLabtop2(SmallIconBtn labtop2) {
		this.labtop2 = labtop2;
	}

	public ImageIcon getIcon() {
		return icon;
	}

	public void setIcon(ImageIcon icon) {
		this.icon = icon;
	}
}
