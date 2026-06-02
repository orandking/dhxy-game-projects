package org.come.box;

import com.main.Main;
import com.tool.image.ImageMixDeal;
import com.tool.tcp.Sprite;
import com.tool.tcpimg.NoticeBox;
import com.tool.tcpimg.SystemBox;
import com.tool.tcpimg.TipBox;
import com.tool.tcpimg.UIUtils;
import come.tool.Fighting.FightingMixDeal;
import come.tool.handle.HandleState;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.FrameMessageChangeJpanel;
import org.come.bean.PathPoint;
import org.come.bean.Skill;
import org.come.control.TestMain;
import org.come.kuaijiejian.HotKeyMouseListen;
import org.come.login.LoginFrame;
import org.come.mouslisten.GoodsMouslisten;
import org.come.until.CutButtonImage;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.MessagrFlagUntil;
import org.come.until.ScrenceUntil;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BoxTJpanel extends JPanel {

	private static BoxTJpanel boxTJpanel;
	private static Map<Integer, BoxTJpanel> gameJpanelList=new HashMap<>();
	public static BoxTJpanel getBoxtJpanel() {
		if(boxTJpanel==null){
			boxTJpanel = new BoxTJpanel();
		}
		return boxTJpanel;
	}
	/** 系统提示对话 */
	private List<TipBox> SystemPrompt=new ArrayList<>();
	//获取物品提示
	private List<TipBox> SystemPrompt1=new ArrayList<>();
	private List<NoticeBox> SystemNotice=new ArrayList<>();
	private JLabel mouse;
	private SystemBox systemBox;
	public BoxTJpanel() {
		// TODO Auto-generated constructor stub
		this.setBackground(UIUtils.Color_BACK);
		this.setPreferredSize(new Dimension(ScrenceUntil.Screen_x+ ScrenceUntil.ChatFram_X, ScrenceUntil.Screen_y));
		this.setLayout(null);
		try {
			mouse = new JLabel() {
				@Override
				protected void paintComponent(Graphics g) {
					// TODO Auto-generated method stub
					super.paintComponent(g);
					// 公告显示
					if (isNotice) {
						int chatY=ScrenceUntil.Screen_y-500;
						g.translate(0,chatY);
						for (int i = SystemNotice.size()-1;i>=0;i--) {
							NoticeBox chatPanel = SystemNotice.get(i);
							if (chatPanel.IsTime()) {
								g.translate(0,-chatPanel.getHeight());
								chatY -= chatPanel.getHeight();
								chatPanel.paint(g);					
							} else {
								SystemNotice.remove(i);
							}
						}
						g.translate(0,-chatY);	
						if (SystemNotice.size()==0) {
							isNotice=false;
						}
					}
					if (isBox) {
						int chatY=ScrenceUntil.Screen_y/2;
						g.translate(0,chatY);
						for (int i = SystemPrompt.size()-1; i >=0; i--) {
							TipBox chatPanel = SystemPrompt.get(i);
							if (chatPanel.IsTime()) {
								g.translate(0,-chatPanel.getHeight());
								chatY -= chatPanel.getHeight();
								chatPanel.paint(g);					
							} else {
								SystemPrompt.remove(i);
							}
						}
						g.translate(0,-chatY);	
						if (SystemPrompt.size()==0) {
							isBox=false;
						}
					}

					//获取物品提示
					if (SystemPrompt1.size()>0) {
						int chatY=ScrenceUntil.Screen_y/3-100;
						g.translate(0,chatY);
							TipBox chatPanel = SystemPrompt1.get(0);
							if (chatPanel.IsTime()) {
								chatPanel.setPx(ScrenceUntil.Screen_x/2-chatPanel.getImgZoom().getMiddlew()/2);
								g.translate(0,-chatPanel.getHeight());
								chatY -= chatPanel.getHeight();
								chatPanel.paint(g);
							} else {
								SystemPrompt1.remove(0);
							}
						g.translate(0,-chatY);
					}
					if (systemBox!=null) {
						systemBox.draw(g);
					}
					PathPoint point = mousepath();
					Sprite mouse = MessagrFlagUntil.getMouse();
					if (mouse != null) {
						mouse.updateToTime(ImageMixDeal.userimg.getTime(), 0);
						mouse.draw(g, point.getX(), point.getY());
					}
				}
			};
			mouse.setBounds(0, 0, ScrenceUntil.Screen_x+ ScrenceUntil.ChatFram_X, ScrenceUntil.Screen_y);
			this.add(mouse);
			this.add(BoxZhuFrame.getBoxZhuFrame());
			this.setBackground(Color.BLACK);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	/**
	 * 获取鼠标的位置
	 */
	private PathPoint pathPoint=new PathPoint(0, 0);
	public PathPoint mousepath() {
		Point p = MouseInfo.getPointerInfo().getLocation();
//		Point p1 = TestMain.boxJframe.getLocation();
//		pathPoint.setX((int) (p.getX() - p1.getX() - 4));
//		pathPoint.setY((int) (p.getY() - p1.getY() - 26));
		return pathPoint;
	}
	static final int DEFAULT_FPS = 60;
	static final int DEFAULT_CHA = 1000000;
	// 计算出指定FPS数值中，每帧需要多少时间
	static final long fpsTime = (long) ((Double.valueOf(1000) / Double.valueOf(DEFAULT_FPS)) * 1000000);
	// 绘制图像前的时间戳
	long now = System.nanoTime();
	long now2 = 0;
	// 每次绘制图像耗时（毫秒）
	long total = 0;
	
	public static boolean isAlpha = false;
	public static float alpha = 1.0f;
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g.create();
		if (alpha < 1) {
			g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
		}
		if (FrameMessageChangeJpanel.chatbox.isDisplay()) {
			Graphics g22 = g.create(0, ScrenceUntil.Screen_y - 45- FrameMessageChangeJpanel.chatbox.getH(),FrameMessageChangeJpanel.chatbox.getW(),FrameMessageChangeJpanel.chatbox.getH());
			FrameMessageChangeJpanel.chatbox.paint(g22);
			g22.dispose();
		}
		repaint();
	}


	public JLabel getMouse() {
		return mouse;
	}
	public void setMouse(JLabel mouse) {
		this.mouse = mouse;
	}
	/**添加对话框*/
	boolean isBox=false;
	public void addPrompt(String text){
		if (text!=null) {
			SystemPrompt.add(new TipBox(text,null));
			isBox=true;
		}
	}
	//获取物品提示
	boolean isBoxGoods=false;
	public void addPrompt2(String text){
		if (text!=null) {
			SystemPrompt1.add(new TipBox(text,"300"));
			isBoxGoods=true;
		}
	}
	/**添加对话框*/
	boolean isNotice=false;
	public void addNotice(String text){
		if (text!=null) {
			SystemNotice.add(new NoticeBox(text));		
			isNotice=true;
		}
	}

	public List<TipBox> getSystemPrompt1() {
		return SystemPrompt1;
	}

	public void setSystemPrompt1(List<TipBox> systemPrompt1) {
		SystemPrompt1 = systemPrompt1;
	}
}

