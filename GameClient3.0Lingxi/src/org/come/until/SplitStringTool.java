package org.come.until;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SplitStringTool {

	/*
	 * 根据地图npcID拆分获得全部npcID
	 * - 字符串出现的位置  截取 到这个位置的字符串  
	 * &
	 * -1
	 */
	public static List<String> splitString( String allNpcID){
		// 所有npcID的集合
		List<String> numbers = new ArrayList<String>();
		if (allNpcID != null&&!allNpcID.equals("")) {
			// 将每个ID分开
			String[] v = allNpcID.split("\\|");
			for (int i = 0; i < v.length; i++) {
				if (v[i].indexOf("-")!=-1) {
					String[] count = v[i].split("-");
					Integer start = Integer.parseInt(count[0]);
					Integer end = Integer.parseInt(count[1]);
					for (int j = start; j <= end; j++) {
						numbers.add(String.valueOf(j));
					}
				}else if (v[i].indexOf("&")!=-1) {
					String[] count = v[i].split("&");
					int sum=Integer.parseInt(count[1]);
					for (int j = 0; j < sum; j++) {
						numbers.add(count[0]);
					}
				}else {
					numbers.add(v[i]);
				}
			}
			if (allNpcID.indexOf("&") != -1) {
				// 打乱顺序
				Collections.shuffle(numbers);
			}
			return numbers;
		}
		return numbers;
	}
	
}
