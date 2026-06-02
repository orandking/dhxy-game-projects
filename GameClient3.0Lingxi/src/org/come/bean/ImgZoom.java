package org.come.bean;

import java.awt.Graphics;
import java.awt.Image;

/**
 * 7 9 1 3 切割成7块 0-3四角 45左右边框 67上下边框 8中间直接缩放区域
 * 
 * @author Administrator
 */
public class ImgZoom {

    // 四角大小
    private int edgew;
    private int edgeh;
    // 中间大小
    private int middlew;
    private int middleh;
    // 图像数组
    private Image[] imgs;

    //世界地图
    private Image img;
    public ImgZoom() {
        // TODO Auto-generated constructor stub
    }

    public ImgZoom(ImgZoom imgZoom) {
        // TODO Auto-generated constructor stub
        this.edgew = imgZoom.getEdgew();
        this.edgeh = imgZoom.getEdgeh();
        this.middlew = imgZoom.getMiddlew();
        this.middleh = imgZoom.getMiddleh();
        this.imgs = imgZoom.getImgs();
    }

    public void draw(Graphics g) {
        g.drawImage(imgs[0], 0, 0, edgew, edgeh, null);
        g.drawImage(imgs[1], edgew + middlew, 0, edgew, edgeh, null);
        g.drawImage(imgs[2], 0, edgeh + middleh, edgew, edgeh, null);
        g.drawImage(imgs[3], edgew + middlew, edgeh + middleh, edgew, edgeh, null);
        g.drawImage(imgs[4], 0, edgeh, edgew, middleh, null);
        g.drawImage(imgs[5], edgew + middlew, edgeh, edgew, middleh, null);
        g.drawImage(imgs[6], edgew, 0, middlew, edgeh, null);
        g.drawImage(imgs[7], edgew, edgeh + middleh, middlew, edgeh, null);
        g.drawImage(imgs[8], edgew, edgeh, middlew, middleh, null);
    }
    //世界地图
    public void draw2(Graphics g) {
        g.drawImage(imgs[0], 0, 0, edgew, edgeh, null);
        g.drawImage(imgs[1], edgew + middlew, 0, edgew, edgeh, null);
        g.drawImage(imgs[2], 0, edgeh + middleh, edgew, edgeh, null);
        g.drawImage(imgs[3], edgew + middlew, edgeh + middleh, edgew, edgeh, null);
        g.drawImage(imgs[4], 0, edgeh, edgew, middleh, null);
        g.drawImage(imgs[5], edgew + middlew, edgeh, edgew, middleh, null);
        g.drawImage(imgs[6], edgew, 0, middlew, edgeh, null);
        g.drawImage(imgs[7], edgew, edgeh + middleh, middlew, edgeh, null);
        g.drawImage(img, edgew, edgeh, middlew, middleh, null);
    }
    /** 画任意长度的滚动条 */
    public void drawScroll(Graphics g, int w, int h) {
        g.drawImage(imgs[0], -1, 0, edgew, edgeh, null);
        g.drawImage(imgs[1], -1+edgew + middlew, 0, edgew, edgeh, null);
        g.drawImage(imgs[2], -1, -edgeh + h, edgew, edgeh, null);
        g.drawImage(imgs[3], -1+edgew + middlew, -edgeh + h, edgew, edgeh, null);
        g.drawImage(imgs[4], -1, edgeh, edgew, h - edgeh * 2, null);
        g.drawImage(imgs[5], -1+edgew + middlew, edgeh, edgew, h - edgeh * 2, null);
        g.drawImage(imgs[6], -1+edgew, 0, middlew, edgeh, null);
        g.drawImage(imgs[7], -1+edgew, -edgeh + h, middlew, edgeh, null);
        g.drawImage(imgs[8], -1+edgew, edgeh, middlew, h - edgeh * 2, null);
    }

    // 替换中间背景
    public void middleimg(Image icon) {

        imgs[8] = icon;
        middlew = icon.getWidth(null);
        middleh = icon.getHeight(null);
    }

    public void middleimg2(Image icon) {
        img= icon;
        middlew = icon.getWidth(null);
        middleh = icon.getHeight(null);
    }
    public int getEdgew() {
        return edgew;
    }

    public void setEdgew(int edgew) {
        this.edgew = edgew;
    }

    public int getEdgeh() {
        return edgeh;
    }

    public void setEdgeh(int edgeh) {
        this.edgeh = edgeh;
    }

    public int getMiddlew() {
        return middlew;
    }

    public void setMiddlew(int middlew) {
        this.middlew = middlew;
    }

    public int getMiddleh() {
        return middleh;
    }

    public void setMiddleh(int middleh) {
        this.middleh = middleh;
    }

    public Image[] getImgs() {
        return imgs;
    }

    public void setImgs(Image[] imgs) {
        this.imgs = imgs;
    }

    public Image getImg() {
        return img;
    }

    public void setImg(Image img) {
        this.img = img;
    }
}
