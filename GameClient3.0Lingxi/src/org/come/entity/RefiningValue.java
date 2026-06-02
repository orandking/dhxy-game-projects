package org.come.entity;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;

import org.come.socket.GameClient;

public class RefiningValue {

    private static Image icon = new ImageIcon("inkImg/background/S67.png").getImage();
    private static Image icon2 = new ImageIcon("inkImg/button/14.png").getImage();
    private static Image icon3 = new ImageIcon("inkImg/background/S274.png").getImage();
    private int x;
    private int y;
    private String v1;
    private String v2;
    private boolean is;
    private int type;//0左1右

    public RefiningValue(int x, int y, String v1, String v2, boolean is) {
        super();
        this.x = x;
        this.y = y;
        this.v1 = v1;
        this.v2 = v2;
        if (GameClient.lianhua == 0) {
            this.is = is;
        }
    }
    public RefiningValue(int x, int y, String v1, String v2, boolean is,int type) {
        super();
        this.x = x;
        this.y = y;
        this.v1 = v1;
        this.v2 = v2;
        this.type = type;
        if (GameClient.lianhua == 0) {
            this.is = is;
        }
    }

    public void draw(Graphics g) {
        g.setColor(Color.GREEN);
        g.drawImage(icon, x, y, null);
        if (is) {
            g.drawImage(icon2, x + 112, y + 5, null);
        }
        g.drawString(v1, x + 10, y + 20);
        g.drawString(v2, x + 150, y + 20);
    }
    //属性转移 313611232
    public void draw(Graphics g,String type) {
        g.setColor(Color.GREEN);
        int i=-2;
        int z=10;
        g.drawImage(icon3, x+z, y+i, null);
        if (is) {
            if(this.type==0)
                g.drawImage(icon2, x+z + 112, y+i + 5, null);
        }
        g.drawString(v1, x+z + 10, y+i + 20);
        g.drawString(v2, x+z + 80, y+i + 20);
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public String getV1() {
        return v1;
    }

    public void setV1(String v1) {
        this.v1 = v1;
    }

    public String getV2() {
        return v2;
    }

    public void setV2(String v2) {
        this.v2 = v2;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    //自动炼化
    public boolean isIs() {
        return is;
    }

    public void setIs(boolean is) {
        this.is = is;
    }
}
