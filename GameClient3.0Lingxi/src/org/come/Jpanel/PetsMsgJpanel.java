package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.math.BigDecimal;
import java.util.*;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.tool.btn.JpanelOnJalbelBtn;
import com.tool.role.QualityZW;
import org.come.bean.Skill;
import org.come.entity.Goodstable;
import org.come.entity.Mount;
import org.come.entity.MountSkill;
import org.come.entity.RoleSummoning;
import org.come.until.*;

import com.gl.util.LingXiUtil;
import com.tool.image.ImageMixDeal;
import com.tool.pet.PetProperty;
import com.tool.tcp.NewPart;
import com.tool.tcpimg.RichLabel;
import com.tool.tcpimg.UIUtils;

import io.netty.util.internal.StringUtil;

public class PetsMsgJpanel extends JPanel {
    
	private int lock = 0;//判断召唤兽是否加锁
	private String type = "";   //召唤兽类型
    private int gheight;//面板的高度
	private ImageIcon kaiqi;//技能开启
    private JLabel[] labFive;//放置五行的属性
    private JLabel[] labPart;//放置4个装备图像
    private JLabel[] labSkillImg;//放置召唤兽技能的图片
    private JLabel[] labSkillName;//放置召唤兽名字
	private RichLabel richLabel;

	private  ImageIcon qiling;
	private  JLabel qilingcount;
	private  ImageIcon tianfu;
	private  JLabel tianfucount;
	private  JLabel qlLab;
	private  JLabel[] qlSkillImg;
	private  JLabel tfLab;
	private  JLabel[] qlSkillName;



