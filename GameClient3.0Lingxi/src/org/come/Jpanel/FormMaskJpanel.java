package org.come.Jpanel;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JLabel;
import javax.swing.JPanel;

import org.come.until.ScrenceUntil;

import com.tool.tcpimg.UIUtils;

/**
 * 窗体遮罩面板
 * 
 * @author Administrator
 * 
 */
public class FormMaskJpanel extends JPanel {
	private JLabel jLabel;

	public FormMaskJpanel() {
		// TODO Auto-generated constructor stub
	
		// 键盘监听
		this.setPreferredSize(new Dimension(ScrenceUntil.ChatFram_X
				+ ScrenceUntil.Screen_x, ScrenceUntil.Screen_y));
		this.setLayout(null);
		this.setBackground(UIUtils.Color_BACK);
		jLabel = new JLabel();
		jLabel.setBounds(0, 0, ScrenceUntil.ChatFram_X + ScrenceUntil.Screen_x,
				ScrenceUntil.Screen_y);
		this.add(jLabel);
	}

	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER,0.5f));
		g2.setColor(Color.BLACK);
		g2.fill(getBounds());
		g2.dispose();
	}

	public void changge(int w, int h) {
		this.setSize(w, h);
		jLabel.setSize(w, h);
	}

}
