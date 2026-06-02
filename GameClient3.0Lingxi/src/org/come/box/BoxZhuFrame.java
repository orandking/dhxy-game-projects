package org.come.box;

import com.tool.tcpimg.UIUtils;
import org.come.Frame.GoodsMsgJframe;
import org.come.Jpanel.FrameMessageChangeJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.mouslisten.Mouselistener;
import org.come.until.Music;

import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import java.awt.*;
import java.awt.image.MemoryImageSource;

public class BoxZhuFrame extends JInternalFrame {
    private static ZhuJpanel zhuJpanel;
    private static Mouselistener mouselistener;
    private static FrameMessageChangeJpanel changeJpanel;//消息面板s

    private GoodsMsgJframe goodsMsgJframe;
    private static BoxZhuFrame boxZhuFrame;
    public static BoxZhuFrame getBoxZhuFrame(){
    	if (boxZhuFrame==null) {
			try {
				boxZhuFrame=new BoxZhuFrame();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return boxZhuFrame;
    }
	public BoxZhuFrame() throws Exception {
		this.setBackground(UIUtils.Color_BACK);
		Image image = Toolkit.getDefaultToolkit().createImage(new MemoryImageSource(0, 0, new int[0], 0, 0));  
		setCursor(Toolkit.getDefaultToolkit().createCustomCursor(image,new Point(0, 0), null));
		this.setBorder(BorderFactory.createEmptyBorder());//去除内部窗体的边框
		((BasicInternalFrameUI)this.getUI()).setNorthPane(null);//去除顶部的边框
		mouselistener=new Mouselistener();
		this.addMouseListener(mouselistener);
		this.addMouseMotionListener(mouselistener);
		changeJpanel=new FrameMessageChangeJpanel();//实例化消息面板	
		this.add(changeJpanel);
		this.pack();
		this.setBounds(0, 0, this.getWidth(), this.getHeight());//设置窗口出现的位置
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);
		//设置不可以缩放
		this.setResizable(false);
	}
	public static ZhuJpanel getZhuJpanel() {
		return zhuJpanel;
	}
	public static void setZhuJpanel(ZhuJpanel zhuJpanel) {
		BoxZhuFrame.zhuJpanel = zhuJpanel;
	}
	public Mouselistener getMouselistener() {
		return mouselistener;
	}
	public void setMouselistener(Mouselistener mouselistener) {
		this.mouselistener = mouselistener;
	}
	public static FrameMessageChangeJpanel getChangeJpanel() {
		return changeJpanel;
	}
	public void setChangeJpanel(FrameMessageChangeJpanel changeJpanel) {
		this.changeJpanel = changeJpanel;
	}
	public GoodsMsgJframe getGoodsMsgJframe() {
		return goodsMsgJframe;
	}
	public void setGoodsMsgJframe(GoodsMsgJframe goodsMsgJframe) {
		this.goodsMsgJframe = goodsMsgJframe;
	}
}
