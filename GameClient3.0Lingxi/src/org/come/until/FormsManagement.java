package org.come.until;

import org.cbg.frame.TraslationCommodityJFrame;
import org.cbg.frame.TrslationMainJframe;
import org.come.Frame.*;
import org.come.Jpanel.GGJpanel;
import org.come.Jpanel.GameJpanel;
import org.come.consume.ConsumeTipJframe;
import org.come.feixingqi.FeixingJframe;
import org.come.feixingqi.FeixingSkillJframe;
import org.come.huluwa.HuaLianJframe;
import org.come.huluwa.SyntheticGourdDollJframe;
import org.come.jicun.DepositListJframe;
import org.come.model.InternalForm;
import org.come.qiandao.QianDaoJframe;
import org.come.shaung.Change_shuangJframe;
import org.come.starcard.JframeSoulBackMain;
import org.come.starcard.JframeStarCardMain;
import org.come.starcard.JframeStarTransferMain;
import org.come.strength.JframeStrengthMain;
import org.come.summonequip.JframeCashRewardsMain;
import org.come.summonequip.JframeHelpMain;
import org.come.summonequip.JframeReclaimSkillMain;
import org.come.summonequip.JframeSummonEquipMain;
import org.come.tianti.EventSelectionJframe;
import org.come.tianti.LadderJframe;
import org.come.tianti.LadderLotteryJframe;
import org.come.worldmap.TestWorldMapJframe;
import org.come.worldmap.TestscitymapJframe;
import org.come.xingpan.JframeXingBackMain;
import org.come.xingpan.JframeXingCardMain;
import org.come.xingpan.XingBoxJframe;
import org.come.xingpan.XingTipJframe;
import org.come.xinyuan.SkillMainFrame5;
import org.come.zdlh.ZdlhJframe;
import org.dh.GoodsExchangeJframe;
import org.gemstone.panel.GemstoneOperationMainFrame;
import org.lottery.frame.LotteryIntegralMainJframe;
import org.lottery.frame.LotteryMainFrame;
import org.skill.frame.LXiulianMainFrame;
import org.skill.frame.SkillMainFrame;
import org.skill.frame.SkillPromoteMainFrame;
import org.soaring.panel.SoaringMainFrame;
import org.wing.panel.WingMainFrame;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 新窗体管理 0层地图层 1层用户操作层(目前代码01合并为同一窗体) 2层窗体层 3层特权层 存在3层
 * 3层以下监听失效（目前思路将内置一个半透明窗体来屏蔽监听） 4层消息层(顶在最上面无操作)
 * 
 * @author Administrator
 */
public class FormsManagement {

    // 初始化窗体
    private static List<InternalForm> Forms = new ArrayList<InternalForm>();
    private static Map<Integer, Integer> map = new HashMap<>();
    private static Cursor cursor = Toolkit.getDefaultToolkit().createCustomCursor(new ImageIcon("").getImage(),
            new Point(), null);
    static {
        getInternalForm(0);
        getInternalForm(6);
        // getInternalForm(31);
    }
    // 特权层遮罩
    private static InternalForm Privilege;

    private static InternalForm getPrivilege() {
        if (Privilege == null) {
            Privilege = new InternalForm(-1, new FormMaskJFrame(), -1);
        }
        return Privilege;
    }

    /**
     * 获取窗体
     */
    public static JInternalFrame getframe(int bh) {
        return getInternalForm(bh).getFrame();
    }

    /**
     * 显示窗体
     */
    public static void showForm(int bh) {
        InternalForm form = getInternalForm(bh);
        System.out.println("显示窗体编号:"+bh);
        Switchinglevel(form);
        ZhuFrame.getZhuJpanel().getSendMes().requestFocus();
    }

    /** 隐藏窗体 */
    public static void HideForm(int bh) {
        //提示框优化
        if(bh==46){
            MsgJframe.getJframe().getJapnel().setImgZoom(null);
        }
        InternalForm form = getInternalForm2(bh);
        if (form != null && form.HideForm()) {
            HidePrivilege();
        }
    }

