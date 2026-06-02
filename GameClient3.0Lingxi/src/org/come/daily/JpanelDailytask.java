package org.come.daily;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import com.tool.ModerateTask.TaskData;
import com.tool.ModerateTask.TaskRoleData;
import com.tool.role.RoleData;
import org.come.bean.PrivateData;
import org.come.model.EventModel;
import org.come.until.CutButtonImage;

import com.tool.tcpimg.UIUtils;
import org.come.until.UserMessUntil;

public class JpanelDailytask extends JPanel {

    private JLabel taskName, // 任务名称
            taskTime, // 活动时间
            taskType, // 任务类型（单人还是团队）
            taskCompletion; // 任务完成情况

    private JLabel[] taskDifficulty; // 任务难度

    private EventModel eventModel;

    public JpanelDailytask() {
        this.setPreferredSize(new Dimension(348, 59));
        this.setOpaque(false);
        this.setLayout(null);

        getTaskName();
        getTaskTime();
        getTaskType();
        getTaskCompletion();
        getTaskDifficulty();
    }

    public JpanelDailytask(EventModel eventModel) {

        this.setPreferredSize(new Dimension(348, 59));
        this.setOpaque(false);
        this.setLayout(null);

        getTaskName();
        getTaskTime();
        getTaskType();
        getTaskCompletion();
        getTaskDifficulty();
        changeView(eventModel);
    }

    /** 刷新面板 */
    public void changeView(EventModel eventModel) {
        PrivateData privateData = RoleData.getRoleData().getPrivateData();
        String taskComplete = privateData.getTaskComplete();
        this.eventModel = eventModel;
        TaskData taskData = UserMessUntil.getTaskData(eventModel.getTaskId());
        if (taskData != null) {
            taskName.setText(taskData.getTaskName());
//            if (tasktemplate.getWeek() == 0 && tasktemplate.getStartTime() == 0 && tasktemplate.getEndTime() == 0) {
                taskTime.setText("限时:全天");
//             } else if (tasktemplate.getWeek() == 0) {
//                taskTime.setText("限时:" + tasktemplate.getStartTime() + "点-" +
//                tasktemplate.getEndTime() + "点");
//             } else {
//                taskTime.setText("限时:周" + tasktemplate.getWeek() + "," +
//                tasktemplate.getStartTime() + "点-" + tasktemplate.getEndTime()+ "点");
//             }
            taskType.setText(taskData.getTeamSum() == 0 ? "单人" : "团队");
         for (int i = 0; i < taskDifficulty.length; i++) {
             if (10 >= (i + 1)) {
             taskDifficulty[i].setIcon(CutButtonImage.getImage("img/xy2uiimg/活动-难度星星-W：13-H：13.png",
             13, 13));
             }
         }
         if (eventModel.getTaskId()>=3157&&eventModel.getTaskId()<=3500) {
//         int jqId= RoleData.getRoleData().getPrivateData().getJQId("S");//
//         int id=eventModel.getTaskId();
//         if (id<=3166) {id=3166;}
//         else if (id<=3178) {id=3178;}
//         else if (id<=3187) {id=3187;}
//         else if (id<=3204) {id=3204;}
//         else if (id<=3215) {id=3215;}
//         else if (id<=3227) {id=3227;}
//         else if (id<=3239) {id=3239;}
//         else if (id<=3253) {id=3253;}
//         else if (id<=3265) {id=3265;}
//         taskCompletion.setText("完成  "+(jqId>=id?1:0)+"/1");
         taskCompletion.setText("完成  "+(1)+"/1");
         }
//         else if (tasktemplate.getSumreceive()!=0) {
//         taskCompletion.setText("完成  "+ TaskRoleData.SumReceive(tasktemplate.getTaskName())+"/"+tasktemplate.getSumreceive());
//         }else if (tasktemplate.getSumlimit()!=0) {
//         taskCompletion.setText("完成  "+TaskRoleData.SumComplete(tasktemplate.getTaskName())+"/"+tasktemplate.getSumlimit());
//         }else {
//         taskCompletion.setText("完成  "+TaskRoleData.SumComplete(tasktemplate.getTaskName())+"/∞");
//         }

         }

    }

    private ImageIcon iconBack;

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        if (iconBack == null) {
            iconBack = CutButtonImage.getImage("inkImg/background/S143.png", 348, 59);
        }
        g.drawImage(iconBack.getImage(), 0, 0, 348, 59, this);
    }

    public ImageIcon getIconBack() {
        return iconBack;
    }

    public void setIconBack(ImageIcon iconBack) {
        this.iconBack = iconBack;
    }

    public JLabel getTaskName() {
        if (taskName == null) {
            taskName = new JLabel();
            taskName.setBounds(12, 10, 120, 18);
            taskName.setForeground(Color.white);
            taskName.setFont(UIUtils.TEXT_FONT1);
            this.add(taskName);
        }
        return taskName;
    }

    public void setTaskName(JLabel taskName) {
        this.taskName = taskName;
    }

    public JLabel getTaskTime() {
        if (taskTime == null) {
            taskTime = new JLabel();
            taskTime.setBounds(135, 10, 110, 18);
            taskTime.setForeground(Color.white);
            taskTime.setHorizontalAlignment(SwingConstants.CENTER);
            taskTime.setFont(UIUtils.TEXT_FONT);
            this.add(taskTime);
        }
        return taskTime;
    }

    public void setTaskTime(JLabel taskTime) {
        this.taskTime = taskTime;
    }

    public JLabel getTaskType() {
        if (taskType == null) {
            taskType = new JLabel();
            taskType.setBounds(16, 32, 120, 18);
            taskType.setForeground(Color.white);
            taskType.setFont(UIUtils.TEXT_FONT);
            this.add(taskType);
        }
        return taskType;
    }

    public void setTaskType(JLabel taskType) {
        this.taskType = taskType;
    }

    public JLabel getTaskCompletion() {
        if (taskCompletion == null) {
            taskCompletion = new JLabel();
            taskCompletion.setBounds(334 - 120, 32, 120, 18);
            taskCompletion.setForeground(Color.white);
            taskCompletion.setHorizontalAlignment(SwingConstants.RIGHT);
            taskCompletion.setFont(UIUtils.TEXT_FONT);
            this.add(taskCompletion);
        }
        return taskCompletion;
    }

    public void setTaskCompletion(JLabel taskCompletion) {
        this.taskCompletion = taskCompletion;
    }

    public JLabel[] getTaskDifficulty() {
        if (taskDifficulty == null) {
            taskDifficulty = new JLabel[5];
            for (int i = 0; i < taskDifficulty.length; i++) {
                taskDifficulty[i] = new JLabel();
                taskDifficulty[i].setBounds(334 - 13 * (i + 1), 10, 13, 13);
                this.add(taskDifficulty[i]);
            }
        }
        return taskDifficulty;
    }

    public void setTaskDifficulty(JLabel[] taskDifficulty) {
        this.taskDifficulty = taskDifficulty;
    }

    public EventModel getEventModel() {
        return eventModel;
    }

    public void setEventModel(EventModel eventModel) {
        this.eventModel = eventModel;
    }

}
