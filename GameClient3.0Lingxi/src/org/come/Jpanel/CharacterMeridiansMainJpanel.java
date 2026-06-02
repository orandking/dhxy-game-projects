package org.come.Jpanel;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.Vector;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.come.Frame.MsgJframe;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;
import org.come.until.Util;
import org.soaring.btn.CharacterMeridiansBtn;

import com.tool.role.BaseMeridians;
import com.tool.role.RoleData;
import com.tool.role.RoleProperty;
import com.tool.tcpimg.UIUtils;

/**
 * @author HGC<br>
 * @time 2020年5月13日 下午4:56:06<br>
 * @class 类名:CharacterMeridiansMainJpanel 人物经脉修炼主面板 编号:<br>
 */
public class CharacterMeridiansMainJpanel extends JPanel {
    // 交信 对应 经脉编号 12
    // 然谷 对应 经脉编号 11
    // 横谷 对应 经脉编号 10
    // 乳根 对应 经脉编号 9
    // 晴明 对应 经脉编号 8
    // 盆缺 对应 经脉编号 7
    // 梁门 对应 经脉编号 6
    // 横鼻 对应 经脉编号 5
    // 足三里 对应 经脉编号 4
    // 解溪 对应 经脉编号 3
    // 冲阳 对应 经脉编号 2
    // 属兑 对应 经脉编号 1
    private JLabel labName, labQuality, labLvl, labExp, labAttribute, labIntegral, labxianyu;
    private JLabel[] labMeridians, labValue;
    private BigDecimal money = new BigDecimal("5000000");
    private String exp = "8000000";
    private String chongwu = "500";
    private CharacterMeridiansBtn btnRedo, btnPractice, btnSeepUp;
    private int ChooseNum = -1,moneyType = 0;
    
    public CharacterMeridiansMainJpanel() {
//        49, 78, 600, 300
        this.setBounds(47, 60, 524, 347);
        setOpaque(false);
        setLayout(null);

        // getListOne();
        getLabValue();
        getLabLvl();
        getLabName();
        getLabQuality();
        getLabExp();
        getLabAttribute();
        getBtnPractice();
        getBtnRedo();
        getBtnSeepUp();
        getLabIntegral();
        getLabMeridians();
        getLabxianyu();
//        refreshAllAttribute();
    }

    // 属性加成公式
    // RoleProperty.getRoleProperty().meridiansVector.get(0)
    // RoleData.getRoleData().getLoginResult().getScoretype("水陆积分")
    
    public void refreshAllAttribute(){
        ChooseNum = -1;
        Vector<BaseMeridians> meridiansVector = RoleProperty.getRoleProperty().meridiansVector;
        int size = meridiansVector.size();
//        labIntegral.setText("10/"+RoleData.getRoleData().getLoginResult().getScoretype("勇者积分"));
        labIntegral.setText(RoleData.getRoleData().getLoginResult().getScoretype("勇者积分")+"/10");
        if(moneyType == 1){
            labxianyu.setText(String.valueOf(RoleData.getRoleData().getLoginResult().getCodecard()));
        }
        for (int i = 0, len = labMeridians.length; i < len; i++) {
            if(i<size){
                BaseMeridians baseMeridians = meridiansVector.get(i);
                labMeridians[i].setIcon(CutButtonImage.getImage("img/soaringSkill/dot.png", -1, -1));
                labValue[i].setForeground(new Color(255,215,0));
                if (baseMeridians.getKey().equals("法术熟练")) {
                	labValue[i].setText(baseMeridians.getKey()+":"+(int)baseMeridians.getKeyValue());
                } else  if (baseMeridians.getKey().endsWith("闪避") || baseMeridians.getKey().startsWith("抗") || baseMeridians.getKey().equals("HP") || baseMeridians.getKey().equals("MP") || baseMeridians.getKey().equals("AP") || baseMeridians.getKey().equals("SP")) {
                	labValue[i].setText(baseMeridians.getKey()+":"+String.format("%.1f", baseMeridians.getKeyValue()));
                } else  if (baseMeridians.getKey().indexOf("伤害减免") > -1) {
                	labValue[i].setText(baseMeridians.getKey().replace("伤害减免", "减免")+":"+String.format("%.1f", baseMeridians.getKeyValue()));
                } else {
                	labValue[i].setText(baseMeridians.getKey()+":"+String.format("%.2f", baseMeridians.getKeyValue()));
                }
            }else{
                labMeridians[i].setIcon(null);
                labValue[i].setText(null);
            }
        }
        refreshMeridians(null);
    }
    /**获取经脉名称*/
    public String getMeridians(int value){
        return value==1?"属兑":value==2?"冲阳":value==3?"解溪":value==4?"足三里":value==5?"横鼻":value==6?"梁门":
               value==7?"盆缺":value==8?"晴明":value==9?"乳根":value==10?"横谷":value==11?"然谷":"交信";
    }
    
