package org.skill.frame;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.until.FormsManagement;
import org.come.until.Music;
import org.skill.panel.LXiulianMainPanel;

import com.tool.tcpimg.UIUtils;

public class LXiulianMainFrame extends JInternalFrame implements MouseListener {

	private static final long serialVersionUID = 6487538265898556693L;
	private int first_x, first_y;// x、y坐标
	private  LXiulianMainPanel skillPromoteMainPanel;

	/**
	 * 实例化界面
	 * 
	 * @return
	 */
	public static LXiulianMainFrame getLXiulianMainFrame() {
		return (LXiulianMainFrame) FormsManagement.getInternalForm(602).getFrame();
	}

	public LXiulianMainFrame() {
		super();
		skillPromoteMainPanel = new LXiulianMainPanel();
		this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
		this.setBounds(200, 100, 376, 466);
		this.setBackground(UIUtils.Color_BACK);
		this.add(skillPromoteMainPanel);
		this.pack();
		this.addMouseListener(this);
		this.addMouseMotionListener(new MouseMotionListener() {// 判断窗口移动的位置

			@Override
			public void mouseMoved(MouseEvent e) {

			}

			@Override
			public void mouseDragged(MouseEvent e) {
				if (isVisible()) {
					int x = e.getX() - first_x;
					int y = e.getY() - first_y;
					setBounds(x + getX(), y + getY(), getWidth(), getHeight());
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
			FormsManagement.HideForm(602);

		} else {
			FormsManagement.Switchinglevel(602);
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

	public LXiulianMainPanel getLXiulianMainPanel() {
		return skillPromoteMainPanel;
	}

	public void setLXiulianMainPanel(LXiulianMainPanel skillPromoteMainPanel) {
		this.skillPromoteMainPanel = skillPromoteMainPanel;
	}

}
