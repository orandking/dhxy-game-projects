package com.tool.btn;

import com.tool.image.ImageMixDeal;
import com.tool.image.ManimgAttribute;
import com.tool.imagemonitor.PlayerMonitor;
import org.come.Frame.FriendChatMessageJframe;
import org.come.Frame.RoleMsgJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.RoleMsgJpanel;
import org.come.bean.RoleShow;
import org.come.entity.Friendtable;
import org.come.until.FormsManagement;
import org.come.until.MessagrFlagUntil;
import org.come.until.UserMessUntil;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;

public class RoleMsgBtn extends MoBanBtn implements MouseListener{
    private int caozuo;
    private RoleMsgJpanel jxp;

    public RoleMsgBtn(final String iconpath, final int type, final Color[] colors, final Font font, final String text, final int caozuo) {
        super(iconpath, type, colors);
        this.caozuo = caozuo;
        this.setText(text);
        this.setFont(font);
        this.setVerticalTextPosition(0);
        this.setHorizontalTextPosition(0);
    }

    @Override
    public void chooseyes() {
    }

    @Override
    public void chooseno() {
    }

    @Override
    public void nochoose(final MouseEvent e) {
        try {
            final BigDecimal id = RoleMsgJframe.getRoleMsgJframe().getJpanel().getId();
            final String role = RoleMsgJframe.getRoleMsgJframe().getJpanel().getRole();
            if(ImageMixDeal.Playerimgmap.get(role)==null){
                FormsManagement.HideForm(77);
                return;
            }
            final RoleShow roleShow = ImageMixDeal.Playerimgmap.get(role).getRoleShow();
            final ManimgAttribute attribute = ImageMixDeal.huoquLogin(role);
            if (this.caozuo == 1) {
                PlayerMonitor.teamApply(id);
            } else if (this.caozuo == 2) {
                PlayerMonitor.transApply(role);
            } else if (this.caozuo == 3) {
                PlayerMonitor.addFriend(roleShow.getRole_id(), role);
            } else if (this.caozuo == 4) {
                PlayerMonitor.give(attribute);
            } else if (this.caozuo == 5) {
                PlayerMonitor.pk(roleShow, 5);
                FormsManagement.showForm(289);
                FormsManagement.HideForm(77);
            } else if (this.caozuo == 6) {
//                                    if (RoleMsgJframe.getRoleMsgJframe().getJpanel().getLbasuod().getText().equals("锁定")) {
//                                        RoleMsgJframe.getRoleMsgJframe().getJpanel().getLbasuod().setText("解锁");
//                                    }
//                                    else {
//                                        RoleMsgJframe.getRoleMsgJframe().getJpanel().getLbasuod().setText("锁定");
//                                    }
            } else if (this.caozuo == 7) {
                int i = 0;
                while (i < UserMessUntil.getFriendtables().size()) {
                    final Friendtable friend = (Friendtable)UserMessUntil.getFriendtables().get(i);
                    FriendChatMessageJframe.getFriendChatMessageJframe().getJpanel().showFriend(friend, MessagrFlagUntil.getRichLabel(roleShow.getRolename()));
                    FormsManagement.showForm(56);
                    ++i;
                }
            }else if (this.caozuo == 8) {//关闭
                FormsManagement.HideForm(77);
            }
        } catch (Exception exception) {
            ZhuFrame.getZhuJpanel().addPrompt("该玩家已走远了#36");
        }

        if (caozuo == 20) {
//            if (RoleMsgJframe.getRoleMsgJframe().getJpanel().getLbasuod().getText().equals("锁定")) {
//                RoleMsgJframe.getRoleMsgJframe().getJpanel().getLbasuod().setText("解锁");
//            }
//            else {
//                RoleMsgJframe.getRoleMsgJframe().getJpanel().getLbasuod().setText("锁定");
//            }
        }
    }

    @Override
    public void mousePressed(final MouseEvent e) {
    }
}
