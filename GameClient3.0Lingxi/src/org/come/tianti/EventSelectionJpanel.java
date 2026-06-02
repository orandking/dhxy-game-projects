package org.come.tianti;

import com.tool.tcpimg.UIUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

public class EventSelectionJpanel extends JPanel {

    // 背景图片
    private ImageIcon beijing;

    private EventSelecton laddBox;
    private EventSelecton petBox;
    private EventSelecton leagueBox;

    private JLabel ttBox_1_0;
    private JLabel ttBox_1_1;

    private JLabel ttBox_2_0;
    private JLabel ttBox_2_1;

    private JLabel ttBox_3_0;
    private JLabel ttBox_3_1;

    private Component component;

    public JLabel getTtBox_1_0() {
        return ttBox_1_0;
    }

    public void setTtBox_1_0(JLabel ttBox_1_0) {
        this.ttBox_1_0 = ttBox_1_0;
    }

    public JLabel getTtBox_1_1() {
        return ttBox_1_1;
    }

    public void setTtBox_1_1(JLabel ttBox_1_1) {
        this.ttBox_1_1 = ttBox_1_1;
    }

    public JLabel getTtBox_2_0() {
        return ttBox_2_0;
    }

    public void setTtBox_2_0(JLabel ttBox_2_0) {
        this.ttBox_2_0 = ttBox_2_0;
    }

    public JLabel getTtBox_2_1() {
        return ttBox_2_1;
    }

    public void setTtBox_2_1(JLabel ttBox_2_1) {
        this.ttBox_2_1 = ttBox_2_1;
    }

    public JLabel getTtBox_3_0() {
        return ttBox_3_0;
    }

    public void setTtBox_3_0(JLabel ttBox_3_0) {
        this.ttBox_3_0 = ttBox_3_0;
    }

    public JLabel getTtBox_3_1() {
        return ttBox_3_1;
    }

    public void setTtBox_3_1(JLabel ttBox_3_1) {
        this.ttBox_3_1 = ttBox_3_1;
    }

    public EventSelectionJpanel() {

        this.setPreferredSize(new Dimension(684, 455));
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);

        beijing = new ImageIcon("inkImg/background/ttBox.png");

        //天梯
        ttBox_1_0 = new JLabel();
        ttBox_1_0.setBounds(40, 30, 192, 378);
        ImageIcon Img_0_0 = new ImageIcon("inkImg/background/ttBox-1-0.png");
        ttBox_1_0.setIcon(Img_0_0);
        ttBox_1_0.addMouseListener(new EventSelectionMouseListener(this,1));

        ttBox_1_1 = new JLabel();
        ttBox_1_1.setBounds(40, 30, 192, 378);
        ImageIcon Img_0_1 =  new ImageIcon("inkImg/background/ttBox-1-1.png");
        ttBox_1_1.setIcon(Img_0_1);
        ttBox_1_1.setVisible(false);
        ttBox_1_1.addMouseListener(new EventSelectionMouseListener(this,1));

        //宠物比斗
        ttBox_2_0 = new JLabel();
        ttBox_2_0.setBounds(242, 30, 192, 378);
        ImageIcon Img_2_0 = new ImageIcon("inkImg/background/ttBox-2-0.png");
        ttBox_2_0.setIcon(Img_2_0);
        ttBox_2_0.addMouseListener(new EventSelectionMouseListener(this,2));

        ttBox_2_1 = new JLabel();
        ttBox_2_1.setBounds(242, 30, 192, 378);
        ImageIcon Img_2_1 =  new ImageIcon("inkImg/background/ttBox-2-1.png");
        ttBox_2_1.setIcon(Img_2_1);
        ttBox_2_1.setVisible(false);
        ttBox_2_1.addMouseListener(new EventSelectionMouseListener(this,2));

        //跨覅联赛
        ttBox_3_0 = new JLabel();
        ttBox_3_0.setBounds(444, 30, 192, 378);
        ImageIcon Img_3_0 = new ImageIcon("inkImg/background/ttBox-3-0.png");
        ttBox_3_0.setIcon(Img_3_0);
        ttBox_3_0.addMouseListener(new EventSelectionMouseListener(this,3));

        ttBox_3_1 = new JLabel();
        ttBox_3_1.setBounds(444, 30, 192, 378);
        ImageIcon Img_3_1 =  new ImageIcon("inkImg/background/ttBox-3-1.png");
        ttBox_3_1.setIcon(Img_3_1);
        ttBox_3_1.setVisible(false);
        ttBox_3_1.addMouseListener(new EventSelectionMouseListener(this,3));

        this.add(ttBox_1_0);
        this.add(ttBox_1_1);
        this.add(ttBox_2_1);
        this.add(ttBox_2_0);
        this.add(ttBox_3_1);
        this.add(ttBox_3_0);
    }


    class imgFocusListener implements FocusListener {
        EventSelecton eventSelecton;
        public imgFocusListener(EventSelecton eventSelecton) {
            this.eventSelecton = eventSelecton;
        }

        @Override
        public void focusGained(FocusEvent e) {
            eventSelecton.setIndex(1);
            ttBox_1_0.setBounds(30, 10, 192, 378);
            System.out.println("11111111111");
        }

        @Override
        public void focusLost(FocusEvent e) {
            eventSelecton.setIndex(0);
            System.out.println("22222222222222");
        }
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(beijing.getImage(), 0, 0, 684, 455, null);
//        ImageIcon icon = (ImageIcon)eventSelecton_1.getJLabel()[eventSelecton_1.getIndex()].getIcon();
//        g.drawImage(icon.getImage(), 0, 0, 684, 455, null);

    }


    public ImageIcon getBeijing() {
        return beijing;
    }

    public void setBeijing(ImageIcon beijing) {
        this.beijing = beijing;
    }

    public EventSelecton getLaddBox() {
        return laddBox;
    }

    public void setLaddBox(EventSelecton laddBox) {
        this.laddBox = laddBox;
    }

    public EventSelecton getPetBox() {
        return petBox;
    }

    public void setPetBox(EventSelecton petBox) {
        this.petBox = petBox;
    }

    public EventSelecton getLeagueBox() {
        return leagueBox;
    }

    public void setLeagueBox(EventSelecton leagueBox) {
        this.leagueBox = leagueBox;
    }
}
