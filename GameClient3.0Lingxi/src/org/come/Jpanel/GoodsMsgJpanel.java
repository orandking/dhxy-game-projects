package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.math.BigDecimal;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.tool.image.ImageMixDeal;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import org.come.bean.ImgZoom;
import org.come.bean.PayvipBean;
import org.come.bean.RoleSuitBean;
import org.come.bean.RoleTxBean;
import org.come.bean.Skill;
import org.come.entity.Goodstable;
import org.come.model.Eshop;
import org.come.model.Shop;
import org.come.starcard.JpanelStarCardMain;
import org.come.summonequip.JframeSummonEquipMain;
import org.come.summonequip.JpanelSummonEquipMain;
import org.come.until.AccessSuitMsgUntil;
import org.come.until.AnalysisString;
import org.come.until.Arith;
import org.come.until.CutButtonImage;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.Goodtype;
import org.come.until.UserMessUntil;
import org.wing.panel.WingMainFrame;
import org.wing.panel.WingMainPanel;

import com.tool.btn.BaptizeBtn;
import com.tool.role.RoleProperty;
import com.tool.tcpimg.ChatBox;
import com.tool.tcpimg.UIUtils;

//TODO 道具展示面板，文字描述
public class GoodsMsgJpanel extends JPanel {

	private int gwidth;// 面板的宽度
	private int gheight;// 面板的高度
	private JLabel labgoodsimg;// 物品的图像

	public GoodsMsgJpanel(int gwidth, int gheight) {
		// 键盘监听
		this.gwidth = gwidth;
		this.gheight = gheight;

		this.setPreferredSize(new Dimension(gwidth, gheight));
		this.setLayout(null);
		this.setBackground(new Color(0, 0, 0, 0));
		
		labgoodsimg = new JLabel();
		labgoodsimg.setBounds(5, 15, 120, 120);
		this.add(labgoodsimg);

		box = new ChatBox();
	}
	private ChatBox box;//展示数据
	private boolean jy = false;
	private int lock = 0;
	private long type = 0;   //物品类型
	private long code = 0;	//物品编号
	
	private ImageIcon shenbing = new ImageIcon("img/background/5.png");
	private ImageIcon xianqi = new ImageIcon("img/background/7.png");
	private ImageIcon logo = new ImageIcon("inkImg/天启部落(3).png");
	private ImageIcon jyimg = new ImageIcon("resource/mouse/禁交易.png");
	private ImageIcon icon = new ImageIcon("img/xy2uiimg/goodorpet_lock.png");
	private ImgZoom imgZoom = CutButtonImage.cuts("inkImg/background/S144.png", 14, 7, true);

    private ImageIcon Ding = new ImageIcon("inkImg/background/bukejiaoyi.png");
    private ImageIcon Dingzhi = new ImageIcon("inkImg/background/bukexilian.png");
    private ImageIcon shenqi= new ImageIcon("inkimg/background/dingzhishenqi.png");
    private ImageIcon shanggu =new ImageIcon("inkImg/background/shenqi.png");
    static Sprite tcp = SpriteFactory.VloadSprite("resource/mouse/特效/兜率.tcp", null);//特效路径
    static Sprite tcp1 = SpriteFactory.VloadSprite("resource/mouse/特效/皇道.tcp", null);//特效路径
    static Sprite tcp2 = SpriteFactory.VloadSprite("resource/mouse/特效/神木.tcp", null);//特效路径
    static Sprite tcp3= SpriteFactory.VloadSprite("resource/mouse/特效/文殊.tcp", null);//特效路径
    static Sprite tcp4 = SpriteFactory.VloadSprite("resource/mouse/特效/紫霄.tcp", null);//特效路径
    static Sprite tcp5 = SpriteFactory.VloadSprite("resource/mouse/特效/皇1道.tcp", null);//特效路径
    static Sprite tcp6 = SpriteFactory.VloadSprite("resource/mouse/特效/逐日.tcp", null);//特效路径
    static Sprite tcp7 = SpriteFactory.VloadSprite("resource/mouse/特效/星宿.tcp", null);//特效路径
    static Sprite tcp8 = SpriteFactory.VloadSprite("resource/mouse/特效/地藏.tcp", null);//特效路径
    static Sprite tcp9 = SpriteFactory.VloadSprite("resource/mouse/特效/北冥.tcp", null);//特效路径
    static Sprite tcp10= SpriteFactory.VloadSprite("resource/mouse/特效/伏羲.tcp", null);//特效路径
    static Sprite tcp11 = SpriteFactory.VloadSprite("resource/mouse/特效/火.tcp", null);//特效路径
    static Sprite tcp12 = SpriteFactory.VloadSprite("resource/mouse/特效/镜子.tcp", null);//特效路径
    static Sprite tcp13 = SpriteFactory.VloadSprite("resource/mouse/特效/太阴.tcp", null);//特效路径
    static Sprite tcp14 = SpriteFactory.VloadSprite("resource/mouse/特效/xczg.tcp", null);//特效路径
    static Sprite tcp15 = SpriteFactory.VloadSprite("resource/mouse/特效/星辰之光.tcp", null);//特效路径

	@Override
	public void paint(Graphics g) {
        tcp.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp1.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp2.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp3.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp4.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp5.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp6.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp7.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp8.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp9.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp10.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp11.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp12.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp13.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp14.updateToTime(ImageMixDeal.userimg.getTime(), 0);
        tcp15.updateToTime(ImageMixDeal.userimg.getTime(), 0);

		imgZoom.draw(g);
		Graphics g22 = g.create(125, 10, 255, gheight - 10);
		box.paint(g22);
		g22.dispose();
		if (jy){
			g.drawImage(jyimg.getImage(), gwidth - 49, 0, jyimg.getIconWidth(), jyimg.getIconHeight(), this);
		}
		// 神兵
		if (type == 6500 || type == 6900 || type == 6601 || type == 6600
				|| type == 6701 || type == 6700 || type == 6900 || type == 6800) {
			g.drawImage(shenbing.getImage(), 10, 10, shenbing.getIconWidth(), shenbing.getIconHeight(), this);
			if (code != 0) {
				g.setColor(UIUtils.COLOR_SBCode);
				g.drawString("编号  "+code/1000, 20, gheight - 20);
			}
		}
		// 仙器
		if (type >= 7000 && type <= 7004) {
			g.drawImage(xianqi.getImage(), 10, 10, xianqi.getIconWidth(), xianqi.getIconHeight(), this);
			if (code != 0) {
				g.setColor(UIUtils.COLOR_SBCode);
				g.drawString("编号  "+code/1000, 20, gheight - 20);
			}
		}
        g.setColor(UIUtils.COLOR_SBCode);
		//物品背景广告 313611232
//        g.drawString("| 天 |", 10, gheight - 110);
//        g.drawString("| 启 |", 10, gheight - 90);
//        g.drawString("| 部 |", 10, gheight - 70);
//        g.drawString("| 落 |", 10, gheight - 50);
        g.drawImage(logo.getImage(), gwidth-205, gheight - 225, 400, 400, this);

//        if (type==929) {//祥云流带
//            tcp3.draw(g, 70, 75);
//            tcp11.draw(g,20,150);
//            g.setFont(UIUtils.TEXT_FONT1);
//            g.setColor(UIUtils.COLOR_FightingRound);
//            g.drawString("神饰类:琉璃", 10, gheight - 7);
//            g.drawImage(shanggu.getImage(),270,gheight - 45,86,42,this);
//        }
//        if (type==928) {//翠玉扳指
//            tcp.draw(g, 70, 75);
//            tcp11.draw(g,20,150);
//            g.setFont(UIUtils.TEXT_FONT1);
//            g.setColor(UIUtils.COLOR_FightingRound);
//            g.drawString("神饰类:琉璃", 35, gheight - 7);
//            g.drawImage(shanggu.getImage(),270,gheight - 45,86,42,this);
//        }
//        if (type==931) {//伽蓝碎雨
//            tcp.draw(g, 70, 75);
//            //tcp11.draw(g,20,150);
//            g.setFont(UIUtils.TEXT_FONT1);
//            g.setColor(UIUtils.COLOR_FightingRound);
//            g.drawString("神饰类:琉璃", 10, gheight - 7);
//            g.drawImage(shanggu.getImage(),270,gheight - 45,86,42,this);
//            if (code != 0) {
//                g.setFont(UIUtils.TEXT_FONT1);
//                g.setColor(UIUtils.COLOR_PERSONAL);
//                g.drawString("编号  "+"2895"+"@"+code/1000, 140, gheight - 7);
//            }
//        }
//        if (type==927) {//琅邪梦断
//            tcp.draw(g, 70, 75);
//            tcp11.draw(g,20,150);
//            g.setFont(UIUtils.TEXT_FONT1);
//            g.setColor(UIUtils.COLOR_FightingRound);
//            g.drawString("神饰类:琉璃", 35, gheight - 7);
//            g.drawImage(shanggu.getImage(),270,gheight - 45,86,42,this);
//        }
//        if (type==930) {//流火披风
//            tcp.draw(g, 70, 75);
//            tcp11.draw(g,20,150);
//            g.setFont(UIUtils.TEXT_FONT1);
//            g.setColor(UIUtils.COLOR_FightingRound);
//            g.drawString("神饰类:琉璃", 35, gheight - 7);
//            g.drawImage(shanggu.getImage(),270,gheight - 45,86,42,this);
//        }
//        if (type == 923) {//星辰之光
//            tcp14.draw(g, 60, 140);
//        }
		if (lock == 1){
			g.drawImage(icon.getImage(), 335, 15, 10, 12, this);
		}
		super.paint(g);
	}
	/**颜色替换*/
	public String upColor(StringBuffer buffer,String color1,String color2){
		if (color1==null||!color2.equals(color1)) {
			buffer.append(color2);
			return color2;
		}else {
			return color1;	
		}
	}
	/**炼化属性展示处理*/
	public String showEw0(StringBuffer buffer,String value,long type) {
		String xz=null;
		String color=null;
		boolean is=Goodtype.GodEquipment_God(type)||Goodtype.GodEquipment_xian(type);
		String[] v = value.split("&");
		for (int i = 1; i < v.length; i++) {
			if (v[i].startsWith("星阵属性")) {xz=v[i];continue;}
			String[] vs = v[i].split("=");
			if (buffer.length()!=0) {buffer.append("#r");}
			if (vs[0].equals("特技")) {
				color=upColor(buffer, color, "#c868090");
				buffer.append("特技");
				for (int j = 1; j < vs.length; j++) {
					Skill skill = UserMessUntil.getSkillId(vs[j]);
					if (skill != null) {
						if (buffer.length()!=0) {buffer.append("#r");}
						buffer.append(skill.getSkillname());
						buffer.append(":");
						buffer.append(skill.getRemark());
					}
				}
			} else if (vs[0].endsWith("等级")) {
				color=upColor(buffer, color, "#c00CD00");
				buffer.append(vs[0]);
				buffer.append(" ");
				buffer.append(vs[1]);
				buffer.append("级");
			} else if (vs[0].equals("资质")) {
				color=upColor(buffer, color, "#cFFFFFF");
				buffer.append("【神通】");
				buffer.append(vs[0]);
				buffer.append(" ");
				buffer.append(vs[1]);
				buffer.append("/100");
			} else {
				color=upColor(buffer, color, is?"#c00EAFF":"#c00CD00");
				buffer.append(vs[0]);
				buffer.append(" ");
				buffer.append(zffh(vs[1]));
				buffer.append(tianjia(vs[0]));
			}
		}
		return xz;
	}
	/**炼器属性*/
	public void showEw1(StringBuffer buffer, String value){
        String[] v = value.split("&");
        if(buffer.length()!=0){buffer.append("#r");}
        String color = upColor(buffer, null, "#W");
        buffer.append("【炼器】");
        color = upColor(buffer, color, "#c00EAFF");
        buffer.append("开光次数 ");
        buffer.append(v[1]);
        for (int i = 2; i < v.length; i++) {
            String[] vs = v[i].split("=");
            if(buffer.length()!=0){buffer.append("#r");}
            color = upColor(buffer, color, "#c00CD00");
            buffer.append(vs[0]);
            buffer.append(" ");
            buffer.append(zffh(vs[1]));
            buffer.append(tianjia(vs[0]));
        }
	}
	/**神兵属性*/
	public void showEw2(StringBuffer buffer, String value){
        String color = null;
        String[] v = value.split("&");
        for (int i = 1; i < v.length; i++) {
            String[] vs = v[i].split("=");
            if(buffer.length()!=0){buffer.append("#r");}
            color = upColor(buffer, color, "#cBE9786");
            buffer.append(vs[0]);
            buffer.append(" ");
            buffer.append(zffh(vs[1]));
            buffer.append(tianjia(vs[0]));
        }
        return;
    
	}
	/**套装属性*/
	public void showEw3(StringBuffer buffer, String value){
	    if(buffer.length()!=0){buffer.append("#r");}
	    String color = upColor(buffer, null, "#c00ffff");
	    buffer.append("【套装属性】");
        String[] v = value.split("&");
        for (int i = 4; i < v.length; i++) {
            String[] vs = v[i].split("=");
            if(buffer.length()!=0){buffer.append("#r");}
            color = upColor(buffer, color, "#c00CD00");
            buffer.append(vs[0]);
            buffer.append(" ");
            buffer.append(zffh(vs[1]));
            buffer.append(tianjia(vs[0]));
        }
        if(buffer.length()!=0){buffer.append("#r");}
        color = upColor(buffer, null, "#c00ffff");
        buffer.append("【套装品质:");
        buffer.append(v[3]);
        buffer.append("】");
        int suitId = Integer.parseInt(v[1]);
        RoleSuitBean suit = UserMessUntil.getSuit(suitId);
        if (suit != null) {
            int sum = RoleProperty.getRoleProperty().getSuitSum(v[1]);
            String[] vs = suit.getHaveSkill().split("\\|");
            for (int i = 0; i < vs.length; i++) {
                String[] vss = vs[i].split("-");
                int maxsum = Integer.parseInt(vss[0]);
                Skill skill = UserMessUntil.getSkillId(vss[1]);
                if (skill != null) {
                    if(buffer.length()!=0){buffer.append("#r");}
                    if (sum >= maxsum) {
                        color = upColor(buffer, null, "#c00CD00");
                        buffer.append("[");
                        buffer.append(maxsum);
                    } else {
                        color = upColor(buffer, null, "#c807876");
                        buffer.append("[");
                        buffer.append(sum);
                    }
                    buffer.append("/");
                    buffer.append(maxsum);
                    buffer.append("]");
                    buffer.append(skill.getSkillname());
                }
            }
        }
	}
	
