package com.tool.btn;

public class BtnUtil {

	/**
	 * 绑定类选择类点击效果
	 * @return 
	 */
	public static void btnBinding(MoBanBtn[] banBtns,int i){
		//先取消点击状态
		for (int j = 0; j < banBtns.length; j++) {
		banBtns[j].btnchange(0);
		}
		banBtns[i].btnchange(2);
		
	}
}
