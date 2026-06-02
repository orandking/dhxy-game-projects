package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.RoleOperationPanelBtn;
import com.tool.tcpimg.UIUtils;
import org.come.gltools.HuanPiConfig;

public class SetPasswordJpanel extends JPanel implements MouseListener {

    private JTextArea passAreaText;// 设置密码框

    private RoleOperationPanelBtn btnSetPassword;// 设置密码按钮
    //皮肤切换 313611232
    FormsOnOffBtn offBtn;
    public SetPasswordJpanel() throws Exception {

        this.setPreferredSize(new Dimension(362, 316));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);

        // 关闭按钮事件
        offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 32);
        offBtn.setBounds(362 - 37, 10, 25, 25);
        this.add(offBtn);

        // 密码text初始化
        passAreaText = new JTextArea();
        passAreaText.setBounds(129, 64, 194, 16);
        passAreaText.setOpaque(false);
        passAreaText.setBackground(new Color(0, 0, 0, 0));
        // passAreaText.setOpaque(true);
        passAreaText.setForeground(Color.WHITE);
        passAreaText.setCaretColor(Color.white);
        this.add(passAreaText);
        // 设置设置密码按钮
        btnSetPassword = new RoleOperationPanelBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG,
                UIUtils.TEXT_HY16, "设置密码");
        btnSetPassword.setBounds(143, 246, 100, 26);
        this.add(btnSetPassword);

    }

    ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // 设置密码背景
        if (icon == null)
            icon = new ImageIcon("inkImg/background/S91.png");

        //皮肤切换 313611232
        if(HuanPiConfig.pifuType==1){
            g.drawImage(icon.getImage(), 0, 0, 362, 316, this);
        }else{
            g.drawImage(icon.getImage(), 0, 0, 300, 171, this);
        }

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    public FormsOnOffBtn getOffBtn() {
        return offBtn;
    }

    public void setOffBtn(FormsOnOffBtn offBtn) {
        this.offBtn = offBtn;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public JTextArea getPassAreaText() {
        return passAreaText;
    }

    public void setPassAreaText(JTextArea passAreaText) {
        this.passAreaText = passAreaText;
    }

    public RoleOperationPanelBtn getBtnSetPassword() {
        return btnSetPassword;
    }

    public void setBtnSetPassword(RoleOperationPanelBtn btnSetPassword) {
        this.btnSetPassword = btnSetPassword;
    }

}