    /** 删除窗体 */
    public static void disposeForm(int bh) {
        InternalForm form = getInternalForm(bh);
        GameJpanel.getGameJpanel().remove(form.getFrame());
        form.getFrame().dispose();
        Forms.remove(form);
        map.clear();
        for (int i = Forms.size() - 1; i >= 0; i--) {
            map.put(Forms.get(i).getFormid(), i);
        }
        if (form.getFormlvl() == 3 || form.getFormlvl() == 6) {
            HidePrivilege();
        }
        form = null;
    }

    /** 置顶窗体 */
    public static void Switchinglevel(int bh) {
        InternalForm form = getInternalForm2(bh);
        if (form != null) {
            Switchinglevel(form);
        }
    }

    public static void Switchinglevel(InternalForm form) {
        if (form.getFormlvl() == 3 || form.getFormlvl() == 6) {
            InternalForm pForm = getPrivilege();
            ((FormMaskJFrame) pForm.getFrame()).change(ScrenceUntil.ChatFram_X + ScrenceUntil.Screen_x,
                    ScrenceUntil.Screen_y);
            GameJpanel.getGameJpanel().add(pForm.getFrame(), 1);
            pForm.getFrame().setVisible(true);
        }
        GameJpanel.getGameJpanel().add(form.getFrame(), 1);
        form.getFrame().setVisible(true);
    }

    /**
     * 窗体临时升层
     */
    public static void upgradForm(int bh) {
        getInternalForm(bh).setFormlvl(6);
        showForm(bh);
    }

    /**
     * 特权层隐藏处理
     */
    public static void HidePrivilege() {
        getPrivilege().HideForm();
    }

    /** 获取指定窗体编号 */
    public static InternalForm getInternalForm(int bh) {
        Integer num = map.get(bh);
        if (num != null) {
            return Forms.get(num);
        }
        // 加载指定窗体
        InternalForm form = FormLoad(bh);
        form.getFrame().setCursor(cursor);
        Forms.add(form);
        map.put(form.getFormid(), Forms.size() - 1);
//        if (form.getFormlvl() == 3 || form.getFormlvl() == 4) {
//            Switchinglevel(form);
//        }
        return form;
    }

    /** 获取指定窗体编号 不加载 */
    public static InternalForm getInternalForm2(int bh) {
        Integer num = map.get(bh);
        if (num != null) {
            return Forms.get(num);
        }
        return null;
    }

    /** 获取显示的指定窗体编号 不加载 */
    public static InternalForm getInternalForm3(int bh) {
        Integer num = map.get(bh);
        if (num != null) {
            InternalForm form = Forms.get(num);
            if (form.getFrame().isVisible()) {
                return form;
            }
        }
        return null;
    }

    /** 修改制定编号窗体的隐藏和显示 */
    public static void HiddenDisplay(int formsid) {
        // TODO Auto-generated method stub
        if (getInternalForm(formsid).getFrame().isVisible()) {
            HideForm(formsid);
        } else {
            showForm(formsid);
        }
    }

