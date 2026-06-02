package org.come.until;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Rectangle;

import javax.swing.plaf.basic.BasicTabbedPaneUI;

import com.tool.tcpimg.UIUtils;

public class JtabbedpaneUI extends BasicTabbedPaneUI {
	

	// 绘制某个选项卡的背景色
	@Override
	protected void paintTabBackground(Graphics g, int tabPlacement,
			int tabIndex, int x, int y, int w, int h, boolean isSelected) {
//		g.setColor(new Color(31, 17, 6));

	}

	// 绘制TabbedPane容器的四周边框样式
	@Override
	protected void paintContentBorder(Graphics g, int tabPlacement,
			int selectedIndex) {
//		g.setColor(new Color(85, 64, 61));
	}
	
	//固定tab标签宽度
    @Override
    protected int calculateTabWidth(int tabPlacement, int tabIndex,
            FontMetrics metrics) {
        return 65;
    }
    
//  //固定tab标签高度
//    @Override
//    protected int calculateTabHeight(int tabPlacement, int tabIndex,
//            int fontHeight) {
//        
//    	return 22;
//    }
    
    @Override
    protected void paintContentBorderTopEdge(Graphics g, int tabPlacement,
    		int selectedIndex, int x, int y, int w, int h) { 	
    	g.setColor(Color.yellow);
    	super.paintContentBorderTopEdge(g, tabPlacement, selectedIndex, x, y, w, h);
    }
    //设置选项卡文字的颜色和样式
        @Override  
       protected void paintText(Graphics g, int tabPlacement, Font font,  
                FontMetrics metrics, int tabIndex, String title,  
                Rectangle textRect, boolean isSelected) {  
        	
           if (isSelected && tabPlacement == TOP) {  
                g.setColor(new Color(177,162,107));  
                g.setFont(UIUtils.TEXT_FONT2);
//                new Font("宋体", Font.BOLD, 16)
            } else {  
                g.setColor(new Color(151,140,118));  
                g.setFont(UIUtils.TEXT_FONT1);
//                new Font("宋体", Font.BOLD, 14)
            }  
//            if (title.length() > TAB_MINIMUM_SIZE) {  
//               title = "..."  
//                        + title.substring(title.length() - TAB_MINIMUM_SIZE + 3,  
//                               title.length());  
//                textRect.x += 14;  
//            }  
//             Font tabFont = new Font("宋体", Font.BOLD, 16);  
//             g.setFont(new Font("宋体", Font.BOLD, 16));  
            g.drawString(title, textRect.x - 8, textRect.y + metrics.getAscent());  
       }  


}
