package com.tool.tcpimg;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.come.bean.ImgZoom;
import org.come.mouslisten.Mouselistener;
import org.come.until.CutButtonImage;
import org.come.until.ScrenceUntil;
import org.come.until.Util;

public class TipBox{
	  private RichLabel label;
      private int time;
      private ImgZoom imgZoom;
      //x偏移量
      private int px;
      private int width;
      private int height;
	public int deviation = 0;
      public TipBox(String text,String time) {//获取物品提示
          label = new RichLabel(text,UIUtils.TEXT_FONT2);
          label.setLocation(6, 6);
          Dimension d = label.computeSize(16*40);
          label.setSize(d);
          width=d.width+12;
          height=d.height+12;
          this.imgZoom=CutButtonImage.cuts("img/xy2uiimg/88_png.xy2uiimg.png", 6,6, true);
          imgZoom.setMiddlew(d.width);
          imgZoom.setMiddleh(d.height);
          this.time = time==null?Util.TIME_CHAT2:Integer.parseInt(time);//获取物品提示
          px=ScrenceUntil.Screen_x/2-d.width/2;
      }
      public void paint(Graphics g) {
    	  g.translate(px,0);
    	  imgZoom.draw(g);
    	  g.translate(label.getX(),label.getY());
          label.paint(g);
          g.translate(-px-label.getX(),-label.getY());
      }
	public RichLabel getLabel() {
		return label;
	}
	public void setLabel(RichLabel label) {
		this.label = label;
	}
	public boolean IsTime() {
		return time-->0;
	}
	public ImgZoom getImgZoom() {
		return imgZoom;
	}
	public void setImgZoom(ImgZoom imgZoom) {
		this.imgZoom = imgZoom;
	}
	public int getPx() {
		return px;
	}
	public void setPx(int px) {
		this.px = px;
	}
	public int getWidth() {
		return width;
	}
	public void setWidth(int width) {
		this.width = width;
	}
	public int getHeight() {
		return height;
	}
	public void setHeight(int height) {
		this.height = height;
	}

}
