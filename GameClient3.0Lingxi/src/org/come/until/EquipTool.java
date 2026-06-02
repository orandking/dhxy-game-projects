package org.come.until;

import java.util.List;

/**
 * 判断是否为装备叠加
 * @author 叶豪芳
 * @date 2017年12月24日 下午12:31:36
 * 
 */ 
public class EquipTool {
	static List<String> strings = SplitStringTool.splitString("0-1|8|49-52|88|99|100|111|112|118|119|120|123-127|189|190|191|212|492-505|507|513-515|521-524|701|713|714|715|716|721|727|730|901-910|925|926|1101|1102|1103|2040-2043|2051-2053|2070-2079|2080|2113-2116|7005|7010|801-802|1002|1003|1005|1006|1007|1008|2323|2324|728|556|557|888|889|890|891|744|8889-8893|60003|7500-7502|7511|938|9002|8002|2525|8003|8004|82340");
	//批量使用物品 是否能批量使用的类型
	static List<String> ispiliang = SplitStringTool.splitString("0-1|8|49-52|88|99|100|111|112|118|119|120|123-127|189|190|191|212|492-505|507|513-515|521-524|701|713|714|715|716|721|727|901-910|925|1101|1102|1103|2040-2043|2051-2053|2070-2079|2080|2113-2116|7005|7010|801-802|1002|1003|1005|1006|1007|1008|2323|2324|728|556|557|888|889|890|891|744|8889-8893|60003|7500-7502|7511|938|9002|8002|2525|8003|8004");
	public static boolean isEquip( Long goodstype ){
		// 可重叠返回false
		if(strings.contains(goodstype.toString()) ){
			return false;
		}
		return true;
	}
	// 可批量返回false
	public static boolean ispiliang( Long goodstype ){
		if(ispiliang.contains(goodstype.toString()) ){
			return false;
		}
		return true;
	}
}
