package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import org.come.bean.OneArenaNotes;
import org.come.bean.OneArenaRole;
import org.come.until.AnalysisString;
import org.come.until.CutButtonImage;
import org.come.until.Util;

import com.tool.btn.PartnerArenaBtn;
import com.tool.tcpimg.UIUtils;

/**
 * @author HGC<br>
 * @time 2020年3月19日 下午3:13:19<br>
 * @class 类名:PartnerArenaModelPanel 伙伴竞技排行榜model <br>
 */
public class PartnerArenaModelPanel extends JPanel implements MouseListener {

    private JLabel labImg, labNum, labName, labLvl, labUpDown, labUpDownNum, labTime;
    private PartnerArenaBtn btnChallenge;
    private OneArenaRole oneArenaRole;
    private int type;

    public PartnerArenaModelPanel() {
        setPreferredSize(new Dimension(220, 49));
        setLayout(null);
        setOpaque(false);
        this.setBackground(Color.gray);
        type = 0;
        getLabImg();
        getLabLvl();
        getLabName();
        getLabNum();
        getBtnChallenge();
        this.addMouseListener(this);
    }

    public PartnerArenaModelPanel(int type) {
        setPreferredSize(new Dimension(343, 41));
        setLayout(null);
        setOpaque(false);
        this.setBackground(Color.gray);
        this.type = type;
        getLabImgType();
        getLabLvlType();
        getLabNameType();
        getLabNumType();
        getLabUpDown();
        getLabUpDownNum();
        getLabTime();
        this.addMouseListener(this);
    }

    /** 展示挑战面板 */
    public void showView(OneArenaRole oneArenaRole,int type) {
        this.oneArenaRole = oneArenaRole;
        int lvl = oneArenaRole.getLvl();
        labLvl.setText(AnalysisString.lvl(lvl) + "级");
        int lvltrue = AnalysisString.lvltrue(lvl);
        labLvl.setForeground(UIUtils.getcolor(lvltrue));
        labName.setText(oneArenaRole.getName());
        int place = oneArenaRole.getPlace();
        labNum.setText(String.valueOf(place));
        labImg.setIcon(CutButtonImage.getImage("img/head/" + oneArenaRole.getSkin() + ".png", 39, 39));
        if(type != 0){
            if(type == -1 && place <= 5){
                btnChallenge.setVisible(false);
            }else{
                btnChallenge.setVisible(true);
            }
        }
    }

    /** 挑战记录面板展示 */
    public void showWarView(OneArenaNotes arenaNotes,BigDecimal roleId) {
        if(arenaNotes.getRole1().compareTo(roleId) == 0){
            refreshView(arenaNotes.getLvl2(), arenaNotes.getName2(), arenaNotes.getIsV() == 0 ? 1 : 2, arenaNotes.getPlace(), arenaNotes.getTime(), arenaNotes.getSkin2());
        }else if(arenaNotes.getRole2().compareTo(roleId) == 0){
            refreshView(arenaNotes.getLvl1(), arenaNotes.getName1(), arenaNotes.getIsV() == 0 ? 2 : 1, arenaNotes.getPlace(), arenaNotes.getTime(), arenaNotes.getSkin1());
        }
        
    }
    public void refreshView(int lvl, String name, int nextInt, int place, String time, String skin){
        labLvl.setText(AnalysisString.lvl(lvl) + "级");
        int lvltrue = AnalysisString.lvltrue(lvl);
        labLvl.setForeground(UIUtils.getcolor(lvltrue));
        labName.setText(name);
        if (nextInt == 1) {
            labNum.setForeground(Color.green);
            labNum.setText("胜");
            labUpDown.setIcon(CutButtonImage.getImage("inkImg/background/S183.png", -1, -1));
            labUpDownNum.setText("+" + place);
            labUpDownNum.setForeground(Color.green);
        } else {
            labNum.setForeground(Color.red);
            labNum.setText("负");
            labUpDown.setIcon(CutButtonImage.getImage("inkImg/background/S184.png", -1, -1));
            labUpDownNum.setText("-" + place);
            labUpDownNum.setForeground(Color.red);
        }
        labTime.setText(getTimes(time));
        labImg.setIcon(CutButtonImage.getImage("img/head/" + skin + ".png", 39, 39));
    }
    
    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public String getTimes(String str){
        String resultTimes = "";
        long date = 0;
        try {
            date = formatter.parse(str).getTime();
        } catch (ParseException e) {
            e.printStackTrace();
        }
        long timeNow = Util.getTime();
        long times = timeNow - date;
        long day = times / (24 * 60 * 60 * 1000);
        long hour = (times / (60 * 60 * 1000) - day * 24);
        long min = ((times / (60 * 1000)) - day * 24 * 60 - hour * 60);
        StringBuffer sb = new StringBuffer();
        if(day>0){
           sb.append(day);
           sb.append("天前");
        }else if (hour > 0) {
           sb.append(hour);
           sb.append("小时前");
        } else if (min > 0) {
           sb.append(min);
           sb.append("分钟前");
        } else {
           sb.append("刚刚");
        }
        resultTimes = sb.toString();
         return resultTimes;
     }

