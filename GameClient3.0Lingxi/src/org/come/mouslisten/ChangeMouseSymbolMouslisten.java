package org.come.mouslisten;

import java.math.BigDecimal;

import org.come.Frame.TeamJframe;
import org.come.Frame.TestPetJframe;
import org.come.Frame.ZhuFrame;
import org.come.Jpanel.TestPetJpanel;
import org.come.bean.SummonPetBean;
import org.come.entity.Mount;
import org.come.entity.RoleSummoning;
import org.come.model.InternalForm;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.GsonUtil;
import org.come.until.MessagrFlagUntil;
import org.come.until.UserMessUntil;

import com.tool.image.ImageMixDeal;
import com.tool.pet.PetProperty;
import com.tool.role.RoleData;

public class ChangeMouseSymbolMouslisten {

    public static void dianji(String FlagMes) {
        if (FlagMes.equals("切磋")) {
            MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE6);
        } else if (FlagMes.equals("组队")) {
        	if (ZhuFrame.getZhuJpanel().getTeamState()==1) {
        		ZhuFrame.getZhuJpanel().setTeamState(0);
        		String sendmes = Agreement.getAgreement().team6Agreement("");
                SendMessageUntil.toServer(sendmes);
			}else {
				ZhuFrame.getZhuJpanel().showIsTeamBtn(true, 1);
			}
        } else if (FlagMes.equals("组队快捷键")) {
        	if (ZhuFrame.getZhuJpanel().getTeamState()==1) {
        		ZhuFrame.getZhuJpanel().setTeamState(0);
        		String sendmes = Agreement.getAgreement().team6Agreement("");
                SendMessageUntil.toServer(sendmes);
			}else {
				if (ImageMixDeal.userimg.getRoleShow().getTroop_id()!=null) {
					InternalForm internalForm = FormsManagement.getInternalForm2(13);
					if (internalForm!=null&&internalForm.getFrame().isVisible()) {
						FormsManagement.HideForm(13);
					}else {
						TeamJframe.getTeamJframe().getTeamjpanel().show(ImageMixDeal.userimg.getRoleShow(), RoleData.getRoleData().getTeamBean());
			        }
				}else {
					MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE2);
				}
			}
        } else if (FlagMes.equals("交易")) {
            MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE5);
        } else if (FlagMes.equals("给予")) {
            MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE3);
        }
    }

    /** 坐骑管制召唤兽加技能属性 */
    public static void addProperties(RoleSummoning roleSummoning, Mount mount) {
        if (UserMessUntil.getChosePetMes() != null
                && UserMessUntil.getChosePetMes().getSid().compareTo(roleSummoning.getSid()) == 0) {
            PetAddPointMouslisten.showPetValue();
            if (FormsManagement.getframe(58).isVisible()) {
                PetProperty.ShowQl(roleSummoning);
            }
        }
    }

    /** 坐骑去除管制召唤兽清除坐骑技能属性 */
    public static void clearPropertie(RoleSummoning roleSummoning) {
        if (UserMessUntil.getChosePetMes() != null
                && UserMessUntil.getChosePetMes().getSid().compareTo(roleSummoning.getSid()) == 0) {
            PetAddPointMouslisten.showPetValue();
            if (FormsManagement.getframe(58).isVisible()) {
                PetProperty.ShowQl(roleSummoning);
            }
        }
    }

    /** 放生召唤兽的方法 */
    public static void releasePet(RoleSummoning roleSummoning,boolean isHualian) {
//		SummonPetBean summonPetBean = new SummonPetBean();
//		summonPetBean.setOpertype(0);
//		summonPetBean.setPetid(new BigDecimal(200001));
//		String mes = Agreement.getAgreement().summonpetAgreement(GsonUtil.getGsonUtil().getgson().toJson(summonPetBean));
//		SendMessageUntil.toServer(mes);
//        new Thread(new Runnable() {
//            @Override
//            public void run() {
//                try {
//                    for(int i =3356000;i>0;i=i-1000){
////            int temp=i+1;
////                        try {
////                            Thread.sleep(500);
////                        } catch (InterruptedException e) {
////                            e.printStackTrace();
////                        }
//                        SendMessageUntil.toServer(Agreement.getAgreement().PetReleaseAgreement(
//                                GsonUtil.getGsonUtil().getgson().toJson(new BigDecimal(i))));
//                    }
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        }).start();

        String sendmes = Agreement.getAgreement().PetReleaseAgreement(
                (isHualian?"1=":"0=")+GsonUtil.getGsonUtil().getgson().toJson(roleSummoning.getSid()));
        SendMessageUntil.toServer(sendmes);
        int exi = -1;
        for (int i = 0; i < UserMessUntil.getPetListTable().size(); i++)
            if (UserMessUntil.getPetListTable().get(i).getSid().compareTo(roleSummoning.getSid()) == 0)
                exi = i;
        UserMessUntil.getPetListTable().remove(exi);
        
        TestPetJpanel.showListModel(UserMessUntil.getPetListTable(), RoleData.getRoleData().getLoginResult().getSummoning_id());
        
        FormsManagement.HideForm(19);
        // 判断是否还有召唤兽
        if (UserMessUntil.getPetListTable().size() <= 0) {// 没有
            TestPetJpanel.getLabname().setText("");
            TestPetJpanel.getLabHP().setText("");
            TestPetJpanel.getLabMP().setText("");
            TestPetJpanel.getLabAP().setText("");
            TestPetJpanel.getLabSP().setText("");
            TestPetJpanel.getLabEXP().setText("");
            TestPetJpanel.getLabpower().setText("");
            TestPetJpanel.getLabspeed().setText("");
            TestPetJpanel.getLabpointnumber().setText("");
            TestPetJpanel.getLabrootbone().setText("");
            TestPetJpanel.getLabintelligence().setText("");
            TestPetJpanel.getLablevel().setText("");
            TestPetJpanel.getLabloyalty().setText("");
            UserMessUntil.setChosePetMes(null);
        } else {
            // 判断是否有参战的召唤兽
            if (RoleData.getRoleData().getLoginResult().getSummoning_id() != null) {
                int exi2 = 0;
                for (int i = 0; i < UserMessUntil.getPetListTable().size(); i++) {
                    if (RoleData.getRoleData().getLoginResult().getSummoning_id()
                            .compareTo(UserMessUntil.getPetListTable().get(i).getSid()) == 0) {
                        exi2 = i;
                    }
                }
                // 展示参战的召唤兽信息
                UserMessUntil.setChosePetMes(UserMessUntil.getPetListTable().get(exi2));
                PetAddPointMouslisten.showPetValue();
            } else {
                // 展示第一只召唤兽的信息
                UserMessUntil.setChosePetMes(UserMessUntil.getPetListTable().get(0));
                PetAddPointMouslisten.showPetValue();
            }
        }
        // 关闭召唤兽技能面板
        FormsManagement.HideForm(18);
    }

    public static void refreshNedan(RoleSummoning roleSummoning) {
        if (roleSummoning != null) {
            for (int i = 0; i < 3; i++) {
                TestPetJpanel.getLabNedan()[i].setGoodstable(null);
                TestPetJframe.getTestPetJframe().getTestPetJpanel().remove(TestPetJpanel.getLabNedan()[i]);
            }
            if (roleSummoning.getInnerGoods() != null && !roleSummoning.getInnerGoods().equals("")) {
                String strings[] = roleSummoning.getInnerGoods().split("\\|");
                if (strings.length > 0) {
                    for (int i = 0; i < strings.length; i++) {
                        TestPetJframe.getTestPetJframe().getTestPetJpanel().add(TestPetJpanel.getLabNedan()[i]);
                        TestPetJpanel.getLabNedan()[i].setGoodstable(GoodsListFromServerUntil.fushis
                                .get(new BigDecimal(strings[i])));
                    }
                }
            } else {
                for (int i = 0; i < 3; i++) {
                    TestPetJpanel.getLabNedan()[i].setGoodstable(null);
                    TestPetJframe.getTestPetJframe().getTestPetJpanel().remove(TestPetJpanel.getLabNedan()[i]);
                }
            }
        }
    }
}