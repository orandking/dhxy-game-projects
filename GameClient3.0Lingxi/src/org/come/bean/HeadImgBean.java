package org.come.bean;

import javax.swing.ImageIcon;

/**
 * @author HGC<br>
 * @time 2019年12月27日 上午10:32:53<br>
 * @class 类名:HeadImgBean NPC人物头像<br>
 */
public class HeadImgBean {

    /** 字段名:callWhether 是否调用 true调用 false未调用<br> */
    private int num;
    /** 字段名:headImg NPC图像<br> */
    private ImageIcon headImg;

   

	public HeadImgBean(int num, ImageIcon headImg) {
		super();
		this.num = num;
		this.headImg = headImg;
	}
    public boolean is(){
    	return --num<0;
    }
	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public ImageIcon getHeadImg() {
		return headImg;
	}

	public void setHeadImg(ImageIcon headImg) {
		this.headImg = headImg;
	}

    

}
