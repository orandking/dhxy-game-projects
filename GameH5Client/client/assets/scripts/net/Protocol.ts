/**
 * 协议常量定义 — 从服务端 AgreementUtil.java 移植
 * 所有协议头（action code）统一定义在此处
 */
export class Protocol {
  // ==================== 登录注册 ====================
  static readonly LOGIN = 'login';
  static readonly REGISTER = 'register';
  static readonly CREATE_ROLE = 'createrole';
  static readonly DELETE_ROLE = 'deleteRole';
  static readonly ENTER_GAME = 'enterGame';
  static readonly INTO_GAME = 'intogame';
  static readonly ACCOUNT_LOGIN = 'ACCOUNT_LOGIN';
  static readonly GET_AREA = 'GETAREA';
  static readonly RET_AREA = 'RETAREA';
  static readonly UID_AND_QID_FOR_ROLE = 'UidAndQidForRole';

  // 登录结果
  static readonly LOGIN_SUCCESS = 'loginsuccess';
  static readonly LOGIN_ERROR = 'loginerror';
  static readonly LOGIN_INLINE = 'inlinelogin';
  static readonly REGISTER_SUCCESS = 'rigistersuccess';
  static readonly REGISTER_ERROR = 'rigistererror';
  static readonly CREATE_SUCCESS = 'createsuccess';
  static readonly CREATE_ERROR = 'createerror';

  // ==================== 角色系统 ====================
  static readonly ROLE_CHANGE = 'rolechange';
  static readonly ROLE_LEVEL_UP = 'rolelevelup';
  static readonly CHANGE_ROLE_NAME = 'changerolename';
  static readonly ROLE_SYSTEM = 'roleSystem';
  static readonly ROLE_PRIVATE = 'rolePrivate';
  static readonly ROLE_SHOW = 'upRoleShow';

  // ==================== 移动/地图 ====================
  static readonly MOVE = 'move';
  static readonly CHANGE_MAP = 'changemap';
  static readonly FIND_WAY = 'findway';

  // ==================== 聊天 ====================
  static readonly CHAT = 'chat';
  static readonly FRIEND_CHAT = 'friendchat';
  static readonly ADD_FRIEND = 'addfriend';
  static readonly DELETE_FRIEND = 'deletefriend';
  static readonly FRIEND = 'friend';
  static readonly SEARCH_CHAT_BY_ID = 'searcahChatRoleId';
  static readonly SEARCH_CHAT_BY_NAME = 'searcahChatRoleName';
  static readonly SEARCH_CHAT_RECORD = 'searchChatRecorde';

  // ==================== 战斗 ====================
  static readonly FIGHT_ROUND = 'fig1';          // 战斗回合角色出招
  static readonly FIGHT_FORESEE = 'fig2';        // 战斗预知
  static readonly FIGHT_ROUND_END = 'fig4';      // 战斗回合结束
  static readonly FIGHT_ROUND_DEAL = 'fig5';     // 战斗回合处理结果
  static readonly FIGHT_END = 'fig6';            // 战斗结束
  static readonly BATTLE_STATE = 'fig7';         // 战斗状态
  static readonly FIGHT_QL = 'fig8';             // 获取战斗抗性
  static readonly BATTLE_CONNECTION = 'battleconnection'; // 战斗重连

  // ==================== 背包/物品 ====================
  static readonly PACK_CHANGE = 'packchange';
  static readonly PACK_LOCK = 'packlock';
  static readonly PACK_GIFT = 'packgift';
  static readonly PACK_RECORD = '1';
  static readonly ADD_GOOD = 'addgood';
  static readonly GIVE = 'give';
  static readonly DROP = 'drop';

  // 物品使用
  static readonly USER = 'user';           // 人物物品使用
  static readonly USER_PET = 'userpet';    // 召唤兽物品使用
  static readonly USER_MOUNT = 'usermount'; // 坐骑物品使用
  static readonly USER_LING = 'userling';  // 灵宝物品使用
  static readonly USER_BABY = 'userbaby';  // 宝宝物品使用
  static readonly USER_CARD = 'usercard';  // 卡片物品使用
  static readonly USER_PAL = 'userpal';    // 伙伴物品使用

  // ==================== 召唤兽 ====================
  static readonly PET = 'pet';
  static readonly PET_INFO = 'petinfo';
  static readonly PET_CHANGE = 'petchange';
  static readonly PET_RELEASE = 'petrelease';
  static readonly SUMMON_PET = 'summonpet';
  static readonly PET_ALCHEMY = 'petalchemy';
  static readonly SUMMONPET = 'Summonpet';

  // ==================== 坐骑 ====================
  static readonly MOUNT = 'mount';
  static readonly MOUNT_GET = 'mountget';
  static readonly MOUNT_CARRY = 'mountcarry';
  static readonly MOUNT_RELEASE = 'mountrelease';
  static readonly ADD_MOUNT_SKILL = 'addmountskill';
  static readonly MISS_MOUNT_SKILL = 'missmountskill';
  static readonly CHANGE_MOUNT_VALUE = 'changemountvalue';

  // ==================== 帮派 ====================
  static readonly GANG_CREATE = 'gangcreate';
  static readonly GANG_APPLY = 'gangapply';
  static readonly GANG_RETREAT = 'gangretreat';
  static readonly GANG_SHOT = 'gangshot';
  static readonly GANG_AGREE = 'gangagree';
  static readonly GANG_REFUSE = 'gangrefuse';
  static readonly GANG_APPOINT = 'gangappoint';
  static readonly GANG_CHANGE = 'gangchange';
  static readonly INTO_GANG = 'intogang';
  static readonly GANG_LIST = 'ganglist';
  static readonly GIVE_MONEY = 'givemoney';
  static readonly GANG_BATTLE = 'gangbattle';
  static readonly GANG_MONITOR = 'gangmonitor';

