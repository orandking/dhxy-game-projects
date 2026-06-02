package org.come.Jpanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import org.come.socket.DownLoadTxt;
import org.come.until.CreateTextUtil;
import org.come.until.FontUntil;

import com.tool.tcpimg.ChatBox;
import com.tool.tcpimg.UIUtils;

import io.netty.util.internal.StringUtil;
import org.come.until.NewAESUtil;

public class GGJpanel extends JPanel {
	ChatBox box=new ChatBox();
	
	public GGJpanel() {
		// TODO Auto-generated constructor stub
		box=new ChatBox();
		List<String> sb=getGG();
		for (int i = 0; i < sb.size(); i++) {
			box.addText(sb.get(i), 580,UIUtils.TEXT_HY192);
		}
		 this.setPreferredSize(new Dimension(682, 475));
		 this.setBackground(UIUtils.Color_BACK);
		 this.setFont(new Font("楷体", 1, 30));
		 this.setForeground(new Color(189,177,135));
	}
	
//	public static void main(String[] args) throws Exception{
//		List<String> list = new GGJpanel().getGG();
////		File f = new File("http://49.232.111.105:8083/GameServer/GetTXT/gg.txt");
////        URL url = new URL("http://49.232.111.105:8083/GameServer/GetTXT/gg.txt?" + System.currentTimeMillis());
////        text("http://49.232.111.105:8083/GameServer/GetTXT/gg.txt?1631549300713", "xxxxxxx");
//
////		FileOutputStream fs=new FileOutputStream( "http://49.232.111.105:8083/GameServer/GetTXT/gg.txt?" + System.currentTimeMillis());
//		byte[] buffer =new byte[1024*1024];
//		int bytesum = 0;
//		int byteread = 0;
////		while ((byteread=stream.read(buffer))!=-1)
////		{
////			bytesum+=byteread;
////			fs.write(buffer,0,byteread);
////			fs.flush();
////		}
////		fs.close();
////		stream.close();
//		System.out.println(list);
//	}
	public static void text(String path,String msg){
		/** 三端加密修改  zrikka 2020-0408 */
		try {
//			String vvvStr = NewAESUtil.AESJDKEncode(msg);
//			vvvStr=vvvStr.substring(0, vvvStr.length()-1);
			byte[] vvv = msg.getBytes();
			CreateTextUtil.createFile(path, vvv);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		/** 2.5加密(旧的)  **/
//		try {
//			byte[] vvv = MessageGZIP.compressToByte(msg);
//			vvv = NewAESUtil.Encode.doFinal(vvv);
//			if (vvv.length > 10) {
//				byte a = vvv[vvv.length - 4];
//				vvv[vvv.length - 4] = vvv[4];
//				vvv[4] = a;
//			}
//			CreateTextUtil.createFile(path, vvv);
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
	}
	public List<String> getGG(){
		String v = DownLoadTxt.getDownLoadTxt().GetServerTxt("gg.txt");
		if(v != null && v.length() != 0) {
			String[] vs = v.split("\r\n");
			if (vs.length == 1) {
				vs = v.split("\n");
			}
			// 数组元素为空的时候增加一个空格，避免数组被忽略不进行换行
			for (int i = 0 ; i < vs.length ; i++) {
				if (StringUtil.isNullOrEmpty(vs[i])) {
					vs[i] = " ";
				}
			}
			
			return Arrays.asList(vs);
		}
		return new ArrayList<String>();
	}
	
	
	
	private ImageIcon icon;
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if (icon==null)icon=new ImageIcon("img/background/gg.png");
		g.drawImage(icon.getImage(),0,0,682, 475,this);
		Graphics2D g2d = (Graphics2D)g.create();
		g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		g2d.drawString("最新公告", 275, 32);
		
		Graphics2D g22 = (Graphics2D) g2d.create(50, 50, 682, 475);
		box.paint(g22);
		g22.dispose();
	}
}
