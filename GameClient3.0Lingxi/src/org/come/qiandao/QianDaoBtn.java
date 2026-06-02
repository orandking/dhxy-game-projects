package org.come.qiandao;

import com.tool.btn.MoBanBtn;
import com.tool.tcpimg.UIUtils;

import java.awt.*;
import java.awt.event.MouseEvent;

import org.come.Frame.ZhuFrame;
import org.come.bean.ApplyQianDao;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.FormsManagement;
import org.come.until.GsonUtil;

public class QianDaoBtn extends MoBanBtn {
    private String choose;
    private int choutype;
    QianDaoJpanel qianDaoJpanel;

    //1,签到,2,补签
    private int caozuo;
    public QianDaoBtn(String iconpath, int type, String text) {
        super(iconpath, type);
        this.setText(text);
        this.choose = text;
        this.setFont(UIUtils.TEXT_FONT1);
        this.setForeground(Color.yellow);
        this.setVerticalTextPosition(0);
        this.setHorizontalTextPosition(0);
    }
    public QianDaoBtn(final String iconpath, final int type, final int caozuo, final String text,QianDaoJpanel qianDaoJpanel) {
        super(iconpath, type);
        this.setText(text);
        this.choose = text;
        this.caozuo = caozuo;
        this.qianDaoJpanel=qianDaoJpanel;
        this.setFont(UIUtils.TEXT_FONT1);
        this.setVerticalTextPosition(0);
        this.setHorizontalTextPosition(0);
    }
    public QianDaoBtn(String iconpath, int type, String text, int choutype) {
        super(iconpath, type);
        this.setText(text);
        this.choose = text;
        this.choutype = choutype;
        this.setFont(UIUtils.TEXT_FONT1);
        this.setForeground(Color.yellow);
        this.setVerticalTextPosition(0);
        this.setHorizontalTextPosition(0);
    }

    public QianDaoBtn(final String iconpath, final int type, final String text, final int caozuo, final int choutype) {
        super(iconpath, type);
        this.setText(text);
        this.choose = text;
        this.choutype = choutype;
        this.caozuo = caozuo;
        this.setFont(UIUtils.TEXT_FONT1);
        this.setVerticalTextPosition(0);
        this.setHorizontalTextPosition(0);
    }

    public void chooseyes() {
    }
    public void chooseno() {
    }
    public void nochoose(MouseEvent e) {
        ApplyQianDao applyQianDao =new ApplyQianDao();
        String sendmes;
        if(caozuo == 1){
            applyQianDao.setType(2);
            if (qianDaoJpanel.getChooseqiandao() == null) {
                qianDaoJpanel.setChooseqiandao(QianDaoJpanel.getNowDay() + "");
            }
            if (Integer.parseInt(qianDaoJpanel.getChooseqiandao()) > QianDaoJpanel.getNowDay()) {
                ZhuFrame.getZhuJpanel().addPrompt2("签到日期选择错误!!");
            }else if (Integer.parseInt(qianDaoJpanel.getChooseqiandao()) != QianDaoJpanel.getNowDay()) {
                ZhuFrame.getZhuJpanel().addPrompt2("该日期只能进行补签!!");
            } else {
                applyQianDao.setDayri(Integer.parseInt(QianDaoJframe.qianDaoJframeJframe().getQianDaoJpanel().chooseqiandao));
                sendmes = Agreement.getAgreement().ROLEQIANDAOAgreement(GsonUtil.getGsonUtil().getgson().toJson(applyQianDao));
                SendMessageUntil.toServer(sendmes);
//                QianDaoJframe.qianDaoJframeJframe().getQianDaoJpanel().chooseqiandao = null;
            }
        }else if (caozuo == 2) {
            applyQianDao.setType(3);
            if (QianDaoJframe.qianDaoJframeJframe().getQianDaoJpanel().chooseqiandao == null) {
                ZhuFrame.getZhuJpanel().addPrompt2("请选择可补签的日期!!");
            }else if (Integer.parseInt(qianDaoJpanel.getChooseqiandao()) >= QianDaoJpanel.getNowDay()) {
                ZhuFrame.getZhuJpanel().addPrompt2("选择的日期无法补签!!");
            }else{
                applyQianDao.setDayri(Integer.valueOf(QianDaoJframe.qianDaoJframeJframe().getQianDaoJpanel().chooseqiandao).intValue());
                sendmes = Agreement.getAgreement().ROLEQIANDAOAgreement(GsonUtil.getGsonUtil().getgson().toJson(applyQianDao));
                SendMessageUntil.toServer(sendmes);
//                QianDaoJframe.qianDaoJframeJframe().getQianDaoJpanel().chooseqiandao = null;
            }
        }else if(caozuo == 3){
            applyQianDao.setType(4);
            applyQianDao.setDayri(this.choutype);
            sendmes = Agreement.getAgreement().ROLEQIANDAOAgreement(GsonUtil.getGsonUtil().getgson().toJson(applyQianDao));
            SendMessageUntil.toServer(sendmes);
//            QianDaoJframe.qianDaoJframeJframe().getQianDaoJpanel().chooseqiandao = null;
        }else{
            if (getText().equals("?")) {
                FormsManagement.showForm(93);
            } else {
                QianDaoJframe.qianDaoJframeJframe().getQianDaoJpanel().chooseqiandao = this.choose;
            }
        }
    }
}
