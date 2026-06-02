package org.come.until;


public class AccessTeamInfoUntil {
	//将字符串拆解成单个字符串
	public static String[] getss(String vs){
		if (vs==null||vs.equals(""))return null;
		char[] v=vs.toCharArray();
		String[] s=new String[v.length];
		for (int i = 0; i < s.length; i++) {
			s[i]=String.valueOf(v[i]);
		}
		return s;
	}
	//判断是否为坐监的
	public static boolean isJail(String msg){
		try {
			return Integer.parseInt(msg.split("\\|")[1])!=0;
		} catch (Exception e) {
			// TODO: handle exception
		}
		return false;
	}
}
