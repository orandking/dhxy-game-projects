package org.come.Jpanel;

import com.tool.btn.FormsOnOffBtn;
import com.tool.tcpimg.UIUtils;
import org.cbg.btn.TrslationBtn;
import org.cbg.panel.TraslationSelectOptionJpanel;
import org.come.Frame.TestSetupJframe;
import org.come.gltools.HuanPiConfig;
import org.come.mouslisten.SystemMouslisten;
import org.come.until.CutButtonImage;
import org.come.until.MySliderUI;
import org.come.until.ScrollUI;
import org.come.until.SrcollPanelUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class TestSetupJpanel extends JPanel implements MouseListener {

    private JLabel labFullscreen,// 全屏模式 1027*768
            labFullscreen1,//1366*768
            labWindow,// 窗口模式  800*600
            labMusic,// 音乐
            labSound,// 音效
            labPlayswitch,// 切磋开关
            labRefusemsg,// 拒绝陌生人消息
            labLetter,// 信件接收
            labJoinfriends,// 加入好友
            labReceiveitems,// 接收物品
            oldRole,// 旧版角色
            hongmu,// 红木
            quanpin,// 全屏法术
            labAcceptteam;// 接受组队
    private JSlider jSlider;// 银两拉动条
//    private TraslationSelectOptionJpanel chooseLeftModel;
//    private JLabel chooseLeft;
    // 选项下拉监听标志(下拉0，没下拉1) 排序标识（0默认排序 1升序 2降序）
//    private int leftFlag = 1;// ,showOrder = 0，rightFlag = 1
    /**
     * 左边下拉框选取的行数 ， 右边下拉框选取的行数
     */
    private Integer leftCont = 1;
    FormsOnOffBtn offBtn;
    public TestSetupJpanel() throws Exception {
        this.setPreferredSize(new Dimension(538, 354));
        this.setLayout(null);
        this.setOpaque(false);
        // 关闭按钮事件
        offBtn = new FormsOnOffBtn("inkImg/button/1.png", 1, 50);
        offBtn.setBounds(538 - 37, 10, 25, 25);
        this.add(offBtn);

        // 分辨率1024 X 768
        labFullscreen = new JLabel();
        labFullscreen.setBounds(264 + 20, 51 + 7, 16, 14);
        labFullscreen.addMouseListener(new SystemMouslisten(1));
        this.add(labFullscreen);
// 分辨率1366*768
        labFullscreen1 = new JLabel();
        labFullscreen1.setBounds(392 + 35, 31, 16, 14);
        labFullscreen1.addMouseListener(new SystemMouslisten(13));
        this.add(labFullscreen1);

        // 分辨率800 X 600
        labWindow = new JLabel();
        labWindow.setBounds(392 + 35, 51 + 7, 16, 14);
        labWindow.addMouseListener(new SystemMouslisten(0));
        this.add(labWindow);

        // 音乐
        labMusic = new JLabel();
        labMusic.setBounds(153 + 10, 88 + 9, 16, 14);
        labMusic.addMouseListener(new SystemMouslisten(2));
        this.add(labMusic);

        // 音效
        labSound = new JLabel();
        labSound.setBounds(392 + 37, 88 + 9, 16, 14);
        labSound.addMouseListener(new SystemMouslisten(3));
        this.add(labSound);

        // 切磋开关
        labPlayswitch = new JLabel();
        labPlayswitch.setBounds(153 + 10, 158 + 24, 16, 14);
        labPlayswitch.addMouseListener(new SystemMouslisten(4));
        this.add(labPlayswitch);

        // 拒绝陌生人消息
        labRefusemsg = new JLabel();
        labRefusemsg.setBounds(275 + 61, 158 + 24, 16, 14);
        labRefusemsg.addMouseListener(new SystemMouslisten(5));
        this.add(labRefusemsg);

        // 信件接收
        labLetter = new JLabel();
        labLetter.setBounds(153 + 10, 184 + 24, 16, 14);
        labLetter.addMouseListener(new SystemMouslisten(6));
        this.add(labLetter);

        // 加入好友
        labJoinfriends = new JLabel();
        labJoinfriends.setBounds(275 + 61, 184 + 24, 16, 14);
        labJoinfriends.addMouseListener(new SystemMouslisten(7));
        this.add(labJoinfriends);

        // 接收物品
        labReceiveitems = new JLabel();
        labReceiveitems.setBounds(153 + 10, 210 + 24, 16, 14);
        labReceiveitems.addMouseListener(new SystemMouslisten(8));
        this.add(labReceiveitems);

        //旧版角色
        oldRole = new JLabel();
        oldRole.setBounds(153 + 10, 236 + 24, 16, 14);
        oldRole.addMouseListener(new SystemMouslisten(10));
        this.add(oldRole);
        //红木
        hongmu = new JLabel();
        hongmu.setBounds(153 + 10, 262 + 24, 16, 14);
        hongmu.addMouseListener(new SystemMouslisten(11));
        this.add(hongmu);
        //全屏法术 313611232
        quanpin = new JLabel();
        quanpin.setBounds(275 + 61, 236 + 24, 16, 14);
        quanpin.addMouseListener(new SystemMouslisten(12));
        this.add(quanpin);
        // 接受组队
        labAcceptteam = new JLabel();
        labAcceptteam.setBounds(275 + 61, 210 + 24, 16, 14);
        labAcceptteam.addMouseListener(new SystemMouslisten(9));
        this.add(labAcceptteam);

        jSlider = new JSlider(SwingConstants.HORIZONTAL, 0, 100, 50);
        jSlider.setBounds(156, 126 + 19, 253 + 14, 5);
        jSlider.setBackground(UIUtils.Color_BACK);
        jSlider.setUI(new MySliderUI());

        jSlider.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseReleased(MouseEvent e) {
                super.mouseReleased(e);

                float sec = jSlider.getValue();

            }
        });
        this.add(jSlider);

        //皮肤切换 313611232
