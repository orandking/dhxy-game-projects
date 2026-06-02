package org.come.Jpanel;

import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.come.Frame.LingbaoJframe;
import org.come.gltools.HuanPiConfig;
import org.come.mouslisten.LingFaFanYeMouslisten;
import org.come.until.CutButtonImage;

import com.tool.btn.FormsOnOffBtn;
import com.tool.btn.LingBaoBtn;
import com.tool.btn.LingbaoPagingBtn;
import com.tool.role.RoleLingFa;
import com.tool.tcpimg.UIUtils;

public class LingbaoJpanel extends JPanel {

    private LingbaoJframe lingbaoJframe;
    private LingbaoCardJpanel lingbaoCardJpanel;

    private LingBaoBtn btnEquipment,// 灵宝装备
            btnAttribute;// 灵宝属性

    private LingbaoPagingBtn btnLast1,// 灵宝上一页按钮
            btnNext1,// 灵宝下一页按钮
            btnLast2,// 法宝上一页按钮
            btnNext2;// 法宝下一页按钮

    private JLabel[] LingbaoListLabel = new JLabel[8];// 用来存放8个灵宝表格
    private JLabel[] MagicListLabel = new JLabel[8];// 用来存放8个法宝表格
    FormsOnOffBtn offBtn;
    public LingbaoJpanel(LingbaoJframe lingbaoJframe) throws Exception {

        this.lingbaoJframe = lingbaoJframe;
        this.setPreferredSize(new Dimension(542, 475));
        lingbaoCardJpanel = new LingbaoCardJpanel();
        this.setBackground(UIUtils.Color_BACK);
        this.setLayout(null);
        // 关闭按钮事件
        offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 43);
        offBtn.setBounds(542 - 37, 10, 25, 25);
        this.add(offBtn);
        // 灵宝装备
        btnEquipment = new LingBaoBtn("inkImg/button/B82.png", 1, 1, this);
        btnEquipment.setBounds(41, 39, 30, 80);
        this.add(btnEquipment);
        // 灵宝属性
        btnAttribute = new LingBaoBtn("inkImg/button/B81.png", 1, 2, this);
        btnAttribute.setBounds(41, 39 + 82, 30, 80);
        btnAttribute.setHorizontalTextPosition(SwingConstants.CENTER);

        this.add(btnAttribute);
        this.add(lingbaoCardJpanel);

        // 存放灵宝的表格1~8
        // 存放法宝的表格1~8
        for (int i = 0; i < 8; i++) {

            LingbaoListLabel[i] = new JLabel();
            MagicListLabel[i] = new JLabel();

            LingbaoListLabel[i].setBounds(73 + i % 4 * 51, 332 + i / 4 * 50, 50, 49);
            LingbaoListLabel[i].addMouseListener(new LingFaFanYeMouslisten(true, i));
            MagicListLabel[i].setBounds(307 + i % 4 * 51, 332 + i / 4 * 50, 50, 49);
            MagicListLabel[i].addMouseListener(new LingFaFanYeMouslisten(false, i));
            this.add(LingbaoListLabel[i]);
            this.add(MagicListLabel[i]);

        }
        // 灵宝上一页按钮
        btnLast1 = new LingbaoPagingBtn("inkImg/button/10.png", 1, 0, null);
        btnLast1.setBounds(241, 434, 18, 18);
        this.add(btnLast1);

        // 灵宝下一页按钮
        btnNext1 = new LingbaoPagingBtn("inkImg/button/9.png", 1, 1, null);
        btnNext1.setBounds(261, 434, 18, 18);
        this.add(btnNext1);

        // 法宝上一页按钮
        btnLast2 = new LingbaoPagingBtn("inkImg/button/10.png", 1, 2, null);
        btnLast2.setBounds(473, 434, 18, 18);
        this.add(btnLast2);

