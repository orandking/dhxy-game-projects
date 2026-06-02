package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.math.BigDecimal;
import java.util.List;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ScrollPaneConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import com.gl.util.Xy2Util;
import org.come.entity.Mount;
import org.come.entity.RoleSummoning;
import org.come.gltools.HuanPiConfig;
import org.come.socket.GameClient;
import org.come.until.ExpIncreaseUntil;
import org.come.until.SrcollPanelUI;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.MountPanelBtn;
import com.tool.image.ImageMixDeal;
import com.tool.tcp.NewPart;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;

public class mountJPanel extends JPanel {

    private JLabel labmountimg,// 放置坐骑图像
            labmountlevel,// 坐骑等级
            labmounttili,// 坐骑体力
            labmountintelligence,// 坐骑灵性
            labmountpower,// 坐骑力量
            labmountRootbone,// 坐骑根骨
            labmountexp;// 坐骑经验

    private JList<String> listmount;// 坐骑名字列表

    private DefaultListModel<String> modelmount;// 坐骑名字列表对象

    private JScrollPane jScrollPane1,// 坐骑名字滚动条
            jScrollPane2;// 召唤兽名字滚动条

    private MountPanelBtn btnRiding,// 骑乘按钮
            btnControl,// 管制按钮
            btnFeeding,// 喂养按钮
            btnKills,// 技能按钮
            btnRelease;// 放生按钮
    private DefaultListModel<String> modelname;
    private JTable tableMsg;// 召唤兽信息表格
    private DefaultTableModel tableModel;// 召唤兽信息表格中的对象
    private Vector<Vector<String>> verVectors;// 设置所有召唤兽的集合
    FormsOnOffBtn offBtn; //皮肤切换 313611232

    public FormsOnOffBtn getOffBtn() {
        return offBtn;
    }

    public void setOffBtn(FormsOnOffBtn offBtn) {
        this.offBtn = offBtn;
    }

    public mountJPanel() throws Exception {

        this.setPreferredSize(new Dimension(415, 475));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);

        // 关闭按钮事件
        offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 7);
        offBtn.setBounds(415 - 25, 0, 25, 25);
        this.add(offBtn);

        // 放置坐骑图片
        labmountimg = new JLabel();
        labmountimg.setBounds(25, 43, 125, 185);
        this.add(labmountimg);

        Font font = new Font("微软雅黑", 1, 12);
        // 坐骑等级
        labmountlevel = new JLabel();
        labmountlevel.setBounds(247, 29, 99, 17);
        labmountlevel.setForeground(Color.WHITE);
        labmountlevel.setFont(font);
        this.add(labmountlevel);

        // 坐骑体力
        labmounttili = new JLabel();
        labmounttili.setBounds(247, 63, 99, 17);
        labmounttili.setForeground(Color.WHITE);
        labmounttili.setFont(font);
        this.add(labmounttili);

        // 坐骑灵性
        labmountintelligence = new JLabel();
        labmountintelligence.setBounds(247, 99, 99, 17);
        labmountintelligence.setForeground(Color.WHITE);
        labmountintelligence.setFont(font);
        this.add(labmountintelligence);

        // 坐骑力量
        labmountpower = new JLabel();
        labmountpower.setBounds(247, 134, 99, 17);
        labmountpower.setForeground(Color.WHITE);
        labmountpower.setFont(font);
        this.add(labmountpower);

        // 坐骑根骨
        labmountRootbone = new JLabel();
        labmountRootbone.setBounds(247, 169, 99, 17);
        labmountRootbone.setForeground(Color.WHITE);
        labmountRootbone.setFont(font);
        this.add(labmountRootbone);

        // 坐骑经验
        labmountexp = new JLabel();
        labmountexp.setBounds(247, 203, 99, 17);
        labmountexp.setForeground(Color.WHITE);
        labmountexp.setFont(font);
        this.add(labmountexp);

        // 坐骑名字列表对象

        modelmount = new DefaultListModel<String>();
        // 坐骑名字列表
        listmount = new JList<String>() {
            {
                setOpaque(false);
            } // instance initializer
        };
        listmount.setSelectionBackground(new Color(33, 42, 52));
        listmount.setSelectionForeground(Color.GREEN);
        listmount.setForeground(Color.GREEN);
        listmount.setFont(new Font("微软雅黑", 1, 14));
        listmount.setBackground(UIUtils.Color_BACK); // 设置列表框为透明背景
        listmount.setModel(modelmount);
        listmount.addListSelectionListener(new ListSelectionListener() {
			
			@Override
			public void valueChanged(ListSelectionEvent e) {
				// TODO Auto-generated method stub
				try {
					if (listmount.getSelectedIndex()>=0) {
						Mount mount=ZhuJpanel.getListMount().get(listmount.getSelectedIndex());
						ExpIncreaseUntil.showMountValue(mount);
		                if (mount.getMountid()==ImageMixDeal.userimg.getRoleShow().getMount_id()) {
		                	btnRiding.setText("休息");
						}else {
							btnRiding.setText("骑乘");
						}	
					}			
				} catch (Exception e2) {
					// TODO: handle exception
					e2.printStackTrace();
				}
				
			}
		});
        // 坐骑名字列表滚动条
        jScrollPane1 = new JScrollPane(listmount);
        jScrollPane1.getVerticalScrollBar().setUI(new SrcollPanelUI());
        jScrollPane1.getViewport().setOpaque(false);
        jScrollPane1.setOpaque(false);
        jScrollPane1.setBounds(47, 266, 146, 159);
        jScrollPane1.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane1.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane1.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        this.add(jScrollPane1);

        tableModel = new DefaultTableModel();
        verVectors = new Vector<Vector<String>>();
        Vector<String> verStrings = new Vector<String>();
        verStrings.add("");
        verStrings.add("");

        tableModel.setDataVector(verVectors, verStrings);
        tableMsg = new JTable() {
            {
                setOpaque(false);
            } // instance initializer

            @Override
            public boolean isCellEditable(int row, int column) {
                // TODO Auto-generated method stub
                return false;
            }
        };
        // 帮派成员信息表格
        tableMsg.setShowGrid(false);
        JTableHeader header = tableMsg.getTableHeader();
        // 设置表头的高度
        header.setPreferredSize(new Dimension(header.getWidth(), 0));
        tableMsg.getTableHeader().setBackground(UIUtils.Color_BACK);
        tableMsg.getTableHeader().setVisible(true);
        tableMsg.getTableHeader().setBorder(BorderFactory.createLineBorder(Color.ORANGE));

        tableMsg.setSelectionBackground(UIUtils.Color_BACK);
        tableMsg.setSelectionForeground(Color.RED);
        tableMsg.setForeground(Color.GREEN);
        tableMsg.setFont(new Font("微软雅黑", 1, 14));
        tableMsg.setBackground(UIUtils.Color_BACK);
        tableMsg.setModel(tableModel);

        // 设置列间距
        tableMsg.getColumnModel().getColumn(0).setPreferredWidth(118);
        tableMsg.getColumnModel().getColumn(1).setPreferredWidth(70);
