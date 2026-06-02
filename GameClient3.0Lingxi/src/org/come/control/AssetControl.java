package org.come.control;

import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

import javax.swing.JLabel;

import com.tool.PanelDisplay.PetPanelShow;
import org.come.Frame.*;
import org.come.Jpanel.TestPetJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.action.FromServerAction;
import org.come.bean.LoginResult;
import org.come.bean.UseCardBean;
import org.come.entity.Baby;
import org.come.entity.Goodstable;
import org.come.entity.Mount;
import org.come.entity.Pal;
import org.come.entity.PartJade;
import org.come.entity.RoleSummoning;
import org.come.feixingqi.Feixing;
import org.come.feixingqi.FeixingJPanel;
import org.come.feixingqi.FeixingJframe;
import org.come.feixingqi.FeixingSkillJframe;
import org.come.gltools.RendererTools;
import org.come.jicun.DepositListJframe;
import org.come.model.Lingbao;
import org.come.model.aCard;
import org.come.mouslisten.ChosePetSkillsMouslisten;
import org.come.mouslisten.PetAddPointMouslisten;
import org.come.until.AccessSuitMsgUntil;
import org.come.until.CutButtonImage;
import org.come.until.ExpIncreaseUntil;
import org.come.until.FormsManagement;
import org.come.until.GoodsListFromServerUntil;
import org.come.until.GsonUtil;
import org.come.until.UserData;
import org.come.until.UserMessUntil;

import com.tool.ModerateTask.Hero;
import com.tool.Stall.AssetUpdate;
import com.tool.image.ImageMixDeal;
import com.tool.pet.PetProperty;
import com.tool.role.RoleData;
import com.tool.role.RoleLingFa;
import com.tool.role.RoleProperty;
import com.tool.time.TimeLimit;

import io.netty.util.internal.StringUtil;
import org.come.xingpan.JframeXingBackMain;
import org.come.xingpan.JframeXingCardMain;
import org.come.xingpan.JpanelXingBackMain;
import org.come.xingpan.JpanelXingCardMain;
import org.come.xinyuan.SkillMainFrame5;

public class AssetControl implements FromServerAction {
    private long i = -111;

    @Override
    public void controlMessFromServer(String mes, String type) {
        // TODO Auto-generated method stub
        AssetUpdate assetUpdate = GsonUtil.getGsonUtil().getgson().fromJson(mes, AssetUpdate.class);
        if (i != -111 && assetUpdate.getI() == i) {
            return;
        }
        i = assetUpdate.getI();
        asset(assetUpdate);
        //星盘刷新 313611232
        if(FormsManagement.getInternalForm2(122)!=null){
            JpanelXingCardMain skillMainPanel = JframeXingCardMain.getJframeSummonEquipMain().getJpanelXingCardMain();
            skillMainPanel.changeBigMenuLeftView1(skillMainPanel.getBigType());
        }
        if(FormsManagement.getInternalForm2(121)!=null){
            JpanelXingBackMain skillMainPanel = JframeXingBackMain.getJframeSummonEquipMain().getJpanelXingBackMain();
            skillMainPanel.viewCultivateBtn();
        }
    }