    private ImageIcon icon, iconBack;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null) {
            icon = CutButtonImage.getImage("inkImg/background/10.png", -1, -1);
        }
        if (type == 0) {
            if (iconBack == null) {
                iconBack = CutButtonImage.getImage("inkImg/background/S108.png", -1, -1);
            }
            g.drawImage(icon.getImage(), 37, 5, 39, 39, null);
            g.drawImage(iconBack.getImage(), 15, 48, 190, 1, null);
        } else if (type == 1) {
            if (iconBack == null) {
                iconBack = CutButtonImage.getImage("inkImg/background/S177.png", -1, -1);
            }
            g.drawImage(icon.getImage(), 90, 1, 39, 39, null);
            g.drawImage(iconBack.getImage(), 0, 40, 345, 1, null);
        }
    }

    public JLabel getLabImg() {
        if (labImg == null) {
            labImg = new JLabel();
            labImg.setBounds(38, 6, 37, 37);
            labImg.setOpaque(false);
            this.add(labImg);
        }
        return labImg;
    }

    public void setLabImg(JLabel labImg) {
        this.labImg = labImg;
    }

    public JLabel getLabNum() {
        if (labNum == null) {
            labNum = new JLabel("", SwingConstants.CENTER);
            labNum.setForeground(Color.yellow);
            labNum.setFont(UIUtils.TEXT_FONT);
            labNum.setBounds(0, 0, 37, 49);
            labNum.setOpaque(false);
            this.add(labNum);
        }
        return labNum;
    }

    public void setLabNum(JLabel labNum) {
        this.labNum = labNum;
    }

    public JLabel getLabName() {
        if (labName == null) {
            labName = new JLabel();
            labName.setBounds(80, 4, 100, 20);
            labName.setForeground(Color.white);
            labName.setFont(UIUtils.TEXT_FONT1);
            labName.setOpaque(false);
            this.add(labName);
        }
        return labName;
    }

    public void setLabName(JLabel labName) {
        this.labName = labName;
    }

    public JLabel getLabLvl() {
        if (labLvl == null) {
            labLvl = new JLabel();
            labLvl.setBounds(80, 28, 70, 20);
            labLvl.setOpaque(false);
            labLvl.setFont(UIUtils.TEXT_FONT1);
            this.add(labLvl);
        }
        return labLvl;
    }

    public void setLabLvl(JLabel labLvl) {
        this.labLvl = labLvl;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public PartnerArenaBtn getBtnChallenge() {
        if (btnChallenge == null) {
            btnChallenge = new PartnerArenaBtn("inkImg/button/2.png", 1, UIUtils.COLOR_BTNTEXT, "挑战",
                    UIUtils.TEXT_FONT, 3, this);
            btnChallenge.setBounds(175, 20, 34, 17);
            this.add(btnChallenge);
        }
        return btnChallenge;
    }

    public void setBtnChallenge(PartnerArenaBtn btnChallenge) {
        this.btnChallenge = btnChallenge;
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
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        this.setOpaque(true);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        this.setOpaque(false);
    }

    public OneArenaRole getOneArenaRole() {
        return oneArenaRole;
    }

    public void setOneArenaRole(OneArenaRole oneArenaRole) {
        this.oneArenaRole = oneArenaRole;
    }

    public ImageIcon getIconBack() {
        return iconBack;
    }

    public void setIconBack(ImageIcon iconBack) {
        this.iconBack = iconBack;
    }

    public JLabel getLabLvlType() {
        if (labLvl == null) {
            labLvl = new JLabel();
            labLvl.setBounds(130, 21, 70, 20);
            labLvl.setOpaque(false);
            labLvl.setFont(UIUtils.TEXT_FONT1);
            this.add(labLvl);
        }
        return labLvl;
    }

    public JLabel getLabNameType() {
        if (labName == null) {
            labName = new JLabel();
            labName.setBounds(130, 1, 120, 20);
            labName.setForeground(Color.white);
            labName.setFont(UIUtils.TEXT_FONT1);
            labName.setOpaque(false);
            this.add(labName);
        }
        return labName;
    }

    public JLabel getLabImgType() {
        if (labImg == null) {
            labImg = new JLabel();
            labImg.setBounds(90, 1, 37, 37);
            labImg.setOpaque(false);
            this.add(labImg);
        }
        return labImg;
    }

    public JLabel getLabNumType() {
        if (labNum == null) {
            labNum = new JLabel("", SwingConstants.CENTER);
            labNum.setFont(UIUtils.TEXT_RESULT);
            labNum.setBounds(0, 0, 49, 49);
            labNum.setOpaque(false);
            this.add(labNum);
        }
        return labNum;
    }

    public JLabel getLabUpDown() {
        if (labUpDown == null) {
            labUpDown = new JLabel();
            labUpDown.setBounds(60, 1, 19, 24);
            this.add(labUpDown);
        }
        return labUpDown;
    }

    public void setLabUpDown(JLabel labUpDown) {
        this.labUpDown = labUpDown;
    }

    public JLabel getLabUpDownNum() {
        if (labUpDownNum == null) {
            labUpDownNum = new JLabel("", SwingConstants.CENTER);
            labUpDownNum.setFont(UIUtils.TEXT_FONT);
            labUpDownNum.setBounds(50, 25, 40, 16);
            this.add(labUpDownNum);
        }
        return labUpDownNum;
    }

    public void setLabUpDownNum(JLabel labUpDownNum) {
        this.labUpDownNum = labUpDownNum;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public JLabel getLabTime() {
        if (labTime == null) {
            labTime = new JLabel();
            labTime.setBounds(250, 10, 90, 20);
            labTime.setForeground(Color.white);
            labTime.setFont(UIUtils.TEXT_FONT);
            this.add(labTime);
        }
        return labTime;
    }

    public void setLabTime(JLabel labTime) {
        this.labTime = labTime;
    }

}
