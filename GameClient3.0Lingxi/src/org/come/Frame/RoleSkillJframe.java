package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.RoleSkillJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;
//JInternalFrame
public class RoleSkillJframe extends  JInternalFrame implements MouseListener{
	
	private RoleSkillJpanel skilljpanel;
	private int first_x,first_y;//x、y坐标
	
	public static RoleSkillJframe getSkilljframe() {
		return (RoleSkillJframe)FormsManagement.getInternalForm(9).getFrame();
	}

	
	public RoleSkillJframe() throws Exception
	{
		super();

		skilljpanel=new RoleSkillJpanel(this);
		this.getContentPane().add(skilljpanel);
		
		this.setBorder(BorderFactory.createEmptyBorder());//去除内部窗体的边框
		((BasicInternalFrameUI)this.getUI()).setNorthPane(null);//去除顶部的边框

		this.pack();
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(false);
		this.setBounds(400, 65, 441, 395);
		this.addMouseListener(this);
		this.addMouseMotionListener(new MouseMotionListener() {//判断窗口移动的位置
			
			@Override
			public void mouseMoved(MouseEvent e) {
				
			}
			
			@Override
			public void mouseDragged(MouseEvent e) {
				if (getSkilljframe().isVisible()) {
					int x = e.getX() - first_x;
					int y = e.getY() - first_y;
					
					getSkilljframe().setBounds(x+getSkilljframe().getX(), y+getSkilljframe().getY(), getSkilljframe().getWidth(),getSkilljframe().getHeight() );
							
				}
			
			}
		});
		
		
	}
	


	@Override
	public void mouseClicked(MouseEvent e) {
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		//开启窗口音效
		 Music.addyinxiao("关闭窗口.mp3");
		//打开了窗体
				if(e.isMetaDown()){//检测鼠标右键单击
				           FormsManagement.HideForm(9);
						}else {
							FormsManagement.Switchinglevel(9);												
						}
		this.first_x = e.getX();
		this.first_y = e.getY();
		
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







	public RoleSkillJpanel getSkilljpanel() {
		return skilljpanel;
	}



	public void setSkilljpanel(RoleSkillJpanel skilljpanel) {
		this.skilljpanel = skilljpanel;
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
	};
	
}
