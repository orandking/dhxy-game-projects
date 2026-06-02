package org.come.worldmap;

import com.tool.image.ImageMixDeal;
import org.come.Frame.ZhuFrame;
import org.come.entity.Goodstable;
import org.come.model.Door;
import org.come.model.Gamemap;
import org.come.npc.TP;
import org.come.until.*;

import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class TestscitymapJframe extends JInternalFrame{
	private TestscitymapJpanel testscitymapJpanel;
	private int first_x;
	private int first_y;
	private double smalx;
	private double smaly;

	public static TestscitymapJframe getTestscitymapJframe() {
		return (TestscitymapJframe) FormsManagement.getInternalForm(910).getFrame();
	}

	public TestscitymapJframe() throws IOException {
		this.setBorder(BorderFactory.createEmptyBorder());
		((BasicInternalFrameUI)this.getUI()).setNorthPane((JComponent)null);
		this.testscitymapJpanel = new TestscitymapJpanel(this);
		this.setContentPane(this.testscitymapJpanel);
		this.setLocation(100, 50);
		this.pack();
		this.setVisible(false);
		this.setDefaultCloseOperation(3);
		this.setBackground(new Color(0, 0, 0, 0));
		this.addMouseListener(new MouseListener() {
			public void mouseReleased(MouseEvent e) {
				if (e.getButton() == 1) {
//					Mouselistener.Pathfinding((int)TestscitymapJframe.this.smalx, (int)TestscitymapJframe.this.smaly);
					FormsManagement.getframe(910).requestFocus();
				}

			}

			public void mousePressed(MouseEvent e) {
				if (e.isMetaDown()) {
					FormsManagement.HideForm(910);
				} else {
					FormsManagement.Switchinglevel(910);
				}

				Music.addyinxiao("关闭窗口.mp3");
				TestscitymapJframe.this.first_x = e.getX();
				TestscitymapJframe.this.first_y = e.getY();
			}

			public void mouseExited(MouseEvent e) {
			}

			public void mouseEntered(MouseEvent e) {
			}

			public void mouseClicked(MouseEvent e) {
				int button = e.getButton();
				if (button != e.BUTTON1) {
					FormsManagement.HideForm(910);
					return;
				}
				String flag = Util.mapmodel.getGamemap().getMapflag();
				if (flag == null||!flag.equals("1")|| ImageMixDeal.userimg.getTeams()==null) {
					ZhuFrame.getZhuJpanel().addPrompt2("限制飞行旗类道具");
					return;
				}
				//世界地图传送 骑着猫的老鼠
				///////道具传送
				Goodstable[] goodslist = GoodsListFromServerUntil.getGoodslist();
				Goodstable good=null;
				for(Goodstable g:goodslist){
					if(g!=null&&g.getGoodsid().compareTo(new BigDecimal(100190))==0){
						good=g;
						break;
					}
				}
				if(good==null){
					ZhuFrame.getZhuJpanel().addPrompt2("你的背包没有任我行道具!无法传送");
					return;
				}
				if (!GoodsListFromServerUntil.isExist2(good)){
					return;
				}
				////////vip传送
//				BigDecimal viplevel= TaobaoCourtMainJframe.getTaobaoCourtJframe().getTaobaoCourtMainJpanel().getTaobaoCourtCardJpanel().getVipShopJpanel().getVipLevel(RoleData.getRoleData().getLoginResult().getPaysum());
//				if(viplevel.compareTo(new BigDecimal(0))==0){
//					ZhuFrame.getZhuJpanel().addPrompt2("vip等级不足!无法传送!请提升vip等级,解锁更多特权!");
//					return;
//				}
				Gamemap gmp=Util.mapmodel2.getGamemap1();
				Door door = new Door();
				door.setDoormap(gmp.getMapid());

				door.setDoorpoint((int)((e.getX() - 25)*Util.mapmodel2.getBili_x()*20)+ "|" +(int)((e.getY()-25)*Util.mapmodel2.getBili_y()*20));
				try {
					TP.tp(door, 1);
				} catch (Exception s) {
					// TODO Auto-generated catch block
					s.printStackTrace();
				}
			}
		});
		this.addMouseMotionListener(new MouseMotionListener() {
			public void mouseMoved(MouseEvent e) {
				TestscitymapJframe.this.smalx = (double)(e.getX() - 25) * Util.mapmodel.getBili_x();
				TestscitymapJframe.this.smaly = (double)(e.getY() - 25) * Util.mapmodel.getBili_y();
				if (smalx < 0 || smaly < 0 || smalx > Util.mapmodel.getW() || smaly > Util.mapmodel.getH()) {
					getTestscitymapJpanel().setDx(2000);
					getTestscitymapJpanel().setDy(2000);
				} else {
					String tempxy=(int)smalx + "," +  (int)smaly;
					testscitymapJpanel.setImgZoom(CutButtonImage.cuts("img/xy2uiimg/88_png.xy2uiimg.png", 14,10, true));
					testscitymapJpanel.getImgZoom().setMiddlew(tempxy.length()==3?19:tempxy.length()==4?28:tempxy.length()==5?35:tempxy.length()==6?43:52);
					testscitymapJpanel.getImgZoom().setMiddleh(10);
					getTestscitymapJpanel().setDx(e.getX());
					getTestscitymapJpanel().setDy(e.getY());
					getTestscitymapJpanel().setXy(tempxy);
				}
			}
			public void mouseDragged(MouseEvent e) {
				if (TestscitymapJframe.this.isVisible()) {
					int x = e.getX() - TestscitymapJframe.this.first_x;
					int y = e.getY() - TestscitymapJframe.this.first_y;
					TestscitymapJframe.this.setBounds(x + TestscitymapJframe.this.getX(), y + TestscitymapJframe.this.getY(), TestscitymapJframe.this.getWidth(), TestscitymapJframe.this.getHeight());
				}

			}
		});
	}

	public TestscitymapJpanel getTestscitymapJpanel() {
		return this.testscitymapJpanel;
	}

	public void setTestscitymapJpanel(TestscitymapJpanel testscitymapJpanel) {
		this.testscitymapJpanel = testscitymapJpanel;
	}

	public int getFirst_x() {
		return this.first_x;
	}

	public void setFirst_x(int first_x) {
		this.first_x = first_x;
	}

	public int getFirst_y() {
		return this.first_y;
	}

	public void setFirst_y(int first_y) {
		this.first_y = first_y;
	}

	public static Map<String,Goodstable> getChuansongNum(){
		Map<String,Goodstable> chuansongMap=new HashMap<>();
		Goodstable[] goodslist = GoodsListFromServerUntil.getGoodslist();
		for (int i= 0; i<goodslist.length; i++){
			Goodstable goodstable = goodslist[i];
			if (goodstable!=null&&(goodstable.getType()==2011||goodstable.getType()==2012)) {
				String value = goodstable.getValue();
				String[] split = value.split("\\|");
				for(int j=0;j<split.length;j++) {
					if (j != split.length - 1) {
						String[] split1 = split[j].split(",");
						String chuan = split1[0].split("=")[1] + "=" + split1[1] + "|" + split1[2] + "," + split1[3];
						int xx= (int)(Double.valueOf(split1[2])/20/ Util.mapmodel.getBili_x()) + 25;
						int yy= (int)(Double.valueOf(split1[3])/20/ Util.mapmodel.getBili_y()) + 25;
						chuansongMap.put(split1[1] + "("+(int)(Double.valueOf(split1[2])/20)+","+(int)(Double.valueOf(split1[3])/20)+")" + "剩余次数" + split[split.length - 1].split("=")[1]+"@"+chuan+"@"+xx+","+yy,goodstable);
					}
				}
			}
		}
		return chuansongMap;
	}
}
