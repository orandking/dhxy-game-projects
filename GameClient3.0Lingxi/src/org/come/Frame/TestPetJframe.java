package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.TestPetJpanel;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

/**
 * @author 郑吉利
 * @date : 2017年11月22日 下午10:25:15
 * 
 */

//召唤兽界面
public class TestPetJframe extends JInternalFrame implements MouseListener {
	
	//private TestPetJframe testPetJframe;
	private  TestPetJpanel testPetJpanel;
	private int first_x,first_y;
	
	public static TestPetJframe getTestPetJframe() {
		return (TestPetJframe)FormsManagement.getInternalForm(6).getFrame();
	}
	
	
	public TestPetJframe() throws Exception {
		super();
		testPetJpanel=new TestPetJpanel();
		this.setContentPane(testPetJpanel);
		this.setBorder(BorderFactory.createEmptyBorder());//去除内部窗体的边框
		((BasicInternalFrameUI)this.getUI()).setNorthPane(null);//去除顶部的边框
        this.setBackground(UIUtils.Color_BACK);
		this.setBounds(120, 100, 100, 100);
		this.pack();
		this.setVisible(false);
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
		//关闭窗体
		//开启窗口音效
		 Music.addyinxiao("关闭窗口.mp3");
		//打开了窗体
				if(e.isMetaDown()){//检测鼠标右键单击
				           FormsManagement.HideForm(6);
						}else {
							FormsManagement.Switchinglevel(6);												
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

	



	


	public TestPetJpanel getTestPetJpanel() {
		return testPetJpanel;
	}


	public void setTestPetJpanel(TestPetJpanel testPetJpanel) {
		this.testPetJpanel = testPetJpanel;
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
