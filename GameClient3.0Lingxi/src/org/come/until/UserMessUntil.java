package org.come.until;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

import com.tool.ModerateTask.TaskGuide;
import org.come.Jpanel.TestPetJpanel;
import org.come.bean.AllACard;
import org.come.bean.AllAchieve;
import org.come.bean.AllActive;
import org.come.bean.AllBabyResult;
import org.come.bean.AllBbuy;
import org.come.bean.AllColorScheme;
import org.come.bean.AllDoorBean;
import org.come.bean.AllEventModelBean;
import org.come.bean.AllGuide;
import org.come.bean.AllMapBean;
import org.come.bean.AllNpcBean;
import org.come.bean.AllPal;
import org.come.bean.AllSuit;
import org.come.bean.AllTalent;
import org.come.bean.AllTitleBean;
import org.come.bean.AllTx;
import org.come.bean.BabyResult;
import org.come.bean.Bbuy;
import org.come.bean.ColorScheme;
import org.come.bean.GoodsBean;
import org.come.bean.NpcInfoBean;
import org.come.bean.NpcShopBean;
import org.come.bean.RobotsBean;
import org.come.bean.RoleExpBean;
import org.come.bean.RoleSuitBean;
import org.come.bean.RoleTxBean;
import org.come.bean.Skill;
import org.come.bean.SkillBean;
import org.come.bean.Talent;
import org.come.entity.Baby;
import org.come.entity.Friendtable;
import org.come.entity.Goodstable;
import org.come.entity.RewardHall;
import org.come.entity.RoleSummoning;
import org.come.model.*;
import org.come.socket.DownLoadTxt;

import com.tool.ModerateTask.AllTask;
import com.tool.ModerateTask.TaskData;
import com.tool.ModerateTask.TaskSet;
import org.dh.GoodsExchange;
import org.dh.allGoodsExchange;

public class UserMessUntil {
    // 赏功堂的物品信息
    private static List<RewardHall> RewardHallArr = new ArrayList<RewardHall>();
    // 返回的角色好友列表
    private static List<Friendtable> friendtables = new ArrayList<>();
    // 召唤兽信息list
    private static List<RoleSummoning> petListTable = new ArrayList<RoleSummoning>();
    // 选中的召唤兽信息
    private static RoleSummoning ChosePetMes;
    // 所拥有的宝宝list
    private static List<Baby> MyListBaby;
    // 收到好友聊天的陌生好友名字存储
    private static String chatFriendName;
    // 初始化地图信息 0
    private static AllMapBean allmapbean;
    // npc商店信息 2
    private static NpcShopBean npcshop;
    // 召唤兽和人物升级经验信息 3
    private static RoleExpBean petAndPlayerExp;
    // 在线商城物品 4
    private static List<Eshop> eshops;
    // 设置技能信息 6
    private static SkillBean skillBean;
    // 孩子结局信息 7
    private static AllBabyResult allBabyResult;
    // 物品表 15
    private static GoodsBean goodsBean;
    // 怪物队伍表 17
    private static RobotsBean robotBean;
    // npc表 20
    private static AllNpcBean allNpcBean;
    // 传送门表 21
    private static AllDoorBean allDoorBean;
    // 回收表 23
    private static AllBbuy allBbuy;
    // 天资表 24
    private static AllTalent allTalent;
    // 颜色配置 25
    private static AllColorScheme allColorScheme;
    // 特效表 26
    private static AllTx allTx;
    // 套装表
    public static AllSuit allSuit;
    // 新手引导表
    public static AllGuide allGuide;
    // 天演策表
    public static Map<String, String> allTYC;
    // 七十二变卡
    private static AllACard allACard;
    // 称谓
    private static AllTitleBean allTitle;
    // 任务类型
    private static AllEventModelBean allEvent;
    // 任务表
    private static AllTask allTask;
    // 伙伴表
    private static AllPal allPal;
    // 召唤兽合成表
    private static allPetExchange allPetExchange;
    // 活动表
    private static AllActive allActive;
    //竞技称谓表
    private static AllAchieve allAchieve;
    //心猿
    public static Map<String, String> allLX;

    //任务指引
    private static ConcurrentHashMap<String,  List<TaskGuide>> allTaskGuide;

    public static String getLX(String type) {
        return getAllLX().get(type);
    }

    public static Map<String, String> getAllLX() {
        if (allLX == null) {
            DownLoadTxt.getDownLoadTxt().initMes("lx.txt");
        }
        return allLX;
    }
    public static void setAllLX(Map<String, String> allLX) {
        UserMessUntil.allLX = allLX;
    }
    // 物品兑换
    private static allItemExchange allItemExchange;