	/**宝石属性*/
	public void showEw4(StringBuffer buffer, String value){
        if(buffer.length()!=0){buffer.append("#r");}
	    String color = upColor(buffer, null, "#c00ffff");
	    buffer.append("【宝石镶嵌】");
        String[] v = value.split("&");
        for (int i = 1; i < v.length; i++) {
            Goodstable good = GoodsListFromServerUntil.fushis.get(new BigDecimal(v[i]));
            if (good != null) {
                if(buffer.length()!=0){buffer.append("#r");}
                color = upColor(buffer, null, "#cEA5700");
                buffer.append(good.getGoodsname());
                String[] bs = good.getValue().split("\\|");
                buffer.append(" ");
                buffer.append(bs[0].split("=")[1]);
                buffer.append("级 ");
                bs = bs[1].split("=");
                buffer.append(bs[0]);
                buffer.append(" ");
                buffer.append(zffh(bs[1]) + tianjia(bs[1]));
            }
        }
	}
	
	/**觉醒技展示处理*/
	public void showEw5(StringBuffer buffer,String value) {
	    String[] split = value.split("&");
	    Skill skill = UserMessUntil.getSkillId(split[1]);
        if (buffer.length()!=0) {buffer.append("#r");}//觉醒技
        long lvl = JpanelSummonEquipMain.expChangeLevel(Long.parseLong(split[3]));
	    String color=upColor(buffer, null, "#cFFFF00");
	    buffer.append("【觉醒技】 ");
	    buffer.append(skill.getSkillname());
	    buffer.append("(");
	    buffer.append(split[2]);
	    buffer.append(")");
	    if (buffer.length()!=0) {buffer.append("#r");}//觉醒技等级
	    color = upColor(buffer, color, "#cFFFFFF");
	    buffer.append("【觉醒技等级】 ");
	    buffer.append(lvl);
	    if (buffer.length()!=0) {buffer.append("#r");}//类型
	    color = upColor(buffer, color, "#cFFFFFF");
	    buffer.append("【类型】 通用");
	    if (buffer.length()!=0) {buffer.append("#r");}//技能介绍
	    color = upColor(buffer, color, "#c00FF00");
	    buffer.append(SummonSkillRemark(skill.getRemark(), skill, split[2], lvl + ""));
	    if (buffer.length()!=0) {buffer.append("#r");}//简介
	    color = upColor(buffer, color, "#cC5C583");
	    buffer.append("铃、环、甲觉醒三合一，觉醒技方可生效");
	    
	}
	/**五行属性展示处理*/
	public void showEw6(StringBuffer buffer,String value,String xz) {
        if (buffer.length()!=0) {buffer.append("#r");}
		String color=upColor(buffer, null, "#cFFFFFF");
		buffer.append("【五行】");
		String[] v = value.split("&");
		String[] starArray = xz!=null?xz.split("="):null;
		double num = 0;
		for (int i = 1; i < v.length; i++) {
			String[] vs = v[i].split("=");
			if (buffer.length()!=0) {buffer.append("#r");}
			color=upColor(buffer, color, "#cFFFF00");
			buffer.append(vs[0]);
			buffer.append(" ");
			buffer.append(vs[1]);
			buffer.append("/100");
			if (starArray!=null) {
				num += JpanelStarCardMain.fiveElementRestrainCreate(starArray[2], vs[0], vs[1]);	
			}
        }
		if (starArray!=null) {
			if (buffer.length()!=0) {buffer.append("#r");}
			color=upColor(buffer, color, "#c4ADEDD");
			buffer.append("五行加成星阵之力 ");
			buffer.append(String.format("%.1f", num));
			buffer.append("%");
			if (buffer.length()!=0) {buffer.append("#r");}
			buffer.append("【星阵】");
			if (buffer.length()!=0) {buffer.append("#r");}
			buffer.append(starArray[1]);
			buffer.append("(");
			buffer.append(starArray[2]);
			buffer.append(")");
			if (isStarArrayName(starArray[1])) {
				buffer.append("#r#cFFFFFF赤帝宫 #c00FF00"+starArray[3]);
				buffer.append("#r#cFFFFFF青帝宫 #c00FF00"+starArray[4]);
				buffer.append("#r#cFFFFFF黄帝宫 #c00FF00"+starArray[5]);
				buffer.append("#r#cFFFFFF白帝宫 #c00FF00"+starArray[6]);
				buffer.append("#r#cFFFFFF黑帝宫 #c00FF00"+starArray[7]);
				color=null;
			}
			buffer.append("#r#c00FF00"+getStarArrayAttribute(starArray[1]));
		}else {
			buffer.append("#r#c4ADEDD无星阵，五行暂不生效");
		}
	}
	/**星卡属性展示*/
	public void showStarCard(String value) {
		if (value==null||value.equals("")) {return;}
		String color=null;
		StringBuffer buffer=new StringBuffer();
		String[] v = value.split("\\|");
		if (buffer.length()!=0) {buffer.append("#r");}//等级
		color=upColor(buffer, color, "#cFFFFFF");
		buffer.append("【等级】 ");
		buffer.append(v[0].substring(3));
		if (buffer.length()!=0) {buffer.append("#r");}//神力
		color=upColor(buffer, color, "#cFFFFFF");
		buffer.append("【神力】 ");
		color=upColor(buffer, color, "#cFFFF00");
		buffer.append(v[1].substring(3));
		buffer.append("/");
		buffer.append(Integer.parseInt(v[0].split("=")[1].split("/")[0])*200);
		if (buffer.length()!=0) {buffer.append("#r");}//战力
		color=upColor(buffer, color, "#cFFFFFF");
		buffer.append("【战力】 ");
		color=upColor(buffer, color, "#cFFFF00");
		buffer.append(v[2].substring(3));
		String xz=null;
		for (int i = 3; i < v.length; i++) {
			if (v[i].startsWith(BaptizeBtn.Extras[0])) {// 炼化
				xz=showEw0(buffer, v[i], 520);
			}else if (v[i].startsWith(BaptizeBtn.Extras[6])) {
				showEw6(buffer, v[i],xz);
			}
		}
		box.addText(buffer.toString(), 235, UIUtils.TEXT_FONT1);//物品描述
	}
	/**展示翅膀属性*/
    public void showWing(String value){
//      品质=神迹|星级=15|经验=4000000|颜色=无|根骨=58|力量=39|灵性=46|敏捷=61|炼化属性&强力克水=22.6&强力克水=27.4&忽视抗风=7.7&忽视抗风=9.1
        if (value==null||value.equals("")) {return;}
        String color=null;
        StringBuffer buffer=new StringBuffer();
        String[] v = value.split("\\|");
        if (buffer.length()!=0) {buffer.append("#r");}//品质
        color = upColor(buffer, color, "#cFFFFFF");
        buffer.append("【品质】");
        String quality = v[0].substring(3);
        color = upColor(buffer, color, WingMainPanel.getQualityColorOx(quality));
        buffer.append(quality);
        if (buffer.length()!=0) {buffer.append("#r");}//星级
        color = upColor(buffer, color, "#cFFFFFF");
        buffer.append("【星级】");
        color = upColor(buffer, color, "#cFFFF00");
        String starLvl = v[1].substring(3);
        buffer.append(starLvl);
        buffer.append("/15");
        if (buffer.length()!=0) {buffer.append("#r");}//等级
        color = upColor(buffer, color, "#cFFFFFF");
        buffer.append("【等级】");
        String exp = v[2].substring(3);
        buffer.append(WingMainPanel.getWingLevel(exp));
        if (buffer.length()!=0) {buffer.append("#r");}//经验
        color = upColor(buffer, color, "#cFFFFFF");
        buffer.append("【经验】");
        buffer.append(exp);
        if (buffer.length()!=0) {buffer.append("#r");}//颜色
        color = upColor(buffer, color, "#cFFFFFF");
        buffer.append("【颜色】");
        buffer.append(v[3].substring(3));
        int parseIntStar = Integer.parseInt(starLvl);
        for (int i = 4; i < v.length; i++) {
            if(v[i].startsWith("力量") || v[i].startsWith("灵性") || v[i].startsWith("根骨") || v[i].startsWith("敏捷")){//四维属性
                String[] basics = v[i].split("=");
                if (buffer.length()!=0) {buffer.append("#r");}
                color = upColor(buffer, color, "#cCDCA6D");
                buffer.append(basics[0]);
                buffer.append(" ");
                buffer.append(WingMainFrame.getWingMainFrame().getWingMainPanel().getUpStarData(basics[1], parseIntStar, quality));
                color = upColor(buffer, color, "#cFFFFFF");
                buffer.append("(");
                buffer.append(basics[1]);
                buffer.append(")");
            }else if(v[i].startsWith(BaptizeBtn.Extras[0])){//炼化属性
                showEw0(buffer, v[i], 8888); 
            }
        }
        box.addText(buffer.toString(), 235, UIUtils.TEXT_FONT1);
    }
    
