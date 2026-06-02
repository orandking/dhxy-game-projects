package org.come.Frame;

import java.awt.AWTEvent;
import java.awt.Image;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
import java.awt.image.MemoryImageSource;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import com.main.Main;
import com.sun.jna.platform.win32.User32;
import org.come.Jpanel.GameJpanel;
import org.come.bean.PathPoint;
import org.come.login.LoginJpanel;
import org.come.socket.GameClient;
import org.come.until.Music;
import org.come.until.ScrenceUntil;

import com.tool.btn.MyAWTEventListener;
import com.tool.image.ImageMixDeal;


public class GameJframe extends JFrame{
	//获取鼠标在全局下的位置
	public GameJframe() throws Exception {
		// TODO Auto-generated constructor stub
		Image image = Toolkit.getDefaultToolkit().createImage(new MemoryImageSource(0, 0, new int[0], 0, 0));
		setCursor(Toolkit.getDefaultToolkit().createCustomCursor(image,new Point(0, 0), null));
		//设置图标
		Toolkit tool=this.getToolkit(); //得到一个Toolkit对象
		Image myimage=tool.getImage("img/icon/ico.png"); //由tool获取图像
		this.setIconImage(myimage);
		if(Main.type==1){
			this.setTitle(GameClient.BT+"   "+ImageMixDeal.userimg.getRoleShow().getRolename()+" ID:"+ImageMixDeal.userimg.getRoleShow().getRole_id());
		}else{
			this.setTitle("天启部落" + Main.index);
			System.out.println("Rolename:"  + ImageMixDeal.userimg.getRoleShow().getRolename()+" ID:"+ImageMixDeal.userimg.getRoleShow().getRole_id());
			setUndecorated(true);
		}
		this.setContentPane(GameJpanel.getGameJpanel());
		this.pack();
		this.setSize(ScrenceUntil.Screen_x+ScrenceUntil.ChatFram_X+6, ScrenceUntil.Screen_y+30);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);
		  //设置不可以缩放
		this.setResizable(false);
		this.setFocusable(true);
//		this.setLocationRelativeTo(null);//居中设置
		setFocusTraversalKeysEnabled(false);
		Toolkit tk = Toolkit.getDefaultToolkit();
		tk.addAWTEventListener(new MyAWTEventListener(), AWTEvent.KEY_EVENT_MASK);
		if(Main.type==0){
			new Thread(() -> {
				while (true){
					setLocation(0, 38);
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}).start();
		}
	}
}