    /**获取十级品质*/
    public String getQuality(int value){
        return value==1?"平平无奇":value==2?"初学乍练":value==3?"初窥门径":value==4?"略有小成":value==5?"驾轻就熟":value==6?"融会贯通":
               value==7?"炉火纯青":value==8?"出类拔萃":value==9?"神乎其技":"道心长存";
    }
    
    /** 品质颜色区分 绿色=其余 蓝色>60 紫色>75 橙色>90 */
    public Color getQualityColor(int quality) {
        if (quality > 9) {
            return Color.orange;
        } else if (quality > 6) {
            return UIUtils.getColor("#CEE82EE");
        } else if (quality > 3) {
            return UIUtils.getColor("#C00FFFF");
        } else {
            return Color.green;
        }
    }
    /**服务器刷新面板*/
    public void serverRefreshView(BaseMeridians baseMeridians){
        int bh = baseMeridians.getBh()-1;
        if(labMeridians[bh].getIcon()==null){
            labMeridians[bh].setIcon(CutButtonImage.getImage("img/soaringSkill/dot.png", -1, -1));
        }
        if(ChooseNum != bh){
            if(ChooseNum!= -1)
                labMeridians[ChooseNum].setIcon(CutButtonImage.getImage("img/soaringSkill/dot.png", -1, -1));
                ChooseNum = bh;
                labMeridians[ChooseNum].setIcon(CutButtonImage.getImage("img/soaringSkill/dotChoose.png", -1, -1));
        }
        labValue[bh].setForeground(new Color(255,215,0));
        if (baseMeridians.getKey().equals("法术熟练")) {
        	labValue[bh].setText(baseMeridians.getKey()+":"+(int)baseMeridians.getKeyValue());
        } else  if (baseMeridians.getKey().endsWith("闪避") || baseMeridians.getKey().startsWith("抗") || baseMeridians.getKey().equals("HP") || baseMeridians.getKey().equals("MP") || baseMeridians.getKey().equals("AP") || baseMeridians.getKey().equals("SP")) {
        	labValue[bh].setText(baseMeridians.getKey()+":"+String.format("%.1f", baseMeridians.getKeyValue()));
        } else  if (baseMeridians.getKey().indexOf("伤害减免") > -1) {
        	labValue[bh].setText(baseMeridians.getKey().replace("伤害减免", "减免")+":"+String.format("%.1f", baseMeridians.getKeyValue()));
        } else {
        	labValue[bh].setText(baseMeridians.getKey()+":"+String.format("%.2f", baseMeridians.getKeyValue()));
        }
        if(moneyType == 1){
            labxianyu.setText(String.valueOf(RoleData.getRoleData().getLoginResult().getCodecard()));
        }
//        labIntegral.setText("10/"+RoleData.getRoleData().getLoginResult().getScoretype("勇者积分"));
        labIntegral.setText(RoleData.getRoleData().getLoginResult().getScoretype("勇者积分")+"/10");
        refreshMeridians(baseMeridians);
    }
    