    public static InternalForm FormLoad(int bh) {
        InternalForm form = null;
        try {
            switch (bh) {
            case 0:
                //TODO 人物状态窗口
                form = jframe0();
                break;
            case 1:
                //TODO 小孩窗口
                form = jframe1();
                break;
            case 2:
                //TODO 物品栏/道具栏窗口
                form = jframe2();
                break;
            case 3:
                //TODO 任务窗口
                form = jframe3();
                break;
            case 4:
                //TODO 好友列表
                form = jframe4();
                break;
            case 5:
                //TODO 伙伴竞技主面板
                form = jframe5();
                break;
            case 6:
                //TODO 召唤兽界面
                form = jframe6();
                break;
            case 7:
                //TODO 坐骑界面
                form = jframe7();
                break;
            case 8:
                //TODO 角色抗性面板
                form = jframe8();
                break;
            case 9:
                //TODO 擂主赛积分排行榜
                form = jframe9();
                break;
            case 10:
                //TODO 称谓面板
                form = jframe10();
                break;
            case 11:
                //TODO 炼化弹窗
                form = jframe11();
                break;
            case 12:
                //todo 给予弹窗
                form = jframe12();
                break;
            case 13:
                //todo 组队窗口
                form = jframe13();
                break;
            case 14:
                //todo 交易窗口
                form = jframe14();
                break;
            case 15:
                //todo 交易摆摊窗口
                form = jframe15();
                break;
            case 16:
                //todo 摆摊物品窗口
                form = jframe16();
                break;
            case 17:
                form = jframe17();
                break;
            case 18://todo 技能面板窗口
                form = jframe18();
                break;
            case 19:
                form = jframe19();
                break;
            case 20:
                form = jframe20();
                break;
            case 21:
                form = jframe21();
                break;
            case 22:
                //todo 打开小地图
                form = jframe22();
                break;
            case 23:
                form = jframe23();
                break;
            case 24:
                form = jframe24();
                break;
            case 25:
                form = jframe25();
                break;
            case 26:
                form = jframe26();
                break;
            case 27:
                form = jframe27();
                break;
            case 28:
                form = jframe28();
                break;
            case 29:
                form = jframe29();
                break;
            case 30:
                form = jframe30();
                break;
            case 31:
                form = jframe31();
                break;
            case 32:
                form = jframe32();
                break;
            case 33:
                form = jframe33();
                break;
            case 34:
                form = jframe34();
                break;
            case 35:
                form = jframe35();
                break;
            case 36:
                form = jframe36();
                break;
            case 37:
                form = jframe37();
                break;
            case 38:
                //todo 形象面板
                form = jframe38();
                break;
            case 39:
                //todo 商城面板
                form = jframe39();
                break;
            case 40:
                form = jframe40();
                break;
            case 41:
                //todo 我想转换种族
                form = jframe41();
                break;
            case 42:
                form = jframe42();
                break;
            case 43:
                //todo 灵宝面板
                form = jframe43();
                break;
            case 44:
                form = jframe44();
                break;
            case 45:
                form = jframe45();
                break;
            case 46:
                form = jframe46();
                break;
            case 47:
                form = jframe47();
                break;
            case 48:
                form = jframe48();
                break;
            case 49:
                form = jframe49();
                break;
            case 50:
                //todo 系统设置弹窗
                form = jframe50();
                break;
            case 51:
                form = jframe51();
                break;
            case 52:
                form = jframe52();
                break;
            case 53:
            	//TODO 帮派选择抗性弹出
            	 form = jframe53();
            	 break;
            case 54:
                form = jframe54();
                break;
            case 55:
                form = jframe55();
                break;
            case 56:
                form = jframe56();
                break;
            case 57:
                form = jframe57();
                break;
            case 58://todo 召唤兽抗性面板
                form = jframe58();
                break;
            case 59:
                form = jframe59();
                break;
            case 60:
                form = jframe60();
                break;
            case 61:
                form = jframe61();
                break;
            case 62:
                form = jframe62();
                break;
            case 63:
                form = jframe63();
                break;
            case 64:
                form = jframe64();
                break;
            case 65:
                form = jframe65();
                break;
            case 66:
                form = jframe66();
                break;
            case 67:
                form = jframe67();
                break;
            case 68:
                form = jframe68();
                break;
            case 69:
                form = jframe69();
                break;
            case 70:
                form = jframe70();
                break;
            case 71:
                form = jframe71();
                break;
            case 72:
                form = jframe72();
                break;
            case 73:
                form = jframe73();
                break;
            case 74:
                form = jframe74();
                break;
            case 75:
                form = jframe75();
                break;
            case 76:
                form = jframe76();
                break;
            case 77:
                form = jframe77();
                break;
            case 78:
                form = jframe78();
                break;
            case 79:
                form = jframe79();
                break;
            case 80:
                form = jframe80();
                break;
            case 81:
                form = jframe81();
                break;
            case 82:
                //todo 技能面板
                form = jframe82();
                break;
            case 83:
                form = jframe83();
                break;
            case 84:
                form = jframe84();
                break;
            case 85:
                form = jframe85();
                break;
            case 86:
                form = jframe86();//todo 打开翅膀面板
                break;
            case 87:
                form = jframe87();
                break;
            case 88:
                form = jframe88();//todo 奖 积分兑换界面
                break;
            case 89:
                form = jframe89();
                break;
            case 90:
                //todo 新物品兑换
                form = jframe90();
                break;
            case 91:
                form = jframe91();
                break;
            case 92:
                form = jframe92();
                break;
            case 93:
                form = jframe93();
                break;
            case 94:
                form = jframe94();
                break;
            case 95:
                form = jframe95();
                break;
            case 96:
                form = jframe96();
                break;
            case 97:
                form = jframe97();
                break;
            case 98:
                form = jframe98();
                break;
            case 99:
                form = jframe99();
                break;
            case 100:
                form = jframe100();
                break;
            case 101:
                form = jframe101();
                break;
            case 102:
                form = jframe102();
                break;
            case 103:
                form = jframe103();
                break;
            case 104:
                form = jframe104();
                break;
            case 105:
                form = jframe105();
                break;
            case 106:
                form = jframe106();
                break;
            case 107:
                form = jframe107();
                break;
            case 108:
                form = jframe108();
                break;
            case 109:
                form = jframe109();
                break;
            case 110:
                form = jframe110();
                break;
            case 111:
                form = jframe111();
                break;
            case 112:
            	//TODO 帮派捐钱弹出
                form = jframe112();
                break;
            case 113:
            	//TODO 首冲礼包面板
                form = jframe113();
                break;
            case 114:
            	//TODO 礼包切换主页
                form = jframe114();
                break;
            case 120:
            	//TODO 双属性
                form = jframe120();
                break;
            case 121:
                //TODO 星盤弹出
                form = jframe121();
                break;
            case 122:
                //TODO 星魂弹出
                form = jframe122();
                break;
            case 125:
                //TODO q签到弹出
                form = jframe125();
                break;
            case 126:
                //TODO 星盘弹窗新
                form = jframe126();
                break;
            case 127:
                //TODO 星盘提示框
                form = jframe127();
                break;
            case 128:
                //TODO 记录战斗消耗
                form = jframe128();
                break;
            case 401:
                //TODO 飞行器界面
                form = jframe401();
                break;
            case 600:
            	//TODO 帮派捐钱弹出
                form = jframe600();
                break;
            case 601:
            	//TODO 灵犀弹出
                form = jframe601();
                break;
            case 602:
            	//TODO 灵犀修炼弹出
                form = jframe602();
                break;
            case 603:
            	//TODO 兑换物品弹出
                form = jframe603();
                break;
            case 604:
                //TODO 天梯
                form = jframe604();
                break;
            case 605:
                //TODO 赛事弹窗
                form = jframe605();
                break;
            case 606:
                //TODO 天梯抽奖
                form = jframe606();
                break;
            case 607://TODO 心猿
                form = jframe607();
                break;
            case  691://自动炼化
                form = jframe691();
                break;
            case 701:
                //TODO 化莲 葫芦娃
                form = jframe701();
                break;
            case 702:
                //TODO 合成葫芦小金刚 葫芦娃
                form = jframe702();
                break;
            case 811:
               //TODO 点歌系统弹出
//               form = jframe811();
               break;
             case 812:
                 //TODO 属性转移313611232
                form = jframe812();
                 break;
             case 909:
                 //TODO 世界地图
                form = jframe909();
                 break;
             case 910:
                 //TODO 世界地图
                form = jframe910();
                 break;
             case 911:
                 //TODO 飞行器技能修炼面板
                form = jframe911();
                 break;//TODO 批量使用物品小窗口
             case 912:
                form = jframe912();
                 break;
             case 913://召唤兽寄存
                form = jframe913();
                 break;
            default:
                break;
            }

        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return form;
    }

    private static InternalForm jframe114() {
        return new InternalForm(114, new QieHuanJframe(), 2);
    }

    private static InternalForm jframe113() {
        return new InternalForm(113, new VIPShopJframe(), 2);
    }

    public static InternalForm jframe913() {
        return new InternalForm(913, new DepositListJframe(), 2);
    }

    //批量使用物品
    private static InternalForm jframe912() {
        return new InternalForm(912, new BatchUseGoodsJframe(), 4);
    }

    //心猿
    public static InternalForm jframe607() throws Exception {
        return new InternalForm(607, new SkillMainFrame5(), 2);
    }

    //自动炼化
    private static InternalForm jframe691() {
        return new InternalForm(691, new ZdlhJframe(), 2);
    }
    private static InternalForm jframe911() throws Exception{
        return new InternalForm(911, new FeixingSkillJframe(), 2);
    }

    //双属性
    private static InternalForm jframe120() throws Exception{
        return new InternalForm(120, new Change_shuangJframe(), 2);
    }

    private static InternalForm jframe909() throws IOException {
        return new InternalForm(909, new TestWorldMapJframe(), 2);//世界地图
    }

    private static InternalForm jframe910() throws IOException {
        return new InternalForm(910, new TestscitymapJframe(), 2);//世界地图
    }
    // 获取对应的窗体
    public static InternalForm jframe0() throws Exception {
        return new InternalForm(0, new Teststatejframe(), 2);
    }
    public static InternalForm jframe1() throws Exception {
        return new InternalForm(1, new TestChildJframe(), 2);
    }
    public static InternalForm jframe2() throws Exception {
        return new InternalForm(2, new TestpackJframe(), 2);
    }
    public static InternalForm jframe3() throws Exception {
        return new InternalForm(3, new TesttaskJframe(), 2);
    }
    public static InternalForm jframe4() throws Exception {
        return new InternalForm(4, new TestfriendlistJframe(), 2);
    }
    public static InternalForm jframe5() throws Exception {
        return new InternalForm(5, new PartnerArenaJframe(), 2);
    }
    public static InternalForm jframe6() throws Exception {
        return new InternalForm(6, new TestPetJframe(), 2);
    }
    public static InternalForm jframe7() throws Exception {
        return new InternalForm(7, new MountJframe(), 2);
    }
    public static InternalForm jframe8() throws Exception {
        return new InternalForm(8, new RoleResistanceJframe(), 2);
    }
    public static InternalForm jframe9() throws Exception {
        return new InternalForm(9, new DuelBoardJframe(), 2);
    }
    public static InternalForm jframe10() throws Exception {
        return new InternalForm(10, new Change_titleJframe(), 2);
    }
    public static InternalForm jframe11() throws Exception {
        return new InternalForm(11, new NewRefiningJframe(), 2);
    }

    public static InternalForm jframe12() throws Exception {
        return new InternalForm(12, new GiveJframe(), 2);
    }

    public static InternalForm jframe13() throws Exception {
        return new InternalForm(13, new TeamJframe(), 2);
    }

    public static InternalForm jframe14() throws Exception {
        return new InternalForm(14, new TransJframe(), 2);
    }

    public static InternalForm jframe15() throws Exception {
        return new InternalForm(15, new TradeJframe(), 2);
    }

    public static InternalForm jframe16() throws Exception {
        return new InternalForm(16, new BoothBoxJframe(), 2);
    }

    public static InternalForm jframe17() throws Exception {
        return new InternalForm(17, new AlchemyJframe(), 2);
    }

    public static InternalForm jframe18() throws Exception {
        return new InternalForm(18, new PetSkillsJframe(), 2);
    }

    public static InternalForm jframe19() throws Exception {
        return new InternalForm(19, new TeamPostMessageJframe(), 2);
    }

    public static InternalForm jframe20() throws Exception {
        return new InternalForm(20, new MountSkillsJframe(), 2);
    }

    public static InternalForm jframe21() throws Exception {
        return new InternalForm(21, new ChangePasswordJframe(), 2);
    }

    public static InternalForm jframe22() throws Exception {
        return new InternalForm(22, new TestsmallmapJframe(), 2);
    }

    public static InternalForm jframe23() throws Exception {
        return new InternalForm(23, new ShoppingBuyJframe(), 2);
    }

    public static InternalForm jframe24() throws Exception {
        return new InternalForm(24, new GoodsMsgJframe(), 4);
    }

    public static InternalForm jframe25() throws Exception {
        return new InternalForm(25, new CreatBangJframe(), 2);
    }

    public static InternalForm jframe26() throws Exception {
        return new InternalForm(26, new ForgeJframe(), 2);
    }

    public static InternalForm jframe27() throws Exception {
        return new InternalForm(27, new NPCJfram(), 2);
    }

    public static InternalForm jframe28() throws Exception {
        return new InternalForm(28, new JoinBangJframe(), 2);
    }

    public static InternalForm jframe29() throws Exception {
        return new InternalForm(29, new PawnJfram(), 2);
    }

    public static InternalForm jframe30() throws Exception {
        return new InternalForm(30, new TeamApplyJframe(), 2);
    }

    public static InternalForm jframe31() throws Exception {
        return new InternalForm(31, new TeamCreateJframe(), 2);
    }

    public static InternalForm jframe32() throws Exception {
        return new InternalForm(32, new SetPassJfram(), 2);
    }

    public static InternalForm jframe33() throws Exception {
        return new InternalForm(33, new UnLockJframe(), 2);
    }

    public static InternalForm jframe34() throws Exception {
        return new InternalForm(34, new SkillMsgJframe(), 2);
    }

    public static InternalForm jframe35() throws Exception {
        return new InternalForm(35, new StallBuyJframe(), 2);
    }

    public static InternalForm jframe36() throws Exception {
        return new InternalForm(36, new SummoningCompoundJframe(), 2);
    }

    public static InternalForm jframe37() throws Exception {
        return new InternalForm(37, new ApointJframe(), 2);
    }

    public static InternalForm jframe38() throws Exception {
        return new InternalForm(38, new ImageDressJframe(), 2);
    }

    public static InternalForm jframe39() throws Exception {
        return new InternalForm(39, new TaobaoCourtMainJframe(), 2);
    }

    public static InternalForm jframe40() throws Exception {
        return new InternalForm(40, new ActivityJframe(), 2);
    }

    public static InternalForm jframe41() throws Exception {
        return new InternalForm(41, new RaceChangeMainJframe(), 2);
    }

    public static InternalForm jframe42() throws Exception {
        return new InternalForm(42, new PetsMsgJframe(230), 4);
    }

    public static InternalForm jframe43() throws Exception {
        return new InternalForm(43, new LingbaoJframe(), 2);
    }

    public static InternalForm jframe44() throws Exception {
        return new InternalForm(44, new GoodDetailedJframe(), 2);
    }

    public static InternalForm jframe45() throws Exception {
        return new InternalForm(45, new LingMsgJframe(), 4);
    }

    public static InternalForm jframe46() throws Exception {
        return new InternalForm(46, new MsgJframe(), 4);
    }

    public static InternalForm jframe47() throws Exception {
        return new InternalForm(47, new NedanJframe(), 2);
    }

    public static InternalForm jframe48() throws Exception {
        return new InternalForm(48, new FactionMainJframe(), 2);
    }

    public static InternalForm jframe49() throws Exception {
        return new InternalForm(49, new FactionDetailsJframe(), 2);
    }

    public static InternalForm jframe50() throws Exception {
        return new InternalForm(50, new TestSetupJframe(), 2);
    }

    public static InternalForm jframe51() throws Exception {
        return new InternalForm(51, new TryOntxJframe(), 2);
    }

    public static InternalForm jframe52() throws Exception {
        return new InternalForm(52, new SmallExpressionJframe(), 2);
    }
    //TODO 帮派捐钱抗性功能
     public static InternalForm jframe53() throws Exception {
     return new InternalForm(53, new GangsGuardJframe(), 2);
     }

    public static InternalForm jframe54() throws Exception {
        return new InternalForm(54, new FactionAngelJframe(), 2);
    }

    public static InternalForm jframe55() throws Exception {
        return new InternalForm(55, new TakeBackPawnGoodsJframe(), 2);
    }

    public static InternalForm jframe56() throws Exception {
        return new InternalForm(56, new FriendChatMessageJframe(), 2);
    }

    public static InternalForm jframe57() throws Exception {
        return new InternalForm(57, new Insideforms(57, new GGJpanel(), 125, 80), 4);
    }

    public static InternalForm jframe58() throws Exception {
        return new InternalForm(58, new RolePetResistanceJframe(), 2);
    }

    public static InternalForm jframe59() throws Exception {
        return new InternalForm(59, new RewardHallJframe(), 2);
    }

    public static InternalForm jframe60() throws Exception {
        return new InternalForm(60, new RankingListJframe(), 2);
    }

    public static InternalForm jframe61() throws Exception {
        return new InternalForm(61, new WorkshopRefiningJframe(), 2);
    }

    public static InternalForm jframe62() throws Exception {
        return new InternalForm(62, new SupportListJframe(), 2);
    }

    public static InternalForm jframe63() throws Exception {
        return new InternalForm(63, new ExchangeValueJframe(), 2);
    }

    public static InternalForm jframe64() throws Exception {
        return new InternalForm(64, new CollectionJadeJframe(), 2);
    }

    public static InternalForm jframe65() throws Exception {
        return new InternalForm(65, new AlreadyRecordedJframe(), 2);
    }

    public static InternalForm jframe66() throws Exception {
        return new InternalForm(66, new PalacePKJframe(), 2);
    }

    public static InternalForm jframe67() throws Exception {
        return new InternalForm(67, new PetEquipmentJframe(), 2);
    }

    public static InternalForm jframe68() throws Exception {
        return new InternalForm(68, new RookieGuideJframe(), 2);
    }

    public static InternalForm jframe69() throws Exception {
        return new InternalForm(69, new AntiPluginJframe(), 2);
    }

    public static InternalForm jframe70() throws Exception {
        return new InternalForm(70, new RuneOperateJframe(), 2);
    }

    public static InternalForm jframe71() throws Exception {
        return new InternalForm(71, new QuackGameJframe(), 2);
    }

    public static InternalForm jframe72() throws Exception {
        return new InternalForm(72, new PlayRulesJframe(), 2);
    }

    public static InternalForm jframe73() throws Exception {
        return new InternalForm(73, new ExchangeAwardJframe(), 2);
    }

    public static InternalForm jframe74() throws Exception {
        return new InternalForm(74, new SuitBaptizeJframe(), 2);
    }

    public static InternalForm jframe75() throws Exception {
        return new InternalForm(75, new AddFriendJframe(), 2);
    }

    public static InternalForm jframe76() throws Exception {
        return new InternalForm(76, new FriendMsgJframe(), 2);
    }

    public static InternalForm jframe77() throws Exception {
        return new InternalForm(77, new RoleMsgJframe(), 2);
    }

    public static InternalForm jframe78() throws Exception {
        return new InternalForm(78, new TrslationMainJframe(), 2);
    }

    public static InternalForm jframe79() throws Exception {
        return new InternalForm(79, new TraslationCommodityJFrame(), 2);
    }

    public static InternalForm jframe80() throws Exception {
        return new InternalForm(80, new PartnerArenaWarJframe(), 2);
    }

    public static InternalForm jframe81() throws Exception {
        return new InternalForm(81, new SoaringMainFrame(), 2);
    }

    public static InternalForm jframe82() throws Exception {
        return new InternalForm(82, new SkillMainFrame(), 2);
    }

    public static InternalForm jframe83() throws Exception {
        return new InternalForm(83, new SkillPromoteMainFrame(), 2);
    }

    public static InternalForm jframe84() throws Exception {
        return new InternalForm(84, new GemMakeFrame(), 2);
    }

    public static InternalForm jframe85() throws Exception {
        return new InternalForm(85, new GemstoneOperationMainFrame(), 2);
    }

    public static InternalForm jframe86() throws Exception {
        return new InternalForm(86, new WingMainFrame(), 2);
    }

    public static InternalForm jframe87() throws Exception {
        return new InternalForm(87, new LotteryMainFrame(), 2);
    }

    public static InternalForm jframe88() throws Exception {
        return new InternalForm(88, new LotteryIntegralMainJframe(), 2);
    }

    public static InternalForm jframe89() throws Exception {
        return new InternalForm(89, new SeventyTwoChangesJframe(), 2);
    }

//    public static InternalForm jframe90() throws Exception {
//        return new InternalForm(90, new JframeDailyMain(), 2);
//    }
    //新物品兑换
    public static InternalForm jframe90() throws Exception {
        return new InternalForm(90, new GoodsExchangeJframe(), 2);
    }

    public static InternalForm jframe91() throws Exception {
        return new InternalForm(91, new JframeSummonEquipMain(), 2);
    }

    public static InternalForm jframe92() throws Exception {
        return new InternalForm(92, new JframeCashRewardsMain(), 2);
    }

    public static InternalForm jframe93() throws Exception {
        return new InternalForm(93, new JframeHelpMain(), 2);
    }

    public static InternalForm jframe94() throws Exception {
        return new InternalForm(94, new JframeReclaimSkillMain(), 2);
    }

    public static InternalForm jframe95() throws Exception {
        return new InternalForm(95, new JframeStarCardMain(), 2);
    }

    public static InternalForm jframe96() throws Exception {
        return new InternalForm(96, new JframeSoulBackMain(), 2);
    }

    public static InternalForm jframe97() throws Exception {
        return new InternalForm(97, new JframeStarTransferMain(), 2);
    }

    public static InternalForm jframe98() throws Exception {
        return new InternalForm(98, new JframeStrengthMain(), 2);
    }

    public static InternalForm jframe99() throws Exception {
        return new InternalForm(99, new IphoneVerifyFrame(), 2);
    }

    public static InternalForm jframe100() throws Exception {
        return new InternalForm(100, new EverydayRechargeJframe(), 2);
    }

    public static InternalForm jframe101() throws Exception {
        return new InternalForm(101, new ContinuousRechargeJframe(), 2);
    }

    public static InternalForm jframe102() throws Exception {
        return new InternalForm(102, new EveryDayOddsJframe(), 2);
    }

    public static InternalForm jframe103() throws Exception {
        return new InternalForm(103, new ImpactGradeJframe(), 2);
    }

    public static InternalForm jframe104() throws Exception {
        return new InternalForm(104, new OptionsJframe(), 3);
    }

    public static InternalForm jframe105() throws Exception {
        return new InternalForm(105, new PartnerJframe(), 2);
    }

    public static InternalForm jframe106() throws Exception {
        return new InternalForm(106, new FactionAngelPracticeJframe(), 2);
    }

    public static InternalForm jframe107() throws Exception {
        return new InternalForm(107, new PartnerArenaExchangeJframe(), 2);
    }
    public static InternalForm jframe108() throws Exception {
        return new InternalForm(108, new TeamArenaMainJframe(), 2);
    }
    public static InternalForm jframe109() throws Exception {
        return new InternalForm(109, new TrueFeedbackMainJframe(), 2);
    }
    public static InternalForm jframe110() throws Exception {
        return new InternalForm(110, new TrueFeedbackAwardJframe(), 2);
    }
    public static InternalForm jframe111() throws Exception {
        return new InternalForm(111, new DreamlandTrialMainJframe(), 2);
    }
    public static InternalForm jframe112() throws Exception {
        return new InternalForm(112, new DonationsJfram(), 2);
    }
    private static InternalForm jframe401()throws Exception {
        return new InternalForm(401, new FeixingJframe(), 2);
    }
    public static InternalForm jframe600() throws Exception {
        return new InternalForm(600, new FindDropJfram(), 2);
    }
    public static InternalForm jframe601() throws Exception {
        return new InternalForm(601, new PetLxJframe(), 2);
    }
    
    public static InternalForm jframe602() throws Exception {
        return new InternalForm(602, new LXiulianMainFrame(), 2);
    }
    public static InternalForm jframe603() throws Exception {
        return new InternalForm(603, new GoodsCompoundJframe(), 2);
    }

    public static InternalForm jframe122() throws Exception {
        return new InternalForm(122,  new JframeXingCardMain(), 2);
    }
    public static InternalForm jframe121() throws Exception {
        return new InternalForm(121,  new JframeXingBackMain(), 2);
    }
    //属性转移313611232
    private static InternalForm jframe812() throws Exception{
        return new InternalForm(812, new ShuxingzhuanyiJframe(), 2);
    }
    //签到 313611232
    public static InternalForm jframe125() throws Exception {
        return new InternalForm(125, new QianDaoJframe(), 2);
    }
//    private static InternalForm jframe811() throws Exception {
//        return new InternalForm(811, new MusicJframe(), 2);
//    }
    public static InternalForm jframe604() throws Exception {//天梯
    return new InternalForm(604, new LadderJframe(), 2);
}

    public static InternalForm jframe605() throws Exception {//赛事选择框子
        return new InternalForm(605, new EventSelectionJframe(), 2);
    }
    public static InternalForm jframe606() throws Exception {//赛事选择框子
        return new InternalForm(606, new LadderLotteryJframe(), 2);
    }

    //星盘弹窗新
    public static InternalForm jframe126() throws Exception {
        return new InternalForm(126, new XingBoxJframe(), 2);
    }
    //星盘提示框
    public static InternalForm jframe127() throws Exception {
        return new InternalForm(127, new XingTipJframe(), 2);
    }
    //葫芦娃
    public static InternalForm jframe701() throws Exception {//化莲
        return new InternalForm(701, new HuaLianJframe(), 2);
    }
    //葫芦娃
    public static InternalForm jframe702() throws Exception {//合成葫芦小金刚
        return new InternalForm(702, new SyntheticGourdDollJframe(), 2);
    }

    //记录战斗消耗
    public static InternalForm jframe128() throws Exception {
        return new InternalForm(128, new ConsumeTipJframe(), 2);
    }
}
