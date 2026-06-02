package org.come.control;

import com.main.Tool;
import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import org.come.Frame.ExitGameTipJframe;
import org.come.action.FromServerAction;
import org.come.action.MapAction;
import org.come.socket.DownLoadTxt;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;

import com.main.Main;
import org.come.until.ScrenceUntil;
import org.jsoup.Connection;
import org.jsoup.Jsoup;

import java.awt.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

/**
 * 
 * @author 黄建彬
 * @date 确定版本号
 */
public class VersionControl implements FromServerAction {
	@Override
	public void controlMessFromServer(String mes, String type) {

		try {
			//网盘热更新
			String results = Tool.getWebCon("http://"+DownLoadTxt.ip+":"+DownLoadTxt.port+"/update/version.txt");
			if (!GameClient.VERSION.equals(results)) {
				/** zrikka 2020 0414 */
				try {
					MapAction.flagAction.put(SendMessageUntil.accServerKey, false);
					MapAction.nettyAction.get(SendMessageUntil.accServerKey).channel().close();
					MapAction.nettyAction.put(SendMessageUntil.accServerKey, null);
				} catch (Exception e) {
					e.printStackTrace();
				} finally {
					// 版本号不一致//关闭所有面板
					if (Main.frame == null || Main.frame.getLoginJpanel() == null || Main.frame.getLoginJpanel().getLoginView() == null) {
							Thread.sleep(1000);
					}
					//网盘热更新
					try {
						ExitGameTipJframe exitGameTipJframe3 = new ExitGameTipJframe();
						exitGameTipJframe3.getExitGameTipJpanel().getLabtip().setText("检测自动更新,请稍等...");
						exitGameTipJframe3.setLocation(Main.frame.getX()+100, Main.frame.getY()+100);
						for(int i=0;i<exitGameTipJframe3.getExitGameTipJpanel().getBtnExit().getMouseListeners().length;i++){
							exitGameTipJframe3.getExitGameTipJpanel().getBtnExit().removeMouseListener(exitGameTipJframe3.getExitGameTipJpanel().getBtnExit().getMouseListeners()[i]);
						}
						Desktop.getDesktop().open(new File("resource/../热更新(密).exe"));
					}catch (Exception e){
						System.out.println(e);
					}
					Thread.sleep(3000);
					System.exit(0);
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.exit(0);
		}
	}

}
