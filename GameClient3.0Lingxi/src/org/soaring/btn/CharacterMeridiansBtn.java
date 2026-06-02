package org.soaring.btn;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;

import javax.swing.SwingConstants;

import org.come.Frame.ZhuFrame;
import org.come.Jpanel.CharacterMeridiansMainJpanel;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;

import com.tool.btn.MoBanBtn;
import com.tool.role.RoleData;

public class CharacterMeridiansBtn extends MoBanBtn{
    private int caozuo;
    private CharacterMeridiansMainJpanel characterMeridiansMainJpanel;
    public CharacterMeridiansBtn(String iconpath, int type, Color[] colors, Font font,String text, int caozuo, CharacterMeridiansMainJpanel characterMeridiansMainJpanel) {
        super(iconpath, type,colors);
        setText(text);
        setFont(font);
        setVerticalTextPosition(SwingConstants.CENTER);
        setHorizontalTextPosition(SwingConstants.CENTER);
        this.caozuo = caozuo;
        this.characterMeridiansMainJpanel = characterMeridiansMainJpanel;
    }

    @Override
    public void chooseyes() {
        
    }

    @Override
    public void chooseno() {
        
    }

    @Override
    public void nochoose(MouseEvent e) {
        
        if(caozuo == 0){
            int chooseNum = characterMeridiansMainJpanel.getChooseNum();
            if(chooseNum == -1){
                ZhuFrame.getZhuJpanel().addPrompt2("请先选择一个经脉");
                return;
            }
            SendMessageUntil.toServer(Agreement.getAgreement().rolechangeAgreement("X2"+(chooseNum+1)));
        }else if(caozuo == 1){
            if(characterMeridiansMainJpanel.getMoneyType() == 0){
                characterMeridiansMainJpanel.setMoneyType(1);
                characterMeridiansMainJpanel.getBtnSeepUp().setText("修炼");
                characterMeridiansMainJpanel.setMoney(new BigDecimal(500));
                characterMeridiansMainJpanel.getLabxianyu().setVisible(true);
                characterMeridiansMainJpanel.getLabxianyu().setText(String.valueOf(RoleData.getRoleData().getLoginResult().getCodecard()));
            }else{
                characterMeridiansMainJpanel.setMoneyType(0);
                characterMeridiansMainJpanel.getBtnSeepUp().setText("修炼");
                characterMeridiansMainJpanel.setMoney(new BigDecimal(5000000));
                characterMeridiansMainJpanel.getLabxianyu().setVisible(false);
            }
        }else if(caozuo == 2){
            int chooseNum = characterMeridiansMainJpanel.getChooseNum();
            if(chooseNum == -1){
                ZhuFrame.getZhuJpanel().addPrompt2("请先选择一个经脉");
                return;
            }
            if(characterMeridiansMainJpanel.getMoneyType() == 0){
                SendMessageUntil.toServer(Agreement.getAgreement().rolechangeAgreement("X3"+(chooseNum+1)));
            }else if(characterMeridiansMainJpanel.getMoneyType() == 1){
                SendMessageUntil.toServer(Agreement.getAgreement().rolechangeAgreement("X4"+(chooseNum+1)));
            }
        }
        
    }

}
