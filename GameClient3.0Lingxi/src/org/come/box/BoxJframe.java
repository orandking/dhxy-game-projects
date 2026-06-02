package org.come.box;

import com.main.Main;
import com.tool.btn.MyAWTEventListener;
import com.tool.image.ImageMixDeal;
import com.tool.tcpimg.NoticeBox;
import org.come.Jpanel.FrameMessageChangeJpanel;
import org.come.Jpanel.GameJpanel;
import org.come.socket.GameClient;
import org.come.until.ScrenceUntil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.awt.image.MemoryImageSource;
import java.util.ArrayList;
import java.util.List;


public class BoxJframe extends JFrame{
	public BoxJframe() throws Exception {
		// TODO Auto-generated constructor stub
		Image image = Toolkit.getDefaultToolkit().createImage(new MemoryImageSource(0, 0, new int[0], 0, 0));
		setCursor(Toolkit.getDefaultToolkit().createCustomCursor(image,new Point(0, 0), null));
		this.setTitle(GameClient.BT+ImageMixDeal.userimg.getRoleShow().getRolename()+" ID:"+ImageMixDeal.userimg.getRoleShow().getRole_id());
		setContentPane(BoxTJpanel.getBoxtJpanel());
		this.pack();
		this.setSize(ScrenceUntil.ChatFram_X+6, ScrenceUntil.Screen_y+30);
		this.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		this.addWindowListener(new WindowListener() {
			@Override
			public void windowOpened(WindowEvent e) {

			}

			@Override
			public void windowClosing(WindowEvent e) {
				FrameMessageChangeJpanel.chatbox.RemoveForms();
			}

			@Override
			public void windowClosed(WindowEvent e) {

			}

			@Override
			public void windowIconified(WindowEvent e) {

			}

			@Override
			public void windowDeiconified(WindowEvent e) {

			}

			@Override
			public void windowActivated(WindowEvent e) {

			}

			@Override
			public void windowDeactivated(WindowEvent e) {

			}
		});

//		changeJpanel=new FrameMessageChangeJpanel();//实例化消息面板
//		this.add(changeJpanel);
		this.setVisible(true);
		  //设置不可以缩放
		this.setResizable(false);
		this.setFocusable(true);
	}
}
