package org.soaring.btn;

import java.awt.Color;
import java.awt.event.MouseEvent;

import javax.swing.SwingConstants;

import com.tool.image.ImageMixDeal;
import org.come.Frame.ZhuFrame;
import org.come.bean.LoginResult;
import org.come.shaung.Change_shuangJframe;
import org.come.shaung.Change_shuangJpanel;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.AnalysisString;
import org.come.until.FormsManagement;
import org.soaring.panel.SoaringMainFrame;

import com.tool.btn.MoBanBtn;
import com.tool.role.RoleData;
import com.tool.tcpimg.UIUtils;

public class CharacterBtn extends MoBanBtn {

    /**
     * 字段名:pang <br>
     * 1是名字按钮 2是id按钮 3称谓按钮 4切属性按钮 5转换按钮
     */
    private int pang;

    public CharacterBtn(String iconpath, int type, int pang) {
        super(iconpath, type);
        this.pang = pang;
    }

    public CharacterBtn(String iconpath, int type, Color[] colors, String text, int pang) {
        super(iconpath, type, colors);
        this.pang = pang;
        setText(text);
        setFont(UIUtils.TEXT_FONT2);
        setHorizontalTextPosition(SwingConstants.CENTER);
        setVerticalTextPosition(SwingConstants.CENTER);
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
        LoginResult loginResult=RoleData.getRoleData().getLoginResult();
        switch (pang) {
        case 1:

            break;
        case 2:

            break;
        case 3:// 向服务器发送消息请求称谓列表
            String sendmes = Agreement.getAgreement().TitleListAgreement();
            SendMessageUntil.toServer(sendmes);
            break;
        case 4:
            //双属性
//            if (!AnalysisString.lvlfull(ImageMixDeal.userimg.getRoleShow().getGrade().intValue(), "3转181")){
//                ZhuFrame.getZhuJpanel().addPrompt2("飞升后才可以使用双属性切换");
//                return;
//            }
            int lvltrue = AnalysisString.lvltrue(loginResult.getGrade().intValue());
            Change_shuangJpanel jpanel = Change_shuangJframe.getChange_shuangjframe().getChange_shuangjpanel();
            jpanel.changeSoaringPanel(lvltrue);
            FormsManagement.showForm(120);
            break;
        case 5:
            SoaringMainFrame.getSoaringMainFrame().getSoaringPanel().SoaringExprience(loginResult.getGrade(), loginResult.getExperience(),loginResult.getExtraPointInt("F"), loginResult.getXiuwei());
            FormsManagement.showForm(81);
            break;

        default:
            break;
        }

    }

}
