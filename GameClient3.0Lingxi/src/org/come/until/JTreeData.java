package org.come.until;

import javax.swing.JComponent;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;

import org.come.entity.Friendtable;

public class JTreeData {
	
	private String strNode;
	private String path;
	private JComponent jcp;

	public JTreeData(String str, String imagePath) {
		strNode = str;
		path = imagePath;
	}

	public JTreeData(String str) {
		strNode = str;
	}

	public String getString() {
		return strNode;
	}

	public void setString(String strNode) {
		this.strNode = strNode;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	/**
	 * @return the jcp
	 */
	public JComponent getJcp() {
		return jcp;
	}

	/**
	 * @param jcp
	 */
	public void setJcp(JComponent jcp) {
		this.jcp = jcp;
	}
	
	/**
	 * 展示你所拥有的好友信息
	 */
	public static void ShowFriendMsg(DefaultMutableTreeNode top,JTree jTree) {
		top.removeAllChildren();
		// 判断是否有好友
		if (UserMessUntil.getFriendtables() == null||UserMessUntil.getFriendtables().size() <= 0) {
			DefaultMutableTreeNode node = new DefaultMutableTreeNode("大话精灵");
			DefaultMutableTreeNode node1 = new DefaultMutableTreeNode("我的好友[0]");
			top.add(node);
			top.add(node1);
			if (jTree!=null) {
				jTree.updateUI();	
			}
			return;
		}
		int num = UserMessUntil.getFriendtables().size();
		DefaultMutableTreeNode node1 = new DefaultMutableTreeNode("大话精灵");
		DefaultMutableTreeNode node = new DefaultMutableTreeNode("我的好友[" + num + "]");
		for (int i = 0; i < num; i++) {
			Friendtable friendtable = UserMessUntil.getFriendtables().get(i);
			DefaultMutableTreeNode childNode = new DefaultMutableTreeNode(new JTreeData(friendtable.getRolename(), "img/head/s" + friendtable.getSpecies_id()+".png"));
			node.add(childNode);
		}
		top.add(node1);
		top.add(node);
		if (jTree!=null) {
			jTree.updateUI();	
		}
	}
}
