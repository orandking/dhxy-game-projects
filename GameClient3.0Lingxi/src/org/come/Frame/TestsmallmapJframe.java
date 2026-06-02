package org.come.Frame;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import com.tool.image.ImageMixDeal;
import org.come.Jpanel.TestsmallmapJpanel;
import org.come.entity.Goodstable;
import org.come.mouslisten.Mouselistener;
import org.come.until.*;
//小地图
public class TestsmallmapJframe extends JInternalFrame {

	private static TestsmallmapJpanel testsmallmapJpanel;
	private int first_x, first_y;
	private double smalx, smaly;
	public static Map<String,Goodstable> chuansongMap=new HashMap<>();
	public static TestsmallmapJframe getTestsmallmapJframe() {
//		if(testsmallmapJpanel!=null){
//			testsmallmapJpanel.extracted(getChuansongNum());
//		}
		return (TestsmallmapJframe) FormsManagement.getInternalForm(22).getFrame();
	}

	public TestsmallmapJframe() throws IOException {
		super();
		this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
		testsmallmapJpanel = new TestsmallmapJpanel(this);
		this.setContentPane(testsmallmapJpanel);
		this.setLocation(70, 80);
		this.pack();
		// 键盘监听
		// this.setLocationRelativeTo(null);
		this.setVisible(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBackground(new Color(0, 0, 0, 0));
		this.addMouseListener(new MouseListener() {

			@Override
			public void mouseReleased(MouseEvent e) {
				// TODO Auto-generated method stub
				if (e.getButton() == MouseEvent.BUTTON1) {
//					RoleShow roleShow = ImageMixDeal.userimg.getRoleShow();
//					XLPath.ZDXL(roleShow.getX().intValue(), roleShow.getY().intValue(), roleShow.getMapid().intValue(), 
//							(int) smalx*20, (int) smaly*20, roleShow.getMapid().intValue());
					
					Mouselistener.Pathfinding((int) smalx, (int) smaly);
					ImageMixDeal.userimg.setZOU(false);
//					testsmallmapJpanel.pathPoints = ImageMixDeal.userimg.getRoleShow().getPlayer_Paths();
					final int x = (int)smalx;
					final int y = (int)smaly;
					if (x > 2 && x < Util.mapmodel.getW() - 2 && y > 2 && y < Util.mapmodel.getH() - 2) {
						testsmallmapJpanel.pathPointsx = e.getX() - 20;
						testsmallmapJpanel.pathPointsy = e.getY() - 28;
					}
					FormsManagement.getframe(22).requestFocus();
				}
			}

			@Override
			public void mousePressed(MouseEvent e) {
				// TODO Auto-generated method stub
				// 打开了窗体
				if (e.isMetaDown()) {// 检测鼠标右键单击
					FormsManagement.HideForm(22);
				} else {
					FormsManagement.Switchinglevel(22);
				}
				// 开启窗口音效
				Music.addyinxiao("关闭窗口.mp3");
				first_x = e.getX();
				first_y = e.getY();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseEntered(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseClicked(MouseEvent e) {
				// TODO Auto-generated method stub

			}
		});

		this.addMouseMotionListener(new MouseMotionListener() {

			@Override
			public void mouseMoved(MouseEvent e) {
				smalx = ((e.getX() - 25) * Util.mapmodel.getBili_x());
				smaly = ((e.getY() - 25) * Util.mapmodel.getBili_y());
				if (smalx < 0 || smaly < 0 || smalx > Util.mapmodel.getW() || smaly > Util.mapmodel.getH()) {
					getTestsmallmapJpanel().setDx(2000);
					getTestsmallmapJpanel().setDy(2000);
				} else {
					String tempxy=(int)smalx + "," +  (int)smaly;
					testsmallmapJpanel.setImgZoom(CutButtonImage.cuts("img/xy2uiimg/88_png.xy2uiimg.png", 14,10, true));
					testsmallmapJpanel.getImgZoom().setMiddlew(tempxy.length()==3?19:tempxy.length()==4?28:tempxy.length()==5?35:tempxy.length()==6?43:52);
					testsmallmapJpanel.getImgZoom().setMiddleh(10);
					getTestsmallmapJpanel().setDx(e.getX());
					getTestsmallmapJpanel().setDy(e.getY());
					getTestsmallmapJpanel().setXy(tempxy);

				}
			}

			@Override
			public void mouseDragged(MouseEvent e) {
				if (isVisible()) {
					int x = e.getX() - first_x;
					int y = e.getY() - first_y;
					setBounds(x + getX(), y + getY(), getWidth(), getHeight());
				}
			}
		});

	}

	public TestsmallmapJpanel getTestsmallmapJpanel() {
		return testsmallmapJpanel;
	}

	public void setTestsmallmapJpanel(TestsmallmapJpanel testsmallmapJpanel) {
		this.testsmallmapJpanel = testsmallmapJpanel;
	}

	public int getFirst_x() {
		return first_x;
	}

	public void setFirst_x(int first_x) {
		this.first_x = first_x;
	}

	public int getFirst_y() {
		return first_y;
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