    public static void asset(AssetUpdate assetUpdate) {
        if (assetUpdate == null) {
            return;
        }
        if (assetUpdate.getData() != null) {
            LoginResult loginResult = RoleData.getRoleData().getLoginResult();
            String[] vs = assetUpdate.getData().split("\\|");
            for (int i = 0; i < vs.length; i++) {
                if (vs[i].startsWith("PK")) {//清除pk点
                    String[] split1 = loginResult.getTaskDaily().split("\\|");
                    if(split1.length==4){
                        Integer integer = Integer.valueOf(split1[0]);
                        integer-=1;
                        if(integer.compareTo(0)==0){
                            loginResult.setTaskDaily(integer+"|0|"+split1[2]+"|"+split1[3]);
                        }else{
                            loginResult.setTaskDaily(integer+"|"+split1[1]+"|"+split1[2]+"|"+split1[3]);
                        }

                    }
                } else if (vs[i].startsWith("D")) {
                    long p = Long.parseLong(vs[i].substring(2));
                    loginResult.setGold(new BigDecimal(loginResult.getGold().longValue() + p));
                }else if (vs[i].startsWith("#DelSid")) {//召唤兽寄存
                    String sid = vs[i].substring(8);
                    for (RoleSummoning roleSummoning : UserMessUntil.getPetListTable()) {
                        if (roleSummoning.getSid().toString().equals(sid)) {
                            UserMessUntil.getPetListTable().remove(roleSummoning);
                            UserMessUntil.getDepositPetListTable().add(roleSummoning);
                            DepositListJframe.getDepositListJframe().getDepositListJpanel().init(RoleData.getRoleData().getDepositBbName());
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
                            }
                            // 关闭召唤兽技能面板
                            FormsManagement.HideForm(18);
                            break;
                        }
                    }
                    if (FormsManagement.getframe(6).isVisible()) {
                        PetPanelShow.Show1();
                    }
                    break;
                }else  if (vs[i].startsWith("#retrieve")) {//寄存 取回
                    String sid = vs[i].substring(10);
                    for (RoleSummoning roleSummoning : UserMessUntil.getDepositPetListTable()) {
                        if (roleSummoning.getSid().toString().equals(sid)) {
                            UserMessUntil.getPetListTable().add(roleSummoning);
                            UserMessUntil.getDepositPetListTable().remove(roleSummoning);
                            DepositListJframe.getDepositListJframe().getDepositListJpanel().init(RoleData.getRoleData().getDepositBbName());
                            if (DepositListJframe.getDepositListJframe().getDepositListJpanel().getListpet().getModel().getSize()>0) {
                                DepositListJframe.getDepositListJframe().getDepositListJpanel().getListpet().setSelectedIndex(0);
                            }
                            break;
                        }
                    }
                    PetPanelShow.Show1();
                    break;
                } else if (vs[i].startsWith("X")) {
                    long p = Long.parseLong(vs[i].substring(2));
                    loginResult.setCodecard(new BigDecimal(loginResult.getCodecard().longValue() + p));
                    GoodDetailedJframe.getGoodDetailedJframe().getGoodDetailedJpanel().getYonghuXianyu().setText(loginResult.getCodecard() + "");
                    TaobaoCourtMainJframe.getTaobaoCourtJframe().getTaobaoCourtMainJpanel().getJadeNum().setText(loginResult.getCodecard() + "");
                } else if (vs[i].startsWith("S")) {
                    long p = Long.parseLong(vs[i].substring(2));
                    loginResult.setSavegold(new BigDecimal(loginResult.getSavegold().longValue() + p));
                } else if (vs[i].startsWith("C")) {
                    long p = Long.parseLong(vs[i].substring(2));
                    loginResult.setMoney((int) (loginResult.getMoney() + p));
                    GoodDetailedJframe.getGoodDetailedJframe().getGoodDetailedJpanel().getYonghuXianyu().setText(loginResult.getMoney() + "");
                   //消耗积分同步其他新增的积分显示位置  313611232
                  JLabel jifen= TaobaoCourtMainJframe.getTaobaoCourtJframe().getTaobaoCourtMainJpanel().getjifen();
                  if(jifen!=null){
                      jifen.setText(RoleData.getRoleData().getLoginResult().getMoney() + "");
                  }
                } else if (vs[i].startsWith("R")) {
                    ExpIncreaseUntil.RoleExp(loginResult, vs[i]);
                } else if (vs[i].startsWith("P")) {
                    ExpIncreaseUntil.PetExp(vs[i]);
                } else if (vs[i].startsWith("M")) {
                    ExpIncreaseUntil.MountExp(vs[i]);
                } else if (vs[i].startsWith("L")) {
                    ExpIncreaseUntil.LingExp(vs[i]);
                } else if (vs[i].startsWith("G")) {
                    String[] vss = vs[i].split("=");
                    if (vss.length == 2) {
                        BigDecimal id = new BigDecimal(vss[0].substring(1));
                        int sum = Integer.parseInt(vss[1]);
                        GoodsListFromServerUntil.addGood(id, sum);
                    } else if (vss.length == 4) {
                        ExpIncreaseUntil.NeiDanExp(vss);
                    }
                } else if (vs[i].startsWith("T")) {
                    MsgJframe.getJframe().getJapnel().texiao(vs[i].substring(1));
                }else if (vs[i].startsWith("TTJF")) {//天梯积分
                    long p = Long.parseLong(vs[i].substring(5));
                    loginResult.setTtRecord(new BigDecimal(loginResult.getTtRecord().longValue() + p));
                } else if (vs[i].startsWith("B")) {
                	long p = Long.parseLong(vs[i].substring(2));
                    loginResult.setContribution(new BigDecimal(loginResult.getContribution().longValue() + p));
                } else if (vs[i].startsWith("K")) {
                	long p = Long.parseLong(vs[i].substring(2));
                	loginResult.setPkrecord(new BigDecimal(loginResult.getPkrecord().longValue() + p));
                } else if (vs[i].startsWith("E")) {
                	String[] vss = vs[i].split("=");
                	vss[0]=vss[0].substring(1);
                	loginResult.setFGExtraPoint(vss[0],Integer.parseInt(vss[1]));
                	//判断刷新界面
                	if (FormsManagement.getInternalForm3(54)!=null) {
                		FactionAngelJframe.getFactionAngelJframe().getFactionAngelJpanel().showMenuMessage();	
					}
                	if (FormsManagement.getInternalForm3(106)!=null) {
                		FactionAngelPracticeJframe.getFactionAngelPracticeJframe().getFactionAngelPracticeJpanel().showMessage();
                	}
                } else if (vs[i].startsWith("N")) {
                    String[] vss = vs[i].split("=");
                    BigDecimal id = new BigDecimal(vss[0].substring(5));
                    if (vss[0].startsWith("NSKIN")) {
                        NPCJfram.getNpcJfram().getNpcjpanel().whetherChange(id);
                    } else if (vss[0].startsWith("NBASE")) {
                        int sum = Integer.parseInt(vss[1]);
                        NPCJfram.getNpcJfram().getNpcjpanel().selectValue(id, sum);
                    }
                } else if (vs[i].startsWith("偷钱")) {
                    String[] vss = vs[i].split("=");
                    long p = Long.parseLong(vss[1]);
                    NPCJfram.getNpcJfram().getNpcjpanel().taskend("和你开个小小的玩笑而已,何必动怒,这份礼物送你,你得到了" + p + "金钱");
                } else if (vs[i].startsWith("击杀")) {
                    loginResult.setKill(UserData.Splice(loginResult.getKill(), vs[i], 5));
                } else {
                    loginResult.setScore(UserData.Splice(loginResult.getScore(), vs[i], 2));
                }
            }
        }

