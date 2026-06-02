package org.come.until;

import javax.swing.JTextArea;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;

/**
 * 自定义JTextArea
 * @author Administrator
 *
 */
public class LimitNumTextArea extends JTextArea
{
    public LimitNumTextArea(int length) {
        setDocument(new LimitNumDocument(length));
    }

    private class LimitNumDocument extends PlainDocument {
        private int fLength = -1; // 可任意输入
        public LimitNumDocument(int length) {
            fLength = length;
        }

        @Override
		public void insertString(int offs, String str, AttributeSet attr)
            throws BadLocationException
        {
            int originalLength = getLength();
            if (originalLength <= 0) {
                super.insertString(offs, str, attr);
                return;
            }

            char[] input = str.toCharArray();
            int inputLength = 0;
            for (int i = 0; i < input.length; i++) {
                if (originalLength + inputLength >= fLength) {
                    break;
                }
                inputLength++;
            }
            super.insertString(offs, new String(input, 0, inputLength), attr);
        }
    }
}