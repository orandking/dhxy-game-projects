package org.gemstone.panel;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JInternalFrame;
import javax.swing.plaf.basic.BasicInternalFrameUI;

import org.come.until.FormsManagement;
import org.come.until.Music;

import com.tool.tcpimg.UIUtils;

public class GemstoneOperationMainFrame extends JInternalFrame implements MouseListener {
	private int first_x, first_y;// x、y坐标
	private GemstoneOperationMainPanel gemstoneOperationMainPanel;

	/**
	 * 实例化界面
	 * 
	 * @return
	 */
	public static GemstoneOperationMainFrame getGemstoneOperationMainFrame() {
		return (GemstoneOperationMainFrame) FormsManagement.getInternalForm(85).getFrame();
	}

	public GemstoneOperationMainFrame() {
		super();
		gemstoneOperationMainPanel = new GemstoneOperationMainPanel();
		this.add(gemstoneOperationMainPanel);
		this.setBorder(BorderFactory.createEmptyBorder());// 去除内部窗体的边框
		((BasicInternalFrameUI) this.getUI()).setNorthPane(null);// 去除顶部的边框
		this.setBounds(100, 100, 526, 397);
		this.setBackground(UIUtils.Color_BACK);
		this.setVisible(false);
		this.pack();
		// this.setLayout(null);

		this.addMouseMotionListener(new MouseMotionListener() {// 判断窗口移动的位置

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
			FormsManagement.HideForm(85);

		} else {
			FormsManagement.Switchinglevel(85);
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

	public GemstoneOperationMainPanel getGemstoneOperationMainPanel() {
		return gemstoneOperationMainPanel;
	}

	public void setGemstoneOperationMainPanel(GemstoneOperationMainPanel gemstoneOperationMainPanel) {
		this.gemstoneOperationMainPanel = gemstoneOperationMainPanel;
	}

}
