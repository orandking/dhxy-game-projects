package org.skill.panel;

import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import org.come.Jpanel.CharacterMeridiansMainJpanel;
import org.come.bean.LoginResult;
import org.come.until.CutButtonImage;
import org.skill.btn.SkillMainBtn;

import com.tool.btn.FormsOnOffBtn;
import com.tool.role.RoleData;

/**
 * 技能主面板
 * 
 * @author Administrator
 * 
 */
public class SkillMainPanel extends JPanel {
    private SkillMainBtn[] mainBtns;
    private SkillSMGatePanel divisionGatePanel;
    private CopyOfSkillTYCPanel copyOfSkillTYCPanel;
    private CharacterMeridiansMainJpanel meridiansMainJpanel;
    private FmPanel fmPanel;
    public SkillMainPanel() {
        this.setPreferredSize(new Dimension(602, 425));
        this.setOpaque(false);
        this.setLayout(null);
        // 关闭按钮事件
        FormsOnOffBtn offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 82);
        offBtn.setBounds(602 - 37, 10, 25, 25);
        this.add(offBtn);
        mainBtns = new SkillMainBtn[4];
        for (int i = 0; i < mainBtns.length; i++) {
            mainBtns[i] = new SkillMainBtn(null, 1, i, this);
            mainBtns[i].setBounds(51 + 72 * i, 24, 70, 35);
            this.add(mainBtns[i]);
        }
        divisionGatePanel = new SkillSMGatePanel();
        divisionGatePanel.setVisible(false);
        this.add(divisionGatePanel);
        copyOfSkillTYCPanel = new CopyOfSkillTYCPanel();
        copyOfSkillTYCPanel.setVisible(false);
        this.add(copyOfSkillTYCPanel);
        meridiansMainJpanel = new CharacterMeridiansMainJpanel();
        meridiansMainJpanel.setVisible(false);
        this.add(meridiansMainJpanel);
        fmPanel = new FmPanel();//法门
        fmPanel.setVisible(false);
        this.add(fmPanel);
    }

    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null) {
            icon = new ImageIcon("inkImg/background/54.png");
        }
        g.drawImage(icon.getImage(), 0, 0, 602, 425, this);
    }

    private int typeBtn;

    /** 选项按钮点击 */
    public void changeBtnPanel(int typeBtn) {
        // if (this.typeBtn==typeBtn) {return;}
        this.typeBtn = typeBtn;
        for (int i = 0; i < mainBtns.length; i++) {
            try {
                mainBtns[i].setIcons(CutButtonImage.cuts(getBtnPanelPath(i, i == this.typeBtn)));
                if (i == 0) {
                    divisionGatePanel.setVisible(i == this.typeBtn);
                } else if (i == 1) {
                    copyOfSkillTYCPanel.setVisible(i == this.typeBtn);
                }else if(i == 2){
                    meridiansMainJpanel.setVisible(i == this.typeBtn);
                }else if(i==3){
                    fmPanel.setVisible(i == this.typeBtn);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (this.typeBtn == 0) {
            LoginResult loginResult = RoleData.getRoleData().getLoginResult();
            divisionGatePanel.getRaceSkillPanel(loginResult.getRace_id(), loginResult.getSex());
        } else if (this.typeBtn == 1) {
            copyOfSkillTYCPanel.changeBtnPanel(0);
        }else if(this.typeBtn == 2){
            meridiansMainJpanel.refreshAllAttribute();
        }else if(this.typeBtn == 3){
            LoginResult loginResult = RoleData.getRoleData().getLoginResult();
            fmPanel.getRaceSkillPanel(loginResult.getRace_id(), loginResult.getSex());
            //法门
        }
    }

    /** 获取选项卡路径 ture选中 */
    public String getBtnPanelPath(int btn, boolean is) {
        StringBuffer buffer = new StringBuffer();
        buffer.append("inkImg/button/B");
        int num = 0;
        if(btn == 0){
            num = 63;
        }else if(btn == 1){
            num = 65;
        }else if(btn == 2){
            num = 323;
        }else if(btn == 3){
            num = 377;
        }
        if (!is) {
            num++;
        }
        buffer.append(num + ".png");
        System.out.println(num+".png");
        return buffer.toString();
    }

    public SkillSMGatePanel getDivisionGatePanel() {
        return divisionGatePanel;
    }

    public void setDivisionGatePanel(SkillSMGatePanel divisionGatePanel) {
        this.divisionGatePanel = divisionGatePanel;
    }

    public CharacterMeridiansMainJpanel getMeridiansMainJpanel() {
        return meridiansMainJpanel;
    }

    public void setMeridiansMainJpanel(CharacterMeridiansMainJpanel meridiansMainJpanel) {
        this.meridiansMainJpanel = meridiansMainJpanel;
    }

    public FmPanel getFmPanel() {
        return fmPanel;
    }

    public void setFmPanel(FmPanel fmPanel) {
        this.fmPanel = fmPanel;
    }

    public int getTypeBtn() {
        return typeBtn;
    }

    public void setTypeBtn(int typeBtn) {
        this.typeBtn = typeBtn;
    }
    
}
