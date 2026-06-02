package org.come.view;

import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.event.MouseInputListener;

import org.come.Frame.TesttaskJframe;
import org.come.Jpanel.TesttaskJapnel;
import org.come.mouslisten.Mouselistener;
import org.come.until.CutButtonImage;

import com.tool.ModerateTask.Hero;
import com.tool.ModerateTask.Task;
import com.tool.btn.TaskGuideBtn;
import com.tool.tcpimg.InputBean;
import com.tool.tcpimg.RichLabel;

public class TaskGuideView extends JComponent implements MouseInputListener{
	
	private boolean isV;
	private boolean isTypeOne;
	private boolean isTypeTwo;
	private TaskGuideBtn guideBtn1,guideBtn2;
	private int H;
	private InputBean inputBean;
	public TaskGuideView() {
		// TODO Auto-generated constructor stub
		H=121;
		this.setBounds(0, 130, 180, H);
		this.addMouseListener(this);	
	    this.addMouseMotionListener(this);
		this.setVisible(false);
	    this.isV=false;
		this.isTypeOne=false;
		this.isTypeTwo=false;
		guideBtn1=new TaskGuideBtn("inkImg/button/B44.png", 1, 0, this);
		guideBtn1.setBounds(160, 2, 20, 20);
		this.add(guideBtn1);
		guideBtn2=new TaskGuideBtn("inkImg/button/B74.png", 1, 1, this);
		guideBtn2.setBounds(0, 0, 180, 23);
		guideBtn2.addMouseMotionListener(this);
		this.add(guideBtn2);
	}
	ImageIcon icon=null;
	//未领取任务指引
	List<Task> temptask=new ArrayList<>();
	List<Task> temptask1=new ArrayList<>();
	@Override
	protected void paintComponent(Graphics g) {
		if (isTypeOne||isTypeTwo) {
			return;
		}else {
			if (icon==null) {
				icon=new ImageIcon("inkImg/button/B75.png");
			}
			g.drawImage(icon.getImage(), 0, 23, 180, getHeight()-23, null);
			//未领取任务指引
			temptask.clear();
			TesttaskJapnel jtask = TesttaskJframe.getTesttaskJframe().getJtask();
			if(jtask!=null&&jtask.getNotLintaskData().size()>0){
				temptask.addAll(jtask.getNotLintaskData());
			}
			temptask.addAll(Hero.getList());
			Comparator<Task> ageComparator = Comparator.comparingInt(Task::getTaskState).reversed();
			Collections.sort(temptask, ageComparator);
			if (temptask!=null&&temptask.size()!=0) {
				int History=0;
				int hig=23;
				g.translate(5,23);
				for (int i = 0; i < temptask.size(); i++) {
					RichLabel richLabel=temptask.get(i).getRichLabel();
					if (richLabel!=null) {
						g.translate(0, History);
						History = richLabel.getHeight();
						hig+=History;
						richLabel.paint(g);
					}
				}	
				g.translate(-5, -hig+History);
				hig+=5;
				if (hig!=H) {
					H=hig;
					this.setBounds(getX(), getY(), getWidth(), H);
				}
			}else if (H!=121) {
				H=121;
				this.setBounds(getX(), getY(), getWidth(), H);
			}
			//未领取任务指引
		}
	}
	/**刷新引导*/
	public void guideSX(List<Task> tasks){
		if (isV!=(tasks!=null&&tasks.size()!=0)) {
			isV=!isV;
			this.setVisible(isV);
		}
	}
	public void guideShow(int type){
		try {
			if (type==0) {
				isTypeOne=!isTypeOne;
				if (isTypeOne) {
					guideBtn1.setIcons(CutButtonImage.cuts("inkImg/button/9.png"));
					guideBtn1.setBounds(0, 0, 20, 20);
					this.setBounds(0, 130, 20, 20);
				}else {
					guideBtn1.setIcons(CutButtonImage.cuts("inkImg/button/B44.png"));
					guideBtn1.setBounds(160, 2, 20, 20);
					this.setBounds(0, 130, 180, H);
				}
			}else if (type==1){
				isTypeOne=!isTypeOne;
				if (isTypeOne) {
					this.setBounds(getX(), getY(), 180, 23);
				}else {
					this.setBounds(getX(), getY(), 180, H);
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	private int first_x,first_y;//x、y坐标
	public void DJ(int x,int y){
		this.first_x=x;
		this.first_y=y;
	}
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void mousePressed(MouseEvent e) {
		this.first_x = e.getX();
		this.first_y = e.getY();
		//未领取任务指引
		temptask1.clear();
		List<Task> tasks=Hero.getList();
		TesttaskJapnel jtask = TesttaskJframe.getTesttaskJframe().getJtask();
		if(jtask!=null&&jtask.getNotLintaskData().size()>0){
			temptask1.addAll(jtask.getNotLintaskData());
		}
		temptask1.addAll(tasks);
		Comparator<Task> ageComparator = Comparator.comparingInt(Task::getTaskState).reversed();
		Collections.sort(temptask1, ageComparator);
		if (temptask1!=null&&temptask1.size()!=0) {
			int hig=23;
			for (int i = 0; i < temptask1.size(); i++) {
				RichLabel richLabel=temptask1.get(i).getRichLabel();
				if (richLabel!=null) {
					InputBean bean=richLabel.isMonitor(first_x-5, first_y-hig);
					if (bean!=null) {
						inputBean=bean;
						inputBean.setM(true);
						return;
					}
					hig+=richLabel.getHeight();
				}
			}	
		}
	}
	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		if (inputBean!=null) {
			Mouselistener.DJInputBean(inputBean);
			inputBean=null;
		}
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
	public boolean isV() {
		return isV;
	}

	public void setV(boolean v) {
		isV = v;
	}
}