    public PetsMsgJpanel(int gheight) {
		kaiqi=new ImageIcon("inkImg/background/S156.png");
		this.gheight = gheight;
		this.setPreferredSize(new Dimension(400, gheight));
		this.setLayout(null);
		this.setBackground(UIUtils.Color_BACK);
		richLabel=new RichLabel("", UIUtils.TEXT_FONT1, 255);
    	richLabel.setBounds(155, 10, richLabel.getWidth(), richLabel.getHeight());
    	this.add(richLabel);
    	Color color = Color.decode("0xA49BC8");
		//启灵天赋
		this.qiling = new ImageIcon("inkImg/button/qiling.png");
		this.tianfu = new ImageIcon("inkImg/button/tianfu.png");
		this.qlLab = new JLabel();
		this.qlLab.setOpaque(true);
		this.qlLab.setBounds(10, 180, 50, 20);
		this.qlLab.setIcon(this.qiling);
		add(this.qlLab);
		this.qilingcount = new JLabel();
		this.qilingcount.setForeground(Color.yellow);
		this.qilingcount.setBackground(UIUtils.Color_BACK);
		this.qilingcount.setFont(UIUtils.TEXT_FONT2);
		this.qilingcount.setBounds(68, 180, 40, 20);
		add(this.qilingcount);
		this.tfLab = new JLabel();
		this.tfLab.setOpaque(true);
		this.tfLab.setBounds(10, 200, 50, 20);
		this.tfLab.setIcon(this.tianfu);
		add(this.tfLab);
		this.tianfucount = new JLabel();
		this.tianfucount.setForeground(Color.yellow);
		this.tianfucount.setBackground(UIUtils.Color_BACK);
		this.tianfucount.setFont(UIUtils.TEXT_FONT2);
		this.tianfucount.setBounds(68, 200, 40, 20);
		add(this.tianfucount);
		this.tianfucount.setText("0阶");
    	labFive=new JLabel[5];

    	for (int i = 0; i < labFive.length; i++) {
    		labFive[i] = new JLabel();
    		labFive[i].setForeground(color);
    		labFive[i].setBackground(UIUtils.Color_BACK);
    		labFive[i].setFont(UIUtils.TEXT_FONT1);
    		this.add(labFive[i]);
		}
    	labPart = new JLabel[4];
    	for (int i = 0; i < labPart.length; i++) {
    		labPart[i] = new JLabel(){
    			@Override
    			protected void paintComponent(Graphics g) {
    				// TODO Auto-generated method stub
    				g.drawImage(kaiqi.getImage(),0,0,26,26,null);
    				g.translate(1, 1);
    				super.paintComponent(g);
    				g.translate(-1,-1);
    			}
    		};
    		this.add(labPart[i]);
		}
        labSkillImg =new JLabel[9];//放置召唤兽技能的图片
        labSkillName=new JLabel[9];//放置召唤兽名字
        color = Color.decode("0xA5B4F3");
    	for (int i = 0; i < labSkillImg.length; i++) {
    		labSkillImg[i] = new JLabel();
    		labSkillImg[i].setOpaque(true);
    		labSkillImg[i].setBounds(10,230+i*20, 20, 20);
	    	this.add(labSkillImg[i]);   
	    	labSkillName[i] = new JLabel();
	    	labSkillName[i].setForeground(color);
	    	labSkillName[i].setBackground(UIUtils.Color_BACK);
	    	labSkillName[i].setFont(UIUtils.TEXT_FONT1);
	    	labSkillName[i].setBounds(35,230+i*20, 105, 20);
	    	this.add(labSkillName[i]);
    	}
		//启灵天赋 313611232
		this.qlSkillImg = new JLabel[6];
		this.qlSkillName = new JLabel[6];

		for (int i = 0; i < this.qlSkillImg.length; i++) {
			this.qlSkillImg[i] = new JLabel();
			this.qlSkillImg[i].setOpaque(true);
			this.qlSkillImg[i].setBounds(10, 230 + i * 20, 20, 20);
			add(this.qlSkillImg[i]);
			this.qlSkillName[i] = new JLabel();
			this.qlSkillName[i].setForeground(Color.green);
			this.qlSkillName[i].setBackground(UIUtils.Color_BACK);
			this.qlSkillName[i].setFont(UIUtils.TEXT_FONT1);
			this.qlSkillName[i].setBounds(35, 230 + i * 20, 105, 20);
			add(this.qlSkillName[i]);
		}
	}
    private NewPart part;
    public static ImageIcon icon;
    private ImageIcon shenshou = new ImageIcon("img/background/6.png");
	private ImageIcon icon1 = new ImageIcon("img/xy2uiimg/goodorpet_lock.png");
    @Override
	public void paint(Graphics g) {
    	if (icon==null)icon=new ImageIcon("inkImg/background/S144.png");
    	g.drawImage(icon.getImage(), 0, 0, 400, gheight, this);
    	super.paint(g);
		if(lock == 1) g.drawImage(icon1.getImage(), 120, 15, 10, 12, this);
		if (part!=null) {
			part.draw(g, 85, 135, 0, ImageMixDeal.userimg.getTime());
		}
		if (!StringUtil.isNullOrEmpty(type) && (type.equals("2") || type.equals("3") || type.equals("4"))) {
			g.drawImage(shenshou.getImage(), 400 - shenshou.getIconWidth() - 10, 10, shenshou.getIconWidth(), shenshou.getIconHeight(), this);
		}
    }
    private List<Goodstable> nds;
    /**召唤兽对象拆解 鼠标移动到召唤兽显示信息框 313611232*/
    public int petMsg(RoleSummoning pet,List<Goodstable> goods){
    	lock = pet.getPetlock();
    	part=pet.getPart();
    	type = pet.getSsn();
    	if (nds==null) {nds=new ArrayList<>();}
    	else {nds.clear();}
    	Goodstable cjs=null;
    	Goodstable part1=null;//兽环
    	Goodstable part2=null;//兽铃
    	Goodstable part3=null;//兽甲
    	if (goods!=null) {
    		for (int i = 0; i < goods.size(); i++) {
				Goodstable good=goods.get(i);
				if (good.getType()==750) {nds.add(good);}
				else if (good.getType()==729) {cjs=good;}
				else if (good.getType()==510) {part1=good;}
				else if (good.getType()==511) {part2=good;}
				else if (good.getType()==512) {part3=good;}
			}
    	}else {
    		if (pet.getStye()!=null&&pet.getStye().length()>1) {
    			String[] v=pet.getStye().split("\\|");
    			for (int i = 1; i < v.length; i++) {
    				String[] vs=v[i].split("-");
					if (vs.length>=2) {
						Goodstable good=GoodsListFromServerUntil.getRgid(new BigDecimal(vs[1]));
						if (good!=null) {
							if (good.getType()==729) {cjs=good;}
							else if (good.getType()==510) {part1=good;}
							else if (good.getType()==511) {part2=good;}
							else if (good.getType()==512) {part3=good;}
						}
					}
				}
    		}
    		if (pet.getInnerGoods()!=null&&!pet.getInnerGoods().equals("")) {
    			String[] v=pet.getInnerGoods().split("\\|");
    			for (int i = 0; i < v.length; i++) {
    				Goodstable good=GoodsListFromServerUntil.getRgid(new BigDecimal(v[i]));
    				if (good!=null) {nds.add(good);}
				}		
    		}
		}
    	StringBuffer buffer=new StringBuffer();
    	buffer.append("#W");
    	buffer.append(pet.getSummoningname());
    	buffer.append("#R  ");
    	buffer.append(AnalysisString.petLvl(pet.getGrade()));
    	buffer.append("#r#cFBFFC1成长率 ");
    	buffer.append(pet.getGrowlevel());
    	buffer.append("	 龙骨x");
    	buffer.append(pet.getDragon());
    	if (pet.getSsn().equals("5")||pet.getSummoningid().equals("200125")) {
    		buffer.append("  龙涎丸×");
    		buffer.append(pet.getDraC());		
		}	
    	int[] pets=PetProperty.getPetHMASp(pet);
    	int sizeW=(pets[0]+"").length()+(pet.getHp()+"").length();
    	buffer.append("#r#c7DDE8C气血 ");
    	buffer.append(pets[0]);
    	buffer.append("#W("+pet.getHp()+") ");
    	for (int i = sizeW; i < 10; i++) {
    		buffer.append(" ");
		}
    	buffer.append("#c7DDE8C攻击 ");
    	buffer.append(pets[2]);
    	buffer.append("#W("+pet.getAp()+") ");
        buffer.append("#r#c7DDE8C法力 ");
    	buffer.append(pets[1]);
    	buffer.append("#W("+pet.getMp()+") ");
    	sizeW=(pets[1]+"").length()+(pet.getMp()+"").length();
    	for (int i = sizeW; i < 10; i++) {
    		buffer.append(" ");
		}
        buffer.append("#c7DDE8C速度 ");
    	buffer.append(pets[3]);
    	buffer.append("#W("+pet.getSp()+") ");
        if (pet.getTurnRount()==4) {
    		buffer.append("#r#c7DDE8C禅定 ");
    		buffer.append(pets[4]);
        	buffer.append("#W(0)");
		}
        buffer.append("#r#cD8AB6C内   丹 ");
        for (int i = 0; i < nds.size(); i++) {
			if (i!=0) {
				  buffer.append("#r        ");
			}
			Goodstable good=nds.get(i);
			buffer.append(good.getGoodsname());
			buffer.append("  ");
			buffer.append(good.getValue().split("\\|")[2].split("=")[1]);	
			buffer.append("级");	
		}
        buffer.append("#r ");
        if (!StringUtil.isNullOrEmpty(pet.getLingxi())){
        	 buffer.append("#r#Y灵犀等级：" + LingXiUtil.getPointCount(pet.getLingxi()) + "  开启技能格：" +LingXiUtil.getLingXiGe(pet.getLingxi()) );
        }
        
        buffer.append("#r#c8EDEFF炼妖次数    ");
        buffer.append(pet.getAlchemynum());
        
        String[] tss=null;//天生抗性
        String[] lys=null;//炼妖抗性
		List<String[]> mountStrings=new ArrayList<>();//坐骑管制属性
		for (int k = 0; k < ZhuJpanel.getListMount().size(); k++) {
			Mount mount=ZhuJpanel.getListMount().get(k);
			if(mount.isID(pet.getSid())){
				List<MountSkill> mountSkills=mount.getMountskill();
				if (mountSkills!=null) {
					for (int j = 0; j < mountSkills.size(); j++) {
						mountStrings.add(Util.calculateAddition(mount,mountSkills.get(j).getSkillname()).split("\\|"));
					}
				}
			}
		}
        if (pet.getResistance()!=null&&!pet.getResistance().equals("")) {tss=pet.getResistance().split("\\|");}
        if (pet.getLyk()!=null&&!pet.getLyk().equals("")) {lys=pet.getLyk().split("\\|");}
        if (tss!=null) {
			double t=0;
			double l=0;
			for (int i = 0; i < tss.length; i++) {
				String[] v=tss[i].split("=");
				t=Double.parseDouble(v[1]);
				String qz=v[0]+"=";
				l=0;
				if (lys!=null) {
					for (int j = 0; j < lys.length; j++) {
						if (lys[j]!=null&&lys[j].startsWith(qz)) {
							l=Double.parseDouble(lys[j].split("=")[1]);
							l = l < 45 ? l : 45;
							lys[j]=null;
							break;
						} else  if (lys[j]!=null && qz.startsWith("抗物理") && lys[j].startsWith("物理吸收")) {
							l=Double.parseDouble(lys[j].split("=")[1]);
							l = l < 45 ? l : 45;
							lys[j]=null;
							break;
						}
							
					}
				}
				//坐骑管制属性
				if(mountStrings!=null) {
					for (String[] ss : mountStrings) {
						for(int s=0;s<ss.length;s++){
							if (ss[s]!=null&&(ss[s].split("=")[0]+"=").equals(qz)) {
								t=t+Double.parseDouble(ss[s].split("=")[1])*100;
								ss[s]=null;
							}
						}
					}
				}
			    buffer.append("#r");
			    buffer.append(v[0]);
			    buffer.append(": ");
			    buffer.append(t+l);
			    buffer.append("(#W");
			    buffer.append(t);
			    buffer.append("#c8EDEFF+");
			    buffer.append(l);
			    buffer.append(")");			    
			}
		}
        if (lys!=null) {
        	int size=0;
			for (int i = 0; i < lys.length; i++) {
				if (lys[i]==null) {continue;}
				buffer.append(size%2==0?"#r":" ");
				
				String[] kx = lys[i].split("=");
				String kx1 = kx[0];
				String kx2 = kx[1];
				double tempMount=0;

				if(mountStrings!=null) {
					for (String[] ss : mountStrings) {
						for(int s=0;s<ss.length;s++){
							if (ss[s]!=null&&(ss[s].split("=")[0]).startsWith(kx1)) {
								tempMount=tempMount+Double.parseDouble(ss[s].split("=")[1])*100;
								kx2=(Double.parseDouble(kx2)+tempMount)+"";
								ss[s]=null;
							}
						}
					}
				}

				buffer.append(kx1);
				buffer.append(": ");
				buffer.append(Double.valueOf(kx2) > 75 ? 75+tempMount : Double.valueOf(kx2));
				size++;
			}
		}
		//坐骑管制属性
		if(mountStrings!=null) {
			for (String[] ss : mountStrings) {
				int size=0;
				for (int s = 0; s < ss.length; s++) {
					if (ss[s]==null) {continue;}
					if (!ss[s].startsWith("抗")) {continue;}
					buffer.append(size%2==0?"#r":" ");
					String[] kx = ss[s].split("=");
					buffer.append(kx[0]);
					buffer.append(": ");
					buffer.append(Double.valueOf(kx[1])*100);
					size++;
				}
			}
		}

        buffer.append("#r#Y装备:#r #r#Y觉醒技:");
        String jx=JX(part1!=null?part1.getValue():null,part2!=null?part2.getValue():null,part3!=null?part3.getValue():null);
        if (jx!=null) {
        	buffer.append(jx);
		}else {
			buffer.append("未觉醒");
		}
    	richLabel.setTextSize(buffer.toString(),255);
    	richLabel.setBounds(155, 10, richLabel.getWidth(), richLabel.getHeight());
        for (int i = 0; i < labPart.length; i++) {
        	labPart[i].setBounds(195+30*i, richLabel.getHeight()-35, 26, 26);
        	if (i==3) {
				if (cjs!=null) {
					labPart[i].setIcon(GoodsListFromServerUntil.imgpathAdaptive(cjs.getSkin(), 24, 24));
				}else {
					labPart[i].setIcon(null);
				}
			}else {
				Goodstable good=i==0?part1:i==1?part2:part3;
				if (good!=null) {
					labPart[i].setIcon(GoodsListFromServerUntil.imgpathAdaptive(good.getSkin(), 24, 24));
				}else {
					labPart[i].setIcon(null);
				}
			}
    	}
        for (int i = 0; i < pets.length; i++) {pets[i]=0;}
        
        int openSeal=pet.getOpenSeal();
        if (openSeal>9) {openSeal=9;}
        for (int i = openSeal; i < 9; i++) {
        	labSkillImg[i].setVisible(false);labSkillName[i].setVisible(false);
        }
		String[] skills = null;
		if (pet.getPetSkills()!=null&&!pet.getPetSkills().equals("")) {skills=pet.getPetSkills().split("\\|");}

		//启灵
		int openQlSeal;
		for (openQlSeal = 0; openQlSeal < openSeal; openQlSeal++) {
			if ((skills == null || openQlSeal >= skills.length) && (openQlSeal != 8 || pet.getBeastSkills() == null || pet.getBeastSkills().equals(""))) {
				this.labSkillImg[openQlSeal].setIcon(this.kaiqi);
				this.labSkillName[openQlSeal].setText("已开启");
			} else {
				Skill skill = UserMessUntil.getSkillId((openQlSeal == 8) ? pet.getBeastSkills() : skills[openQlSeal]);
				if (skill != null) {
					this.labSkillImg[openQlSeal].setIcon(petskillIcon(skill.getSkillid()));
					this.labSkillName[openQlSeal].setText(skill.getSkillname());
					int i = Integer.parseInt(skill.getSkillid());
					if (i == 1815) {
						pets[0] = 50;
					} else if (i == 1816) {
						pets[1] = 50;
					} else if (i == 1817) {
						pets[3] = 50;//设置反了五行属性
					} else if (i == 1818) {
						pets[4] = 50;
					} else if (i == 1819) {
						pets[2] = 50;
					}
				}
			}

			this.labSkillImg[openQlSeal].setVisible(true);
			this.labSkillName[openQlSeal].setVisible(true);
		}

		openQlSeal = pet.getOpenql().intValue();
		if (openQlSeal > 6) {
			openQlSeal = 6;
		}

		for (int i = openQlSeal; i < 6; i++) {
			this.qlSkillImg[i].setVisible(false);
			this.qlSkillName[i].setVisible(false);
		}

		String[] qlSkills = null;
		if (pet.getPetQlSkills() != null && !pet.getPetQlSkills().equals("")) {
			qlSkills = pet.getPetQlSkills().split("\\|");
		}

        for (int i = 0; i < openQlSeal; i++) {
        	if ((qlSkills!=null&&i<qlSkills.length)) {//有技能
				Skill skill=UserMessUntil.getSkillId(i==8?pet.getBeastSkills():qlSkills[i]);
				if (skill!=null) {
//					labSkillImg[i].setIcon(petskillIcon(skill.getSkillid()));
//					labSkillName[i].setText(skill.getSkillname());
					this.qlSkillImg[i].setIcon(petskillIcon(skill.getSkillid()));
					this.qlSkillName[i].setText(skill.getSkillname());
					this.qlSkillImg[i].setBounds(10, 230 + i * 20 + openSeal * 20, 20, 20);
					this.qlSkillName[i].setBounds(35, 230 + i * 20 + openSeal * 20, 105, 20);
					int skillID=Integer.parseInt(skill.getSkillid());
					if (skillID==1815) {pets[0]=50;}
					else if (skillID==1816) {pets[1]=50;}//设置反了五行属性
					else if (skillID==1817) {pets[3]=50;}
					else if (skillID==1818) {pets[4]=50;}
					else if (skillID==1819) {pets[2]=50;}
				}
			}else {//已经开启
//				labSkillImg[i].setIcon(kaiqi);
//				labSkillName[i].setText("已开启");
				this.qlSkillImg[i].setIcon(this.kaiqi);
				this.qlSkillName[i].setText("启灵已开启");
				this.qlSkillImg[i].setBounds(10, 230 + i * 20 + openSeal * 20, 20, 20);
				this.qlSkillName[i].setBounds(35, 230 + i * 20 + openSeal * 20, 105, 20);
			}
//        	labSkillImg[i].setVisible(true);
//        	labSkillName[i].setVisible(true);
			this.qlSkillImg[i].setVisible(true);
			this.qlSkillName[i].setVisible(true);
		}

		qilingcount.setText(pet.getOpenql() + "次");

		int tempcount=0;
//		if(pet.getPetSkillswl()!=null) {
//			String[] wl = pet.getPetSkillswl().split("\\|");//获取悟灵阶数 313611232 错误理解
//			if (wl != null) {
//				for (int i = 0; i < wl.length; i++) {
//					tempcount += Integer.valueOf(wl[i].split("=")[1]);
//				}
//			}
//		}
		tianfucount.setText( tempcount+"阶");
        gheight=10+richLabel.getHeight();
		if (180+openSeal*20+ openQlSeal * 20 >gheight) {
			gheight=180+openSeal*20+ openQlSeal * 20;;
		}
		gheight+=30;
		sizeW=(pets[0]!=0||pets[1]!=0||pets[2]!=0||pets[3]!=0||pets[4]!=0)?2:1;
        pets[0]+=Integer.parseInt(pet.getGold())/sizeW;
        pets[1]+=Integer.parseInt(pet.getWood())/sizeW;
        pets[2]+=Integer.parseInt(pet.getSoil())/sizeW;
        pets[3]+=Integer.parseInt(pet.getWater())/sizeW;
        pets[4]+=Integer.parseInt(pet.getFire())/sizeW;
		labFive[0].setText("金:"+pets[0]);
		labFive[1].setText("木:"+pets[1]);
		labFive[2].setText("土:"+pets[2]);
		labFive[3].setText("水:"+pets[3]);
		labFive[4].setText("火:"+pets[4]);
		for (int i = 0; i < 5; i++) {
			labFive[i].setBounds(130+i*52, gheight-20, 52, 30);
		}
		gheight+=15;
		gheight += 20;
        return gheight;
    }
    private ImageIcon petskillIcon(String skillid){return CutButtonImage.getImage("img/skill/wxs_"+skillid+".png", 20, 20);}
	public int getGheight() {
		return gheight;
	}
	/**根据觉醒技返回技能*/
	public static String JX(String jx1,String jx2,String jx3){
	    if (jx1==null||jx2==null||jx3==null) {return null;}
	    for (int i = 0; i < 3; i++) {
			String x=i==0?jx1:i==1?jx2:jx3;
		    int s1=x.indexOf("觉醒技");
		    if (s1==-1) {return null;}
		    x=x.substring(s1);
		    int s2=x.indexOf("|");
		    if (s2!=-1) {x=x.substring(0, s2);}
		    if (i==0) {jx1=x;}
		    else if (i==1) {jx2=x;}
		    else {jx3=x;}
		}
	    String[] jxs1=jx1.split("\\&");
	    String[] jxs2=jx2.split("\\&");
	    String[] jxs3=jx3.split("\\&");
	    if (!jxs1[1].equals(jxs2[1])||!jxs1[1].equals(jxs3[1])) {return null;}
	    Skill skill=UserMessUntil.getSkillId(jxs1[1]);
	    double sld=PetEquipmentJpanel.averageMath(jxs1[2], jxs2[2], jxs3[2]).doubleValue();
	    return skill.getSkillname()+"("+sld+")";
	}
}
