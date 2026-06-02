package com.tool.btn;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;

import javax.swing.SwingConstants;

import org.come.Jpanel.TeamArenaMainJpanel;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;

import com.sun.xml.internal.ws.resources.SenderMessages;
import com.tool.role.RoleData;

public class TeamArenaBtn extends MoBanBtn{
    
    private int caozuo;
    private Integer typesOfEvents;//2天梯
    private TeamArenaMainJpanel teamArenaMainJpanel;
    
    public TeamArenaBtn(String iconpath, int type,Color[] colors, Font font, String text, int caozuo ,TeamArenaMainJpanel teamArenaMainJpanel) {
        super(iconpath, type,colors);
        setText(text);
        setFont(font);
        setVerticalTextPosition(SwingConstants.CENTER);
        setHorizontalTextPosition(SwingConstants.CENTER);
        this.caozuo = caozuo;
        this.teamArenaMainJpanel = teamArenaMainJpanel;
    }
    public TeamArenaBtn(String iconpath, int type,Color[] colors, Font font, String text) {
        super(iconpath, type,colors);
        setText(text);
        setFont(font);
        setVerticalTextPosition(SwingConstants.CENTER);
        setHorizontalTextPosition(SwingConstants.CENTER);
    }

    @Override
    public void chooseyes() {
        
    }

    @Override
    public void chooseno() {
        
    }


    public void setTypesOfEvents(Integer typesOfEvents) {
        this.typesOfEvents = typesOfEvents;
    }

    @Override
    public void nochoose(MouseEvent e) {
        String sendmes="";
        if(caozuo == 1){
            if(typesOfEvents==2){
                 sendmes = Agreement.getAgreement().laddArenaAgreement("A");
            }else{
                 sendmes = Agreement.getAgreement().teamArenaAgreement("A");
            }
            SendMessageUntil.toServer(sendmes);
        }else if(caozuo == 2){
            if(typesOfEvents==2) {
                 sendmes = Agreement.getAgreement().laddArenaAgreement("D");
            }else{
                 sendmes = Agreement.getAgreement().teamArenaAgreement("D");
            }
            SendMessageUntil.toServer(sendmes);
        }
    }

}
