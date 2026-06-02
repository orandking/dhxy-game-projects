package org.come.control;

import com.gl.util.Xy2Util;
import org.come.Frame.MountJframe;
import org.come.Jpanel.ZhuJpanel;
import org.come.Jpanel.mountJPanel;
import org.come.action.FromServerAction;
import org.come.bean.MountResult;
import org.come.entity.Mount;
import org.come.socket.GameClient;
import org.come.until.ExpIncreaseUntil;
import org.come.until.FormsManagement;
import org.come.until.GsonUtil;
import org.come.until.UserMessUntil;

import com.tool.image.ImageMixDeal;

public class MountFunctionControl implements FromServerAction {

	@Override
	public void controlMessFromServer(String mes, String type) {
		MountResult mountResult = GsonUtil.getGsonUtil().getgson().fromJson(mes, MountResult.class);
		mountJPanel mountJPanel=MountJframe.getMountjframe().getMountjpanel();
		mountJPanel.getModelmount().removeAllElements();
		// 先判断这个角色是否有坐骑列表
		if (mountResult.getMounts().size() != 0) {
			int index=-1;
			// 先将坐骑列表清空
			ZhuJpanel.getListMount().clear();
			// 坐骑的列表
			for (int i = 0; i < mountResult.getMounts().size(); i++) {
				Mount mount=mountResult.getMounts().get(i);
				// 更新自己的坐骑列表
				ZhuJpanel.getListMount().add(mount);
				if (mount.getMountid() == ImageMixDeal.userimg.getRoleShow().getMount_id()) {
					index=i;
					//坐骑新旧素材处理 313611232
					if( GameClient.roleType==1){
						if(Xy2Util.MODEL.containsKey(mount.getMountname())){
							mountJPanel.getModelmount().addElement("( * ) "+Xy2Util.MODEL.get(mount.getMountname()));
						}else{
							mountJPanel.getModelmount().addElement("( * ) "+mount.getMountname());
						}
					}else{
						mountJPanel.getModelmount().addElement("( * ) "+mount.getMountname());
					}
				}else {
					//坐骑新旧素材处理 313611232
					if( GameClient.roleType==1){
						if(Xy2Util.MODEL.containsKey(mount.getMountname())){
							mountJPanel.getModelmount().addElement(Xy2Util.MODEL.get(mount.getMountname()));
						}else{
							mountJPanel.getModelmount().addElement(mount.getMountname());
						}
					}else{
						mountJPanel.getModelmount().addElement(mount.getMountname());
					}
				}
			}
			if (index!=-1) {
				mountJPanel.getListmount().setSelectedIndex(index);
				ExpIncreaseUntil.showMountValue(mountResult.getMounts().get(index));
				mountJPanel.getBtnRiding().setText("休息");
			}else {// 将坐骑信息展示出来
				mountJPanel.getListmount().setSelectedIndex(0);
				ExpIncreaseUntil.showMountValue(mountResult.getMounts().get(0));
				mountJPanel.getBtnRiding().setText("骑乘");
			}
		} else {
			// 等级
			mountJPanel.getLabmountlevel().setText("");
			// 体力
			mountJPanel.getLabmounttili().setText("");
			// 灵性
			mountJPanel.getLabmountintelligence().setText("");
			// 力量
			mountJPanel.getLabmountpower().setText("");
			// 根骨
			mountJPanel.getLabmountRootbone().setText("");
			// 经验
			mountJPanel.getLabmountexp().setText("");
		}
		mountJPanel.initPet(UserMessUntil.getPetListTable());
	}
}
