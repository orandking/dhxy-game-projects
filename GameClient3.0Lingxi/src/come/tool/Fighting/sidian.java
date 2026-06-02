package come.tool.Fighting;

/**
 * 4点坐标
 * @author Administrator
 *
 */
public class sidian {

	private int x;
	private int y;
	private int z;//方向,上 6 下 4 左 5 右7 左下 1 左上2  右下 0 右上 3
	private int w;//动作,1跑,2,站
	
	public void setsidian(int x, int y, int z, int w) {
		this.x = x;
		this.y = y;
		this.z = z;
		this.w = w;
	}
	public sidian(int x, int y, int z, int w) {
		super();
		this.x = x;
		this.y = y;
		this.z = z;
		this.w = w;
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
	public int getZ() {
		return z;
	}
	public void setZ(int z) {
		this.z = z;
	}
	public int getW() {
		return w;
	}
	public void setW(int w) {
		this.w = w;
	}
	
	
}
