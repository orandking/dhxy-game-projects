package org.cbg.btn;

import java.awt.Color;
import java.awt.Desktop;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.net.URI;

import javax.swing.SwingConstants;

import org.cbg.frame.TraslationCommodityJFrame;
import org.cbg.panel.TraslationCommodityMainJPane;
import org.come.Frame.OptionsJframe;
import org.come.Frame.ZhuFrame;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;

import com.tool.btn.MoBanBtn;

import come.tool.JDialog.TiShiUtil;
import org.come.until.MessagrFlagUntil;

public class CBGLijigoumaiBtn extends MoBanBtn {

    private TraslationCommodityMainJPane traslationCommodityMainJPane;
    int caozuo=0;//藏宝阁下单
    // public CBGLijigoumaiBtn(String iconpath, int type, String text,
    // TraslationCommodityMainJPane traslationCommodityMainJPane) {
    // super(iconpath, type);
    // // TODO Auto-generated constructor stub
    // this.setText(text);
    // setFont(UIUtils.TEXT_FONT1);
    // setForeground(UIUtils.getColor("yellow"));
    // setVerticalTextPosition(SwingConstants.CENTER);
    // setHorizontalTextPosition(SwingConstants.CENTER);
    // this.traslationCommodityMainJPane = traslationCommodityMainJPane;
    // }

    public CBGLijigoumaiBtn(String iconpath, int type, Color[] colors, Font font, String text,int caozuo,
            TraslationCommodityMainJPane traslationCommodityMainJPane) {
        super(iconpath, type, colors);
        // TODO Auto-generated constructor stub
        this.setText(text);
        this.caozuo=caozuo;//藏宝阁下单
        setFont(font);
        setVerticalTextPosition(SwingConstants.CENTER);
        setHorizontalTextPosition(SwingConstants.CENTER);
        this.traslationCommodityMainJPane = traslationCommodityMainJPane;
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
        // TODO Auto-generated method stub

        // TODO Auto-generated method stub
        Desktop desktop = Desktop.getDesktop();

        if(caozuo==1) {
            // 判断是否是公示期的物品
            int type = 1;
            if (traslationCommodityMainJPane.getIncreaseAmount().isVisible()) {
                type = 1;
                //藏宝阁下单 注释
//                if (traslationCommodityMainJPane.getGouxuan().getName().equals("1")) {
//                    ZhuFrame.getZhuJpanel().addPrompt2("所选物品还在公示期请先勾选确认");
//                    return;
//                }
            } else {
                type = 2;
            }
            //TODO 藏宝阁确认购买发起请求到服务端
            try {
//                OptionsJframe.getOptionsJframe().getOptionsJpanel().showBox(TiShiUtil.CBGBuy, traslationCommodityMainJPane.getName(), "#W确认花费#R" + traslationCommodityMainJPane.getJine().getText() + "#W仙玉来购买这件物品?");
                OptionsJframe.getOptionsJframe().getOptionsJpanel().showBox(TiShiUtil.CBGBuy, traslationCommodityMainJPane.getName(), "#W确认拍下这件物品?");
            } catch (Exception ee) {
                ee.printStackTrace();
            }
        }else if(caozuo==2){
            //联系卖家 藏宝阁下单
            MessagrFlagUntil.ShowMessage(TraslationCommodityJFrame.getTraslationCommodityJFrame().getTraslationCommodityMainJPane().getNickname().getText());
        }

    }

}