        if (assetUpdate.getVip() != null) {
            LoginResult loginResult = RoleData.getRoleData().getLoginResult();
            //获取当前vip等级
//            BigDecimal viplevel=TaobaoCourtMainJframe.getTaobaoCourtJframe().getTaobaoCourtMainJpanel().getTaobaoCourtCardJpanel().getVipShopJpanel().getVipLevel(loginResult.getPaysum());
            //处理领取vip礼包刷新加成 313611232
//            Limit limitq= TimeLimit.getLimits().getLimit("SVIP");
            String[] vip=assetUpdate.getVip().split("#");
            if(vip.length>1 && vip[1]!=null){
//               String[] inc= vip[1].split("\\|");
//               StringBuffer sb =new StringBuffer();
//               if(inc.length>1){
//                   for(int j=1;j<inc.length;j++){
//                       sb.append(inc[j]).append("|");
//                   }
//               }
//               if(inc.length>1 && Integer.valueOf(viplevel.toString()) <= Integer.parseInt(inc[0])){
//                   UseCardBean limit=new UseCardBean("VIP"+inc[0],"SVIP","S"+(19+Integer.valueOf(inc[0])),0,sb.substring(0,sb.length()-1).toString());
//                   if(assetUpdate.getUseCard()==null){
//                       assetUpdate.setUseCard(limit);
//                   }
//               }
            }

            loginResult.setVipget(vip[0]);
        }
        if (assetUpdate.getSceneMsg() != null) {
            ImageMixDeal.upScene(assetUpdate.getSceneMsg());
        }
        // 物品
        List<Goodstable> goods = assetUpdate.getGoods();
        if (goods != null) {
            for (int i = 0; i < goods.size(); i++) {
                GoodsListFromServerUntil.addGood(goods.get(i));
            }
            //快捷键
            ZhuFrame.getZhuJpanel().hotKeyImg();
        }
        // 添加的召唤兽
        List<RoleSummoning> pets = assetUpdate.getPets();
        if (pets != null && pets.size() != 0) {
            // //将召唤兽信息存储在静态中
            boolean is = false;
            s: for (int i = 0; i < pets.size(); i++) {
                RoleSummoning pet = pets.get(i);
                if (pet.getRoleid() != null && pet.getBasishp() == 0) {
                    int[] petvalue = PetProperty.getPetHMASp(pet);
                    pet.setBasishp(petvalue[0]);
                    pet.setBasismp(petvalue[1]);
                }
                for (int j = 0; j < UserMessUntil.getPetListTable().size(); j++) {
                    RoleSummoning pet2 = UserMessUntil.getPetListTable().get(j);
                    if (pet.getSid().compareTo(pet2.getSid()) == 0) {
                        if (pet.getRoleid() != null) {
                            UserMessUntil.getPetListTable().set(j, pet);
                        } else {
                        	is = true;
                            UserMessUntil.getPetListTable().remove(j);
                        }
                        if (UserMessUntil.getChosePetMes() != null
                                && UserMessUntil.getChosePetMes().getSid().compareTo(pet.getSid()) == 0) {
                            if (pet.getRoleid() != null) {
                                UserMessUntil.setChosePetMes(pet);
                                PetAddPointMouslisten.showPetValue();
                                if (FormsManagement.getframe(18).isVisible()) {// 刷新召唤兽技能面板
                                    ChosePetSkillsMouslisten.refreshPetSkills();
                                }
                                if (FormsManagement.getframe(607).isVisible()) {// 刷新心猿面板
                                    SkillMainFrame5.getSkillMainFrame().getSkillMainPanel().copyOfSkillTYCPanel.changeBtnPanel();
                                    if (FormsManagement.getframe(58).isVisible()) {
                                        PetProperty.ShowQl(UserMessUntil.getChosePetMes());
                                    }
                                }
                            } else {
                                UserMessUntil.setChosePetMes(null);
                            }
                        }
                        continue s;
                    }
                }
                is = true;
                UserMessUntil.getPetListTable().add(pets.get(i));
            }
            if (is) {// 将召唤兽信息放入到列表中
            	TestPetJpanel.showListModel(UserMessUntil.getPetListTable(), RoleData.getRoleData().getLoginResult().getSummoning_id());
            }
        }
        // 添加的灵宝
        List<Lingbao> lingbaos = assetUpdate.getLingbaos();
        if (lingbaos != null) {
            for (int i = 0; i < lingbaos.size(); i++) {
                RoleLingFa.getRoleLingFa().addlingfa(lingbaos.get(i));
            }
        }
        /** 坐骑 */
        List<Mount> mounts = assetUpdate.getMounts();
        if (mounts != null) {
            s: for (int i = 0; i < mounts.size(); i++) {
                Mount mount = mounts.get(i);
                for (int j = 0; j < ZhuJpanel.getListMount().size(); j++) {
                    Mount mount2 = ZhuJpanel.getListMount().get(j);
                    if (mount.getMid().compareTo(mount2.getMid()) == 0) {
                        ZhuJpanel.getListMount().set(j, mount);
                        ExpIncreaseUntil.showMountValue(mount);// 刷新坐骑面板
                        continue s;
                    }
                }
                ZhuJpanel.getListMount().add(mount);
            }
        }
//        /** 飞行器 */
        List<Feixing> feixings = assetUpdate.getFeixings();
        if (feixings != null) {
            FeixingJPanel feixingJPanel = FeixingJframe.getFeixingjframe().getFeixingJPanel();
            s: for (int i = 0; i < feixings.size(); i++) {
                Feixing feixing = feixings.get(i);
                boolean isAdd=true;
                for (int j = 0; j < ZhuJpanel.getListFeixing().size(); j++) {
                    Feixing feixing2 = ZhuJpanel.getListFeixing().get(j);
                    if (feixing.getMid().compareTo(feixing2.getMid()) == 0) {
                        ZhuJpanel.getListFeixing().set(j, feixing);
                        ExpIncreaseUntil.showFeixingValue(feixing);// 刷新飞行器面板
                        //判断当前装备的飞行器是否是操作的飞行器,如果是就刷新显示
                        if(feixingJPanel.feixingNO!=-1&&FeixingJframe.getFeixingjframe().getFeixingJPanel().getBtnRiding().getText().equals("降落")) {
                            Feixing feixing1 = ZhuJpanel.getListFeixing().get(feixingJPanel.feixingNO);
                            if(feixing1.getMid().compareTo(feixing.getMid())==0) {
                                int mountid = feixing.getFeixingid().intValue();
                                ImageMixDeal.userimg.getRoleShow().setFeixing_id(mountid);
                                ImageMixDeal.userimg.getRoleShow().setFeixinglorder(feixing.getFeixinglorder());
                                ImageMixDeal.userimg.changeskin(null);
                            }
                        }
                        FeixingSkillJframe.getFeixingSkillJframe().getFeixingSkillJpanel().showPanel(FeixingJframe.getFeixingjframe().getFeixingJPanel());
                        isAdd=false;
                        continue s;
                    }
                }
                if(isAdd){
                    ZhuJpanel.getListFeixing().add(feixing);
                }
                if(ZhuJpanel.getListFeixing().size()<=0){
                    ZhuJpanel.getListFeixing().add(feixing);
                    feixingJPanel.feixingNO=0;
                    feixingJPanel.xuanzhong=0;
                    ExpIncreaseUntil.showFeixingValue(feixing);
                }
            }
            if(feixingJPanel!=null){
                feixingJPanel.shuaxin();
            }
        }


