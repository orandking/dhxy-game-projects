package org.come.tianti;

import javax.swing.*;

public class EventSelecton {
    private JLabel[] JLabel = new JLabel[2];

    private Integer index;

    public EventSelecton(JLabel jLabel0, JLabel jLabel1) {
        JLabel[0] = jLabel0;
        JLabel[1] = jLabel1;
        this.index = 0;
    }

    public javax.swing.JLabel[] getJLabel() {
        return JLabel;
    }

    public void setJLabel(javax.swing.JLabel[] JLabel) {
        this.JLabel = JLabel;
    }

    public Integer getIndex() {
        return index;
    }

    public void setIndex(Integer index) {
        this.index = index;
    }
}
