package com.main;

import com.alibaba.fastjson.JSONObject;
import com.mashape.unirest.http.Unirest;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.User32;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinUser;
import com.sun.jna.win32.StdCallLibrary;
import org.come.bean.PathPoint;
import org.come.login.LoginFrame;
import org.come.socket.AgreementUtil;
import org.come.socket.GameClient;
import org.come.until.NewAESUtil;
import org.come.until.ScrenceUntil;
import org.come.until.StringUtil;
import org.come.until.Util;
import tab.TabJFrame;

import javax.crypto.Mac;
import javax.servlet.http.HttpServletResponse;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.*;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.TimeUnit;

public class Main {
	public static int type=1;//1=单开调试,0多开器
	public static LoginFrame frame;
	public static int index = 1;
	public static PathPoint pathPoint = new PathPoint(0, 0);
	public static TabJFrame tabJFrame;
	/**
	 * 如果你需要在IDEA内运行就把这个设位true
	 * 如果生成登录器输入false
	 */
	public static boolean debug = true;
	public static String dir = System.getProperty("user.dir");
	public static WinDef.HWND showHWND;
	public static WinDef.HWND ts = null;
	public static boolean exit = false;
	public static boolean addIng = false;
	public static int lastX = -1;
	public static int lastY = -1;
	public static String title = GameClient.BT;//设置多开器顶部文字内容
	private static Main instance = null;
	public static Map<Integer, WinDef.HWND> hwnds = new HashMap<>();
	public static Main getInstance() {
		return instance;
	}

	public static void main(String[] args) throws Exception {
//		String arch = System.getProperty("sun.arch.data.model"); //获取计算机位数
		System.setProperty("java.awt.im.style", "on-the-spot");
		dankai();//单开调试
//		tabMain(args);//多开器
	}


	public static void dankai(){
		type=1;
		frame = new LoginFrame(type);
		//		jiami();
//				mapzb();
	}
	public static void duokai(String[] args){
		for (int i = 0; i < args.length; i++) {
			if (args[i].equals("-index") || i < args.length - 1){
				index = Integer.parseInt(args[i + 1]);
				break;
			}
		}
		if (index < 0){
			System.exit(0);
		}
		type=0;
		frame = new LoginFrame(type);
		new Thread(() -> {
			Scanner scanner = new Scanner(System.in);
			while (true){
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				String xy = scanner.next();
				String[] xys = xy.split(":");
				if (xys.length < 2)continue;
				pathPoint.setX(Integer.parseInt(xys[0]));
				pathPoint.setY(Integer.parseInt(xys[1]) + 64);
			}
		}).start();
	}

	/**
	 * 生成随机刷怪坐标
	 */
	private static void mapzb() {
		Random random = new Random();
		StringBuffer sb =new StringBuffer();
		for(int i =0;i<50;i++){
			int t1 =random.nextInt(3270)+1;
			int t2 =random.nextInt(2048)+1;
			sb.append(t1).append(",").append(t2).append("|");
		}
		System.out.println(sb.toString());
	}

	private static void jiami() throws Exception{
        //加密================
		String mes="42.193.179.189=7100=8083=100=微变区|42.193.179.189=7101=8084=200=中变区|127.0.0.1=7100=8083=100=本地调试";
        mes = NewAESUtil.AESJDKEncode(mes);
        System.out.println("加密后:"+mes);
        //加密================
		mes = NewAESUtil.AESJDKDncode_utf8(mes);
        System.out.println("解密后:"+mes.substring(13));

    }

    private static void regeng() throws Exception{
        String fileUrl="http://42.193.179.189:8083/update/1.exe";
		String fileLocal="resource/../天启部落中变v1.0.exe";
		new Thread(new Runnable() {
				 @Override
				 public void run() {
					 try {
						 downloadFile(fileUrl,fileLocal);
					 } catch (Exception e) {
						 e.printStackTrace();
					 }
				 }
				 }).start();
        //启动
//		Desktop.getDesktop().open(new File("resource/../天启部落中变v1.0.exe"));
    }

