package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.TesttaskJapnel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

/**
 * @author 郑天宇
 * @date : 2017年11月20日 下午3:21:40
 */
//任务栏
public class TesttaskJframe extends JInternalFrame implements MouseListener{

	private TesttaskJapnel jtask;
	private int first_x,first_y;
	
	
	public static TesttaskJframe getTesttaskJframe() {
		return (TesttaskJframe)FormsManagement.getInternalForm(3).getFrame();
	}

	public TesttaskJframe() throws Exception {
		jtask=new TesttaskJapnel();
		this.setContentPane(jtask);
		this.setBorder(BorderFactory.createEmptyBorder());//去除内部窗体的边框
		((BasicInternalFrameUI)this.getUI()).setNorthPane(null);//去除顶部的边框
		this.setBackground(UIUtils.Color_BACK);
		this.pack();
		this.setVisible(false);
		this.setBounds(120, 90, 582, 415);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.addMouseListener(this);
        this.addMouseMotionListener(new MouseMotionListener() {
			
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
			FormsManagement.HideForm(3);
		}else {
			FormsManagement.Switchinglevel(3);											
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

	public TesttaskJapnel getJtask() {
		return jtask;
	}

	public void setJtask(TesttaskJapnel jtask) {
		this.jtask = jtask;
	}
	
}