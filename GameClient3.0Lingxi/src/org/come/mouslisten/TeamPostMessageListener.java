package org.come.mouslisten;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.Jpanel.TeamPostMessageJpanel;
import org.come.until.CutButtonImage;

/**
 * 队伍发布信息监听
 * 
 * @author HGC<br>
 * @time 2019年12月30日 上午10:09:23<br>
 * @class 类名:TeamPostMesageListener<br>
 */
public class TeamPostMessageListener implements MouseListener {

    /**
     * 字段名:type 1是强克类型 2任务类型 3人物头像<br>
     * 
     * @time 2019年12月30日 上午10:09:55<br>
     */
    private int type;
    /**
     * 字段名:messageJpanel 队伍发布信息主面板<br>
     * 
     * @time 2019年12月30日 上午10:10:58<br>
     */
    private TeamPostMessageJpanel messageJpanel;

    /**
     * 字段名:num 第几个监听<br>
     * 
     * @time 2019年12月30日 上午10:11:31<br>
     */
    private int num;

    public TeamPostMessageListener(int type, TeamPostMessageJpanel messageJpanel, int num) {
        super();
        this.type = type;
        this.messageJpanel = messageJpanel;
        this.num = num;
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (type == 1) {
            for (int i = 0; i < messageJpanel.getLabArrRestrains().length; i++) {
                if (i == num) {
                    if (messageJpanel.getLabArrRestrains()[i].getIcon() == null) {
                        messageJpanel.getLabArrRestrains()[i].setIcon(CutButtonImage.getImage("inkImg/button/B214.png",-1,-1));
                    }
                } else {
                    if (messageJpanel.getLabArrRestrains()[i].getIcon() != null) {
                        messageJpanel.getLabArrRestrains()[i].setIcon(null);
                    }
                }
            }
        } else if (type == 2) {
            for (int i = 0; i < messageJpanel.getLabArrTask().length; i++) {
                if (i == num) {
                    if (messageJpanel.getLabArrTask()[i].getIcon() == null) {
                        messageJpanel.getLabArrTask()[i].setIcon(CutButtonImage.getImage("inkImg/button/B88.png",-1,-1));
                    }
                } else {
                    if (messageJpanel.getLabArrTask()[i].getIcon() != null) {
                        messageJpanel.getLabArrTask()[i].setIcon(null);
                    }
                }
            }
        } else if (type == 3) {

        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

    }

}