	public static void downloadFile(String fileUrl,String savePath) throws Exception {
		File file=new File(savePath);
		//判断文件是否存在，不存在则创建文件
		if(!file.exists()){
			file.createNewFile();
		}
		URL url = new URL(fileUrl);
		HttpURLConnection urlCon = (HttpURLConnection) url.openConnection();
		urlCon.setConnectTimeout(6000);
		urlCon.setReadTimeout(6000);
		int code = urlCon.getResponseCode();
		if (code != HttpURLConnection.HTTP_OK) {
			throw new Exception("文件读取失败");
		}
		DataInputStream in = new DataInputStream(urlCon.getInputStream());
		DataOutputStream out = new DataOutputStream(new FileOutputStream(savePath));
		byte[] buffer = new byte[2048];
		int count = 0;
		while ((count = in.read(buffer)) > 0) {
			out.write(buffer, 0, count);
		}
		try {
			if(out!=null) {
				out.close();
			}
			if(in!=null) {
				in.close();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static String post(String data, String connectionUrl, Map<String, Object> parameters,
							  Map<String, String> headers) throws Exception {
//        		String ret="";
//		Map<String, String> headers = new HashMap<String, String>();
//		headers.put("Content-Type", "application/json");
//		try {
//			ret = post(data, "http://www.qidatian.com/backend/testJup/586f34a3c0544ac6ab412a52c8863154/1/1/7863", null, headers);
//		} catch (Exception e1) {
//			e1.printStackTrace();
//		}
		// 返回请求结果
		String info = "";
		try {
			com.mashape.unirest.http.HttpResponse<String> response = Unirest.post(connectionUrl)
					.headers(headers).queryString(parameters).body(data)
					.asString();
			info = response.getBody();
			return info;
		} catch (Exception e) {
			throw new Exception("调用接口失败：" + e);
		}
	}



	public static void tabMain(String[] args){
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (ClassNotFoundException e) {
			throw new RuntimeException(e);
		} catch (InstantiationException e) {
			throw new RuntimeException(e);
		} catch (IllegalAccessException e) {
			throw new RuntimeException(e);
		} catch (UnsupportedLookAndFeelException e) {
			throw new RuntimeException(e);
		}
		tabJFrame = new TabJFrame();
		tabJFrame.setVisible(true);
		tabJFrame.addKeyListener(new KeyListener() {
			@Override
			public void keyTyped(KeyEvent e) {
				System.out.println("安心");
			}

			@Override
			public void keyPressed(KeyEvent e) {
				System.out.println("安心");
			}

			@Override
			public void keyReleased(KeyEvent e) {
				System.out.println("安心");
			}
		});
		tabJFrame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				tabJFrame.games.forEach((k, p) -> p.destroy() );
				exit = true;
				new Timer().schedule(new TimerTask() {
					@Override
					public void run() {
						System.exit(0);
					}
				}, 1000L);
			}
		});
		tabJFrame.addWindowFocusListener(new WindowAdapter() {
			@Override
			public void windowGainedFocus(WindowEvent e){
				User32.INSTANCE.AttachThreadInput(
						new WinDef.DWORD(User32.INSTANCE.GetWindowThreadProcessId(ts, null)),
						new WinDef.DWORD(User32.INSTANCE.GetWindowThreadProcessId(showHWND, null)),
						true);
			}
		});
		Runtime.getRuntime().addShutdownHook(new Thread(() -> {
			tabJFrame.games.forEach((k, p) -> p.destroy());
			exit = true;
		}));
		new Thread(() -> {
			while (!exit){
				try {
					for (Iterator<Map.Entry<Integer, Process>> iterator = tabJFrame.games.entrySet().iterator();
						 iterator.hasNext();
							) {
						Map.Entry<Integer, Process> entry = iterator.next();
						hwnds.put(entry.getKey(), null);
						Process process = tabJFrame.games.get(entry.getKey());
						if (!process.isAlive()) {
							tabJFrame.removeGame(entry.getKey());
							iterator.remove();
						}
					}
					if (tabJFrame.getX() != lastX || tabJFrame.getY() != lastY){
						Process process = tabJFrame.games.get(tabJFrame.getShouId());
						try {
							process.getOutputStream().write((tabJFrame.getX() + ":" + tabJFrame.getY() + "\n").getBytes());
							process.getOutputStream().flush();
							lastY = tabJFrame.getY();
							lastX = tabJFrame.getX();
						} catch (Exception e) {
							System.out.println(e);
						}
					}
					if (tabJFrame.games.size() <=0){
						System.exit(0);
					}
					if (ts==null)ts = User32.INSTANCE.FindWindow("SunAwtFrame", title);
					if (hwnds.containsValue(null)) {
						hwnds.forEach((k, v) -> {
							WinDef.HWND hWnd = User32.INSTANCE.FindWindow("SunAwtFrame", "天启部落" + k);
							if (hWnd != null) {
								User32.INSTANCE.SetParent(hWnd, ts);
								User32.INSTANCE.SetWindowPos(hWnd, null
										,0, 0, 0,0,0x0004 | 0x0080 | 0x0001 | 0x0002);
							}
						});
					}
					User32.INSTANCE.EnumChildWindows(ts, (hWnd, arg1) -> {
						byte[] windowText = new byte[512];
						User32_2.INSTANCE.GetWindowTextA(hWnd, windowText, 512);
						String title = Native.toString(windowText, "GBK");
						if (title.equals("天启部落" + tabJFrame.getShouId())){
							if (!User32.INSTANCE.IsWindowVisible(hWnd)){
								showHWND = hWnd;
								User32.INSTANCE.ShowWindow(hWnd, 9);
							}
							WinDef.RECT qqwin_rect = new WinDef.RECT();
							User32.INSTANCE.GetWindowRect(hWnd, qqwin_rect);
							int width = Math.max(qqwin_rect.right - qqwin_rect.left, 800);
							int height = Math.max(qqwin_rect.bottom - qqwin_rect.top , 600);
							tabJFrame.setSize(width, Math.min(height + 65, height+40));
//                            User32.INSTANCE.SetCursorPos(500l,100l);
						}else {
							if (User32.INSTANCE.IsWindowVisible(hWnd))User32.INSTANCE.ShowWindow(hWnd, 0);
						}
						return true;
					}, null);
					Thread.sleep(100);
				} catch (InterruptedException | NullPointerException e) {
					e.printStackTrace();
				}
			}
		}).start();
	}

	public interface User32_2 extends StdCallLibrary {
		Main.User32_2 INSTANCE = (Main.User32_2) Native.loadLibrary("user32", Main.User32_2.class);
		boolean EnumWindows(WinUser.WNDENUMPROC lpEnumFunc, Pointer arg);
		int GetWindowTextA(WinDef.HWND hWnd, byte[] lpString, int nMaxCount);
	}
}