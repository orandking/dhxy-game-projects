package org.come.until;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JScrollPane;

import org.come.Frame.FriendChatMessageJframe;
import org.come.Frame.TestfriendlistJframe;
import org.come.bean.ChatBean;
import org.come.entity.Friendtable;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;

import com.tool.image.ImageMixDeal;
import com.tool.tcp.GetTcpPath;
import com.tool.tcp.Sprite;
import com.tool.tcp.SpriteFactory;
import com.tool.tcpimg.RichLabel;

/**
 * @author 黄建彬
 * @date : 2017年12月16日 下午3:12:20
 * 
 *       用来保存基本的工具信息标记和数据的基本类型保存
 */

public class MessagrFlagUntil {
//	/* 通信协议头 */
//	public static String GAME_LOGIN = "login";
	// 用来记录未阅读的聊天框
	public static List<String> NotReads = new ArrayList<>();
	public static Map<String, RichLabel> chatMap = new HashMap<String, RichLabel>();
	// 鼠标类型的图标标志（点击加好友时候，点击组队的时候鼠标图标进行改变）
	public static String ImgFlagImg = "鼠标";
	/** 鼠标 */
	public static String MOUSE1 = "鼠标";
	/** 组队 */
	public static String MOUSE2 = "组队";
	/** 给予 */
	public static String MOUSE3 = "给予";
	/** 好友 */
	public static String MOUSE4 = "好友";
	/** 交易 */
	public static String MOUSE5 = "交易";
	/** 切磋 */
	public static String MOUSE6 = "切磋";
	/** 捕捉 */
	public static String MOUSE7 = "捕捉";
	/** 施法状态 */
	public static String MOUSE8 = "施法状态";
	/** 药品使用 */
	public static String MOUSE9 = "药品使用";
	/** 加锁 */
	public static String MOUSE10 = "加锁";
	/** 解锁 */
	public static String MOUSE11 = "解锁";
	/**手指*/
	public static String MOUSE12 = "手指";

	public static String MOUSE13 = "NCP";
	private static Sprite mouse;
	public static void setMouse(String mouseImg) {
		ImgFlagImg = mouseImg;
		mouse = null;
	}

	public static Sprite getMouse() {
		if (mouse == null) {
			mouse = SpriteFactory.Prepare(GetTcpPath.getMouseTcp(MessagrFlagUntil.ImgFlagImg));
		}
		return mouse;
	}
	/**
	 * 获取RichLabel
	 */
	public static RichLabel getRichLabel(String rolename) {
		RichLabel richLabel = chatMap.get(rolename);
		if (richLabel == null) {
			richLabel = new RichLabel();
			richLabel.setSize(280, 16);
			chatMap.put(rolename, richLabel);
		}
		return richLabel;
	}

	/**
	 * 接收聊天信息
	 * 
	 * @return 第二个是接受者名称
	 */
	public static void ReceiveMessage(ChatBean bean, String rolename) {
		// 如果面板打开 直接显示
		StringBuffer buffer = new StringBuffer();
		buffer.append("#r#R ");
		buffer.append(bean.getRolename());
		buffer.append(" ");
		buffer.append(timeStamp2Date(bean.getTime(), "yyyy-MM-dd HH:mm:ss"));
		buffer.append("#r#W");
		buffer.append(bean.getMessage());
		RichLabel richLabel = getRichLabel(rolename);
		richLabel.addText(buffer.toString());
		richLabel.setPreferredSize(richLabel.computeSize(richLabel.getWidth()));
		if (FormsManagement.getframe(56).isVisible()) {
			JScrollPane js = FriendChatMessageJframe.getFriendChatMessageJframe().getJpanel().getJs();
			js.getViewport().setViewSize(richLabel.getPreferredSize());
			js.getVerticalScrollBar().setValue(js.getVerticalScrollBar().getMaximum());// 设置垂直滚动条位置
		} else {
			if (!NotReads.contains(bean.getRolename()))
				NotReads.add(bean.getRolename());
		}
	}

	/**
	 * 时间戳转换成日期格式字符串
	 * 
	 * @param seconds
	 *            精确到秒的字符串
	 * @param formatStr
	 * @return
	 */
	public static String timeStamp2Date(long seconds, String format) {
		if (format == null || format.isEmpty())
			format = "yyyy-MM-dd HH:mm:ss";
		SimpleDateFormat sdf = new SimpleDateFormat(format);
		return sdf.format(new Date(seconds));
	}

	/**
	 * 打开聊天面板
	 */
	public static void ShowMessage(String rolename) {
		for (int i = 0; i < UserMessUntil.getFriendtables().size(); i++) {
			Friendtable friend = UserMessUntil.getFriendtables().get(i);
			if (!friend.getRolename().equals(rolename))
				continue;
			FriendChatMessageJframe.getFriendChatMessageJframe().getJpanel().showFriend(friend, getRichLabel(friend.getRolename()));
			FormsManagement.showForm(56);
			return;
		}
		Friendtable friend = new Friendtable();
		friend.setRolename(rolename);
		friend.setRace_name("非好友");
		friend.setGrade(new BigDecimal(0));
		friend.setRole_id(new BigDecimal(0));
		FriendChatMessageJframe.getFriendChatMessageJframe().getJpanel().showFriend(friend, getRichLabel(rolename));
		FormsManagement.showForm(56);
	}
	/**打开好友面板 如果有未接收信息先聊天面板*/
	public static void ReceiveFriend() {
		if (NotReads.size() != 0) {
			ShowMessage(NotReads.get(NotReads.size() - 1));
			NotReads.remove(NotReads.size() - 1);
			return;
		} else {
			if (!FormsManagement.getframe(4).isVisible()) {
				String mes = Agreement.getAgreement().friendAgreement(ImageMixDeal.userimg.getRoleShow().getRole_id().toString());
				SendMessageUntil.toServer(mes);
				JTreeData.ShowFriendMsg(TestfriendlistJframe.getTestfriendlistJframe().getJflist().getTop(), TestfriendlistJframe.getTestfriendlistJframe().getJflist().getjTree());
				FormsManagement.showForm(4);
			} else {
				FormsManagement.HideForm(4);
			}
		}
	}
}
