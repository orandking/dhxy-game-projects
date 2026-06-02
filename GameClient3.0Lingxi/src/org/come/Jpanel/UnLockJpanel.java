package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.BorderFactory;
import javax.swing.GrayFilter;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JPasswordField;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.RoleOperationPanelBtn;
import com.tool.tcpimg.UIUtils;
import org.come.gltools.HuanPiConfig;

public class UnLockJpanel extends JPanel implements MouseListener {

    private JPasswordField textUnlockpwd;// 解锁密码

    private RoleOperationPanelBtn btnSureunlock;// 确定解锁

    ImageIcon imageIcon = new ImageIcon("img/123_副本.png");
    FormsOnOffBtn offBtn;
    public UnLockJpanel() throws Exception {
        this.setPreferredSize(new Dimension(362, 316));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);

        // 关闭按钮事件
        offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 33);
        offBtn.setBounds(362 - 37, 10, 25, 25);
        this.add(offBtn);

        // 解锁密码
        textUnlockpwd = new JPasswordField() {
            Image image = imageIcon.getImage();

            Image grayImage = GrayFilter.createDisabledImage(image);
            {
                setOpaque(false);
            } // instance initializer

            @Override
            public void paint(Graphics g) {

                // 背景图片
                g.drawImage(grayImage, 0, 0, this);

                super.paint(g);
            }
        };
        textUnlockpwd.setBounds(129, 64, 194, 16);
        textUnlockpwd.setForeground(Color.white);
        textUnlockpwd.setBackground(UIUtils.Color_BACK);
        textUnlockpwd.setBorder(BorderFactory.createEmptyBorder());
        textUnlockpwd.setCaretColor(Color.WHITE);
        textUnlockpwd.setFont(new Font("微软雅黑", 1, 16));
        this.add(textUnlockpwd);

        // 确定解锁
        btnSureunlock = new RoleOperationPanelBtn("inkImg/button/18.png", 1, "解  锁", null);
        btnSureunlock.setBounds(143, 246, 100, 26);
        this.add(btnSureunlock);
    }

    ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null)
            icon = new ImageIcon("inkImg/background/S92.png");

        // 道具栏
        //皮肤切换
        if(HuanPiConfig.pifuType==1){
            g.drawImage(icon.getImage(), 0, 0, 362, 316, this);
        }else{
            g.drawImage(icon.getImage(), 0, 0, 300, 128, this);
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

    public JPasswordField getTextUnlockpwd() {
        return textUnlockpwd;
    }

    public void setTextUnlockpwd(JPasswordField textUnlockpwd) {
        this.textUnlockpwd = textUnlockpwd;
    }

    public RoleOperationPanelBtn getBtnSureunlock() {
        return btnSureunlock;
    }

    public void setBtnSureunlock(RoleOperationPanelBtn btnSureunlock) {
        this.btnSureunlock = btnSureunlock;
    }

    public ImageIcon getImageIcon() {
        return imageIcon;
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
