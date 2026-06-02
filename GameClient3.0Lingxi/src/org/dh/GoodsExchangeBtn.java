package org.dh;

import com.tool.btn.MoBanBtn;
import com.tool.tcpimg.UIUtils;
import org.come.Frame.ZhuFrame;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.GsonUtil;
import org.come.until.MessagrFlagUntil;
import org.come.until.Music;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

/**物品兑换*/
public class GoodsExchangeBtn extends MoBanBtn {
    private final GoodsExchangeJpanel goodJpanel;
    private final int caozuo;
    public static GoodsForGoodsBean goodsbean;

    public GoodsExchangeBtn(String iconpath, int type, String text, int caozuo, GoodsExchangeJpanel goodJpanel) {
        super(iconpath, type);
        this.setText(text);
        this.setFont(UIUtils.TEXT_FONT1);
        this.setForeground(Color.yellow);
        this.setVerticalTextPosition(SwingConstants.CENTER);
        this.setHorizontalTextPosition(SwingConstants.CENTER);
        this.goodJpanel = goodJpanel;
        this.caozuo = caozuo;
        Music.addyinxiao("开关窗口.mp3");
    }
    public GoodsExchangeBtn(String iconpath, int type, String text, int caozuo, Color[] colors, GoodsExchangeJpanel goodJpanel) {
        super(iconpath, type,colors);
        this.setText(text);
        this.setFont(UIUtils.TEXT_HY88);
        this.setVerticalTextPosition(SwingConstants.CENTER);
        this.setHorizontalTextPosition(SwingConstants.CENTER);
        this.goodJpanel = goodJpanel;
        this.caozuo = caozuo;

    }
    /**
     * 鼠标进入
     * @param e
     */
    public void mouseEntered(MouseEvent e) {
        MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
    }
    /**
     * 鼠标离开
     * @param e
     */
    public void mouseExited(MouseEvent e) {
        MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
    }

    public void chooseyes() {
    }

    public void chooseno() {
    }

    public void nochoose(MouseEvent e) {
        int type = -1;
        switch(this.caozuo) {
            case 1:
                String mes = this.goodJpanel.getSrmc().getText();
                if (mes == null || mes == "") {
                    ZhuFrame.getZhuJpanel().addPrompt2("搜索名称不能为空!!");
                    return;
                }
                goodJpanel.setGoodgodbean(new ArrayList<GoodsForGoodsBean>());
                goodJpanel.setSearch(mes);
                goodJpanel.initGoodsList();
                Music.addyinxiao("开关窗口.mp3");
                break;
            case 2:
                String sendmes2 = Agreement.getAgreement().goodforgoodstAgreement(GsonUtil.getGsonUtil().getgson().toJson(goodsbean.getGoodsExchange()));
                SendMessageUntil.toServer(sendmes2);
                Timer timer = new Timer(200, new AbstractAction() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        //goodJpanel.getMoney().setText(new DecimalFormat().format(RoleData.getRoleData().getLoginResult().getGold().longValue()));
                    }
                });
                timer.start();
                Music.addyinxiao("开关窗口.mp3");
                break;
            case 3:
                type = 0;
            case 4:
                if (type == -1)type = 1;
            case 5:
                if (type == -1)type = 2;
            case 6:
                if (type == -1)type = 3;
            case 7:
                if (type == -1)type = 4;
                goodJpanel.setType(type);
                goodJpanel.setGoodgodbean(new ArrayList<GoodsForGoodsBean>());
                goodJpanel.initGoodsList();

        }

    }
}