    // 新物品兑换
    private static allGoodsExchange allGoodsExchange;
    //新物品兑换
    public static allGoodsExchange getAllGoodsExchange() {
        if (allGoodsExchange == null) {
            DownLoadTxt.getDownLoadTxt().initMes("goodsExchange.txt");
        }
        return allGoodsExchange;
    }
    //新物品兑换
    public static GoodsExchange getGoodsExchange(Integer eid) {
        return getAllGoodsExchange().getAllGoodsExchange().get(eid);
    }
    //新物品兑换
    public static void setAllGoodsExchange(allGoodsExchange allGoodsExchange) {
        UserMessUntil.allGoodsExchange = allGoodsExchange;
    }
    /**
     * 根据名字获取当前技能属性
     * 
     * @param tmp
     */
    public static Skill getskill1(String tmp) {
        Iterator<String> iter = UserMessUntil.getSkillBean().getSkillMap().keySet().iterator();
        while (iter.hasNext()) {
            String key = iter.next();
            if (UserMessUntil.getSkillBean().getSkillMap().get(key).getSkillname().equals(tmp)) {
                return UserMessUntil.getSkillBean().getSkillMap().get(key);
            }
        }
        return null;
    }

    public static String getChatFriendName() {
        return chatFriendName;
    }

    public static void setChatFriendName(String chatFriendName) {
        UserMessUntil.chatFriendName = chatFriendName;
    }

    public static RoleExpBean getPetAndPlayerExp() {
        return petAndPlayerExp;
    }

    public static RoleSummoning getChosePetMes() {
        return ChosePetMes;
    }

    public static Skill getSkillId(String id) {
        return getSkillBean().getSkillMap().get(id);
    }

    public static SkillBean getSkillBean() {
        if (skillBean == null) {
            DownLoadTxt.getDownLoadTxt().initMes("skill.txt");
        }
        return skillBean;
    }

    public static void setChosePetMes(RoleSummoning chosePetMes) {
        ChosePetMes = chosePetMes;
        TestPetJpanel.part = null;
    }

    public static List<Eshop> getEshops() {
        if (eshops == null) {
            DownLoadTxt.getDownLoadTxt().initMes("eshop.txt");
        }
        return eshops;
    }

    public static void setEshops(List<Eshop> eshops) {
        UserMessUntil.eshops = eshops;
    }

    public static AllMapBean getAllmapbean() {
        if (allmapbean == null) {
            DownLoadTxt.getDownLoadTxt().initMes("map.txt");
        }
        return allmapbean;
    }

    public static void setAllmapbean(AllMapBean allmapbean) {
        UserMessUntil.allmapbean = allmapbean;
    }

    public static NpcShopBean getNpcshop() {
        if (npcshop == null) {
            DownLoadTxt.getDownLoadTxt().initMes("npcshop.txt");
        }
        return npcshop;
    }

    public static void setNpcshop(NpcShopBean npcshop) {
        UserMessUntil.npcshop = npcshop;
    }

    public static RoleExpBean getExp() {
        if (petAndPlayerExp == null) {
            DownLoadTxt.getDownLoadTxt().initMes("exp.txt");
        }
        return petAndPlayerExp;
    }

    public static void setPetAndPlayerExp(RoleExpBean petAndPlayerExp) {
        UserMessUntil.petAndPlayerExp = petAndPlayerExp;
    }

    public static List<Friendtable> getFriendtables() {
        return friendtables;
    }

    public static void setFriendtables(List<Friendtable> friendtables) {
        UserMessUntil.friendtables = friendtables;
    }

    public static List<RoleSummoning> getPetListTable() {
        return petListTable;
    }

    public static RoleSummoning getPetRgid(BigDecimal rgid) {
    	if (rgid == null) {
    		return petListTable.size()>0?petListTable.get(0):null;
    	}
        for (int i = 0; i < petListTable.size(); i++) {
            if (petListTable.get(i).getSid().compareTo(rgid) == 0) {
                return petListTable.get(i);
            }
        }
        return null;
    }

    public static void setPetListTable(List<RoleSummoning> petListTable) {
        UserMessUntil.petListTable = petListTable;
    }

    public static Baby getbaby(BigDecimal babyid) {
        if (MyListBaby == null)
            return null;
        if (babyid == null)
            return null;
        for (int i = MyListBaby.size() - 1; i >= 0; i--) {
            if (MyListBaby.get(i).getBabyid().compareTo(babyid) == 0)
                return MyListBaby.get(i);
        }
        return null;
    }