        /** 孩子 */
        List<Baby> babys = assetUpdate.getBabys();
        if (babys != null) {
            boolean is = false;
            BigDecimal big = RoleData.getRoleData().getLoginResult().getBabyId();
            if (big == null)
                big = new BigDecimal(-1);
            s: for (int i = 0; i < babys.size(); i++) {
                Baby baby = babys.get(i);
                for (int j = 0; j < UserMessUntil.getMyListBaby().size(); j++) {
                    Baby baby2 = UserMessUntil.getMyListBaby().get(j);
                    if (baby.getBabyid().compareTo(baby2.getBabyid()) == 0) {
                        UserMessUntil.getMyListBaby().set(j, baby);
                        if (big.compareTo(baby.getBabyid()) == 0) {
                            RoleProperty.ResetBaby(baby);
                        }
                        if (FormsManagement.getframe(1).isVisible()) {
                            TestChildJframe.getTestChildJframe().getTestChildJpanel().ShowBaby(baby);
                        }
                        continue s;
                    }
                }
                is = true;
                UserMessUntil.getMyListBaby().add(baby);
            }
            if (is) {
                BabyControl.babyinit(UserMessUntil.getMyListBaby());
            }
        }
        // 修改的玉符
        List<PartJade> jades = assetUpdate.getJades();
        if (jades != null) {
            for (int i = 0; i < jades.size(); i++) {
                PartJade jade = jades.get(i);
                RoleData.getRoleData().getPackRecord().setPartJade(jade);
                AccessSuitMsgUntil.refreshJadeShow(jade);
            }
        }
        // 修改伙伴
        List<Pal> pals = assetUpdate.getPals();
        if (pals != null) {
            for (int i = 0; i < pals.size(); i++) {
                RoleData.getRoleData().addPal(pals.get(i));
            }
            if (FormsManagement.getInternalForm2(105) != null) {
                if (FormsManagement.getframe(105).isVisible()) {
                    PartnerJframe.getPartnerJframe().getPartnerMainJpanel().refreshPals(pals);
                }
            }
        }
        if (assetUpdate.getUseCard() != null) {
            UseCardBean cardBean = assetUpdate.getUseCard();
            TimeLimit.getLimits().addLimit(cardBean.getName(), cardBean.getType(), cardBean.getSkin(),
                    cardBean.getValue(), cardBean.getTime());
            // 刷新面板
            if (cardBean.getlCard() != null) {
                RoleData.getRoleData().getPackRecord().setlCard(cardBean.getlCard());
                String[] split = cardBean.getlCard().split("\\|");
                JLabel[] commonLab = SeventyTwoChangesJframe.getSeventyTwoChangesJframe().getSeventyTwoChangesJpanel()
                        .getCommonLab();
                for (int i = 0; i < commonLab.length; i++) {
                    if ((i + 1) <= split.length) {
                        aCard card = UserMessUntil.getACard(Integer.decode(split[i]));
                        if (card == null) {
                            commonLab[i].setIcon(null);
                            commonLab[i].setName(null);
                            continue;
                        }
                        commonLab[i].setIcon(CutButtonImage.getImage("img/head/" + card.getSkin() + ".png", 50, 50));
                        commonLab[i].setName(split[i]);
                    } else {
                        commonLab[i].setIcon(null);
                        commonLab[i].setName(null);
                    }
                }
            }
        }
        /**修改帮派抗性*/
        if (assetUpdate.getResistance()!=null) {
        	RoleData.getRoleData().getLoginResult().setResistance(!assetUpdate.getResistance().equals("")?assetUpdate.getResistance():null);
        	//刷新帮派抗性，同装备属性 注释 ,不然导致大小乘属性翻倍
            RoleProperty.getRoleProperty().equipWearOff();
            RoleProperty.ResetEw();
        	FactionAngelJframe.getFactionAngelJframe().getFactionAngelJpanel().showMenuMessage();
        }
        if (assetUpdate.getTask()!=null) {
        	Hero.getHero().addTask(assetUpdate.getTask());	
		}
        // 判断提示
        if (assetUpdate.getType() >= 21 && assetUpdate.getType() < 30) {
            String msg = assetUpdate.getMsg();
            if (msg != null) {
                String[] vs = msg.split("\\|");
                for (int i = 0; i < vs.length; i++) {
                	if(StringUtil.isNullOrEmpty(vs[i])) {
                		continue;
                	}
                    ZhuFrame.getZhuJpanel().addPrompt2(vs[i]);
                }
            }
            if (assetUpdate.getType() == 26) {
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getVipShopJpanel().refreshPanel();//累充面板
            } else if (assetUpdate.getType() == 27) {
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getEverydayRechargeJpanel().refreshPanel();
            } else if (assetUpdate.getType() == 28) {
                QieHuanJframe.getQieHuanJfroam().getQieHuanJpanel().getContinuousRechargeJpanel().refreshPanel();
            }
        } else if (assetUpdate.getType() == 30) {
            String msg = assetUpdate.getMsg();
            if (msg != null) {
                String[] vs = msg.split("\\|");
                for (int i = 0; i < vs.length; i++) {
                    ZhuFrame.getZhuJpanel().addPrompt2("你获得了" + vs[i]);
                }
            }
            ImpactGradeJframe.getImpactGradeJframe().getImpactGradeJpanel().refreshPanel();
        } else {
            String msg = assetUpdate.msg();
            if (msg != null) {
                ZhuFrame.getZhuJpanel().addPrompt2(msg);
            }
        }
    }
}
