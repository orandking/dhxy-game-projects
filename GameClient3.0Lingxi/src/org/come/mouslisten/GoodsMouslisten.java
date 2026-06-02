package org.come.mouslisten;

import com.tool.Document.RichDocument;
import com.tool.btn.MountPanelBtn;
import com.tool.btn.MyAWTEventListener;
import com.tool.image.ImageMixDeal;
import com.tool.imagemonitor.FightingMonitor;
import com.tool.pet.PetProperty;
import com.tool.role.GetExp;
import com.tool.role.RoleData;
import com.tool.role.RoleLingFa;
import come.tool.Fighting.FightingMixDeal;
import come.tool.JDialog.TiShiUtil;
import come.tool.handle.HandleState;
import io.netty.util.internal.StringUtil;
import org.come.Frame.*;
import org.come.Jpanel.PartnerMainJpanel;
import org.come.Jpanel.ZhuJpanel;
import org.come.bean.GoodsResultArrBean;
import org.come.bean.LoginResult;
import org.come.bean.RoleShow;
import org.come.bean.Skill;
import org.come.entity.*;
import org.come.feixingqi.Feixing;
import org.come.feixingqi.FeixingJframe;
import org.come.good.Box;
import org.come.good.*;
import org.come.model.Lingbao;
import org.come.socket.Agreement;
import org.come.socket.SendMessageUntil;
import org.come.until.*;
import org.lottery.frame.LotteryMainFrame;
import org.skill.frame.SkillMainFrame;
import org.skill.panel.FmPanel;

import javax.swing.*;
import javax.swing.text.BadLocationException;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * @author 黄建彬
 * @date : 2017年12月1日 下午8:38:08
 * 
 *       用来背包监听
 */
public class GoodsMouslisten implements MouseListener {
    private int goodPlace;// 物品的位置
    // 要替换物品的位置
    public static int replace = -1;
    // 正在预备替换的格子位置
    public static int replacepath = -1;