//        chooseLeft = new JLabel("水墨");
//        chooseLeft.setBounds(56, 20, 98, 20);
//        chooseLeft.setForeground(Color.white);
        String[] rowDataRight = { "水墨", "红木" };
//        chooseLeftModel = new TraslationSelectOptionJpanel(98, 120, "inkImg/background/15.png", rowDataRight);
//        chooseLeftModel.setBounds(52, 40, 98, 120);
//        chooseLeftModel.setVisible(false);
//        this.add(getChooseLeftArrows());
//        getChooseLeftArrows().addMouseListener(new MouseAdapter() {
//            @Override
//            public void mouseClicked(MouseEvent e) {
//                if (leftFlag == 1) {
//                    chooseLeftModel.setVisible(true);
//                    leftFlag = 0;
//                } else {
//                    chooseLeftModel.setVisible(false);
//                    leftFlag = 1;
//                }
//            }
//        });
        // 列表进行监听
//        chooseLeftModel.getJlist().addMouseListener(new MouseAdapter() {
//            @Override
//            public void mouseClicked(MouseEvent e) {
//                String getname = chooseLeftModel.getJlist().getSelectedValue();
//
//                HuanPiConfig huanPiConfig=new HuanPiConfig();
//                try{
//                    if(chooseLeft.getText().equals("水墨")){
//                        if (getname.equals("红木")){
//                            HuanPiConfig.pifuType=2;
//                            chooseLeftModel.getjScrollPane().getVerticalScrollBar().setUI(new ScrollUI());
//                            huanPiConfig.huanpi(2);
//
//                            icon = new ImageIcon("img/xy2uiimg/Setup.png");
//                            offBtn.setIcons(CutButtonImage.cuts("img/xy2uiimg/8_jpg.button.btn_close.jpg"));
//                            offBtn.setBounds(421, 0, 23, 23);
//                            labFullscreen.setBounds(264, 51, 13, 12);
//                            labWindow.setBounds(392, 51, 13, 12);
//                            labMusic.setBounds(153, 88, 13, 12);
//                            labSound.setBounds(392, 88, 13, 12);
//                            labPlayswitch.setBounds(153, 158, 13, 12);
//                            labRefusemsg.setBounds(275, 158, 13, 12);
//                            labLetter.setBounds(153, 192, 13, 12);
//                            labJoinfriends.setBounds(275, 192, 13, 12);
//                            labReceiveitems.setBounds(153, 225, 13, 12);
//                            labAcceptteam.setBounds(275, 225, 13, 12);
//                            chooseLeft.setBounds(56, 20, 98, 20);
//                            jSlider.setBounds(156, 126, 253, 5);
//                            chooseLeftModel.setBackPath("inkImg/background/15.png");
//                            TestSetupJframe.getTestSetupJframe().getClose().setIcons(CutButtonImage.cuts("inkimg/hongmu/1_png.button.btn_xy.png"));
//                            TestSetupJframe.getTestSetupJframe().getClose().setColors(UIUtils.COLOR_BTNPUTONG1);
//                            TestSetupJframe.getTestSetupJframe().getClose().setBounds(180, 240, 80, 26);
//                        }
//                    }
//                    if(chooseLeft.getText().equals("红木")){
//                        if(getname.equals("水墨")){
//                            HuanPiConfig.pifuType=1;
//                            chooseLeftModel.getjScrollPane().getVerticalScrollBar().setUI(new SrcollPanelUI());
//                            huanPiConfig.huanpi(1);
//                            icon = new ImageIcon("inkImg/background/S47-1.png");
//                            offBtn.setIcons(CutButtonImage.cuts("inkImg/button/1.png"));
//                            offBtn.setBounds(538 - 37, 10, 25, 25);
//                            labFullscreen.setBounds(264 + 22, 51 + 3, 16, 14);
//                            labWindow.setBounds(392 + 37, 51 + 3, 16, 14);
//                            labMusic.setBounds(153 + 10, 88 + 9, 16, 14);
//                            labSound.setBounds(392 + 37, 88 + 9, 16, 14);
//                            labPlayswitch.setBounds(153 + 10, 158 + 24, 16, 14);
//                            labRefusemsg.setBounds(275 + 61, 158 + 24, 16, 14);
//                            labLetter.setBounds(153 + 10, 184 + 24, 16, 14);
//                            labJoinfriends.setBounds(275 + 61, 192 + 34, 16, 14);
//                            labReceiveitems.setBounds(153 + 10, 210 + 24, 16, 14);
//                            labAcceptteam.setBounds(275 + 61, 225 + 46, 16, 14);
//                            chooseLeft.setBounds(56, 20, 98, 20);
//                            jSlider.setBounds(156, 126 + 19, 253 + 14, 5);
//                            chooseLeftModel.setBackPath("inkImg/background/15.png");
//                            TestSetupJframe.getTestSetupJframe().getClose().setIcons(CutButtonImage.cuts("inkImg/button/B60.png"));
//                            TestSetupJframe.getTestSetupJframe().getClose().setColors(UIUtils.COLOR_BTNPUTONG);
//                            TestSetupJframe.getTestSetupJframe().getClose().setBounds(235, 305, 92, 26);
//                        }
//                    }
//                }catch (Exception ee){
//
//                }
//                chooseLeft.setText(getname);
//                chooseLeftModel.setVisible(false);
//                leftFlag = 1;
//            }
//        });
//        this.add(chooseLeftModel, 10, 1);
//        this.add(chooseLeft);
    }

    private ImageIcon icon;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null)
            icon = new ImageIcon("inkImg/background/S47-2.png");

        // 设置面板
        //皮肤切换 313611232
        if(HuanPiConfig.pifuType==1){
            g.drawImage(icon.getImage(), 0, 0, 538, 354, this);
        }else{
            g.drawImage(icon.getImage(), 0, 0, 441, 283, this);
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

    public JLabel getLabFullscreen1() {
        return labFullscreen1;
    }

    public void setLabFullscreen1(JLabel labFullscreen1) {
        this.labFullscreen1 = labFullscreen1;
    }

    public JLabel getLabFullscreen() {
        return labFullscreen;
    }

    public void setLabFullscreen(JLabel labFullscreen) {
        this.labFullscreen = labFullscreen;
    }

    public JLabel getLabWindow() {
        return labWindow;
    }

    public void setLabWindow(JLabel labWindow) {
        this.labWindow = labWindow;
    }

    public JLabel getLabMusic() {
        return labMusic;
    }

    public void setLabMusic(JLabel labMusic) {
        this.labMusic = labMusic;
    }

    public JLabel getLabSound() {
        return labSound;
    }

    public void setLabSound(JLabel labSound) {
        this.labSound = labSound;
    }

    public JLabel getLabPlayswitch() {
        return labPlayswitch;
    }

    public void setLabPlayswitch(JLabel labPlayswitch) {
        this.labPlayswitch = labPlayswitch;
    }

    public JLabel getLabRefusemsg() {
        return labRefusemsg;
    }

    public void setLabRefusemsg(JLabel labRefusemsg) {
        this.labRefusemsg = labRefusemsg;
    }

    public JLabel getLabLetter() {
        return labLetter;
    }

    public void setLabLetter(JLabel labLetter) {
        this.labLetter = labLetter;
    }

    public JLabel getLabJoinfriends() {
        return labJoinfriends;
    }

    public void setLabJoinfriends(JLabel labJoinfriends) {
        this.labJoinfriends = labJoinfriends;
    }

    public JLabel getLabReceiveitems() {
        return labReceiveitems;
    }

    public void setLabReceiveitems(JLabel labReceiveitems) {
        this.labReceiveitems = labReceiveitems;
    }

    public JLabel getLabAcceptteam() {
        return labAcceptteam;
    }

    public void setLabAcceptteam(JLabel labAcceptteam) {
        this.labAcceptteam = labAcceptteam;
    }

    public JLabel getOldRole() {
        return oldRole;
    }

    public void setOldRole(JLabel oldRole) {
        this.oldRole = oldRole;
    }

    public JLabel getHongmu() {
        return hongmu;
    }

    public void setHongmu(JLabel hongmu) {
        this.hongmu = hongmu;
    }

    public JSlider getjSlider() {
        return jSlider;
    }

    public void setjSlider(JSlider jSlider) {
        this.jSlider = jSlider;
    }

//    public TraslationSelectOptionJpanel getChooseLeftModel() {
//        return chooseLeftModel;
//    }
//
//    public void setChooseLeftModel(TraslationSelectOptionJpanel chooseLeftModel) {
//        this.chooseLeftModel = chooseLeftModel;
//    }
//
//    public JLabel getChooseLeft() {
//        return chooseLeft;
//    }
//
//    public void setChooseLeft(JLabel chooseLeft) {
//        this.chooseLeft = chooseLeft;
//    }
//
//    public int getLeftFlag() {
//        return leftFlag;
//    }
//
//    public void setLeftFlag(int leftFlag) {
//        this.leftFlag = leftFlag;
//    }

    public Integer getLeftCont() {
        return leftCont;
    }

    public void setLeftCont(Integer leftCont) {
        this.leftCont = leftCont;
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

    public JLabel getQuanpin() {
        return quanpin;
    }

    public void setQuanpin(JLabel quanpin) {
        this.quanpin = quanpin;
    }

    public void setChooseLeftArrows(TrslationBtn chooseLeftArrows) {
        this.chooseLeftArrows = chooseLeftArrows;
    }

    private TrslationBtn  chooseLeftArrows;
    public TrslationBtn getChooseLeftArrows() {
        if (chooseLeftArrows == null) {
            chooseLeftArrows = new TrslationBtn("inkImg/button/8.png", 1);
            chooseLeftArrows.setBounds(134, 22, 18, 18);
            chooseLeftArrows.setOpaque(false);
        }
        return chooseLeftArrows;
    }
}
