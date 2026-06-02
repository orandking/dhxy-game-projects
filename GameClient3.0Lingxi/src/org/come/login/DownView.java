package org.come.login;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

import org.come.until.Util;
import org.come.view.View;

public class DownView extends View{
	public List<JLabel> jLabels; 
	public DownView(LoginJpanel loginJpanel) {
		// TODO Auto-generated constructor stub
		// 键盘监听
		this.setPreferredSize(new Dimension(248, 122));
		this.setLayout(null);
		this.setBackground(Color.WHITE);
		this.setOpaque(false);
		cshuser(Util.readUserPwd().split("\\|"),loginJpanel);
	}
	/**根据帐号初始化jlabels*/
	public void cshuser(String[] v,LoginJpanel loginJpanel){
		if (jLabels!=null) {
			for (int i = 0; i < jLabels.size(); i++) {
				remove(jLabels.get(i));
			}
		}
		jLabels=new ArrayList<>();
		if (!v[0].equals("")) {
			for (int i = 0; i < v.length; i++) {
				JLabel jLabel=new JLabel();
				jLabel.setText(v[i].split("=")[0]);
				jLabel.setFont(new Font("楷体",  Font.PLAIN,  16));
				jLabel.setBounds(5, 3+i*20, 240, 20);
				jLabel.setForeground(Color.WHITE);
				jLabel.addMouseListener(new DownMouslisten(loginJpanel,v[i],jLabel));
				add(jLabel);
				jLabels.add(jLabel);				
			}	
		}
	}
	private ImageIcon icon=new ImageIcon("img/xy2uiimg/窗口_下拉框0000_旋转.png");
	@Override
	public void paint(Graphics g) {
		g.drawImage(icon.getImage(), 0, 0, icon.getIconWidth()+40, icon.getIconHeight(), null);
		super.paint(g);
	}
}