    /**刷新选中的经脉*/
    public void refreshMeridians(BaseMeridians baseMeridians){
        if(baseMeridians == null){
            labName.setText(null);
            labQuality.setText(null);
            labLvl.setText(null);
            labExp.setText(null);
            numExp=0;
            labAttribute.setText(null);
            return;
        }
        labName.setFont(UIUtils.TEXT_HY193);
        labName.setForeground(Color.white);
        labName.setText(getMeridians(ChooseNum+1));
        labMeridians[ChooseNum].setIcon(CutButtonImage.getImage("img/soaringSkill/dotChoose.png", -1, -1));
        labQuality.setText(getQuality(baseMeridians.getXs()));
        labQuality.setForeground(getQualityColor(baseMeridians.getXs()));
        int lvl = baseMeridians.getLvl();
        labLvl.setText("Lv "+String.valueOf(lvl));
        labExp.setForeground(new Color(255,215,0));
        labExp.setFont(UIUtils.TEXT_FONT1B);
        numExp = (int)(((double)baseMeridians.getUpExp(lvl))/baseMeridians.getNextExp(lvl)*185);
        numExp = numExp==0?1:numExp;
        if (lvl != 10) {
        	labExp.setText(baseMeridians.getUpExp(lvl)+"/"+baseMeridians.getNextExp(lvl));
        } else {
        	labExp.setText("登峰造极");
        	numExp = 168;
        }
        labAttribute.setText(baseMeridians.getKey()+":"+String.format("%.2f", baseMeridians.getKeyValue()));
       
    }

