package come.tool.JDialog;

import com.tool.image.ManimgAttribute;
import org.come.Frame.MountJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.ZhuJpanel;
import org.come.control.EnterGameControl;
import org.come.entity.Mount;
import org.come.entity.RoleSummoning;
import org.come.feixingqi.Feixing;
import org.come.feixingqi.FeixingJPanel;
import org.come.feixingqi.FeixingJframe;
import org.come.mouslisten.ChangeMouseSymbolMouslisten;
import org.come.socket.Agreement;
import org.come.socket.GameClient;
import org.come.socket.SendMessageUntil;
import org.come.until.ExpIncreaseUntil;
import org.come.until.FormsManagement;

import com.tool.image.ImageMixDeal;
import com.tool.role.RoleData;

/**召唤兽放生*/
public class ReleaseJDialog implements TiShiChuLi{

	@Override
	public void tipBox(boolean tishi, Object object) {
		// TODO Auto-generated method stub
		if (tishi) {
			if (object instanceof RoleSummoning) {
				RoleSummoning pet = (RoleSummoning) object;
		        // 判断召唤兽是否有放生
		        if (pet.getPetlock() == 1) {
		            ZhuFrame.getZhuJpanel().addPrompt("该召唤兽已加锁，不能放生。。");
		            return;
		        }
		        if (pet.getGoods() != null) {
		            ZhuFrame.getZhuJpanel().addPrompt("该召唤兽携带着装备");
		            return;
		        }
		        if (ZhuJpanel.getPetMount(pet.getSid()) != null) {
		            ZhuFrame.getZhuJpanel().addPrompt2("这只召唤兽被管制中，不可放生！！！");
		            return;
		        }
		        if (RoleData.getRoleData().getLoginResult().getSummoning_id() != null) {
		            if (RoleData.getRoleData().getLoginResult().getSummoning_id().compareTo(pet.getSid()) == 0) {
		                ZhuFrame.getZhuJpanel().addPrompt2("这只召唤兽已在参战中！！！");
		                return;
		            }
		        }
		        ChangeMouseSymbolMouslisten.releasePet(pet,false);//葫芦娃
			}else if (object instanceof Mount) {
				Mount mount = (Mount) object;
		        // 发送放生坐骑的指示给后台
		        String sendmes = Agreement.getAgreement().mountreleaseAgreement(mount.getMid() + "");
		        SendMessageUntil.toServer(sendmes);
		        // 删除这个坐骑
		        int index=-1;
		        for (int i = 0; i < ZhuJpanel.getListMount().size(); i++) {
					if (mount==ZhuJpanel.getListMount().get(i)) {
					    index=i;
						ZhuJpanel.getListMount().remove(i);
						break;
					}
				}
		        MountJframe.getMountjframe().getMountjpanel().getModelmount().remove(index);
		        // 判断是否还有坐骑
		        if (ZhuJpanel.getListMount().size() <= 0) {// 没有
		            // 等级
		            MountJframe.getMountjframe().getMountjpanel().getLabmountlevel().setText("");
		            // 体力
		            MountJframe.getMountjframe().getMountjpanel().getLabmounttili().setText("");
		            // 灵性
		            MountJframe.getMountjframe().getMountjpanel().getLabmountintelligence().setText("");
		            // 力量
		            MountJframe.getMountjframe().getMountjpanel().getLabmountpower().setText("");
		            // 根骨
		            MountJframe.getMountjframe().getMountjpanel().getLabmountRootbone().setText("");
		            // 经验
		            MountJframe.getMountjframe().getMountjpanel().getLabmountexp().setText("");
		            MountJframe.getMountjframe().getMountjpanel().getListmount().setSelectedIndex(-1);
		        } else {
		            // 判断是否有骑乘
		            if (ImageMixDeal.userimg.getRoleShow().getMount_id() != 0) {
		                int exi = 0;
		                for (int i = 0; i < ZhuJpanel.getListMount().size(); i++) {
		                    if (ZhuJpanel.getListMount().get(i).getMountid() == ImageMixDeal.userimg.getRoleShow().getMount_id()) {
		                        exi = i;
		                    }
		                }
		                // 展示骑乘的坐骑信息
		                ExpIncreaseUntil.showMountValue(ZhuJpanel.getListMount().get(exi));
		                MountJframe.getMountjframe().getMountjpanel().getListmount().setSelectedIndex(exi);
		            } else {
		                // 展示第一只坐骑的信息
		                ExpIncreaseUntil.showMountValue(ZhuJpanel.getListMount().get(0));
		                MountJframe.getMountjframe().getMountjpanel().getListmount().setSelectedIndex(0);
		            }
		        }
		        // 关闭坐骑技能面板
		        FormsManagement.HideForm(20);
			} else if (object instanceof Feixing) {
				//飞行器
				Feixing feixing = (Feixing)object;
				String sendmes = Agreement.getAgreement().feixingreleaseAgreement(feixing.getMid()+"");
				SendMessageUntil.toServer(sendmes);
				FeixingJPanel feixingJPanel = FeixingJframe.getFeixingjframe().getFeixingJPanel();
				for (int i = 0; i < ZhuJpanel.getListFeixing().size(); i++) {
					if (feixing.getFeixingid() == ZhuJpanel.getListFeixing().get(i).getFeixingid()) {
						feixing = ZhuJpanel.getListFeixing().remove(i);
						break;
					}
				}
				if (ZhuJpanel.getListFeixing().size() <= 0) {
					feixingJPanel.getLablingturong().setText("");
					feixingJPanel.getLabmounttili().setText("");
					feixingJPanel.getLabmountexp().setText("");
					feixingJPanel.getLabfeixingName().setText("");
					feixingJPanel.getLabmountpower().setText("");
					feixingJPanel.getUsetili().setText("");
					feixingJPanel.getSpeed().setText("");
					feixingJPanel.getNextspeed().setText("");
					feixingJPanel.feixingNO=-1;
					feixingJPanel.xuanzhong=-1;
					feixingJPanel.getListfeixing().setSelectedIndex(-1);
				}else if (ImageMixDeal.userimg.getRoleShow().getFeixing_id() != 0) {
					int exi = 0;
					for (int j = 0; j < ZhuJpanel.getListFeixing().size(); j++) {
						if (ZhuJpanel.getListFeixing().get(j).getFeixingid().intValue() == ImageMixDeal.userimg.getRoleShow().getFeixing_id()) {
							exi = j;
						}
					}
					Feixing feixing1 = ZhuJpanel.getListFeixing().get(exi);
//					if (feixing1.getFeixingtili().intValue() >=feixing1.getFeixinglorder()*3) {
						feixingJPanel.feixingNO=exi;
						feixingJPanel.xuanzhong=exi;
//						int mountid = feixing1.getFeixingid().intValue();
//						ImageMixDeal.userimg.getRoleShow().setFeixing_id(mountid);
//						ImageMixDeal.userimg.changeskin(null);
//						feixingJPanel.getListfeixing().setSelectedIndex(exi);
//					}else{
//						if(EnterGameControl.ranLingRunnable!=null){
//							GameClient.ff=false;
//						}
//						ImageMixDeal.userimg.getRoleShow().setFeixing_id(0);
//						ImageMixDeal.userimg.changeskin(null);
//						String mes = Agreement.getAgreement().rolechangeAgreement("F");
//						SendMessageUntil.toServer(mes);
//						ManimgAttribute.fxbj=false;
//						feixingJPanel.getBtnRiding().setText("起飞");
//					}
					ExpIncreaseUntil.showFeixingValue(feixing1);
				}else {
					ExpIncreaseUntil.showFeixingValue(ZhuJpanel.getListFeixing().get(0));
					feixingJPanel.getListfeixing().setSelectedIndex(0);
					feixingJPanel.feixingNO=0;
					feixingJPanel.xuanzhong=0;
				}
				feixingJPanel.shuaxin();
				FormsManagement.HideForm(20);
			}
		}
	}

}