    /** 召唤兽装备*/
    public void showSummonEquip(String value,long type){
        if (value==null||value.equals("")) {return;}
        String color=null;
        StringBuffer buffer=new StringBuffer();
        String[] v = value.split("\\|");
        if(v.length==1)return;
        if (buffer.length()!=0) {buffer.append("#r");}//等级
        color = upColor(buffer, color, "#cFFFFFF");
        buffer.append("【等级】 ");
        buffer.append(v[0].substring(3));
        if (buffer.length()!=0) {buffer.append("#r");}//装备部位
        color = upColor(buffer, color, "#cFFFFFF");
        buffer.append("【装备部位】 ");
        buffer.append(v[1].substring(5));
        if (buffer.length()!=0) {buffer.append("#r");}//等级需求
        color = upColor(buffer, color, "#cFFFFFF");
        buffer.append("【等级需求】 ");
        buffer.append(v[2].substring(5));
        int i;
        for (i = 3; i < v.length; i++) {
            if(v[i].startsWith("品质")){
                break;
            }else{//黄字属性
                if (buffer.length()!=0) {buffer.append("#r");}
                color = upColor(buffer, color, "#cFFFFFF");
                String[] basics = v[i].split("=");
                buffer.append("【");
                buffer.append(basics[0]);
                buffer.append("】 ");
                buffer.append(basics[1]);
            }
        }
        if (buffer.length()!=0) {buffer.append("#r");}//品质
        color = upColor(buffer, color, "#cFFFFFF");
        buffer.append("【品质】 ");
        buffer.append(v[i].substring(3));
        buffer.append("/100");
        if (buffer.length()!=0) {buffer.append("#r");}//通灵
        color = upColor(buffer, color, "#cFFFFFF");
        buffer.append("【通灵】 ");
        int level = Integer.parseInt(v[0].substring(3));
        buffer.append(v[i+1].substring(3));
        buffer.append("/");
        buffer.append(level * 1000);
        boolean is = true; 
        for (int j = i+2; j < v.length; j++) {
            if(v[j].startsWith(BaptizeBtn.Extras[0])){
                showEw0(buffer, v[j], type);
            }else if(v[j].startsWith(BaptizeBtn.Extras[5])){
                is = false;
                showEw5(buffer, v[j]);
            }
        }
        if(is){
            if (buffer.length()!=0) {buffer.append("#r");}//未开通觉醒技
            color = upColor(buffer, color, "#c00FDF1");
            buffer.append("未开启觉醒(开启铃、环、甲之觉醒，可领悟觉醒技)");
        }
        box.addText(buffer.toString(), 235, UIUtils.TEXT_FONT1);
    }

    /** 伙伴装备属性展示*/
    public void showPalEquip(String value, long type){
//        等级=6|等级要求=140|性别要求=1|品质=黄金|加强三尸虫=6600|加强三尸虫回血程度=90|契合度=10000/10000|炼化属性&加三尸=622.8&加三尸=673.4&加三尸=613.0
        if (value==null||value.equals("")) {return;}
        String color=null;
        StringBuffer buffer=new StringBuffer();
        String[] v = value.split("\\|");
        int i = 0;
        if(buffer.length()!=0){buffer.append("#r");}//等级
        color = upColor(buffer, color, "#cFFFFFF");
        buffer.append("【等级】 ");
        buffer.append(v[i].substring(3));
        i++;
        if(buffer.length()!=0){buffer.append("#r");}//等级要求
        color = upColor(buffer, color, "#cFFFFFF");
        buffer.append("【等级要求】 ");
        buffer.append(v[i].substring(5));
        i++;
        if(v[i].startsWith("性别")){
            if(buffer.length()!=0){buffer.append("#r");}//性别要求
            color = upColor(buffer, color, "#c1E90FF");
            buffer.append("【性别要求】 ");
            String sex = v[i].substring(5);
            buffer.append((sex.equals("1") ? "男":sex.equals("0") ? "女":"全部性别"));
            i++;
        }
        if(buffer.length()!=0){buffer.append("#r");}//品质
        color = upColor(buffer, color, "#c1E90FF");
        buffer.append("【品质】 ");
        buffer.append(v[i].substring(3));
        i++;
        for (; i < v.length; i++) {
            if(v[i].startsWith("契合度")){
                break;
            }else{
                if(buffer.length()!=0){buffer.append("#r");}
                String[] split = v[i].split("=");
                color = upColor(buffer, color, "#cDEDE9E");
                buffer.append(split[0]);
                buffer.append(zffh(split[1]));
                buffer.append(tianjia(split[0]));
            }
        }
        if(buffer.length()!=0){buffer.append("#r");}//契合度
        color = upColor(buffer, color, "#cDEDE9E");
        buffer.append("契合度 ");
        buffer.append(v[i].substring(4));
        for (int j = i+1; j < v.length; j++) {
            showEw0(buffer, v[j], type);//炼化属性
        }
        box.addText(buffer.toString(), 235, UIUtils.TEXT_FONT1);
    }
    /**展示人类装备*/
    public void showEquipment(String value, long type, Integer qhv){
//        力量要求 根骨要求 敏捷要求 灵性要求  等级要求 等级 阶数 性别要求 装备角色  不是基础属性
        if (value==null||value.equals("")) {return;}
        String color=null;
        StringBuffer buffer=new StringBuffer();
        String[] v = value.split("\\|");
        String xz = null;
        for (int i = 0; i < v.length; i++) {
            if(v[i].startsWith(BaptizeBtn.Extras[0])){//炼化属性
                xz = showEw0(buffer, v[i], type);
            }else if(v[i].startsWith(BaptizeBtn.Extras[1])){//"炼器属性"
                showEw1(buffer, v[i]);
            }else if(v[i].startsWith(BaptizeBtn.Extras[2])){//"神兵属性"
                showEw2(buffer, v[i]);
            }else if(v[i].startsWith(BaptizeBtn.Extras[3])){//"套装属性"
                showEw3(buffer, v[i]);
            }else if(v[i].startsWith(BaptizeBtn.Extras[4])){//"宝石属性"
                showEw4(buffer, v[i]);
            }else if(v[i].startsWith(BaptizeBtn.Extras[5])){//"觉醒技"
                showEw5(buffer, v[i]);
            }else if(v[i].startsWith(BaptizeBtn.Extras[6])){//"五行属性"
                showEw6(buffer, v[i], xz);
            }else if(v[i].startsWith("炼化转移次数")||v[i].startsWith("炼器转移次数")){//属性转移 313611232
                showEw7(buffer, v[i]);
            }else{
                String[] zhi = v[i].split("=");
                if(buffer.length()!=0){buffer.append("#r");}
                if (zhi[0].equals("装备角色") || zhi[0].equals("等级") || zhi[0].equals("最高携带等级") || zhi[0].equals("装备等级") || zhi[0].equals("阶数") || zhi[0].equals("等级要求") || zhi[0].equals("力量要求") || zhi[0].equals("灵性要求") || zhi[0].equals("根骨要求") || zhi[0].equals("敏捷要求") || zhi[0].equals("套装品质")) {
                    color = upColor(buffer, color, "#cFFFFFF");
                    buffer.append("【");
                    buffer.append(zhi[0]);
                    buffer.append("】");
                    buffer.append(zhi[1]);
                } else if (zhi[0].equals("装备部位")) {
                    String part = AccessSuitMsgUntil.returnPartsName(zhi[1]);
                    if (part != null) {zhi[1] = part;}
                    color = upColor(buffer, color, "#cFFFFFF");
                    buffer.append("【装备部位】");
                    buffer.append(zhi[1]);
                } else if (zhi[0].equals("性别要求") || zhi[0].equals("性别")) {
                    color = upColor(buffer, color, "#cFFFFFF");
                    buffer.append("【性别要求】");
                    buffer.append(zhi[1].equals("1")?"男":zhi[1].equals("0")?"女":"全部性别");
                } else if (zhi[0].equals("耐久")) {
                    color = upColor(buffer, color, "#cFFFF33");
                    buffer.append("耐久:#G");
                    buffer.append(zhi[1].split(",")[0]);
                } else if (zhi[0].equals("培养")) {
                        color = upColor(buffer, color, "#cFFFF33");
                        buffer.append("培养: #G");
                        buffer.append(zhi[1]);
                }else if (zhi[0].equals("#G描述")) { //装备描述313611232
                    buffer.append("#G【描述】:");
                    buffer.append(zhi[1]);
                } else {
                    if (zhi.length > 1) {
	                    if (!zhi[0].equals("标签") && !zhi[0].equals("值")) {
	                    	color = upColor(buffer, color, "#cDEDE9E");
	                        buffer.append(zhi[0]);
	                        buffer.append(" ");
                            String shuxzhi = zhi[1];
                            if(qhv != null && qhv>0){//宝石镶嵌优化    将属性合并到黄字里
                                String ewzhi = String.format("%.1f", RoleProperty.getQHGemXS(qhv) / 100 * Double.parseDouble(zhi[1]));
                                shuxzhi=Double.valueOf(shuxzhi)+Double.valueOf(ewzhi)+"";
                            }
                            buffer.append(zffh(shuxzhi));
	                        buffer.append(tianjia(zhi[0]));
//	                        if(qhv != null && qhv>0){//宝石镶嵌优化    注释
//	                            color = upColor(buffer, color, "#G");
//	                            buffer.append(" ");
//	                            buffer.append("(");
//	                            buffer.append("+");
//	                            buffer.append(String.format("%.1f", RoleProperty.getQHGemXS(qhv)/100*Double.parseDouble(zhi[1])));
//	                            buffer.append(")");
//	                        }
	                    }
                    }
                }
            }
        }
        box.addText(buffer.toString(), 235, UIUtils.TEXT_FONT1);
    }
    