    //物品使用效果:
    public static int isAn=-1;
    public GoodsMouslisten(int goodPlace) {
        super();
        this.goodPlace = goodPlace;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        Goodstable goodstable = GoodsListFromServerUntil.Getgood(goodPlace);
        if (e.isShiftDown() && e.getButton() == MouseEvent.BUTTON1) {
            if (goodstable != null) {
                try {
                    JTextField SendMes = ZhuFrame.getZhuJpanel().getSendMes();
                    ((RichDocument) SendMes.getDocument()).insertRich(SendMes.getCaretPosition(), 2,
                            goodstable.getRgid(), "[" + goodstable.getGoodsname() + "]", "G", null);
                } catch (BadLocationException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
            }
            return;
        }
        // 右键使用物品
        if (e.getButton() == MouseEvent.BUTTON3) {
            // 判断是否是加锁或者解锁状态
            if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE10)
                    || MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE11)) {
                return;
            }
            // 判断是否处于替换
            if (replace != -1) {// 取消物品替换
                goodreplace(-1, -1);
            } else {// 判断当前物品不为空
                if (goodstable != null) {
                    //物品使用效果
                    isAn=goodPlace;
                    // 判断物品的使用类型
                    long type = goodstable.getType();
                    // 判断是在战斗中点击还是玩家平时点击 还是召唤兽平时点击
                    if (FightingMixDeal.State != HandleState.USUAL) {
                        int man = -1;
                        if (FightingMixDeal.State == HandleState.HANDLE_PLAYER) {
                            man = FightingMixDeal.myman();
                        } else if (FightingMixDeal.State == HandleState.HANDLE_PET) {
                            man = FightingMixDeal.myman() + 5;
                        }
                        int path = FightingMixDeal.CurrentData(FightingMixDeal.camp, man);
                        if (path != -1 && !FightingMixDeal.CurrentData.get(path).getFightingManData().ztcz("遗忘")) {
                            FightingMonitor.mousesname = goodstable.getRgid() + "";
                            MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE9);
                            FightingMonitor.mousestate = 2;
                            ZhuFrame.getZhuJpanel().HideBeastBtn();
                        } else {
                            ZhuFrame.getZhuJpanel().addPrompt("当前状态无法使用药品");
                        }
                        TestpackJframe.getTestpackJframe().getJpac().ClearText();
                        ZhuFrame.getZhuJpanel().cleargoodtext();
                        FormsManagement.HideForm(2);
                    } else {
                        if (Util.isM()) {
                            return;
                        }
                        // /**判断是否解锁*/
                        if(Util.isCanBuyOrno()){return;}
                        if(e.isShiftDown()&&!EquipTool.isEquip(goodstable.getType())&&!EquipTool.ispiliang(goodstable.getType())){
                            try {
                                //打开窗口,设置索引,物品坐标 批量使用物品
                                FormsManagement.showForm(912);
                                BatchUseGoodsJframe.getBatchUseGoodsJframe().getBatchUseGoodsJpanel().setIndex(goodPlace);
                                BatchUseGoodsJframe.getBatchUseGoodsJframe().getBatchUseGoodsJpanel().setUseType(ZhuJpanel.getUseGoodsType());
                            } catch (Exception e1) {
                                // TODO Auto-generated catch block
                                e1.printStackTrace();
                            }
                        }else{
                            if (ZhuJpanel.getUseGoodsType() == 0) {// 玩家平常点击
                                try {
                                    ManNoCombat(goodstable, type);
                                } catch (Exception ex) {
                                    ex.printStackTrace();
                                }
                            } else if (ZhuJpanel.getUseGoodsType() == 1) {// 召唤兽物品点击
                                petUseGoods(goodstable, type);
                            } else if (ZhuJpanel.getUseGoodsType() == 2) {// 坐骑喂养点击
                                mountUseGoods(goodstable, type);
                            }else if (ZhuJpanel.getUseGoodsType() == 3) {//飞行器使用物品
                                feixingUseGoods(goodstable, type);
                            }
                        }
                    }
                }
            }
        } else if (e.getButton() == MouseEvent.BUTTON1) {
            // 左键点击
            // 判断鼠标是否是加锁图标
            if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE10)) {
                MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
                // 判断物品是否为空
                if (goodstable != null) {
                    if (EquipTool.isEquip(goodstable.getType())) {
                        if (goodstable.getGoodlock() == 1) {
                            ZhuFrame.getZhuJpanel().addPrompt("该物品已加锁");
                        } else {
                            goodstable.setGoodlock(1);
                            gooduse(goodstable, 0);
                            ZhuFrame.getZhuJpanel().addPrompt("加锁成功");
                        }
                    } else {
                        ZhuFrame.getZhuJpanel().addPrompt("该类型物品不可加锁");
                    }
                }
            } else if (MessagrFlagUntil.ImgFlagImg.equals(MessagrFlagUntil.MOUSE11)) {
                // 判断鼠标是否是解锁图标
                if (goodstable != null) {// 判断物品是否为空//判断物品是否加锁
                    if (goodstable.getGoodlock() == 1) {// 已加锁
                        goodstable.setGoodlock(0);
                        gooduse(goodstable, 0);
                        ZhuFrame.getZhuJpanel().addPrompt("解锁成功");
                        MessagrFlagUntil.setMouse(MessagrFlagUntil.MOUSE1);
                    }
                }
            } else {// 判断是否正在替换
                if (replace != -1) {
                    goodreplace(replace, goodPlace + GoodsListFromServerUntil.Pagenumber * 24);
                } else {
                    if (goodstable != null) {// 判断物品是否为空
                        replacepath = goodPlace;
                        replace = goodPlace + GoodsListFromServerUntil.Pagenumber * 24;
                    }
                }
            }
        }

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        //物品使用效果
        isAn=-1;
    }

    /**
     * 玩家平常点击物品使用
     * 
     * @param goodstable
     * @throws Exception
     */
    public  void ManNoCombat(Goodstable goodstable, long type) throws Exception {
        // 使用的物品属于装备
    	int EquipmentType = Goodtype.EquipmentType(type);
        if (EquipmentType != -1) {
            UseEquipment(EquipmentType, goodstable);
        } else if (type == 0) {// 药品使用
            int usetime = goodstable.getUsetime();
            Medicine.RedAndBlue(goodstable, goodstable.getValue());
            if (usetime != goodstable.getUsetime()) {
                GoodsMouslisten.gooduse(goodstable, 1);
                String mes = Agreement.getAgreement().rolechangeAgreement(
                        "H" + RoleData.getRoleData().getLoginResult().getHp() + "="
                                + RoleData.getRoleData().getLoginResult().getMp());
                SendMessageUntil.toServer(mes);
                PetAddPointMouslisten.getplayerValue();// 进行面板刷新
                Music.addyinxiao("战斗、站立、行走使用药品.mp3");// 药品使用监听
            }
        } else if (type == 60001 || type == 60002) {// 新手礼包使用
            Box.Novice(goodstable);
        } else if (type == 2114) {// 星梦石使用
            Box.xms(goodstable);
        } else if (type == 2042) {// 蟠桃使用
            Consumptions.Consumption(goodstable, goodstable.getValue());
        } else if (Goodtype.Flightchess(type)) {// 飞行旗使用
            Flight.Flightchess(goodstable, type);
        } else if (type == 188) {// 符石使用
            Lingbaogood.fushi(goodstable, goodPlace);
        } else if (type == 1688 || type == 300 || type == 121 || type == 122) {// 1688改名卡使用
                                                                               // 300修正卡
                                                                               // 121解禁
                                                                               // 122解封
            ExchangeAwardJframe.getExchangeAwardJframe().getAwardJpanel()
                    .use((type == 1688 ? 0 : type == 300 ? 1 : type == 121 ? 3 : 4), goodstable.getRgid());
        } else if (type == 213) {// 特赦令使用
            Box.tesheling(goodstable);
        } else if (type >= 50 && type <= 61) {// 孩子物品
            BabyGood.BabyGoods(goodstable, type);
        } else if (type == 1003) {// 任务道具使用
            TaskGood.gainTask(goodstable);
        }
        // else if (type == 80156) {// 使用夜明珠（获得物品或触发战斗）
        // usePearl();
        // }
        else if (type == 729) {
            PetEquip.RoleCJS(goodstable);
        } else if (type == 889) { // 通灵宝券
            usePsyVou();
        } else if (type == 60003) {
            LotteryMainFrame.getLotteryMainFrame().getLotteryMainPanel()
                    .getlotteryTypeGoods(Integer.parseInt(goodstable.getValue()));
            return;
        } else if (type == 506) { // 吉祥如意蛋
            NPCJfram.getNpcJfram().getNpcjpanel().openJxryd();
        } else if (type == 190 || type == 891 || type == 1002) {// 灵宝物品
            Lingbao lingbao = RoleLingFa.getRoleLingFa().getChoseBao();
            if (lingbao == null) {
                ZhuFrame.getZhuJpanel().addPrompt2("你没有选中的灵宝");
                return;
            }
            userling(goodstable, lingbao);
        } else if (type == 520) {
            OptionsJframe.getOptionsJframe().getOptionsJpanel()
                    .showBox(TiShiUtil.starCardDeposit, goodstable, "真的要放入地煞星录吗?");
        } else if (Goodtype.isPalGoods(type)) {// 伙伴物品使用
            PartnerMainJpanel mainJpanel = PartnerJframe.getPartnerJframe().getPartnerMainJpanel();
            if (mainJpanel.getPalDataChooseId() < 0) {
                ZhuFrame.getZhuJpanel().addPrompt2("请选择一个伙伴");
                return;
            }
            Pal pidGetPal = mainJpanel.pidGetPal(mainJpanel.getPalDataChooseId());
            if (pidGetPal == null) {
                return;
            }
            if (goodstable != null) {
                if (goodstable.getType() == 7500) {
                    return;
                }
                String sendmes = Agreement.getAgreement().userpalAgreement(
                        pidGetPal.getId() + "|" + goodstable.getRgid());
                SendMessageUntil.toServer(sendmes);
            }

        } else {
            userRole(goodstable);
        }
        if (goodstable.getUsetime() <= 0) {
            GoodsListFromServerUntil.Delete(goodPlace + GoodsListFromServerUntil.Pagenumber * 24);
            if(BatchUseGoodsJframe.getBatchUseGoodsJframe().isVisible()){
                FormsManagement.HideForm(912);
            }
        }
        if(BatchUseGoodsJframe.getBatchUseGoodsJframe().isVisible()){
            BatchUseGoodsJframe.getBatchUseGoodsJframe().getBatchUseGoodsJpanel().getNum().setText(goodstable.getUsetime()+"");
        }
    }

    /**
     * 装备物品使用
     * 
     * @throws Exception
     */
    public void UseEquipment(int EquipmentType, Goodstable goodstable) throws Exception {
        int part = DevicGoodsEquiptmentUntil.getEquiptmentOrNo(goodstable);
        if (part == -2) {
            ZhuFrame.getZhuJpanel().addPrompt2("你达不到装备要求");
            return;
        }
        // 判断装备部位要求
        if (part != -1) {
            EquipmentType = part;
        } else if (EquipmentType == 10) {
            if (GoodsListFromServerUntil.getChoseGoodsList()[EquipmentType] != null) {
                EquipmentType = 11;
            }
        }
        GoodsListFromServerUntil.MutualChange(EquipmentType, goodPlace + GoodsListFromServerUntil.Pagenumber * 24);
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub鼠标移入
        Goodstable goodstable = GoodsListFromServerUntil.Getgood(goodPlace);
        if (goodstable != null) {
            TestpackJframe.getTestpackJframe().getJpac().PaintingText(goodPlace);
            ZhuFrame.getZhuJpanel().creatgoodtext(goodstable);
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub鼠标离开
    	if (replace == -1) {
    		TestpackJframe.getTestpackJframe().getJpac().ClearText();
    	}
    	ZhuFrame.getZhuJpanel().cleargoodtext();
    }

    public int getGoodPlace() {
        return goodPlace;
    }

    public void setGoodPlace(int goodPlace) {
        this.goodPlace = goodPlace;
    }

    /** 物品替换 one=-1为取消当前替换 */
    public static void goodreplace(int one, int two) {
        if (one != -1) {
            GoodsListFromServerUntil.tihuan(one, two);
        }
        replace = -1;
        replacepath = -1;
    }

    public static GoodsResultArrBean goodarr = new GoodsResultArrBean();

    /** 将单独物品情况返回给服务器 */
    public static void gooduse(Goodstable goodstable, int type) {
        // 0装备或者加锁之类修改 1物品消耗 2超级聚魄丹提取成功 夜明珠 孔明灯 八荒瓶子 元气蛋 召唤兽饰品类 内丹
        goodarr.setI(type);
        goodarr.getList().clear();
        goodarr.getList().add(goodstable);
        String sendmes = Agreement.getAgreement().packchangeAgreement(GsonUtil.getGsonUtil().getgson().toJson(goodarr));
        // 将装备物品返还给客户端// 向服务器发送信息
        SendMessageUntil.toServer(sendmes);
    }

    /** 装备 脱下的放前面 穿上的放前面 */
    public static void gooduse(Goodstable good1, Goodstable good2, int type) {
        // 0装备或者加锁之类修改 1物品消耗 2超级聚魄丹提取成功 夜明珠 孔明灯 八荒瓶子 元气蛋 召唤兽饰品类 内丹
        goodarr.setI(type);
        goodarr.getList().clear();
        if (good1 != null) {
            goodarr.getList().add(good1);
        }
        if (good2 != null) {
            goodarr.getList().add(good2);
        }
        String sendmes = Agreement.getAgreement().packchangeAgreement(GsonUtil.getGsonUtil().getgson().toJson(goodarr));
        // 将装备物品返还给客户端// 向服务器发送信息
        SendMessageUntil.toServer(sendmes);
    }

    /** 召唤兽使用物品的方法 */
    public void petUseGoods(Goodstable goodstable, long type) {
        // 药品使用
        if (Goodtype.FightingMedicine(type)) {
            int usetime = goodstable.getUsetime();
            Medicine.PetRedAndBlue(goodstable, goodstable.getValue());
            if (usetime != goodstable.getUsetime()) {
                GoodsMouslisten.gooduse(goodstable, 1);
                if (goodstable.getUsetime() <= 0)
                    GoodsListFromServerUntil.Deletebiaoid(goodstable.getRgid());
                //修复召唤兽刷属性 B|sid|血|蓝
                SendRoleAndRolesummingUntil.sendRoleSumming("B|"+UserMessUntil.getChosePetMes().getSid()+"|"+UserMessUntil.getChosePetMes().getBasishp()+"|"+UserMessUntil.getChosePetMes().getBasismp());
                // 进行面板刷新
//                PetAddPointMouslisten.showPetValue();
//                Music.addyinxiao("战斗、站立、行走使用药品.mp3");// 药品使用监听
            }
        } else if (type == 750) {// 内丹
            useNedan();
        } else if (type == 2115) {// 混元丹
            hyd(goodstable);
            if (goodstable.getUsetime() <= 0)
                GoodsListFromServerUntil.Deleted(goodPlace + GoodsListFromServerUntil.Pagenumber * 24);
        } else if (type == 729 || type == 510 || type == 511 || type == 512) {// 彩晶石使用

            if(goodstable.getGoodsname().indexOf("饰品")!=-1){//万能化形丹
                // 哥俩好原始皮肤 400102  sid 200092
                RoleSummoning pet = UserMessUntil.getChosePetMes();
                String[] split = goodstable.getValue().split("\\|");
                if(PetEquip.getIDSKIN(PetEquip.getPetId(goodstable.getGoodsname().substring(0,goodstable.getGoodsname().length()-2)))==Integer.valueOf(pet.getSummoningskin())){
                    PetEquip.PetCJS(goodstable);
                }else{
                    ZhuFrame.getZhuJpanel().addPrompt2("只能使用对应外形召唤兽的饰品！");
                }
            }else{
                // 彩晶石使用
                PetEquip.PetCJS(goodstable);
            }
        } else if (type == 730) {// 万能化形丹
            NPCJfram.getNpcJfram().getNpcjpanel().showWNHX(goodstable);
        }else {
            userPet(goodstable, UserMessUntil.getChosePetMes());
        }
    }

    /** 混元丹 */
    public static void hyd(Goodstable goodstable) {
        RoleSummoning pet = UserMessUntil.getChosePetMes();
        int lvl = AnalysisString.petLvlint(pet.getGrade());
        pet.setBone(lvl);
        pet.setSpir(lvl);
        pet.setPower(lvl);
        pet.setSpeed(lvl);
        if (pet.getTurnRount() >= 4) {
            pet.setCalm(lvl);
        }
//        ZhuFrame.getZhuJpanel().addPrompt2("你的使用了" + goodstable.getGoodsname());
        goodstable.setUsetime(goodstable.getUsetime() - 1);
        GoodsMouslisten.gooduse(goodstable, 1);
//        PetAddPointMouslisten.showPetValue();
        // 发送消息给服务器
        // 将这个召唤兽发给服务器
        SendRoleAndRolesummingUntil.sendRoleSumming("H|"+goodstable.getRgid()+"|"+pet.getSid());
    }

    /** 使用内丹的方法 */
    public void useNedan() {
        RoleSummoning pet = UserMessUntil.getChosePetMes();
        if (pet == null) {
            ZhuFrame.getZhuJpanel().addPrompt("请选择召唤兽！");
            return;
        }
        Goodstable good = GoodsListFromServerUntil.Getgood(goodPlace);
        if (good == null) {
            return;
        }
        String[] strings = good.getValue().split("\\|");
        String[] stringLevel = strings[2].split("=");
        String[] stringLevel2 = stringLevel[1].split("转");
        // 内丹转生次数
        int Nedanturn = Integer.parseInt(stringLevel2[0]);
        // 内丹等级
        int Nedanlvl = Integer.parseInt(stringLevel2[1]);
        // 召唤兽转生次数
        int Petturn = pet.getTurnRount();
        // 召唤兽等级
        int Petlvl = AnalysisString.petLvlint(pet.getGrade());
        if (Petturn < Nedanturn || (Petturn == Nedanturn && Petlvl < Nedanlvl)) {
            ZhuFrame.getZhuJpanel().addPrompt2("您的召唤兽等级低于内丹等级！！！");
            return;
        }
        String[] goodIds = null;
        if (pet.getInnerGoods() != null && !pet.getInnerGoods().equals("")) {
            goodIds = pet.getInnerGoods().split("\\|");
        }
        StringBuffer buffer = new StringBuffer();
        if (goodIds != null) {
            if (goodIds.length >= 3) {
                ZhuFrame.getZhuJpanel().addPrompt2("该召唤兽的内丹已超过上限！");
                return;
            }
            for (int i = 0; i < goodIds.length; i++) {
                if (buffer.length() != 0) {
                    buffer.append("|");
                }
                buffer.append(goodIds[i]);
                Goodstable good2 = GoodsListFromServerUntil.fushis.get(new BigDecimal(goodIds[i]));
                if (good2.getGoodsname().equals(good.getGoodsname())) {
                    ZhuFrame.getZhuJpanel().addPrompt("你已有这种类型的内丹了！");
                    return;
                }
            }
        }
        if (buffer.length() != 0) {
            buffer.append("|");
        }
        buffer.append(good.getRgid());
        pet.setInnerGoods(buffer.toString());
        GoodsListFromServerUntil.fushis.put(good.getRgid(), good);
        // 你已获得了内丹技能
        ZhuFrame.getZhuJpanel().addPrompt("你获得了内丹技能 " + good.getGoodsname());
        // 将这个召唤兽发给服务器
        //修复召唤兽刷属性
        SendRoleAndRolesummingUntil.sendRoleSumming("G"+GsonUtil.getGsonUtil().getgson().toJson(pet));
        good.setStatus(1);
        gooduse(good, 0);
        // 将这个物品删除
        GoodsListFromServerUntil.Deleted(goodPlace + GoodsListFromServerUntil.Pagenumber * 24);
        // 刷新内丹
        ChangeMouseSymbolMouslisten.refreshNedan(pet);
    }

    /**
     * 坐骑喂养物品的方法
     */
    public void mountUseGoods(Goodstable goodstable, long type) {
        if (MountJframe.getMountjframe().getMountjpanel().getListmount().getSelectedIndex() == -1) {
            return;
        }
        int index = MountJframe.getMountjframe().getMountjpanel().getListmount().getSelectedIndex();
        Mount mount = ZhuJpanel.getListMount().get(index);
        if (type == 718) {// 坐骑技能卡
            useMountSkillCard(mount);
        } else if (type == 719) {// 坐骑遗忘所有技能
            mountMissSkills(mount);
        } else if (type == 720) {// 随机生成坐骑的初始值
            // randomMountValue();
        } else {
            userMount(goodstable, mount);
        }
    }

    /** 使用坐骑技能卡的方法 */
    public void useMountSkillCard(Mount mount) {
        if (mount.getMountskill().size() >= 2) {// 超过两个
            ZhuFrame.getZhuJpanel().addPrompt("这个坐骑技能已超过两个！！！");
            return;
        }
        int index = MountJframe.getMountjframe().getMountjpanel().getListmount().getSelectedIndex();
        MountSkill mountSkill = new MountSkill();
        mountSkill.setMid(mount.getMid());
        mountSkill.setSkillname(GoodsListFromServerUntil.Getgood(goodPlace).getGoodsname());
        Boolean bool = false;
        // 先判断这只坐骑之前是否有这个技能
        if (mount.getMountskill().size() != 0) {
            for (int i = 0; i < mount.getMountskill().size(); i++) {
                if (mount.getMountskill().get(i).getSkillname().equals(mountSkill.getSkillname())) {
                    bool = true;
                }
            }
            // 判断这个技能之前是否有
            if (bool) {// 有
                // 提示:该坐骑已有这个技能
                ZhuFrame.getZhuJpanel().addPrompt("该坐骑已有这个技能!");
            } else {// 没有
                // 将这个技能加到该座骑的技能列表中
                mount.getMountskill().add(mountSkill);
                // 发送消息给服务器
                String sendmes = Agreement.getAgreement().addMountSkill(
                        GsonUtil.getGsonUtil().getgson().toJson(mountSkill));
                // 向服务器发送信息
                SendMessageUntil.toServer(sendmes);
                GoodsListFromServerUntil.Getgood(goodPlace).goodxh(1);
                gooduse(GoodsListFromServerUntil.Getgood(goodPlace), 1);
                if (GoodsListFromServerUntil.Getgood(goodPlace).getUsetime() <= 0) {
                    // 将这个物品删除
                    GoodsListFromServerUntil.Deleted(goodPlace + GoodsListFromServerUntil.Pagenumber * 24);
                }
                // 刷新坐骑技能面板
                MountPanelBtn.refreshMountSkills(index);
            }
        } else {// 之前没有技能
            // 将这个技能加到该座骑的技能列表中
            ZhuJpanel.getListMount().get(index).getMountskill().add(mountSkill);
            // 发送消息给服务器
            String sendmes = Agreement.getAgreement()
                    .addMountSkill(GsonUtil.getGsonUtil().getgson().toJson(mountSkill));
            // 向服务器发送信息
            SendMessageUntil.toServer(sendmes);
            GoodsListFromServerUntil.Getgood(goodPlace).goodxh(1);
            gooduse(GoodsListFromServerUntil.Getgood(goodPlace), 1);
            if (GoodsListFromServerUntil.Getgood(goodPlace).getUsetime() <= 0) {
                // 将这个物品删除
                GoodsListFromServerUntil.Deleted(goodPlace + GoodsListFromServerUntil.Pagenumber * 24);
            }
            // 刷新坐骑技能面板
            MountPanelBtn.refreshMountSkills(index);
        }
        // 给管制的坐骑添加属性
        if (UserMessUntil.getPetListTable() != null && UserMessUntil.getPetListTable().size() > 0) {
            for (int i = 0; i < UserMessUntil.getPetListTable().size(); i++) {
                RoleSummoning pet = UserMessUntil.getPetListTable().get(i);
                if (mount.getSid() != null && pet.getSid().compareTo(mount.getSid()) == 0) {
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);// 给召唤兽添加坐骑技能属性
                } else if (mount.getOthrersid() != null && pet.getSid().compareTo(mount.getOthrersid()) == 0) {
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);// 给召唤兽添加坐骑技能属性
                } else if (mount.getSid3() != null && pet.getSid().compareTo(mount.getSid3()) == 0) {
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);// 给召唤兽添加坐骑技能属性
                }else if (mount.getSid4() != null && pet.getSid().compareTo(mount.getSid4()) == 0) { //坐骑管制 313611232
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);
                } else if (mount.getSid5() != null && pet.getSid().compareTo(mount.getSid5()) == 0) {
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);
                } else if (mount.getSid6() != null && pet.getSid().compareTo(mount.getSid6()) == 0) {
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);
                } else if (mount.getSid7() != null && pet.getSid().compareTo(mount.getSid7()) == 0) {
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);
                } else if (mount.getSid8() != null && pet.getSid().compareTo(mount.getSid8()) == 0) {
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);
                } else if (mount.getSid9() != null && pet.getSid().compareTo(mount.getSid9()) == 0) {
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);
                } else if (mount.getSid10() != null && pet.getSid().compareTo(mount.getSid10()) == 0) {
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);
                } else if (mount.getSid11() != null && pet.getSid().compareTo(mount.getSid11()) == 0) {
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);
                } else if (mount.getSid12() != null && pet.getSid().compareTo(mount.getSid12()) == 0) {
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);
                } else if (mount.getSid13() != null && pet.getSid().compareTo(mount.getSid13()) == 0) {
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);
                } else if (mount.getSid14() != null && pet.getSid().compareTo(mount.getSid14()) == 0) {
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);
                } else if (mount.getSid15() != null && pet.getSid().compareTo(mount.getSid15()) == 0) {
                    ChangeMouseSymbolMouslisten.addProperties(pet, mount);
                }
            }
        }
    }

    /** 坐骑遗忘所有技能 */
    public void mountMissSkills(Mount mount) {
        int index = MountJframe.getMountjframe().getMountjpanel().getListmount().getSelectedIndex();
        if (mount.getMountskill().size() != 0) {
            // 给管制的坐骑移除属性
            if (UserMessUntil.getPetListTable() != null && UserMessUntil.getPetListTable().size() > 0) {
                for (int i = 0; i < UserMessUntil.getPetListTable().size(); i++) {
                    RoleSummoning pet = UserMessUntil.getPetListTable().get(i);
                    if (mount.getSid() != null && pet.getSid().compareTo(mount.getSid()) == 0) {
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    } else if (mount.getOthrersid() != null && pet.getSid().compareTo(mount.getOthrersid()) == 0) {
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    } else if (mount.getSid3() != null && pet.getSid().compareTo(mount.getSid3()) == 0) {
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    } else if (mount.getSid4() != null && pet.getSid().compareTo(mount.getSid4()) == 0) {////坐骑管制 313611232
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    } else if (mount.getSid5() != null && pet.getSid().compareTo(mount.getSid5()) == 0) {
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    } else if (mount.getSid6() != null && pet.getSid().compareTo(mount.getSid6()) == 0) {
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    } else if (mount.getSid7() != null && pet.getSid().compareTo(mount.getSid7()) == 0) {
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    } else if (mount.getSid8() != null && pet.getSid().compareTo(mount.getSid8()) == 0) {
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    } else if (mount.getSid9() != null && pet.getSid().compareTo(mount.getSid9()) == 0) {
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    } else if (mount.getSid10() != null && pet.getSid().compareTo(mount.getSid10()) == 0) {
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    } else if (mount.getSid11() != null && pet.getSid().compareTo(mount.getSid11()) == 0) {
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    } else if (mount.getSid12() != null && pet.getSid().compareTo(mount.getSid12()) == 0) {
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    } else if (mount.getSid13() != null && pet.getSid().compareTo(mount.getSid13()) == 0) {
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    } else if (mount.getSid14() != null && pet.getSid().compareTo(mount.getSid14()) == 0) {
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    } else if (mount.getSid15() != null && pet.getSid().compareTo(mount.getSid15()) == 0) {
                        ChangeMouseSymbolMouslisten.clearPropertie(pet);// 给召唤兽添加坐骑技能属性
                    }
                }
            }
            // 清除这只坐骑的技能表
            mount.getMountskill().clear();
            // 发送消息给服务器
            String sendmes = Agreement.getAgreement().missMountSkill(
                    GsonUtil.getGsonUtil().getgson().toJson(mount.getMid()));
            // 向服务器发送信息
            SendMessageUntil.toServer(sendmes);
            // 刷新坐骑技能面板
            MountPanelBtn.refreshMountSkills(index);
            // 清空坐骑技能面板
            MountSkillsJframe.getMountSkillsJframe().getMountSkillsJpanel().getModelskilleffect().removeAllElements();
            // 刷新召唤兽抗性面板
            if (FormsManagement.getframe(58).isVisible()) {
                PetProperty.ShowQl(UserMessUntil.getChosePetMes());
            }
        }
        GoodsListFromServerUntil.Getgood(goodPlace).goodxh(1);
        gooduse(GoodsListFromServerUntil.Getgood(goodPlace), 1);
        if (GoodsListFromServerUntil.Getgood(goodPlace).getUsetime() <= 0) {
            // 将这个物品删除
            GoodsListFromServerUntil.Deleted(goodPlace + GoodsListFromServerUntil.Pagenumber * 24);
        }

    }

    /** 使用通灵宝券的方法 */
    public void usePsyVou() {
        // 通灵宝券的数量
        QuackGameJframe.getQuackGameJframe().getGameJpanel().kyNum = GoodsListFromServerUntil.Getgood(goodPlace)
                .getUsetime();
        // 向服务器获取上面一排五个的图片信息
        String sendMes = Agreement.getFiveMsgAgreement("G");
        SendMessageUntil.toServer(sendMes);
    }

    /** 玩家使用物品 313611232*/
    public void userRole(Goodstable good) {
        // 消耗物品的属性
        long type = good.getType();
    	if (type == 100 || type == 888 || type == 2041|| type == 890 || type ==892||type==935) {//增加物品新类型右键使用,月卡和绑玉 313611232
            long[] xiaohao = AnalysisString.xiaohao(good.getValue());
            if (xiaohao[0] != 0) {
                if (RoleData.getRoleData().getLoginResult().getGold().longValue() + xiaohao[0] > Util.GoldUP
                        .longValue()) {
                    ZhuFrame.getZhuJpanel().addPrompt2("金钱上限9999.99亿");
                    return;
                }
            }
            String sendmes = Agreement.getAgreement().userAgreement(good.getRgid().toString());
            SendMessageUntil.toServer(sendmes);
            good.goodxh(1);
        } else if (type == 7005 || type == 118 || type == 2051 || type == 2052 || type == 2057 || type == 1007) {// 获得物品类的
            if (GoodsListFromServerUntil.Surplussum("-1", "-1", 1) == 0) {// 先判断是否还有空闲的格子
                ZhuFrame.getZhuJpanel().addPrompt2("你的背包已满");
                return;
            }
            if (type == 2051 || type == 2052 || type == 2057 || type == 1007) {
                String[] vs = good.getValue().split("\\=");
                if (vs[0].equals("宝图")) {
                    vs = vs[1].split(",");
                    // 地图id 地图名 位置 位置 掉落
                    int mapid = Integer.parseInt(vs[0]);
                    int x = Integer.parseInt(vs[2]) / 20;
                    int y = Integer.parseInt(vs[3]) / 20;
                    if (mapid != Util.ditubianma) {
//                        ZhuFrame.getZhuJpanel().addPrompt2("好像不是在这个场景吧");
//                        return;
                    }
                    RoleShow roleShow = ImageMixDeal.userimg.getRoleShow();
                    long x2 = roleShow.getX() / 20;
                    long y2 = roleShow.getY() / 20;
                    x -= x2;
                    y -= y2;
                    x = Math.abs(x);
                    y = Math.abs(y);
                    if (x > 4 || y > 4) {
//                        ZhuFrame.getZhuJpanel().addPrompt2("坐标不对");
//                        return;
                    }
                }
            }
            String sendmes = Agreement.getAgreement().userAgreement(good.getRgid().toString());
            SendMessageUntil.toServer(sendmes);
            good.goodxh(1);
        } else if (type == 502) {// 召唤兽卡
            if (UserMessUntil.getPetListTable() != null && UserMessUntil.getPetListTable().size() >= 17) {
                ZhuFrame.getZhuJpanel().addPrompt2("您的召唤兽可携带的数量已满！！！");
                return;
            }
            String sendmes = Agreement.getAgreement().userAgreement(good.getRgid().toString());
            SendMessageUntil.toServer(sendmes);
            good.goodxh(1);
        } else if (type == 717) {// 坐骑卡
            int lvl = Integer.parseInt(good.getValue()) / 100;
            if (lvl <= 7) {
                if (ZhuJpanel.getListMount() != null && ZhuJpanel.getListMount().size() != 0) {
                    for (int i = ZhuJpanel.getListMount().size() - 1; i >= 0; i--) {
                        Mount mount = ZhuJpanel.getListMount().get(i);
                        if (mount.getMountid() == lvl) {
                            ZhuFrame.getZhuJpanel().addPrompt("你已有这种坐骑！");
                            return;
                        }
                    }
                }
                String sendmes = Agreement.getAgreement().userAgreement(good.getRgid().toString());
                SendMessageUntil.toServer(sendmes);
                good.goodxh(1);
            }
        }else if (type == 2235) {//飞行器卡使用
            if (ZhuJpanel.getListFeixing()!=null&&ZhuJpanel.getListFeixing().size()!=0){
                for(int i=ZhuJpanel.getListFeixing().size()-1;i>=0;i--){
                    Feixing fly=ZhuJpanel.getListFeixing().get(i);
                    if (fly.getFeixingid()==Integer.valueOf(good.getValue())){
                        ZhuFrame.getZhuJpanel().addPrompt("你已有这种飞行器");
                        return;
                    }
                }
            }
            String sendmes = Agreement.getAgreement().userAgreement(good.getRgid().toString());
            SendMessageUntil.toServer(sendmes);
            good.goodxh(1);
        } else if (type == 1101) {
    	    if(FeixingJframe.getFeixingjframe().getFeixingJPanel().xuanzhong==-1){
                ZhuFrame.getZhuJpanel().addPrompt("你没有选择飞行器!");
    	        return;
            }

    	    //使用千年寒石增加飞行器灵动值
            if (ZhuJpanel.getListFeixing()!=null&&ZhuJpanel.getListFeixing().size()!=0){
                Feixing fly=ZhuJpanel.getListFeixing().get(FeixingJframe.getFeixingjframe().getFeixingJPanel().xuanzhong);
                if (fly==null){
                    ZhuFrame.getZhuJpanel().addPrompt("你没有选择飞行器!");
                    return;
                }
                if(fly.getFeixinglorder()>=5){
                    ZhuFrame.getZhuJpanel().addPrompt("当前阶位等级已满!无法使用!");
                    return;
                }
                Integer exp = fly.getExp();//当前经验
                int feixingExp = GetExp.getFeixingExp(fly.getFeixinglorder());//当前阶最大经验
                if(exp>=feixingExp){
                    ZhuFrame.getZhuJpanel().addPrompt("灵动值已满!");
                    return;
                }
                String sendmes = Agreement.getAgreement().userAgreement(good.getRgid().toString()+"|"+fly.getMid());
                SendMessageUntil.toServer(sendmes);
                good.goodxh(1);
            }
        }else if (type == 2525) {// 挑战卡
            String sendmes = Agreement.getAgreement().userAgreement(good.getRgid().toString());
            SendMessageUntil.toServer(sendmes);
            good.goodxh(1);
        } else if (Goodtype.TimingGood(type) || Goodtype.BlueBack(type) || type == 88 || type == 99 || type == 111
                || type == 112 || type == 113) {// 时效类相关物品
            String sendmes = Agreement.getAgreement().userAgreement(good.getRgid().toString());
            SendMessageUntil.toServer(sendmes);
        } else if (type == 1006) {// 徽章使用
            String sendmes = Agreement.getAgreement().userAgreement(good.getRgid().toString());
            SendMessageUntil.toServer(sendmes);
            good.goodxh(1);
        }else if (type == 6699L) {
            LoginResult loginResult = RoleData.getRoleData().getLoginResult();
            int attachPack = loginResult.getAttachPack();
            if (attachPack >= 2) {
                  ZhuFrame.getZhuJpanel().addPrompt2(String.valueOf(good.getGoodsname()) + "最多只能使用两次");
                  return;
            }
            String sendmes = Agreement.getAgreement().userAgreement(good.getRgid().toString());
            SendMessageUntil.toServer(sendmes);
            good.goodxh(1);
            loginResult.setAttachPack(++attachPack);
//            GoodsListFromServerUntil.GoodExpansion(loginResult.getTurnAround(), loginResult.getAttachPack());
         } else if (type == 9002) {
//            if (!AnalysisString.lvlfull(ImageMixDeal.userimg.getRoleShow().getGrade().intValue(), "1转120")) {
//                  ZhuFrame.getZhuJpanel().addPrompt2("飞升后才能学习法门");
//                  return;
//            }
            String[] skills= RoleData.getRoleData().getPrivateData().getSkill("F");
            if(skills==null || skills.length==0){{
                ZhuFrame.getZhuJpanel().addPrompt2("学习法门后才能使用");
                return;
            }}
            LoginResult loginResult = RoleData.getRoleData().getLoginResult();
            if (loginResult.getFmsld().intValue() >= 1000000) {
                  ZhuFrame.getZhuJpanel().addPrompt2("法门熟练度已满");
                  return;
            }
            String sendmes = Agreement.getAgreement().userAgreement(good.getRgid().toString());
            SendMessageUntil.toServer(sendmes);
            good.goodxh(1);
            loginResult.setFmsld((loginResult.getFmsld()+ Integer.valueOf(good.getValue().split("=")[1])) > 10000 ? 10000 :(loginResult.getFmsld()+ Integer.valueOf(good.getValue().split("=")[1])));
            for (int j = 0; j < 6; j++) {
                SkillMainFrame.getSkillMainFrame().getSkillMainPanel().getFmPanel();
                FmPanel.getSkillArt()[j].setSize(loginResult.getFmsld().intValue()/70 , FmPanel.getSkillArt()[j].getHeight());
                FmPanel.getSkillValue()[j].setText(loginResult.getFmsld() + "/10000");
                FmPanel.getSkillArt()[j].setIcon(CutButtonImage.getImage("img/soaringSkill/技能条w140,h8px.png", 140, 8));
            }
            ZhuFrame.getZhuJpanel().addPrompt2("法门熟练度+"+good.getValue().split("=")[1]);
          }else if (type == 924) {
            String sendmes = Agreement.getAgreement().userAgreement(good.getRgid().toString());
            SendMessageUntil.toServer(sendmes);
            good.goodxh(1);
         }else if (type == 925) {//消除pk点
            String taskDaily = RoleData.getRoleData().getLoginResult().getTaskDaily();
            if (Integer.valueOf(taskDaily.split("\\|")[0])<=0) {
                ZhuFrame.getZhuJpanel().addPrompt2("你是个好人,完全不需要做什么!");
                return;
            }
            String sendmes = Agreement.getAgreement().userAgreement(good.getRgid().toString());
            SendMessageUntil.toServer(sendmes);
            good.goodxh(1);
        }else if (type == 926) {//累充金额奖励重置
            BigDecimal paysum = RoleData.getRoleData().getLoginResult().getTempPaysum();
            if (new BigDecimal("0").compareTo(paysum)==0) {
                ZhuFrame.getZhuJpanel().addPrompt2("你都没充值!重置个啥!");
                return;
            }
            String sendmes = Agreement.getAgreement().userAgreement(good.getRgid().toString());
            SendMessageUntil.toServer(sendmes);
            good.goodxh(1);
        }else{
            ZhuFrame.getZhuJpanel().addPrompt2("该物品无法直接使用!!");
        }
    }

    /** 召唤兽使用物品 */
    public void userPet(Goodstable good, RoleSummoning pet) {
        if (pet == null) {
            ZhuFrame.getZhuJpanel().addPrompt2("请选择召唤兽！");
            return;
        }
        long type = good.getType();
        if (type == 715) {// 亲密丹
            if (pet.getFriendliness() >= 20000000) {
                ZhuFrame.getZhuJpanel().addPrompt2("该召唤兽的亲密值已满！");
                return;
            }
        } else if (type == 503 || type == 2326) {// 召唤兽技能书
            String petskill = pet.getPetSkills();
            int sum = pet.getOpenSeal();
            List<String> skills=new ArrayList<>();//冲突技能提示
            if (sum > 0 && petskill != null && !petskill.equals("")) {
                String[] vs = petskill.split("\\|");
                if (vs.length >= 8 || sum <= vs.length) {
                    ZhuFrame.getZhuJpanel().addPrompt2("召唤兽技能格子已经满了");
                    return;
                }
                //冲突技能提示
                for (int i = 0; i < vs.length; i++) {
                    if (!vs[i].equals("")) {
                        skills.add(vs[i]);
                    }
                }
            }
            //冲突技能提示
            Skill skill = skillid(good.getValue());
            if(skill==null)return;
            String res=chongfu(skill,skills,Agreement.getAgreement().userpetAgreement(good.getRgid().toString() + "|" + pet.getSid()+"|"+skill.getSkillid()));
            if(res!=null){
                return;
            }
            String sendmes = Agreement.getAgreement().userpetAgreement(good.getRgid().toString() + "|" + pet.getSid()+"|"+skill.getSkillid());
            SendMessageUntil.toServer(sendmes);
            return;
        } else if (type == 504) {// 聚魄丹
            int flag = 8;
            // 先判断这只召唤兽是否是神兽313611232
            if (pet.getSsn().equals("2") || pet.getSsn().equals("3") || pet.getSsn().equals("4")||pet.getSsn().equals("7")) {
                flag = 9;
            }
            //开789格
            if(good.getGoodsname().equals("高级聚魄丹")){

                if(pet.getOpenSeal()<6){
                    ZhuFrame.getZhuJpanel().addPrompt2("请先开启前面的技能格子！");
                    return;
                }
            }
            if (pet.getOpenSeal() >= flag) {
                ZhuFrame.getZhuJpanel().addPrompt2("这只召唤兽的技能格子都已解开！");
                return;
            }
        }  else if (type == 938) {
             int flag = 6;
             if (pet.getOpenql().intValue() >= flag) {
                 ZhuFrame.getZhuJpanel().addPrompt2("这只召唤兽的启灵技能格子都已解开！");
                 return;
             }
        } else if (type == 939) {//启灵技能 313611232
            String value = pet.getPetQlSkills();
            int sum = pet.getOpenql().intValue();
            if (sum > 0 && value != null && !value.equals("")) {
                String[] vs = value.split("\\|");
                if (vs.length >= 6 || sum <= vs.length) {
                    ZhuFrame.getZhuJpanel().addPrompt2("召唤兽启灵技能格子已经满了");
                    return;
                }
            }
        }
        else if (type == 2040) {// 召唤兽经验丹

        } else if (type == 2043) {// 九转
            if (pet.getGrade() > 100) {
                ZhuFrame.getZhuJpanel().addPrompt2("该召唤兽等级过高！");
                return;
            }
        } else if (type == 2113) {// 龙骨
            if (pet.getDragon() >= 3) {// 不超过3个
                ZhuFrame.getZhuJpanel().addPrompt2("龙骨数量已达到上限！");
                return;
            }
        } else if (type == 716) {// 超级元气丹
            String value = good.getValue();
            if (value == null || value.equals(""))
                value = "100|0";
            String[] v = value.split("\\|");
            if (v[1].equals("0") || v[1].equals(pet.getSummoningid())) {
                if (good.getGoodsname().indexOf("元气") == -1) {
                    if (pet.getSsn().equals("6")) {
                        ZhuFrame.getZhuJpanel().addPrompt2("不能吃变色丹");
                        return;
                    }
                }
            } else {
                ZhuFrame.getZhuJpanel().addPrompt2("召唤兽无法使用该类型的元气丹");
                return;
            }
        } else if (type == 192) {// 龙涎丸
            if (pet.getSsn().equals("5") || pet.getSummoningid().equals("200125")) {
                int drac = pet.getDraC();
                if (drac >= 9) {
                    ZhuFrame.getZhuJpanel().addPrompt2("已经达到最大使用次数");
                    return;
                }
                int maxsum = 0;
                if (pet.getGrade() >= 433) {
                    maxsum = 9;
                } else if (pet.getGrade() >= 362) {
                    maxsum = 8;
                } else if (pet.getGrade() >= 322) {
                    maxsum = 7;
                } else if (pet.getGrade() >= 272) {
                    maxsum = 6;
                } else if (pet.getGrade() >= 221) {
                    maxsum = 5;
                } else if (pet.getGrade() >= 191) {
                    maxsum = 4;
                } else if (pet.getGrade() >= 151) {
                    maxsum = 3;
                } else if (pet.getGrade() >= 90) {
                    maxsum = 2;
                } else if (pet.getGrade() >= 50) {
                    maxsum = 1;
                }
                if (drac >= maxsum) {
                    String tsm = "召唤兽当前等级最多使用" + maxsum + "个";
                    ZhuFrame.getZhuJpanel().addPrompt2(tsm);
                    return;
                }
            } else {
                ZhuFrame.getZhuJpanel().addPrompt2("不是龙涎丸宝宝");
                return;
            }
        } else if (type == 667) {// 伐骨洗髓丹
            if (pet.getDragon() <= 0) {
                ZhuFrame.getZhuJpanel().addPrompt("召唤兽没有服用过龙骨");
                return;
            }
        } else if (type == 2323) {// 终极培养丹
            if (StringUtil.isNullOrEmpty(pet.getPetSkills()) || pet.getPetSkills().indexOf("3034") == -1) {
                ZhuFrame.getZhuJpanel().addPrompt2("该召唤兽没有???");
                return;
            }
        } else if (type == 2325) {// 超级聚魄丹
            if (pet.getTurnRount() < 3) {// 判断是否为三转召唤兽
                ZhuFrame.getZhuJpanel().addPrompt2("该召唤兽未3转！");
                return;
            }
            if (pet.getPetSkills() == null || pet.getPetSkills().equals("")) {
                ZhuFrame.getZhuJpanel().addPrompt2("召唤兽没有技能");
                return;
            }
            if (pet.getGoods() != null) {
                ZhuFrame.getZhuJpanel().addPrompt2("该召唤兽携带着装备");
                return;
            }
            if (ZhuJpanel.getPetMount(pet.getSid()) != null) {
                ZhuFrame.getZhuJpanel().addPrompt2("这只召唤兽被管制中");
                return;
            }
            if (RoleData.getRoleData().getLoginResult().getSummoning_id() != null) {
                if (RoleData.getRoleData().getLoginResult().getSummoning_id().compareTo(pet.getSid()) == 0) {
                    ZhuFrame.getZhuJpanel().addPrompt2("这只召唤兽已在参战中");
                    return;
                }
            }
        } else if (type == 727) {// 化形丹
            int petid = Integer.parseInt(pet.getSummoningid());
            if (petid != 200123 && petid != 200116 && petid != 200117 && petid != 200097 && petid != 200098
                    && petid != 200099 && petid != 200100 && petid != 200101) {
                String msg = "#R白泽 年 画中仙 以及 五常神兽 才能使用化形丹";
                ZhuFrame.getZhuJpanel().addPrompt2(msg);
                return;
            }
        } else if (type == 2116) {// 神兽飞升丹
            if (!pet.getSsn().equals("2") && !pet.getSsn().equals("7")) {
                ZhuFrame.getZhuJpanel().addPrompt2("#R这只召唤兽不能使用神兽飞升丹");
                return;
            }
            if (pet.getFlyupNum() >= 3) {
                ZhuFrame.getZhuJpanel().addPrompt2("#R神兽 " + pet.getSummoningname() + "的飞升次数已达到上限！");
                return;
            }
        } else if (type == 8000) {// 幻化丹
            int petid = Integer.parseInt(pet.getSummoningid());
            if (petid != 200123 && petid != 200116 && petid != 200097 && petid != 200098
                    && petid != 200099 && petid != 200100 && petid != 200101) {
                String msg = "#R白泽 年 以及 五常神兽 才能使用幻化丹";
                ZhuFrame.getZhuJpanel().addPrompt2(msg);
                return;
            }
        }else if (type == 8002) {
            String value = good.getValue();
            String[] value1 = value.split("=");
            String value2 = "0";
            if (value1[1].equals("高级分裂攻击")) {
                value2 = "1833";
            } else if (value1[1].equals("春风佛面")) {
                value2 = "1871";
            } else if (value1[1].equals("春意盎然")) {
                value2 = "1612";
            } else if (value1[1].equals("分花拂柳")) {
                value2 = "1831";
            } else if (value1[1].equals("悬刃")) {
                value2 = "1834";
            } else if (value1[1].equals("遗患")) {
                value2 = "1836";
            } else if (value1[1].equals("报复")) {
                value2 = "1835";
            } else if (value1[1].equals("吉人天相")) {
                value2 = "1838";
            } else if (value1[1].equals("妙手回春")) {
                value2 = "1611";
            } else if (value1[1].equals("视死如归")) {
                value2 = "1872";
            } else if (value1[1].equals("天地同寿")) {
                value2 = "1880";
            } else if (value1[1].equals("扶伤")) {
                value2 = "1858";
            } else if (value1[1].equals("福禄双全")) {
                value2 = "1873";
            } else if (value1[1].equals("炊金馔玉")) {
                value2 = "1600";
            } else if (value1[1].equals("枯木逢春")) {
                value2 = "1601";
            } else if (value1[1].equals("西天净土")) {
                value2 = "1602";
            } else if (value1[1].equals("如人饮水")) {
                value2 = "1603";
            } else if (value1[1].equals("风火燎原")) {
                value2 = "1604";
            } else if (value1[1].equals("高级清明术")) {
                value2 = "1850";
            } else if (value1[1].equals("高级脱困术")) {
                value2 = "1852";
            } else if (value1[1].equals("高级强心术")) {
                value2 = "1854";
            } else if (value1[1].equals("舍身取义")) {
                value2 = "1839";
            } else {
                ZhuFrame.getZhuJpanel().addPrompt("获取技能错误");
                return;
            }
            if (pet.getPetSkills() == null || pet.getPetSkills().equals("")  && (pet.getPetQlSkills() == null || "".equals(pet.getPetQlSkills()))) {
                ZhuFrame.getZhuJpanel().addPrompt2("召唤兽没有技能");
                return;
            }
            if (pet.getPetSkills().indexOf(value2) == -1 && pet.getPetQlSkills().indexOf(value2) == -1) {
                ZhuFrame.getZhuJpanel().addPrompt2("该召唤兽没有" + value1[1]);
                return;
            }
        } else if (type == 1005) {// 枯荣丹

        } else {
            return;
        }
        String sendmes = Agreement.getAgreement().userpetAgreement(good.getRgid().toString() + "|" + pet.getSid());
        SendMessageUntil.toServer(sendmes);
    }
    /**飞行器使用物品*/
    public void feixingUseGoods(Goodstable goodstable, long type) {
        int index = FeixingJframe.getFeixingjframe().getFeixingJPanel().xuanzhong;
        if (index != -1) {
            Feixing feixing = ZhuJpanel.getListFeixing().get(index);
            if (type == 1103) {
                goodstable.goodxh(1);
                String mes = Agreement.getAgreement().rolechangeAgreement("A3" + "=" +goodstable.getRgid()+"=" + feixing.getMid());
                SendMessageUntil.toServer(mes);
            }else{
                return;
            }
        }else{
            return;
        }
    }
    /** 坐骑使用物品 */
    public void userMount(Goodstable good, Mount mount) {
        long type = good.getType();
        if (type == 721) {// 坐骑的灵性,力量,根骨各加一
            if (mount.getUseNumber() >= 3) {// 超过3次
                ZhuFrame.getZhuJpanel().addPrompt2("只能使用3次筋骨提气丹");
                return;
            }
        } else if (type == 801) {// 增加坐骑的经验
            int lvl = mount.getMountlvl();
            if (lvl == 100 || lvl >= 200) {// 达到最高等级
                ZhuFrame.getZhuJpanel().addPrompt2("坐骑" + mount.getMountname() + "已达最高等级100级！！");
                return;
            }
        } else if (type == 802) {// 增加坐骑的技能熟练度
            int up = 100000;
            if (mount.getMountlvl() > 100) {
                up = 150000;
            }
            if (mount.getProficiency() >= up) {// 达到峰值
                ZhuFrame.getZhuJpanel().addPrompt2("坐骑" + mount.getMountname() + "的技能熟练度已达到峰值！！");
                return;
            }
        } else {
            return;
        }
        String sendmes = Agreement.getAgreement().usermountAgreement(good.getRgid().toString() + "|" + mount.getMid());
        SendMessageUntil.toServer(sendmes);
    }

    /** 灵宝使用物品 */
    public void userling(Goodstable good, Lingbao lingbao) {
        long type = good.getType();
        if (type == 190) {// 灵宝技能书
            if (lingbao.getBaotype().equals("法宝")) {
                ZhuFrame.getZhuJpanel().addPrompt2("法宝不能打技能");
                return;
            }
        } else if (type == 891) {// 灵宝诸天印
            int pz = RoleLingFa.getQv(lingbao.getBaoquality());
            if (pz == 50) {
                ZhuFrame.getZhuJpanel().addPrompt2("已经达到最高品质了");
                return;
            }
            pz /= 10;
            pz++;
            int sum = 1;
            switch (pz) {
            case 2:
                sum = 1;
                break;
            case 3:
                sum = 2;
                break;
            case 4:
                sum = 4;
                break;
            case 5:
                sum = 10;
                break;
            }
            // 判断数量是否足够
            if (good.getUsetime() < sum) {
                ZhuFrame.getZhuJpanel().addPrompt2("该品质提升需要消耗" + sum + "个灵宝诸天印");
                return;
            }
        } else if (type == 1002) {// 灵宝经验丹

        } else {
            return;
        }
        String sendmes = Agreement.getAgreement().userlingAgreement(
                good.getRgid().toString() + "|" + lingbao.getBaoid());
        SendMessageUntil.toServer(sendmes);
    }

    //冲突技能提示
    public static String chongfu(Skill skill,  List<String> lists,String mes) {
        String skillID=skill.getSkillid()+"";
        if (skill.getSkillralation()!=null&&!skill.getSkillralation().equals("")) {
            int lvl=Integer.valueOf(skill.getSkilllevel());
            String[] chongtu = skill.getSkillralation().split("\\|");
            for (int i = 0; i < chongtu.length; i++) {
                if (chongtu[i].equals(skillID)) {continue;}
                if (lists.contains(chongtu[i])) {
                    Skill skill2=UserMessUntil.getSkillId(chongtu[i]);
                    if (skill2==null) {continue;}
                    int lvl2=Integer.valueOf(skill2.getSkilllevel());
                    if (lvl<lvl2) {
                    }else {
                        OptionsJframe.getOptionsJframe().getOptionsJpanel().showBox(
                                TiShiUtil.ChongTuSkill, mes, "#Y召唤兽#G"+UserMessUntil.getChosePetMes().getSummoningname()+"#Y存在冲突的技能#R" + skill2.getSkillname() + "#Y是否覆盖？");
                       return "fail";
                    }
                }
            }
        }
        return null;
    }
    //冲突技能提示
    public static Skill skillid(String value) {
        String[] v=value.split("\\|");
        int up=0;
        for (int i = 0; i < v.length; i+=2) {
            String jl=v[i].split("=")[1];
            double d=Double.parseDouble(jl);
            if (isV(d+up)) {
                v=v[i+1].split("=")[1].split("&");
                return UserMessUntil.getSkillId(v[new Random().nextInt(v.length)]);
            }
            up+=d;
        }
        v=v[1].split("=")[1].split("&");
        return UserMessUntil.getSkillId(v[new Random().nextInt(v.length)]);
    }
    public static boolean isV(double value){
        value*=100;
        return value>new Random().nextInt(10000);
    }

    /** 使用夜明珠 */
    // public void usePearl() {
    // // 获取人物信息
    // LoginResult roleInfo = ImageMixDeal.userimg.getLoginResult();
    // // 判断是否在开放时间
    // Tasktemplate gettask = UserMessUntil.gettask("龙宫寻宝");
    // if (!CreateTask.inTime(gettask.getStartTime(), gettask.getEndTime(),
    // gettask.getWeek()))
    // return;
    // // 判断是否够人数
    // if (roleInfo.getTeamInfo() == null || roleInfo.getTeamInfo().equals("")
    // || roleInfo.getTeamInfo().split("\\|").length < gettask.getTeamSum()) {
    // ZhuFrame.getZhuJpanel().addPrompt2("队伍人数不够" + gettask.getTeamSum() +
    // "个人,先凑齐人数在来吧");
    // return;
    // }
    // // 判断是否在龙宫地图
    // if (roleInfo.getMapid() != 1244) {
    // ZhuFrame.getZhuJpanel().addPrompt2("该地图无法使用！");
    // } else {
    // // 获取物品值(耐久=10，drop类型)
    // String value = GoodsListFromServerUntil.Getgood(goodPlace).getValue();
    // // 获取掉落表
    // Dorp dorp = UserMessUntil.getDorp(value.split(",")[1]);
    // // 拆分值获得战斗和物品
    // String[] values = dorp.getDorpValue().split("\\|");
    // // 获得战斗和概率
    // String[] fight = values[0].split("=")[1].split("&");
    // Integer frist = Integer.parseInt(fight[0].split("\\$")[1]);
    // String dropFrist = fight[0].split("\\$")[0];
    // Integer second = Integer.parseInt(fight[1].split("\\$")[1]);
    // String dropSecond = fight[1].split("\\$")[0];
    // // 判断哪一场战斗
    // Integer flag = Util.random.nextInt(100);
    // String robotID = flag < frist ? dropFrist : flag < (frist + second) ?
    // dropSecond : null;
    // // 概率控制战斗或直接获得物品
    // if (robotID != null) {// 战斗
    // chanceFight(robotID);
    // } else {// 获得物品
    // // String goods =
    // // SureGoodsMes.getGoods(values[1].split("=")[1]);
    // // String[] get = goods.split("\\|");
    // // Goodstable goodstable = UserMessUntil.getgoodstable(new
    // // BigDecimal(get[0]));
    // // goodstable.setUsetime(Integer.parseInt(get[1]));
    // // Goodstable good2 =
    // // GoodsListFromServerUntil.advanceGood(goodstable);
    // // if (good2 == null) {
    // // ZhuFrame.getZhuJpanel().addPrompt2("格子已经满了丢弃物品");
    // // } else if (good2 != goodstable) {
    // // ZhuFrame.getZhuJpanel().addPrompt2("你获得" +
    // // goodstable.getUsetime() + "个" + goodstable.getGoodsname());
    // // }
    // }
    // // 扣除物品耐久度
    // String wear =
    // GoodsListFromServerUntil.Getgood(goodPlace).getValue().split(",")[0].split("=")[1];
    // String newWear = (Integer.parseInt(wear) - 1) + "";
    // // 修改耐久度
    // GoodsListFromServerUntil.Getgood(goodPlace).setValue(GoodsListFromServerUntil.Getgood(goodPlace).getValue().split(",")[0].split("=")[0]
    // + "=" + newWear + "," +
    // GoodsListFromServerUntil.Getgood(goodPlace).getValue().split(",")[1]);
    // // 如果耐久度等于0删除
    // if (Integer.parseInt(newWear) <= 0) {
    // GoodsListFromServerUntil.Getgood(goodPlace).setUsetime((GoodsListFromServerUntil.Getgood(goodPlace).getUsetime()
    // - 1));
    // }
    // // 修改物品
    // gooduse(GoodsListFromServerUntil.Getgood(goodPlace), 2);
    // if (GoodsListFromServerUntil.Getgood(goodPlace).getUsetime() <= 0) {
    //
    // // 将这个物品删除
    // GoodsListFromServerUntil.Deleted(goodPlace +
    // GoodsListFromServerUntil.Pagenumber * 24);
    // }
    // }
    // }
    // 触发战斗
    // public void chanceFight(String robotID) {
    // // 获取人物信息
    // LoginResult roleInfo = ImageMixDeal.userimg.getLoginResult();
    // // 战斗
    // FightingForesee fightingForesee = new FightingForesee();
    // fightingForesee.setRobotid(robotID);
    // if (roleInfo.getTeamInfo() != null && !roleInfo.getTeamInfo().equals(""))
    // {
    // fightingForesee.setYidui(roleInfo.getTeamInfo());
    // } else {
    // fightingForesee.setYidui(roleInfo.getRolename());
    // }
    // try {
    // fightingForesee.setMaxlvl(Creeps.maxGrade());
    // if (fightingForesee.getMaxlvl() < 60) {
    // fightingForesee.setMaxlvl(60);
    // }
    // fightingForesee.setType(1);
    // roleInfo.getPlayer_Paths().clear();
    // String sendMes =
    // Agreement.FightingForeseeAgreement(GsonUtil.getGsonUtil().getgson().toJson(fightingForesee));
    // SendMessageUntil.toServer(sendMes);
    // } catch (Exception e) {
    // // TODO: handle exception
    // e.printStackTrace();
    // }
    // }
}
