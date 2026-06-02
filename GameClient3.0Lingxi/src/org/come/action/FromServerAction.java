package org.come.action;

public interface FromServerAction {
	
	/**
	 * 
	 * @param 接受服务器返回的信息进行处理
	 */
	public void  controlMessFromServer(String mes,String type);

}
