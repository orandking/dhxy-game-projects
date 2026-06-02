package org.come.until;

import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.awt.image.CropImageFilter;
import java.awt.image.FilteredImageSource;
import java.awt.image.ImageFilter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import org.come.bean.HeadImgBean;
import org.come.bean.ImgZoom;

public class CutButtonImage {
    public static Image cut(String srcImageFile, int path) throws Exception {
        Image img;
        ImageFilter cropFilter;
        BufferedImage src = ImageIO.read(new File(srcImageFile));
        int destWidth = src.getWidth();
        int destHeight = src.getHeight() / 3;
        for (int i = 0; i < 3; i++) {
            if (i == path) {
                cropFilter = new CropImageFilter(0, i * destHeight, destWidth, destHeight);
                img = Toolkit.getDefaultToolkit().createImage(new FilteredImageSource(src.getSource(), cropFilter));
                return img;
            }
        }
        return null;
    }

    static Map<String, ImageIcon[]> img2 = new HashMap<>();
    static Map<String, ImgZoom> img3 = new HashMap<>();
    /** 字段名:img4 NPC人物头像集合<br> */
    static Map<String, HeadImgBean> img4 = new HashMap<>();

    public static ImageIcon[] cuts(String srcImageFile) throws Exception {
        if (img2.get(srcImageFile) != null)
            return img2.get(srcImageFile);
        ImageIcon[] icons = new ImageIcon[3];
        ImageFilter cropFilter;
        File file = new File(srcImageFile);
        if (!file.exists()) {
            System.out.println("没素材:" + srcImageFile);
            icons[0]=getJT();
			icons[1]=getJT();
			icons[2]=getJT();
			return icons;
        }
        BufferedImage src = ImageIO.read(file);
        int destWidth = src.getWidth();
        int destHeight = src.getHeight() / 3;
        for (int i = 0; i < 3; i++) {
            cropFilter = new CropImageFilter(0, i * destHeight, destWidth, destHeight);
            icons[i] = new ImageIcon(Toolkit.getDefaultToolkit().createImage(
                    new FilteredImageSource(src.getSource(), cropFilter)));
        }
        img2.put(srcImageFile, icons);
        return icons;
    }