    /**展示其他Goodstable*/
    public void showOther(String value,long type){
      if (value==null||value.equals("")) {return;}
      String color=null;
      StringBuffer buffer=new StringBuffer();
      String[] v = value.split("\\|");
      String xz = null;
      for (int i = 0; i < v.length; i++) {
          if(v[i].startsWith(BaptizeBtn.Extras[0])){//炼化属性
              xz = showEw0(buffer, v[i], type);
          }else if(v[i].startsWith(BaptizeBtn.Extras[1])){//"炼器属性"
              showEw1(buffer, v[i]);
          }else if(v[i].startsWith(BaptizeBtn.Extras[2])){//"神兵属性"
              showEw2(buffer, v[i]);
          }else if(v[i].startsWith(BaptizeBtn.Extras[3])){//"套装属性"
              showEw3(buffer, v[i]);
          }else if(v[i].startsWith(BaptizeBtn.Extras[4])){//"宝石属性"
              showEw4(buffer, v[i]);
          }else if(v[i].startsWith(BaptizeBtn.Extras[5])){//"觉醒技"
              showEw5(buffer, v[i]);
          }else if(v[i].startsWith(BaptizeBtn.Extras[6])){//"五行属性"
              showEw6(buffer, v[i], xz);
          }else{
              String[] zhi = v[i].split("=");
              if(buffer.length()!=0){buffer.append("#r");}
              if (zhi[0].equals("装备角色") || zhi[0].equals("等级") || zhi[0].equals("装备等级") || zhi[0].equals("阶数") || zhi[0].equals("等级要求") || zhi[0].equals("力量要求") || zhi[0].equals("灵性要求") || zhi[0].equals("根骨要求") || zhi[0].equals("敏捷要求") || zhi[0].equals("套装品质")) {
                  color = upColor(buffer, color, "#cFFFFFF");
                  buffer.append("【");
                  buffer.append(zhi[0]);
                  buffer.append("】");
                  buffer.append(zhi[1]);
              } else if (zhi[0].equals("装备部位")) {
                  String part = AccessSuitMsgUntil.returnPartsName(zhi[1]);
                  if (part != null) {zhi[1] = part;}
                  color = upColor(buffer, color, "#cFFFFFF");
                  buffer.append("【装备部位】");
                  buffer.append(zhi[1]);
              } else if (zhi[0].equals("性别要求") || zhi[0].equals("性别")) {
                  color = upColor(buffer, color, "#cFFFFFF");
                  buffer.append("【性别要求】");
                  buffer.append(zhi[1].equals("1")?"男":zhi[1].equals("0")?"女":"全部性别");
              } else if (zhi[0].equals("HP%") || zhi[0].equals("MP%")) {
            	  color = upColor(buffer, color, "#cFFFFFF");
            	  String label = zhi[0].replaceAll("%", "");
                  buffer.append(label);
                  buffer.append(" ");
                  buffer.append(zffh(zhi[1]));
                  buffer.append("%");
              } else if (zhi[0].equals("HP") || zhi[0].equals("MP") || zhi[0].equals("经验") || zhi[0].equals("亲密") || zhi[0].equals("钱") || zhi[0].equals("点")) {
                  color = upColor(buffer, color, "#cFFFFFF");
                  buffer.append(zhi[0]);
                  buffer.append(" ");
                  buffer.append(zffh(zhi[1]));
              } else if (zhi[0].equals("力量") || zhi[0].equals("灵性") || zhi[0].equals("根骨") || zhi[0].equals("敏捷")) {
                  color = upColor(buffer, color, "#cCCCC99");
                  buffer.append(zhi[0]);
                  buffer.append(" ");
                  buffer.append(zffh(zhi[1]));
              } else if (zhi[0].equals("培养") || zhi[0].equals("品质")) {
                  color = upColor(buffer, color, "#c1E90FF");
                  buffer.append(zhi[0]);
                  buffer.append(" ");
                  buffer.append(zffh(zhi[1]));
              } else if (zhi[0].equals("坐标") || zhi[0].equals("内丹等级")) {
                  color = upColor(buffer, color, "#cFFFF33");
                  buffer.append(zhi[0]);
                  buffer.append(":");
                  buffer.append(zffh(zhi[1]));
              } else if (zhi[0].equals("次数")) {
                  color = upColor(buffer, color, "#cFFFF33");
                  buffer.append(zhi[1]);
              } else if (zhi[0].equals("炼妖次数")) {
                  color = upColor(buffer, color, "#c00BFFF");
                  buffer.append(zhi[0]);
                  buffer.append(" ");
                  buffer.append(zffh(zhi[1]));
              } else if (zhi[0].equals("描述") || zhi[0].equals("名称")) {
                  color = upColor(buffer, color, "#c00BFFF");
                  buffer.append(zhi[1]);
              } else if (zhi[0].equals("传送") || zhi[0].equals("宝图")) {
                  String[] vs = zhi[1].split(",");
                  int x = Integer.parseInt(vs[2]) / 20;
                  int y = Integer.parseInt(vs[3]) / 20;
                  color = upColor(buffer, color, "#cFFFF33");
                  buffer.append("坐标: ");
                  buffer.append(vs[1]);
                  buffer.append("(");
                  buffer.append(x);
                  buffer.append(",");
                  buffer.append(y);
                  buffer.append(")");
              } else if (zhi[0].equals("可用次数")) {
                  color = upColor(buffer, color, "#cFFFF33");
                  buffer.append("还可以使用");
                  buffer.append(zhi[1]);
                  buffer.append("次");
              } else if (zhi[0].equals("技能")) {
                  color = upColor(buffer, color, "#cFFFF33");
                  buffer.append("技能:#G");
                  buffer.append(zhi[1]);
              } else if (zhi[0].equals("技能等级")) {
                  color = upColor(buffer, color, "#cFFFF33");
                  buffer.append("技能等级:#G");
                  buffer.append(zhi[1]);
              } else if (zhi[0].equals("耐久")) {
                  color = upColor(buffer, color, "#cFFFF33");
                  buffer.append("耐久:#G");
                  buffer.append(zhi[1].split(",")[0]);
              } else if (zhi[0].equals("场数")) {
                  buffer.append("");
              } else {
                  if (zhi.length > 1) {
                      if (!zhi[0].equals("召唤兽") && !zhi[0].equals("物品") && !zhi[0].equals("标签") && !zhi[0].equals("值") && !zhi[0].equals("皮肤") && !zhi[0].equals("方向") && !zhi[0].equals("变身卡类") && !zhi[0].equals("lvl") && !zhi[0].equals("刮奖") && !zhi[0].equals("卡类")) {
                          color = upColor(buffer, color, "#cDEDE9E");
                          buffer.append(zhi[0]);
                          buffer.append(" ");
                          buffer.append(zffh(zhi[1]));
                          buffer.append(tianjia(zhi[0]));
                      }
                  }
              }
          }
      }
      box.addText(buffer.toString(), 235, UIUtils.TEXT_FONT1);
    }
	
