package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JPasswordField;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.RoleOperationPanelBtn;
import com.tool.tcpimg.UIUtils;
import org.come.gltools.HuanPiConfig;

public class ChangePasswordJpanel extends JPanel {

    private JPasswordField Oldpassword,// 旧密码框
            Newpassword;// 新密码框
    private RoleOperationPanelBtn btnChangepwd;// 修改密码按钮
    //皮肤切换 313611232
    FormsOnOffBtn offBtn;
    public ChangePasswordJpanel() throws Exception {
        // 键盘监听
        this.setPreferredSize(new Dimension(362, 335));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);

        // 关闭按钮事件
        offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 21);
        offBtn.setBounds(362 - 37, 10, 25, 25);
        this.add(offBtn);

        Oldpassword = new JPasswordField();
        Oldpassword.setBounds(129, 64, 194, 16);
        Oldpassword.setForeground(Color.white);
        Oldpassword.setBackground(UIUtils.Color_BACK);
        Oldpassword.setCaretColor(Color.white);
        Oldpassword.setBorder(BorderFactory.createEmptyBorder());
        Oldpassword.setFont(new Font("微软雅黑", 1, 16));
        this.add(Oldpassword);

        Newpassword = new JPasswordField();
        Newpassword.setBounds(129, 92, 194, 16);
        Newpassword.setForeground(Color.white);
        Newpassword.setBackground(UIUtils.Color_BACK);
        Newpassword.setCaretColor(Color.white);
        Newpassword.setBorder(BorderFactory.createEmptyBorder());
        Newpassword.setFont(new Font("微软雅黑", 1, 16));
        this.add(Newpassword);

        btnChangepwd = new RoleOperationPanelBtn("inkImg/button/18.png", 1, UIUtils.COLOR_BTNPUTONG, UIUtils.TEXT_HY16,
                "修改密码");
        btnChangepwd.setBounds(135, 268, 100, 26);
        this.add(btnChangepwd);

    }

    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // 炼化
        if (icon == null)
            icon = new ImageIcon("inkImg/background/S80.png");
        //皮肤切换 313611232
        if(HuanPiConfig.pifuType==1){
            g.drawImage(icon.getImage(), 0, 0, 362, 335, this);
        }else{
            g.drawImage(icon.getImage(), 0, 0, 300, 171, this);
        }

    }

    public JPasswordField getOldpassword() {
        return Oldpassword;
    }

    public void setOldpassword(JPasswordField oldpassword) {
        Oldpassword = oldpassword;
    }

    public JPasswordField getNewpassword() {
        return Newpassword;
    }

    public void setNewpassword(JPasswordField newpassword) {
        Newpassword = newpassword;
    }

    public RoleOperationPanelBtn getBtnChangepwd() {
        return btnChangepwd;
    }

    public void setBtnChangepwd(RoleOperationPanelBtn btnChangepwd) {
        this.btnChangepwd = btnChangepwd;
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
}
