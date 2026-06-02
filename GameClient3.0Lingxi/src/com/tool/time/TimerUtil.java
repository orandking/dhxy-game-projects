package com.tool.time;

import org.apache.commons.lang.StringUtils;
import org.come.Frame.TesttaskJframe;
import org.come.Frame.ZhuFrame;
import org.come.until.Util;

import java.util.Calendar;
import java.util.Locale;

/**
 * 定时器
 * 
 * @author Administrator
 */
public class TimerUtil implements Runnable{
	// 判断时间是否到了 true 为时间到了
	public static boolean Timeto(long timing) {
		if (Util.getTime() >= timing) {
			return true;
		}
		return false;
	}
	// 重置定时器时间
	public static long TimeReset(long time) {
		return Util.getTime() + time;
	}
	/**判断剩余多少分钟*/
	public static int fenzhong(long time) {
		return (int) ((time - Util.getTime()) / 60000);
	}
	
	/**判断剩余多少天*/
	public static int residueDay(long time){
		return (int)((time-Util.getTime())/60000/60/24);
	}

	//任务指引
	public static int day = 0;// 天
	public static int second = 0;// 秒
	public static int minute = 0;// 分钟
	public static int hour = 0;// 小时
	public static Calendar rightNow = Calendar.getInstance(Locale.CHINA);

	//未领取任务指引
	public void shua(){
		rightNow = Calendar.getInstance(Locale.CHINA);
		day = rightNow.get(Calendar.DAY_OF_WEEK);// 获取时间
		hour = rightNow.get(Calendar.HOUR_OF_DAY);// 小时
		minute = rightNow.get(Calendar.MINUTE);// 分钟
		second = rightNow.get(Calendar.SECOND);// 秒
	}
	//任务指引
	public static boolean isTime(String openTime){
		if (StringUtils.isEmpty(openTime)) {
			return false;
		}
		String[] split = openTime.split("-");
		if(split.length!=3){
			return false;
		}
		if (Integer.parseInt(split[0])== day-1&&hour>=Integer.parseInt(split[1])&&hour<Integer.parseInt(split[2])) {
//		if (Integer.parseInt(split[0])== day) {
			return false;
		}
		return true;
	}

	//未领取任务指引
	@Override
	public void run() {
		while (true){
			try {
				shua();
//				TesttaskJframe.getTesttaskJframe().getJtask().showTaskMethod(TesttaskJframe.getTesttaskJframe().getJtask().isVisible()?true:false);
				Thread.sleep(1000*60);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}
