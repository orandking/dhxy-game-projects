package org.lottery.frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.until.FormsManagement;
import org.come.until.Music;
import org.lottery.panel.LotteryIntegralMainPanel;

import com.tool.tcpimg.UIUtils;

/***
 * 每日登录领奖面板
 * @author Administrator
 *
 */
public class LotteryIntegralMainJframe extends JInternalFrame implements MouseListener{
	
	private  LotteryIntegralMainPanel  lotteryIntegralMainPanel;
	private int first_x,first_y;//x、y坐标
	
	public static LotteryIntegralMainJframe getLotteryIntegralMainJframe(){
		return (LotteryIntegralMainJframe)FormsManagement.getInternalForm(88).getFrame();
	}
	
	public LotteryIntegralMainJframe() throws Exception{
		super();
		lotteryIntegralMainPanel=new LotteryIntegralMainPanel();
		this.getContentPane().add(lotteryIntegralMainPanel);
		this.setBorder(BorderFactory.createEmptyBorder());//去除内部窗体的边框
		((BasicInternalFrameUI)this.getUI()).setNorthPane(null);//去除顶部的边框
		this.setBounds(100, 100,  589, 479);//设置窗口出现的位置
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
			FormsManagement.HideForm(88);
		}else {
			FormsManagement.Switchinglevel(88);										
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

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	public LotteryIntegralMainPanel getLotteryIntegralMainPanel() {
		return lotteryIntegralMainPanel;
	}

	public void setLotteryIntegralMainPanel(
			LotteryIntegralMainPanel lotteryIntegralMainPanel) {
		this.lotteryIntegralMainPanel = lotteryIntegralMainPanel;
	}

}