    private ImageIcon icon;
    private ImageIcon iconExp;
    private ImageIcon iconXianyu;
    private ImageIcon iconMoney;
    private int numExp;
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null) {
            icon = new ImageIcon("inkImg/background/S203.png");
        }
        g.drawImage(icon.getImage(), 0, 0, null);
        if (iconExp == null) {
            iconExp = new ImageIcon("img/soaringSkill/exp.png");
        }
        g.drawImage(iconExp.getImage(), 341, 202,numExp, 19, null);

        if (exp != null){
            g.setFont(UIUtils.TEXT_FONT1);
            g.setColor(Color.white);
            g.drawString(exp, 412, 242);
        }
        if (chongwu != null){
            g.setFont(UIUtils.TEXT_FONT1);
            g.setColor(Color.white);
            g.drawString(chongwu, 476, 189);
        }
        if (money != null)
            Util.drawPrice(g, money, 412, 288);
        if(moneyType == 1){
            if (iconXianyu == null) {
            	iconXianyu = new ImageIcon("inkImg/background/xianyu.png");
            }
            g.drawImage(iconXianyu.getImage(), 338, 277, null);
        }else if(moneyType == 0){
        	if (iconMoney == null) {
        		iconMoney = new ImageIcon("inkImg/background/jinqian.png");
            }
        	g.drawImage(iconMoney.getImage(), 338, 277, null);
        	Util.drawMoney(g, 412, 312);
        }
    }
    

    class MListener implements MouseListener {
        private int num;

        public MListener(int num) {
            super();
            this.num = num;
        }

        @Override
        public void mouseClicked(MouseEvent e) {

        }

        @Override
        public void mousePressed(MouseEvent e) {
            if (num >= RoleProperty.getRoleProperty().meridiansVector.size()) {
                SendMessageUntil.toServer(Agreement.getAgreement().rolechangeAgreement("X1"+(num+1)));
                return;
            }
            if(ChooseNum!= -1)
                labMeridians[ChooseNum].setIcon(CutButtonImage.getImage("img/soaringSkill/dot.png", -1, -1));
            ChooseNum = num;
            BaseMeridians baseMeridians = RoleProperty.getRoleProperty().meridiansVector.get(ChooseNum);
            if (baseMeridians != null) {
                refreshMeridians(baseMeridians);
            }
        }

        @Override
        public void mouseReleased(MouseEvent e) {
         
        }

        @Override
        public void mouseEntered(MouseEvent e) {
        	MsgJframe.getJframe().getJapnel().JM(getMeridians(num+1),labValue[num].getText());
        }

        @Override
        public void mouseExited(MouseEvent e) {
        	FormsManagement.HideForm(46);
        }
    }

    public JLabel[] getLabMeridians() {
        if (labMeridians == null) {

            labMeridians = new JLabel[12];
            for (int i = 0; i < labMeridians.length; i++) {
                labMeridians[i] = new JLabel();
                labMeridians[i].addMouseListener(new MListener(i));
                this.add(labMeridians[i]);
            }
            labMeridians[0].setBounds(85, 276, 10, 11);
            labMeridians[1].setBounds(93, 245, 10, 11);
            labMeridians[2].setBounds(138, 267, 10, 11);
            labMeridians[3].setBounds(179, 251, 10, 11);
            labMeridians[4].setBounds(155, 231, 10, 11);
            labMeridians[5].setBounds(120, 219, 10, 11);
            labMeridians[6].setBounds(132, 183, 10, 11);
            labMeridians[7].setBounds(169, 190, 10, 11);
            labMeridians[8].setBounds(187, 161, 10, 11);
            labMeridians[9].setBounds(152, 146, 10, 11);
            labMeridians[10].setBounds(125, 124, 10, 11);
            labMeridians[11].setBounds(93, 154, 10, 11);
        }
        return labMeridians;
    }

    public void setLabMeridians(JLabel[] labMeridians) {
        this.labMeridians = labMeridians;
    }

    public JLabel[] getLabValue() {
        if (labValue == null) {
            labValue = new JLabel[12];
            for (int i = 0; i < labValue.length; i++) {
                labValue[i] = new JLabel();
                labValue[i].setFont(UIUtils.TEXT_FONT);
                labValue[i].setBounds(335 + i % 2 * 100, 19 + i / 2 * 25, 130, 24);
                this.add(labValue[i]);
            }
        }
        return labValue;
    }

    public void setLabValue(JLabel[] labValue) {
        this.labValue = labValue;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public JLabel getLabName() {
        if (labName == null) {
            labName = new JLabel("", SwingConstants.LEFT);
            labName.setBounds(15, 15, 80, 20);
            labName.setForeground(Color.white);
            labName.setFont(UIUtils.TEXT_FONT1);
            this.add(labName);
        }
        return labName;
    }

    public void setLabName(JLabel labName) {
        this.labName = labName;
    }

    public JLabel getLabQuality() {
        if (labQuality == null) {
            labQuality = new JLabel("", SwingConstants.CENTER);
            labQuality.setBounds(230, 16, 90, 20);
            labQuality.setForeground(Color.white);
            labQuality.setFont(UIUtils.TEXT_HY192);
            this.add(labQuality);
        }
        return labQuality;
    }

    public void setLabQuality(JLabel labQuality) {
        this.labQuality = labQuality;
    }

    public JLabel getLabLvl() {
        if (labLvl == null) {
            labLvl = new JLabel("", SwingConstants.CENTER);
            labLvl.setBounds(252, 40, 60, 20);
            labLvl.setForeground(Color.white);
            labLvl.setFont(UIUtils.TEXT_HY192);
            this.add(labLvl);
        }
        return labLvl;
    }

    public void setLabLvl(JLabel labLvl) {
        this.labLvl = labLvl;
    }

    public JLabel getLabExp() {
        if (labExp == null) {
            labExp = new JLabel("", SwingConstants.CENTER);
            labExp.setBounds(350, 201, 170, 20);
            labExp.setForeground(Color.white);
            labExp.setFont(UIUtils.TEXT_FONT1);
            this.add(labExp);
        }
        return labExp;
    }

    public void setLabExp(JLabel labExp) {
        this.labExp = labExp;
    }

    public JLabel getLabAttribute() {
        if (labAttribute == null) {
            labAttribute = new JLabel("", SwingConstants.CENTER);
            labAttribute.setBounds(361, 198, 102, 13);
            labAttribute.setForeground(Color.white);
            labAttribute.setFont(UIUtils.TEXT_FONT);
            //this.add(labAttribute);
        }
        return labAttribute;
    }

    public void setLabAttribute(JLabel labAttribute) {
        this.labAttribute = labAttribute;
    }

    public BigDecimal getMoney() {
        return money;
    }

    public void setMoney(BigDecimal money) {
        this.money = money;
    }

    public CharacterMeridiansBtn getBtnRedo() {
        if (btnRedo == null) {
            btnRedo = new CharacterMeridiansBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16,"重悟", 0, this);
            btnRedo.setBounds(338, 172, 60, 26);
            this.add(btnRedo);
        }
        return btnRedo;
    }

    public void setBtnRedo(CharacterMeridiansBtn btnRedo) {
        this.btnRedo = btnRedo;
    }

    public CharacterMeridiansBtn getBtnPractice() {
        if (btnPractice == null) {
            btnPractice = new CharacterMeridiansBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16,"转换", 1, this);
            btnPractice.setBounds(338, 318, 60, 26);
            this.add(btnPractice);
        }
        return btnPractice;
    }

    public void setBtnPractice(CharacterMeridiansBtn btnPractice) {
        this.btnPractice = btnPractice;
    }

    public CharacterMeridiansBtn getBtnSeepUp() {
        if (btnSeepUp == null) {
            btnSeepUp = new CharacterMeridiansBtn("inkImg/button/32.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16,"修炼", 2, this);
            btnSeepUp.setBounds(450, 318, 60, 26);
            this.add(btnSeepUp);
        }
        return btnSeepUp;
    }

    public void setBtnSeepUp(CharacterMeridiansBtn btnSeepUp) {
        this.btnSeepUp = btnSeepUp;
    }

    public JLabel getLabIntegral() {
        if (labIntegral == null) {
            labIntegral = new JLabel();
            labIntegral.setBounds(412, 252, 132, 14);
            labIntegral.setForeground(Color.white);
            labIntegral.setFont(UIUtils.TEXT_FONT1);
            this.add(labIntegral);
        }
        return labIntegral;
    }

    public void setLabIntegral(JLabel labIntegral) {
        this.labIntegral = labIntegral;
    }

    public int getChooseNum() {
        return ChooseNum;
    }

    public void setChooseNum(int chooseNum) {
        ChooseNum = chooseNum;
    }

    public ImageIcon getIconExp() {
        return iconExp;
    }

    public void setIconExp(ImageIcon iconExp) {
        this.iconExp = iconExp;
    }

    public int getNumExp() {
        return numExp;
    }

    public void setNumExp(int numExp) {
        this.numExp = numExp;
    }

    public JLabel getLabxianyu() {
        if (labxianyu == null) {
            labxianyu = new JLabel();
            labxianyu.setBounds(412, 300, 109, 14);
            labxianyu.setForeground(Color.white);
            labxianyu.setFont(UIUtils.TEXT_FONT1);
            this.add(labxianyu);
        }
        return labxianyu;
    }

    public void setLabxianyu(JLabel labxianyu) {
        this.labxianyu = labxianyu;
    }

    public int getMoneyType() {
        return moneyType;
    }

    public void setMoneyType(int moneyType) {
        this.moneyType = moneyType;
    }

    public ImageIcon getIconMoney() {
        return iconMoney;
    }

    public void setIconMoney(ImageIcon iconMoney) {
        this.iconMoney = iconMoney;
    }
    

}
