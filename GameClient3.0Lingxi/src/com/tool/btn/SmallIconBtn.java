package com.tool.btn;

import java.awt.event.MouseEvent;

import org.come.Jpanel.FrameMessageChangeJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.until.CutButtonImage;
import org.come.until.FormsManagement;
import org.come.until.MessagrFlagUntil;

import come.tool.Fighting.FightingMixDeal;
import come.tool.handle.HandleState;

public class SmallIconBtn extends MoBanBtn {

	private static final long serialVersionUID = -1317308991312686578L;
	private ZhuJpanel zhuJpanel;
    private String text;
    private int caozuo;
    
    
    
    
    public SmallIconBtn(String iconpath, int type, int caozuo, String text, ZhuJpanel zhuJpanel) {
        super(iconpath, type);
        this.zhuJpanel = zhuJpanel;
        this.text = text;
        this.caozuo = caozuo;
    }

    public SmallIconBtn(String iconpath, int type, int caozuo, String text, int num, ZhuJpanel zhuJpanel) {
        super(iconpath, type);
        this.zhuJpanel = zhuJpanel;
        this.text = text;
        this.caozuo = caozuo;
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
        if (text.equals("锁定1")) {
        	try {
	        	if (FrameMessageChangeJpanel.chatbox1.isLock()) {
					this.setIcons(CutButtonImage.cuts("inkImg/button/57.png"));
	        	} else {
	        		this.setIcons(CutButtonImage.cuts("inkImg/button/56.png"));
	        	}
        	} catch (Exception e1) {}
        	FrameMessageChangeJpanel.chatbox1.setLock(!FrameMessageChangeJpanel.chatbox1.isLock());
            //FrameMessageChangeJpanel.chatbox.AddAndSubtract(caozuo);
        } else if (text.equals("锁定2")) {
        	try {
	        	if (FrameMessageChangeJpanel.chatbox2.isLock()) {
					this.setIcons(CutButtonImage.cuts("inkImg/button/57.png"));
	        	} else {
	        		this.setIcons(CutButtonImage.cuts("inkImg/button/56.png"));
	        	}
        	} catch (Exception e1) {}
        	FrameMessageChangeJpanel.chatbox2.setLock(!FrameMessageChangeJpanel.chatbox2.isLock());
        } if (text.equals("向上")) {
			FrameMessageChangeJpanel.chatbox.rollUp();
        } else if (text.equals("向下")) {
    		FrameMessageChangeJpanel.chatbox.rollDown();
        } else if (text.equals("向上1")) {
    		FrameMessageChangeJpanel.chatbox1.rollUp();
        } else if (text.equals("向下1")) {
    		FrameMessageChangeJpanel.chatbox1.rollDown();
        } else if (text.equals("向上2")) {
    		FrameMessageChangeJpanel.chatbox2.rollUp();
        } else if (text.equals("向下2")) {
    		FrameMessageChangeJpanel.chatbox2.rollDown();
        } else if (text.equals("清屏1")) {
            FrameMessageChangeJpanel.chatbox1.AddAndSubtract(caozuo);
        } else if (text.equals("清屏2")) {
            FrameMessageChangeJpanel.chatbox2.AddAndSubtract(caozuo);
        } else if (text.equals("星星")) {
            FrameMessageChangeJpanel.chatbox.AddAndSubtract(caozuo);
        } else if (text.equals("加号")) {
            FrameMessageChangeJpanel.chatbox.AddAndSubtract(caozuo);
        }else if (text.equals("向下11")) {
            FrameMessageChangeJpanel.chatbox.AddAndSubtract(caozuo);
        }else if (text.equals("向上11")) {
            FrameMessageChangeJpanel.chatbox.AddAndSubtract(caozuo);
        }else if (text.equals("向左")) {
            FrameMessageChangeJpanel.chatbox.AddAndSubtract(caozuo);
        } else if (text.equals("减号")) {
            FrameMessageChangeJpanel.chatbox.AddAndSubtract(caozuo);
        } else if (text.equals("添加") && caozuo == 100 && FightingMixDeal.State == HandleState.USUAL) {
            addFriend();
        } else if (text.equals("删除") && caozuo == 100 && FightingMixDeal.State == HandleState.USUAL) {
            // 删除好友
            //PlayerMonitor.deleteFriden(role);
        } else if (text.equals("查找") && caozuo == 101 && FightingMixDeal.State == HandleState.USUAL) {
            FormsManagement.showForm(75);
        }
    }

    /**
     * 添加好友
     */
    public void addFriend() {
        MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE4);
    }
    
	
    
    @Override
    public void mouseReleased(MouseEvent e) {
    	shifang(e);
    }

    @Override
    public void mousePressed(MouseEvent e) {
    	dianji();
    	if (text.equals("向上")) {
    		if (FrameMessageChangeJpanel.chatbox.ScreenFull() != 0) {
    			FrameMessageChangeJpanel.chatbox.rollUp();
			}
        } else if (text.equals("向下")) {
        	if (FrameMessageChangeJpanel.chatbox.ScreenFull() != 0) {
        		FrameMessageChangeJpanel.chatbox.rollDown();
			}
        } else if (text.equals("向上1")) {
        	if (FrameMessageChangeJpanel.chatbox1.ScreenFull() != 0) {
        		FrameMessageChangeJpanel.chatbox1.rollUp();
			}
        } else if (text.equals("向下1")) {
        	if (FrameMessageChangeJpanel.chatbox1.ScreenFull() != 0) {
        		FrameMessageChangeJpanel.chatbox1.rollDown();
			}
        } else if (text.equals("向上2")) {
        	if (FrameMessageChangeJpanel.chatbox2.ScreenFull() != 0) {
        		FrameMessageChangeJpanel.chatbox2.rollUp();
			}
        } else if (text.equals("向下2")) {
        	if (FrameMessageChangeJpanel.chatbox2.ScreenFull() != 0) {
        		FrameMessageChangeJpanel.chatbox2.rollDown();
			}
        }
    }
}