	/**展示物品*/
	public int showGood(Goodstable good){
		jy=AnalysisString.jiaoyi(good.getQuality());
		type = good.getType();
		code = good.getRgid().longValue();
		lock=good.getGoodlock();
		labgoodsimg.setIcon(GoodsListFromServerUntil.imgpath(good.getSkin()));
		if (good.getQht()!=null&&good.getQht()>0) {
			StringBuffer buffer=new StringBuffer();
			buffer.append("#Y");
			buffer.append(good.getGoodsname());
			buffer.append("#r");
			for (int i = 1; i <= good.getQht(); i++) {//宝石镶嵌优化
				if(good.getQhv()==null||i>good.getQhv()){
                    buffer.append("#880");
                }else {
                    if(i<6){
                        buffer.append("#881");
                    }else if(i<11){
                        buffer.append("#882");
                    }else if(i<16){
                        buffer.append("#883");
                    }else if(i<21){
                        buffer.append("#884");
                    }
                }
			}
			box.removeAddText(buffer.toString(), 235,UIUtils.TEXT_COM_FONT);
		}else {
			box.removeAddText("#Y"+good.getGoodsname(), 235,UIUtils.TEXT_COM_FONT);
		}
		if (good.getInstruction()!=null&&!good.getInstruction().equals("")) {
			box.addText(good.getInstruction(), 235, UIUtils.TEXT_FONT1);//物品描述
		}
		if (!Goodtype.CancelMsg(good.getType())) {//展示属性
			if (good.getType()==520) {//星卡
				showStarCard(good.getValue());
			}else if (good.getType()==8888) {//翅膀
			    showWing(good.getValue());
			}else if (Goodtype.isSummonEquip(good.getType())) {//召唤兽装备
				showSummonEquip(good.getValue(), good.getType());
			}else if (Goodtype.isPalEquip(good.getType())) {//伙伴装备类
			    showPalEquip(good.getValue(), good.getType());
			}else if (Goodtype.EquipmentType(good.getType())!=-1) {//人物装备类
				showEquipment(good.getValue(), good.getType(),good.getQhv());
			}else {//其他类
				showOther(good.getValue(),good.getType());
			}
		}
		if (box.getHeight() < 140) gheight = 160;
		else gheight = box.getHeight() + 20;
		this.setPreferredSize(new Dimension(gwidth, gheight));
		imgZoom.setMiddlew(gwidth - 2 * imgZoom.getEdgew());
		imgZoom.setMiddleh(gheight - 2 * imgZoom.getEdgeh());
		return gheight;
	}

	/**展示Shop属性*/
	public int showShop(Shop shop){
	    jy=false;
        lock=0;
        type = 0;
        labgoodsimg.setIcon(GoodsListFromServerUntil.imgpath(shop.getShopskin()));
        box.removeAddText("#Y"+shop.getShopname(), 255,UIUtils.TEXT_COM_FONT);
        if (shop.getShoptext()!=null&&!shop.getShoptext().equals("")) {
            box.addText(shop.getShoptext(), 235, UIUtils.TEXT_FONT1);//物品描述
        }
        int shoptype = shop.getShoptype();
        if (!Goodtype.CancelMsg(shoptype)) {//展示属性
            showOther(shop.getValue(),shoptype);
        }
	    if (box.getHeight() < 140) gheight = 160;
        else gheight = box.getHeight() + 20;
        this.setPreferredSize(new Dimension(gwidth, gheight));
        imgZoom.setMiddlew(gwidth - 2 * imgZoom.getEdgew());
        imgZoom.setMiddleh(gheight - 2 * imgZoom.getEdgeh());
        return gheight;
	}
	
	/**展示Eshop物品*/
	public int showEshop(Eshop eshop){
	    jy=false;
        lock=0;
        type = 0;
        labgoodsimg.setIcon(GoodsListFromServerUntil.imgpath(eshop.getEshopskin()));
        box.removeAddText("#Y"+eshop.getEshopname(), 235,UIUtils.TEXT_COM_FONT);
        if (eshop.getEshoptext()!=null&&!eshop.getEshoptext().equals("")) {
            box.addText(eshop.getEshoptext(), 235, UIUtils.TEXT_FONT1);//物品描述
        }
        if (box.getHeight() < 140) gheight = 160;
        else gheight = box.getHeight() + 20;
        this.setPreferredSize(new Dimension(gwidth, gheight));
        imgZoom.setMiddlew(gwidth - 2 * imgZoom.getEdgew());
        imgZoom.setMiddleh(gheight - 2 * imgZoom.getEdgeh());
        return gheight;
	}
	/**展示PayvipBean*/
	public int showPayvipBean(PayvipBean payvipBean){
        jy=false;
        lock=0;
        type = 0;
        labgoodsimg.setIcon(GoodsListFromServerUntil.imgpathAdaptive("S"+payvipBean.getGrade(),120,120));
        box.removeAddText("#Y"+"V" + payvipBean.getGrade() + "会员奖励", 235,UIUtils.TEXT_COM_FONT);
        if (payvipBean.getInstructiontext()!=null&&!payvipBean.getInstructiontext().equals("")) {
            box.addText(payvipBean.getInstructiontext(), 235, UIUtils.TEXT_FONT1);//物品描述
        }
        if (box.getHeight() < 140) gheight = 160;
        else gheight = box.getHeight() + 20;
        this.setPreferredSize(new Dimension(gwidth, gheight));
        imgZoom.setMiddlew(gwidth - 2 * imgZoom.getEdgew());
        imgZoom.setMiddleh(gheight - 2 * imgZoom.getEdgeh());
        return gheight;
	}
	public int showRoleTxBean(RoleTxBean roleTxBean){
	    jy=true;
        lock=0;
        type = 0;
        labgoodsimg.setIcon(GoodsListFromServerUntil.imgpath("tx"+roleTxBean.getRdId()));
        box.removeAddText("#Y"+ roleTxBean.getRdName(), 235,UIUtils.TEXT_COM_FONT);
        if (roleTxBean.getRdAsk()!=null&&!roleTxBean.getRdAsk().equals("")) {
            box.addText(roleTxBean.getRdAsk(), 235, UIUtils.TEXT_FONT1);//物品描述
        }
        if (box.getHeight() < 140) gheight = 160;
        else gheight = box.getHeight() + 20;
        this.setPreferredSize(new Dimension(gwidth, gheight));
        imgZoom.setMiddlew(gwidth - 2 * imgZoom.getEdgew());
        imgZoom.setMiddleh(gheight - 2 * imgZoom.getEdgeh());
        return gheight;
	}
	
	//根骨 力量 灵性 敏捷 速度 加速度 sp SP
	//抗 加强 
	//伤害 率 躲闪 狂暴
	/***/
	public int goodmsg(ImageIcon icon, String goodname, String goodtext, String goodvalue, boolean jiaoyi, int goodlock,long type, String gemValue) {
		jy = jiaoyi;
		lock = goodlock;
		labgoodsimg.setIcon(icon);
		box.removemsg();
		box.addText("#Y"+goodname, 235, UIUtils.TEXT_COM_FONT);//物品名称
		if (gemValue!=null) {
			box.addText(gemValue, 235, UIUtils.TEXT_FONT1);//宝石炼化	
		}
		box.addText(goodtext!=null?goodtext:"", 235, UIUtils.TEXT_FONT1);//物品描述
		goodmsg(goodvalue,type);
		if (box.getHeight() < 140) {
			gheight = 160;
		} else {
			gheight = box.getHeight() + 20;
		}
		this.setPreferredSize(new Dimension(gwidth, gheight));
		imgZoom.setMiddlew(gwidth - 2 * imgZoom.getEdgew());
		imgZoom.setMiddleh(gheight - 2 * imgZoom.getEdgeh());
		return gheight;
	}

	/**
	 * 物品描述private JLabel labgoodsimg;//物品的图像 private JLabel labgoodsname;//物品名称 private JTextArea areagoodsmsg;//物品介绍 private JLabel labgoodsvalue;
	 * 
	 * @return
	 */
	public int goodsWingmsg(ImageIcon icon, String goodname, String goodtext, String goodvalue, boolean jiaoyi, int goodlock) {
		jy = jiaoyi;
		lock = goodlock;
		labgoodsimg.setIcon(icon);
		box.removemsg();
		// 物品名称
		box.addText("#Y" + goodname, 235, UIUtils.TEXT_FONT2);
		// 物品描述
		if (goodtext != null) {
			box.addText(goodtext, 235, UIUtils.TEXT_FONT);
		} else {
			box.addText("", 235, UIUtils.TEXT_FONT);
		}
		goodsWingmsg(goodvalue);
		if (box.getHeight() < 140) {
			gheight = 160;
		} else {
			gheight = box.getHeight() + 20;
		}
		this.setPreferredSize(new Dimension(gwidth, gheight));
		imgZoom.setMiddlew(gwidth - 2 * imgZoom.getEdgew());
		imgZoom.setMiddleh(gheight - 2 * imgZoom.getEdgeh());
		return gheight;
	}
	
	
	/**
	 * 物品描述private JLabel labgoodsimg;//物品的图像 private JLabel labgoodsname;//物品名称 private JTextArea areagoodsmsg;//物品介绍 private JLabel labgoodsvalue;
	 * 
	 * @return
	 */
	public int goodsStarCard(ImageIcon icon, String goodname, String goodtext, String goodvalue, boolean jiaoyi, int goodlock) {
		jy = jiaoyi;
		lock = goodlock;
		labgoodsimg.setIcon(icon);
		box.removemsg();
		// 物品名称
		box.addText("#Y" + goodname, 235, UIUtils.TEXT_FONT2);
		// 物品描述
		if (goodtext != null) {
			box.addText(goodtext, 235, UIUtils.TEXT_FONT);
		} else {
			box.addText("", 235, UIUtils.TEXT_FONT);
		}
		goodsStarCard(goodvalue);
		if (box.getHeight() < 140) {
			gheight = 160;
		} else {
			gheight = box.getHeight() + 20;
		}
		this.setPreferredSize(new Dimension(gwidth, gheight));
		imgZoom.setMiddlew(gwidth - 2 * imgZoom.getEdgew());
		imgZoom.setMiddleh(gheight - 2 * imgZoom.getEdgeh());
		return gheight;
	}

