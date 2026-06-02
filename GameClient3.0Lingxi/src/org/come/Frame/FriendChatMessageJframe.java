package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.FriendChatMessageJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;
//JInternalFrame
/**
 * @author 郑天宇
 * @date : 2017年12月14日 下午9:58:52
 * 
 * 好友聊天信息框
 */
public class FriendChatMessageJframe extends JInternalFrame implements MouseListener{
	
	private  FriendChatMessageJpanel  jpanel;
	private int first_x,first_y;//x、y坐标
	
	public static FriendChatMessageJframe getFriendChatMessageJframe(){
		return (FriendChatMessageJframe)FormsManagement.getInternalForm(56).getFrame();
	}
	
	public FriendChatMessageJframe() throws Exception{
		
		super();
		jpanel=new FriendChatMessageJpanel();
		this.getContentPane().add(jpanel);
		this.setBorder(BorderFactory.createEmptyBorder());//去除内部窗体的边框
		((BasicInternalFrameUI)this.getUI()).setNorthPane(null);//去除顶部的边框
		this.setBackground(UIUtils.Color_BACK);
		this.pack();
		this.setVisible(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.addMouseListener(this);	
	    this.addMouseMotionListener(new MouseMotionListener() {//判断窗口移动的位置
		
		@Override
		public void mouseMoved(MouseEvent e) {
			// TODO Auto-generated method stub
			
		}
		
		@Override
		public void mouseDragged(MouseEvent e) {
			if (isVisible()) {
				int x = e.getX() - first_x;
				int y = e.getY() - first_y;
				setBounds(x + getX(), y + getY(),getWidth(),getHeight());
			}
		}
	});
		
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		//打开了窗体
		//开启窗口音效
		 Music.addyinxiao("关闭窗口.mp3");
				if(e.isMetaDown()){//检测鼠标右键单击
				           FormsManagement.HideForm(56);
						}else {
							FormsManagement.Switchinglevel(56);										
						}
		this.first_x = e.getX();
		this.first_y = e.getY();
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	public FriendChatMessageJpanel getJpanel() {
		return jpanel;
	}

	public void setJpanel(FriendChatMessageJpanel jpanel) {
		this.jpanel = jpanel;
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

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	
}