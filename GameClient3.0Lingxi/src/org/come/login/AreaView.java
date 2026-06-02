package org.come.login;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.util.Collections;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import org.come.bean.OpenArea;
import org.come.entity.RegionResult;
import org.come.view.View;

public class AreaView extends View{
	private SpriteBtn btnEnterBtn,// 进入
			btnDijie,// 地界
			btnMojie,// 魔界
			btnTuijian,// 推荐
			btnTianjie,// 天界
			btnRenjie,// 人界
			btnmorenS,// 默认服务器
			btnEstablished;// 已建号服务器
	private JLabel labNetwork,// 网络
			labSelection,// 选界
			labmorenS,// 默认服务器
			labEstablished;// 已建号服务器
	private SpriteBtn[] btnSectors;// 区服
	private JLabel[] labAreacodes;
	private ImageIcon xqbj;

    private JLabel labMsgTip;// 放置提示信息
    private BindAccountView accountView;
    private BindAccountTipView accountTipView;

	public AreaView(List<RegionResult> regionResultList, LoginJpanel loginJpanel) {
		// TODO Auto-generated constructor stub
		this.setBounds(0, 0, 800, 600);
		xqbj = new ImageIcon("img/xy2uiimg/选区背景图.png");
		// 地界
		btnDijie = new SpriteBtn("resource/NewRoleUi/按钮_服务器选择.地界", 186, 0, false);
		btnDijie.setBounds(186, 0, 47, 75);
		this.add(btnDijie);
		// 魔界
		btnMojie = new SpriteBtn("resource/NewRoleUi/按钮_服务器选择.魔界", 287, 0, false);
		btnMojie.setBounds(287, 0, 47, 75);
		this.add(btnMojie);
		// 推荐
		btnTuijian = new SpriteBtn("resource/NewRoleUi/按钮_服务器选择.推荐", 388, 0, true, 1, 1, 1);
		btnTuijian.setBounds(388, 0, 47, 75);
		btnTuijian.btn(2);
		this.add(btnTuijian);
		// 天界
		btnTianjie = new SpriteBtn("resource/NewRoleUi/按钮_天界2.天界2", 489, 0, false);
		btnTianjie.setBounds(489, 0, 47, 75);
		this.add(btnTianjie);
		// 人界
		btnRenjie = new SpriteBtn("resource/NewRoleUi/按钮_人界.人界", 590, 0, false);
		btnRenjie.setBounds(590, 0, 47, 75);
		this.add(btnRenjie);
		// //区服
		drawSectors(regionResultList, loginJpanel);
		// 选界
		labSelection = new JLabel();
		labSelection.setBounds(137, 440, 76, 26);
		labSelection.setForeground(Color.white);
		labSelection.setFont(new Font("宋体", 0, 16));
		labSelection.setHorizontalAlignment(SwingConstants.CENTER);
		labSelection.setText("推荐");
		this.add(labSelection);
		// 网络
		labNetwork = new JLabel();
		labNetwork.setBounds(380, 440, 63, 26);
		labNetwork.setForeground(Color.white);
		labNetwork.setFont(new Font("宋体", 0, 16));
		labNetwork.setHorizontalAlignment(SwingConstants.CENTER);
		labNetwork.setText("默认");
		this.add(labNetwork);
		// 放置提示信息
        labMsgTip = new JLabel();
        labMsgTip.setBounds(45, 406, 300, 30);
        labMsgTip.setFont(new Font("楷体", 1, 16));
        labMsgTip.setForeground(Color.red);
        this.add(labMsgTip);
	}	
	
	/**
	 * HGC-2019-12-31 画区服
	 */
	public void drawSectors(List<RegionResult> regionResultList, LoginJpanel loginJpanel) {
		btnSectors = new SpriteBtn[regionResultList.size()];
		Collections.sort(regionResultList);
		labAreacodes = new JLabel[btnSectors.length];
		for (int i = 0; i < btnSectors.length; i++) {
			int x = (i % 7 * 90);
			int y = (i / 7 * 90);
			btnSectors[i] = new SpriteBtn("resource/NewRoleUi/组件_服务器状态.火3", 33 + x, 140 + y, false);
			btnSectors[i].setBounds(33 + x, 140 + y, 80, 35);
//			btnSectors[i].setBounds(33 + x, 140 + y, 80, 35);
			btnSectors[i].addMouseListener(new AreaMouslisten(regionResultList.get(i).getRA_ID(), btnSectors[i], loginJpanel, regionResultList.get(i)));
			this.add(btnSectors[i]);
//			btnSectors[i].addMouseListener(new AreaMouslisten(regionResultList.get(i).getOt_areaid(), btnSectors[i], loginJpanel, regionResultList.get(i)));
			labAreacodes[i] = new JLabel();
			labAreacodes[i].setForeground(Color.white);
			labAreacodes[i].setFont(new Font("宋体", 0, 15));
			labAreacodes[i].setText(regionResultList.get(i).getRA_NAME());
			labAreacodes[i].setHorizontalAlignment(SwingConstants.CENTER);
			labAreacodes[i].setBounds(28 + x, 138 + y, 80, 35);
			this.add(labAreacodes[i]);
		}
	}
	long time;
	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		// 选区
		g.drawImage(xqbj.getImage(), 0, 0, 800, 600, null);
		btnDijie.draw(g);
		btnMojie.draw(g);
		btnTuijian.draw(g);
		btnTianjie.draw(g);
		btnRenjie.draw(g);
		time+=12;
		for (int i = 0; i < btnSectors.length; i++) {
			btnSectors[i].getSprite().updateToTime(time, 0);
			btnSectors[i].draw(g);
		}
	}

    public BindAccountView getAccountView() {
        return accountView;
    }

    public void setAccountView(BindAccountView accountView) {
        this.accountView = accountView;
    }

    public BindAccountTipView getAccountTipView() {
        return accountTipView;
    }

    public void setAccountTipView(BindAccountTipView accountTipView) {
        this.accountTipView = accountTipView;
    }

    public JLabel getLabMsgTip() {
        return labMsgTip;
    }

    public void setLabMsgTip(JLabel labMsgTip) {
        this.labMsgTip = labMsgTip;
    }
	
}
