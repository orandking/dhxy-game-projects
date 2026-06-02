package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.math.BigDecimal;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.come.bean.Skill;
import org.come.entity.Goodstable;
import org.come.model.Lingbao;
import org.come.until.AnalysisString;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.UserData;
import org.come.until.UserMessUntil;

import com.tool.image.ImageMixDeal;
import com.tool.role.ExpUtil;
import com.tool.role.RoleLingFa;
import com.tool.tcpimg.ChatBox;
import com.tool.tcpimg.UIUtils;
import come.tool.FightingData.FBUtil;

public class LingMsgJpanel extends JPanel{
    
	
	//开头描述 品质    灵宝名(白色) 等级 灵宝描述
	private JLabel quality;
	private JLabel baoname;
	private JLabel baolvl;
	private JLabel baotext;	
	//属性描述
	private ChatBox bao=new ChatBox();
	//符石
	private JLabel fushi;
	private JLabel[] fushiimg= new JLabel[5];
	private ChatBox shi=new ChatBox();
	//天赋技能
	private JLabel tianfu;
	//擅长技能 一排
	private JLabel shanchang1;
	//二排
	private JLabel shanchang2;
	//技能列表
	 private JLabel skill;
	 private JLabel[] skillimg = new JLabel[5];//放置召唤兽技能的图片
	 private JLabel[] skillname = new JLabel[5];//放置召唤兽名字
	//技能开启
	private ImageIcon kaiqi;
	//技能关闭
	private ImageIcon guanbi;
	
	private ImageIcon fushikaiqi;
	private ImageIcon fushiguanbi;
	//
	public LingMsgJpanel() {
		// TODO Auto-generated constructor stub
			kaiqi=new ImageIcon("img/lingbao/msg/小开.png");
			guanbi=new ImageIcon("img/lingbao/msg/小封.png");
			fushikaiqi=new ImageIcon("img/lingbao/msg/小圆开.png");
			fushiguanbi=new ImageIcon("img/lingbao/msg/小圆封.png");
		//品质
		quality=new JLabel();
		quality.setBounds(15, 5, 90, 25);
		quality.setForeground(new Color(205 ,79 ,57));
		quality.setFont(UIUtils.TEXT_MSG);
		quality.setHorizontalAlignment(SwingConstants.CENTER);
		quality.setVerticalAlignment(SwingConstants.CENTER);
//		quality.setText("品质   传世");
		this.add(quality);
		//名字
		baoname=new JLabel();
		baoname.setBounds(110, 5, 55, 25);
		baoname.setFont(UIUtils.TEXT_MSG);
		baoname.setForeground(Color.WHITE);
//		baoname.setText("坤远景");
		this.add(baoname);
		//等级
		baolvl=new JLabel();
		baolvl.setBounds(165, 5, 80, 25);
		baolvl.setFont(UIUtils.TEXT_MSG);
		baolvl.setForeground(new Color(205 ,79 ,57));
//		baolvl.setText("10 级");
		this.add(baolvl);
//		描述
		baotext=new JLabel();
		baotext.setBounds(110, 30, 300, 25);
		baotext.setFont(UIUtils.TEXT_MSG);
		baotext.setForeground(Color.WHITE);
//		baotext.setText("六道灭灵|化羽归尘|毒针轻刺|急杀令|催魂夺命");
		this.add(baotext);
		//符石
		fushi=new JLabel();
		fushi.setBounds(110, 140, 30, 25);
		fushi.setFont(UIUtils.TEXT_MSG);
		fushi.setForeground(new Color(210, 180, 140));
		fushi.setText("符石");
		this.add(fushi);
		//符石格子
		for (int i = 0; i < 5; i++) {
			fushiimg[i]=new JLabel();
			fushiimg[i].setBounds(145, 145+i*18, 18, 18);
			this.add(fushiimg[i]);
		}
		//天赋技能
		tianfu=new JLabel();
		tianfu.setBounds(110, 240, 300, 25);
		tianfu.setFont(UIUtils.TEXT_MSG);
		tianfu.setForeground(new Color(164 ,211, 238));
		tianfu.setText("天赋技能: 低级根骨灰色  低级根骨灰色");
		this.add(tianfu);
		//擅长技能技能
		shanchang1=new JLabel();
		shanchang1.setBounds(110, 260, 300, 25);
		shanchang1.setFont(UIUtils.TEXT_MSG);
		shanchang1.setForeground(new Color(162, 181, 205));
		shanchang1.setText("擅长技能: 低级根骨  低级根骨  低级根骨");
		this.add(shanchang1);		
		shanchang2=new JLabel();
		shanchang2.setBounds(175, 280, 300, 25);
		shanchang2.setFont(UIUtils.TEXT_MSG);
		shanchang2.setForeground(new Color(162, 181, 205));
		shanchang2.setText("低级根骨  低级根骨  低级根骨");
		this.add(shanchang2);
		
		//技能
		skill=new JLabel();
		skill.setBounds(15, 160, 90, 25);
		skill.setForeground(new Color(238 ,232, 205));
		skill.setFont(UIUtils.TEXT_MSG);
		skill.setHorizontalAlignment(SwingConstants.CENTER);
		skill.setVerticalAlignment(SwingConstants.CENTER);
		skill.setText("技能");
		this.add(skill);
		//灵宝图像
//		baoimg=new JLabel();
//		baoimg.setBounds(5, 30, 96, 96);
//      this.add(baoimg);
		
		//技能图像和名称
		for (int i = 0; i < 5; i++) {
			skillimg[i]=new JLabel();
			skillimg[i].setBounds(15, 185+i*20, 20, 20);
			ImageIcon img = new ImageIcon("img/灵宝/skill/疾风骤雨.png"); 
			img.setImage(img.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT));
			skillimg[i].setIcon(img);
			this.add(skillimg[i]);
			skillname[i]=new JLabel();
			skillname[i].setBounds(40, 176+i*21, 60, 30);
			skillname[i].setFont(UIUtils.TEXT_MSG);
			skillname[i].setForeground(new Color(162 ,181, 205));
			skillname[i].setText("疾风骤雨");
			this.add(skillname[i]);
		}