    public static List<Baby> getMyListBaby() {
        return MyListBaby;
    }

    public static void setMyListBaby(List<Baby> myListBaby) {
        MyListBaby = myListBaby;
    }

    public static GoodsBean getGoodsBean() {
        if (goodsBean == null) {
            DownLoadTxt.getDownLoadTxt().initMes("goods.txt");
        }
        return goodsBean;
    }
    
    /**  ------------------------------------------------
     * 测试代码  
     * @author gl
     * 20210521
     */
    //TODO 输出物品信息
    
//    public static void main(String[] args) {
//    	Map<BigDecimal, Goodstable> map = getGoodsBean().getAllGoodsMap();
//
//
//    	Map<BigDecimal, Goodstable> sortMap = new TreeMap<BigDecimal, Goodstable>(
//			new Comparator<BigDecimal>(){
//		    	@Override
//		    	public int compare(BigDecimal str1, BigDecimal str2) {
//		    		return str1.compareTo(str2);
//		    	}
//			}
//		);
//    	sortMap.putAll(map);
//
//
//    	sortMap.forEach((key, value) -> {
//    		if(key.compareTo(new BigDecimal(745)) == 0) {
//    			System.out.println(1111);
//    		}
//
//    		if(key.compareTo(new BigDecimal(10080)) == 0) {
//    			System.out.println(1111);
//    		}
//            System.out.println(key + "-" + value.getGoodsname() + "-");
//        });
//	}

    /** --------------------------------------------**/
    
    public static Goodstable getgoodstable(BigDecimal bigDecimal) {
        getGoodsBean();
        return goodsBean.getAllGoodsMap().get(bigDecimal);
    }

    public static void setGoodsBean(GoodsBean goodsBean) {
        UserMessUntil.goodsBean = goodsBean;
    }

    public static void setSkillBean(SkillBean skillBean) {
        UserMessUntil.skillBean = skillBean;
    }

    public static RobotsBean getRobotBean() {
        if (robotBean == null) {
            DownLoadTxt.getDownLoadTxt().initMes("robots.txt");
        }
        return robotBean;
    }

    public static Robots getRobot(String type) {
        getRobotBean();
        return robotBean.getRobotsMap().get(type);
    }

    public static void setRobotBean(RobotsBean robotBean) {
        UserMessUntil.robotBean = robotBean;
    }

    // public static SghostpointBean getSghostpointBean() {
    // if (sghostpointBean == null) {
    // DownLoadTxt.getDownLoadTxt().initMes("sgpoint.txt");
    // }
    //
    // return sghostpointBean;
    // }
    //
    // public static List<Sghostpoint> getSghostpoint(String type) {
    // getSghostpointBean();
    // return sghostpointBean.getMonsterTask().get(type);
    // }
    //
    // public static void setSghostpointBean(SghostpointBean sghostpointBean) {
    // UserMessUntil.sghostpointBean = sghostpointBean;
    // }

    public static NpcInfoBean getnpc(String type) {
        getAllNpcBean();
        return allNpcBean.getAllNpcInfo().get(type);
    }

    public static AllNpcBean getAllNpcBean() {
        if (allNpcBean == null) {
            DownLoadTxt.getDownLoadTxt().initMes("npc.txt");
        }
        return allNpcBean;
    }

    public static void setAllNpcBean(AllNpcBean allNpcBean) {
        UserMessUntil.allNpcBean = allNpcBean;
    }

    public static Door getDoor(String type) {
        getAllDoorBean();
        return allDoorBean.getAlldoor().get(type);
    }

    public static AllDoorBean getAllDoorBean() {
        if (allDoorBean == null) {
            DownLoadTxt.getDownLoadTxt().initMes("door.txt");
        }
        return allDoorBean;
    }

    public static void setAllDoorBean(AllDoorBean allDoorBean) {
        UserMessUntil.allDoorBean = allDoorBean;
    }

    /** 物品id获取 */
    public static Bbuy getBbuy(BigDecimal goodsid) {
        getAllBbuy();
        return allBbuy.getAllbbuy().get(goodsid.intValue());
    }

    public static AllBbuy getAllBbuy() {
        if (allBbuy == null) {
            DownLoadTxt.getDownLoadTxt().initMes("bbuy.txt");
        }
        return allBbuy;
    }

    public static void setAllBbuy(AllBbuy allBbuy) {
        UserMessUntil.allBbuy = allBbuy;
    }

    /** 天资获取 */
    public static Talent getTalent(int id) {
        getAllTalent();
        return allTalent.getAllTalent().get(id);
    }

