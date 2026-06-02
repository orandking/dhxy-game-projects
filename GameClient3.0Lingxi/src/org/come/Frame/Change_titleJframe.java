package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.Change_titleJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

public class Change_titleJframe extends JInternalFrame implements MouseListener{
	
	private Change_titleJpanel change_titlejpanel;
	private int first_x,first_y;//x、y坐标
	
	public static Change_titleJframe getChange_titlejframe() {
		return (Change_titleJframe)FormsManagement.getInternalForm(10).getFrame();
	}

	public Change_titleJframe() throws Exception
	{
		super();

		change_titlejpanel=new Change_titleJpanel(this);
		this.getContentPane().add(change_titlejpanel);
		
		this.setBorder(BorderFactory.createEmptyBorder());//去除内部窗体的边框
		((BasicInternalFrameUI)this.getUI()).setNorthPane(null);//去除顶部的边框
		this.setBounds(400, 120, 292, 395);
		this.pack();
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(false);
		this.setBackground(UIUtils.Color_BACK);
		this.addMouseListener(this);
		this.addMouseMotionListener(new MouseMotionListener() {//判断窗口移动的位置
			
			@Override
			public void mouseMoved(MouseEvent e) {
				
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
		//开启窗口音效
		 Music.addyinxiao("关闭窗口.mp3");
		//打开了窗体
				if(e.isMetaDown()){//检测鼠标右键单击
				           FormsManagement.HideForm(10);
						}else {
							FormsManagement.Switchinglevel(10);												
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

	public Change_titleJpanel getChange_titlejpanel() {
		return change_titlejpanel;
	}

	public void setChange_titlejpanel(Change_titleJpanel change_titlejpanel) {
		this.change_titlejpanel = change_titlejpanel;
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
	
}
