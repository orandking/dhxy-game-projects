package org.come.login;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.image.MemoryImageSource;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.swing.*;
import javax.swing.event.AncestorEvent;
import javax.swing.event.AncestorListener;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import com.main.Main;
import com.tool.btn.MyAWTEventListener;
import com.tool.image.ImageMixDeal;
import org.come.Jpanel.GameJpanel;
import org.come.bean.PathPoint;
import org.come.socket.GameClient;
import org.come.until.Music;
import org.come.until.ScrenceUntil;


public class LoginFrame extends JFrame {
	private static LoginJpanel loginJpanel;
	private static JTabbedPane tabbedPane = new JTabbedPane();
	private JLabel mouse;

	public LoginFrame(int type) {
		Music.addbeijing("background.mp3");
		loginJpanel=new LoginJpanel();
		this.setContentPane(loginJpanel);
		if(1==type){
			this.setTitle("天启部落");//启动窗口左上角名称 313611232
		}else{
			this.setTitle("天启部落" + Main.index);
			setUndecorated(true);
		}
		// 设置不可以缩放
		this.setResizable(false);
		// 设置图标
		Toolkit tool = this.getToolkit(); // 得到一个Toolkit对象
		Image myimage = tool.getImage("img/icon/ico.png"); // 由tool获取图像
		this.setIconImage(myimage);
		this.pack();
		this.setVisible(true);
		this.setLocationRelativeTo(null);//居中设置
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		if(type==0){
			setLocation(0, 38);
		}
	}

//	public LoginFrame()  {
//        Toolkit tool = this.getToolkit(); // 得到一个Toolkit对象
//		Image myimage = tool.getImage("img/icon/ico.png"); // 由tool获取图像
//		this.setSize(900, 700);
//		this.setIconImage(myimage);
////		this.pack();
//		this.setTitle("天启部落");//启动窗口左上角名称 313611232
//		// 设置不可以缩放
//		this.setResizable(false);
//
//		Music.addbeijing("background.mp3");
//
//		tabbedPane.addTab("+",new JButton());
//		//添加鼠标监听事件
//		tabbedPane.addMouseListener(new java.awt.event.MouseAdapter() {
//			public void mouseClicked(MouseEvent e) { //响应鼠标点击事件
//				p(e);
//			}
//			private void p(MouseEvent e) {
//				for (int i = 0; i < tabbedPane.getTabCount(); i++) {
//					Rectangle rect = tabbedPane.getBoundsAt(i); //拿到标签的边界
//					if (rect.contains(e.getX(), e.getY())) { //判断是否点在边界内
//						System.out.println("在选项卡" + i + "上点击了鼠标！"); //响应 简单输出一句话
//						if("+".equals(tabbedPane.getTitleAt(tabbedPane.getSelectedIndex()))){
//							tabbedPane.remove(tabbedPane.getSelectedIndex());
//							loginJpanel=new LoginJpanel();
//							tabbedPane.add(loginJpanel,i+"未登录" );
//							tabbedPane.addTab("+", new JPanel());
//							tabbedPane.setSelectedIndex(i);
//							loginJpanelList.put(i,loginJpanel);
//						}
//					}
//				}
//			}
//		});
//		this.setContentPane(tabbedPane);
//		this.setVisible(true);
//		this.setLocationRelativeTo(null);
//		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//	}
//	public LoginFrame(int type) {
//		Image image = Toolkit.getDefaultToolkit().createImage(new MemoryImageSource(0, 0, new int[0], 0, 0));
//		setCursor(Toolkit.getDefaultToolkit().createCustomCursor(image,new Point(0, 0), null));
//		//设置图标
//		Toolkit tool=this.getToolkit(); //得到一个Toolkit对象
//		Image myimage=tool.getImage("img/icon/ico.png"); //由tool获取图像
//		this.setIconImage(myimage);
//		this.setTitle(GameClient.BT+"   "+ ImageMixDeal.userimg.getRoleShow().getRolename()+" ID:"+ImageMixDeal.userimg.getRoleShow().getRole_id());
//        JTabbedPane tabbedPane1=new JTabbedPane();
//        for (int i = 0; i < tabbedPane.getTabCount(); i++) {
//            if(i==tabbedPane.getSelectedIndex()) {
//                tabbedPane1.add(ImageMixDeal.userimg.getRoleShow().getRolename() + " ID:" + ImageMixDeal.userimg.getRoleShow().getRole_id(), GameJpanel.getGameJpanel());
//                continue;
//            }
//            tabbedPane1.add(tabbedPane.getTitleAt(i),tabbedPane.getComponent(i));
//        }
//        tabbedPane=tabbedPane1;
//		//添加鼠标监听事件
//		tabbedPane.addMouseListener(new java.awt.event.MouseAdapter() {
//			public void mouseClicked(MouseEvent e) { //响应鼠标点击事件
//				p(e);
//			}
//			private void p(MouseEvent e) {
//				for (int i = 0; i < tabbedPane.getTabCount(); i++) {
//					Rectangle rect = tabbedPane.getBoundsAt(i); //拿到标签的边界
//					if (rect.contains(e.getX(), e.getY())) { //判断是否点在边界内
//						if("+".equals(tabbedPane.getTitleAt(tabbedPane.getSelectedIndex()))){
//							tabbedPane.remove(tabbedPane.getSelectedIndex());
//							loginJpanel=new LoginJpanel();
//							tabbedPane.add(loginJpanel,i+"未登录" );
//							tabbedPane.addTab("+", new JPanel());
//							tabbedPane.setSelectedIndex(i);
//							loginJpanelList.put(i,loginJpanel);
//						}
//					}
//				}
//			}
//		});
//		this.setContentPane(tabbedPane);
//		this.pack();
//		this.setSize(ScrenceUntil.Screen_x+ScrenceUntil.ChatFram_X+6, ScrenceUntil.Screen_y+30);
//		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//		this.setVisible(true);
//		//设置不可以缩放
//		this.setResizable(false);
//		this.setFocusable(true);
//		this.setLocationRelativeTo(null);
//		setFocusTraversalKeysEnabled(false);
//		Toolkit tk = Toolkit.getDefaultToolkit();
//		tk.addAWTEventListener(new MyAWTEventListener(), AWTEvent.KEY_EVENT_MASK);
//	}


	public static  JTabbedPane getTabbedPane() {
		return tabbedPane;
	}

	public static void setTabbedPane(JTabbedPane tabbedPane) {
		LoginFrame.tabbedPane = tabbedPane;
	}

		public static LoginJpanel getLoginJpanel() {
		return loginJpanel;
	}



	public static void setLoginJpanel(LoginJpanel loginJpanel) {
		LoginFrame.loginJpanel = loginJpanel;
	}
	
	private PathPoint pathPoint=new PathPoint(0, 0);
	public PathPoint mousepath() {
		Point p = MouseInfo.getPointerInfo().getLocation();
		Point p1 = this.getLocation();
		pathPoint.setX((int) (p.getX() - p1.getX() - 4));
		pathPoint.setY((int) (p.getY() - p1.getY() - 26));
		return pathPoint;
	}
	
}
