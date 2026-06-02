package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.EveryDayOddsJpanel;
import org.come.model.InternalForm;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

/**
 * HGC-2019-11-22 每日特惠主面板<br>
 * 编号：102
 * 
 * @author Administrator
 * 
 */
public class EveryDayOddsJframe extends JInternalFrame implements MouseListener {

	private int first_x, first_y;// x、y坐标

	private EveryDayOddsJpanel everyDayOddsJpanel;

	/** 实例化界面 */
	public static EveryDayOddsJframe getEveryDayOddsJframe() {
		return (EveryDayOddsJframe) FormsManagement.getInternalForm(102).getFrame();
	}

	/** 判断面板是否显示 */
	public static EveryDayOddsJframe getShowEveryDayOddsJframe() {
		InternalForm form = FormsManagement.getInternalForm2(102);
		if (form == null) {
			return null;
		}
		EveryDayOddsJframe equipMain = (EveryDayOddsJframe) form.getFrame();
		return equipMain.isVisible() ? equipMain : null;
	}

	public EveryDayOddsJframe() {
		super();
		everyDayOddsJpanel = new EveryDayOddsJpanel();
		this.add(everyDayOddsJpanel);
		this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
		this.setBounds(200, 60, 561, 537);
		this.setOpaque(false);
		this.pack();
		this.setBackground(UIUtils.Color_BACK);
		this.setVisible(false);

		this.addMouseMotionListener(new MouseMotionListener() {// 判断窗口移动的位置

			@Override
			public void mouseMoved(MouseEvent e) {
			}

			@Override
			public void mouseDragged(MouseEvent e) {
				if (getEveryDayOddsJframe().isVisible()) {
					int x = e.getX() - first_x;
					int y = e.getY() - first_y;
					getEveryDayOddsJframe().setBounds(x + getEveryDayOddsJframe().getX(), y + getEveryDayOddsJframe().getY(), getEveryDayOddsJframe().getWidth(), getEveryDayOddsJframe().getHeight());
				}
			}
		});
		this.addMouseListener(this);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// 开启窗口音效
		Music.addyinxiao("关闭窗口.mp3");
		if (e.isMetaDown()) {// 检测鼠标右键单击
			// 关闭窗口音效
			// Music.addyinxiao("关闭窗口.mp3");
			FormsManagement.HideForm(102);

		} else {
			FormsManagement.Switchinglevel(102);
		}
		this.first_x = e.getX();
		this.first_y = e.getY();

	}

	@Override
	public void mouseReleased(MouseEvent e) {
	}

	@Override
	public void mouseEntered(MouseEvent e) {
	}

	@Override
	public void mouseExited(MouseEvent e) {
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

	public EveryDayOddsJpanel getEveryDayOddsJpanel() {
		return everyDayOddsJpanel;
	}

	public void setEveryDayOddsJpanel(EveryDayOddsJpanel everyDayOddsJpanel) {
		this.everyDayOddsJpanel = everyDayOddsJpanel;
	}

}