  // ==================== NPC/商店 ====================
  static readonly NPC = 'npc';
  static readonly NPC_DIALOG = 'npcdialog';
  static readonly NPC_CURE = 'npccure';
  static readonly NPC_COMPOSE = 'npccompose';
  static readonly SHOP = 'shop';
  static readonly NBUY = 'nbuy';
  static readonly SHOP_PRICE = 'shopPrice';

  // ==================== 摆摊 ====================
  static readonly STALL = 'stall';
  static readonly STALL_GET = 'stallget';
  static readonly STALL_BUY = 'stallbuy';
  static readonly STALL_STATE = 'stallstate';

  // ==================== 藏宝阁 ====================
  static readonly CBG_SHELF = 'CBGShelf';
  static readonly CBG_SEARCH1 = 'CBGSearch1';
  static readonly CBG_SEARCH2 = 'CBGSearch2';
  static readonly CBG_SEARCH3 = 'CBGSearch3';
  static readonly CBG_SEARCH4 = 'CBGSearch4';
  static readonly CBG_SEARCH5 = 'CBGSearch5';
  static readonly CBG_SEARCH6 = 'CBGSearch6';
  static readonly CBG_SEARCH7 = 'CBGSearch7';
  static readonly CBG_GOOD = 'CBGGood';
  static readonly CBG_COLLECT = 'CBGCollect';
  static readonly CBG_MES = 'CBGMes';
  static readonly CBG_BUY = 'CBGBuy';
  static readonly CBG_BACK = 'CBGBack';

  // ==================== 交易 ====================
  static readonly TRANS_STATE = 'TransState';
  static readonly TRANS_GOOD = 'TransGood';

  // ==================== 组队 ====================
  static readonly ENLIST = 'enlist';
  static readonly TEAM1 = 'team1';   // 创建队伍
  static readonly TEAM2 = 'team2';   // 申请加队
  static readonly TEAM3 = 'team3';   // 队伍信息
  static readonly TEAM4 = 'team4';   // 队伍状态
  static readonly TEAM5 = 'team5';   // 队伍操作
  static readonly TEAM6 = 'team6';   // 申请列表

  // ==================== 任务 ====================
  static readonly TASK_N = 'taskN';
  static readonly GET_THE_TASK = 'getthetask';
  static readonly GIVE_UP_TASK = 'giveupthetask';

  // ==================== 副本 ====================
  static readonly SCENE = 'scene';
  static readonly HJSL = 'hjsl';

  // ==================== 称谓 ====================
  static readonly TITLE_LIST = 'titlelist';
  static readonly TITLE_CHANGE = 'titlechange';

  // ==================== 结婚/宝宝 ====================
  static readonly MARRY = 'marry';
  static readonly UNMARRY = 'unmarry';
  static readonly MAKE_LOVE = 'makelove';
  static readonly BABY = 'baby';
  static readonly BABY_BORN = 'babyborn';
  static readonly BABY_CUSTODY = 'babycustoday';
  static readonly UPDATE_BABY = 'updababy';

  // ==================== 典当 ====================
  static readonly PAWN = 'pawn';
  static readonly RETRIEVE = 'retrieve';

  // ==================== 排行榜 ====================
  static readonly RANKING_LIST = 'pankinglist';

  // ==================== 系统 ====================
  static readonly PROMPT = 'prompt';
  static readonly MIDDLE = 'middle';
  static readonly CONFIRM = 'confirm';
  static readonly TIP = 'tip';
  static readonly PONG = 'pong';
  static readonly VERSION = 'version';
  static readonly ZERO_POINT = 'zeropoint';
  static readonly SERVER_STOP = 'serverstop';
  static readonly ACCOUNT_STOP = 'accountstop';
  static readonly MONITOR = 'Monitor';

  // ==================== 充值/VIP ====================
  static readonly APPLY_PAY = 'applypay';
  static readonly GET_VIP_GRADE_PACK = 'Getvipgradepack';
  static readonly VIP_GRADE_SURE = 'Vipgradesure';
  static readonly PAY_DAY_GRADE_PAY = 'Paydaygradepay';
  static readonly PAY_DAY_GRADE_SURE = 'Paydaygradesure';
  static readonly DAY_FOR_WEEK_GET = 'Dayforweekgradeget';
  static readonly DAY_FOR_WEEK_SURE = 'Dayforweekgradesure';
  static readonly DAY_FOR_ONE_GET = 'Dayforoneget';
  static readonly DAY_FOR_ONE_SURE = 'Dayforonesure';
  static readonly CHONG_JI_PACK_GET = 'chongjipackget';
  static readonly CHONG_JI_PACK_SURE = 'Chongjipacksure';
  static readonly CHONG_JI_PACK_OPEN = 'Chongjipackopen';

  // ==================== 其他 ====================
  static readonly DRAWN_ITEMS = 'drawnitems';
  static readonly EXCHANGE_GOODS = 'exchangegoods';
  static readonly SUIT_OPERATE = 'suitoperate';
  static readonly EXTRA_TTR_OPER = 'extrattroper';
  static readonly FIND_DROP = 'findDrop';
  static readonly GET_EGG = 'getEgg';
  static readonly LING_XI = 'lingxi';
  static readonly RICH_M = 'richm';
  static readonly ONE_ARENA = 'oneArena';
  static readonly TEAM_ARENA = 'teamArena';
  static readonly LABOR = 'labor';
  static readonly VICON = 'vicon';

  // 明文协议（不加密）
  static readonly UNENCRYPTED = new Set([
    Protocol.FIGHT_ROUND,
    Protocol.FIGHT_ROUND_END,
    Protocol.BATTLE_STATE,
    Protocol.MOVE,
  ]);
}
