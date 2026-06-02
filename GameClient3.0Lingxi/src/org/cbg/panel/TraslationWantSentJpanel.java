package org.cbg.panel;

import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JPanel;

import org.cbg.bean.SearchGoodsBean;
import org.cbg.btn.TrslationBtn;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.CutButtonImage;
import org.come.until.GsonUtil;

/**
 * 我要卖面板
 * 
 * @author Administrator
 * 
 */
public class TraslationWantSentJpanel extends JPanel {
    // 卡片布局
    private TraslationWantSendCardJpanel traslationWantSendCardJpanel;
    /**
     * 寄售商品shoumaishangpin<br>
     * 寄售金钱jishoujinqian<br>
     * 已寄售品yijishoupin<br>
     */
    private TrslationBtn shoumaishangpin, jishoujinqian, yijishoupin;

    public TraslationWantSentJpanel() {
        this.setPreferredSize(new Dimension(590, 380));
        this.setOpaque(false);
        this.setLayout(null);
        traslationWantSendCardJpanel = new TraslationWantSendCardJpanel();
        this.add(traslationWantSendCardJpanel);

        shoumaishangpin = new TrslationBtn("inkImg/button/B135.png", 1);
        jishoujinqian = new TrslationBtn("inkImg/button/B134.png", 1);
        yijishoupin = new TrslationBtn("inkImg/button/B148.png", 1);

        shoumaishangpin.setBounds(10, 1, 100, 26);
        jishoujinqian.setBounds(110, 1, 100, 26);
        yijishoupin.setBounds(210, 1, 100, 26);

        this.add(shoumaishangpin);
        this.add(jishoujinqian);
        this.add(yijishoupin);
        yijishoupin.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub
                try {
                    shoumaishangpin.setIcons(CutButtonImage.cuts("inkImg/button/B136.png"));
                    jishoujinqian.setIcons(CutButtonImage.cuts("inkImg/button/B134.png"));
                    yijishoupin.setIcons(CutButtonImage.cuts("inkImg/button/B147.png"));
                } catch (Exception e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }

                /**
                 * 
                 * 将搜索条件上传服务器操作得到数据 1、获取当前角色ID 2、初始化SearchGoodsBean对象
                 * 3、添加数据（貌似还缺少角色ID）到SearchGoodsBean对象 4、转换为对应的json对象 5、发送给服务器
                 */

                SearchGoodsBean searchGoodsBean = new SearchGoodsBean();
                searchGoodsBean.setPageNum(1);
                searchGoodsBean.setSaletype(1);
                searchGoodsBean.setSalename("");
                String sendmes = Agreement.getAgreement().searchMyWaresAgreement(
                        GsonUtil.getGsonUtil().getgson().toJson(searchGoodsBean));
                SendMessageUntil.toServer(sendmes);

                /**
                 * 展示已寄售品的面板（后面需要注释）
                 */
                traslationWantSendCardJpanel.getVcarCardLayout().show(traslationWantSendCardJpanel, "yijishoupin");
            }
        });
        jishoujinqian.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    shoumaishangpin.setIcons(CutButtonImage.cuts("inkImg/button/B136.png"));
                    jishoujinqian.setIcons(CutButtonImage.cuts("inkImg/button/B133.png"));
                    yijishoupin.setIcons(CutButtonImage.cuts("inkImg/button/B148.png"));
                } catch (Exception e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
                traslationWantSendCardJpanel.getVcarCardLayout().show(traslationWantSendCardJpanel, "jishoujinqian");
            }
        });
        shoumaishangpin.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    shoumaishangpin.setIcons(CutButtonImage.cuts("inkImg/button/B135.png"));
                    jishoujinqian.setIcons(CutButtonImage.cuts("inkImg/button/B134.png"));
                    yijishoupin.setIcons(CutButtonImage.cuts("inkImg/button/B148.png"));
                } catch (Exception e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
                traslationWantSendCardJpanel.getVcarCardLayout().show(traslationWantSendCardJpanel, "jishoushangpin");
            }
        });
    }

    public TraslationWantSendCardJpanel getTraslationWantSendCardJpanel() {
        return traslationWantSendCardJpanel;
    }

    public void setTraslationWantSendCardJpanel(TraslationWantSendCardJpanel traslationWantSendCardJpanel) {
        this.traslationWantSendCardJpanel = traslationWantSendCardJpanel;
    }

    
}
