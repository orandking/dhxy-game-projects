package org.come.worldmap;

import com.tool.btn.FormsOnOffBtn;
import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.UIUtils;
import org.apache.commons.lang.StringUtils;
import org.come.Jpanel.TestsmallmapJpanel;
import org.come.bean.*;
import org.come.entity.Goodstable;
import org.come.model.Gamemap;
import org.come.mouslisten.MListenerSmall;
import org.come.mouslisten.SmallMapBtnListener;
import org.come.until.CutButtonImage;
import org.come.until.SplitStringTool;
import org.come.until.UserMessUntil;
import org.come.until.Util;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.geom.Line2D;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TestscitymapJpanel extends JPanel {

    private int Dx = 0;
    private int Dy = 0;
    private String xy = "";
    private int w=0;
    private int h=0;
    private FormsOnOffBtn offBtn;
    SmallMapBtnListener[] smallMapBtnListener;
    public TestscitymapJpanel(TestscitymapJframe testscitymapJframe) throws IOException {
        this.setLayout(null);
        this.setBackground(UIUtils.Color_BACK);
        // 关闭按钮事件
        offBtn = new FormsOnOffBtn("inkImg/button/22.png", 1, 910);
        offBtn.setBounds(586, 0, 25, 25);
        this.add(offBtn);
        time = 0L;
        tcp = SpriteFactory.VloadSprite("resource/mouse/终点.tcp", null);
        sp = new JLabel[5];
        shaixuan = new JLabel[5];
        for(int i=0;i<sp.length;i++){
            shaixuan[i]=new JLabel();
            shaixuan[i].setOpaque(false);
            shaixuan[i].setIcon(CutButtonImage.getImage("inkimg/button/B88.png", 15, 15));
            shaixuan[i].setVisible(false);
            this.add(shaixuan[i]);
            sp[i] = new JLabel();
            sp[i].setOpaque(false);
            sp[i].setIcon(CutButtonImage.getImage("inkimg/button/14.png", 15, 15));
            sp[i].addMouseListener(new MListener(i));
            this.add(sp[i]);
        }
        extracted(testscitymapJframe.getChuansongNum());
    }
    LoginResult loginResult;
    public void extracted(Map<String, Goodstable> chuansong) {
        if(smallMapBtnListener!=null) {
            for (SmallMapBtnListener ss : smallMapBtnListener) {
                this.remove(ss);
                this.repaint();
            }
        }
        int temp = 0;
        smallMapBtnListener = new SmallMapBtnListener[chuansong.size()];
        for (String text : chuansong.keySet()) {
            String[] split2 = text.split("@");
            Goodstable goodstable = chuansong.get(text);
            String value = goodstable.getValue();
            smallMapBtnListener[temp] = new SmallMapBtnListener("inkimg/button/zuobiaodian.png", 1, temp, goodstable,2);
            smallMapBtnListener[temp].setText(split2[0]);
            smallMapBtnListener[temp].setName(split2[1]);
            smallMapBtnListener[temp].addMouseListener(new MListenerSmall(temp, goodstable,2));
            smallMapBtnListener[temp].setBounds(Integer.valueOf(split2[2].split(",")[0]) - 10, Integer.valueOf(split2[2].split(",")[1])-10, 18, 20);
            smallMapBtnListener[temp].setOpaque(false);
            this.add(smallMapBtnListener[temp]);
            temp++;
        }
        loginResult= RoleData.getRoleData().getLoginResult();
        for(SmallMapBtnListener ss:smallMapBtnListener){
            if(ss.getName().split("=")[0].equals(loginResult.getMapid()+"")){
                this.add(ss);
            }else{
                this.remove(ss);
            }
        }
    }
    String mapid;
    public void extracted(Map<String, Goodstable> chuansong,String mapid) {
        this.mapid=mapid;
        if(smallMapBtnListener!=null) {
            for (SmallMapBtnListener ss : smallMapBtnListener) {
                this.remove(ss);
                this.repaint();
            }
        }
        int temp = 0;
        smallMapBtnListener = new SmallMapBtnListener[chuansong.size()];
        for (String text : chuansong.keySet()) {
            String[] split2 = text.split("@");
            Goodstable goodstable = chuansong.get(text);
            String value = goodstable.getValue();
            smallMapBtnListener[temp] = new SmallMapBtnListener("inkimg/button/zuobiaodian.png", 1, temp, goodstable,2);
            smallMapBtnListener[temp].setText(split2[0]);
            smallMapBtnListener[temp].setName(split2[1]);
            smallMapBtnListener[temp].addMouseListener(new MListenerSmall(temp, goodstable,2));
            smallMapBtnListener[temp].setBounds(Integer.valueOf(split2[2].split(",")[0]) - 10, Integer.valueOf(split2[2].split(",")[1])-10, 18, 20);
            smallMapBtnListener[temp].setOpaque(false);
            this.add(smallMapBtnListener[temp]);
            temp++;
        }
        for(SmallMapBtnListener ss:smallMapBtnListener){
            if(ss.getName().split("=")[0].equals(mapid)){
                this.add(ss);
            }else{
                this.remove(ss);
            }
        }
    }
    ImageIcon icon = new ImageIcon("img/xy2uiimg/小地图红点0000.png");
    Font f5 = new Font("TimesRoman", Font.BOLD + Font.ITALIC, 14);
    Color color = new Color(32, 17, 10);
    Color color1 = new Color(151, 82, 37);
    Color color2 = new Color(103, 15, 8);
    //小地图
    public Sprite tcp;
    public List pathPoints=new ArrayList();
    private long time;
    public int pathPointsx;
    public int pathPointsy;
    private ImgZoom imgZoom;
    public JLabel[] sp;
    public JLabel[] shaixuan;
    public static java.util.List<JLabel> moveQ=new ArrayList<>();
    String[] name=new String[]{"全部","传送","普通","任务","商业"};
    Font ss= new Font("楷体", Font.PLAIN, 14);
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        time += 12L;
        this.w=this.getWidth();
        this.h=this.getHeight();
        Util.mapmodel2.getZoom().draw2(g);
        loginResult= RoleData.getRoleData().getLoginResult();
        if(mapid.equals(loginResult.getMapid()+"")){
            g.drawImage(icon.getImage(),
                    (int) ((ImageMixDeal.userimg.getRoleShow().getX() / 20) / Util.mapmodel2.getBili_x()) + 25,
                    (int) ((ImageMixDeal.userimg.getRoleShow().getY() / 20) / Util.mapmodel2.getBili_y()) + 25,
                    10, 10, this);
        }
        g.setColor(Color.red);
        Graphics2D g2 = (Graphics2D)g;
        if (pathPoints.size() > 1) {
            for(int i=0;i<pathPoints.size()-1;i++){
                final Stroke dash = new BasicStroke(4.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 0.0f, new float[] { 0.0f, 10.0f }, 0.0f);
                g2.setStroke(dash);
                g2.draw(new Line2D.Double((int)((double)(((PathPoint)pathPoints.get(i)).getX() / 20) / Util.mapmodel2.getBili_x() + 30),
                        (int)((double)(((PathPoint)pathPoints.get(i)).getY() / 20) / Util.mapmodel2.getBili_x() + 30),
                        (int)((double)(((PathPoint)pathPoints.get(i + 1)).getX() / 20) / Util.mapmodel2.getBili_x() + 30),
                        (int)((double)(((PathPoint)pathPoints.get(i + 1)).getY() / 20) / Util.mapmodel2.getBili_x() + 30)));
            }
            tcp.updateToTime(time, 0);
            tcp.draw(g, pathPointsx, pathPointsy);
        }
        if(imgZoom!=null) {
            Graphics g3 =  g.create();
            g3.translate(Dx+3,Dy-25);
            imgZoom.draw(g3);
        }

        //小地图鼠标显示坐标
        g.setColor(Color.YELLOW);
        g.setFont(f5);
        g.drawString(xy, Dx+8, Dy-9);
        for(int i =0;i<sp.length;i++){
            g.setColor(Color.white);
            g.setFont(ss);
            if(i==0){
                g.drawString(name[i], 40, Util.mapmodel2.getMin_y() + 44);
                sp[i].setBounds(20, Util.mapmodel2.getMin_y() + 32, 14, 14);
                shaixuan[i].setBounds(20, Util.mapmodel2.getMin_y() + 32, 14, 14);
            }else{
                g.drawString(name[i], 40+i*60, Util.mapmodel2.getMin_y() + 44);
                sp[i].setBounds(20+i*60, Util.mapmodel2.getMin_y() + 32, 14, 14);
                shaixuan[i].setBounds(20+i*60, Util.mapmodel2.getMin_y() + 32, 14, 14);
            }
        }
        for(int i =0;i<moveQ.size();i++){
            moveQ.get(i).setBounds(20, Util.mapmodel2.getMin_y() + 32, 14, 14);
        }
        Gamemap game = UserMessUntil.getAllmapbean().getAllMap().get(mapid);
        NpcShopBean npcshop = UserMessUntil.getNpcshop();
        List<String> strings = SplitStringTool.splitString(game.getMapnpc());
        for(int i=0;i<strings.size();i++){
            NpcInfoBean infoBean = UserMessUntil.getnpc(strings.get(i));
            if(infoBean!=null){
                int x1 = (int)((double)(Integer.parseInt(infoBean.getNpctable().getTx()) / 20) / Util.mapmodel2.getBili_x() + 25.0);
                int y1 = (int)((double)(Integer.parseInt(infoBean.getNpctable().getTy()) / 20) / Util.mapmodel2.getBili_x() + 25.0);
                if (shaixuan[0].isVisible() && !infoBean.getNpctable().getNpctype().equals("2")) {
                    g.setColor(Color.green);
                    g.drawString(infoBean.getNpctable().getNpcname(), x1 - 25, y1 + 10);
                }
                if (shaixuan[1].isVisible() && infoBean.getNpctable().getNpctype().equals("2")) {
                    g.drawImage(new ImageIcon("inkimg/button/yz.png").getImage(), x1 - 10, y1, this);
                }
                String npcway = infoBean.getNpctable().getNpcway();
                if(StringUtils.isNotEmpty(npcway)){
                    String[] s = npcway.split(" ");
                    List<String> tasks = SplitStringTool.splitString(s[0]);
                    for(String taskid: tasks){
                        if(StringUtils.isNotEmpty(taskid)&&UserMessUntil.getTaskData(Integer.parseInt(taskid))!=null&&shaixuan[3].isVisible()){
                            g.setColor(Color.green);
                            g.drawString(infoBean.getNpctable().getNpcname(), x1 - 25, y1 + 10);
                        }else{
                            if(StringUtils.isNotEmpty(taskid)&&UserMessUntil.getTaskData(Integer.parseInt(taskid))==null
                                    &&shaixuan[2].isVisible() && !npcshop.getNpcShopMap().containsKey(infoBean.getNpctable().getNpctype())
                                    &&!infoBean.getNpctable().getNpctype().equals("2")) {
                                g.setColor(Color.green);
                                g.drawString(infoBean.getNpctable().getNpcname(), x1 - 25, y1 + 10);
                            }
                        }
                    }
                }else{
                    if(shaixuan[2].isVisible() && !npcshop.getNpcShopMap().containsKey(infoBean.getNpctable().getNpctype())
                            &&!infoBean.getNpctable().getNpctype().equals("2")) {
                        g.setColor(Color.green);
                        g.drawString(infoBean.getNpctable().getNpcname(), x1 - 25, y1 + 10);
                    }
                }
                if(shaixuan[4].isVisible() && npcshop.getNpcShopMap().containsKey(infoBean.getNpctable().getNpctype())) {
                    g.setColor(Color.green);
                    g.drawString(infoBean.getNpctable().getNpcname(), x1 - 25, y1 + 10);
                }
            }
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
            if(num==0){
                if(shaixuan[0].isVisible()){
                    for(int i=0;i<shaixuan.length;i++){
                        shaixuan[i].setVisible(false);
                    }
                }else{
                    for(int i=0;i<shaixuan.length;i++){
                        shaixuan[i].setVisible(true);
                    }
                }
            }else{
                if(shaixuan[num].isVisible()){
                    shaixuan[num].setVisible(false);
                }else{
                    shaixuan[num].setVisible(true);
                }
            }
        }
        @Override
        public void mouseReleased(MouseEvent e) {
        }
        @Override
        public void mouseEntered(MouseEvent e) {
        }
        @Override
        public void mouseExited(MouseEvent e) {
        }

    }

    public int getW() {
        return w;
    }

    public void setW(int w) {
        this.w = w;
    }

    public int getH() {
        return h;
    }

    public void setH(int h) {
        this.h = h;
    }

    public SmallMapBtnListener[] getSmallMapBtnListener() {
        return smallMapBtnListener;
    }

    public void setSmallMapBtnListener(SmallMapBtnListener[] smallMapBtnListener) {
        this.smallMapBtnListener = smallMapBtnListener;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public Font getF5() {
        return f5;
    }

    public void setF5(Font f5) {
        this.f5 = f5;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Color getColor1() {
        return color1;
    }

    public void setColor1(Color color1) {
        this.color1 = color1;
    }

    public Color getColor2() {
        return color2;
    }

    public void setColor2(Color color2) {
        this.color2 = color2;
    }

    public Sprite getTcp() {
        return tcp;
    }

    public void setTcp(Sprite tcp) {
        this.tcp = tcp;
    }

    public List getPathPoints() {
        return pathPoints;
    }

    public void setPathPoints(List pathPoints) {
        this.pathPoints = pathPoints;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public int getPathPointsx() {
        return pathPointsx;
    }

    public void setPathPointsx(int pathPointsx) {
        this.pathPointsx = pathPointsx;
    }

    public int getPathPointsy() {
        return pathPointsy;
    }

    public void setPathPointsy(int pathPointsy) {
        this.pathPointsy = pathPointsy;
    }

    public ImgZoom getImgZoom() {
        return imgZoom;
    }

    public void setImgZoom(ImgZoom imgZoom) {
        this.imgZoom = imgZoom;
    }

    public JLabel[] getSp() {
        return sp;
    }

    public void setSp(JLabel[] sp) {
        this.sp = sp;
    }

    public JLabel[] getShaixuan() {
        return shaixuan;
    }

    public void setShaixuan(JLabel[] shaixuan) {
        this.shaixuan = shaixuan;
    }

    public String getXy() {
        return xy;
    }

    public void setXy(String xy) {
        this.xy = xy;
    }

    public int getDx() {
        return Dx;
    }

    public void setDx(int dx) {
        Dx = dx;
    }

    public int getDy() {
        return Dy;
    }

    public void setDy(int dy) {
        Dy = dy;
    }

    public FormsOnOffBtn getOffBtn() {
        return offBtn;
    }

    public void setOffBtn(FormsOnOffBtn offBtn) {
        this.offBtn = offBtn;
    }
}