    public static ImgZoom cuts(String srcImageFile, int w, int h, boolean l) {
        if (img3.get(srcImageFile) != null) {
            return new ImgZoom(img3.get(srcImageFile));
        }
        ImgZoom zoom = new ImgZoom();
        Image[] icons = new Image[9];
        BufferedImage src;
        try {
            src = ImageIO.read(new File(srcImageFile));
            zoom.setMiddlew(src.getWidth() - 2 * w);
            zoom.setMiddleh(src.getHeight() - 2 * h);
            zoom.setEdgew(w);
            zoom.setEdgeh(h);
            zoom.setImgs(icons);
            BufferedImage image1 = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
            drawImg(image1, src, 0, 0);
            icons[0] = image1;
            BufferedImage image2 = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
            drawImg(image2, src, w + zoom.getMiddlew(), 0);
            icons[1] = image2;
            BufferedImage image3 = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
            drawImg(image3, src, 0, h + zoom.getMiddleh());
            icons[2] = image3;
            BufferedImage image4 = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
            drawImg(image4, src, w + zoom.getMiddlew(), h + zoom.getMiddleh());
            icons[3] = image4;
            BufferedImage image5 = new BufferedImage(w, zoom.getMiddleh(), BufferedImage.TYPE_INT_ARGB);
            drawImg(image5, src, 0, h);
            icons[4] = image5;
            BufferedImage image6 = new BufferedImage(w, zoom.getMiddleh(), BufferedImage.TYPE_INT_ARGB);
            drawImg(image6, src, w + zoom.getMiddlew(), h);
            icons[5] = image6;
            BufferedImage image7 = new BufferedImage(zoom.getMiddlew(), h, BufferedImage.TYPE_INT_ARGB);
            drawImg(image7, src, w, 0);
            icons[6] = image7;
            BufferedImage image8 = new BufferedImage(zoom.getMiddlew(), h, BufferedImage.TYPE_INT_ARGB);
            drawImg(image8, src, w, h + zoom.getMiddleh());
            icons[7] = image8;
            if (l) {
                BufferedImage image9 = new BufferedImage(zoom.getMiddlew(), zoom.getMiddleh(),
                        BufferedImage.TYPE_INT_ARGB);
                drawImg(image9, src, w, h);
                icons[8] = image9;
            }
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        img3.put(srcImageFile, zoom);
        return zoom;
    }

    /**
     * 将src按要求画在img
     * 
     * @param w
     *            起始位置
     * @param h
     */
    public static void drawImg(BufferedImage img, BufferedImage src, int w, int h) {
        int maxw = w, maxh = h;
        maxw += img.getWidth();
        maxh += img.getHeight();
        if (maxw > src.getWidth()) {
            maxw = src.getWidth();
        }
        if (maxh > src.getHeight()) {
            maxh = src.getHeight();
        }
        for (int i = w; i < maxw; i++) {
            for (int j = h; j < maxh; j++) {
                img.setRGB(i - w, j - h, src.getRGB(i, j));
            }
        }
    }

    public static ImageIcon JT;
    public static Map<String, SoftReference<ImageIcon>> img = new HashMap<>();

    public static ImageIcon getJT() {
        if (JT == null) {
            JT = new ImageIcon("img/xy2uiimg/小地图红点0000.png");
        }
        return JT;
    }

    public static ImageIcon getImage(String path, int w, int h) {
        if (w == -1) {
            SoftReference<ImageIcon> Simg = img.get(path);
            if (Simg == null || Simg.get() == null) {
                ImageIcon imgp = new ImageIcon(path);
                if (imgp.getIconHeight() == -1) {
                	if (JT == null) {
                        JT = new ImageIcon("img/xy2uiimg/小地图红点0000.png");
                    }
                    imgp = JT;
                }
                Simg = new SoftReference<ImageIcon>(imgp);
                img.put(path, Simg);
            }
            return Simg.get();
        } else {
            String value = w + "" + h + path;
            SoftReference<ImageIcon> Simg = img.get(value);
            if (Simg == null || Simg.get() == null) {
                ImageIcon imgp = getImage(path, -1, -1);
                if (imgp == JT) {
                    return JT;
                }
                if (imgp.getIconHeight() != h || imgp.getIconWidth() != w) {
                    imgp = new ImageIcon(imgp.getImage().getScaledInstance(w, h, 10));
                    Simg = new SoftReference<ImageIcon>(imgp);
                    img.put(value, Simg);
                } else {
                    return imgp;
                }
            }
            return Simg.get();
        }
    }

    public static ImageIcon getCBG(int type, String path, int w, int h) {
        // 2大话币，3道具，5装备，6灵宝，4召唤兽
        if (type == 2) {
            return getImage("img/item/8.png", w, h);
        } else if (type == 3 || type == 5) {// 物品
            return getImage("img/item/" + path + ".png", w, h);
        } else if (type == 4) {// 召唤兽
            ImageIcon pet = getImage("img/head/p" + path + ".png", w, h);
            if (pet == JT) {
                pet = getImage("img/xy2uiimg/101_png.xy2uiimg.pet_def.png", w, h);
            }
            return pet;
        } else if (type == 6) {// 灵宝
            return getImage("img/lingbao/" + path + ".png", w, h);
        }
        if (JT == null) {
            JT = new ImageIcon("img/xy2uiimg/小地图红点0000.png");
        }
        return JT;
    }

    // 宝石图片获取
    public static ImageIcon getGemstoneIcon(String path, int w, int h) {
        return getImage("img/item/" + path + ".png", w, h);
    }

    /** 天演策面板获取 */
    public static ImageIcon TYC(String type) {
        if (type.equals("毒")) {
            return getImage("inkImg/background/66.png", -1, -1);
        } else if (type.equals("三尸虫")) {
            return getImage("inkImg/background/63.png", -1, -1);
        } else if (type.equals("震慑") || type.equals("盘丝") || type.equals("遗忘") || type.equals("魅惑")) {
            return getImage("inkImg/background/64.png", -1, -1);
        } else if (type.equals("风") || type.equals("雷") || type.equals("水") || type.equals("火")) {
            return getImage("inkImg/background/67.png", -1, -1);
        } else {
            return getImage("inkImg/background/65.png", -1, -1);
        }
    }

    /** 天演策技能图标获取 */
    public static ImageIcon TYCSkill(int id) {
        return getImage("img/soaringSkill/40×40/" + id + ".png", -1, -1);
    }
    
    /** 灵犀技能图标获取 */
    public static ImageIcon LxSkill(int id) {
        return getImage("img/skill/wxs_" + id + ".png", -1, -1);
    }

    /**
     * 获取法门技能图标 313611232
     * @param id
     * @return
     */
    public static ImageIcon FmSkill(String id) {
        return getImage("img/soaringSkill/" + id + ".png", -1, -1);
//        return getImage("img/skill/" + id + ".png", 40, 40);
    }

    /** 字段名:headNullImg NPC无头像<br> */
    private static List<String> headNulls=new ArrayList<>();
    /**获取NPC头像*/
    public static HeadImgBean getNPCHeadImg(String imgPath) {
        if (headNulls.contains(imgPath)) {return null;}
    	HeadImgBean imgBean=img4.get(imgPath);
        if (imgBean!=null) {
        	imgBean.setNum(4);
            return imgBean;
		}
        ImageIcon icon = new ImageIcon("img/head/N" + imgPath + ".png");
        if (icon.getIconHeight() == -1) {
        	icon = new ImageIcon("img/head/N600000.png");
        }
        if (icon.getIconHeight() != -1) {
        	imgBean = new HeadImgBean(4, icon);
            img4.put(imgPath, imgBean);
            return imgBean;
		}
        headNulls.add(imgPath);
        return null;
    }
    public static void removeNPCHeadImg() {
    	String key; 
		Iterator<String> it = img4.keySet().iterator();
		while(it.hasNext()) {
			key=it.next();
			HeadImgBean imgBean=img4.get(key);
			if (imgBean.is()) {
				it.remove();
			}
		}
    }
}
