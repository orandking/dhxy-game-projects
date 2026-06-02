package org.come.Frame;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.SmallExpressionJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

public class SmallExpressionJframe extends JInternalFrame implements MouseListener{
	
	private SmallExpressionJpanel smallExpressionJpanel;
	
	private int first_x, first_y;// x、y坐标

	public static SmallExpressionJframe getSmallExpressionJframe() {
		return (SmallExpressionJframe)FormsManagement.getInternalForm(52).getFrame();
	}
	
	public SmallExpressionJframe() throws Exception {
		
		smallExpressionJpanel=new SmallExpressionJpanel();

		this.getContentPane().add(smallExpressionJpanel);
		this.setBorder(BorderFactory.createEmptyBorder());
		((BasicInternalFrameUI)this.getUI()).setNorthPane(null);
		
		this.setBounds(180,270, 204, 48);//设置窗口出现的位置
		this.setBackground(new Color(0,0,0,70));
		this.pack();
		this.setVisible(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
					FormsManagement.HideForm(52);
		}else {
					FormsManagement.Switchinglevel(52);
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

	public SmallExpressionJpanel getSmallExpressionJpanel() {
		return smallExpressionJpanel;
	}

	public void setSmallExpressionJpanel(SmallExpressionJpanel smallExpressionJpanel) {
		this.smallExpressionJpanel = smallExpressionJpanel;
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
