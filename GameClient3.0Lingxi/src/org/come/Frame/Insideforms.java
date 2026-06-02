package org.come.Frame;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.until.FormsManagement;
import org.come.until.Music;


public class Insideforms extends JInternalFrame implements MouseListener{
	 //记录窗体编号
	private int formsid;
	Insideforms insideforms;
    private JPanel jPanel;	
    int movex,movey;
	//关闭按钮true存在关闭按钮   
	public Insideforms(int formsid,JPanel jPanel,int x,int y) throws Exception {
		// TODO Auto-generated constructor stub
		insideforms=this;
		this.formsid=formsid;
		this.jPanel=jPanel;
		this.setBackground(new Color(0,0,0,0));
		this.add(jPanel);
		this.setBounds(x,y, jPanel.getWidth(), jPanel.getHeight());//设置窗口出现的位置		
	    this.pack();	
		this.addMouseListener(this);
		this.addMouseMotionListener(new MouseMotionListener() {
			@Override
			public void mouseMoved(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}
			@Override
			public void mouseDragged(MouseEvent e) {
				// TODO Auto-generated method stub
				if (insideforms.isVisible()) {
					int x = e.getX() - movex;
					int y = e.getY() - movey;
					insideforms.setBounds(x+insideforms.getX(), y+insideforms.getY(), insideforms.getWidth(),insideforms.getHeight() );
						
				}
				
			}
		});
		this.setBorder(BorderFactory.createEmptyBorder());//去除内部窗体的边框
		((BasicInternalFrameUI)this.getUI()).setNorthPane(null);//去除顶部的边框
		this.setVisible(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
	}
	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		//开启窗口音效
		Music.addyinxiao("关闭窗口.mp3");
		movex=e.getX();
		movey=e.getY();
		//打开了窗体
		if(e.isMetaDown()){//检测鼠标右键单击
		   if (formsid==57) {
			   FormsManagement.disposeForm(formsid);
		   }else {
			   FormsManagement.HideForm(formsid);
		   }
		}else {
		   FormsManagement.Switchinglevel(formsid);			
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
	public int getFormsid() {
		return formsid;
	}
	public void setFormsid(int formsid) {
		this.formsid = formsid;
	}
	public JPanel getjPanel() {
		return jPanel;
	}
	public void setjPanel(JPanel jPanel) {
		this.jPanel = jPanel;
	}
}