    public static AllTalent getAllTalent() {
        if (allTalent == null) {
            DownLoadTxt.getDownLoadTxt().initMes("talent.txt");
        }
        return allTalent;
    }

    public static void setAllTalent(AllTalent allTalent) {
        UserMessUntil.allTalent = allTalent;
    }

    /** 变色代码获取 */
    public static ColorScheme getColor(int id) {
        getAllColorScheme();
        return allColorScheme.getAllMap().get(id);
    }

    /** 变色代码获取 */
    public static ColorScheme getColor(String color) {
        getAllColorScheme();
        for (ColorScheme value : allColorScheme.getAllMap().values()) {
            if (value.getName().equals(color)) {
                return value;
            }
        }
        return null;
    }

    /** 随机变色方案 */
    public static ColorScheme getColors(int type) {
        getAllColorScheme();
        List<Integer> a = new ArrayList<>();
        for (ColorScheme value : allColorScheme.getAllMap().values()) {
            if (value.getZid() == 0 || value.getZid() == type)
                a.add(value.getId());
        }
        if (a.size() == 0)
            return null;
        return allColorScheme.getAllMap().get(a.get(Util.random.nextInt(a.size())));
    }

    public static AllColorScheme getAllColorScheme() {
        if (allColorScheme == null) {
            DownLoadTxt.getDownLoadTxt().initMes("color.txt");
        }
        return allColorScheme;
    }

    public static void setAllColorScheme(AllColorScheme allColorScheme) {
        UserMessUntil.allColorScheme = allColorScheme;
    }

    // 根据结局名称获取结局
    public static BabyResult getBabyResult(String name) {
        getAllBabyResult();
        for (int i = allBabyResult.getAllBabyResults().size() - 1; i >= 0; i--) {
            BabyResult babyResult = allBabyResult.getAllBabyResults().get(i);
            if (babyResult.getNan().equals(name)) {
                return babyResult;
            } else if (babyResult.getNv().equals(name)) {
                return babyResult;
            }
        }
        return allBabyResult.getAllBabyResults().get(0);
    }

    public static AllBabyResult getAllBabyResult() {
        if (allBabyResult == null) {
            DownLoadTxt.getDownLoadTxt().initMes("babyresult.txt");
        }
        return allBabyResult;
    }

    public static void setAllBabyResult(AllBabyResult allBabyResult) {
        UserMessUntil.allBabyResult = allBabyResult;
    }

    public static List<RewardHall> getRewardHallArr() {
        return RewardHallArr;
    }

    public static void setRewardHallArr(List<RewardHall> rewardHallArr) {
        RewardHallArr = rewardHallArr;
    }

    public static AllSuit getAllSuit() {
        if (allSuit == null) {
            DownLoadTxt.getDownLoadTxt().initMes("suit.txt");
        }
        return allSuit;
    }

    public static RoleSuitBean getSuit(int suid) {
        getAllSuit();
        return allSuit.getRolesuit().get(suid);
    }

    public static void setAllSuit(AllSuit allSuit) {
        UserMessUntil.allSuit = allSuit;
    }

    public static AllGuide getAllGuide() {
        if (allGuide == null) {
            DownLoadTxt.getDownLoadTxt().initMes("guide.txt");
        }
        return allGuide;
    }

    public static void setAllGuide(AllGuide allGuide) {
        UserMessUntil.allGuide = allGuide;
    }

    public static RoleTxBean getTxBean(int id) {
        getAllTx();
        return allTx.getTxmap().get(id);
    }

    public static AllTx getAllTx() {
        if (allTx == null) {
            DownLoadTxt.getDownLoadTxt().initMes("tx.txt");
        }
        return allTx;
    }

    public static void setAllTx(AllTx allTx) {
        UserMessUntil.allTx = allTx;
    }

    public static String getTYC(String type) {
        return getAllTYC().get(type);
    }

    public static Map<String, String> getAllTYC() {
        if (allTYC == null) {
            DownLoadTxt.getDownLoadTxt().initMes("tyc.txt");
        }
        return allTYC;
    }

    public static void setAllTYC(Map<String, String> allTYC) {
        UserMessUntil.allTYC = allTYC;
    }

    public static aCard getACard(int id) {
        return getaCardMap().get(id);
    }

    public static Map<Integer, aCard> getaCardMap() {
        if (allACard == null) {
            DownLoadTxt.getDownLoadTxt().initMes("acard.txt");
        }
        return allACard.getaMap();
    }

    public static void setAllACard(AllACard allACard) {
        UserMessUntil.allACard = allACard;
    }