        // 法宝下一页按钮
        btnNext2 = new LingbaoPagingBtn("inkImg/button/9.png", 1, 3, null);
        btnNext2.setBounds(493, 434, 18, 18);
        this.add(btnNext2);

    }

    /** 灵宝判断上下页能否点击 */
    public void isChangePageLing() {
        if (this.getBtnNext1().getBtn() != 1) {
            this.getBtnNext1().setBtn(1);
            this.getBtnNext1().setIcon(CutButtonImage.getImage("inkImg/button/9.png", 18, 54));
        }
        if (this.getBtnLast1().getBtn() != 1) {
            this.getBtnLast1().setBtn(1);
            this.getBtnLast1().setIcon(CutButtonImage.getImage("inkImg/button/10.png", 18, 54));
        }
        if (RoleLingFa.getRoleLingFa().getLingNum() == 0) {
            this.getBtnLast1().setBtn(-1);
            this.getBtnLast1().setIcon(CutButtonImage.getImage("inkImg/button/61.png", 18, 18));
        }
        if ((RoleLingFa.getRoleLingFa().getLingNum() + 1) * 8 > RoleLingFa.getRoleLingFa().getLingBaos().length
                || RoleLingFa.getRoleLingFa().getLingBaos()[(RoleLingFa.getRoleLingFa().getLingNum() + 1) * 8] == null) {
            this.getBtnNext1().setBtn(-1);
            this.getBtnNext1().setIcon(CutButtonImage.getImage("inkImg/button/60.png", 18, 18));
        }
    }

    /** 法宝判断上下页能否点击 */
    public void isChangePageFa() {
        if (this.getBtnNext2().getBtn() != 1) {
            this.getBtnNext2().setBtn(1);
            this.getBtnNext2().setIcon(CutButtonImage.getImage("inkImg/button/9.png", 18, 54));
        }
        if (this.getBtnLast2().getBtn() != 1) {
            this.getBtnLast2().setBtn(1);
            this.getBtnLast2().setIcon(CutButtonImage.getImage("inkImg/button/10.png", 18, 54));
        }
        if (RoleLingFa.getRoleLingFa().getFaNum() == 0) {
            this.getBtnLast2().setBtn(-1);
            this.getBtnLast2().setIcon(CutButtonImage.getImage("inkImg/button/61.png", 18, 18));
        }
        if ((RoleLingFa.getRoleLingFa().getFaNum() + 1) * 8 > RoleLingFa.getRoleLingFa().getFaBaos().length
                || RoleLingFa.getRoleLingFa().getFaBaos()[(RoleLingFa.getRoleLingFa().getFaNum() + 1) * 8] == null) {
            this.getBtnNext2().setBtn(-1);
            this.getBtnNext2().setIcon(CutButtonImage.getImage("inkImg/button/60.png", 18, 18));
        }
    }

    private ImageIcon iconBack;

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        if (iconBack == null) {
            iconBack = new ImageIcon("inkImg/background/77.png");
        }
        //灵宝界面皮肤切换 313611232
        if(HuanPiConfig.pifuType==1){
            g.drawImage(iconBack.getImage(), 0, 0, 542, 475, this);
            RoleLingFa.getRoleLingFa().drawL(g, 73, 332);
            RoleLingFa.getRoleLingFa().drawF(g, 307, 332);
        }else{
            g.drawImage(iconBack.getImage(), 0, 0, 512, 496, this);
            RoleLingFa.getRoleLingFa().drawL(g, 46, 345);
            RoleLingFa.getRoleLingFa().drawF(g, 280, 345);
        }

    }

    public LingbaoJframe getLingbaoJframe() {
        return lingbaoJframe;
    }

    public void setLingbaoJframe(LingbaoJframe lingbaoJframe) {
        this.lingbaoJframe = lingbaoJframe;
    }

    public LingbaoCardJpanel getLingbaoCardJpanel() {
        return lingbaoCardJpanel;
    }

    public void setLingbaoCardJpanel(LingbaoCardJpanel lingbaoCardJpanel) {
        this.lingbaoCardJpanel = lingbaoCardJpanel;
    }

    public LingbaoPagingBtn getBtnLast1() {
        return btnLast1;
    }

    public void setBtnLast1(LingbaoPagingBtn btnLast1) {
        this.btnLast1 = btnLast1;
    }

    public LingbaoPagingBtn getBtnNext1() {
        return btnNext1;
    }

    public void setBtnNext1(LingbaoPagingBtn btnNext1) {
        this.btnNext1 = btnNext1;
    }

    public LingbaoPagingBtn getBtnLast2() {
        return btnLast2;
    }

    public void setBtnLast2(LingbaoPagingBtn btnLast2) {
        this.btnLast2 = btnLast2;
    }

    public LingbaoPagingBtn getBtnNext2() {
        return btnNext2;
    }

    public void setBtnNext2(LingbaoPagingBtn btnNext2) {
        this.btnNext2 = btnNext2;
    }

    public JLabel[] getLingbaoListLabel() {
        return LingbaoListLabel;
    }

    public void setLingbaoListLabel(JLabel[] lingbaoListLabel) {
        LingbaoListLabel = lingbaoListLabel;
    }

    public JLabel[] getMagicListLabel() {
        return MagicListLabel;
    }

    public void setMagicListLabel(JLabel[] magicListLabel) {
        MagicListLabel = magicListLabel;
    }

    public LingBaoBtn getBtnEquipment() {
        return btnEquipment;
    }

    public void setBtnEquipment(LingBaoBtn btnEquipment) {
        this.btnEquipment = btnEquipment;
    }

    public LingBaoBtn getBtnAttribute() {
        return btnAttribute;
    }

    public void setBtnAttribute(LingBaoBtn btnAttribute) {
        this.btnAttribute = btnAttribute;
    }

    public ImageIcon getIconBack() {
        return iconBack;
    }

    public void setIconBack(ImageIcon iconBack) {
        this.iconBack = iconBack;
    }

    public FormsOnOffBtn getOffBtn() {
        return offBtn;
    }

    public void setOffBtn(FormsOnOffBtn offBtn) {
        this.offBtn = offBtn;
    }
}
