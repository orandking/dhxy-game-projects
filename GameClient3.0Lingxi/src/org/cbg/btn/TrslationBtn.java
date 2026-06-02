package org.cbg.btn;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;

import javax.swing.SwingConstants;

import org.come.Jpanel.RuneOperateJpanel;
import org.come.until.CutButtonImage;

import com.tool.btn.MoBanBtn;

public class TrslationBtn extends MoBanBtn {

    private int caozuo;

    public TrslationBtn(String iconpath, int type) {
        super(iconpath, type);
        // TODO Auto-generated constructor stub
    }

    private RuneOperateJpanel runeOperateJpanel;

    public TrslationBtn(String iconpath, int type, int caozuo, RuneOperateJpanel runeOperateJpanel) {
        super(iconpath, type);
        this.caozuo = caozuo;
        this.runeOperateJpanel = runeOperateJpanel;
    }

    public TrslationBtn(String iconpath, int type, Color[] colors, Font font, String text) {
        super(iconpath, type, colors);
        setText(text);
        setFont(font);
        setVerticalTextPosition(SwingConstants.CENTER);
        setHorizontalTextPosition(SwingConstants.CENTER);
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
        try {
            if (caozuo == 1) { // 饰品重铸
                runeOperateJpanel.getBtnCz().setIcons(CutButtonImage.cuts("inkImg/button/B186.png"));
                runeOperateJpanel.getBtnSj().setIcons(CutButtonImage.cuts("inkImg/button/B183.png"));
                runeOperateJpanel.setRuneType(1);
                runeOperateJpanel.getPerBtn1().setText("重铸");
                runeOperateJpanel.getPerBtn2().setText("重铸规则");
                runeOperateJpanel.changRuneType();
            } else if (caozuo == 2) { // 饰品升级
                runeOperateJpanel.getBtnCz().setIcons(CutButtonImage.cuts("inkImg/button/B185.png"));
                runeOperateJpanel.getBtnSj().setIcons(CutButtonImage.cuts("inkImg/button/B184.png"));
                runeOperateJpanel.setRuneType(2);
                runeOperateJpanel.getPerBtn1().setText("升级");
                runeOperateJpanel.getPerBtn2().setText("升级规则");
                runeOperateJpanel.changRuneType();
            }
        } catch (Exception e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
    }
}
