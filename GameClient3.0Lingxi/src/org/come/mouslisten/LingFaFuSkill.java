package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;

import org.come.Frame.LingbaoJframe;
import org.come.Frame.MsgJframe;
import org.come.Frame.OptionsJframe;
import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.model.Lingbao;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;

import com.tool.role.RoleLingFa;
import come.tool.JDialog.TiShiUtil;

/**
 * 灵宝法宝符石技能格子
 * @author Administrator
 *
 */
public class LingFaFuSkill implements MouseListener {
	//true 属于符石   
	private  boolean shijian;
	//位置
	private int path;
	//开启花费
	private int s=-1;
	 public LingFaFuSkill(boolean shijian, int path) {
		super();
		this.shijian = shijian;
		this.path = path;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
			// TODO Auto-generated method stub
			  
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub

		
		if (e.getButton() == MouseEvent.BUTTON1) {//左击
			  //获取灵宝
        	  Lingbao lingbao=RoleLingFa.getRoleLingFa().getChoseBao();
        	  if (lingbao!=null) {
        		  OpenGrid(lingbao); 
        	  }	 
			}	
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
	   	Lingbao lingbao=RoleLingFa.getRoleLingFa().getChoseBao();
		if (lingbao!=null&&!lingbao.getBaotype().equals("法宝")) {
			if (shijian) {
				BigDecimal id=lingbao.isfushi(path);
				if (id!=null) {
					Goodstable goodstable=GoodsListFromServerUntil.fushis.get(id);
					if (goodstable!=null) {
						MsgJframe.getJframe().getJapnel().zsfs(goodstable, LingbaoJframe.getLingbaoJframe().getLocation().x+285+path*40, LingbaoJframe.getLingbaoJframe().getLocation().y+230);
					}
				}
			}else {	
				String v=lingbao.skillmsg(path);
				if (v!=null) {
					MsgJframe.getJframe().getJapnel().zsskill(v, LingbaoJframe.getLingbaoJframe().getLocation().x+285+path*40, LingbaoJframe.getLingbaoJframe().getLocation().y+300);
				}
			}	
		}
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		FormsManagement.HideForm(46);
	}
	/**
	 * 判断是否开始格子
	 * true符石
	 */
	public void OpenGrid(Lingbao lingbao){
		if (lingbao.getBaotype().equals("法宝")) {
			return;
		}
		s=-1;
		if (shijian) {
		      s=lingbao.FushiOpen(path);
		       if (s!=-1) {
		    		OptionsJframe.getOptionsJframe().getOptionsJpanel().
					showBox(TiShiUtil.lingfushi, this,"#Y确定要将花  #G"+s*8+"#Y个灵宝天威印开启第  #G"+s+"#Y个符石格子吗?");
		   }else {
			//判断当前点击的是否有符石头
			BigDecimal id=lingbao.isfushi(path);
			if (id!=null) {
				RoleLingFa.getRoleLingFa().fushichange(lingbao, GoodsListFromServerUntil.fushis.get(id), false);
			}
		}
		}else {
			 s=lingbao.SkillOpen(path);
			 if (s!=-1) {
//				 把玩  贴身   珍藏 无价 传世  
//				  第二个孔：解印方式：灵宝升级或使用“灵宝五圣印”，需要灵宝等级大于1级。 把玩
//				  第三个孔：解印方式：灵宝升级或使用“灵宝五圣印”，需要灵宝等级大于31级。把玩 
//				 第四个孔：解印方式：灵宝升级或使用“灵宝五圣印”，需要灵宝等级大于61级。  无价
//				   第五个孔：解印方式：灵宝升级或使用“灵宝五圣印”，需要灵宝等级大于91级。 无价
				if (((s-2)*30+1)>lingbao.getLingbaolvl().intValue()) {
					 ZhuFrame.getZhuJpanel().addPrompt2("需要等级大于"+((s-2)*30+1)+"才能开启"+s+"个技能格子");
					return;
				}
				if (s>=4) {
					if (!lingbao.getBaoquality().equals("无价")&&!lingbao.getBaoquality().equals("传世")) {
						ZhuFrame.getZhuJpanel().addPrompt2("灵宝品质需要是无价或者传世才能开启第4和5的技能格子");
						return;
					}
				}
				OptionsJframe.getOptionsJframe().getOptionsJpanel().
				showBox(TiShiUtil.lingskill, this,"#Y确定要将花 #G"+s*8+"#Y个灵宝天威印开启第 #G"+s+"#Y个技能格子吗?");
			 }else {
					//判断当前点击的是否有技能
					String skill=lingbao.isskill(path);
					if (skill!=null) {
						String[] v=skill.split("=");
						OptionsJframe.getOptionsJframe().getOptionsJpanel().
						showBox(TiShiUtil.SkillDiscatd, skill,"#Y确定要花 #G"+800000+"#Y银两删除 #G"+v[0]+"【"+v[1]+"人合技】");
					}
				}
		}
	}

	public boolean isShijian() {
		return shijian;
	}

	public void setShijian(boolean shijian) {
		this.shijian = shijian;
	}

	public int getPath() {
		return path;
	}

	public void setPath(int path) {
		this.path = path;
	}

	public int getS() {
		return s;
	}

	public void setS(int s) {
		this.s = s;
	}
	
}
