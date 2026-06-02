package org.come.view;

import java.awt.event.MouseEvent;

import javax.swing.JComponent;
import javax.swing.event.MouseInputListener;

import org.come.until.FormsManagement;
import org.come.until.Music;

public class View extends JComponent implements MouseInputListener{
    private int formId;//窗体编号id
	private int level;//层次
	private int first_x,first_y;//x、y坐标
	public View() {
		// TODO Auto-generated constructor stub
		
	}
	public View(int i) {
		// TODO Auto-generated constructor stub
		this.formId=i;
		this.addMouseListener(this);	
	    this.addMouseMotionListener(this);
	}
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void mousePressed(MouseEvent e) {
		if (formId!=-1) {
			if(e.isMetaDown()){//检测鼠标右键单击
				FormsManagement.HideForm(formId);
				Music.addyinxiao("关闭窗口.mp3");	
			}else {
				FormsManagement.Switchinglevel(formId);	
			}		
		}else if (e.isMetaDown()) {
			this.setVisible(false);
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
	@Override
	public void mouseDragged(MouseEvent e) {
		int x = e.getX() - first_x;
		int y = e.getY() - first_y;
		setBounds(x + getX(), y + getY(),getWidth(),getHeight());
	}
	@Override
	public void mouseMoved(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	public int getFormId() {
		return formId;
	}
	public void setFormId(int formId) {
		this.formId = formId;
	}
	public int getLevel() {
		return level;
	}
	public void setLevel(int level) {
		this.level = level;
	}
}
