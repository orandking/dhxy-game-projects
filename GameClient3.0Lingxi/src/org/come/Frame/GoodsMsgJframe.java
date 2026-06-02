package org.come.Frame;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.GoodsMsgJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

public class GoodsMsgJframe extends JInternalFrame implements MouseListener{
	
	private GoodsMsgJpanel goodsMsgJpanel;
	
	public static GoodsMsgJframe getGoodsMsgJframe() {
		return (GoodsMsgJframe)FormsManagement.getInternalForm(24).getFrame();
	}

	public GoodsMsgJframe() {
		
		goodsMsgJpanel = new GoodsMsgJpanel(360, 150);
		this.add(goodsMsgJpanel);
		this.addMouseListener(this);
		this.setBackground(new Color(0,0,0,0));
		this.addMouseMotionListener(new MouseMotionListener() {
			
			@Override
			public void mouseMoved(MouseEvent e) {
				
			}
			
			@Override
			public void mouseDragged(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}
		});
		this.setBorder(BorderFactory.createEmptyBorder());//去除内部窗体的边框
		((BasicInternalFrameUI)this.getUI()).setNorthPane(null);//去除顶部的边框
		this.setBounds(0, 0,360, 150);//设置窗口出现的位置
		this.pack();
		this.setVisible(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
	}

	public GoodsMsgJpanel getGoodsMsgJpanel() {
		return goodsMsgJpanel;
	}

	public void setGoodsMsgJpanel(GoodsMsgJpanel goodsMsgJpanel) {
		this.goodsMsgJpanel = goodsMsgJpanel;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
	
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		//开启窗口音效
		 Music.addyinxiao("关闭窗口.mp3");
		//打开了窗体
		if(e.isMetaDown()){//检测鼠标右键单击
		           FormsManagement.HideForm(24);
				}else {
					FormsManagement.Switchinglevel(24);							
				}
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	

}
