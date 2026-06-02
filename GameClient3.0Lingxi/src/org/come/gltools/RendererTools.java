package org.come.gltools;

import come.tool.Fighting.FightingMixDeal;
import come.tool.Fighting.Fightingimage;
import come.tool.Fighting.TypeState;
import come.tool.handle.HandleState;
import org.come.Frame.TestPetJframe;
import org.come.Jpanel.TestPetJpanel;
import org.come.Jpanel.TestpackJapnel;

import java.awt.*;
import java.util.List;

import javax.swing.*;

/**
 * JList选项颜色设置
 * @author gl
 * @date 2021-05-24
 * @WeChat Sinmahod
 */
public class RendererTools extends DefaultListCellRenderer {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
    private Color rowcolor;
    private int row;
    private int[] rows;
    private int index;//召唤兽序号
    private int temp;//召唤兽序号

    public RendererTools(int row, Color color) {
        this.rowcolor = color;
        this.row = row;
    }
 
    public RendererTools(int[] rows, Color color) {
        this.rowcolor = color;
        this.rows = rows;
    }
 
    public Component getListCellRendererComponent(JList list, Object value,
            int index, boolean isSelected, boolean cellHasFocus) {
        this.index=index;//召唤兽序号
        String[] split = value.toString().split("@");//召唤兽死亡标记
        temp=split.length;//召唤兽序号
        super.getListCellRendererComponent(list, split[0], index, isSelected, cellHasFocus);
        if (rows==null) {
            if (index == row) {
                setBackground(this.rowcolor);
            }
            //召唤兽死亡标记
            if (FightingMixDeal.State == HandleState.HANDLE_PLAYER){
                if(FightingMixDeal.getdata(0)!=null&&split.length==2) {
                    List<TypeState> data = FightingMixDeal.getdata(0).getFightingManData().cxxx("召唤兽");
                    for (TypeState tt : data) {
                        if (tt.getType().equals(split[1])) {
                            if (tt.getState() == 2 || tt.getState() == 1) {
                                setForeground(Color.red);
                            }
                        }
                    }
                }
            }
        } else {
            for (int i = 0; i < rows.length; i++) {
                if (index == rows[i]) {
                    setBackground(this.rowcolor);
                }
            }
        }
 
        return this;
    }

    @Override
    protected void paintComponent(final Graphics g) {
        super.paintComponent(g);
        if(temp==2){
            Graphics2D g2d = (Graphics2D)g;
            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            ImageIcon peiimg = new ImageIcon("inkImg/button/ss507.png");
            g.drawImage(peiimg.getImage(), 1, 3, 17, 17, null);
            Font fon1t = new Font("宋体", 0, 13);
            g2d.setFont(fon1t);
            g2d.setColor(new Color(255, 255, 255));
            if(index<9){
                g2d.drawString(index + 1 + "", 5, 15);
            }else{
                g2d.drawString(index + 1 + "", 3, 15);
            }
        }
    }
}