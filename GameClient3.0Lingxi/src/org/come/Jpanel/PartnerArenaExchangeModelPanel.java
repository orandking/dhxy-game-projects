package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.math.BigDecimal;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.come.model.Achieve;
import org.come.until.CutButtonImage;
import org.come.until.GoodsListFromServerUntil;

import com.tool.ModerateTask.TaskRoleData;
import com.tool.btn.PartnerArenaBtn;
import com.tool.tcpimg.UIUtils;

/**
 * @author HGC<br>
 * @time 2020年3月20日 下午2:50:08<br>
 * @class 类名:PartnerArenaExchangeModelPanel 伙伴竞技兑换Model面板 <br>
 */
public class PartnerArenaExchangeModelPanel extends JPanel {

    private JLabel labImg, labName;
    private PartnerArenaBtn btnGet;

    private Achieve achieve;

    public PartnerArenaExchangeModelPanel() {
        setPreferredSize(new Dimension(203, 68));
        setLayout(null);
        setOpaque(false);

        getLabImg();
        getLabName();
        getBtnGet();
    }

    /** 展示面板 */
    public void showView(Achieve achieve, int winNum) {
        this.achieve = achieve;
        if(achieve == null)return;
        labName.setForeground(UIUtils.getColor(achieve.getColor()));
        labName.setText(achieve.getName());
        labImg.setIcon(GoodsListFromServerUntil.imgpathAdaptive(achieve.getSkin(),55,53));
        refreshView(winNum);
    }
    
    /**刷新面板*/
    public void refreshView(int winNum){
        if(achieve == null){
            return;
        }
        BigDecimal paln = new BigDecimal(winNum).divide(new BigDecimal(achieve.getNum()), 2, BigDecimal.ROUND_DOWN);
        paln = paln.multiply(new BigDecimal(115)).setScale(0, BigDecimal.ROUND_DOWN);
        expNum = paln.intValue() > 115 ? 115 : paln.intValue();
        // 获取是否领取
        int sumReceive = TaskRoleData.SumReceive(4, 3);
        int num = ((sumReceive >> achieve.getId()) & 0x01);
        if (num == 1) {
            btnGet.setIcon(CutButtonImage.getImage("inkImg/button/36.png", 34, 17));
            btnGet.setBtn(-1);
            btnGet.setText("已领");
        } else {
            if (winNum > achieve.getNum()) {
                try {
                    btnGet.setIcons(CutButtonImage.cuts("inkImg/button/2.png"));
                } catch (Exception e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                btnGet.setBtn(1);
                btnGet.setText("领取");
            } else {
                btnGet.setIcon(CutButtonImage.getImage("inkImg/button/36.png", 34, 17));
                btnGet.setBtn(-1);
                btnGet.setText("领取");

            }
        }
    }
    
    

    private ImageIcon icon;
    private ImageIcon expImg;
    private int expNum = 1;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null) {
            icon = new ImageIcon("inkImg/background/S182.png");
        }
        g.drawImage(icon.getImage(), 0, 0, 203, 68, null);
        if (expImg == null) {
            expImg = CutButtonImage.getImage("inkImg/background/S28.png", -1, -1);
        }
        g.drawImage(expImg.getImage(), 74, 44, expNum, 12, this);
    }

    public JLabel getLabImg() {
        if (labImg == null) {
            labImg = new JLabel();
            labImg.setBounds(8, 7, 55, 53);
            this.add(labImg);
        }
        return labImg;
    }

    public void setLabImg(JLabel labImg) {
        this.labImg = labImg;
    }

    public JLabel getLabName() {
        if (labName == null) {
            labName = new JLabel("初来乍到");
            labName.setForeground(Color.white);
            labName.setFont(UIUtils.TEXT_FONT);
            labName.setBounds(74, 10, 80, 20);
            this.add(labName);
        }
        return labName;
    }

    public void setLabName(JLabel labName) {
        this.labName = labName;
    }

    public PartnerArenaBtn getBtnGet() {
        if (btnGet == null) {
            btnGet = new PartnerArenaBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, "领取", UIUtils.TEXT_FONT, 4,
                    this);
            btnGet.setBounds(160, 14, 34, 17);
            this.add(btnGet);
        }
        return btnGet;
    }

    public void setBtnGet(PartnerArenaBtn btnGet) {
        this.btnGet = btnGet;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public Achieve getAchieve() {
        return achieve;
    }

    public void setAchieve(Achieve achieve) {
        this.achieve = achieve;
    }

    public ImageIcon getExpImg() {
        return expImg;
    }

    public void setExpImg(ImageIcon expImg) {
        this.expImg = expImg;
    }

    public int getExpNum() {
        return expNum;
    }

    public void setExpNum(int expNum) {
        this.expNum = expNum;
    }

}
