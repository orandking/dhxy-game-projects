package org.come.daily;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;

import javax.swing.SwingConstants;

import com.tool.ModerateTask.TaskSet;
import org.come.Frame.ZhuFrame;
import org.come.bean.AllActive;
import org.come.bean.RoleShow;
import org.come.model.ActiveBase;
import org.come.model.Door;
import org.come.model.EventModel;
import org.come.npc.TP;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.GsonUtil;
import org.come.until.StringUtil;
import org.come.until.UserMessUntil;

import com.tool.ModerateTask.TaskData;
import com.tool.btn.MoBanBtn;
import com.tool.btn.MyAWTEventListener;
import com.tool.image.ImageMixDeal;
import com.tool.tcpimg.InputBean;

public class BtnDailyMain extends MoBanBtn {

    private int caozuo;
    private JpanelDailyMain jpanelDailyMain;

    public BtnDailyMain(String iconpath, int type, int caozuo, JpanelDailyMain jpanelDailyMain) {
        super(iconpath, type);
        this.caozuo = caozuo;
        this.jpanelDailyMain = jpanelDailyMain;
    }

    public BtnDailyMain(String iconpath, int type, Color[] colors, Font font, String text, int caozuo,
            JpanelDailyMain jpanelDailyMain) {
        super(iconpath, type, colors);
        this.caozuo = caozuo;
        this.jpanelDailyMain = jpanelDailyMain;
        this.setText(text);
        setFont(font);
        setHorizontalTextPosition(SwingConstants.CENTER);
        setVerticalTextPosition(SwingConstants.CENTER);
    }

    @Override
    public void chooseyes() {
        // TODO Auto-generated method stub

    }

    @Override
    public void chooseno() {
        // TODO Auto-generated method stub

    }

    @Override
    public void nochoose(MouseEvent e) {
        if (caozuo <= 10) {
            jpanelDailyMain.changeMenuIcon(caozuo);
        } else if (caozuo == 11) {
            EventModel eventModel = jpanelDailyMain.getEventModel();
            if (eventModel == null) {
                return;
            }
            String sendmes = Agreement.getFiveMsgAgreement("EG" + eventModel.getgId());
            SendMessageUntil.toServer(sendmes);
        } else if (caozuo == 12) {// 一键喊话
            EventModel eventModel = jpanelDailyMain.getEventModel();
            if (eventModel == null) {
                return;
            }
            TaskData taskData = UserMessUntil.getTaskData(eventModel.getTaskId());
            if (taskData == null) {
                return;
            }
            RoleShow roleShow=ImageMixDeal.userimg.getRoleShow();
            if (ImageMixDeal.userimg.getTeams()!=null) {
                if (roleShow.getTroop_id()!=null) {
                    StringBuffer buffer = new StringBuffer();
                    buffer.append("邀请各路英雄一起完成#Y");
                    buffer.append(taskData.getTaskName());
                    buffer.append("#V");
                    InputBean bean = new InputBean(11, roleShow.getRole_id(), "[申请入队]", "G");
                    buffer.append(GsonUtil.getGsonUtil().getgson().toJson(bean));
                    buffer.append("#L");
                    MyAWTEventListener.Mesage(buffer.toString(), "世界");
                } else {
                    StringBuffer buffer = new StringBuffer();
                    buffer.append("各位大佬带我完成#Y");
                    buffer.append(taskData.getTaskName());
                    buffer.append("#V");
                    InputBean bean = new InputBean(12, roleShow.getRole_id(), "[拉我入队]", "G");
                    buffer.append(GsonUtil.getGsonUtil().getgson().toJson(bean));
                    buffer.append("#L");
                    MyAWTEventListener.Mesage(buffer.toString(), "世界");
                }
            } else {
                ZhuFrame.getZhuJpanel().addPrompt2("你是队员无法使用该功能");
            }
        } else if (caozuo == 13) {
            EventModel eventModel = jpanelDailyMain.getEventModel();
            TaskData taskData = UserMessUntil.getTaskData(eventModel.getTaskId());
            TaskSet taskSet = UserMessUntil.getTaskSet(taskData.getTaskSetID());
            if (eventModel == null) {
                ZhuFrame.getZhuJpanel().addPrompt2("暂未开放");
                return;
            }
            if (taskData == null) {
                ZhuFrame.getZhuJpanel().addPrompt2("暂未开放");
                return;
            }

            if((taskData.getTaskSetID()==121||taskData.getTaskSetID()==132)&& (ImageMixDeal.userimg.getRoleShow().getGang_id() == null
                    || ImageMixDeal.userimg.getRoleShow().getGang_id().intValue() == 0)) {
                ZhuFrame.getZhuJpanel().addPrompt2("您帮派都没有");
                return;
            }
            AllActive allActive = UserMessUntil.getAllActive();
            ActiveBase[] bases = allActive.getBases();
            String s;
            for (int i = 0; i < bases.length; i++) {
                 if (bases[i].getSid() == taskData.getTaskSetID()) {
                     s = bases[i].getGuide();
                     String[] split = s.split("-");
                     //1258-552-463
                     Door door = new Door();
                     door.setDoormap(split[0]);
                     door.setDoorpoint(split[1] + "|" + split[2]);
                     TP.tp(door, 1);
                     break;
                 } else {
                        continue;
                 }
            }
        }
    }
}
