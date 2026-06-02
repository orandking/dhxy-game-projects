package org.come.until;

import java.math.BigDecimal;

public class CustomFunction {
	/**递增函数*/
	public static double XS(long v,double xs){
		if (v<=0) {return 0;}
		while (v/16>0) {
			v=v/16;
			xs*=1.86;
		}
		xs=xs*(1+0.86*(v/16.0));
		return new BigDecimal(xs).setScale(2,BigDecimal.ROUND_HALF_UP).doubleValue();
	}
//	public static void main(String[] args) {
//		long qm=20000000;
//		double xs=0;
//		double value=55;
//		while (true) {
//			xs+=0.01;
//			if (CustomFunction.XS(qm, xs)>=value) {
//				System.out.println(xs+":"+CustomFunction.XS(qm, xs));
//				break;
//			}
//		}
//		System.out.println(xs+":"+CustomFunction.XS(qm, 1.3));
//	}
}
