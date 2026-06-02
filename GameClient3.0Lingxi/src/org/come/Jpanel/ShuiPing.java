package org.come.Jpanel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class ShuiPing {
    public  int LIST_CELL_WIDTH = 100;// 每次滚一次的 刻度
    public  int y = 0;// 滚动轴滑动的刻度
    public  int index = 0; // 用来 计数，算的开始滚动到最后滚动的y
    public int currentResolution = 20; // 动画效果，50毫秒
    public Timer timer1 = null, timer2 = null;// 两个timer 用于 操作两个监听事件
    public int moveMinX;// 每次滚动的开始刻度
    public int moveMaxX;// 每次滚动的结束刻度
    public  int max;// 计算滚动面板的滚动轴的最大滑动刻度
    public JScrollPane scrollPane;
    public ShuiPing(JScrollPane scrollPane){
        this.scrollPane=scrollPane;
    }
    private ActionListener action1 = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            y -= 8;
            if (y <= moveMinX) {
                y = moveMinX;
                timer1.stop();
                if (index > 0) {
                    index--;
                }
            }
            scrollPane.getHorizontalScrollBar().setValue(y);
        }
    };
    private ActionListener action2 = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            y += 8;
            if (y >= moveMaxX) {
                y = moveMaxX;
                timer2.stop();
                index++;
            }
            scrollPane.getHorizontalScrollBar().setValue(y);
        }
    };


    public  int getY() {
        return y;
    }

    public  void setY(int y) {
        this.y = y;
    }

    public  int getIndex() {
        return index;
    }

    public  void setIndex(int index) {
        this.index = index;
    }

    public int getCurrentResolution() {
        return currentResolution;
    }

    public void setCurrentResolution(int currentResolution) {
        this.currentResolution = currentResolution;
    }

    public Timer getTimer1() {
        return timer1;
    }

    public void setTimer1(Timer timer1) {
        this.timer1 = timer1;
    }

    public Timer getTimer2() {
        return timer2;
    }

    public void setTimer2(Timer timer2) {
        this.timer2 = timer2;
    }

    public int getMoveMinX() {
        return moveMinX;
    }

    public void setMoveMinX(int moveMinX) {
        this.moveMinX = moveMinX;
    }

    public int getMoveMaxX() {
        return moveMaxX;
    }

    public void setMoveMaxX(int moveMaxX) {
        this.moveMaxX = moveMaxX;
    }

    public  int getMax() {
        return max;
    }

    public  void setMax(int max) {
        this.max = max;
    }

    public JScrollPane getScrollPane() {
        return scrollPane;
    }

    public void setScrollPane(JScrollPane scrollPane) {
        this.scrollPane = scrollPane;
    }

    public ActionListener getAction1() {
        return action1;
    }

    public void setAction1(ActionListener action1) {
        this.action1 = action1;
    }

    public ActionListener getAction2() {
        return action2;
    }

    public void setAction2(ActionListener action2) {
        this.action2 = action2;
    }

    public void rightmove() {
        max = scrollPane.getHorizontalScrollBar().getMaximum() - scrollPane.getHorizontalScrollBar().getModel().getExtent();// 得到滚动轴
        setMoveMinX(index * LIST_CELL_WIDTH > 0 ? index * LIST_CELL_WIDTH : 0);
        setMoveMaxX(getMoveMinX() + LIST_CELL_WIDTH > max ? max : getMoveMinX() + LIST_CELL_WIDTH);
        if (getMoveMinX() < max) {
            if (getTimer2() == null) {
                setTimer2(new Timer(getCurrentResolution(), getAction2()));
            }
            if (!getTimer2().isRunning()) {
                getTimer2().start();
            }
        }
    }

    public void leftmove() {
        max = scrollPane.getHorizontalScrollBar().getMaximum() - scrollPane.getHorizontalScrollBar().getModel().getExtent();// 得到滚动轴
        setMoveMinX( (index - 1) * LIST_CELL_WIDTH > max ? max : (index - 1) * LIST_CELL_WIDTH);
        setMoveMaxX(index * LIST_CELL_WIDTH > max ? max : index * LIST_CELL_WIDTH);
        if (getMoveMaxX() > 0) {
            if (getTimer1() == null) {
                setTimer1(new Timer(getCurrentResolution(), getAction1()));
            }
            if (!getTimer1().isRunning()) {
                getTimer1().start();
            }
        }
    }
}
