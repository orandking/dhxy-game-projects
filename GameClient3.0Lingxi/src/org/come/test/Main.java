//package org.come.test;
//
//import org.come.bean.PathPoint;
//import org.come.login.LoginFrame;
//import org.come.socket.GameClient;
//
//import java.util.Scanner;
//
//public class Main {
//	public static LoginFrame frame;
//	public static int index = 1;
//	public static PathPoint pathPoint = new PathPoint(0, 0);
//
//	public static void main(String[] args) throws Exception {
//		System.setProperty("java.awt.im.style", "on-the-spot");
//		for (int i = 0; i < args.length; i++) {
//			if (args[i].equals("-index") || i < args.length - 1){
//				index = Integer.parseInt(args[i + 1]);
//				break;
//			}
//		}
//		if (index < 0){
//			System.exit(0);
//		}
//		Main.frame = new LoginFrame();
//		new Thread(() -> {
//			Scanner scanner = new Scanner(System.in);
//			while (true){
//				try {
//					Thread.sleep(100);
//				} catch (InterruptedException e) {
//					e.printStackTrace();
//				}
//				String xy = scanner.next();
//				String[] xys = xy.split(":");
//				if (xys.length < 2)continue;
//				pathPoint.setX(Integer.parseInt(xys[0]));
//				pathPoint.setY(Integer.parseInt(xys[1]) + 64);
//			}
//		}).start();
//	}
//}