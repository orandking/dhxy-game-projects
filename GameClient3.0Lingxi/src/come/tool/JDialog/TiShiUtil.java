package come.tool.JDialog;

import org.come.huluwa.HuaLianJDialog;
import org.come.xinyuan.ChengShengJDialog;
import org.come.xinyuan.DuiXinYuanJDialog;
import org.come.xinyuan.XiXinYuanJDialog;

import java.util.HashMap;
import java.util.Map;

public class TiShiUtil {
    // 灵宝抗性转换
    public static String lingkang = "lingkang";
    // 开启灵宝技能格子
    public static String lingskill = "lingskill";
    // 关闭灵宝符石格子
    public static String lingfushi = "lingfushi";
    // 灵宝突破
    public static String lingtupo = "lingtupo";
    // 删除灵宝技能
    public static String SkillDiscatd = "SkillDiscatd";
    // 灵宝丢弃
    public static String lingDiscatd = "lingDiscatd";
    // 物品丢弃
    public static String GoodDiscatd = "GoodDiscatd";
    // 全部丢弃
    public static String ClearAllGood = "ClearAllGood";
    // 踢出帮派
    public static String KickOut = "KickOut";
    // 退位让贤
    public static String Abdication = "Abdication";
    // 脱离帮派
    public static String BreakAway = "BreakAway";
    // 删除召唤兽技能
    public static String DeleteSkill = "DeleteSkill";
    // 拆卸宝石
    public static String GemOff = "GemOff";
    // 天演策洗点
    public static String washPoint = "washPoint";
    // 交易
    public static String trans = "trans";
    // 星卡
    public static String starCard = "starCard";
    // 星卡取出与存入
    public static String starCardDeposit = "starCardDeposit";
    // 召唤兽放生
    public static String Release = "Release";
    // 孩子抚养
    public static String childRearing = "ChildRearing";
    // 伙伴激活
    public static String PalKey = "PalKey";
    // 确认框
    public static String confirm = "confirm";
    // 开启灵犀格
    public static String OpenLingXi = "openlingxi";
    // 灵犀洗点
    public static String XiLingXi = "xilingxi";
    // 一件回收绑玉
    public static String HuiShouAllGood = "HuiShouAllGood";
    // 删除角色 313611232
    public static String ShanchuRole = "ShanchuRole";

    // 藏宝阁购买确认
    public static String CBGBuy = "CBGBuy";
    //法门 313611232
    public static String FmReset = "FmReset";
    //心猿
    public static String DuiXinYuan = "duixinyuan";
    public static String XiXinYuan = "xixinyuan";
    public static String Chengsheng = "chengsheng";
    //冲突技能提示
    public static String ChongTuSkill = "chongtuskill";
    // 删除召唤兽启灵技能
    public static String DeleteQlSkill = "DeleteQlSkill";
    // 化莲确认 //葫芦娃
    public static String huaLian = "hl";
    public static Map<String, TiShiChuLi> tishiMap = new HashMap<>();
    static {
        tishiMap.put(lingtupo, new LingTupoJDialog());
        tishiMap.put(lingskill, new LingSkillJDialog());
        tishiMap.put(lingfushi, new LingFuShiJDialog());
        tishiMap.put(GoodDiscatd, new GoodDiscatdJDialog());
        tishiMap.put(ClearAllGood, new ClearAllGoodJDialog());
        tishiMap.put(KickOut, new KickOutJDialog());
        tishiMap.put(Abdication, new AbdicationJDialog());
        tishiMap.put(BreakAway, new BreakAwayJDialog());
        tishiMap.put(lingkang, new LingKangJDialog());
        tishiMap.put(lingDiscatd, new LingDiscatdJDialog());
        tishiMap.put(SkillDiscatd, new SkillDiscatdJDialog());
        tishiMap.put(DeleteSkill, new DeleteSkillJDialog());
        tishiMap.put(GemOff, new GemOffJDialog());
        tishiMap.put(washPoint, new washPointJDialog());
        tishiMap.put(trans, new TransJDialog());
        tishiMap.put(starCard, new StarCardJDialog());
        tishiMap.put(starCardDeposit, new StarCardDepositJDialog());
        tishiMap.put(Release, new ReleaseJDialog());//飞行器
        tishiMap.put(childRearing, new ChildRearingJDialog());
        tishiMap.put(PalKey, new PalKeyJDialog());
        tishiMap.put(confirm, new ConfirmDialog());
        tishiMap.put(CBGBuy, new CBGBuyJDialog());
        tishiMap.put(OpenLingXi, new OpenLxJDialog());
        tishiMap.put(XiLingXi, new XiLxJDialog());
        tishiMap.put(HuiShouAllGood, new HuiShouAllGoodJDialog());
        tishiMap.put(ShanchuRole, new ShanchuRoleJDialog());
        tishiMap.put(FmReset, new FmResetDialog());
        tishiMap.put(DeleteQlSkill, new DeleteQlSkillJDialog());
        //心猿
        tishiMap.put(DuiXinYuan, new DuiXinYuanJDialog());
        tishiMap.put(XiXinYuan, new XiXinYuanJDialog());
        tishiMap.put(Chengsheng, new ChengShengJDialog());
        //冲突技能提示
        tishiMap.put(ChongTuSkill,new ChongTuJDialog());
        //葫芦娃
        tishiMap.put(huaLian, new HuaLianJDialog());
    }

}