		this.setPreferredSize(new Dimension(470, 310));
		this.setLayout(null);
		this.setBackground(new Color(0,0,0,0));
	}
	//背景
	private ImageIcon lingimg;
	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
		if (PetsMsgJpanel.icon==null)PetsMsgJpanel.icon=new ImageIcon("inkImg/background/S144.png");
		
		g.drawImage(PetsMsgJpanel.icon.getImage(), 0,0,470,310, this);
		if (lingimg!=null) {
			g.drawImage(lingimg.getImage(), 10, 30, 96, 96, this);
		}
		Graphics g2 = g.create(110,30,360,125);
		bao.paint(g2);
		g2.dispose();
		Graphics g3 = g.create(180,140,285,105);
		shi.paint(g3);
		g3.dispose();		
	}
/**
 * 根据灵宝展示
 * @return
 */	
	public  void lingbaoshow(Lingbao lingbao){
		//开头描述 品质    灵宝名(白色) 等级 灵宝描述
		quality.setText("品质  "+lingbao.getBaoquality());
		baoname.setText(lingbao.getBaoname());
		baolvl.setText(lingbao.getLingbaolvl()+" 级");
		baotext.setText(" ");
		lingimg=RoleLingFa.lingbaoimg(lingbao.getSkin(),-1,-1);
		if (lingbao.getBaotype().equals("法宝")) {
			showfb(lingbao);
			return;
		}
		//天赋技能
		if (lingbao.getTianfuskill()==null) {
			lingbao.setTianfuskill("");	
		}
	
		String[] tianv=lingbao.getTianfuskill().split("\\|");
		StringBuffer tianb=new StringBuffer();
		tianb.append("天赋技能:");
		for (int i = 0; i < tianv.length; i++) {
			tianb.append(" "+tianv[i]);
		}
		tianfu.setText(tianb.toString());
		
		String[] shanb = null;
		if (lingbao.getGoodskill()!=null&&!lingbao.getGoodskill().equals("")) {
			shanb=lingbao.getGoodskill().split("\\|");
		}
		
			StringBuffer tianb1=new StringBuffer();
			tianb1.append("擅长技能:");
			if (shanb!=null) {
				for (int i = 0; i < shanb.length&&i<3; i++) {
					tianb1.append(" "+shanb[i]);	
				}
			}
			shanchang1.setText(tianb1.toString());			
			StringBuffer tianb2=new StringBuffer();
			if (shanb!=null&&shanb.length>=3) {
				for (int i = 3; i < shanb.length; i++) {
					tianb2.append(" "+shanb[i]);
				}
			}
			shanchang2.setText(tianb2.toString());
			bao.removemsg();
			bao.addText("#G契合度"+lingbao.getLingbaoqihe()+" 活跃度"+lingbao.hyz()+"#W("+lingbao.getBaoactive()+")", 350);
			bao.addText("#G速度"+lingbao.spz()+"#W("+lingbao.getBaospeed()+")"+" #G援助"+UserData.xiaoshu(lingbao.zyz()*1000/10)+"#W("+UserData.xiaoshu(lingbao.getAssistance()*1000/10)+")", 350);
			bao.addText("#G回复"+UserData.xiaoshu(lingbao.replyz()*1000/10)+"#W("+UserData.xiaoshu(Double.parseDouble(lingbao.getBaoreply())*1000/10)+")"+" #G落宝"+UserData.xiaoshu(lingbao.shotz()*1000/10)+"#W("+UserData.xiaoshu(lingbao.getBaoshot()*1000/10)+")", 350);
			bao.addText("#G伤害"+UserData.xiaoshu(lingbao.apz()*1000/10)+"#W("+UserData.xiaoshu(Double.parseDouble(lingbao.getBaoap())*1000/10)+")"+" #G抗落宝"+UserData.xiaoshu(lingbao.resistshopz()*1000/10)+"#W("+UserData.xiaoshu(lingbao.getResistshop()*1000/10)+")", 350);
			bao.addText("#Y"+lingbao.getKangxing().split("=")[0]+" "+lingbao.getKangxing().split("=")[1],350);
			
			bao.addText("#Y道行:#R"+ExpUtil.LFExptoString(lingbao.getLingbaoexe().longValue()+ExpUtil.LFExp2(lingbao.getLingbaolvl().intValue()-1))+"/"+ExpUtil.LFExptoString(ExpUtil.LFExp2(lingbao.getLingbaolvl().intValue())),350,UIUtils.TEXT_FONT1);
		   
			//5个技能
			shanb = null;
			if (lingbao.getSkills()!=null&&!lingbao.getSkills().equals("")) {
				shanb=lingbao.getSkills().split("\\|");	
			}			
	for (int i = 0; i < 5; i++) {
		if (i<lingbao.getSkillsum()) {
			if (shanb!=null&&i<shanb.length) {
				skillxiugai(i, shanb[i].split("=")[0]);
			}else {
				skillxiugai(i, "已开启");
			}
			
		}else {
			skillxiugai(i, "未开启");
		}	
	}
	
	
	shanb = null;
	if (lingbao.getFushis()!=null&&!lingbao.getFushis().equals("")) {
		shanb=lingbao.getFushis().split("\\|");
	}
	shi.removemsg();
	for (int i = 0; i < 5; i++) {
		if (i<lingbao.getFusum()) {
			if (shanb!=null&&i<shanb.length) {	
			     Goodstable goodstable=GoodsListFromServerUntil.fushis.get(new BigDecimal(shanb[i]));
			     if (goodstable!=null) {
			    	 String[] vfu=goodstable.getValue().split("\\|");
				     StringBuffer fua=new StringBuffer();
					 fua.append("#cD2B48C");
					 for (int j = 0; j < vfu.length; j++) {
						 if (j==0) {
						    fua.append("["+vfu[j].split("=")[1]+"]");	
					     }else {
					        fua.append(vfu[j].split("=")[0]+vfu[j].split("=")[1]);
					     }
					 }
					 fushixiugai(i,fua.toString(),new ImageIcon("img/lingbao/msg/"+goodstable.getSkin()+".png"));			
				 }
			  }else {
				fushixiugai(i,"#cD2B48C已开启", fushikaiqi);
			}
		}else {
			fushixiugai(i, "#cD2B48C未开启", fushiguanbi);
		}
	}
	}
	//法宝属性展示
	public void showfb(Lingbao lingbao){
		StringBuffer tianb=new StringBuffer();
		tianb.append("天赋技能:");
		tianb.append(lingbao.getBaoname());
		tianfu.setText(tianb.toString());
		shanchang1.setText("擅长技能:无");
		shanchang2.setText("");
		shi.removemsg();
		bao.removemsg();
		for (int i = 0; i < 5; i++) {
			skillxiugai(i, "无法开启");
			fushixiugai(i, "#cD2B48C无法开启", fushiguanbi);
		}
		bao.addText("#Y"+lingbao.getKangxing().split("=")[0]+" "+lingbao.getKangxing().split("=")[1],350);
		bao.addText("#Y道行:#R"+ExpUtil.LFExptoString(lingbao.getLingbaoexe().longValue()+ExpUtil.LFExp2(lingbao.getLingbaolvl().intValue()-1))+"/"+ExpUtil.LFExptoString(ExpUtil.LFExp2(lingbao.getLingbaolvl().intValue())),350,UIUtils.TEXT_FONT1);
	    Skill skill=UserMessUntil.getskill1(lingbao.getBaoname());
	    if (skill!=null) {
	    	int id=Integer.parseInt(skill.getSkillid());
	    	int born=ImageMixDeal.userimg.getRoleShow().getTurnAround();
	    	int lvl=AnalysisString.lvlint(ImageMixDeal.userimg.getRoleShow().getGrade());
	    	int bzlvl=RoleLingFa.getRoleLingFa().getFaPJ();
	    	int qv=RoleLingFa.getQv(lingbao.getBaoquality());
	    	int blvl=lingbao.getLingbaolvl().intValue();
	    	int pz=FBUtil.getFBlvl(born, lvl, bzlvl,qv, blvl);
	    	double grow=0;
			double value=0;
			if (skill.getGrow()!=null&&!skill.getGrow().equals("")) {
				grow=Double.parseDouble(skill.getGrow());
			}
			if (skill.getValue()!=null&&!skill.getGrow().equals("")) {
				value=Double.parseDouble(skill.getValue());
			}
			String v1=UserData.xiaoshu(value+pz*grow);//概率
			String v2=FBUtil.getFBcx(id, blvl)+"";//回合
			String v3=null;//数值
			String v4=FBUtil.getFBsum(id, blvl)+"";//目标
			if (id==4014) {
				v3=(int)((value+pz*grow)*12500)+"";
			}else if (id==4015) {
				v3=UserData.xiaoshu((value+pz*grow)*2/3);
			}
			String v=skill.getRemark();
		     v=v.replace("{概率}", v1);
		     v=v.replace("{回合}", v2);
		     if (v3!=null) {
		    	 v=v.replace("{数值}", v3);	
			 } 
		     v=v.replace("{目标}", v4);
			 bao.addText(v,350);
			}
	}