    public static Title getTitle(String titleName) {
        return getAllTitle().getTitleMap().get(titleName);
    }

    public static AllTitleBean getAllTitle() {
        if (allTitle == null) {
            DownLoadTxt.getDownLoadTxt().initMes("title.txt");
        }
        return allTitle;
    }

    public static void setAllTitle(AllTitleBean allTitle) {
        UserMessUntil.allTitle = allTitle;
    }

    public static AllEventModelBean getAllEventMap() {
        if (allEvent == null) {
            DownLoadTxt.getDownLoadTxt().initMes("event.txt");
        }
        return allEvent;
    }

    public static EventModel getEventModel(Integer gId) {
        return getAllEventMap().getAllEventModelMap().get(gId);
    }

    public static void setAllEvent(AllEventModelBean allEvent) {
        UserMessUntil.allEvent = allEvent;
    }

    public static TaskData getTaskData(int taskId) {
        if (allTask == null) {
            DownLoadTxt.getDownLoadTxt().initMes("task.txt");
        }
        return allTask.getAllTaskData().get(taskId);
    }

    public static TaskSet getTaskSet(int taskSetId) {
        if (allTask == null) {
            DownLoadTxt.getDownLoadTxt().initMes("task.txt");
        }
        return allTask.getAllTaskSet().get(taskSetId);
    }

    public static AllTask getAllTask() {
        if (allTask == null) {
            DownLoadTxt.getDownLoadTxt().initMes("task.txt");
        }
        return allTask;
    }

    public static void setAllTask(AllTask allTask) {
        UserMessUntil.allTask = allTask;
    }

    public static PalData getPalData(int id) {
        return getAllPal().getAllPalData().get(id);
    }

    public static AllPal getAllPal() {
        if (allPal == null) {
            DownLoadTxt.getDownLoadTxt().initMes("pal.txt");
        }
        return allPal;
    }

    public static void setAllPal(AllPal allPal) {
        UserMessUntil.allPal = allPal;
    }

    public static allPetExchange getAllPetExchange() {
        if (allPetExchange == null) {
            DownLoadTxt.getDownLoadTxt().initMes("petExchange.txt");
            // allPetExchange = new allPetExchange();
        }
        return allPetExchange;
    }



    /** 根据兑换id获取合成的召唤兽 */
    public static petExchange getPetExchange(Integer eid) {
        return getAllPetExchange().getAllPetExchange().get(eid);
    }

    public static void setAllPetExchange(allPetExchange allPetExchange) {
        UserMessUntil.allPetExchange = allPetExchange;
    }

    public static AllActive getAllActive() {
        if (allActive == null) {
            DownLoadTxt.getDownLoadTxt().initMes("active.txt");
        }
        return allActive;
    }

    public static void setAllActive(AllActive allActive) {
        UserMessUntil.allActive = allActive;
    }

    public static AllAchieve getAllAchieve() {
        if(allAchieve == null){
            DownLoadTxt.getDownLoadTxt().initMes("achieve.txt");
        }
        return allAchieve;
    }

    public static void setAllAchieve(AllAchieve allAchieve) {
        UserMessUntil.allAchieve = allAchieve;
    }

    public static allItemExchange getAllItemExchange() {
        if (allItemExchange == null) {
            DownLoadTxt.getDownLoadTxt().initMes("itemExchange.txt");
        }
        return allItemExchange;
    }
    public static ItemExchange getItemExchange(int parseInt) {
        return getAllItemExchange().getAllItemExchange().get(parseInt);
    }
    public static void setAllItemExchange(allItemExchange allItemExchange) {
        UserMessUntil.allItemExchange = allItemExchange;
    }

//召唤兽寄存
// 寄存召唤兽信息list
    private static List<RoleSummoning> depositPetListTable = new ArrayList<>();
    public static List<RoleSummoning> getDepositPetListTable() {
        return depositPetListTable;
    }

    public static void setDepositPetListTable(List<RoleSummoning> depositPetListTable) {
        UserMessUntil.depositPetListTable = depositPetListTable;
    }

    //任务指引
    public static ConcurrentHashMap<String,  List<TaskGuide>> getAllTaskGuide() {
        if(allTaskGuide == null){
            DownLoadTxt.getDownLoadTxt().initMes("taskGuide.txt");
        }
        return allTaskGuide;
    }

    public static void setAllTaskGuide(ConcurrentHashMap<String,  List<TaskGuide>> allTaskGuide) {
        UserMessUntil.allTaskGuide = allTaskGuide;
    }
}
