package come.tool.Scene;

import java.awt.Graphics;


public interface Scene {
	/**大闹天宫*/
	public static final int DNTGID=1011;
	/**获取副本ID*/
	int getSceneId();
	/**绘制*/
    void draw(Graphics g2, long DieTime);
    /**监听*/
    boolean Monitor(int x, int y);
    /**刷新副本数据*/
    void UPData(String[] vs);
    /**取消副本*/
    void end();
}