	/**
	 * 物品描述private JLabel labgoodsimg;//物品的图像 private JLabel labgoodsname;//物品名称 private JTextArea areagoodsmsg;//物品介绍 private JLabel labgoodsvalue;
	 * 
	 * @return
	 */
	public int goodsSummonEquipmsg(ImageIcon icon, String goodname, String goodtext, String goodvalue, boolean jiaoyi, int goodlock) {
		jy = jiaoyi;
		lock = goodlock;
		labgoodsimg.setIcon(icon);
		box.removemsg();
		// 物品名称
		box.addText("#Y" + goodname, 235, UIUtils.TEXT_FONT2);
		// 物品描述
		if (goodtext != null) {
			box.addText(goodtext, 235, UIUtils.TEXT_FONT);
		} else {
			box.addText("", 235, UIUtils.TEXT_FONT);
		}
		goodsSummonEquipmsg(goodvalue);
		if (box.getHeight() < 140) {
			gheight = 160;
		} else {
			gheight = box.getHeight() + 20;
		}
		this.setPreferredSize(new Dimension(gwidth, gheight));
		imgZoom.setMiddlew(gwidth - 2 * imgZoom.getEdgew());
		imgZoom.setMiddleh(gheight - 2 * imgZoom.getEdgeh());
		return gheight;
	}

	// 召唤兽装备value拆解
	public void goodsSummonEquipmsg(String value) {
//		Integer level = 1;
		if (value != null && !value.equals("")) {
			String[] split = value.split("\\|");
			boolean is = true;
			for (int i = 0; i < split.length; i++) {
				goodsSummonEquipValueMessage(split[i], split);
				if (split[i].startsWith("觉醒技")) {
					is = false;
				}
			}
			if (is) {
				box.addText("#c00FDF1未开启觉醒（开启铃、环、甲之觉醒，可领悟觉醒技）", 235, UIUtils.TEXT_FONT);
			}
		}
	}

	// 召唤兽装备物品描述:等级=xxx|装备部位=xxx|等级需求=xxx| {黄字属性} |品质=xxx|通灵=xxx| {炼化属性} |
	// {觉醒技属性}
	public void goodsSummonEquipValueMessage(String message, String[] value) {
		if (message.startsWith("炼化属性")) {
			String[] split = message.split("&");
			for (int i = 1; i < split.length; i++) {
				String[] split2 = split[i].split("=");
				if (split2[0].endsWith("等级")) {
					box.addText("#c00CD00" + split2[0] + " " + split2[1] + "级", 235, UIUtils.TEXT_FONT1);
				} else {
					box.addText("#c00CD00" + split2[0] + " " + zffh(split2[1]) + tianjia(split2[0]), 235, UIUtils.TEXT_FONT1);
				}
			}
		} else if (message.startsWith("觉醒技")) {
			String[] split = message.split("&");
			Skill skill = UserMessUntil.getSkillId(split[1]);
			if (skill != null) {
				box.addText(" #r", 235, UIUtils.TEXT_FONT1);
				long lvl = JpanelSummonEquipMain.expChangeLevel(Long.parseLong(split[3]));
				box.addText("#cFFFF00【觉醒技】 " + skill.getSkillname() + "(" + split[2] + ")", 235, UIUtils.TEXT_FONT1);
				box.addText("#cFFFFFF【觉醒技等级】" + lvl, 235, UIUtils.TEXT_FONT1);
				box.addText("#cFFFFFF【类型】 通用", 235, UIUtils.TEXT_FONT1);
				box.addText("#c00FF00" + SummonSkillRemark(skill.getRemark(), skill, split[2], lvl + ""), 235, UIUtils.TEXT_FONT1);

				box.addText("#cC5C583 铃、环、甲觉醒三合一，觉醒技方可生效", 235, UIUtils.TEXT_FONT1);
			}
		} else {
			String[] split = message.split("=");
			if (split[0].equals("等级")) {
				box.addText("#cFFFFFF【" + split[0] + "】 " + split[1], 235, UIUtils.TEXT_FONT1);
			} else if (split[0].equals("装备部位")) {
				box.addText("#cFFFFFF【" + split[0] + "】 " + split[1], 235, UIUtils.TEXT_FONT1);
			} else if (split[0].equals("品质")) {
				box.addText("#cFFFF00【" + split[0] + "】 " + split[1] + "/100", 235, UIUtils.TEXT_FONT1);
			} else if (split[0].equals("通灵")) {
				int level = Integer.parseInt(JframeSummonEquipMain.getJframeSummonEquipMain().getJpanelSummonEquipMain().getValuesMessage(value, "等级"));
				box.addText("#cFFFF00【" + split[0] + "】 " + split[1] + "/" + level * 1000, 235, UIUtils.TEXT_FONT1);
			} else {
				box.addText("#cFFFF00【" + split[0] + "】 " + split[1], 235, UIUtils.TEXT_FONT1);
			}
		}
	}

