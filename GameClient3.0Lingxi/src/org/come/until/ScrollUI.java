package org.come.until;

import java.awt.Adjustable;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.SwingConstants;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicScrollBarUI;

public class ScrollUI extends BasicScrollBarUI
{
	private Color frameColor = new Color(23,11,15);
	public ScrollUI() {
	}
	@Override
	public Dimension getPreferredSize(JComponent c)
	{
		return new Dimension(16, 16);
	}
	// 重绘滚动条的滑块
	@Override
	public void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds)
	{
		super.paintThumb(g, c, thumbBounds);
		int tw = thumbBounds.width;
		int th = thumbBounds.height;
		// 重定图形上下文的原点，这句一定要写，不然会出现拖动滑块时滑块不动的现象
		g.translate(thumbBounds.x, thumbBounds.y);

		Graphics2D g2 = (Graphics2D) g;
		GradientPaint gp = null;
		if (this.scrollbar.getOrientation() == Adjustable.VERTICAL)
		{
			gp = new GradientPaint(0, 0, new Color(87,4,8), tw, 0, new Color(87,4,8));

//			arrowImg = new ImageIcon("img/35_png.button.xy_vscroll$down_副本.png").getImage();
		}
//		if (this.scrollbar.getOrientation() == JScrollBar.HORIZONTAL)
//		{
//			gp = new GradientPaint(0, 0, new Color(242, 222, 198), 0, th, new Color(207, 190, 164));
//		}
		g2.setPaint(gp);
		g2.fillRoundRect(0, 0, tw, th, 5, 5);
		g2.setColor(new Color(159, 73, 36));
		g2.drawRoundRect(0, 0, tw, th, 5, 5);
	}

	// 重绘滑块的滑动区域背景
	@Override
	public void paintTrack(Graphics g, JComponent c, Rectangle trackBounds)
	{
		Graphics2D g2 = (Graphics2D) g;
		GradientPaint gp = null;
		if (this.scrollbar.getOrientation() == Adjustable.VERTICAL)
		{
			gp = new GradientPaint(0, 0, new Color(23,11,15), trackBounds.width, 0, new Color(23,11,15));
		}
		if (this.scrollbar.getOrientation() == Adjustable.HORIZONTAL)
		{
			gp = new GradientPaint(0, 0, new Color(198, 178, 151), 0, trackBounds.height, new Color(234, 214, 190));
		}
		g2.setPaint(gp);
		g2.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
		g2.setColor(new Color(31,7,8));
		g2.drawRect(trackBounds.x, trackBounds.y, trackBounds.width - 1, trackBounds.height - 1);
		if (trackHighlight == BasicScrollBarUI.DECREASE_HIGHLIGHT)
			this.paintDecreaseHighlight(g);
		if (trackHighlight == BasicScrollBarUI.INCREASE_HIGHLIGHT)
			this.paintIncreaseHighlight(g);
	}

	// 重绘当鼠标点击滑动到向上或向左按钮之间的区域
//	protected void paintDecreaseHighlight(Graphics g)
//	{
////		g.setColor(Color.green);
//		int x = this.getTrackBounds().x;
//		int y = this.getTrackBounds().y;
//		int w = 0, h = 0;
//		if (this.scrollbar.getOrientation() == JScrollBar.VERTICAL)
//		{
//			w = this.getThumbBounds().width;
//			h = this.getThumbBounds().y - y;
//
//		}
//		if (this.scrollbar.getOrientation() == JScrollBar.HORIZONTAL)
//		{
//			w = this.getThumbBounds().x - x;
//			h = this.getThumbBounds().height;
//		}
//		g.fillRect(x, y, w, h);
//	}

	// 重绘当鼠标点击滑块至向下或向右按钮之间的区域
//	protected void paintIncreaseHighlight(Graphics g)
//	{
//		Insets insets = scrollbar.getInsets();
////		g.setColor(Color.blue);
//		int x = this.getThumbBounds().x;
//		int y = this.getThumbBounds().y;
//		int w = this.getTrackBounds().width;
//		int h = this.getTrackBounds().height;
//		g.fillRect(x, y, w, h);
//	}

	@Override
	protected JButton createIncreaseButton(int orientation)
	{
		return new BasicArrowButton(orientation)
		{
			// 重绘按钮的三角标记
			@Override
			public void paintTriangle(Graphics g, int x, int y, int size, int direction, boolean isEnabled)
			{
				Graphics2D g2 = (Graphics2D) g;
				GradientPaint gp = null;
				Image arrowImg = null;
				switch (this.getDirection())
				{
				case SwingConstants.SOUTH:
//					gp = new GradientPaint(0, 0, new Color(242, 222, 198), getWidth(), 0, new Color(207, 190, 164));
					arrowImg = new ImageIcon("img/xy2uiimg/35_png.button.xy_vscroll$down_副本.png").getImage();
					break;
//				case BasicArrowButton.EAST:
//					gp = new GradientPaint(0, 0, new Color(242, 222, 198), 0, getHeight(), new Color(207, 190, 164));
//					
//					break;
				}
//				g2.setPaint(gp);
//				g2.fillRect(0, 0, getWidth(), getHeight());
//				g2.setColor(frameColor);
//				g2.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
				g2.drawImage(arrowImg, 0, 0, 19, 19, null);
			}
		};
	}

	@Override
	protected JButton createDecreaseButton(int orientation)
	{
		return new BasicArrowButton(orientation)
		{
			@Override
			public void paintTriangle(Graphics g, int x, int y, int size, int direction, boolean isEnabled)
			{
				Graphics2D g2 = (Graphics2D) g;
				GradientPaint gp = null;
				Image arrowImg = null;
				switch (this.getDirection())
				{
				case SwingConstants.NORTH:
//					gp = new GradientPaint(0, 0, new Color(242, 222, 198), getWidth(), 0, new Color(207, 190, 164));
//					arrowImg = ImageLoader.get("north.gif");
					arrowImg = new ImageIcon("img/xy2uiimg/42_png.button.btn_1_副本.png").getImage();
					break;
//				case BasicArrowButton.WEST:
//					gp = new GradientPaint(0, 0, new Color(242, 222, 198), 0, getHeight(), new Color(207, 190, 164));
//					arrowImg = ImageLoader.get("west.gif");	
//					break;
				}
//				g2.setPaint(gp);
//				g2.fillRect(0, 0, getWidth(), getHeight());
//				g2.setColor(frameColor);
//				g2.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
				g2.drawImage(arrowImg, 0, 0, 19, 19, null);
			}
		};
	}
}