/**
 * 修改符石描述图像
 */
public void fushixiugai(int i,String text,ImageIcon imageIcon){
	shi.addText(text, 285);
//	if (imageIcon!=null) {
//		imageIcon.setImage(imageIcon.getImage().getScaledInstance(18,18,Image.SCALE_DEFAULT));			
//	}
	fushiimg[i].setIcon(imageIcon);
	
}	
	/**
	 * 修改技能图像和名称
	 * @param args
	 */
	public void skillxiugai(int i,String skill){
		ImageIcon imageIcon=null;
		if (skill.equals("已开启")) {
			imageIcon=kaiqi;
		}else if (skill.equals("未开启")||skill.equals("无法开启")) {
			imageIcon=guanbi;
		}else {
			imageIcon=new ImageIcon("img/lingbao/skill/"+skill+".png");	
		}
		imageIcon.setImage(imageIcon.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT));
		skillimg[i].setIcon(imageIcon);
		skillname[i].setText(skill);
	}
	
	public JLabel getQuality() {
		return quality;
	}

	public void setQuality(JLabel quality) {
		this.quality = quality;
	}

	public JLabel getBaoname() {
		return baoname;
	}

	public void setBaoname(JLabel baoname) {
		this.baoname = baoname;
	}

	public JLabel getBaolvl() {
		return baolvl;
	}

	public void setBaolvl(JLabel baolvl) {
		this.baolvl = baolvl;
	}

	public JLabel getBaotext() {
		return baotext;
	}

	public void setBaotext(JLabel baotext) {
		this.baotext = baotext;
	}

	public ChatBox getBao() {
		return bao;
	}

	public void setBao(ChatBox bao) {
		this.bao = bao;
	}

	public JLabel getFushi() {
		return fushi;
	}

	public void setFushi(JLabel fushi) {
		this.fushi = fushi;
	}

	public JLabel[] getFushiimg() {
		return fushiimg;
	}

	public void setFushiimg(JLabel[] fushiimg) {
		this.fushiimg = fushiimg;
	}

	public ChatBox getShi() {
		return shi;
	}

	public void setShi(ChatBox shi) {
		this.shi = shi;
	}

	public JLabel getTianfu() {
		return tianfu;
	}

	public void setTianfu(JLabel tianfu) {
		this.tianfu = tianfu;
	}


	public JLabel getShanchang1() {
		return shanchang1;
	}

	public void setShanchang1(JLabel shanchang1) {
		this.shanchang1 = shanchang1;
	}

	public JLabel getShanchang2() {
		return shanchang2;
	}

	public void setShanchang2(JLabel shanchang2) {
		this.shanchang2 = shanchang2;
	}

	public JLabel[] getSkillimg() {
		return skillimg;
	}

	public void setSkillimg(JLabel[] skillimg) {
		this.skillimg = skillimg;
	}

	public JLabel[] getSkillname() {
		return skillname;
	}

	public void setSkillname(JLabel[] skillname) {
		this.skillname = skillname;
	}
	
}
