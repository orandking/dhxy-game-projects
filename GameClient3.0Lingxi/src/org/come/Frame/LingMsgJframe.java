package org.come.Frame;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.LingMsgJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;
/**
 * 灵宝描述框
 * @author Administrator
 */
public class LingMsgJframe extends JInternalFrame  implements MouseListener{

	private LingMsgJpanel jpanel;
	public static LingMsgJframe getLingMsgJpanel() {
		return (LingMsgJframe)FormsManagement.getInternalForm(45).getFrame();
	}
	public LingMsgJframe() {
		// TODO Auto-generated constructor stub
		jpanel = new LingMsgJpanel();
		this.add(jpanel);
		this.setBackground(new Color(0,0,0,0));
		this.setBorder(BorderFactory.createEmptyBorder());//去除内部窗体的边框
		((BasicInternalFrameUI)this.getUI()).setNorthPane(null);//去除顶部的边框
		this.setBounds(0,0,470,310);//设置窗口出现的位置
		this.pack();
		this.setVisible(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.addMouseListener(this);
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
			FormsManagement.HideForm(45);
		}else {
			FormsManagement.Switchinglevel(45);												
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
	
	public LingMsgJpanel getJpanel() {
		return jpanel;
	}
	public void setJpanel(LingMsgJpanel jpanel) {
		this.jpanel = jpanel;
	}

	
}
