package org.come.consume;

import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;
import org.come.bean.LoginResult;
import org.come.until.Util;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class ConsumeTipJpanel extends JPanel {


    public String nameone="敌方",nametow="已方",totalRound="0",petText="消耗召唤兽数量",lingText="消耗灵宝数量";
    public Integer petnumone=0,petnumtow=0,lingnumone=0,lingnumtow=0;
    String maohao1=":",maohao2=":";
    public ConsumeTipJpanel(){
        setPreferredSize(new Dimension(296, 198));
        setOpaque(false);
        setLayout(null);

    }

    public void clearn(){
        petnumone=0;
        petnumtow=0;
        lingnumone=0;
        lingnumtow=0;
        nameone="敌方";nametow="已方";
    }
    private ImageIcon icon;
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (icon == null) {
            icon = new ImageIcon("inkImg/background/xhbj.png");
        }
        g.setFont(UIUtils.nameFont);
        g.drawImage(icon.getImage(),0, 0, 296, 198,null);
        if(nameone!=null){
            g.setColor(UIUtils.COLOR_HURTB3);
            g.drawString(nameone,50,25);
        }
        if(nametow!=null){
            g.setColor(UIUtils.COLOR_HURTB3);
            g.drawString(nametow,210,25);
        }
        if(totalRound!=null){
            g.setColor(UIUtils.COLOR_HURTY1);
            g.drawString(totalRound+"回合上限",110,60);
        }
        if(petText!=null){
            g.setColor(UIUtils.COLOR_TEXT1);
            g.drawString(petText,90,90);
        }
        if(lingText!=null){
            g.setColor(UIUtils.COLOR_TEXT1);
            g.drawString(lingText,95,160);
        }
        if(petnumone!=null){
            g.setColor(UIUtils.COLOR_SIGN);
            g.drawString(petnumone+"",125,120);
        }
        if(petnumtow!=null){
            g.setColor(UIUtils.COLOR_HURTB1);
            g.drawString(petnumtow+"",165,120);
        }

        if(lingnumone!=null){
            g.setColor(UIUtils.COLOR_SIGN);
            g.drawString(lingnumone+"",125,185);
        }
        if(lingnumtow!=null){
            g.setColor(UIUtils.COLOR_HURTB1);
            g.drawString(lingnumtow+"",165,185);
        }
        g.setColor(UIUtils.COLOR_HURTB3);
        g.drawString(maohao1,145,118);
        g.drawString(maohao2,145,183);
    }

    public String getNameone() {
        return nameone;
    }

    public void setNameone(String nameone) {
        this.nameone = nameone;
    }

    public String getNametow() {
        return nametow;
    }

    public void setNametow(String nametow) {
        this.nametow = nametow;
    }

    public String getTotalRound() {
        return totalRound;
    }

    public void setTotalRound(String totalRound) {
        this.totalRound = totalRound;
    }

    public String getPetText() {
        return petText;
    }

    public void setPetText(String petText) {
        this.petText = petText;
    }

    public Integer getPetnumone() {
        return petnumone;
    }

    public void setPetnumone(Integer petnumone) {
        this.petnumone = petnumone;
    }

    public Integer getPetnumtow() {
        return petnumtow;
    }

    public void setPetnumtow(Integer petnumtow) {
        this.petnumtow = petnumtow;
    }

    public String getLingText() {
        return lingText;
    }

    public void setLingText(String lingText) {
        this.lingText = lingText;
    }

    public Integer getLingnumone() {
        return lingnumone;
    }

    public void setLingnumone(Integer lingnumone) {
        this.lingnumone = lingnumone;
    }

    public Integer getLingnumtow() {
        return lingnumtow;
    }

    public void setLingnumtow(Integer lingnumtow) {
        this.lingnumtow = lingnumtow;
    }
}