//        tableMsg.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); //皮肤切换 自动间距 313611232
        tableMsg.isCellEditable(1, 1);
        tableMsg.setEnabled(true);


        // 召唤兽名字列表滚动条
        jScrollPane2 = new JScrollPane(tableMsg);
        jScrollPane2.getVerticalScrollBar().setUI(new SrcollPanelUI());
        jScrollPane2.getViewport().setOpaque(false);
        jScrollPane2.setOpaque(false);
        jScrollPane2.setBounds(193, 266, 208, 159);
        jScrollPane2.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane2.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane2.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        this.add(jScrollPane2);

        // 骑乘按钮
        btnRiding = new MountPanelBtn("inkImg/button/B59.png", 1, "骑乘", this);
        btnRiding.setBounds(45, 432, 68, 26);
        this.add(btnRiding);

        // 管制按钮
        btnControl = new MountPanelBtn("inkImg/button/B59.png", 1, "管制", this);
        btnControl.setBounds(114, 432, 68, 26);
        this.add(btnControl);

        // 喂养按钮
        btnFeeding = new MountPanelBtn("inkImg/button/B59.png", 1, "喂养", this);
        btnFeeding.setBounds(183, 432, 68, 26);
        this.add(btnFeeding);

        // 技能按钮
        btnKills = new MountPanelBtn("inkImg/button/B59.png", 1, "技能", this);
        btnKills.setBounds(252, 432, 68, 26);
        this.add(btnKills);

        // 放生按钮
        btnRelease = new MountPanelBtn("inkImg/button/B59.png", 1, "放生", this);
        btnRelease.setBounds(321, 432, 68, 26);
        this.add(btnRelease);

    }

    private ImageIcon icon;
    private NewPart newPart;
    private BigDecimal se;
    private int mountid;
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // 坐骑
        if (icon == null)
            icon = new ImageIcon("inkImg/background/S72.png");

        if(HuanPiConfig.pifuType==1){//皮肤切换 313611232
            g.drawImage(icon.getImage(), 0, 0, 415, 475, this);
        }else{
            g.drawImage(icon.getImage(), 0, 0, 337, 450, this);
        }
        if (listmount.getSelectedIndex() != -1) {
            int index = listmount.getSelectedIndex();
            if (ZhuJpanel.getListMount().size() > index) {
            	Mount mount=ZhuJpanel.getListMount().get(index);
            	if (newPart==null) {
            		mountid=mount.getMountid();
            		se=ImageMixDeal.userimg.getRoleShow().getSpecies_id();
            		newPart=SpriteFactory.createPart((long)mountid<<40|se.longValue(),2,1,null);
            		
            	}else {
            		if (mountid!=mount.getMountid()||se.compareTo(ImageMixDeal.userimg.getRoleShow().getSpecies_id())!=0) {
            			mountid=mount.getMountid();
                		se=ImageMixDeal.userimg.getRoleShow().getSpecies_id();
                		newPart=SpriteFactory.createPart((long)mountid<<40|se.longValue(),2,1,null);
                	}
				}
            	newPart.draw(g, 110, 180, 0, ImageMixDeal.userimg.getTime());
            }
        }
    }


    /** 初始化召唤兽列表 */
    public void initPet(List<RoleSummoning> pets) {
        if (pets == null) {
            verVectors.clear();
            return;
        }
        for (int i = 0; i < pets.size(); i++) {
            RoleSummoning pet = pets.get(i);
            Mount mount = ZhuJpanel.getPetMount(pet.getSid());
            Vector<String> verStrings = null;
            if (i < verVectors.size()) {
                verStrings = verVectors.get(i);
                verStrings.clear();
            } else {
                verStrings = new Vector<>();
                verVectors.addElement(verStrings);
            }
            verStrings.add(0, pet.getSummoningname());
            //坐骑新旧素材处理
            if( GameClient.roleType==1){
                if(mount!=null&&Xy2Util.MODEL.containsKey(mount.getMountname())){
                    verStrings.add(1, mount != null ? Xy2Util.MODEL.get(mount.getMountname()) : "");
                }else{
                    verStrings.add(1, mount != null ? mount.getMountname() : "");
                }
            }else{
                verStrings.add(1, mount != null ? mount.getMountname() : "");
            }

        }
        for (int i = pets.size(); i < verVectors.size(); i++) {
            verVectors.remove(i);
        }
    }
    
    public JLabel getLabmountimg() {
        return labmountimg;
    }

    public void setLabmountimg(JLabel labmountimg) {
        this.labmountimg = labmountimg;
    }

    public JLabel getLabmountlevel() {
        return labmountlevel;
    }

    public void setLabmountlevel(JLabel labmountlevel) {
        this.labmountlevel = labmountlevel;
    }

    public JLabel getLabmounttili() {
        return labmounttili;
    }

    public void setLabmounttili(JLabel labmounttili) {
        this.labmounttili = labmounttili;
    }

    public JLabel getLabmountintelligence() {
        return labmountintelligence;
    }

    public void setLabmountintelligence(JLabel labmountintelligence) {
        this.labmountintelligence = labmountintelligence;
    }

    public JLabel getLabmountpower() {
        return labmountpower;
    }

    public void setLabmountpower(JLabel labmountpower) {
        this.labmountpower = labmountpower;
    }

    public JLabel getLabmountRootbone() {
        return labmountRootbone;
    }

    public void setLabmountRootbone(JLabel labmountRootbone) {
        this.labmountRootbone = labmountRootbone;
    }

    public JLabel getLabmountexp() {
        return labmountexp;
    }

    public void setLabmountexp(JLabel labmountexp) {
        this.labmountexp = labmountexp;
    }

    public JList<String> getListmount() {
        return listmount;
    }

    public void setListmount(JList<String> listmount) {
        this.listmount = listmount;
    }

    public DefaultListModel<String> getModelmount() {
        return modelmount;
    }

    public void setModelmount(DefaultListModel<String> modelmount) {
        this.modelmount = modelmount;
    }

    public JScrollPane getjScrollPane1() {
        return jScrollPane1;
    }

    public void setjScrollPane1(JScrollPane jScrollPane1) {
        this.jScrollPane1 = jScrollPane1;
    }

    public JScrollPane getjScrollPane2() {
        return jScrollPane2;
    }

    public void setjScrollPane2(JScrollPane jScrollPane2) {
        this.jScrollPane2 = jScrollPane2;
    }

    public MountPanelBtn getBtnRiding() {
        return btnRiding;
    }

    public void setBtnRiding(MountPanelBtn btnRiding) {
        this.btnRiding = btnRiding;
    }

    public MountPanelBtn getBtnControl() {
        return btnControl;
    }

    public void setBtnControl(MountPanelBtn btnControl) {
        this.btnControl = btnControl;
    }

    public MountPanelBtn getBtnFeeding() {
        return btnFeeding;
    }

    public void setBtnFeeding(MountPanelBtn btnFeeding) {
        this.btnFeeding = btnFeeding;
    }

    public MountPanelBtn getBtnKills() {
        return btnKills;
    }

    public void setBtnKills(MountPanelBtn btnKills) {
        this.btnKills = btnKills;
    }

    public JTable getTableMsg() {
        return tableMsg;
    }

    public void setTableMsg(JTable tableMsg) {
        this.tableMsg = tableMsg;
    }

    public Vector<Vector<String>> getVerVectors() {
        return verVectors;
    }

    public void setVerVectors(Vector<Vector<String>> verVectors) {
        this.verVectors = verVectors;
    }

    public MountPanelBtn getBtnRelease() {
        return btnRelease;
    }

    public void setBtnRelease(MountPanelBtn btnRelease) {
        this.btnRelease = btnRelease;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public void setTableModel(DefaultTableModel tableModel) {
        this.tableModel = tableModel;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public NewPart getNewPart() {
        return newPart;
    }

    public void setNewPart(NewPart newPart) {
        this.newPart = newPart;
    }

    public BigDecimal getSe() {
        return se;
    }

    public void setSe(BigDecimal se) {
        this.se = se;
    }

    public int getMountid() {
        return mountid;
    }

    public void setMountid(int mountid) {
        this.mountid = mountid;
    }
}
