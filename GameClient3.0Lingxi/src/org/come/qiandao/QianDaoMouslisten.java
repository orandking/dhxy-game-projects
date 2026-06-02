package org.come.qiandao;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JLabel;


public class QianDaoMouslisten implements MouseListener {
    private String daychoose;
    private QianDaoJpanel qianDaoJpanel;
    private QianDaoBtn xuzhaongbtn;
    private QianDaoBtn[] qiandaoday;

    public QianDaoMouslisten(String daychoose, QianDaoJpanel qianDaoJpanel) {
        this.daychoose = daychoose;
        this.qianDaoJpanel = qianDaoJpanel;
    }

    public void mouseClicked(MouseEvent e) {
//        this.qiandaoday = qianDaoJpanel.getQiandaoday();
//        this.xuzhaongbtn = qiandaoday[Integer.valueOf(this.daychoose) - 1];
//        if (this.xuzhaongbtn.getType() == 1) {
//            QianDaoJframe.qianDaoJframeJframe().getQianDaoJpanel().chooseqiandao = this.daychoose;
//            if (Integer.valueOf(this.daychoose) < QianDaoJpanel.getNowDay()) {
//                qianDaoJpanel.getBuqian().setBtn(1);
//                qianDaoJpanel.getQiandao().setBtn(-1);
//            } else if (Integer.valueOf(this.daychoose) > QianDaoJpanel.getNowDay()) {
//                qianDaoJpanel.getBuqian().setBtn(-1);
//                qianDaoJpanel.getQiandao().setBtn(-1);
//            } else if (Integer.valueOf(this.daychoose) == QianDaoJpanel.getNowDay()) {
//                qianDaoJpanel.getQiandao().setBtn(1);
//                qianDaoJpanel.getBuqian().setBtn(-1);
//            }
//        }
        qianDaoJpanel.setGoodPosition(Integer.valueOf(this.daychoose) - 1);
        qianDaoJpanel.setChooseqiandao(daychoose);
    }

    public void mousePressed(MouseEvent e) {
    }

    public void mouseReleased(MouseEvent e) {
    }

    public void mouseEntered(MouseEvent e) {
    }

    public void mouseExited(MouseEvent e) {
    }
}