	/**
	 * 召唤兽装备技能替换公式<br>
	 * 公式一 value*星级/5* 等级开根号 <br>
	 * 公式二 value*星级/5* 等级开根号*0.8 <br>
	 * 公式三 value*星级/5* 等级开根号*0.7<br>
	 * 公式四 value*星级/5* 等级开根号*0.3 <br>
	 * 公式五 100- value*星级/5* 等级开根号<br>
	 * 公式六 value*星级/5* 等级开根号*0.25<br>
	 * 公式七 100+value*星级/5* 等级开根号 <br>
	 * 公式八 1+value*星级/5* 等级开根号*0.07 <br>
	 * 公式九 value*星级/5* 等级开根号*0.5<br>
	 * 公式十 value*星级/5* 等级开根号*0.05
	 * 
	 * @param remark
	 * @return
	 */
	public static String SummonSkillRemark(String remark, Skill skill, String sld, String lvl) {
		remark = remark.replace("{公式一}", "#R" + (int) Arith.mul(Arith.div(Arith.mul(Double.parseDouble(skill.getValue()), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))) + "#G");
		remark = remark.replace("{公式二}", "#R" + (int) Arith.mul(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(skill.getValue()), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))), Double.parseDouble("0.8")) + "#G");
		remark = remark.replace("{公式三}", "#R" + (int) Arith.mul(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(skill.getValue()), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))), Double.parseDouble("0.7")) + "#G");
		remark = remark.replace("{公式四}", "#R" + (int) Arith.mul(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(skill.getValue()), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))), Double.parseDouble("0.3")) + "#G");
		remark = remark.replace("{公式五}", "#R" + (int) Arith.sub(Double.parseDouble("100"), Arith.mul(Arith.div(Arith.mul(Double.parseDouble(skill.getValue()), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl)))) + "#G");
		remark = remark.replace("{公式六}", "#R" + (int) Arith.mul(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(skill.getValue()), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))), Double.parseDouble("0.25")) + "#G");
		remark = remark.replace("{公式七}", "#R" + (int) Arith.add(Double.parseDouble("100"), Arith.mul(Arith.div(Arith.mul(Double.parseDouble(skill.getValue()), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl)))) + "#G");
		remark = remark.replace("{公式八}", "#R" + (int) Arith.add(Double.parseDouble("1"), Arith.mul(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(skill.getValue()), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))), Double.parseDouble("0.07"))) + "#G");
		remark = remark.replace("{公式九}", "#R" + (int) Arith.mul(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(skill.getValue()), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))), Double.parseDouble("0.5")) + "#G");
		remark = remark.replace("{公式十}", "#R" + (int) Arith.mul(Arith.mul(Arith.div(Arith.mul(Double.parseDouble(skill.getValue()), Double.parseDouble(sld)), 5, 0), Math.sqrt(Double.parseDouble(lvl))), Double.parseDouble("0.05")) + "#G");
		return remark;
	}
	/** 物品描述 */
	public void goodmsg(String value,long type) {
		if (value != null && !value.equals("")) {
			String[] v = value.split("\\|");
			for (int i = 0; i < v.length; i++) {
				goodmsg1(v[i],type);
			}
		}
	}
	/**翅膀物品描述 品质 星级 等级 经验 幻化*/
	public void goodsWingmsg(String value) {
		if (value != null && !value.equals("")) {
			String[] v = value.split("\\|");
			for (int i = 0; i < v.length; i++) {
				goodsWingmsg1(v[i], v);
			}
		}
	}
	/**星卡物品描述*/
	public void goodsStarCard(String value) {
		if (value != null && !value.equals("")) {
			String[] v = value.split("\\|");
			for (int i = 0; i < v.length; i++) {
				goodsStarCard(v[i], v);
			}
		}
	}
	/** 翅膀value拆解*/
	public void goodsWingmsg1(String field, String[] valueSplit) {
		if (field.length() >= 4) {
			String vj = field.substring(0, 4);
			if (vj.equals("炼化属性")) {
				box.addText("#c978FC3【炼化属性】", 235, UIUtils.TEXT_FONT1);
				String[] v = field.split("&");
				for (int i = 1; i < v.length; i++) {
					String[] vs = v[i].split("=");
					if (!vs[0].equals("特技")) {
						box.addText("#c00CD00" + vs[0] + " " + zffh(vs[1]) + tianjia(vs[0]), 235, UIUtils.TEXT_FONT1);
					} else {
						box.addText("#c868090特技", 235, UIUtils.TEXT_FONT1);
						for (int j = 1; j < vs.length; j++) {
							Skill skill = UserMessUntil.getSkillId(vs[j]);
							if (skill != null) {
								box.addText("#c868090" + skill.getSkillname() + ":" + skill.getRemark(), 235, UIUtils.TEXT_FONT1);
							}
						}
					}
				}
				return;
			}
		}
		String[] zhi = field.split("=");
		if (zhi[0].equals("品质")) {
            box.addText("#cFFFFFF【" + zhi[0] + "】 " + WingMainPanel.getQualityColorOx(zhi[1]) + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("星级")) {
			box.addText("#cFFFFFF【" + zhi[0] + "】#cFFFF00 " + zhi[1] + "/15", 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("经验")) {
			box.addText("#cFFFFFF【等级】 " + WingMainPanel.getWingLevel(zhi[1]), 235, UIUtils.TEXT_FONT1);
			box.addText("#cFFFFFF【" + zhi[0] + "】 " + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("颜色")) {
			box.addText("#cFFFFFF【" + zhi[0] + "】 " + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("力量") || zhi[0].equals("灵性") || zhi[0].equals("根骨") || zhi[0].equals("敏捷")) {
			int parseIntStar = Integer.parseInt(WingMainFrame.getWingMainFrame().getWingMainPanel().getGoodsValue(valueSplit, "星级"));
			String qualityAttr = WingMainFrame.getWingMainFrame().getWingMainPanel().getGoodsValue(valueSplit, "品质");
			box.addText("#cCDCA6D" + zhi[0] + " " + WingMainFrame.getWingMainFrame().getWingMainPanel().getUpStarData(zhi[1], parseIntStar, qualityAttr) + "#cFFFFFF(" + zhi[1] + ")", 235, UIUtils.TEXT_FONT1);
		} else {
			if (zhi.length > 1) {
				if (!zhi[0].equals("召唤兽") && !zhi[0].equals("物品") && !zhi[0].equals("标签") && !zhi[0].equals("值") && !zhi[0].equals("皮肤") && !zhi[0].equals("方向") && !zhi[0].equals("变身卡类") && !zhi[0].equals("lvl") && !zhi[0].equals("刮奖") && !zhi[0].equals("卡类")) {
					box.addText("#cDEDE9E" + zhi[0] + " " + zffh(zhi[1]) + tianjia(zhi[0]), 235, UIUtils.TEXT_FONT1);
				}
			}
		}

	}
	/**星卡value拆解*/
	public void goodsStarCard(String field, String[] valueSplit) {
		if (field.length() >= 4) {
			String vj = field.substring(0, 4);
			if (vj.equals("炼化属性")) {
				String[] v = field.split("&");
				String[] split = v[1].split("=");
				if (split[0].equals("资质"))
					box.addText("#cFFFFFF【神通】" + split[0] + " " + split[1] + "/100", 235, UIUtils.TEXT_FONT1);
				for (int i = 2; i < v.length; i++) {
					String[] vs = v[i].split("=");
					if (!vs[0].equals("星阵属性")) {
						box.addText("#c00CD00" + vs[0] + " " + zffh(vs[1]) + tianjia(vs[1]), 235, UIUtils.TEXT_FONT1);
					}
				}
				return;
			} else if (vj.equals("五行属性")) {
				box.addText("#cFFFFFF【五行】", 235, UIUtils.TEXT_FONT1);
				String[] v = field.split("&");
				String[] split = valueSplit[3].split("&");
				boolean is = true;
				if (split.length > 4) {
					String[] starArray = split[4].split("=");
					double num = 0;
					for (int i = 1; i < v.length; i++) {
						String[] vs = v[i].split("=");
						box.addText("#cFFFF00" + vs[0] + " " + vs[1] + "/100", 235, UIUtils.TEXT_FONT1);
						num += JpanelStarCardMain.fiveElementRestrainCreate(starArray[2], vs[0], vs[1]);

					}
					box.addText("#c4ADEDD" + "五行加成星阵之力 " + String.format("%.1f", num) + "%", 235, UIUtils.TEXT_FONT1);
					is = false;
					box.addText("#c4ADEDD【星阵】", 235, UIUtils.TEXT_FONT);
					box.addText("#c4ADEDD" + starArray[1] + "(" + starArray[2] + ")", 235, UIUtils.TEXT_FONT1);
					if (isStarArrayName(starArray[1])) {
						box.addText("#cFFFFFF" + "赤帝宫 #c00FF00" + starArray[3], 235, UIUtils.TEXT_FONT1);
						box.addText("#cFFFFFF" + "青帝宫 #c00FF00" + starArray[4], 235, UIUtils.TEXT_FONT1);
						box.addText("#cFFFFFF" + "黄帝宫 #c00FF00" + starArray[5], 235, UIUtils.TEXT_FONT1);
						box.addText("#cFFFFFF" + "白帝宫 #c00FF00" + starArray[6], 235, UIUtils.TEXT_FONT1);
						box.addText("#cFFFFFF" + "黑帝宫 #c00FF00" + starArray[7], 235, UIUtils.TEXT_FONT1);
					}
					box.addText("#c00FF00" + getStarArrayAttribute(starArray[1]), 235, UIUtils.TEXT_FONT1);

				} else {
					for (int i = 1; i < v.length; i++) {
						String[] vs = v[i].split("=");
						box.addText("#cFFFF00" + vs[0] + " " + vs[1] + "/100", 235, UIUtils.TEXT_FONT1);
					}
				}
				if (is) {
					box.addText("#c4ADEDD无星阵，五行暂不生效", 235, UIUtils.TEXT_FONT1);
				}
				return;
			}
		}
		String[] zhi = field.split("=");
		if (zhi[0].equals("品质")) {
            box.addText("#cFFFFFF【" + zhi[0] + "】 " + WingMainPanel.getQualityColorOx(zhi[1]) + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("神力")) {
			int lvlNow = Integer.parseInt(valueSplit[0].split("=")[1].split("/")[0]);
			box.addText("#cFFFFFF【" + zhi[0] + "】#cFFFF00 " + zhi[1] + "/" + lvlNow * 200, 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("战力")) {
			box.addText("#cFFFFFF【" + zhi[0] + "】#cFFFF00 " + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("等级")) {
			box.addText("#cFFFFFF【" + zhi[0] + "】 " + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("颜色")) {
			box.addText("#cFFFFFF【" + zhi[0] + "】 " + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("力量") || zhi[0].equals("灵性") || zhi[0].equals("根骨") || zhi[0].equals("敏捷")) {
			int parseIntStar = Integer.parseInt(WingMainFrame.getWingMainFrame().getWingMainPanel().getGoodsValue(valueSplit, "星级"));
			String qualityAttr = WingMainFrame.getWingMainFrame().getWingMainPanel().getGoodsValue(valueSplit, "品质");
			box.addText("#cCDCA6D" + zhi[0] + " " + WingMainFrame.getWingMainFrame().getWingMainPanel().getUpStarData(zhi[1], parseIntStar, qualityAttr) + "#cFFFFFF(" + zhi[1] + ")", 235, UIUtils.TEXT_FONT1);
		} else {
			if (zhi.length > 1) {
				if (!zhi[0].equals("召唤兽") && !zhi[0].equals("物品") && !zhi[0].equals("标签") && !zhi[0].equals("值") && !zhi[0].equals("皮肤") && !zhi[0].equals("方向") && !zhi[0].equals("变身卡类") && !zhi[0].equals("lvl") && !zhi[0].equals("刮奖") && !zhi[0].equals("卡类")) {
					box.addText("#cDEDE9E" + zhi[0] + " " + zffh(zhi[1]) + tianjia(zhi[0]), 235, UIUtils.TEXT_FONT1);
				}
			}
		}
	}
	/** 判断是否是四神兽 */
	public boolean isStarArrayName(String name) {
		if (name.equals("朱雀") || name.equals("青龙") || name.equals("白虎") || name.equals("玄武"))
			return true;
		return false;
	}
	/** 根据星阵名称判断星阵的属性 */
	public String getStarArrayAttribute(String name) {
		if (name.equals("朱雀"))
			return "瑕疵:略微减少全队冰混睡忘抗性";
		else if (name.equals("青龙"))
			return "瑕疵:略微减少全队仙法抗性";
		else if (name.equals("白虎"))
			return "瑕疵:略微减少全队鬼火、三尸虫抗性";
		else if (name.equals("玄武"))
			return "瑕疵:略微减少全队震慑抗性";
		else if (name.equals("金牛"))
			return "本方所有人物、召唤兽对敌方造成的物理伤害有一定的加成";
		else if (name.equals("火猿"))
			return "若对方灵宝对本方任意单位造成伤害，抵抗一定程度伤害；每2回合可生效一次";
		else if (name.equals("赤马"))
			return "本方所有人物、召唤兽获得一定经验加成";
		else if (name.equals("黄鹤"))
			return "本方所有人物增加冰混睡忘抗性";
		else
			return "本方所有人物、召唤兽的仙法、鬼火、震慑有一定加成";
	}
	/**不需要添加%的属性值*/
	public static String tianjia(String v) {
		if (v.indexOf("抗") != -1) {
			if (v.equals("抗三尸虫") || v.equals("抗三尸") || v.equals("抗浩然正气") || v.equals("抗青面獠牙") || v.equals("抗天魔解体") || v.equals("抗小楼夜哭") || v.equals("抗分光化影") || v.equals("抗毒伤")|| v.equals("抗反震")) {
				return "";
			}
			return "%";
		}
		if (v.indexOf("强") != -1 || v.indexOf("程度") != -1 || v.indexOf("率") != -1 || v.indexOf("狂暴") != -1 || v.indexOf("命中") != -1 || v.indexOf("致命") != -1 || v.indexOf("忽视") != -1 || v.indexOf("属性需求") != -1) {
			if (!v.equals("加强三尸虫") && v.indexOf("次数") == -1 && !v.endsWith("值")) {
				return "%";
			}
		}
		return "";
	}
	/**正负号判断*/
	public static String zffh(String v) {
		StringBuffer buffer = new StringBuffer();
		try {
			double z = Double.parseDouble(v);
			if (z > 0)
				buffer.append("+");
			String[] vs = v.split("\\.");
			buffer.append(vs[0]);
			if (vs.length >= 2) {
				buffer.append(".");
				buffer.append(vs[1].charAt(0));
			}
			return buffer.toString();
		} catch (Exception e) {
		}
		return v;
	}
	public void goodmsg1(String field,long type) {
		if (field.length() >= 4) {
			if (field.startsWith("炼化属性")) {
				boolean is=Goodtype.GodEquipment_God(type)||Goodtype.GodEquipment_xian(type);
				String[] v = field.split("&");
				for (int i = 1; i < v.length; i++) {
					String[] vs = v[i].split("=");
					if (!vs[0].equals("特技")) {
						box.addText((is?"#c00EAFF":"#c00CD00") + vs[0] + " " + zffh(vs[1]) + tianjia(vs[0]), 235, UIUtils.TEXT_FONT1);
					} else {
						box.addText("#c868090特技", 235, UIUtils.TEXT_FONT1);
						for (int j = 1; j < vs.length; j++) {
							Skill skill = UserMessUntil.getSkillId(vs[j]);
							if (skill != null) {
								box.addText("#c868090" + skill.getSkillname() + ":" + skill.getRemark(), 235, UIUtils.TEXT_FONT1);
							}
						}
					}
				}
				return;
			} else if (field.startsWith("炼器属性")) {
				String[] v = field.split("&");
				box.addText("#W【炼器】#c00EAFF开光次数 "+v[1], 235, UIUtils.TEXT_FONT1);
				for (int i = 2; i < v.length; i++) {
					String[] vs = v[i].split("=");
					box.addText("#c00CD00" + vs[0] + " " + zffh(vs[1]) + tianjia(vs[0]), 235, UIUtils.TEXT_FONT1);
				}
				return;
			} else if (field.startsWith("神兵属性")) {
				String[] v = field.split("&");
				for (int i = 1; i < v.length; i++) {
					String[] vs = v[i].split("=");
					box.addText("#cBE9786" + vs[0] + " " + zffh(vs[1]) + tianjia(vs[0]), 235, UIUtils.TEXT_FONT1);
				}
				return;
			} else if (field.startsWith("套装属性")) {
				box.addText("#c00ffff【套装属性】", 235, UIUtils.TEXT_FONT1);
				String[] v = field.split("&");
				for (int i = 4; i < v.length; i++) {
					String[] vs = v[i].split("=");
					box.addText("#c00CD00" + vs[0] + " " + zffh(vs[1]) + tianjia(vs[0]), 235, UIUtils.TEXT_FONT1);
				}
				box.addText("#c00ffff【套装品质:" + v[3] + "】", 235, UIUtils.TEXT_FONT1);
				int suitId = Integer.parseInt(v[1]);
				RoleSuitBean suit = UserMessUntil.getSuit(suitId);
				if (suit != null) {
					int sum = RoleProperty.getRoleProperty().getSuitSum(v[1]);
					String[] vs = suit.getHaveSkill().split("\\|");
					for (int i = 0; i < vs.length; i++) {
						String[] vss = vs[i].split("-");
						int maxsum = Integer.parseInt(vss[0]);
						Skill skill = UserMessUntil.getSkillId(vss[1]);
						if (skill != null) {
							if (sum >= maxsum) {
								box.addText("#c00CD00[" + maxsum + "/" + maxsum + "]" + skill.getSkillname(), 235, UIUtils.TEXT_FONT1);
							} else {
								box.addText("#c807876[" + sum + "/" + maxsum + "]" + skill.getSkillname(), 235, UIUtils.TEXT_FONT1);
							}
						}
					}
				}
				return;
			} else if (field.startsWith("宝石属性")) {
				box.addText("#c00ffff【宝石镶嵌】", 235, UIUtils.TEXT_FONT1);
				String[] v = field.split("&");
				for (int i = 1; i < v.length; i++) {
					Goodstable good = GoodsListFromServerUntil.fushis.get(new BigDecimal(v[i]));
					if (good != null) {
						StringBuffer buffer = new StringBuffer();
						buffer.append("#cEA5700");
						buffer.append(good.getGoodsname());
						String[] bs = good.getValue().split("\\|");
						buffer.append(" ");
						buffer.append(bs[0].split("=")[1]);
						buffer.append("级 ");
						bs = bs[1].split("=");
						buffer.append(bs[0]);
						buffer.append(" ");
						buffer.append(zffh(bs[1]) + tianjia(bs[1]));
						box.addText(buffer.toString(), 235, UIUtils.TEXT_FONT1);
					}
				}
				return;
			}
		}
		String[] zhi = field.split("=");
		if (zhi[0].equals("装备角色") || zhi[0].equals("等级") || zhi[0].equals("装备等级") || zhi[0].equals("阶数") || zhi[0].equals("等级要求") || zhi[0].equals("力量要求") || zhi[0].equals("灵性要求") || zhi[0].equals("根骨要求") || zhi[0].equals("敏捷要求") || zhi[0].equals("套装品质")) {
			box.addText("#cFFFFFF【" + zhi[0] + "】" + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("装备部位")) {
			String value = AccessSuitMsgUntil.returnPartsName(zhi[1]);
			if (value != null) {zhi[1] = value;}
			box.addText("#cFFFFFF【装备部位】" + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("性别要求") || zhi[0].equals("性别")) {
			if (zhi[1].equals("1")) {
				box.addText("#cFFFFFF【性别要求】男", 235, UIUtils.TEXT_FONT1);
			} else if (zhi[1].equals("0")) {
				box.addText("#cFFFFFF【性别要求】女", 235, UIUtils.TEXT_FONT1);
			} else {
				box.addText("#cFFFFFF【性别要求】全部性别", 235, UIUtils.TEXT_FONT1);
			}
		} else if (zhi[0].equals("HP") || zhi[0].equals("MP") || zhi[0].equals("HP%") || zhi[0].equals("MP%") || zhi[0].equals("经验") || zhi[0].equals("亲密") || zhi[0].equals("钱") || zhi[0].equals("点")) {
			box.addText("#cFFFFFF" + zhi[0] + " " + zffh(zhi[1]), 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("力量") || zhi[0].equals("灵性") || zhi[0].equals("根骨") || zhi[0].equals("敏捷")) {
			box.addText("#cCCCC99" + zhi[0] + " " + zffh(zhi[1]), 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("培养") || zhi[0].equals("品质")) {
			box.addText("#c1E90FF" + zhi[0] + " " + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("坐标") || zhi[0].equals("内丹等级")) {
			box.addText("#cFFFF33" + zhi[0] + ":" + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("次数")) {
			box.addText("#cFFFF33" + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("炼妖次数")) {
			box.addText("#c00BFFF" + zhi[0] + " " + zffh(zhi[1]), 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("描述") || zhi[0].equals("名称")) {
			box.addText("#c00BFFF" + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("传送") || zhi[0].equals("宝图")) {
			String[] v = zhi[1].split(",");
			int x = Integer.parseInt(v[2]) / 20;
			int y = Integer.parseInt(v[3]) / 20;
			box.addText("#cFFFF33" + "坐标: " + v[1] + " (" + x + "," + y + ")", 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("可用次数")) {
			box.addText("#cFFFF33" + "还可以使用" + zhi[1] + "次", 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("技能")) {
			box.addText("#cFFFF33" + "技能:#G" + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("技能等级")) {
			box.addText("#cFFFF33" + "技能等级:#G" + zhi[1], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("耐久")) {
			box.addText("#cFFFF33" + "耐久:#G" + zhi[1].split(",")[0], 235, UIUtils.TEXT_FONT1);
		} else if (zhi[0].equals("场数")) {
			box.addText("", 235, UIUtils.TEXT_FONT1);
		} else {
			if (zhi.length > 1) {
				if (!zhi[0].equals("召唤兽") && !zhi[0].equals("物品") && !zhi[0].equals("标签") && !zhi[0].equals("值") && !zhi[0].equals("皮肤") && !zhi[0].equals("方向") && !zhi[0].equals("变身卡类") && !zhi[0].equals("lvl") && !zhi[0].equals("刮奖") && !zhi[0].equals("卡类")) {
					box.addText("#cDEDE9E" + zhi[0] + " " + zffh(zhi[1]) + tianjia(zhi[0]), 235, UIUtils.TEXT_FONT1);
				}
			}
		}
	}

	public int getGwidth() {
		return gwidth;
	}

	public void setGwidth(int gwidth) {
		this.gwidth = gwidth;
	}

	public int getGheight() {
		return gheight;
	}

	public void setGheight(int gheight) {
		this.gheight = gheight;
	}

	public JLabel getLabgoodsimg() {
		return labgoodsimg;
	}

	public void setLabgoodsimg(JLabel labgoodsimg) {
		this.labgoodsimg = labgoodsimg;
	}


	//属性转移 313611232
    public void showEw7(StringBuffer buffer, String value){
        String[] v = value.split("&");
        if(buffer.length()!=0){buffer.append("#r");}
        String color = upColor(buffer, null, "#W");
        if(value.contains("炼化")){
            buffer.append("【炼化】");
        }else{
            buffer.append("【炼器】");
        }
        color = upColor(buffer, color, "#c00EAFF");
        buffer.append("转移次数 ");
        buffer.append(v[1]);
        for (int i = 2; i < v.length; i++) {
            String[] vs = v[i].split("=");
            if(buffer.length()!=0){buffer.append("#r");}
            color = upColor(buffer, color, "#c00CD00");
            buffer.append(vs[0]);
            buffer.append(" ");
            buffer.append(zffh(vs[1]));
            buffer.append(tianjia(vs[0]));
        }
    }
}
