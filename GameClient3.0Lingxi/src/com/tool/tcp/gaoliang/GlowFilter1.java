package com.tool.tcp.gaoliang;


import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.ConvolveOp;
import java.awt.image.Kernel;

public class GlowFilter1 {

    public static BufferedImage filter(BufferedImage src, BufferedImage dst) {
        int width = src.getWidth();
        int height = src.getHeight();
        int[] inPixels = new int[width * height];
        int[] outPixels = new int[width * height];
        src.getRGB(0, 0, width, height, inPixels, 0, width);

        src.getRGB(0, 0, width, height, outPixels, 0, width);
        float a = 4.0F * 0.2f;
        int index = 0;

        for(int y = 0; y < height; ++y) {
            for(int x = 0; x < width; ++x) {
                int rgb1 = outPixels[index];
                int r1 = rgb1 >> 16 & 255;
                int g1 = rgb1 >> 8 & 255;
                int b1 = rgb1 & 255;
                int rgb2 = inPixels[index];
                int r2 = rgb2 >> 16 & 255;
                int g2 = rgb2 >> 8 & 255;
                int b2 = rgb2 & 255;
                r1 = PixelUtils.clamp((int)((float)r1 + a * (float)r2));
                g1 = PixelUtils.clamp((int)((float)g1 + a * (float)g2));
                b1 = PixelUtils.clamp((int)((float)b1 + a * (float)b2));
                inPixels[index] = rgb1 & -16777216 | r1 << 16 | g1 << 8 | b1;
                ++index;
            }
        }

        dst.setRGB(0, 0, width, height, inPixels, 0, width);
        return dst;
    }
    public static BufferedImage applyHighlight(BufferedImage image, float brightness) {
        BufferedImage highlightedImage = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);

        // 遍历每个像素
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int rgb = image.getRGB(x, y);
                Color color = new Color(rgb, true);

                // 调整亮度
                float[] hsb = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
                float newBrightness = Math.min(hsb[2] + brightness, 1.0f);
                int newRGB = Color.HSBtoRGB(hsb[0], hsb[1], newBrightness);
                highlightedImage.setRGB(x, y, newRGB);
            }
        }

        return highlightedImage;
    }


        public static BufferedImage applyGlowFilter(BufferedImage image, Color glowColor, int glowRadius) {
            // 创建一个 BufferedImage，用于存储滤镜效果
            BufferedImage glowImage = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);

            // 创建 Graphics2D 对象并绘制原始图像
            Graphics2D g2d = glowImage.createGraphics();
            g2d.drawImage(image, 0, 0, null);
            g2d.dispose();

            // 创建高斯模糊滤镜
            GaussianBlurFilter blurFilter = new GaussianBlurFilter(glowRadius);

            // 创建一个临时 BufferedImage，用于存储模糊图像
            BufferedImage tempImage = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);

            // 将原始图像应用模糊滤镜
            blurFilter.filter(glowImage, tempImage);

            // 创建 Graphics2D 对象并绘制发光效果
            g2d = glowImage.createGraphics();
            g2d.setComposite(AlphaComposite.SrcIn);
            g2d.setColor(glowColor);
            g2d.fillRect(0, 0, image.getWidth(), image.getHeight());
            g2d.dispose();

            // 将模糊图像与发光图像合并
            g2d = glowImage.createGraphics();
            g2d.drawImage(tempImage, 0, 0, null);
            g2d.dispose();

            return glowImage;
        }

        // 高斯模糊滤镜实现
        static class GaussianBlurFilter {
            private final int radius;

            public GaussianBlurFilter(int radius) {
                this.radius = radius;
            }

            public void filter(BufferedImage srcImage, BufferedImage destImage) {
                Graphics2D g2d = destImage.createGraphics();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.drawImage(srcImage, 0, 0, null);

                int size = radius * 2 + 1;
                float weight = 1.0f / (size * size);
                float[] data = new float[size * size];

                for (int i = 0; i < data.length; i++) {
                    data[i] = weight;
                }

                Kernel kernel = new Kernel(size, size, data);
                ConvolveOp op = new ConvolveOp(kernel, ConvolveOp.EDGE_NO_OP, null);
                op.filter(destImage, srcImage);
                g2d.dispose();
            }
        }
}
