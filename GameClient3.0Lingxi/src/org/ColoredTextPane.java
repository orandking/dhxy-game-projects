package org;

import org.come.until.SrcollPanelUI;

import javax.swing.*;
import javax.swing.text.AttributeSet;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyleContext;
import java.awt.*;

public class ColoredTextPane extends JTextPane {
    public ColoredTextPane() {
        super();
        this.setOpaque(false);
    }

    public void append(Color c, String s) {
        setText(null);
        StyleContext sc = StyleContext.getDefaultStyleContext();
        AttributeSet attributeSet = sc.addAttribute(SimpleAttributeSet.EMPTY, StyleConstants.Foreground, c);

        SimpleAttributeSet alignRight = new SimpleAttributeSet();
        StyleConstants.setAlignment(alignRight, StyleConstants.ALIGN_LEFT);
        this.getStyledDocument().setParagraphAttributes(0, this.getStyledDocument().getLength(), alignRight, false);

        int length = getDocument().getLength();
        setCaretPosition(length);
        setCharacterAttributes(attributeSet,false);
        replaceSelection(null);
        replaceSelection(s);
    }

    public static void main(String[] args) {
        ColoredTextPane  areaMsg1 = new ColoredTextPane();
        areaMsg1.append(Color.red,"1111");
        areaMsg1.append(Color.GREEN,"2222");
        int length = areaMsg1.getDocument().getLength();
        System.out.println("长度:"+length);
        JFrame jFrame = new JFrame();
        JScrollPane scrollPane = new JScrollPane(areaMsg1);
        scrollPane.getVerticalScrollBar().setUI(new SrcollPanelUI());
        scrollPane.getVerticalScrollBar().setUnitIncrement(30);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setOpaque(false);
        scrollPane.setBounds(50, 99, 512, 357);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jFrame.getContentPane().add(scrollPane);
        jFrame.setLocationRelativeTo(null);
        jFrame.setBounds(450,130,1300, 800);
        jFrame.setVisible(true);
        jFrame.setResizable(false);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
