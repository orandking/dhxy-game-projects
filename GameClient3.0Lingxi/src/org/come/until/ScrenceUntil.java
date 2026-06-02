package org.come.until;

import java.awt.BorderLayout;
import java.awt.Dimension;

import org.come.Frame.DuelBoardJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.FrameMessageChangeJpanel;
import org.come.Jpanel.GameJpanel;
import org.come.control.TestMain;

import com.tool.image.ImageMixDeal;
import com.tool.time.TimeLimit;
import org.come.gltools.HuanPiConfig;

/**
 * 
 * @author 黄建彬
 * 
 *         屏幕变化大小
 */
public class ScrenceUntil {
    // 屏幕大小
    public static int Screen_x = 800;
    public static int Screen_y = 600;
    // 聊天框大小
    public static int ChatFram_X = 375;
    public static int ChatFram_y = 600;
    // 聊天输入框的宽度
    public static int SendMsg_x = 400;
    // 组队头像放置位置
    public static int TeamImg_x = 200;

    /**
     * 切换屏幕大小 0 800*600 1 1024* 768
     */
    public static void ScreceChange(int type) {
        switch (type) {
        case 0:
            Screen_x = 800;
            Screen_y = 600;
            ChatFram_y = 600;
            SendMsg_x = 302;
            TeamImg_x = 280;
                ZhuFrame.getZhuJpanel().getjLabelSendMes().setIcon(CutButtonImage.getImage("inkImg/background/S31.png", SendMsg_x, 42));
            break;
        case 1:
            Screen_x = 950;  //150
            Screen_y = 670;  //70
            ChatFram_y = 670;//70
            SendMsg_x = 453; //151
            TeamImg_x = 350; //150
                ZhuFrame.getZhuJpanel().getjLabelSendMes().setIcon(CutButtonImage.getImage("inkImg/background/S31.png", SendMsg_x, 42));
            break;
        case 2:
            Screen_x = 1400;
            Screen_y = 880;
            ChatFram_y = 880;
            SendMsg_x = 906;
            TeamImg_x = 800;
                ZhuFrame.getZhuJpanel().getjLabelSendMes().setIcon(CutButtonImage.getImage("inkImg/background/S31.png", SendMsg_x, 42));
            break;
        default:
            break;
        }
        change();
    }

    /**
     * 根据屏幕大小切换
     */
    public static void change() {
        GameJpanel.getGameJpanel().remove(ZhuFrame.getzhuframe());
        ZhuFrame.getzhuframe().remove(ZhuFrame.getZhuJpanel());
        ZhuFrame.getzhuframe().remove(ZhuFrame.getzhuframe().getChangeJpanel());
        if (FrameMessageChangeJpanel.chatbox.isDisplay()) {
            TestMain.gameJframe.setSize(Screen_x + 6, Screen_y + 28);
        } else {
            TestMain.gameJframe.setSize(Screen_x + ChatFram_X + 6, Screen_y + 28);
        }
        ZhuFrame.getzhuframe().getChangeJpanel().BtnChange();
        ZhuFrame.getzhuframe().getChangeJpanel().setPreferredSize(new Dimension(ChatFram_X, ChatFram_y));
        ZhuFrame.getZhuJpanel().setPreferredSize(new Dimension(Screen_x, Screen_y));
        ZhuFrame.getZhuJpanel().BtnChange();
        ZhuFrame.getzhuframe().add(ZhuFrame.getZhuJpanel(), BorderLayout.WEST);
        ZhuFrame.getzhuframe().add(ZhuFrame.getzhuframe().getChangeJpanel(), BorderLayout.EAST);
        ZhuFrame.getzhuframe().pack();
        ZhuFrame.getzhuframe().setBounds(0, 0, ZhuFrame.getzhuframe().getWidth(), ZhuFrame.getzhuframe().getHeight());
        GameJpanel.getGameJpanel().getMouse().setSize(Screen_x + ChatFram_X, Screen_y);
        GameJpanel.getGameJpanel().add(ZhuFrame.getzhuframe());
        Util.mapmodel.force(ImageMixDeal.userimg.getRoleShow().getX(), ImageMixDeal.userimg.getRoleShow().getY());
        if (TimeLimit.timeLimit != null)
            TimeLimit.getLimits().Sorting();
        if (FormsManagement.getInternalForm2(9)!=null) {
        	if (FormsManagement.getframe(9).isVisible()) {
                if (DuelBoardJframe.getDuelBoardJframe().getDuelBoardJpanel().isShowType()) {
                    FormsManagement.getframe(9).setBounds(Screen_x - 210, 215, FormsManagement.getframe(9).getWidth(),FormsManagement.getframe(9).getHeight());
                } else {
                    FormsManagement.getframe(9).setBounds(Screen_x - 18, 215, FormsManagement.getframe(9).getWidth(),FormsManagement.getframe(9).getHeight());
                }
            }	
		} 
    }
}
