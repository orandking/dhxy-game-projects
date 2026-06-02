package org.come.Frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.Jpanel.ImpactGradeJpanel;
import org.come.model.InternalForm;
import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

/**
 * HGC-2019-11-22 冲级主面板面板<br>
 * 编号：103
 * 
 * @author Administrator
 * 
 */
public class ImpactGradeJframe extends JInternalFrame implements MouseListener {

	private int first_x, first_y;// x、y坐标

	private ImpactGradeJpanel impactGradeJpanel;

	/** 实例化界面 */
	public static ImpactGradeJframe getImpactGradeJframe() {
		return (ImpactGradeJframe) FormsManagement.getInternalForm(103).getFrame();
	}

	/** 判断面板是否显示 */
	public static ImpactGradeJframe getShowImpactGradeJframe() {
		InternalForm form = FormsManagement.getInternalForm2(103);
		if (form == null) {
			return null;
		}
		ImpactGradeJframe equipMain = (ImpactGradeJframe) form.getFrame();
		return equipMain.isVisible() ? equipMain : null;
	}

	public ImpactGradeJframe() {
		super();
		impactGradeJpanel = new ImpactGradeJpanel();
		this.add(impactGradeJpanel);
		this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
		this.setBounds(200, 60, 574, 356);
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
				if (getImpactGradeJframe().isVisible()) {
					int x = e.getX() - first_x;
					int y = e.getY() - first_y;
					getImpactGradeJframe().setBounds(x + getImpactGradeJframe().getX(), y + getImpactGradeJframe().getY(), getImpactGradeJframe().getWidth(), getImpactGradeJframe().getHeight());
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
			FormsManagement.HideForm(103);

		} else {
			FormsManagement.Switchinglevel(103);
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

	public ImpactGradeJpanel getImpactGradeJpanel() {
		return impactGradeJpanel;
	}

	public void setImpactGradeJpanel(ImpactGradeJpanel impactGradeJpanel) {
		this.impactGradeJpanel = impactGradeJpanel;
	}

}
