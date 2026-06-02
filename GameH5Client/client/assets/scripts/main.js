    const PROTOCOL = {
      LOGIN: 'login', ACCOUNT_LOGIN: 'ACCOUNT_LOGIN', REGISTER: 'register', LOGIN_SUCCESS: 'loginsuccess', LOGIN_ERROR: 'loginerror', LOGIN_INLINE: 'inlinelogin',
      REGISTER_SUCCESS: 'rigistersuccess', REGISTER_ERROR: 'rigistererror', GET_AREA: 'GETAREA', RET_AREA: 'RETAREA',
      UID_AND_QID_FOR_ROLE: 'UidAndQidForRole', CREATE_ROLE: 'createrole', CREATE_SUCCESS: 'createsuccess', CREATE_ERROR: 'createerror',
      ENTER_GAME: 'enterGame', INTO_GAME: 'intogame', VERSION: 'version', PROMPT: 'prompt', TIP: 'tip', CHAT: 'chat', MOVE: 'move', CHANGE_MAP: 'changemap', NPC_DIALOG: 'npcdialog', USER_RETREAT: 'userretreat', MONSTER_REFRESH: 'monsterrefresh', BATTLE_CONNECTION: 'battleconnection', FIGHT_FORESEE: 'fig2', FIGHT_STATUS: 'fig7', FIGHT_ACTION: 'fig1', FIGHT_ROUND_DEAL: 'fig5', FIGHT_ROUND_END: 'fig4', FIGHT_END: 'fig6'
    };

    const DEFAULT_ROLE_SKIN = '400507';
    const DEFAULT_NPC_SKIN = '400589';
    const DEFAULT_MONSTER_SKIN = '300043';
    const DEFAULT_ROLE_HEAD = '/assets/img/head/20001.png';
    const DEFAULT_PET_HEAD = '/assets/img/head/bsk1.png';
    const ROLE_SKIN_BY_SPECIES = {
      '20001': '200010',
      '20002': '200020',
      '20004': '200040',
      '21006': '210060',
      '22001': '220010',
      '23001': '230010',
    };
    const STATIC_TCP_SKINS = new Set(Object.values(ROLE_SKIN_BY_SPECIES));
    const DEFAULT_LAN_HOST = '127.0.0.1';
    const DEFAULT_PROXY_PORT = 9000;
    const DEFAULT_GAME_PORT = 7100;
    const PC_STAGE_WIDTH = 800;
    const PC_STAGE_HEIGHT = 600;
    const LOCALHOST_NAMES = new Set(['', 'localhost', '127.0.0.1', '::1']);
    const SHOP_BUY_ACTION = 'nbuy';
    const NPC_SHOP_BALANCE_TYPES = new Set(['1106', '515', '605']);
    const invalidTcpAssets = new Set();
    const roleAppearance = window.DHXY_ROLE_APPEARANCE || null;
    const developerModeApi = window.DHXY_DEVELOPER_MODE || null;
    const DEVELOPER_FALLBACK_IDS = [
      'inventoryProtocolFallback',
      'roleProtocolFallback',
      'companionProtocolFallback',
      'taskProtocolFallback',
      'npcWindowProtocolFallback',
      'socialProtocolFallback',
      'gangProtocolFallback',
      'tradeProtocolFallback',
      'shopProtocolFallback',
      'qbChild',
      'qbPk',
    ];
    const PC_QUICKBAR_SPRITES = {
      qbChild: '/assets/gameclient-img/xy2uiimg/55_png.button.btn_15.png',
      qbBag: '/assets/gameclient-img/xy2uiimg/53_jpg.button.btn_pack.jpg',
      qbTeam: '/assets/gameclient-img/xy2uiimg/33_jpg.button.btn_team.jpg',
      qbPk: '/assets/gameclient-img/xy2uiimg/16_jpg.button.btn_attack.jpg',
      qbGive: '/assets/gameclient-img/xy2uiimg/15_jpg.button.btn_give.jpg',
      qbTrade: '/assets/gameclient-img/xy2uiimg/20_jpg.button.btn_business.jpg',
      qbPet: '/assets/gameclient-img/xy2uiimg/14_jpg.button.btn_pet.jpg',
      qbQuest: '/assets/gameclient-img/xy2uiimg/7_jpg.button.btn_task.jpg',
      qbFriend: '/assets/gameclient-img/xy2uiimg/13_jpg.button.btn_friend.jpg',
      qbGang: '/assets/gameclient-img/xy2uiimg/19_jpg.button.btn_league.jpg',
      qbRegression: '/assets/gameclient-img/xy2uiimg/18_jpg.button.btn_sys.jpg',
    };
    const audioState = { context: null, enabled: true, unlocked: false };
    const tcpSpriteState = {
      action: 'stand',
      direction: 0,
      frame: 0,
      lastTick: 0,
      interval: 120,
      meta: new Map(),
    };

    const localAreas = [
      { RA_ID: '100', RA_NAME: '本地1区', RE_NAME: '天界', ip: runtimeLanHost(), port: 7100, dowPort: '8083' },
      { RA_ID: '101', RA_NAME: '本地2区', RE_NAME: '天界', ip: runtimeLanHost(), port: 7101, dowPort: '8084' }
    ];
    const species = [
      ['逍遥生', '20001'], ['剑侠客', '20002'], ['飞燕女', '20004'], ['狐美人', '21006'], ['神天兵', '22001'], ['祭剑魂', '23001'], ['沧浪君', '24001']
    ];
    const SPECIES_PROFILE = {
      '20001': { race: '人族', style: '均衡', desc: '控制与生存兼顾' },
      '20002': { race: '人族', style: '近战', desc: '出手直接，适合主角位' },
      '20004': { race: '人族', style: '灵巧', desc: '速度与控制路线' },
      '21006': { race: '魔族', style: '爆发', desc: '节奏快，偏进攻' },
      '22001': { race: '仙族', style: '法术', desc: '群体输出与法术路线' },
      '23001': { race: '鬼族', style: '辅助', desc: '恢复、牵制和续航' },
      '24001': { race: '龙族', style: '力量', desc: '物理压制路线' },
    };

    let ws = null;
    let selectedArea = null;
    let selectedRole = null;
    let pendingLogin = null;
    let serverReady = false;
    let loginState = { userId: '', areaId: '', flag: '', username: '', password: '' };
    let roles = [];
    let gameData = null;
    const panelState = { role: {}, items: [], pets: [], mounts: [], skills: [], friends: [], team: [], gang: [], trade: [], shop: [], raw: {}, refineCandidates: [], protocolMessages: [] };
    const protocolCatalog = [
      { action: 'login', title: '账号登录', group: '账号/角色', dir: 'C->S', status: '已对接', template: () => ({ username: loginState.username || $('loginUser').value.trim(), password: loginState.password || $('loginPwd').value, userpwd: loginState.password || $('loginPwd').value }) },
      { action: 'ACCOUNT_LOGIN', title: '账号服登录', group: '账号/角色', dir: 'C->S', status: '已对接', template: () => ({ username: $('loginUser').value.trim(), password: $('loginPwd').value }) },
      { action: 'register', title: '注册', group: '账号/角色', dir: 'Both', status: '已对接', template: () => ({ username: $('regUser').value.trim(), userpwd: $('regPwd').value, safety: $('regSafety').value, tuiji: $('regTuiji').value }) },
      { action: 'GETAREA', title: '区服列表', group: '账号/角色', dir: 'C->S', status: '已对接', template: () => JSON.stringify({ userId: loginState.userId, userName: loginState.username }) },
      { action: 'UidAndQidForRole', title: '角色列表', group: '账号/角色', dir: 'Both', status: '已对接', template: () => JSON.stringify({ userId: loginState.userId, qid: selectedArea?.RA_ID || loginState.areaId || '100' }) },
      { action: 'createrole', title: '创建角色', group: '账号/角色', dir: 'C->S', status: '已对接', template: () => JSON.stringify({ rolename: $('roleName')?.value || '', species_id: $('speciesId')?.value || '20001', user_id: loginState.userId, qid: selectedArea?.RA_ID || loginState.areaId || '100' }) },
      { action: 'deleteRole', title: '删除角色', group: '账号/角色', dir: 'C->S', status: '模板对接', template: () => selectedRole ? JSON.stringify(selectedRole) : '' },
      { action: 'enterGame', title: '进入游戏', group: '账号/角色', dir: 'Both', status: '已对接', template: () => String(firstValue(selectedRole, ['role_id', 'roleId', 'id'], '')) },
      { action: 'changerolename', title: '改名', group: '账号/角色', dir: 'Both', status: '模板对接', template: () => JSON.stringify({ roleid: firstValue(currentRole, ['role_id', 'roleId', 'id'], ''), rolename: '' }) },
      { action: 'neworoldrole', title: '新旧角色形象', group: '账号/角色', dir: 'C->S', status: '模板对接', template: () => String(firstValue(currentRole, ['role_id', 'roleId', 'id'], '')) },
      { action: 'rolechange', title: '角色属性', group: '角色养成', dir: 'Both', status: '已对接', template: () => '' },
      { action: 'roleSystem', title: '角色系统设置', group: '角色养成', dir: 'Both', status: '模板对接', template: () => JSON.stringify({ role_id: firstValue(currentRole, ['role_id', 'roleId', 'id'], '') }) },
      { action: 'rolePrivate', title: '隐私数据', group: '角色养成', dir: 'Both', status: '模板对接', template: () => JSON.stringify({ role_id: firstValue(currentRole, ['role_id', 'roleId', 'id'], '') }) },
      { action: 'rolelevelup', title: '角色升级', group: '角色养成', dir: 'Both', status: '原始对接', template: () => '' },
      { action: 'racialtransformation', title: '种族转换', group: '角色养成', dir: 'Both', status: '模板对接', template: () => JSON.stringify({ roleid: firstValue(currentRole, ['role_id', 'roleId', 'id'], ''), race: '' }) },
      { action: 'titlelist', title: '称谓列表', group: '角色养成', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'titlechange', title: '更换称谓', group: '角色养成', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'move', title: '移动', group: '地图/场景', dir: 'Both', status: '已对接', plain: true, template: () => JSON.stringify({ Paths: [currentPosition] }) },
      { action: 'changemap', title: '切图/传送', group: '地图/场景', dir: 'Both', status: '已对接', template: () => JSON.stringify({ mapid: hdMap.doors[0]?.map || '', mapx: hdMap.doors[0]?.tox || 0, mapy: hdMap.doors[0]?.toy || 0 }) },
      { action: 'findway', title: '寻路', group: '地图/场景', dir: 'Both', status: '模板对接', template: () => `${currentPosition.x},${currentPosition.y}` },
      { action: 'middle', title: '场景广播', group: '地图/场景', dir: 'Both', status: '原始对接', template: () => '' },
      { action: 'scene', title: '副本/场景', group: '地图/场景', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'monsterrefresh', title: '怪物刷新', group: '地图/场景', dir: 'S->C', status: '已对接' },
      { action: 'clickmonsters', title: '点击怪物', group: '地图/场景', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'updatemonsters', title: '更新怪物', group: '地图/场景', dir: 'Both', status: '原始对接', template: () => '' },
      { action: 'npcdialog', title: 'NPC 对话', group: 'NPC/任务/商店', dir: 'Both', status: '已对接', template: () => '' },
      { action: 'npccompose', title: 'NPC 合成', group: 'NPC/任务/商店', dir: 'Both', status: '模板对接', template: () => JSON.stringify({ type: 0, goods: [] }) },
      { action: 'npccure', title: 'NPC 治疗', group: 'NPC/任务/商店', dir: 'Both', status: '已对接', template: () => '' },
      { action: 'shop', title: 'NPC 商店', group: 'NPC/任务/商店', dir: 'Both', status: '已对接', template: () => '' },
      { action: 'shopGood', title: '商店货物', group: 'NPC/任务/商店', dir: 'S->C', status: '已对接' },
      { action: 'shopPrice', title: '商店价格', group: 'NPC/任务/商店', dir: 'Both', status: '原始对接', template: () => '' },
      { action: 'nbuy', title: '购买货物', group: 'NPC/任务/商店', dir: 'Both', status: '已对接', template: () => JSON.stringify({ sum: 1, ate: 1, cd: '' }) },
      { action: 'taskN', title: '任务系统', group: 'NPC/任务/商店', dir: 'Both', status: '已对接', template: () => '' },
      { action: 'getthetask', title: '领取任务回包', group: 'NPC/任务/商店', dir: 'S->C', status: '已对接' },
      { action: 'giveupthetask', title: '放弃任务回包', group: 'NPC/任务/商店', dir: 'S->C', status: '已对接' },
      { action: 'give', title: '给予物品', group: 'NPC/任务/商店', dir: 'Both', status: '已对接', template: () => JSON.stringify({ rgid: itemRgid(panelState.items[0]) || '', sum: 1, type: 1 }) },
      { action: 'packchange', title: '背包变更', group: '背包/物品', dir: 'Both', status: '已对接', template: () => '' },
      { action: 'packlock', title: '背包锁', group: '背包/物品', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'packgift', title: '礼包', group: '背包/物品', dir: 'Both', status: '模板对接', template: () => JSON.stringify({ rgid: itemRgid(panelState.items[0]) || '' }) },
      { action: '1', title: '背包记录', group: '背包/物品', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'user', title: '人物使用物品', group: '背包/物品', dir: 'Both', status: '已对接', template: () => String(itemRgid(panelState.items[0]) || '') },
      { action: 'userpet', title: '召唤兽使用物品', group: '背包/物品', dir: 'Both', status: '已对接', template: () => `${itemRgid(panelState.items[0]) || ''}|${firstValue(panelState.pets[0], ['sid', 'summoningid', 'id'], '')}` },
      { action: 'usermount', title: '坐骑使用物品', group: '背包/物品', dir: 'Both', status: '模板对接', template: () => `${itemRgid(panelState.items[0]) || ''}|${firstValue(panelState.mounts[0], ['mid', 'mountid', 'id'], '')}` },
      { action: 'userling', title: '灵宝使用物品', group: '背包/物品', dir: 'Both', status: '模板对接', template: () => String(itemRgid(panelState.items[0]) || '') },
      { action: 'userbaby', title: '孩子使用物品', group: '背包/物品', dir: 'Both', status: '模板对接', template: () => String(itemRgid(panelState.items[0]) || '') },
      { action: 'usercard', title: '卡片使用', group: '背包/物品', dir: 'Both', status: '模板对接', template: () => String(itemRgid(panelState.items[0]) || '') },
      { action: 'userpal', title: '伙伴使用物品', group: '背包/物品', dir: 'Both', status: '模板对接', template: () => String(itemRgid(panelState.items[0]) || '') },
      { action: 'deleteGoodsInfo', title: '删除物品信息', group: '背包/物品', dir: 'C->S', status: '模板对接', template: () => JSON.stringify({ list: panelState.items[0] ? [panelState.items[0]] : [] }) },
      { action: 'asset', title: '资产刷新', group: '背包/物品', dir: 'S->C', status: '已对接' },
      { action: 'addgood', title: '新增物品', group: '背包/物品', dir: 'Both', status: '已对接', template: () => '' },
      { action: 'drop', title: '丢弃/掉落', group: '背包/物品', dir: 'S->C', status: '原始对接' },
      { action: 'drawnitems', title: '抽取物品', group: '背包/物品', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'drawnitemsfail', title: '抽取失败', group: '背包/物品', dir: 'S->C', status: '原始对接' },
      { action: 'obtainarticle', title: '奖励大厅领取', group: '背包/物品', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'throwinarticle', title: '投入物品', group: '背包/物品', dir: 'Both', status: '模板对接', template: () => JSON.stringify(panelState.items[0] || {}) },
      { action: 'exchangegoods', title: '兑换码/物品兑换', group: '背包/物品', dir: 'C->S', status: '模板对接', template: () => '' },
      { action: 'GOODSFORGOODS', title: '新物品兑换', group: '背包/物品', dir: 'C->S', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'findDrop', title: '查询掉落', group: '背包/物品', dir: 'C->S', status: '模板对接', template: () => '' },
      { action: 'getEgg', title: '彩蛋/掉落查询', group: '背包/物品', dir: 'C->S', status: '模板对接', template: () => '' },
      { action: 'suitoperate', title: '套装/强化操作', group: '装备打造', dir: 'C->S', status: '已对接', template: () => JSON.stringify({ type: 1, goods: panelState.items[0] ? [Number(itemRgid(panelState.items[0]))] : [] }) },
      { action: 'extrattroper', title: '炼化替换', group: '装备打造', dir: 'Both', status: '已对接', template: () => JSON.stringify({ rgid: itemRgid(panelState.items[0]) || '', type: 1 }) },
      { action: 'zhuanyi', title: '属性转移', group: '装备打造', dir: 'Both', status: '已对接', template: () => JSON.stringify({ rgids: '', type: 1, lock: 0 }) },
      { action: 'pet', title: '召唤兽列表', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', template: () => '' },
      { action: 'petinfo', title: '召唤兽详情', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', hint: '输入召唤兽ID查看详情', template: () => String(firstValue(panelState.pets[0], ['sid', 'summoningid', 'id'], '')) },
      { action: 'petchange', title: '召唤兽变更', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', hint: '提交召唤兽属性/出战修改', template: () => JSON.stringify({ id: firstValue(panelState.pets[0], ['sid', 'summoningid', 'id'], ''), status: 0 }) },
      { action: 'petrelease', title: '放生召唤兽', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', hint: '输入要放生的召唤兽ID', template: () => String(firstValue(panelState.pets[0], ['sid', 'summoningid', 'id'], '')) },
      { action: 'summonpet', title: '召唤神兽/召唤兽', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', hint: '输入召唤兽卡ID/名称进行召唤', template: () => JSON.stringify({ goodsId: '', name: '' }) },
      { action: 'Summonpet', title: '召唤兽下发', group: '召唤兽/坐骑/孩子', dir: 'S->C', status: '已对接', hint: '服务端下发召唤兽更新' },
      { action: 'petalchemy', title: '召唤兽炼化', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', hint: '输入主宠/材料宠进行炼化', template: () => JSON.stringify({ sid: firstValue(panelState.pets[0], ['sid', 'summoningid', 'id'], ''), materialSid: '' }) },
      { action: 'mount', title: '坐骑列表', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', template: () => '' },
      { action: 'mountget', title: '获得坐骑', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', hint: '通过坐骑卡获取坐骑', template: () => JSON.stringify({ goodsId: '' }) },
      { action: 'mountcarry', title: '乘骑坐骑', group: '召唤兽/坐骑/孩子', dir: 'C->S', status: '已对接', hint: '输入坐骑ID进行乘骑/休息', template: () => String(firstValue(panelState.mounts[0], ['mid', 'mountid', 'id'], '')) },
      { action: 'mountrelease', title: '放生坐骑', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', hint: '输入坐骑ID放生', template: () => String(firstValue(panelState.mounts[0], ['mid', 'mountid', 'id'], '')) },
      { action: 'addmountskill', title: '学习坐骑技能', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', hint: '输入坐骑ID和技能书信息', template: () => JSON.stringify({ mid: firstValue(panelState.mounts[0], ['mid', 'mountid', 'id'], ''), goodsId: '' }) },
      { action: 'missmountskill', title: '遗忘坐骑技能', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', hint: '输入坐骑ID和技能槽位', template: () => `${firstValue(panelState.mounts[0], ['mid', 'mountid', 'id'], '')}|0` },
      { action: 'changemountvalue', title: '坐骑属性变更', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', hint: '提交坐骑加点/属性变更', template: () => JSON.stringify({ mid: firstValue(panelState.mounts[0], ['mid', 'mountid', 'id'], ''), bone: 0, spir: 0, power: 0, speed: 0 }) },
      { action: 'baby', title: '孩子', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', hint: '获取孩子信息', template: () => '' },
      { action: 'babyborn', title: '孩子出生', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', hint: '发起孩子出生', template: () => JSON.stringify({ babyName: '' }) },
      { action: 'babycustoday', title: '孩子托管', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', hint: '输入托管/抚养权参数', template: () => '' },
      { action: 'updababy', title: '孩子更新', group: '召唤兽/坐骑/孩子', dir: 'Both', status: '已对接', hint: '提交孩子数据更新', template: () => JSON.stringify({ babyId: '' }) },
      { action: 'fig2', title: '战斗预判', group: '战斗', dir: 'C->S', status: '已对接', template: () => JSON.stringify({ Creepids: [], Type: 0 }) },
      { action: 'battleconnection', title: '战斗连接', group: '战斗', dir: 'Both', status: '已对接', template: () => '' },
      { action: 'fig1', title: '战斗行动', group: '战斗', dir: 'Both', status: '已对接', plain: true, template: () => JSON.stringify({ Fightings: [], FightingNumber: battleState.number || 0 }) },
      { action: 'fig4', title: '回合结束确认', group: '战斗', dir: 'Both', status: '已对接', plain: true, template: () => JSON.stringify({ FightingNumber: battleState.number || 0 }) },
      { action: 'fig5', title: '回合结果', group: '战斗', dir: 'S->C', status: '已对接' },
      { action: 'fig6', title: '战斗结束', group: '战斗', dir: 'Both', status: '已对接', template: () => '' },
      { action: 'fig7', title: '战斗状态', group: '战斗', dir: 'Both', status: '已对接', plain: true, template: () => String(battleState.number || '') },
      { action: 'fig8', title: '战斗抗性', group: '战斗', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'getout', title: '监狱/出狱', group: '战斗', dir: 'C->S', status: '模板对接', template: () => '' },
      { action: 'quoteout', title: '报价/退出', group: '战斗', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'friend', title: '好友列表', group: '社交/队伍/交易', dir: 'Both', status: '已对接', template: () => String(roleIdValue() || '') },
      { action: 'addfriend', title: '添加好友', group: '社交/队伍/交易', dir: 'Both', status: '已对接', hint: '输入目标角色ID，用于添加好友', template: () => JSON.stringify({ roleid: roleIdValue(), friendid: '' }) },
      { action: 'deletefriend', title: '删除好友', group: '社交/队伍/交易', dir: 'Both', status: '已对接', hint: '输入目标角色ID，用于删除好友', template: () => JSON.stringify({ roleid: roleIdValue(), friendid: '' }) },
      { action: 'friendchat', title: '好友聊天', group: '社交/队伍/交易', dir: 'Both', status: '已对接', hint: '发送私聊消息，字段可填 roleId/message', template: () => JSON.stringify({ roleId: '', message: '' }) },
      { action: 'enlist', title: '组队招募', group: '社交/队伍/交易', dir: 'Both', status: '已对接', hint: '发送队伍招募信息', template: () => JSON.stringify({ content: '', level: 0 }) },
      { action: 'team1', title: '创建队伍', group: '社交/队伍/交易', dir: 'Both', status: '已对接', hint: '创建队伍/发起组队', template: () => '' },
      { action: 'team2', title: '申请入队', group: '社交/队伍/交易', dir: 'Both', status: '已对接', hint: '输入队长角色ID申请入队', template: () => '' },
      { action: 'team3', title: '队伍信息', group: '社交/队伍/交易', dir: 'S->C', status: '已对接', hint: '服务端下发当前队伍信息' },
      { action: 'team4', title: '队伍状态', group: '社交/队伍/交易', dir: 'Both', status: '已对接', hint: '查询或切换队伍状态', template: () => '' },
      { action: 'team5', title: '队伍操作', group: '社交/队伍/交易', dir: 'Both', status: '已对接', hint: '踢人/转移队长/离开等操作码', template: () => '' },
      { action: 'team6', title: '申请列表', group: '社交/队伍/交易', dir: 'Both', status: '已对接', hint: '查看/处理入队申请列表', template: () => '' },
      { action: 'groupApply', title: '旧队伍申请', group: '社交/队伍/交易', dir: 'S->C', status: '已对接', hint: '旧版申请入队下发' },
      { action: 'TransState', title: '交易状态', group: '社交/队伍/交易', dir: 'Both', status: '已对接', hint: '发起/取消/确认交易状态', template: () => '' },
      { action: 'TransGood', title: '交易物品', group: '社交/队伍/交易', dir: 'Both', status: '已对接', hint: '提交交易物品和数量', template: () => JSON.stringify({ i: true, goods: { rgid: '', usetime: 1 } }) },
      { action: 'stall', title: '摆摊', group: '社交/队伍/交易', dir: 'Both', status: '已对接', hint: '发布/更新摊位商品', template: () => JSON.stringify({ state: 0, goodstables: [{ good: { rgid: '', usetime: 1 }, money: 1, currency: 'D' }] }) },
      { action: 'stallget', title: '获取摊位', group: '社交/队伍/交易', dir: 'Both', status: '已对接', hint: '查询指定摊位信息', template: () => '' },
      { action: 'stallbuy', title: '摊位购买', group: '社交/队伍/交易', dir: 'Both', status: '已对接', hint: '购买摊位商品', template: () => JSON.stringify({ id: '', type: 0, buyid: '', sum: 1 }) },
      { action: 'stallstate', title: '摊位状态', group: '社交/队伍/交易', dir: 'S->C', status: '已对接', hint: '地图摊位状态更新' },
      { action: 'ganglist', title: '帮派列表', group: '帮派/婚育', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'gangcreate', title: '创建帮派', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '输入帮派名称', template: () => JSON.stringify({ gangName: '', announcement: '' }) },
      { action: 'gangapply', title: '申请帮派', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '输入目标帮派ID或名称', template: () => '' },
      { action: 'intogang', title: '进入帮派', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '进入当前已申请/已加入的帮派', template: () => '' },
      { action: 'gangretreat', title: '退出帮派', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '退出当前帮派', template: () => '' },
      { action: 'gangshot', title: '踢出帮派', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '输入目标角色名/ID踢出帮派', template: () => '' },
      { action: 'gangagree', title: '同意入帮', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '同意指定玩家的入帮申请', template: () => '' },
      { action: 'gangrefuse', title: '拒绝入帮', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '拒绝指定玩家的入帮申请', template: () => '' },
      { action: 'gangappoint', title: '帮派任命', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '输入角色和职务进行任命', template: () => '' },
      { action: 'gangchange', title: '帮主转让', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '输入新帮主角色ID或名称', template: () => '' },
      { action: 'givemoney', title: '帮派捐款', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '输入捐款金额', template: () => '1000' },
      { action: 'gangmonitor', title: '帮战 NPC', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '点击帮战NPC交互', template: () => '' },
      { action: 'gangbattle', title: '帮战', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '输入帮战操作码/目标', template: () => '' },
      { action: 'gangstate', title: '帮战状态', group: '帮派/婚育', dir: 'S->C', status: '已对接', hint: '服务端下发帮战状态' },
      { action: 'marry', title: '结婚', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '输入对方角色ID/名称进行结婚', template: () => '' },
      { action: 'unmarry', title: '离婚', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '发起离婚', template: () => '' },
      { action: 'makelove', title: '洞房/生育', group: '帮派/婚育', dir: 'Both', status: '已对接', hint: '发起洞房/生育相关操作', template: () => '' },
      { action: 'CBGSearch1', title: '藏宝阁搜索', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'CBGSearch2', title: '我的货架', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'CBGSearch3', title: '我的订单', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'CBGSearch4', title: '指定购买', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'CBGSearch5', title: '我的商品', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'CBGSearch6', title: '消息列表', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'CBGSearch7', title: '收藏列表', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'CBGShelf', title: '藏宝阁上架', group: '交易市场/支付', dir: 'C->S', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'CBGGood', title: '藏宝阁商品操作', group: '交易市场/支付', dir: 'C->S', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'CBGCollect', title: '藏宝阁收藏', group: '交易市场/支付', dir: 'C->S', status: '模板对接', template: () => '' },
      { action: 'CBGMes', title: '藏宝阁消息操作', group: '交易市场/支付', dir: 'C->S', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'CBGBuy', title: '藏宝阁购买', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'CBGBack', title: '藏宝阁取回', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'applypay', title: '充值/VIP', group: '交易市场/支付', dir: 'S->C', status: '已对接' },
      { action: 'PAYRETURN', title: '支付回调', group: '交易市场/支付', dir: 'C->S', status: '原始对接', template: () => '' },
      { action: 'Getvipgradepack', title: 'VIP礼包列表', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'Vipgradesure', title: 'VIP礼包领取', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'Paydaygradepay', title: '每日充值列表', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'Paydaygradesure', title: '每日充值领取', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'Dayforweekgradeget', title: '连充列表', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'Dayforweekgradesure', title: '连充领取', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'Dayforoneget', title: '每日特惠列表', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'Dayforonesure', title: '每日特惠购买', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'chongjipackget', title: '冲级礼包列表', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'Chongjipacksure', title: '冲级礼包领取', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'Chongjipackopen', title: '冲级礼包打开', group: '交易市场/支付', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'skilllearn', title: '技能', group: '技能/灵宝/活动', dir: 'Both', status: '已对接', template: () => '' },
      { action: 'skill', title: '技能下发', group: '技能/灵宝/活动', dir: 'S->C', status: '已对接' },
      { action: 'ling', title: '灵宝下发', group: '技能/灵宝/活动', dir: 'S->C', status: '原始对接' },
      { action: 'updateling', title: '灵宝更新', group: '技能/灵宝/活动', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'equipmentLing', title: '装备灵宝', group: '技能/灵宝/活动', dir: 'S->C', status: '原始对接' },
      { action: 'updatefa', title: '法宝更新', group: '技能/灵宝/活动', dir: 'S->C', status: '原始对接' },
      { action: 'pankinglist', title: '排行榜', group: '技能/灵宝/活动', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'vicon', title: '活动图标', group: '技能/灵宝/活动', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'hatchvalue', title: '孵化进度', group: '技能/灵宝/活动', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'hatchadd', title: '增加孵化', group: '技能/灵宝/活动', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'givegoods', title: '孵化给物品', group: '技能/灵宝/活动', dir: 'S->C', status: '原始对接' },
      { action: 'getfivemsg', title: '抽奖/刮刮乐', group: '技能/灵宝/活动', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'richm', title: '显示器点击', group: '技能/灵宝/活动', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'oneArena', title: '单人竞技', group: '技能/灵宝/活动', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'teamArena', title: '组队竞技', group: '技能/灵宝/活动', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'labor', title: '劳动节活动', group: '技能/灵宝/活动', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'hjsl', title: '幻境试炼', group: '技能/灵宝/活动', dir: 'C->S', status: '模板对接', template: () => '' },
      { action: 'lingxi', title: '灵犀操作', group: '技能/灵宝/活动', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'bookofchalg', title: '皇宫挑战', group: 'PK/安全/杂项', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'refusechalg', title: '拒绝挑战', group: 'PK/安全/杂项', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'Monitor', title: '监控校验', group: 'PK/安全/杂项', dir: 'C->S', status: '模板对接', template: () => '' },
      { action: 'confirm', title: '确认框', group: 'PK/安全/杂项', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'PhoneBang', title: '手机绑定', group: 'PK/安全/杂项', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'UnPhoneBang', title: '手机解绑', group: 'PK/安全/杂项', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'PhoneNumberIsNoGet', title: '查询绑定手机', group: 'PK/安全/杂项', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'PhoneNumber', title: '手机号', group: 'PK/安全/杂项', dir: 'C->S', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'bindingmobile', title: '绑定手机号', group: 'PK/安全/杂项', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'accountstop', title: '封停账号', group: 'PK/安全/杂项', dir: 'C->S', status: '原始对接', template: () => '' },
      { action: 'deductiontael', title: '扣除银两', group: 'PK/安全/杂项', dir: 'Both', status: '原始对接', template: () => '' },
      { action: 'pawn', title: '典当', group: 'PK/安全/杂项', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'retrieve', title: '赎回', group: 'PK/安全/杂项', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'buymingchao', title: '购买名朝', group: 'PK/安全/杂项', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'searcahChatRoleId', title: '按ID查聊天角色', group: 'PK/安全/杂项', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'searcahChatRoleName', title: '按名查聊天角色', group: 'PK/安全/杂项', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'searchChatRecorde', title: '查聊天记录', group: 'PK/安全/杂项', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'ACCOUNT_UPDATE', title: '账号服更新', group: '账号服/服务端下发', dir: 'S->Account', status: '记录' },
      { action: 'IP_ACTION', title: 'IP动作', group: '账号服/服务端下发', dir: 'S->Account', status: '记录' },
      { action: 'serverstop', title: '停服/强断', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'serverstopDeleteRole', title: '删角强断', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'upRoleShow', title: '刷新角色外观', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'transalllist', title: '队伍总列表', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'teamexist', title: '队伍申请已存在', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'stringTeamCaptain', title: '队长/队员变更', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'groupaccess', title: '入队成功', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'pong', title: '心跳', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'zeropoint', title: '零点刷新', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'bangtz', title: '挑战开始', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'npcmonster', title: 'NPC怪物任务', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'creepsfight', title: '野怪集合', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'eshop', title: '商城', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'registration', title: '水陆报名', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'enterfiled', title: '进入水陆', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'DUELBOARD', title: '决斗榜', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'PhoneNumberReturn', title: '手机返回', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'ACCOUNT_BINDING', title: '账号绑定', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'ipList', title: 'IP列表', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'rolechange1', title: '星卡/技能经验', group: '账号服/服务端下发', dir: 'S->C', status: '原始对接' },
      { action: 'salesGoodsChangeOrder_inter', title: '外部订单变化', group: '外部接口', dir: 'Both', status: '模板对接', template: () => JSON.stringify({}) },
      { action: 'saleGoodsStatues_inter', title: '外部商品状态', group: '外部接口', dir: 'Both', status: '模板对接', template: () => '' },
      { action: 'goodsBuy_inter', title: '外部商品购买', group: '外部接口', dir: 'Both', status: '模板对接', template: () => '' },
    ];
    const protocolCatalogMap = new Map(protocolCatalog.map(item => [item.action, item]));
    let battleState = { active: false, number: 0, round: 0, units: [], self: null };
    let inventoryState = { selectedRgid: '', battleMode: false };
    let companionState = { tab: 'pets', selectedPet: '', selectedMount: '' };
    let taskWindowState = { selectedKey: '' };
    let npcWindowState = { npc: null, talks: [], index: 0 };
    let socialState = { tab: 'team', selectedTeam: '', selectedFriend: '' };
    let gangState = { selectedKey: '' };
    let tradeState = { tab: 'trade', selectedTrade: '', selectedGive: '', selectedStall: '', npcId: '' };
    let shopState = { selectedKey: '', title: '商店', data: null, lastPurchase: null };
    const metadataCache = { npcShop: new Map(), eshop: null, skills: null, goods: null };
    let mapEntities = new Map();
    const entityDomNodes = new Map();
    let entityAnimations = new Map();
    let avatarAnimation = null;
    let currentRole = null;
    let developerTools = null;
    let currentPosition = { x: 0, y: 0 };
    let npcDialogState = { npc: null, talks: [], index: 0, options: [] };
    let lastDoorTrigger = { key: '', time: 0 };
    let mapBounds = { width: 800, height: 520 };
    let viewportState = { width: 0, height: 0, launcherScale: 1, mobile: false, portrait: false };
    const hdMap = {
      enabled: false,
      mapId: '',
      meta: null,
      rules: null,
      camera: { x: 0, y: 0 },
      tileCache: new Map(),
      loadingTiles: new Set(),
      doors: [],
      showRules: false,
      synthetic: false,
    };
    const knownMaps = {
      '1194': { name: '室内地图1194', width: 768, height: 512, smallMap: '' },
      '1195': { name: '室内地图1195', width: 1280, height: 960, smallMap: '' },
      '1196': { name: '室内地图1196', width: 1280, height: 1024, smallMap: '' },
      '1197': { name: '室内地图1197', width: 640, height: 480, smallMap: '' },
      '1198': { name: '室内地图1198', width: 1024, height: 768, smallMap: '' },
      '1296': {
        name: '灵兽村',
        width: 5120,
        height: 2880,
        smallMap: 'file:///E:/dhxy/libGDX/GameClinet/html/war/assets/resource/smap/s1296-88486b625329894361c6800816b4290f.png',
      },
    };

    const $ = id => document.getElementById(id);
    function viewportSize() {
      const visual = window.visualViewport;
      const width = Math.max(1, Number(visual?.width || window.innerWidth || document.documentElement.clientWidth || PC_STAGE_WIDTH));
      const height = Math.max(1, Number(visual?.height || window.innerHeight || document.documentElement.clientHeight || PC_STAGE_HEIGHT));
      return { width, height };
    }
    function syncResponsiveStage() {
      const { width, height } = viewportSize();
      const compact = width < PC_STAGE_WIDTH + 40 || height < PC_STAGE_HEIGHT + 40;
      const padding = compact ? 8 : 18;
      const fitWidth = Math.max(0.35, (width - padding * 2) / PC_STAGE_WIDTH);
      const fitHeight = Math.max(0.35, (height - padding * 2) / PC_STAGE_HEIGHT);
      const launcherScale = Math.min(1, fitWidth, fitHeight);
      viewportState = { width, height, launcherScale, mobile: compact, portrait: height > width };
      const root = document.documentElement;
      root.style.setProperty('--h5-viewport-width', `${width}px`);
      root.style.setProperty('--h5-viewport-height', `${height}px`);
      root.style.setProperty('--launcher-stage-scale', launcherScale.toFixed(4));
      root.classList.toggle('mobile-viewport', compact);
      root.classList.toggle('mobile-portrait', compact && height > width);
      root.classList.toggle('mobile-landscape', compact && width >= height);
      return { ...viewportState };
    }
    function handleViewportResize() {
      syncResponsiveStage();
      if (!gameData) return;
      if (hdMap.enabled) {
        resizeMapCanvas();
        centerCameraOn(currentPosition.x, currentPosition.y);
        drawHdMap();
      }
      positionAvatar(currentPosition.x, currentPosition.y);
      if (!$('moveMarker').classList.contains('hidden')) showMoveMarker(currentPosition.x, currentPosition.y);
      renderEntities();
    }
    function runtimeLanHost() {
      const host = String(window.location?.hostname || '').trim();
      return LOCALHOST_NAMES.has(host) ? DEFAULT_LAN_HOST : host;
    }
    function defaultProxyUrl() {
      const protocol = window.location?.protocol === 'https:' ? 'wss:' : 'ws:';
      return `${protocol}//${runtimeLanHost()}:${DEFAULT_PROXY_PORT}`;
    }
    function applyConnectionDefaults() {
      const host = runtimeLanHost();
      $('proxyUrl').value = defaultProxyUrl();
      $('gameHost').value = host;
      $('gamePort').value = String(DEFAULT_GAME_PORT);
      const meta = document.querySelector('.server-meta');
      if (meta) meta.textContent = `GameServer ${host}:${DEFAULT_GAME_PORT} / Proxy ${host}:${DEFAULT_PROXY_PORT}`;
    }
    function playTone(frequency, duration = 0.12, type = 'sine', gain = 0.035) {
      if (!audioState.enabled || !window.AudioContext && !window.webkitAudioContext) return;
      const AudioCtx = window.AudioContext || window.webkitAudioContext;
      const context = audioState.context || new AudioCtx();
      audioState.context = context;
      if (context.state === 'suspended') context.resume().catch(() => {});
      const oscillator = context.createOscillator();
      const volume = context.createGain();
      oscillator.type = type;
      oscillator.frequency.value = frequency;
      volume.gain.setValueAtTime(gain, context.currentTime);
      volume.gain.exponentialRampToValueAtTime(0.0001, context.currentTime + duration);
      oscillator.connect(volume).connect(context.destination);
      oscillator.start();
      oscillator.stop(context.currentTime + duration);
    }
    function playSfx(name) {
      const effects = {
        click: [[520, 0.05, 'square', 0.015]],
        attack: [[180, 0.08, 'sawtooth', 0.03], [320, 0.08, 'square', 0.018]],
        hit: [[110, 0.12, 'triangle', 0.04]],
        magic: [[660, 0.1, 'sine', 0.025], [880, 0.16, 'sine', 0.018]],
        door: [[420, 0.08, 'sine', 0.02], [720, 0.16, 'sine', 0.02]],
        end: [[523, 0.1, 'sine', 0.02], [659, 0.1, 'sine', 0.02], [784, 0.16, 'sine', 0.02]],
        error: [[90, 0.18, 'sawtooth', 0.025]],
      };
      (effects[name] || effects.click).forEach((args, index) => setTimeout(() => playTone(...args), index * 70));
    }
    function unlockAudio() {
      if (audioState.unlocked) return;
      audioState.unlocked = true;
      playSfx('click');
    }
    function log(text, type = 'sys') {
      const div = document.createElement('div');
      div.className = type;
      div.textContent = `[${new Date().toLocaleTimeString()}] ${text}`;
      $('log').appendChild(div);
      $('log').scrollTop = $('log').scrollHeight;
    }
    function show(id) { $(id).classList.remove('hidden'); }
    function hide(id) { $(id).classList.add('hidden'); }
    const flowText = {
      server: '选择推荐服务器后登录',
      auth: '输入账号密码',
      area: '选择区服',
      role: '选择角色进入游戏',
      create: '创建新角色',
      game: '已进入游戏',
    };
    function setFlowStep(step, text = flowText[step] || '') {
      document.querySelectorAll('[data-step-marker]').forEach(el => {
        el.classList.toggle('active', el.dataset.stepMarker === step);
      });
      if ($('flowStatus')) $('flowStatus').textContent = text;
    }
    function setLauncherOnline(online) {
      if (!$('launcherOnline')) return;
      $('launcherOnline').className = 'server-state' + (online ? ' online' : '');
      $('launcherOnline').textContent = online ? '已连接' : '未连接';
    }
    function setOnline(online) {
      $('status').className = 'status' + (online ? ' online' : '');
      $('status').textContent = online ? '已连接' : '未连接';
      $('connectBtn').disabled = online;
      $('disconnectBtn').disabled = !online;
      setLauncherOnline(online);
    }
    function safeJson(text, fallback = null) {
      try { return JSON.parse(text); } catch { return fallback; }
    }
    function firstValue(obj, keys, fallback = '') {
      for (const key of keys) {
        const value = obj?.[key];
        if (value !== undefined && value !== null && value !== '') return value;
      }
      return fallback;
    }
    function asArray(value) {
      if (Array.isArray(value)) return value;
      if (!value) return [];
      return [value];
    }
    function setText(id, value) {
      $(id).textContent = value === undefined || value === null || value === '' ? '-' : String(value);
    }
    function setTextOptional(id, value) {
      const el = $(id);
      if (el) el.textContent = value === undefined || value === null || value === '' ? '-' : String(value);
    }
    function setRatioBar(id, current, total) {
      const el = $(id);
      if (!el) return;
      const now = Number(current);
      const max = Number(total);
      const percent = Number.isFinite(now) && Number.isFinite(max) && max > 0 ? Math.max(0, Math.min(100, now / max * 100)) : 0;
      el.style.width = `${percent}%`;
    }
    function setImageSource(id, src, fallback = DEFAULT_ROLE_HEAD) {
      const img = $(id);
      if (!img) return;
      const next = src || fallback;
      img.onerror = () => {
        img.onerror = null;
        img.src = fallback;
      };
      if (img.getAttribute('src') !== next) img.src = next;
    }
    function numericToken(value) {
      const match = String(value || '').match(/\d+/);
      return match ? match[0] : '';
    }
    function roleSpeciesId(role = {}) {
      return roleAppearance?.speciesId?.(role) || numericToken(firstValue(role, ['species_id', 'speciesId', 'race_id', 'raceId'], ''));
    }
    function speciesEntryById(id) {
      const value = String(id || '');
      return species.find(([, speciesId]) => String(speciesId) === value) || species[0];
    }
    function speciesProfile(id) {
      return SPECIES_PROFILE[String(id || '')] || { race: '未知', style: '默认', desc: '使用默认角色形象' };
    }
    function speciesSkin(id) {
      return roleAppearance?.normalizeSkinToken?.(id) || ROLE_SKIN_BY_SPECIES[String(id || '')] || DEFAULT_ROLE_SKIN;
    }
    function resolveRoleHead(role = {}) {
      return roleAppearance?.headPath?.(role, DEFAULT_ROLE_HEAD) || DEFAULT_ROLE_HEAD;
    }
    function isDeveloperModeEnabled() {
      return !!developerTools?.isEnabled?.();
    }
    function showUnavailableFeature(title, message) {
      showDetail(title, `<div class="detail-card-list"><div class="detail-card"><div class="detail-card-title">${escapeHtml(title)}</div><div class="panel-line">${escapeHtml(message)}</div></div></div>`);
    }
    function clearAndFill(id, items, emptyText = '暂无数据') {
      const el = $(id);
      el.innerHTML = '';
      if (!items.length) {
        const empty = document.createElement('div');
        empty.className = 'list-item';
        empty.textContent = emptyText;
        el.appendChild(empty);
        return;
      }
      items.forEach((entry, index) => {
        const item = document.createElement('div');
        item.className = 'list-item';
        item.textContent = typeof entry === 'string' ? entry : entry.text;
        if (entry && typeof entry === 'object' && entry.onclick) item.onclick = entry.onclick;
        item.dataset.index = String(index);
        el.appendChild(item);
      });
    }
    function escapeHtml(value) {
      return String(value ?? '').replace(/[&<>"]/g, s => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;' }[s]));
    }
    function summarizeValue(value) {
      if (value === undefined || value === null || value === '') return '-';
      if (Array.isArray(value)) return `${value.length} 项`;
      if (typeof value === 'object') return `${Object.keys(value).length} 字段`;
      return String(value);
    }
    function objectRows(obj, preferred = []) {
      if (!obj || typeof obj !== 'object') return [];
      const seen = new Set();
      const rows = [];
      preferred.forEach(([label, keys]) => {
        const value = firstValue(obj, keys, '');
        if (value !== '') rows.push([label, value]);
        keys.forEach(key => seen.add(key));
      });
      Object.entries(obj).forEach(([key, value]) => {
        if (!seen.has(key) && value !== undefined && value !== null && value !== '') rows.push([key, summarizeValue(value)]);
      });
      return rows;
    }
    function showDetail(title, html) {
      setText('detailTitle', title);
      $('detailBody').innerHTML = html || '<div class="detail-empty">暂无数据</div>';
      show('detailModal');
    }
    function closeDetail() {
      hide('detailModal');
    }
    function showMobileActionMenu() {
      showDetail('手机快捷菜单', `<div class="detail-card-list">
        <div class="detail-card">
          <div class="detail-card-title">角色与背包</div>
          <div class="detail-actions mobile-detail-actions">
            <button type="button" onclick="closeDetail(); showRoleDetail(); send('rolechange', '');">角色属性</button>
            <button type="button" onclick="closeDetail(); showInventoryWindow(); send('packchange', '');">背包物品</button>
            <button type="button" onclick="closeDetail(); showCompanionWindow('pets'); send('pet', '');">召唤兽</button>
            <button type="button" onclick="closeDetail(); showCompanionWindow('mounts'); send('mount', '');">坐骑</button>
          </div>
        </div>
        <div class="detail-card">
          <div class="detail-card-title">任务与社交</div>
          <div class="detail-actions mobile-detail-actions">
            <button type="button" onclick="closeDetail(); showTaskWindow(); send('taskN', '');">任务</button>
            <button type="button" onclick="closeDetail(); showSocialWindow('team');">队伍</button>
            <button type="button" onclick="closeDetail(); showSocialWindow('friends');">好友</button>
            <button type="button" onclick="closeDetail(); showGangWindow();">帮派</button>
          </div>
        </div>
        <div class="detail-card">
          <div class="detail-card-title">交易与系统</div>
          <div class="detail-actions mobile-detail-actions">
            <button type="button" onclick="closeDetail(); showTradeWindow('trade');">交易</button>
            <button type="button" onclick="closeDetail(); showTradeWindow('give');">给予</button>
            <button type="button" onclick="closeDetail(); openEshopWindow();">商城</button>
            <button type="button" onclick="closeDetail(); showSystemPanel();">系统</button>
          </div>
        </div>
        <div class="detail-card">
          <div class="detail-card-title">地图辅助</div>
          <div class="detail-actions mobile-detail-actions">
            <button type="button" onclick="closeDetail(); document.getElementById('minimap').classList.toggle('hidden');">小地图</button>
            <button type="button" onclick="closeDetail(); toggleRuleOverlay();">规则层</button>
          </div>
        </div>
      </div>`);
    }
    function installSyntheticTestHooks() {
      if (!window.__DHXY_ENABLE_TEST_HOOKS__) return;
      const sent = [];
      ws = {
        readyState: WebSocket.OPEN,
        send(raw) {
          const msg = safeJson(raw, { raw });
          sent.push(msg);
          log(`[test] ${msg.action || msg.type}//${String(msg.params || '').slice(0, 160)}`, 'send');
        },
      };
      window.__dhxyTest = {
        sent,
        clearSent: () => { sent.length = 0; },
        setRole(role = {}) {
          currentRole = {
            role_id: '91001',
            rolename: 'TestRole',
            mapid: 1207,
            x: 3600,
            y: 2480,
            ...(currentRole || {}),
            ...role,
          };
          panelState.role = { ...panelState.role, ...currentRole };
          gameData = gameData || { loginResult: currentRole, privateData: {} };
          gameData.loginResult = currentRole;
          updateGameInfo(currentRole);
          show('gameView');
          hide('launcherView');
        },
        seedInventory(items = []) {
          panelState.items = items;
          renderItemSummary();
          refreshInventoryIfOpen();
          refreshTradeWindowIfOpen();
        },
        seedPets(pets = []) {
          panelState.pets = pets;
          refreshCompanionWindowIfOpen();
          renderBattlePets();
        },
        seedSkills(skills = []) {
          panelState.skills = skills;
          renderBattleSkillOptions();
        },
        seedTrade(entries = []) {
          panelState.trade = entries;
          refreshTradeWindowIfOpen();
        },
        seedTask(data) {
          panelState.raw.task = data;
          renderHudTasks(data);
          showTaskWindow(data);
        },
        seedOcclusionMap({ width = 800, height = 520, ruleCellSize = 20, cells = [] } = {}) {
          const ruleCols = Math.ceil(width / ruleCellSize);
          const ruleRows = Math.ceil(height / ruleCellSize);
          hdMap.enabled = true;
          hdMap.mapId = 'synthetic-occlusion';
          hdMap.meta = {
            mapId: 'synthetic-occlusion',
            signature: 'TEST',
            format: 'old',
            width,
            height,
            tileWidth: 320,
            tileHeight: 240,
            columns: Math.ceil(width / 320),
            rows: Math.ceil(height / 240),
            ruleCellSize,
            ruleCols,
            ruleRows,
          };
          hdMap.rules = new Uint8Array(ruleCols * ruleRows);
          hdMap.rules.fill(1);
          cells.forEach(cell => {
            const x = Number(cell.x);
            const y = Number(cell.y);
            if (x >= 0 && y >= 0 && x < ruleCols && y < ruleRows) hdMap.rules[y * ruleCols + x] = Number(cell.value ?? 2);
          });
          hdMap.camera = { x: 0, y: 0 };
          hdMap.synthetic = true;
          mapBounds = { width, height };
          resizeMapCanvas();
          drawHdMap();
        },
        seedEntities(entries = []) {
          mapEntities.clear();
          entityDomNodes.clear();
          $('entityLayer').innerHTML = '';
          entries.forEach((entry, index) => {
            mapEntities.set(entry.key || `test-${index}`, { type: entry.type || 'npc', name: entry.name || `Entity${index + 1}`, x: entry.x || 0, y: entry.y || 0, skin: entry.skin || '', action: 'stand', direction: 0 });
          });
          renderEntities();
        },
        positionAvatarAt(x, y) {
          currentPosition = { x: Number(x) || 0, y: Number(y) || 0 };
          if (currentRole) { currentRole.x = currentPosition.x; currentRole.y = currentPosition.y; }
          positionAvatar(currentPosition.x, currentPosition.y);
        },
        foregroundCoverageAt,
        isPointBehindForeground,
        showInventory: showInventoryWindow,
        showShop: showShopWindow,
        showTask: showTaskWindow,
        showTrade: showTradeWindow,
        stageMetrics: syncResponsiveStage,
        handleGameMessage,
        onBattleConnection,
        onFightRoundDeal,
      };
    }
    function renderDetailGrid(rows) {
      if (!rows.length) return '<div class="detail-empty">暂无数据</div>';
      return `<div class="detail-grid">${rows.map(([label, value]) => `<div class="detail-row"><b>${escapeHtml(label)}</b>${escapeHtml(summarizeValue(value))}</div>`).join('')}</div>`;
    }
    function renderDetailCards(list, titleKeys, preferredRows) {
      if (!list.length) return '<div class="detail-empty">暂无数据</div>';
      return `<div class="detail-card-list">${list.map((item, index) => {
        const title = firstValue(item, titleKeys, `第 ${index + 1} 项`);
        const rows = objectRows(item, preferredRows);
        return `<div class="detail-card"><div class="detail-card-title">${escapeHtml(title)}</div>${renderDetailGrid(rows)}</div>`;
      }).join('')}</div>`;
    }
    function renderActionCards(list, titleKeys, preferredRows, actionBuilder) {
      if (!list.length) return '<div class="detail-empty">暂无数据</div>';
      return `<div class="detail-card-list">${list.map((item, index) => {
        const title = firstValue(item, titleKeys, `第 ${index + 1} 项`);
        const rows = objectRows(item, preferredRows);
        const actions = actionBuilder ? actionBuilder(item, index) : '';
        return `<div class="detail-card"><div class="detail-card-title">${escapeHtml(title)}</div>${renderDetailGrid(rows)}${actions}</div>`;
      }).join('')}</div>`;
    }
    function addChatLine(text, channel) {
      const line = document.createElement('div');
      line.className = 'chat-line';
      if (channel) line.dataset.channel = channel;
      line.textContent = text;
      $('chatLog').appendChild(line);
      $('chatLog').scrollTop = $('chatLog').scrollHeight;
    }
    function mapScale() {
      const rect = $('map').getBoundingClientRect();
      return {
        sx: rect.width / Math.max(mapBounds.width, 1),
        sy: rect.height / Math.max(mapBounds.height, 1),
      };
    }
    function mapToScreen(x, y) {
      if (hdMap.enabled) {
        return { x: Number(x) - hdMap.camera.x, y: Number(y) - hdMap.camera.y };
      }
      const { sx, sy } = mapScale();
      return { x: Math.max(0, Math.min($('map').clientWidth, x * sx)), y: Math.max(0, Math.min($('map').clientHeight, y * sy)) };
    }
    function screenToMap(x, y) {
      if (hdMap.enabled) {
        return {
          x: Math.round(Math.max(0, Math.min(mapBounds.width, hdMap.camera.x + x))),
          y: Math.round(Math.max(0, Math.min(mapBounds.height, hdMap.camera.y + y))),
        };
      }
      const { sx, sy } = mapScale();
      return { x: Math.round(x / sx), y: Math.round(y / sy) };
    }
    function mapHttpBase() {
      try {
        const url = new URL($('proxyUrl').value.trim());
        url.protocol = url.protocol === 'wss:' ? 'https:' : 'http:';
        url.pathname = '';
        url.search = '';
        url.hash = '';
        return url.toString().replace(/\/$/, '');
      } catch {
        return `http://${runtimeLanHost()}:${DEFAULT_PROXY_PORT}`;
      }
    }
    async function fetchMetadata(path, fallback = null) {
      try {
        const res = await fetch(`${mapHttpBase()}${path}`);
        if (!res.ok) throw new Error(`${res.status} ${res.statusText}`);
        return await res.json();
      } catch (error) {
        log(`读取本地元数据失败：${path} ${(error && error.message) || error}`, 'err');
        return fallback;
      }
    }
    async function loadNpcShopMetadata(type) {
      const key = String(type || '');
      if (!key) return { type: key, shopList: [] };
      if (metadataCache.npcShop.has(key)) return metadataCache.npcShop.get(key);
      const data = await fetchMetadata(`/metadata/shop/npc/${encodeURIComponent(key)}`, { type: key, shopList: [] });
      metadataCache.npcShop.set(key, data);
      return data;
    }
    async function loadEshopMetadata() {
      if (metadataCache.eshop) return metadataCache.eshop;
      metadataCache.eshop = await fetchMetadata('/metadata/shop/eshop', { eshops: [] });
      return metadataCache.eshop;
    }
    async function loadSkillMetadata() {
      if (metadataCache.skills) return metadataCache.skills;
      metadataCache.skills = await fetchMetadata('/metadata/skills', { skillMap: {} });
      return metadataCache.skills;
    }
    async function loadGoodsMetadata() {
      if (metadataCache.goods) return metadataCache.goods;
      metadataCache.goods = await fetchMetadata('/metadata/goods', { allGoodsMap: {} });
      return metadataCache.goods;
    }
    function resetHdMap() {
      hdMap.enabled = false;
      hdMap.mapId = '';
      hdMap.meta = null;
      hdMap.rules = null;
      hdMap.camera = { x: 0, y: 0 };
      hdMap.tileCache.clear();
      hdMap.loadingTiles.clear();
      hdMap.doors = [];
      hdMap.showRules = false;
      hdMap.synthetic = false;
      $('toggleRulesBtn').textContent = '显示规则层';
      const canvas = $('mapCanvas');
      const ctx = canvas.getContext('2d');
      ctx.clearRect(0, 0, canvas.width, canvas.height);
      const occlusionCanvas = $('occlusionCanvas');
      occlusionCanvas.getContext('2d').clearRect(0, 0, occlusionCanvas.width, occlusionCanvas.height);
      clearForegroundOcclusion($('avatar'));
      entityDomNodes.forEach(node => clearForegroundOcclusion(node));
    }
    async function loadHdMap(mapId) {
      const base = mapHttpBase();
      const metaRes = await fetch(`${base}/maps/${mapId}/meta`);
      if (!metaRes.ok) throw new Error(`地图元数据加载失败：${metaRes.status}`);
      const meta = await metaRes.json();
      const rulesRes = await fetch(`${base}/maps/${mapId}/rules.bin`);
      hdMap.rules = rulesRes.ok ? new Uint8Array(await rulesRes.arrayBuffer()) : null;
      const doorsRes = await fetch(`${base}/maps/${mapId}/doors`);
      hdMap.doors = doorsRes.ok ? (await doorsRes.json()).doors || [] : [];
      hdMap.enabled = true;
      hdMap.mapId = String(mapId);
      hdMap.meta = meta;
      hdMap.camera = { x: 0, y: 0 };
      hdMap.tileCache.clear();
      hdMap.loadingTiles.clear();
      hdMap.synthetic = false;
      mapBounds = { width: meta.width, height: meta.height };
      $('mapBg').style.backgroundImage = '';
      resizeMapCanvas();
      centerCameraOn(currentPosition.x || meta.width / 2, currentPosition.y || meta.height / 2);
      drawHdMap();
      log(`高清地图已加载：${mapId} ${meta.width}x${meta.height}，切片 ${meta.columns}x${meta.rows}，门点 ${hdMap.doors.length} 个`);
    }
    function resizeMapCanvas() {
      const canvas = $('mapCanvas');
      const occlusionCanvas = $('occlusionCanvas');
      const rect = $('map').getBoundingClientRect();
      const ratio = window.devicePixelRatio || 1;
      [canvas, occlusionCanvas].forEach(item => {
        item.width = Math.max(1, Math.round(rect.width * ratio));
        item.height = Math.max(1, Math.round(rect.height * ratio));
        item.style.width = `${rect.width}px`;
        item.style.height = `${rect.height}px`;
        item.getContext('2d').setTransform(ratio, 0, 0, ratio, 0, 0);
      });
      return { width: rect.width, height: rect.height };
    }
    function centerCameraOn(x, y) {
      if (!hdMap.enabled) return;
      const rect = $('map').getBoundingClientRect();
      hdMap.camera.x = Number(x) - rect.width / 2;
      hdMap.camera.y = Number(y) - rect.height / 2;
      clampCamera();
    }
    function clampCamera() {
      if (!hdMap.enabled) return;
      const rect = $('map').getBoundingClientRect();
      hdMap.camera.x = Math.max(0, Math.min(Math.max(0, mapBounds.width - rect.width), hdMap.camera.x));
      hdMap.camera.y = Math.max(0, Math.min(Math.max(0, mapBounds.height - rect.height), hdMap.camera.y));
    }
    function drawHdMap() {
      if (!hdMap.enabled || !hdMap.meta) return;
      const canvas = $('mapCanvas');
      const ctx = canvas.getContext('2d');
      const rect = $('map').getBoundingClientRect();
      ctx.clearRect(0, 0, rect.width, rect.height);
      ctx.fillStyle = '#111722';
      ctx.fillRect(0, 0, rect.width, rect.height);

      const meta = hdMap.meta;
      const startH = Math.max(0, Math.floor(hdMap.camera.x / meta.tileWidth));
      const endH = Math.min(meta.columns - 1, Math.floor((hdMap.camera.x + rect.width) / meta.tileWidth));
      const startV = Math.max(0, Math.floor(hdMap.camera.y / meta.tileHeight));
      const endV = Math.min(meta.rows - 1, Math.floor((hdMap.camera.y + rect.height) / meta.tileHeight));

      if (hdMap.synthetic) {
        ctx.fillStyle = '#18233a';
        ctx.fillRect(0, 0, rect.width, rect.height);
      } else {
        for (let v = startV; v <= endV; v += 1) {
          for (let h = startH; h <= endH; h += 1) {
            const key = `${h},${v}`;
            const img = hdMap.tileCache.get(key);
            const dx = h * meta.tileWidth - hdMap.camera.x;
            const dy = v * meta.tileHeight - hdMap.camera.y;
            if (img) ctx.drawImage(img, dx, dy, meta.tileWidth, meta.tileHeight);
            else loadTile(h, v);
          }
        }
      }
      drawRuleOverlay(ctx, rect);
      drawOcclusionOverlay(rect);
      updateMinimap();
    }
    function drawOcclusionOverlay(rect) {
      const canvas = $('occlusionCanvas');
      const ctx = canvas.getContext('2d');
      ctx.clearRect(0, 0, rect.width, rect.height);
      if (!hdMap.enabled || !hdMap.meta || !hdMap.rules) return;
      const meta = hdMap.meta;
      const startX = Math.max(0, Math.floor(hdMap.camera.x / meta.ruleCellSize));
      const endX = Math.min(meta.ruleCols - 1, Math.floor((hdMap.camera.x + rect.width) / meta.ruleCellSize));
      const startY = Math.max(0, Math.floor(hdMap.camera.y / meta.ruleCellSize));
      const endY = Math.min(meta.ruleRows - 1, Math.floor((hdMap.camera.y + rect.height) / meta.ruleCellSize));
      ctx.save();
      for (let y = startY; y <= endY; y += 1) {
        let runStart = -1;
        for (let x = startX; x <= endX + 1; x += 1) {
          const occluded = x <= endX && hdMap.rules[y * meta.ruleCols + x] === 2;
          if (occluded && runStart < 0) runStart = x;
          if ((!occluded || x > endX) && runStart >= 0) {
            drawForegroundRun(ctx, runStart, y, x - runStart);
            runStart = -1;
          }
        }
      }
      ctx.restore();
    }
    function drawForegroundRun(ctx, cellX, cellY, cellCount) {
      const meta = hdMap.meta;
      const size = meta.ruleCellSize;
      const left = cellX * size - hdMap.camera.x;
      const top = cellY * size - hdMap.camera.y;
      const width = cellCount * size;
      const pad = Math.max(2, Math.round(size * .12));
      const gradient = ctx.createLinearGradient(left, top - pad, left, top + size + pad);
      gradient.addColorStop(0, 'rgba(230, 242, 255, .08)');
      gradient.addColorStop(.42, 'rgba(25, 38, 58, .30)');
      gradient.addColorStop(1, 'rgba(8, 14, 22, .16)');
      ctx.fillStyle = gradient;
      ctx.fillRect(left - pad, top - pad, width + pad * 2, size + pad * 2);
      ctx.fillStyle = 'rgba(255, 246, 202, .06)';
      ctx.fillRect(left, top, width, 1);
      ctx.fillStyle = 'rgba(0, 0, 0, .10)';
      ctx.fillRect(left - pad, top + size - 1, width + pad * 2, Math.max(2, pad));
    }
    function foregroundCoverageAt(x, y) {
      if (!hdMap.enabled || !hdMap.meta || !hdMap.rules) return 0;
      const cell = mapToCell({ x: Number(x) || 0, y: Number(y) || 0 });
      const samples = [
        { dx: 0, dy: 0, weight: .28 },
        { dx: 0, dy: -1, weight: .34 },
        { dx: 0, dy: -2, weight: .22 },
        { dx: -1, dy: -1, weight: .08 },
        { dx: 1, dy: -1, weight: .08 },
        { dx: -1, dy: -2, weight: .05 },
        { dx: 1, dy: -2, weight: .05 },
      ];
      let hitWeight = 0;
      let totalWeight = 0;
      samples.forEach(sample => {
        totalWeight += sample.weight;
        if (getCellRule(cell.x + sample.dx, cell.y + sample.dy) === 2) hitWeight += sample.weight;
      });
      return totalWeight ? Math.min(1, hitWeight / totalWeight) : 0;
    }
    function isPointBehindForeground(x, y) {
      return foregroundCoverageAt(x, y) >= .28;
    }
    function clearForegroundOcclusion(node) {
      if (!node) return;
      node.classList.remove('behind-foreground', 'foreground-heavy');
      node.style.removeProperty('--foreground-coverage');
    }
    function applyForegroundOcclusion(node, x, y) {
      if (!node) return 0;
      const coverage = foregroundCoverageAt(x, y);
      if (coverage >= .28) {
        node.classList.add('behind-foreground');
        node.classList.toggle('foreground-heavy', coverage >= .55);
        node.style.setProperty('--foreground-coverage', coverage.toFixed(2));
      } else {
        clearForegroundOcclusion(node);
      }
      return coverage;
    }
    function drawRuleOverlay(ctx, rect) {
      if (!hdMap.showRules || !hdMap.enabled || !hdMap.meta || !hdMap.rules) return;
      const meta = hdMap.meta;
      const startX = Math.max(0, Math.floor(hdMap.camera.x / meta.ruleCellSize));
      const endX = Math.min(meta.ruleCols - 1, Math.floor((hdMap.camera.x + rect.width) / meta.ruleCellSize));
      const startY = Math.max(0, Math.floor(hdMap.camera.y / meta.ruleCellSize));
      const endY = Math.min(meta.ruleRows - 1, Math.floor((hdMap.camera.y + rect.height) / meta.ruleCellSize));
      ctx.save();
      for (let y = startY; y <= endY; y += 1) {
        for (let x = startX; x <= endX; x += 1) {
          const rule = hdMap.rules[y * meta.ruleCols + x];
          if (rule === 1) continue;
          if (rule === 0) ctx.fillStyle = 'rgba(255, 54, 54, .32)';
          else if (rule === 2) ctx.fillStyle = 'rgba(80, 150, 255, .30)';
          else if (rule === 3) ctx.fillStyle = 'rgba(255, 226, 70, .42)';
          else ctx.fillStyle = 'rgba(255,255,255,.22)';
          ctx.fillRect(x * meta.ruleCellSize - hdMap.camera.x, y * meta.ruleCellSize - hdMap.camera.y, meta.ruleCellSize, meta.ruleCellSize);
        }
      }
      drawDoorOverlay(ctx);
      ctx.restore();
    }
    function drawDoorOverlay(ctx) {
      if (!hdMap.showRules || !hdMap.enabled || !hdMap.doors.length) return;
      ctx.save();
      ctx.fillStyle = 'rgba(255, 226, 70, .42)';
      ctx.strokeStyle = 'rgba(255, 226, 70, .95)';
      hdMap.doors.forEach(door => {
        if (!door.rect) return;
        const left = door.rect.x1 - hdMap.camera.x;
        const top = door.rect.y1 - hdMap.camera.y;
        const width = Math.max(8, door.rect.x2 - door.rect.x1);
        const height = Math.max(8, door.rect.y2 - door.rect.y1);
        ctx.fillRect(left, top, width, height);
        ctx.strokeRect(left, top, width, height);
      });
      ctx.restore();
    }
    function loadTile(h, v) {
      const key = `${h},${v}`;
      if (hdMap.tileCache.has(key) || hdMap.loadingTiles.has(key)) return;
      hdMap.loadingTiles.add(key);
      const img = new Image();
      img.onload = () => {
        hdMap.loadingTiles.delete(key);
        hdMap.tileCache.set(key, img);
        drawHdMap();
      };
      img.onerror = () => {
        hdMap.loadingTiles.delete(key);
        log(`地图切片加载失败：${key}`, 'err');
      };
      img.src = `${mapHttpBase()}/maps/${hdMap.mapId}/tile/${h}/${v}.jpg`;
    }
    function updateMinimap() {
      if (!hdMap.enabled || !hdMap.meta) { hide('minimap'); return; }
      show('minimap');
      const canvas = $('minimapCanvas');
      const rect = canvas.parentElement.getBoundingClientRect();
      canvas.width = rect.width;
      canvas.height = rect.height;
      const ctx = canvas.getContext('2d');
      ctx.clearRect(0, 0, rect.width, rect.height);
      // Draw rules as minimap background
      if (hdMap.rules) {
        const scaleX = rect.width / hdMap.meta.ruleCols;
        const scaleY = rect.height / hdMap.meta.ruleRows;
        for (let y = 0; y < hdMap.meta.ruleRows; y += 2) {
          for (let x = 0; x < hdMap.meta.ruleCols; x += 2) {
            const rule = hdMap.rules[y * hdMap.meta.ruleCols + x];
            if (rule === 0) ctx.fillStyle = '#3a2a1a';
            else if (rule === 2) ctx.fillStyle = '#1a2a3a';
            else if (rule === 3) ctx.fillStyle = '#3a3a1a';
            else ctx.fillStyle = '#2a3a2a';
            ctx.fillRect(x * scaleX, y * scaleY, Math.max(1, scaleX * 2), Math.max(1, scaleY * 2));
          }
        }
      }
      // Draw doors
      if (hdMap.doors.length) {
        ctx.fillStyle = '#ffd27c';
        hdMap.doors.forEach(door => {
          if (!door.rect) return;
          const dx = door.rect.x1 / mapBounds.width * rect.width;
          const dy = door.rect.y1 / mapBounds.height * rect.height;
          const dw = Math.max(3, (door.rect.x2 - door.rect.x1) / mapBounds.width * rect.width);
          const dh = Math.max(3, (door.rect.y2 - door.rect.y1) / mapBounds.height * rect.height);
          ctx.fillRect(dx, dy, dw, dh);
        });
      }
      // Draw entities
      ctx.fillStyle = '#9cffb1';
      mapEntities.forEach(entity => {
        if (entity.type === 'npc') ctx.fillStyle = '#9cffb1';
        else if (entity.type === 'monster') ctx.fillStyle = '#ff8a80';
        else ctx.fillStyle = '#9db7ff';
        const ex = entity.x / mapBounds.width * rect.width;
        const ey = entity.y / mapBounds.height * rect.height;
        ctx.fillRect(ex - 1, ey - 1, 3, 3);
      });
      // Position player dot
      const dot = $('minimapDot');
      const px = currentPosition.x / mapBounds.width * rect.width;
      const py = currentPosition.y / mapBounds.height * rect.height;
      dot.style.left = `${px}px`;
      dot.style.top = `${py}px`;
      setText('minimapLabel', `${firstValue(currentRole, ['mapid', 'mapId'], '') || ''}`);
    }
    function getMapRule(x, y) {
      if (findDoorAt(x, y)) return 3;
      if (!hdMap.enabled || !hdMap.meta || !hdMap.rules) return null;
      const cellX = Math.floor(x / hdMap.meta.ruleCellSize);
      const cellY = Math.floor(y / hdMap.meta.ruleCellSize);
      return getCellRule(cellX, cellY);
    }
    function findDoorAt(x, y) {
      if (!hdMap.enabled || !hdMap.doors.length) return null;
      return hdMap.doors.find(door => door.rect && x >= door.rect.x1 && x <= door.rect.x2 && y >= door.rect.y1 && y <= door.rect.y2) || null;
    }
    function getCellRule(cellX, cellY) {
      if (!hdMap.enabled || !hdMap.meta || !hdMap.rules) return null;
      if (cellX < 0 || cellY < 0 || cellX >= hdMap.meta.ruleCols || cellY >= hdMap.meta.ruleRows) return null;
      return hdMap.rules[cellY * hdMap.meta.ruleCols + cellX];
    }
    function mapToCell(point) {
      const size = hdMap.meta?.ruleCellSize || 20;
      return { x: Math.floor(point.x / size), y: Math.floor(point.y / size) };
    }
    function cellToMapPoint(cell) {
      const size = hdMap.meta?.ruleCellSize || 20;
      return {
        x: Math.max(0, Math.min(mapBounds.width, cell.x * size + Math.floor(size / 2))),
        y: Math.max(0, Math.min(mapBounds.height, cell.y * size + Math.floor(size / 2))),
      };
    }
    function isWalkableCell(x, y) {
      if (!hdMap.enabled || !hdMap.meta || !hdMap.rules) return true;
      if (x < 0 || y < 0 || x >= hdMap.meta.ruleCols || y >= hdMap.meta.ruleRows) return false;
      return hdMap.rules[y * hdMap.meta.ruleCols + x] !== 0;
    }
    function nearestWalkablePoint(point, maxRadius = 10) {
      if (!hdMap.enabled || !hdMap.meta || !hdMap.rules) return point;
      const origin = mapToCell(point);
      if (isWalkableCell(origin.x, origin.y)) return point;
      for (let radius = 1; radius <= maxRadius; radius += 1) {
        let best = null;
        let bestDistance = Infinity;
        for (let y = origin.y - radius; y <= origin.y + radius; y += 1) {
          for (let x = origin.x - radius; x <= origin.x + radius; x += 1) {
            if (Math.abs(x - origin.x) !== radius && Math.abs(y - origin.y) !== radius) continue;
            if (!isWalkableCell(x, y)) continue;
            const distance = Math.hypot(x - origin.x, y - origin.y);
            if (distance < bestDistance) {
              best = { x, y };
              bestDistance = distance;
            }
          }
        }
        if (best) return cellToMapPoint(best);
      }
      return point;
    }
    function buildMovePath(startPoint, targetPoint) {
      if (!hdMap.enabled || !hdMap.meta || !hdMap.rules) return [targetPoint];
      const start = mapToCell(nearestWalkablePoint(startPoint));
      const target = mapToCell(nearestWalkablePoint(targetPoint));
      const cellPath = findCellPath(start, target);
      if (!cellPath.length) return [nearestWalkablePoint(targetPoint)];
      return compressPath(cellPath.map(cellToMapPoint));
    }
    function findCellPath(start, target) {
      if (!isWalkableCell(start.x, start.y) || !isWalkableCell(target.x, target.y)) return [];
      const cols = hdMap.meta.ruleCols;
      const rows = hdMap.meta.ruleRows;
      const key = (x, y) => y * cols + x;
      const targetKey = key(target.x, target.y);
      const open = [{ x: start.x, y: start.y, g: 0, f: Math.hypot(target.x - start.x, target.y - start.y) }];
      const cameFrom = new Map();
      const bestG = new Map([[key(start.x, start.y), 0]]);
      const closed = new Set();
      const directions = [
        [1, 0, 1], [-1, 0, 1], [0, 1, 1], [0, -1, 1],
        [1, 1, Math.SQRT2], [1, -1, Math.SQRT2], [-1, 1, Math.SQRT2], [-1, -1, Math.SQRT2],
      ];
      let guard = 0;
      while (open.length && guard < 12000) {
        guard += 1;
        let currentIndex = 0;
        for (let i = 1; i < open.length; i += 1) {
          if (open[i].f < open[currentIndex].f) currentIndex = i;
        }
        const current = open.splice(currentIndex, 1)[0];
        const currentKey = key(current.x, current.y);
        if (closed.has(currentKey)) continue;
        if (currentKey === targetKey) return reconstructCellPath(cameFrom, current);
        closed.add(currentKey);

        for (const [dx, dy, cost] of directions) {
          const nx = current.x + dx;
          const ny = current.y + dy;
          if (nx < 0 || ny < 0 || nx >= cols || ny >= rows || !isWalkableCell(nx, ny)) continue;
          if (dx && dy && (!isWalkableCell(current.x + dx, current.y) || !isWalkableCell(current.x, current.y + dy))) continue;
          const nextKey = key(nx, ny);
          if (closed.has(nextKey)) continue;
          const tentativeG = current.g + cost;
          if (tentativeG >= (bestG.get(nextKey) ?? Infinity)) continue;
          cameFrom.set(nextKey, current);
          bestG.set(nextKey, tentativeG);
          open.push({ x: nx, y: ny, g: tentativeG, f: tentativeG + Math.hypot(target.x - nx, target.y - ny) });
        }
      }
      return [];
    }
    function reconstructCellPath(cameFrom, current) {
      const cols = hdMap.meta.ruleCols;
      const path = [{ x: current.x, y: current.y }];
      let key = current.y * cols + current.x;
      while (cameFrom.has(key)) {
        current = cameFrom.get(key);
        path.push({ x: current.x, y: current.y });
        key = current.y * cols + current.x;
      }
      return path.reverse();
    }
    function compressPath(points) {
      if (points.length <= 2) return points;
      const result = [points[0]];
      let prevDx = Math.sign(points[1].x - points[0].x);
      let prevDy = Math.sign(points[1].y - points[0].y);
      for (let i = 2; i < points.length; i += 1) {
        const dx = Math.sign(points[i].x - points[i - 1].x);
        const dy = Math.sign(points[i].y - points[i - 1].y);
        if (dx !== prevDx || dy !== prevDy) {
          result.push(points[i - 1]);
          prevDx = dx;
          prevDy = dy;
        }
      }
      result.push(points[points.length - 1]);
      return result;
    }
    function send(action, params = '') {
      if (!ws || ws.readyState !== WebSocket.OPEN) { log('WebSocket 未连接', 'err'); return; }
      ws.send(JSON.stringify({ type: 'send', action, params }));
      log(`=> ${action}//${String(params).slice(0, 300)}`, 'send');
    }
    function sendUnencrypted(action, params = '') {
      if (!ws || ws.readyState !== WebSocket.OPEN) { log('WebSocket 未连接', 'err'); return; }
      ws.send(JSON.stringify({ type: 'sendUnencrypted', action, params }));
      log(`=> [plain] ${action}//${String(params).slice(0, 300)}`, 'send');
    }

    let reconnectTimer = null;
    let reconnectAttempts = 0;
    let connectPromise = null;
    let connectResolve = null;
    function isGameOnline() {
      return $('status').classList.contains('online');
    }
    function requestGameServerConnect() {
      ws.send(JSON.stringify({ type: 'connect', host: $('gameHost').value.trim(), port: Number($('gamePort').value) || 7100 }));
    }
    function connect() {
      if (reconnectTimer) { clearTimeout(reconnectTimer); reconnectTimer = null; }
      if (ws && ws.readyState === WebSocket.OPEN && isGameOnline()) return Promise.resolve(true);
      if (ws && ws.readyState === WebSocket.OPEN) {
        connectPromise = new Promise(resolve => { connectResolve = resolve; });
        requestGameServerConnect();
        return connectPromise;
      }
      if (ws && ws.readyState === WebSocket.CONNECTING) return connectPromise || Promise.resolve(false);
      const url = $('proxyUrl').value.trim();
      connectPromise = new Promise(resolve => { connectResolve = resolve; });
      ws = new WebSocket(url);
      log(`连接 Proxy：${url}`);
      ws.onopen = () => { reconnectAttempts = 0; log('WebSocket 已连接'); };
      ws.onclose = () => {
        setOnline(false);
        if (connectResolve) connectResolve(false);
        connectPromise = null;
        connectResolve = null;
        log('WebSocket 已断开', 'err');
        if (gameData && reconnectAttempts < 5) {
          reconnectAttempts += 1;
          const delay = Math.min(2000 * reconnectAttempts, 10000);
          log(`${delay / 1000} 秒后尝试重连（第 ${reconnectAttempts} 次）...`);
          reconnectTimer = setTimeout(connect, delay);
        }
      };
      ws.onerror = () => log('WebSocket 错误', 'err');
      ws.onmessage = event => handleProxyMessage(JSON.parse(event.data));
    }
    function disconnect() {
      if (ws) {
        ws.send(JSON.stringify({ type: 'disconnect' }));
        ws.close();
      }
    }
    function handleProxyMessage(msg) {
      if (msg.type === 'connected') {
        log(`Proxy session：${msg.sessionId}`);
        requestGameServerConnect();
        return;
      }
      if (msg.type === 'connectResult') {
        setOnline(!!msg.success);
        serverReady = false;
        log(msg.success ? `游戏服务已连接：${msg.host}:${msg.port}` : '游戏服务连接失败', msg.success ? 'sys' : 'err');
        setFlowStep(msg.success ? 'auth' : 'server', msg.success ? '服务器已连接，可以登录' : '连接失败，请检查 Proxy / GameServer');
        if (connectResolve) connectResolve(!!msg.success);
        connectPromise = null;
        connectResolve = null;
        return;
      }
      if (msg.type === 'disconnected') { setOnline(false); serverReady = false; log('游戏服务已断开', 'err'); return; }
      if (msg.type === 'error') { log(msg.message, 'err'); return; }
      if (msg.type === 'message') handleGameMessage(msg.action, msg.params || '');
    }
    function recordProtocolMessage(action, params) {
      const parsed = safeJson(params, params);
      panelState.raw[action] = parsed;
      panelState.protocolMessages.unshift({ action, title: protocolCatalogMap.get(action)?.title || action, time: new Date().toLocaleTimeString(), params: parsed });
      if (panelState.protocolMessages.length > 120) panelState.protocolMessages.length = 120;
    }
    function handleGameMessage(action, params) {
      log(`<= ${action}//${String(params).slice(0, 500)}`, 'recv');
      recordProtocolMessage(action, params);
      switch (action) {
        case PROTOCOL.VERSION:
          serverReady = true;
          log(`服务端版本：${params}`);
          flushPendingLogin();
          break;
        case PROTOCOL.LOGIN_SUCCESS:
          onLoginSuccess(params);
          break;
        case PROTOCOL.LOGIN_ERROR:
          log('登录失败：账号或密码错误/账号不存在', 'err');
          break;
        case PROTOCOL.LOGIN_INLINE:
          log('账号已在线或被顶号限制', 'err');
          break;
        case PROTOCOL.REGISTER_SUCCESS:
          log('注册成功，可以登录');
          activateLoginTab();
          $('loginUser').value = $('regUser').value;
          $('loginPwd').value = $('regPwd').value;
          break;
        case PROTOCOL.REGISTER_ERROR:
          log(`注册失败：${params || '未知错误'}`, 'err');
          break;
        case PROTOCOL.RET_AREA:
          onAreaList(params);
          break;
        case PROTOCOL.UID_AND_QID_FOR_ROLE:
          onRoleList(params);
          break;
        case PROTOCOL.CREATE_SUCCESS:
          onCreateSuccess(params);
          break;
        case PROTOCOL.CREATE_ERROR:
          log('创建角色失败：角色名可能重复或参数不完整', 'err');
          break;
        case PROTOCOL.ENTER_GAME:
          onEnterGame(params);
          break;
        case PROTOCOL.INTO_GAME:
          onMapRoles(params);
          break;
        case PROTOCOL.MOVE:
          onMove(params);
          break;
        case PROTOCOL.CHAT:
          onChat(params);
          break;
        case PROTOCOL.NPC_DIALOG:
          onNpcDialog(params);
          break;
        case PROTOCOL.USER_RETREAT:
          onUserRetreat(params);
          break;
        case PROTOCOL.MONSTER_REFRESH:
          onMonsterRefresh(params);
          break;
        case PROTOCOL.BATTLE_CONNECTION:
          onBattleConnection(params);
          break;
        case PROTOCOL.FIGHT_STATUS:
          onFightStatus(params);
          break;
        case PROTOCOL.FIGHT_ROUND_DEAL:
          onFightRoundDeal(params);
          break;
        case PROTOCOL.FIGHT_END:
          onFightEnd(params);
          break;
        case PROTOCOL.PROMPT:
        case PROTOCOL.TIP:
          log(params, 'sys');
          addChatLine(params);
          break;
        case 'friend':
          updatePanelCollection('friends', params, ['friendtables', 'friendList', 'friends', 'friend']);
          log(`好友列表数据已收到（${String(params).length} 字符）`, 'sys');
          break;
        case 'skill':
        case 'skilllearn':
          updatePanelCollection('skills', params, ['skillList', 'skills', 'skill']);
          renderBattleSkillOptions();
          log(`技能数据已收到（${String(params).length} 字符）`, 'sys');
          break;
        case 'mount':
          updatePanelCollection('mounts', params, ['mountList', 'mounts', 'mount']);
          refreshCompanionWindowIfOpen();
          log(`坐骑数据已收到`, 'sys');
          break;
        case 'pet':
          updatePanelCollection('pets', params, ['petList', 'pets', 'summoningList', 'summonList', 'bbList']);
          refreshCompanionWindowIfOpen();
          log(`召唤兽数据已收到（${String(params).length} 字符）`, 'sys');
          break;
        case 'packchange':
          updatePanelCollection('items', params, ['list', 'goods', 'goodsList', 'packRecord', 'packRecords']);
          renderItemSummary();
          refreshInventoryIfOpen();
          refreshTradeWindowIfOpen();
          log(`背包数据已收到（${String(params).length} 字符）`, 'sys');
          break;
        case 'rolechange':
          updateRolePanel(params);
          log(`角色数据已收到（${String(params).length} 字符）`, 'sys');
          break;
        case 'shop':
          panelState.raw.shop = safeJson(params, params);
          handleShopProtocol(panelState.raw.shop).catch(error => log(`商店数据处理失败：${(error && error.message) || error}`, 'err'));
          log(`商店数据已收到`, 'sys');
          break;
        case 'shopGood':
          panelState.raw.shopGood = safeJson(params, params);
          showShopDetail(panelState.raw.shopGood, '商店货物');
          log(`商店货物已收到`, 'sys');
          break;
        case 'shopPrice':
          panelState.raw.shopPrice = safeJson(params, params);
          showRawPanel('商店价格', panelState.raw.shopPrice);
          log(`商店价格已收到`, 'sys');
          break;
        case 'taskN':
          panelState.raw.task = safeJson(params, params);
          renderHudTasks(panelState.raw.task);
          if (taskWindowOpen()) renderTaskWindow();
          else showTaskWindow(panelState.raw.task);
          log(`任务数据已收到`, 'sys');
          break;
        case 'getthetask':
        case 'giveupthetask':
          panelState.raw[action] = safeJson(params, params);
          showRawPanel(action === 'getthetask' ? '领取任务结果' : '放弃任务结果', panelState.raw[action]);
          log(`任务操作回包：${action}`, 'sys');
          break;
        case 'npccure':
          panelState.raw.npccure = safeJson(params, params);
          showRawPanel('NPC治疗结果', panelState.raw.npccure);
          log('NPC治疗回包已收到', 'sys');
          break;
        case 'give':
          panelState.raw.give = safeJson(params, params);
          showRawPanel('给予物品结果', panelState.raw.give);
          log('给予物品回包已收到', 'sys');
          break;
        case 'extrattroper':
          onExtraAttrCandidate(params);
          break;
        case 'zhuanyi':
          panelState.raw.zhuanyi = safeJson(params, params);
          showRawPanel('属性转移结果', panelState.raw.zhuanyi);
          log('属性转移回包已收到', 'sys');
          break;
        case 'asset':
          onAssetUpdate(params);
          break;
        case 'applypay':
          panelState.raw.applypay = safeJson(params, params);
          showRawPanel('充值/VIP结果', panelState.raw.applypay);
          log('充值/VIP回包已收到', 'sys');
          break;
        case 'addgood':
          panelState.raw.addgood = safeJson(params, params);
          mergeAssetUpdate(panelState.raw.addgood);
          renderItemSummary();
          refreshInventoryIfOpen();
          refreshTradeWindowIfOpen();
          log('新增物品回包已收到', 'sys');
          break;
        case 'prompt':
          log(params, 'sys');
          break;
        default:
          handleGenericProtocolMessage(action, params);
          break;
      }
    }

    function handleGenericProtocolMessage(action, params) {
      const meta = protocolCatalogMap.get(action);
      const data = safeJson(params, params);
      if (action === 'serverstop' || action === 'serverstopDeleteRole') log(`服务端断开通知：${params}`, 'err');
      else if (action === 'team3') updatePanelCollection('team', params, ['team', 'teamList', 'teams', 'teamBean']);
      else if (action === 'ling' || action === 'updateling' || action === 'equipmentLing' || action === 'updatefa') updatePanelCollection('lings', params, ['lingList', 'lings', 'ling', 'fabaoList', 'fabao']);
      else if (action === 'Summonpet' || action === 'petchange' || action === 'petinfo' || action === 'summonpet') { updatePanelCollection('pets', params, ['petList', 'pets', 'summoningList', 'summonList', 'bbList', 'summoning']); refreshCompanionWindowIfOpen(); }
      else if (action === 'mountget' || action === 'mountcarry' || action === 'mountrelease' || action === 'addmountskill' || action === 'missmountskill' || action === 'changemountvalue') { updatePanelCollection('mounts', params, ['mountList', 'mounts', 'mount']); refreshCompanionWindowIfOpen(); }
      else if (action.startsWith('gang') || action === 'intogang' || action === 'givemoney') updatePanelCollection('gang', params, ['gangList', 'gang', 'gangs', 'members']);
      else if (action.startsWith('CBG') || action.endsWith('_inter')) updatePanelCollection('market', params, ['list', 'goods', 'orders', 'messages', 'salegoods']);
      else if (action.startsWith('team') || action === 'enlist' || action === 'transalllist' || action === 'stringTeamCaptain' || action === 'groupaccess' || action === 'teamexist') updatePanelCollection('team', params, ['team', 'teamList', 'teams', 'teamBean', 't']);
      else if (action === 'TransState' || action === 'TransGood' || action === 'stall' || action === 'stallget' || action === 'stallbuy' || action === 'stallstate') updatePanelCollection('trade', params, ['list', 'goods', 'stall', 'stalls']);
      else if (action.includes('grade') || action.includes('pack') || action === 'applypay') updatePanelCollection('vip', params, ['list', 'packs', 'gradePacks', 'payDays']);
      else if (action === 'prompt' || action === 'tip') addChatLine(params);
      log(`${meta ? meta.title : '未分类协议'}回包已记录：${action}`, 'sys');
      if (typeof data !== 'string' && (action === 'upRoleShow' || action === 'rolechange1')) updateRolePanel(JSON.stringify(data));
    }

    function updatePanelCollection(key, params, keys) {
      const data = safeJson(params, params);
      if (typeof data === 'string') {
        panelState.raw[key] = data;
        if (key === 'skills') {
          panelState.skills = parseSkillString(data);
          renderBattleSkillOptions();
        }
        if (['friends', 'team', 'gang', 'trade', 'shop'].includes(key) && data.trim()) {
          panelState[key] = [{ raw: data, name: '服务端回包', state: 'raw' }];
        }
        if (key === 'friends' || key === 'team') refreshSocialWindowIfOpen();
        if (key === 'gang') refreshGangWindowIfOpen();
        if (key === 'trade') refreshTradeWindowIfOpen();
        if (key === 'shop') refreshShopWindowIfOpen();
        return;
      }
      const found = firstValue(data, keys, null);
      panelState[key] = asArray(found || (Array.isArray(data) ? data : data));
      panelState.raw[key] = data;
      if (key === 'pets') updateHudPet();
      if (key === 'skills') renderBattleSkillOptions();
      if (key === 'friends' || key === 'team') refreshSocialWindowIfOpen();
      if (key === 'gang') refreshGangWindowIfOpen();
      if (key === 'trade') refreshTradeWindowIfOpen();
      if (key === 'shop') refreshShopWindowIfOpen();
    }
    function parseSkillString(value) {
      const text = String(value || '');
      if (!text.trim()) return [];
      const tokens = text.split(/[|,，、;\n\r\t]+/).map(item => item.trim()).filter(Boolean);
      const names = [];
      const seen = new Set();
      tokens.forEach(token => {
        const candidate = (token.match(/(?:skillname|skillName|name|技能名?)[:=]([^&^#]+)/i)?.[1] || token.split(/[=^#&]/).find(part => /[\u4e00-\u9fa5]{2,}/.test(part)) || '').trim();
        if (!/^[\u4e00-\u9fa5]{2,8}$/.test(candidate) || seen.has(candidate)) return;
        seen.add(candidate);
        names.push({ skillname: candidate, raw: token });
      });
      return names;
    }
    function updateRolePanel(params) {
      const data = safeJson(params, params);
      if (data && typeof data === 'object') {
        panelState.role = { ...panelState.role, ...(data.loginResult || data.role || data.roleInfo || data) };
        currentRole = { ...(currentRole || {}), ...panelState.role };
        renderAttrSummary();
        updateGameInfo(currentRole);
        refreshRoleWindowIfOpen();
      } else {
        panelState.raw.rolechange = data;
      }
    }
    function onExtraAttrCandidate(params) {
      const data = safeJson(params, params);
      panelState.raw.extrattroper = data;
      if (data && typeof data === 'object' && firstValue(data, ['rgid'], '')) {
        upsertById(panelState.refineCandidates, data, ['rgid']);
        showExtraAttrCandidate(data);
        log('炼化候选属性已收到', 'sys');
      } else {
        showRawPanel('额外属性操作', data);
        log('额外属性操作回包已收到', 'sys');
      }
    }
    function onAssetUpdate(params) {
      const data = safeJson(params, params);
      panelState.raw.asset = data;
      mergeAssetUpdate(data);
      renderAttrSummary();
      renderItemSummary();
      refreshInventoryIfOpen();
      refreshTradeWindowIfOpen();
      refreshRoleWindowIfOpen();
      refreshCompanionWindowIfOpen();
      if (currentRole) updateGameInfo(currentRole);
      log(`资产/背包更新已收到`, 'sys');
    }
    function mergeAssetUpdate(data) {
      if (!data || typeof data !== 'object') return;
      if (data.good) upsertItem(data.good);
      asArray(data.goods || data.goodList || data.list).forEach(upsertItem);
      if (data.pet) upsertById(panelState.pets, data.pet, ['sid', 'summoningid', 'id']);
      if (data.mount) upsertById(panelState.mounts, data.mount, ['mid', 'mountid', 'id']);
      if (data.loginResult || data.role || data.roleInfo) {
        panelState.role = { ...panelState.role, ...(data.loginResult || data.role || data.roleInfo) };
        currentRole = { ...(currentRole || {}), ...panelState.role };
      }
      parseAssetDataString(data.data || data.Data || '').forEach(change => applyAssetChange(change));
      if (data.msg) addChatLine(data.msg, '系统');
    }
    function upsertItem(item) {
      if (!item || typeof item !== 'object') return;
      upsertById(panelState.items, item, ['rgid', 'Rgid', 'goodstableId', 'id']);
    }
    function upsertById(list, item, keys) {
      const id = String(firstValue(item, keys, ''));
      if (!id) return;
      const index = list.findIndex(current => String(firstValue(current, keys, '')) === id);
      if (Number(firstValue(item, ['usetime', 'count', 'num', 'sum'], 1)) <= 0 && keys.includes('rgid')) {
        if (index >= 0) list.splice(index, 1);
        return;
      }
      if (index >= 0) list[index] = { ...list[index], ...item };
      else list.unshift(item);
    }
    function parseAssetDataString(text) {
      return String(text || '').split('|').flatMap(part => part.split('#')).filter(Boolean).map(part => {
        const [key, ...rest] = part.split('=');
        return { key, value: rest.join('=') };
      });
    }
    function applyAssetChange({ key, value }) {
      if (!key) return;
      const prefix = key[0];
      const id = key.slice(1);
      if (prefix === 'G') {
        const item = panelState.items.find(current => String(itemRgid(current)) === id);
        if (item) {
          item.usetime = Number(value) || 0;
          if (item.usetime <= 0) panelState.items = panelState.items.filter(current => String(itemRgid(current)) !== id);
        }
      } else if (prefix === 'D') panelState.role.gold = Number(panelState.role.gold || 0) + Number(value || 0);
      else if (prefix === 'X') panelState.role.codecard = Number(panelState.role.codecard || 0) + Number(value || 0);
      else if (prefix === 'S') panelState.role.savegold = Number(panelState.role.savegold || 0) + Number(value || 0);
      else if (prefix === 'C') panelState.role.money = Number(panelState.role.money || 0) + Number(value || 0);
    }

    async function ensureConnectedForLogin() {
      if (ws && ws.readyState === WebSocket.OPEN && $('status').classList.contains('online')) return true;
      setFlowStep('server', '正在连接推荐服务器...');
      const ok = await connect();
      if (!ok) {
        setFlowStep('server', '连接失败，请检查 Proxy / GameServer');
        return false;
      }
      setFlowStep('auth', '连接成功，等待服务端版本');
      return true;
    }
    async function login() {
      loginState.username = $('loginUser').value.trim();
      loginState.password = $('loginPwd').value;
      pendingLogin = JSON.stringify({ username: loginState.username, password: loginState.password });
      const ok = await ensureConnectedForLogin();
      if (!ok) return;
      setFlowStep('auth', '正在登录...');
      flushPendingLogin();
    }
    function flushPendingLogin() {
      if (!pendingLogin) return;
      if (!serverReady) {
        log('等待服务端 version 后再发送登录');
        setFlowStep('auth', '等待服务端版本...');
        return;
      }
      send(PROTOCOL.LOGIN, pendingLogin);
      pendingLogin = null;
    }
    function register() {
      const username = $('regUser').value.trim();
      const userpwd = $('regPwd').value;
      const safety = $('regSafety').value;
      const tuiji = $('regTuiji').value.trim();
      send(PROTOCOL.REGISTER, JSON.stringify({ username, userpwd, safety, tuiji }));
    }
    function onLoginSuccess(params) {
      const data = safeJson(params, null);
      if (data && typeof data === 'object') {
        loginState.userId = String(firstValue(data, ['userid', 'userId', 'user_id'], ''));
        loginState.areaId = String(firstValue(data, ['atid', 'areaId', 'qid'], ''));
        loginState.flag = String(firstValue(data, ['flag'], '0'));
        roles = data.roleList || data.roles || data.loginResults || (Array.isArray(data) ? data : []);
        log(`登录成功：userId=${loginState.userId || '-'}, area=${loginState.areaId || '-'}, roles=${roles.length}`);
        setFlowStep('role');
        hide('connectView');
        hide('authView');
        hide('areaView');
        show('roleView');
        renderRoles();
        return;
      }
      const parts = params.split('|');
      loginState.userId = parts[0] || '';
      loginState.areaId = parts[1] || '';
      loginState.flag = parts[2] || '0';
      log(`登录成功：userId=${loginState.userId}, lastArea=${loginState.areaId || '-'}, flag=${loginState.flag}`);
      setFlowStep('area');
      hide('connectView');
      hide('authView');
      show('areaView');
      send(PROTOCOL.GET_AREA, JSON.stringify({ userId: loginState.userId }));
      renderAreas(localAreas);
    }
    function onAreaList(params) {
      const areas = safeJson(params, localAreas);
      renderAreas(areas);
      if (Array.isArray(areas) && areas.length === 1) {
        const id = String(firstValue(areas[0], ['RA_ID', 'ra_ID', 'ot_areaid', 'id'], ''));
        const name = String(firstValue(areas[0], ['RA_NAME', 'ra_NAME', 'ot_areaname', 'name'], `区服 ${id}`));
        selectArea({ id, name });
      }
    }
    function renderAreas(list) {
      const areas = Array.isArray(list) && list.length ? list : localAreas;
      $('areaList').innerHTML = '';
      areas.forEach(area => {
        const id = String(firstValue(area, ['RA_ID', 'ra_ID', 'ot_areaid', 'id'], loginState.areaId || '100'));
        const name = String(firstValue(area, ['RA_NAME', 'ra_NAME', 'ot_areaname', 'name'], `区服 ${id}`));
        const region = String(firstValue(area, ['RE_NAME', 're_NAME', 'region'], '天界'));
        const div = document.createElement('div');
        div.className = 'area';
        div.dataset.areaId = id;
        if (selectedArea && String(selectedArea.id) === id) div.classList.add('selected');
        div.title = `${region} / ${name} / ${id}`;
        const title = document.createElement('b');
        title.textContent = name;
        const meta = document.createElement('div');
        meta.className = 'role-meta';
        meta.textContent = `区服ID：${id} / 大区：${region}`;
        div.append(title, meta);
        div.onclick = () => selectArea({ id, name, region });
        $('areaList').appendChild(div);
      });
    }
    function selectArea(area) {
      selectedArea = area;
      document.querySelectorAll('.area').forEach(el => el.classList.toggle('selected', el.dataset.areaId === String(area.id)));
      log(`选择区服：${area.name} (${area.id})`);
      setFlowStep('role', `正在读取 ${area.name} 角色列表...`);
      send(PROTOCOL.UID_AND_QID_FOR_ROLE, JSON.stringify({ uid: loginState.userId, qid: area.id }));
    }
    function onRoleList(params) {
      const data = safeJson(params, {});
      roles = data.roleList || data.roles || data.loginResults || (Array.isArray(data) ? data : []);
      setFlowStep('role');
      hide('connectView');
      hide('authView');
      hide('areaView');
      show('roleView');
      renderRoles();
    }
    function renderRoles() {
      selectedRole = null;
      $('enterBtn').disabled = true;
      $('roleList').innerHTML = '';
      if (!roles.length) {
        const empty = document.createElement('div');
        empty.className = 'role empty-role';
        empty.textContent = '当前区服没有角色，请创建角色。';
        $('roleList').appendChild(empty);
        updateSelectedRolePreview(null);
        return;
      }
      roles.forEach((role, index) => {
        const id = String(firstValue(role, ['role_id', 'roleId', 'id'], ''));
        const name = String(firstValue(role, ['rolename', 'name'], `角色 ${index + 1}`));
        const div = document.createElement('div');
        div.className = 'role';
        div.dataset.roleId = id;
        const title = document.createElement('div');
        title.className = 'role-name';
        title.textContent = name;
        const meta = document.createElement('div');
        meta.className = 'role-meta';
        meta.textContent = `ID：${id} / 等级：${firstValue(role, ['grade', 'level'], 0)} / 种族：${firstValue(role, ['race_name', 'race', 'race_id'], '-')} / 地图：${firstValue(role, ['mapid', 'mapId'], '-')}`;
        div.append(title, meta);
        div.onclick = () => {
          document.querySelectorAll('.role').forEach(el => el.classList.remove('selected'));
          div.classList.add('selected');
          selectedRole = role;
          $('enterBtn').disabled = false;
          updateSelectedRolePreview(role);
        };
        $('roleList').appendChild(div);
        if (index === 0) div.click();
      });
    }
    function updateSelectedRolePreview(role) {
      if (!$('selectedRoleName')) return;
      if (!role) {
        $('selectedRoleName').textContent = '暂无角色';
        $('selectedRoleMeta').textContent = '请创建角色后进入游戏';
        $('selectedRoleSprite').src = tcpFrameUrl('stand', 0, 0, DEFAULT_ROLE_SKIN);
        return;
      }
      const name = String(firstValue(role, ['rolename', 'name'], '未命名'));
      const level = firstValue(role, ['grade', 'level'], 0);
      const race = firstValue(role, ['race_name', 'race', 'race_id'], '-');
      const map = firstValue(role, ['mapid', 'mapId'], '-');
      const skin = resolveRoleSkin(role);
      $('selectedRoleName').textContent = name;
      $('selectedRoleMeta').textContent = `等级 ${level} / 种族 ${race} / 地图 ${map}`;
      $('selectedRoleSprite').src = tcpFrameUrl('stand', 0, 0, skin);
    }
    function updateCreateRolePreview(speciesId) {
      if (!$('createRoleSprite')) return;
      const [name, id] = speciesEntryById(speciesId);
      const profile = speciesProfile(id);
      $('createRoleName').textContent = name;
      $('createRoleMeta').textContent = `${profile.race} / ${profile.style} / ${profile.desc}`;
      $('createRoleSprite').src = tcpFrameUrl('stand', 0, 0, speciesSkin(id));
    }
    function selectCreateSpecies(speciesId) {
      const id = String(speciesId || species[0][1]);
      if ($('speciesId')) $('speciesId').value = id;
      document.querySelectorAll('.create-species-card').forEach(card => {
        card.classList.toggle('selected', card.dataset.speciesId === id);
      });
      updateCreateRolePreview(id);
    }
    function renderCreateRoleOptions() {
      const select = $('speciesId');
      const list = $('createSpeciesList');
      if (!select || !list) return;
      const current = select.value || species[0][1];
      select.innerHTML = '';
      list.innerHTML = '';
      species.forEach(([name, id]) => {
        const profile = speciesProfile(id);
        const option = document.createElement('option');
        option.value = id;
        option.textContent = `${name} (${id})`;
        select.appendChild(option);

        const card = document.createElement('button');
        card.type = 'button';
        card.className = 'create-species-card';
        card.dataset.speciesId = id;
        const title = document.createElement('b');
        title.textContent = name;
        const meta = document.createElement('span');
        meta.textContent = `${profile.race} / ${profile.style}`;
        card.append(title, meta);
        card.onclick = () => selectCreateSpecies(id);
        list.appendChild(card);
      });
      selectCreateSpecies(species.some(([, id]) => String(id) === String(current)) ? current : species[0][1]);
    }
    function showCreateRole() {
      setFlowStep('create');
      renderCreateRoleOptions();
      hide('connectView');
      hide('authView');
      hide('areaView');
      hide('roleView');
      show('createRoleView');
    }
    function createRole() {
      const rolename = $('roleName').value.trim();
      const species_id = $('speciesId').value;
      if (!rolename) {
        setFlowStep('create', '请先输入角色名');
        log('创建角色失败：角色名不能为空', 'err');
        return;
      }
      const payload = {
        user_id: loginState.userId,
        userName: loginState.username,
        userPwd: loginState.password,
        species_id,
        race_id: species_id,
        rolename,
        title: '天启部落一员',
        serverMeString: selectedArea?.id || loginState.areaId
      };
      send(PROTOCOL.CREATE_ROLE, JSON.stringify(payload));
    }
    function onCreateSuccess(params) {
      const role = safeJson(params, null);
      if (role) {
        roles.push(role);
        log(`创建角色成功：${role.rolename || role.role_id}`);
      } else {
        log('创建角色成功，重新拉取角色列表');
      }
      hide('createRoleView');
      setFlowStep('role');
      show('roleView');
      if (role) renderRoles(); else send(PROTOCOL.UID_AND_QID_FOR_ROLE, JSON.stringify({ uid: loginState.userId, qid: selectedArea?.id || loginState.areaId }));
    }
    function enterGame() {
      if (!selectedRole) return;
      const id = String(selectedRole.role_id || selectedRole.roleId || selectedRole.id || '');
      send(PROTOCOL.ENTER_GAME, id);
    }
    function onEnterGame(params) {
      gameData = safeJson(params, {});
      currentRole = gameData.loginResult || selectedRole || {};
      const roleShows = collectRoleShows(gameData);
      setFlowStep('game');
      hide('launcherView');
      hide('roleView');
      hide('createRoleView');
      show('gameView');
      loadMapView(firstValue(currentRole, ['mapid', 'mapId']));
      updateGameInfo(currentRole);
      renderGameSummaries(gameData);
      updateMapBounds(currentRole, roleShows);
      renderScene({ roleShows, monster: gameData.monster, stallBeans: gameData.stalls || gameData.stallBeans, npcs: gameData.npcs || gameData.npcList });
      log('进入游戏成功，已收到 enterGame 初始化数据');
    }
    function onMapRoles(params) {
      const data = safeJson(params, {});
      const roleShows = collectRoleShows(data);
      if (Number(data.ismap || data.isMap || 0) === 1) {
        const selfShow = findSelfRoleShow(roleShows) || data.loginResult || data.role || {};
        currentRole = { ...currentRole, ...selfShow };
        updateGameInfo(currentRole);
        loadMapView(firstValue(currentRole, ['mapid', 'mapId']));
        resetSceneOverlays();
      }
      updateMapBounds(currentRole, roleShows);
      renderScene({ roleShows, monster: data.monster, stallBeans: data.stallBeans || data.stalls, npcs: data.npcs || data.npcList });
      log(`地图角色/场景同步：${Object.keys(data).join(', ')}`);
    }
    function findSelfRoleShow(roleShows) {
      const myName = String(firstValue(currentRole, ['rolename', 'name'], ''));
      const myId = String(firstValue(currentRole, ['role_id', 'roleId', 'id'], ''));
      return roleShows.find(role => String(firstValue(role, ['rolename', 'name'], '')) === myName || String(firstValue(role, ['role_id', 'roleId', 'id'], '')) === myId) || null;
    }
    function resetSceneOverlays() {
      mapEntities.clear();
      entityDomNodes.clear();
      $('entityLayer').innerHTML = '';
      entityAnimations.forEach(id => cancelAnimationFrame(id));
      entityAnimations.clear();
      lastDoorTrigger = { key: '', time: 0 };
      hide('moveMarker');
      closeNpcDialog();
    }
    function updateGameInfo(role) {
      setText('gameRoleName', firstValue(role, ['rolename', 'name']));
      setText('gameLevel', firstValue(role, ['grade', 'level']));
      if (!$('gameMap').textContent.includes(String(firstValue(role, ['mapid', 'mapId'], '')))) {
        setText('gameMap', firstValue(role, ['mapid', 'mapId']));
      }
      const x = Number(firstValue(role, ['x', 'X'], 0));
      const y = Number(firstValue(role, ['y', 'Y'], 0));
      currentPosition = { x, y };
      setText('gamePos', `${x || '-'}, ${y || '-'}`);
      const hp = firstValue(role, ['hp'], '-');
      const maxHp = firstValue(role, ['maxhp', 'maxHp', 'hp_z'], '-');
      const mp = firstValue(role, ['mp'], '-');
      const maxMp = firstValue(role, ['maxmp', 'maxMp', 'mp_z'], '-');
      setText('gameHp', `${hp} / ${maxHp}`);
      setText('gameMp', `${mp} / ${maxMp}`);
      setRatioBar('hudHpBar', hp, maxHp);
      setRatioBar('hudMpBar', mp, maxMp);
      setImageSource('hudRoleAvatar', resolveRoleHead(role), DEFAULT_ROLE_HEAD);
      positionAvatar(x, y);
      updateAvatarSprite();
    }
    function renderGameSummaries(data) {
      mergePanelData(data);
      renderAttrSummary();
      renderItemSummary();
      updateEntitySummary();
      updateHudPet();
      renderHudTasks();
    }
    function mergePanelData(data = {}) {
      panelState.raw = { ...panelState.raw, ...data };
      panelState.role = { ...panelState.role, ...(data.loginResult || data.role || data.roleInfo || {}) };
      const items = firstValue(data, ['list', 'goods', 'goodsList', 'packRecord', 'packRecords'], null);
      if (items) panelState.items = asArray(items);
      const pets = firstValue(data, ['petList', 'pets', 'summoningList', 'summonList', 'bbList'], null);
      if (pets) panelState.pets = asArray(pets);
      const mounts = firstValue(data, ['mountList', 'mounts', 'mount'], null);
      if (mounts) panelState.mounts = asArray(mounts);
      const skills = firstValue(data, ['skillList', 'skills', 'skill'], null);
      if (skills) {
        panelState.skills = asArray(skills);
        renderBattleSkillOptions();
      }
      const friends = firstValue(data, ['friendList', 'friends', 'friend'], null);
      if (friends) panelState.friends = asArray(friends);
      currentRole = { ...(currentRole || {}), ...panelState.role };
    }
    function renderAttrSummary() {
      const attrs = roleAttributeRows(panelState.role).slice(0, 16);
      $('attrSummary').innerHTML = '';
      attrs.forEach(([label, value]) => {
        const div = document.createElement('div');
        div.className = 'summary-item';
        div.textContent = `${label}：${value || '-'}`;
        div.onclick = () => showRoleDetail();
        $('attrSummary').appendChild(div);
      });
    }
    function renderItemSummary() {
      const items = panelState.items.slice(0, 20).map((item, index) => {
        const name = firstValue(item, ['goodsname', 'goodName', 'name', 'skin'], '物品');
        const count = firstValue(item, ['usetime', 'count', 'num', 'sum'], 1);
        const level = firstValue(item, ['grade', 'level', 'quality'], '');
        return { text: `${name}${level ? ' Lv' + level : ''} x${count}`, onclick: () => showItemDetail(index) };
      });
      clearAndFill('itemSummary', items, '背包暂无物品');
    }
    function updateHudPet() {
      const pet = panelState.pets.find(item => String(firstValue(item, ['status', 'state', 'isfight', 'fight'], '')).match(/^(1|true|出战)$/i)) || panelState.pets[0];
      const name = pet ? firstValue(pet, ['summoningname', 'petName', 'name', 'skin'], '召唤兽') : '未出战';
      const level = pet ? firstValue(pet, ['grade', 'level'], '') : '';
      setTextOptional('hudPetName', level ? `${name} Lv.${level}` : name);
      setImageSource('hudPetAvatar', pet ? companionItemIcon(pet, 'pets') : DEFAULT_PET_HEAD, DEFAULT_PET_HEAD);
    }
    function renderHudTasks(data = panelState.raw.task) {
      const el = $('hudTaskList');
      if (!el) return;
      let tasks = [];
      if (typeof data === 'string') {
        tasks = parseTaskString(data);
      } else if (data && typeof data === 'object') {
        tasks = Array.isArray(data) ? data : asArray(data.tasks || data.taskList || data.list);
      }
      if (!tasks.length) {
        el.textContent = '暂无任务数据';
        return;
      }
      el.innerHTML = tasks.slice(0, 4).map((task, index) => {
        const title = firstValue(task, ['title', 'taskName', 'name', 'taskId', 'id'], `任务${index + 1}`);
        const progress = firstValue(task, ['progressText', 'progress', 'taskProgress', 'stateText', 'taskState', 'state'], '');
        return `<div class="hud-task-item">${escapeHtml(title)}${progress ? `<span>${escapeHtml(progress)}</span>` : ''}</div>`;
      }).join('');
    }
    function roleAttributeRows(role) {
      return [
        ['角色ID', firstValue(role, ['role_id', 'roleId', 'id'])],
        ['名称', firstValue(role, ['rolename', 'name'])],
        ['种族', firstValue(role, ['race_name', 'racename', 'race_id'])],
        ['称号', firstValue(role, ['title'])],
        ['性别', firstValue(role, ['sex'])],
        ['等级', firstValue(role, ['grade', 'level'])],
        ['经验', firstValue(role, ['experience', 'exp'])],
        ['金币', firstValue(role, ['gold', 'money'])],
        ['仙玉', firstValue(role, ['codecard'])],
        ['存款', firstValue(role, ['savegold'])],
        ['HP', `${firstValue(role, ['hp'], '-')}/${firstValue(role, ['maxhp', 'maxHp', 'hp_z'], '-')}`],
        ['MP', `${firstValue(role, ['mp'], '-')}/${firstValue(role, ['maxmp', 'maxMp', 'mp_z'], '-')}`],
        ['根骨', firstValue(role, ['bone'])],
        ['灵性', firstValue(role, ['spir'])],
        ['力量', firstValue(role, ['power'])],
        ['敏捷', firstValue(role, ['speed'])],
        ['修为', firstValue(role, ['xiuwei'])],
        ['PK值', firstValue(role, ['pkrecord'])],
        ['帮派', firstValue(role, ['gangname']) || '无'],
        ['活跃度', firstValue(role, ['activity'])],
      ];
    }
    function showRoleDetail() {
      showRoleWindow();
    }
    function showRoleRawDetail() {
      const preferred = roleAttributeRows(panelState.role).map(([label]) => [label, [label]]);
      showDetail('角色属性', renderDetailGrid(roleAttributeRows(panelState.role)) + '<div style="height:10px"></div>' + renderDetailGrid(objectRows(panelState.role, preferred)));
    }
    function roleWindowOpen() {
      const modal = $('roleModal');
      return modal && !modal.classList.contains('hidden');
    }
    function showRoleWindow() {
      renderRoleWindow();
      show('roleModal');
      playSfx('click');
    }
    function closeRoleWindow() {
      hide('roleModal');
    }
    function refreshRoleWindowIfOpen() {
      if (roleWindowOpen()) renderRoleWindow();
    }
    function renderRoleWindow() {
      const role = { ...(currentRole || {}), ...panelState.role };
      const name = firstValue(role, ['rolename', 'name'], '角色');
      const level = firstValue(role, ['grade', 'level'], '-');
      const race = firstValue(role, ['race_name', 'racename', 'race_id'], '-');
      const title = firstValue(role, ['title'], '');
      const hp = firstValue(role, ['hp'], '-');
      const maxHp = firstValue(role, ['maxhp', 'maxHp', 'hp_z'], '-');
      const mp = firstValue(role, ['mp'], '-');
      const maxMp = firstValue(role, ['maxmp', 'maxMp', 'mp_z'], '-');
      setTextOptional('roleWindowName', name);
      setTextOptional('roleWindowMeta', `Lv.${level} · ${race}${title ? ` · ${title}` : ''}`);
      setTextOptional('roleWindowStats', `金币 ${summarizeValue(firstValue(role, ['gold', 'money'], '-'))} / 仙玉 ${summarizeValue(firstValue(role, ['codecard'], '-'))}`);
      setTextOptional('roleWindowHpText', `HP ${hp} / ${maxHp}`);
      setTextOptional('roleWindowMpText', `MP ${mp} / ${maxMp}`);
      setRatioBar('roleWindowHpBar', hp, maxHp);
      setRatioBar('roleWindowMpBar', mp, maxMp);
      const sprite = $('roleWindowSprite');
      if (sprite) sprite.src = tcpFrameUrl('stand', 0, 0, resolveRoleSkin(role));
      renderRoleResourcePills(role);
      renderRoleAttrGrid(role);
      renderRoleEquipmentList();
    }
    function renderRoleResourcePills(role) {
      const el = $('roleResourcePills');
      if (!el) return;
      const rows = [
        ['金币', firstValue(role, ['gold', 'money'])],
        ['仙玉', firstValue(role, ['codecard'])],
        ['存款', firstValue(role, ['savegold'])],
        ['经验', firstValue(role, ['experience', 'exp'])],
      ];
      el.innerHTML = '';
      rows.forEach(([label, value]) => {
        const pill = document.createElement('div');
        pill.className = 'role-resource-pill';
        const key = document.createElement('b');
        key.textContent = label;
        const val = document.createElement('span');
        val.textContent = summarizeValue(value);
        pill.append(key, val);
        el.appendChild(pill);
      });
    }
    function renderRoleAttrGrid(role) {
      const el = $('roleAttrGrid');
      if (!el) return;
      el.innerHTML = '';
      roleAttributeRows(role).forEach(([label, value]) => {
        const row = document.createElement('div');
        row.className = 'role-attr-item';
        const key = document.createElement('b');
        key.textContent = label;
        const val = document.createElement('span');
        val.textContent = summarizeValue(value);
        row.append(key, val);
        el.appendChild(row);
      });
    }
    function renderRoleEquipmentList() {
      const el = $('roleEquipmentList');
      if (!el) return;
      const equipped = panelState.items.filter(item => Number(firstValue(item, ['status'], 0)) === 1);
      el.innerHTML = '';
      if (!equipped.length) {
        const empty = document.createElement('div');
        empty.className = 'role-equipment-empty';
        empty.textContent = '暂无已穿戴装备';
        el.appendChild(empty);
        return;
      }
      equipped.forEach(item => {
        const button = document.createElement('button');
        button.type = 'button';
        button.className = 'role-equipment-item';
        button.onclick = () => {
          inventoryState.selectedRgid = String(itemRgid(item));
          showInventoryWindow();
        };
        const name = document.createElement('b');
        name.textContent = inventoryItemName(item);
        const meta = document.createElement('span');
        meta.textContent = `类型 ${summarizeValue(firstValue(item, ['type', 'goodstype'], '-'))}`;
        button.append(name, meta);
        el.appendChild(button);
      });
    }
    function showItemDetail(index = -1) {
      const preferred = [
        ['名称', ['goodsname', 'goodName', 'name']], ['数量', ['usetime', 'count', 'num', 'sum']], ['等级', ['grade', 'level', 'quality']],
        ['物品ID', ['rgid', 'goodsid', 'goodstableId', 'id']], ['类型', ['type', 'goodstype']], ['位置', ['pos', 'position']], ['说明', ['instruction', 'text', 'value']]
      ];
      if (index >= 0 && panelState.items[index]) {
        const item = panelState.items[index];
        showDetail('物品详情', renderDetailGrid(objectRows(item, preferred)) + renderItemActions(item, index));
      } else {
        const equipped = panelState.items.filter(item => Number(firstValue(item, ['status'], 0)) === 1);
        const unequipped = panelState.items.filter(item => Number(firstValue(item, ['status'], 0)) !== 1);
        const equippedHtml = equipped.length ? `<div class="mini-title">已穿戴/使用中</div>${renderActionCards(equipped, ['goodsname', 'goodName', 'name', 'skin'], preferred, (item, i) => renderItemActions(item, `eq${i}`))}` : '';
        const bagHtml = `<div class="mini-title">背包物品</div>${renderActionCards(unequipped, ['goodsname', 'goodName', 'name', 'skin'], preferred, renderItemActions)}`;
        showDetail('背包', equippedHtml + bagHtml);
      }
    }
    function inventoryItems(options = {}) {
      const items = panelState.items.filter(item => item && typeof item === 'object');
      return options.battleOnly ? items.filter(isBattleUsableItem) : items;
    }
    function inventoryIsOpen() {
      const modal = $('inventoryModal');
      return modal && !modal.classList.contains('hidden');
    }
    function inventoryItemKey(item, index) {
      const rgid = itemRgid(item);
      return rgid ? `rgid:${rgid}` : `index:${index}`;
    }
    function inventoryItemName(item) {
      return firstValue(item, ['goodsname', 'goodName', 'name', 'goodsName', 'skin'], '物品');
    }
    if (!window.DHXY_JM_SUM) throw new Error('DHXY_JM_SUM utility is not loaded');
    const jmEncodeCount = window.DHXY_JM_SUM.encodeCount;
    const jmDecodeCount = window.DHXY_JM_SUM.decodeCount;
    function itemStoredUsetime(item) {
      const raw = firstValue(item, ['usetime'], '');
      return raw === '' ? null : Number(raw);
    }
    function outboundUsetimeForItem(item, count) {
      const stored = itemStoredUsetime(item);
      const shouldEncode = stored !== null && jmDecodeCount(stored) !== null;
      return shouldEncode ? jmEncodeCount(count) : count;
    }
    function inventoryItemCount(item) {
      const raw = Number(firstValue(item, ['usetime', 'count', 'num', 'sum'], 1)) || 1;
      const decoded = jmDecodeCount(raw);
      return Math.max(1, decoded !== null ? decoded : raw);
    }
    function inventoryItemType(item) {
      return firstValue(item, ['type', 'goodstype', 'goodsType', 'kind'], '');
    }
    function inventoryItemValue(item) {
      return firstValue(item, ['value', 'Value', 'instruction', 'text'], '');
    }
    function itemGoodsId(item) {
      return firstValue(item, ['goodsid', 'goodsId', 'goodId', 'templateId', 'gid'], '');
    }
    function isPetSkillBookItem(item) {
      const type = Number(inventoryItemType(item));
      if (type === 503 || type === 2326 || type === 939) return true;
      const name = String(inventoryItemName(item) || '');
      return /技能书|聚魄丹|启灵/.test(name);
    }
    function skillIdFromItemValue(value) {
      const text = String(value || '').trim();
      if (!text) return '';
      const named = text.match(/(?:skillid|技能|skill|id)\s*[=:]\s*(\d+)/i);
      if (named) return named[1];
      const direct = text.match(/\b([1-9]\d{2,4})\b/);
      return direct ? direct[1] : '';
    }
    function itemGoodLock(item) {
      return Number(firstValue(item, ['goodlock', 'goodLock', 'lock', 'islock'], 0)) || 0;
    }
    function isBattleUsableItem(item) {
      if (!item || !itemRgid(item) || !firstValue(item, ['role_id', 'roleId'], '') || itemGoodLock(item) === 1) return false;
      const type = Number(inventoryItemType(item));
      if (type !== 0 && type !== 1) return false;
      return !!String(inventoryItemValue(item) || '').trim();
    }
    function inventoryItemIcon(item) {
      const raw = String(firstValue(item, ['icon', 'Icon', 'iconPath', 'img', 'image', 'skin', 'goodsid', 'goodsId', 'goodId'], '')).trim();
      if (!raw) return '';
      if (/^https?:\/\//i.test(raw) || raw.startsWith('/')) return raw;
      if (/\.png$/i.test(raw)) return raw.includes('/') ? `/assets/img/${raw.replace(/^\/+/, '')}` : `/assets/img/item/${raw}`;
      const match = raw.match(/\d+/);
      return match ? `/assets/img/item/${match[0]}.png` : '';
    }
    function inventoryQualityClass(item) {
      const raw = String(firstValue(item, ['quality', 'grade', 'color', 'rare', 'rarity'], '')).trim();
      if (!raw) return 'q1';
      const number = Number(raw);
      if (Number.isFinite(number)) return `q${Math.max(1, Math.min(5, number))}`;
      if (/神|仙|珍|橙|金/.test(raw)) return 'q5';
      if (/紫|高级|稀有/.test(raw)) return 'q4';
      if (/蓝|精良/.test(raw)) return 'q3';
      if (/绿|优秀/.test(raw)) return 'q2';
      return 'q1';
    }
    function selectedInventoryEntry(items = inventoryItems()) {
      let index = items.findIndex((item, itemIndex) => inventoryItemKey(item, itemIndex) === inventoryState.selectedRgid || String(itemRgid(item)) === String(inventoryState.selectedRgid));
      if (index < 0 && items.length) index = 0;
      if (index >= 0) inventoryState.selectedRgid = inventoryItemKey(items[index], index);
      return { item: index >= 0 ? items[index] : null, index };
    }
    function showInventoryWindow(options = {}) {
      inventoryState.battleMode = !!options.battleMode;
      const items = inventoryItems({ battleOnly: inventoryState.battleMode });
      const selected = selectedInventoryEntry(items);
      if (!selected.item && items[0]) inventoryState.selectedRgid = inventoryItemKey(items[0], 0);
      renderInventoryWindow();
      show('inventoryModal');
      playSfx('click');
    }
    function closeInventoryWindow() {
      inventoryState.battleMode = false;
      hide('inventoryModal');
    }
    function selectInventoryItem(key) {
      inventoryState.selectedRgid = String(key || '');
      renderInventoryWindow();
    }
    function refreshInventoryIfOpen() {
      if (inventoryIsOpen()) renderInventoryWindow();
    }
    function renderInventoryWindow() {
      const grid = $('inventoryGrid');
      const stats = $('inventoryStats');
      if (!grid || !stats) return;
      const items = inventoryItems({ battleOnly: inventoryState.battleMode });
      const allItems = inventoryItems();
      const equippedCount = allItems.filter(item => Number(firstValue(item, ['status'], 0)) === 1).length;
      stats.textContent = inventoryState.battleMode ? `战斗药品 ${items.length} 件 / 背包 ${allItems.length} 件` : `${allItems.length} 件物品 / ${equippedCount} 件已穿戴`;
      const selected = selectedInventoryEntry(items);
      const slotCount = Math.max(40, Math.ceil(Math.max(items.length, 1) / 8) * 8);
      grid.innerHTML = '';
      for (let index = 0; index < slotCount; index += 1) {
        const item = items[index];
        const slot = document.createElement('button');
        slot.type = 'button';
        slot.className = 'inventory-slot';
        if (!item) {
          slot.classList.add('empty');
          slot.setAttribute('aria-label', '空格子');
          grid.appendChild(slot);
          continue;
        }
        const key = inventoryItemKey(item, index);
        const name = inventoryItemName(item);
        const count = inventoryItemCount(item);
        const equipped = Number(firstValue(item, ['status'], 0)) === 1;
        slot.classList.add(inventoryQualityClass(item));
        if (inventoryState.battleMode && isBattleUsableItem(item)) slot.classList.add('battle-usable');
        if (key === inventoryState.selectedRgid) slot.classList.add('selected');
        slot.title = name;
        slot.setAttribute('aria-label', name);
        slot.onclick = () => selectInventoryItem(key);
        const icon = inventoryItemIcon(item);
        if (icon) {
          const img = document.createElement('img');
          img.src = icon;
          img.alt = '';
          img.onerror = () => img.remove();
          slot.appendChild(img);
        }
        const shortName = document.createElement('span');
        shortName.className = 'inventory-slot-name';
        shortName.textContent = name;
        slot.appendChild(shortName);
        if (count > 1) {
          const badge = document.createElement('b');
          badge.className = 'inventory-count';
          badge.textContent = String(count);
          slot.appendChild(badge);
        }
        if (equipped) {
          const mark = document.createElement('i');
          mark.className = 'inventory-equipped';
          mark.textContent = '装';
          slot.appendChild(mark);
        }
        grid.appendChild(slot);
      }
      renderInventoryDetail(selected.item, selected.index);
    }
    function renderInventoryDetail(item, index) {
      const title = $('inventoryDetailTitle');
      const meta = $('inventoryDetailMeta');
      const rows = $('inventoryDetailRows');
      const actions = $('inventoryActions');
      if (!title || !meta || !rows || !actions) return;
      rows.innerHTML = '';
      actions.innerHTML = '';
      if (!item) {
        title.textContent = inventoryState.battleMode ? '请选择战斗药品' : '请选择物品';
        meta.textContent = inventoryState.battleMode ? '当前只显示 type=0/1 且带 value 的可战斗使用药品' : '点击左侧格子查看详情和操作';
        return;
      }
      const name = inventoryItemName(item);
      const rgid = itemRgid(item);
      const type = inventoryItemType(item);
      const count = inventoryItemCount(item);
      const status = Number(firstValue(item, ['status'], 0)) === 1 ? '已穿戴/使用中' : '背包中';
      title.textContent = name;
      meta.textContent = `${status}${type !== '' ? ` · 类型 ${type}` : ''}${rgid ? ` · ${rgid}` : ''}`;
      const preferred = [
        ['数量', count],
        ['等级/品质', firstValue(item, ['grade', 'level', 'quality'], '')],
        ['物品ID', rgid],
        ['模板ID', firstValue(item, ['goodsid', 'goodsId', 'goodId'], '')],
        ['类型', type],
        ['位置', firstValue(item, ['pos', 'position'], '')],
        ['说明', firstValue(item, ['instruction', 'text', 'value'], '')],
      ];
      preferred.filter(([, value]) => value !== undefined && value !== null && value !== '').forEach(([label, value]) => {
        const row = document.createElement('div');
        row.className = 'inventory-row';
        const key = document.createElement('b');
        key.textContent = label;
        const val = document.createElement('span');
        val.textContent = summarizeValue(value);
        row.append(key, val);
        rows.appendChild(row);
      });
      renderInventoryActionControls(actions, item, index);
    }
    function renderInventoryActionControls(container, item, index) {
      const rgid = itemRgid(item);
      if (!rgid) {
        container.innerHTML = '<div class="inventory-action-empty">该物品缺少 rgid，暂不能操作。</div>';
        return;
      }
      const type = Number(firstValue(item, ['type', 'goodstype'], 0)) || 0;
      const count = inventoryItemCount(item);
      const argInput = document.createElement('input');
      argInput.placeholder = '可选参数/目标ID';
      const addButton = (label, handler, className = '') => {
        const button = document.createElement('button');
        button.type = 'button';
        button.textContent = label;
        if (className) button.className = className;
        button.onclick = handler;
        container.appendChild(button);
        return button;
      };
      if (inventoryState.battleMode) {
        if (isBattleUsableItem(item)) {
          addButton('对当前目标使用', () => useBattleItem(item), 'primary');
        } else {
          const note = document.createElement('div');
          note.className = 'inventory-action-empty';
          note.textContent = '该物品不是 PC 客户端允许的战斗药品。';
          container.appendChild(note);
        }
        return;
      }
      if (isEquipmentType(type)) {
        addButton(Number(firstValue(item, ['status'], 0)) === 1 ? '卸下' : '穿戴', () => toggleEquipItem(rgid, Number(firstValue(item, ['status'], 0)) === 1 ? 0 : 1), 'primary');
      }
      addButton('使用', () => useRoleItem(rgid, argInput.value.trim()), 'primary');
      if (type === 112 || type === 113 || type === 88 || type === 99 || type === 111) addButton('使用卡片', () => useRoleItem(rgid, argInput.value.trim()));
      container.appendChild(argInput);
      if (panelState.pets.length) {
        const petSelect = document.createElement('select');
        panelState.pets.forEach((pet, petIndex) => {
          const option = document.createElement('option');
          option.value = String(firstValue(pet, ['sid', 'summoningid', 'id'], ''));
          option.textContent = firstValue(pet, ['summoningname', 'petName', 'name'], `召唤兽${petIndex + 1}`);
          petSelect.appendChild(option);
        });
        container.appendChild(petSelect);
        addButton('用于召唤兽', () => useItemOnPet(rgid, petSelect.value));
        if (isPetSkillBookItem(item)) {
          addButton('召唤兽学技能', async () => {
            const pet = panelState.pets.find(current => String(companionId(current, 'pets')) === String(petSelect.value));
            await learnPetSkillFromBook(item, pet);
          }, 'primary');
        }
      }
      const recycleCount = document.createElement('input');
      recycleCount.type = 'number';
      recycleCount.min = '1';
      recycleCount.max = String(count);
      recycleCount.value = '1';
      recycleCount.className = 'inventory-count-input';
      container.appendChild(recycleCount);
      addButton('回收', () => sendGiveItem(rgid, Number(recycleCount.value) || 1, 1, ''));
      addButton('给予', () => requestNpcGive('背包'));
      addButton('高级', () => showAdvancedItemOps(rgid));
      addButton('丢弃', () => discardItem(rgid), 'danger');
    }
    function renderItemActions(item, index) {
      const rgid = itemRgid(item);
      if (!rgid) return '';
      const type = Number(firstValue(item, ['type', 'goodstype'], 0)) || 0;
      const max = Math.max(1, Number(firstValue(item, ['usetime', 'count', 'num', 'sum'], 1)) || 1);
      const safeRgid = escapeHtml(String(rgid));
      const targetInput = `<input id="itemUseArg${index}" placeholder="可选参数/目标ID" style="width:116px;">`;
      const petTarget = panelState.pets.length ? `<select id="itemPetTarget${index}" style="width:120px;">${panelState.pets.map((pet, petIndex) => `<option value="${escapeHtml(String(firstValue(pet, ['sid', 'summoningid', 'id'], '')))}">${escapeHtml(firstValue(pet, ['summoningname', 'petName', 'name'], `召唤兽${petIndex + 1}`))}</option>`).join('')}</select>` : '';
      const petButton = petTarget ? `${petTarget}<button type="button" onclick="useItemOnPet('${safeRgid}', document.getElementById('itemPetTarget${index}').value)">用于召唤兽</button>` : '';
      const equipButton = isEquipmentType(type) ? `<button type="button" onclick="toggleEquipItem('${safeRgid}', ${Number(firstValue(item, ['status'], 0)) === 1 ? 0 : 1})">${Number(firstValue(item, ['status'], 0)) === 1 ? '卸下' : '穿戴'}</button>` : '';
      const cardButton = type === 112 || type === 113 || type === 88 || type === 99 || type === 111 ? `<button type="button" onclick="useRoleItem('${safeRgid}', document.getElementById('itemUseArg${index}')?.value.trim() || '')">使用卡片</button>` : '';
      return `<div class="detail-actions">${equipButton}<button type="button" onclick="useRoleItem('${safeRgid}', document.getElementById('itemUseArg${index}')?.value.trim() || '')">使用</button>${cardButton}${targetInput}${petButton}<input id="itemRecycleCount${index}" type="number" min="1" max="${max}" value="1" style="width:72px;"><button type="button" onclick="sendGiveItem('${safeRgid}', Number(document.getElementById('itemRecycleCount${index}').value)||1, 1, '')">回收</button><button type="button" onclick="requestNpcGive('背包')">更多给予</button><button type="button" onclick="showAdvancedItemOps('${safeRgid}')">高级</button><button type="button" onclick="discardItem('${safeRgid}')">丢弃</button></div>`;
    }
    function showAdvancedItemOps(rgid) {
      const item = panelState.items.find(current => String(itemRgid(current)) === String(rgid));
      if (!item) return log('找不到物品，无法打开高级操作', 'err');
      const candidates = panelState.items.filter(current => String(itemRgid(current)) !== String(rgid) && itemRgid(current));
      const options = candidates.map(current => `<option value="${escapeHtml(String(itemRgid(current)))}">${escapeHtml(firstValue(current, ['goodsname', 'goodName', 'name'], itemRgid(current)))}</option>`).join('');
      const name = escapeHtml(firstValue(item, ['goodsname', 'goodName', 'name'], rgid));
      showDetail('高级物品操作', `
        <div class="detail-card">
          <div class="detail-card-title">目标物品：${name}</div>
          ${renderDetailGrid(objectRows(item, [['物品ID', ['rgid', 'Rgid', 'goodstableId', 'id']], ['类型', ['type', 'goodstype']], ['数量', ['usetime', 'count', 'num', 'sum']]]))}
          <div class="detail-actions">
            <select id="advancedOpType">
              <option value="14">炼化候选</option>
              <option value="17">宝石合成</option>
              <option value="101">强化宝石合成</option>
              <option value="103">强化镶嵌</option>
              <option value="104">强化开孔</option>
            </select>
            <select id="advancedMaterial">${options || '<option value="">无可选材料</option>'}</select>
            <input id="advancedCount" type="number" min="1" value="1" style="width:72px;" title="强化宝石合成数量">
            <button type="button" onclick="sendAdvancedItemOp('${escapeHtml(String(rgid))}', Number(document.getElementById('advancedOpType').value), document.getElementById('advancedMaterial').value, Number(document.getElementById('advancedCount').value)||1)">提交</button>
            <button type="button" onclick="showSuitItemOps('${escapeHtml(String(rgid))}')">套装</button>
            <button type="button" onclick="showTransferItemOps('${escapeHtml(String(rgid))}')">转移</button>
          </div>
          <div class="detail-empty">高级操作会消耗材料，提交前请确认目标物品和材料顺序。</div>
        </div>`);
    }
    function itemOptionList(excludeRgid = '') {
      return panelState.items.filter(current => String(itemRgid(current)) !== String(excludeRgid) && itemRgid(current)).map(current => `<option value="${escapeHtml(String(itemRgid(current)))}">${escapeHtml(firstValue(current, ['goodsname', 'goodName', 'name'], itemRgid(current)))}</option>`).join('');
    }
    function showSuitItemOps(rgid) {
      const item = panelState.items.find(current => String(itemRgid(current)) === String(rgid));
      if (!item) return log('找不到物品，无法打开套装操作', 'err');
      showDetail('套装操作', `
        <div class="detail-card">
          <div class="detail-card-title">目标物品：${escapeHtml(firstValue(item, ['goodsname', 'goodName', 'name'], rgid))}</div>
          ${renderDetailGrid(objectRows(item, [['物品ID', ['rgid', 'Rgid', 'goodstableId', 'id']], ['类型', ['type', 'goodstype']]]))}
          <div class="detail-actions">
            <select id="suitOpType">
              <option value="5">拆解套装</option>
              <option value="6">转移套装到材料装备</option>
              <option value="1">洗炼并立即替换</option>
              <option value="2">洗炼候选</option>
              <option value="3">套装升级</option>
            </select>
            <select id="suitMaterial">${itemOptionList(rgid) || '<option value="">无可选目标/材料</option>'}</select>
            <button type="button" onclick="sendSuitItemOp('${escapeHtml(String(rgid))}', Number(document.getElementById('suitOpType').value), document.getElementById('suitMaterial').value)">提交套装操作</button>
          </div>
          <div class="detail-empty">套装转移时：当前物品是来源套装，材料下拉框是目标非套装装备；拆解/洗炼/升级通常只使用当前物品。</div>
        </div>`);
    }
    function sendSuitItemOp(rgid, type, materialRgid = '') {
      if (!rgid) return log('套装操作缺少目标物品', 'err');
      const goods = [Number(rgid)].filter(Boolean);
      if (Number(type) === 6) {
        if (!materialRgid) return log('套装转移需要选择目标装备', 'err');
        goods.push(Number(materialRgid));
      }
      send('suitoperate', JSON.stringify({ type: Number(type), goods }));
      log(`提交套装操作：type=${type}, goods=${goods.join(',')}`);
    }
    function showTransferItemOps(rgid) {
      const item = panelState.items.find(current => String(itemRgid(current)) === String(rgid));
      if (!item) return log('找不到物品，无法打开属性转移', 'err');
      showDetail('属性转移', `
        <div class="detail-card">
          <div class="detail-card-title">来源物品：${escapeHtml(firstValue(item, ['goodsname', 'goodName', 'name'], rgid))}</div>
          ${renderDetailGrid(objectRows(item, [['物品ID', ['rgid', 'Rgid', 'goodstableId', 'id']], ['类型', ['type', 'goodstype']], ['属性', ['value']]]))}
          <div class="detail-actions">
            <select id="transferType"><option value="1">炼化属性</option><option value="2">炼器属性</option></select>
            <select id="transferTarget">${itemOptionList(rgid) || '<option value="">无可选目标</option>'}</select>
            <input id="transferLock" type="number" min="0" value="0" style="width:72px;" title="源属性序号，从0开始">
            <button type="button" onclick="sendTransferItemOp('${escapeHtml(String(rgid))}', document.getElementById('transferTarget').value, Number(document.getElementById('transferType').value), Number(document.getElementById('transferLock').value)||0)">提交转移</button>
          </div>
          <div class="detail-empty">属性转移会消耗来源装备；lock 是源属性序号，从 0 开始。</div>
        </div>`);
    }
    function sendTransferItemOp(sourceRgid, targetRgid, type = 1, lock = 0) {
      if (!sourceRgid || !targetRgid) return log('属性转移需要来源和目标物品', 'err');
      const payload = { rgids: `${sourceRgid}|${targetRgid}`, type: Number(type) || 1, lock: Math.max(0, Number(lock) || 0) };
      send('zhuanyi', JSON.stringify(payload));
      log(`提交属性转移：${payload.rgids}, type=${payload.type}, lock=${payload.lock}`);
    }
    function sendAdvancedItemOp(rgid, type, materialRgid = '', count = 1) {
      if (!rgid) return log('高级操作缺少目标物品', 'err');
      const goods = [Number(rgid)].filter(Boolean);
      if (materialRgid) goods.push(Number(materialRgid));
      if ((type === 14 || type === 17 || type === 103 || type === 104) && goods.length < 2) return log('该高级操作需要选择一个材料物品', 'err');
      const payload = { type: Number(type), goods };
      if (type === 14 || type === 101) payload.jade = { suitid: Math.max(0, Number(count) || 0) };
      log(`提交高级物品操作：type=${payload.type}, goods=${goods.join(',')}`);
      send('suitoperate', JSON.stringify(payload));
    }
    function showExtraAttrCandidate(candidate) {
      const rgid = firstValue(candidate, ['rgid'], '');
      const item = panelState.items.find(current => String(itemRgid(current)) === String(rgid));
      const attr = String(firstValue(candidate, ['newAttr'], '') || '');
      const rows = attr.split('&').filter(Boolean).map(part => {
        const [key, ...rest] = part.split('=');
        return [key, rest.join('=') || '-'];
      });
      showDetail('炼化候选属性', `
        <div class="detail-card">
          <div class="detail-card-title">${escapeHtml(firstValue(item, ['goodsname', 'goodName', 'name'], rgid))}</div>
          ${renderDetailGrid(rows)}
          <div class="detail-actions">
            <button type="button" onclick="acceptExtraAttrCandidate('${escapeHtml(String(rgid))}', ${Number(firstValue(candidate, ['type'], 1)) || 1})">替换为候选属性</button>
            <button type="button" onclick="showItemDetail()">暂不替换</button>
          </div>
          <div class="detail-empty">确认后会发送 extrattroper，只提交 rgid 和 type，服务端会使用内存中的候选属性。</div>
        </div>`);
    }
    function acceptExtraAttrCandidate(rgid, type = 1) {
      if (!rgid) return log('缺少候选属性物品 ID', 'err');
      send('extrattroper', JSON.stringify({ rgid: Number(rgid), type: Number(type) || 1 }));
      panelState.refineCandidates = panelState.refineCandidates.filter(candidate => String(firstValue(candidate, ['rgid'], '')) !== String(rgid));
      log(`确认替换炼化候选属性：${rgid}`);
    }
    function isEquipmentType(type) {
      return [800, 600, 601, 602, 603, 604, 605, 606, 607, 608, 609, 610, 611, 612, 520, 8888, 6500, 6600, 6601, 6700, 6701, 6800, 6900, 7000, 7001, 7002, 7003, 7004, 8868, 8869, 8870, 8871, 8872, 927, 928, 929, 930, 931].includes(Number(type));
    }
    function useRoleItem(rgid, arg = '') {
      if (!rgid) return log('物品缺少 rgid，无法使用', 'err');
      const params = arg ? `${rgid}|${arg}` : String(rgid);
      log(`使用人物物品：${params}`);
      send('user', params);
    }
    function useItemOnPet(rgid, petId) {
      if (!rgid) return log('物品缺少 rgid，无法用于召唤兽', 'err');
      if (!petId) return log('缺少召唤兽 ID，无法使用', 'err');
      log(`召唤兽使用物品：good=${rgid}, pet=${petId}`);
      send('userpet', `${rgid}|${petId}`);
    }
    async function resolvePetSkillBookSkillId(item) {
      const direct = skillIdFromItemValue(inventoryItemValue(item));
      if (direct) return direct;
      const goodsId = String(itemGoodsId(item) || '');
      if (!goodsId) return '';
      const goodsData = await loadGoodsMetadata();
      const goods = goodsData?.allGoodsMap?.[goodsId];
      return skillIdFromItemValue(firstValue(goods || {}, ['value', 'Value'], ''));
    }
    async function learnPetSkillFromBook(item, pet) {
      const rgid = itemRgid(item);
      const petId = companionId(pet, 'pets');
      if (!rgid) return log('技能书缺少 rgid，无法学习', 'err');
      if (!petId) return log('召唤兽缺少 ID，无法学习技能', 'err');
      const skillId = await resolvePetSkillBookSkillId(item);
      const payload = skillId ? `${rgid}|${petId}|${skillId}` : `${rgid}|${petId}`;
      log(`召唤兽学习技能：pet=${petId}, book=${rgid}${skillId ? `, skill=${skillId}` : ''}`);
      send('userpet', payload);
    }
    function toggleEquipItem(rgid, status) {
      const item = panelState.items.find(current => String(itemRgid(current)) === String(rgid));
      if (!item) return log('找不到装备物品，无法切换状态', 'err');
      const next = { ...item, status: Number(status) };
      const payload = { I: 1, list: [next] };
      upsertItem(next);
      renderItemSummary();
      refreshInventoryIfOpen();
      refreshRoleWindowIfOpen();
      log(`${status === 1 ? '穿戴' : '卸下'}装备：${firstValue(item, ['goodsname', 'name'], rgid)}`);
      send('packchange', JSON.stringify(payload));
    }
    function discardItem(rgid) {
      const item = panelState.items.find(current => String(itemRgid(current)) === String(rgid));
      if (!item) return log('找不到物品，无法丢弃', 'err');
      const name = firstValue(item, ['goodsname', 'goodName', 'name'], rgid);
      if (!confirm(`确定丢弃 ${name}？该操作会消耗/删除该物品。`)) return;
      const next = { ...item, usetime: 0 };
      const payload = { I: 1, list: [next] };
      panelState.items = panelState.items.filter(current => String(itemRgid(current)) !== String(rgid));
      renderItemSummary();
      refreshInventoryIfOpen();
      refreshRoleWindowIfOpen();
      log(`丢弃物品：${name}`);
      send('packchange', JSON.stringify(payload));
      if (!inventoryIsOpen()) showItemDetail();
    }
    function showPetDetail() {
      showCompanionWindow('pets');
    }
    function showPetRawDetail() {
      const preferred = [
        ['名称', ['summoningname', 'petName', 'name']], ['等级', ['grade', 'level']], ['亲密', ['friendliness', 'friend']],
        ['HP', ['hp', 'basishp']], ['MP', ['mp', 'basismp']], ['攻击', ['ap', 'basisap']], ['速度', ['sp', 'basissp']], ['成长率', ['growlevel', 'grow']]
      ];
      showDetail('召唤兽', renderDetailCards(panelState.pets, ['summoningname', 'petName', 'name', 'skin'], preferred));
    }
    function showMountDetail() {
      showCompanionWindow('mounts');
    }
    function showMountRawDetail() {
      const preferred = [
        ['名称', ['mountname', 'mountName', 'name']], ['等级', ['mountlvl', 'level', 'grade']], ['熟练', ['proficiency', 'skill']],
        ['力量', ['power']], ['灵性', ['spir']], ['根骨', ['bone']], ['敏捷', ['speed']], ['坐骑ID', ['mid', 'mountid', 'id']]
      ];
      showDetail('坐骑', renderDetailCards(panelState.mounts, ['mountname', 'mountName', 'name', 'skin'], preferred));
    }
    function companionWindowOpen() {
      const modal = $('companionModal');
      return modal && !modal.classList.contains('hidden');
    }
    function normalizeCompanionTab(tab) {
      return tab === 'mounts' ? 'mounts' : 'pets';
    }
    function companionListItems(tab = companionState.tab) {
      return (normalizeCompanionTab(tab) === 'mounts' ? panelState.mounts : panelState.pets).filter(item => item && typeof item === 'object');
    }
    function companionId(item, tab = companionState.tab) {
      return normalizeCompanionTab(tab) === 'mounts'
        ? firstValue(item, ['mid', 'mountid', 'mountId', 'id'], '')
        : firstValue(item, ['sid', 'summoningid', 'summoningId', 'petId', 'id'], '');
    }
    function companionItemKey(item, index, tab = companionState.tab) {
      const id = companionId(item, tab);
      return id ? `${normalizeCompanionTab(tab)}:${id}` : `${normalizeCompanionTab(tab)}:index:${index}`;
    }
    function companionSelectedKey(tab = companionState.tab) {
      return normalizeCompanionTab(tab) === 'mounts' ? companionState.selectedMount : companionState.selectedPet;
    }
    function setCompanionSelectedKey(tab, key) {
      if (normalizeCompanionTab(tab) === 'mounts') companionState.selectedMount = String(key || '');
      else companionState.selectedPet = String(key || '');
    }
    function companionItemName(item, tab = companionState.tab, index = 0) {
      return normalizeCompanionTab(tab) === 'mounts'
        ? firstValue(item, ['mountname', 'mountName', 'name', 'skin'], `坐骑${index + 1}`)
        : firstValue(item, ['summoningname', 'petName', 'name', 'skin'], `召唤兽${index + 1}`);
    }
    function companionItemLevel(item, tab = companionState.tab) {
      return normalizeCompanionTab(tab) === 'mounts'
        ? firstValue(item, ['mountlvl', 'level', 'grade'], '-')
        : firstValue(item, ['grade', 'level'], '-');
    }
    function companionItemIcon(item, tab = companionState.tab) {
      const normalizedTab = normalizeCompanionTab(tab);
      const raw = String(firstValue(item, ['icon', 'Icon', 'iconPath', 'img', 'image', 'skin', 'shape', 'model'], '')).trim();
      if (normalizedTab === 'mounts') {
        if (/^https?:\/\//i.test(raw) || raw.startsWith('/')) return raw;
        if (/\.png$/i.test(raw) && raw.includes('/')) return `/assets/img/${raw.replace(/^\/+/, '')}`;
        return '/assets/img/item/zuoqi.png';
      }
      const digits = (raw.match(/\d+/) || [])[0];
      if (/^https?:\/\//i.test(raw) || raw.startsWith('/')) return raw;
      if (/\.png$/i.test(raw)) return raw.includes('/') ? `/assets/img/${raw.replace(/^\/+/, '')}` : `/assets/img/head/${raw}`;
      if (!digits) return DEFAULT_PET_HEAD;
      return `/assets/img/head/${digits}.png`;
    }
    function selectedCompanionEntry(tab = companionState.tab, items = companionListItems(tab)) {
      const selected = companionSelectedKey(tab);
      let index = items.findIndex((item, itemIndex) => {
        const key = companionItemKey(item, itemIndex, tab);
        const id = companionId(item, tab);
        return key === selected || String(id) === selected;
      });
      if (index < 0 && items.length) index = 0;
      if (index >= 0) setCompanionSelectedKey(tab, companionItemKey(items[index], index, tab));
      return { item: index >= 0 ? items[index] : null, index };
    }
    function showCompanionWindow(tab = 'pets') {
      companionState.tab = normalizeCompanionTab(tab);
      selectedCompanionEntry(companionState.tab);
      renderCompanionWindow();
      show('companionModal');
      playSfx('click');
    }
    function closeCompanionWindow() {
      hide('companionModal');
    }
    function refreshCompanionWindowIfOpen() {
      if (companionWindowOpen()) renderCompanionWindow();
    }
    function selectCompanionTab(tab) {
      companionState.tab = normalizeCompanionTab(tab);
      selectedCompanionEntry(companionState.tab);
      renderCompanionWindow();
    }
    function selectCompanionItem(key) {
      setCompanionSelectedKey(companionState.tab, key);
      renderCompanionWindow();
    }
    function renderCompanionWindow() {
      const tab = normalizeCompanionTab(companionState.tab);
      const list = $('companionList');
      const stats = $('companionStats');
      if (!list || !stats) return;
      const pets = companionListItems('pets');
      const mounts = companionListItems('mounts');
      stats.textContent = `${pets.length} 个召唤兽 / ${mounts.length} 个坐骑`;
      $('companionPetTab')?.classList.toggle('active', tab === 'pets');
      $('companionMountTab')?.classList.toggle('active', tab === 'mounts');
      setTextOptional('companionTitle', tab === 'mounts' ? '坐骑' : '召唤兽');
      const items = tab === 'mounts' ? mounts : pets;
      const selected = selectedCompanionEntry(tab, items);
      list.innerHTML = '';
      if (!items.length) {
        const empty = document.createElement('div');
        empty.className = 'companion-empty';
        empty.textContent = tab === 'mounts' ? '暂无坐骑数据，点击刷新获取。' : '暂无召唤兽数据，点击刷新获取。';
        list.appendChild(empty);
      } else {
        items.forEach((item, index) => {
          const key = companionItemKey(item, index, tab);
          const button = document.createElement('button');
          button.type = 'button';
          button.className = 'companion-card';
          if (key === companionSelectedKey(tab)) button.classList.add('selected');
          button.onclick = () => selectCompanionItem(key);
          const avatar = document.createElement('span');
          avatar.className = 'companion-avatar';
          const img = document.createElement('img');
          img.src = companionItemIcon(item, tab);
          img.alt = '';
          img.onerror = () => img.remove();
          avatar.appendChild(img);
          const body = document.createElement('span');
          body.className = 'companion-card-body';
          const name = document.createElement('b');
          name.textContent = companionItemName(item, tab, index);
          const meta = document.createElement('span');
          const id = companionId(item, tab) || '-';
          const level = companionItemLevel(item, tab);
          meta.textContent = `Lv.${level} · ID ${id}`;
          body.append(name, meta);
          button.append(avatar, body);
          list.appendChild(button);
        });
      }
      renderCompanionDetail(selected.item, selected.index, tab);
    }
    function renderCompanionDetail(item, index, tab = companionState.tab) {
      const title = $('companionDetailTitle');
      const meta = $('companionDetailMeta');
      const rows = $('companionDetailRows');
      const actions = $('companionActions');
      if (!title || !meta || !rows || !actions) return;
      rows.innerHTML = '';
      actions.innerHTML = '';
      if (!item) {
        title.textContent = normalizeCompanionTab(tab) === 'mounts' ? '请选择坐骑' : '请选择召唤兽';
        meta.textContent = '左侧列表为空时，点击刷新向服务端拉取数据。';
        return;
      }
      const normalizedTab = normalizeCompanionTab(tab);
      const id = companionId(item, normalizedTab);
      title.textContent = companionItemName(item, normalizedTab, index);
      meta.textContent = `Lv.${companionItemLevel(item, normalizedTab)}${id ? ` · ID ${id}` : ''}`;
      const preferred = normalizedTab === 'mounts'
        ? [
          ['坐骑ID', id],
          ['等级', companionItemLevel(item, normalizedTab)],
          ['熟练', firstValue(item, ['proficiency', 'skill', 'exp'], '')],
          ['根骨', firstValue(item, ['bone'], '')],
          ['灵性', firstValue(item, ['spir'], '')],
          ['力量', firstValue(item, ['power'], '')],
          ['敏捷', firstValue(item, ['speed'], '')],
          ['技能', firstValue(item, ['skills', 'skillList', 'skillname'], '')],
        ]
        : [
          ['召唤兽ID', id],
          ['等级', companionItemLevel(item, normalizedTab)],
          ['亲密', firstValue(item, ['friendliness', 'friend'], '')],
          ['成长率', firstValue(item, ['growlevel', 'grow'], '')],
          ['HP', `${firstValue(item, ['hp', 'basishp'], '-')}/${firstValue(item, ['maxhp', 'hp_z'], '-')}`],
          ['MP', `${firstValue(item, ['mp', 'basismp'], '-')}/${firstValue(item, ['maxmp', 'mp_z'], '-')}`],
          ['攻击', firstValue(item, ['ap', 'basisap', 'power'], '')],
          ['速度', firstValue(item, ['sp', 'basissp', 'speed'], '')],
        ];
      preferred.filter(([, value]) => value !== undefined && value !== null && value !== '').forEach(([label, value]) => {
        const row = document.createElement('div');
        row.className = 'inventory-row';
        const key = document.createElement('b');
        key.textContent = label;
        const val = document.createElement('span');
        val.textContent = summarizeValue(value);
        row.append(key, val);
        rows.appendChild(row);
      });
      renderCompanionActions(actions, item, normalizedTab);
    }
    function appendCompanionButton(container, label, handler, className = '') {
      const button = document.createElement('button');
      button.type = 'button';
      button.textContent = label;
      if (className) button.className = className;
      button.onclick = handler;
      container.appendChild(button);
      return button;
    }
    function appendItemSelect(container, idPrefix, predicate = null) {
      const items = inventoryItems().filter(item => itemRgid(item) && (!predicate || predicate(item)));
      if (!items.length) return null;
      const select = document.createElement('select');
      select.title = '选择背包物品';
      items.forEach((item, index) => {
        const option = document.createElement('option');
        option.value = String(itemRgid(item));
        option.textContent = inventoryItemName(item) || `物品${index + 1}`;
        select.appendChild(option);
      });
      container.appendChild(select);
      return select;
    }
    function renderCompanionActions(container, item, tab = companionState.tab) {
      const normalizedTab = normalizeCompanionTab(tab);
      const id = companionId(item, normalizedTab);
      if (!id) {
        container.innerHTML = '<div class="inventory-action-empty">当前数据缺少 ID，暂不能操作。</div>';
        return;
      }
      if (normalizedTab === 'pets') {
        appendCompanionButton(container, '刷新详情', () => send('petinfo', String(id)), 'primary');
        appendCompanionButton(container, '出战', () => send('petchange', JSON.stringify({ id, status: 1 })));
        appendCompanionButton(container, '休息', () => send('petchange', JSON.stringify({ id, status: 0 })));
        const petItemSelect = appendItemSelect(container, 'petItem');
        if (petItemSelect) appendCompanionButton(container, '使用物品', () => send('userpet', `${petItemSelect.value}|${id}`));
        const skillBookSelect = appendItemSelect(container, 'petSkillBook', isPetSkillBookItem);
        if (skillBookSelect) appendCompanionButton(container, '学习技能', async () => {
          const book = panelState.items.find(current => String(itemRgid(current)) === String(skillBookSelect.value));
          await learnPetSkillFromBook(book, item);
        }, 'primary');
        const materialInput = document.createElement('input');
        materialInput.placeholder = '炼化材料ID';
        container.appendChild(materialInput);
        appendCompanionButton(container, '炼化', () => send('petalchemy', JSON.stringify({ sid: id, materialSid: materialInput.value.trim() })));
        appendCompanionButton(container, '放生', () => {
          if (confirm(`确定放生 ${companionItemName(item, 'pets')}？`)) send('petrelease', String(id));
        }, 'danger');
        return;
      }
      appendCompanionButton(container, '刷新坐骑', () => send('mount', ''), 'primary');
      appendCompanionButton(container, '乘骑/休息', () => send('mountcarry', String(id)));
      const mountItemSelect = appendItemSelect(container, 'mountItem');
      if (mountItemSelect) appendCompanionButton(container, '使用物品', () => send('usermount', `${mountItemSelect.value}|${id}`));
      const skillGoodsInput = document.createElement('input');
      skillGoodsInput.placeholder = '技能书物品ID';
      container.appendChild(skillGoodsInput);
      appendCompanionButton(container, '学技能', () => send('addmountskill', JSON.stringify({ mid: id, goodsId: skillGoodsInput.value.trim() })));
      const forgetInput = document.createElement('input');
      forgetInput.type = 'number';
      forgetInput.min = '0';
      forgetInput.value = '0';
      forgetInput.className = 'inventory-count-input';
      container.appendChild(forgetInput);
      appendCompanionButton(container, '遗忘技能', () => send('missmountskill', `${id}|${Number(forgetInput.value) || 0}`));
      const attrInputs = ['bone', 'spir', 'power', 'speed'].map(key => {
        const input = document.createElement('input');
        input.type = 'number';
        input.value = '0';
        input.className = 'inventory-count-input';
        input.title = key;
        container.appendChild(input);
        return [key, input];
      });
      appendCompanionButton(container, '属性变更', () => {
        const payload = { mid: id };
        attrInputs.forEach(([key, input]) => { payload[key] = Number(input.value) || 0; });
        send('changemountvalue', JSON.stringify(payload));
      });
      appendCompanionButton(container, '放生', () => {
        if (confirm(`确定放生 ${companionItemName(item, 'mounts')}？`)) send('mountrelease', String(id));
      }, 'danger');
    }
    function showSkillDetail() {
      showSkillWindow();
    }
    const PC_SKILL_TEACHERS = {
      19: ['雷霆霹雳', '日照光华', '雷神怒击', '电闪雷鸣', '天诛地灭'],
      20: ['地狱烈火', '天雷怒火', '三味真火', '烈火骄阳', '九阴纯火'],
      21: ['飞砂走石', '乘风破浪', '太乙生风', '风雷涌动', '袖里乾坤'],
      22: ['龙卷雨击', '龙腾水溅', '龙啸九天', '蛟龙出海', '九龙冰封'],
      23: ['作茧自缚', '金蛇缠丝', '天罗地网', '作壁上观', '四面楚歌'],
      24: ['催眠咒', '瞌睡咒', '离魂咒', '迷魂醉', '百日眠'],
      25: ['蛇蝎美人', '追魂迷香', '断肠烈散', '鹤顶红粉', '万毒攻心'],
      26: ['反间之计', '情真意切', '谗言相加', '借刀杀人', '失心狂乱'],
      27: ['夺命勾魂', '追神摄魄', '魔音摄心', '销魂蚀骨', '阎罗追命'],
      28: ['妖之魔力', '力神复苏', '狮王之怒', '兽王神力', '魔神附身'],
      29: ['红袖添香', '莲步轻舞', '楚楚可怜', '魔神护体', '含情脉脉'],
      30: ['魔之飞步', '急速之魔', '魔神飞舞', '天外飞魔', '乾坤借速'],
      72: ['幽冥鬼火', '火影迷踪', '冥烟销骨', '落日熔金', '血海深仇'],
      73: ['吸血水蛭', '六翅毒蝉', '啮骨抽髓', '血煞之蛊', '吸星大法'],
      74: ['麻沸散', '鬼失惊', '乱魂钉', '失心疯', '孟婆汤'],
      75: ['幽怜魅影', '醉生梦死', '一曲销魂', '秦丝冰雾', '倩女幽魂'],
    };
    function privateData() {
      return gameData?.privateData || panelState.raw.privateData || panelState.raw.PrivateData || {};
    }
    function rolePrivateSkills() {
      return String(firstValue(privateData(), ['Skills', 'skills'], '') || '');
    }
    function currentRoleSkillTokens(prefix = 'S') {
      const skills = rolePrivateSkills();
      if (!skills) return [];
      const section = skills.split('|').find(part => part.startsWith(prefix));
      return section ? section.slice(1).split('#').filter(Boolean) : [];
    }
    function setPrivateSkillSection(prefix, tokens) {
      const data = { ...privateData() };
      const source = String(firstValue(data, ['Skills', 'skills'], '') || '');
      const rest = source.split('|').filter(part => part && !part.startsWith(prefix));
      if (tokens.length) rest.push(`${prefix}${tokens.join('#')}`);
      data.Skills = rest.join('|');
      if (Object.prototype.hasOwnProperty.call(data, 'skills')) data.skills = data.Skills;
      if (gameData) gameData.privateData = data;
      panelState.raw.privateData = data;
      return data;
    }
    function learnedRoleSkillIds() {
      return new Set(currentRoleSkillTokens('S').map(token => token.split('_')[0]).filter(Boolean));
    }
    function roleSkillInitialDegree() {
      const level = Number(firstValue(currentRole || panelState.role, ['grade', 'level'], 0)) || 0;
      if (level <= 102) return 10000;
      if (level <= 210) return 15000;
      if (level <= 338) return 20000;
      return 25000;
    }
    function skillByName(skillMap, name) {
      const target = String(name || '');
      return Object.values(skillMap || {}).find(skill => String(firstValue(skill, ['skillname', 'skillName', 'name'], '')) === target) || null;
    }
    function roleSkillLearnLimit(skill) {
      const level = Number(firstValue(skill, ['skilllevel', 'skillLevel'], 1)) || 1;
      if (level <= 1) return '';
      const previousId = String(Number(firstValue(skill, ['skillid', 'id'], 0)) - 1);
      const previous = currentRoleSkillTokens('S').find(token => token.startsWith(`${previousId}_`));
      if (!previous) return '年轻人不要好高骛远，先学习上一阶技能';
      const degree = Number(previous.split('_')[1] || 0);
      return degree > 1000 ? '' : '熟练度不足，暂时不能学习当前技能';
    }
    async function learnRoleSkill(skillName) {
      const data = await loadSkillMetadata();
      const skill = skillByName(data?.skillMap, skillName);
      if (!skill) return log(`找不到技能：${skillName}`, 'err');
      const skillId = String(firstValue(skill, ['skillid', 'id'], ''));
      if (!skillId) return log(`技能缺少 ID：${skillName}`, 'err');
      if (learnedRoleSkillIds().has(skillId)) return log(`已经学会技能：${skillName}`, 'err');
      const limit = roleSkillLearnLimit(skill);
      if (limit) return log(limit, 'err');
      const tokens = currentRoleSkillTokens('S');
      tokens.push(`${skillId}_${roleSkillInitialDegree()}`);
      const next = setPrivateSkillSection('S', tokens);
      panelState.skills = [...panelState.skills, { ...skill, skilldegree: roleSkillInitialDegree() }];
      renderBattleSkillOptions();
      log(`人物学习技能：${skillName}`);
      send('rolePrivate', JSON.stringify(next));
      showSkillWindow();
    }
    async function showSkillWindow(npcType = '') {
      const data = await loadSkillMetadata();
      const skillMap = data?.skillMap || {};
      const teacherType = String(npcType || firstValue(npcWindowState.npc || {}, ['npcType', 'type'], '') || '');
      const names = PC_SKILL_TEACHERS[teacherType] || [];
      const learned = learnedRoleSkillIds();
      const cards = names.length
        ? names.map(name => {
          const skill = skillByName(skillMap, name) || { skillname: name };
          const id = String(firstValue(skill, ['skillid', 'id'], ''));
          const canLearn = id && !learned.has(id) && !roleSkillLearnLimit(skill);
          return `<div class="detail-card"><div class="detail-card-title">${escapeHtml(name)}${learned.has(id) ? '（已学）' : ''}</div>${renderDetailGrid(objectRows(skill, [['技能ID', ['skillid', 'id']], ['等级', ['skilllevel', 'skillLevel']], ['类型', ['skilltype', 'type']], ['消耗', ['dielectric']], ['说明', ['remark', 'text']]]))}<div class="detail-actions"><button type="button" onclick="learnRoleSkill('${escapeHtml(name)}')" ${canLearn ? '' : 'disabled'}>学习</button></div></div>`;
        }).join('')
        : renderDetailCards(panelState.skills, ['skillname', 'skillName', 'name', 'skillid'], [['名称', ['skillname', 'skillName', 'name']], ['熟练度', ['skilldegree', 'degree', 'exp']], ['类型', ['type', 'skilltype']], ['技能ID', ['skillid', 'id']]]);
      const hint = names.length ? `NPC 技能导师类型 ${teacherType}` : '当前没有打开技能导师，显示已解析技能。';
      showDetail('技能', `<div class="detail-card-list"><div class="detail-card"><div class="detail-card-title">${escapeHtml(hint)}</div><div class="detail-actions"><button type="button" onclick="send('skilllearn','')">刷新技能</button></div></div>${cards || '<div class="detail-empty">暂无技能数据</div>'}</div>`);
    }
    function showFriendDetail() {
      const preferred = [['名称', ['rolename', 'name', 'friendName']], ['ID', ['role_id', 'roleId', 'id']], ['等级', ['grade', 'level']], ['在线', ['online', 'state']]];
      showDetail('好友', renderDetailCards(panelState.friends, ['rolename', 'name', 'friendName', 'role_id'], preferred));
    }
    function showShopDetail(data, title = '商店') {
      showShopWindow(data, title);
    }
    function shopItemId(item) {
      return firstValue(item, ['shopid', 'cd', 'eshopid', 'id', 'goodsid'], '');
    }
    function shopItemName(item, fallback = '货物') {
      return entryTitle(item, ['shopname', 'eshopname', 'goodsname', 'goodName', 'name', 'shopid', 'eshopid', 'goodsid'], fallback);
    }
    function shopItemPrice(item) {
      return firstValue(item, ['shopprice', 'eshopprice', 'price', 'money', 'value'], '-');
    }
    function shopItemStock(item) {
      return firstValue(item, ['num', 'count', 'sum', 'lNum', 'eshopnum'], '-');
    }
    function shopItemCurrency(item) {
      return firstValue(item, ['currency', 'moneyType', 'priceType', 'typeName'], '货币');
    }
    function shopItemTotal(item, count = 1) {
      const price = numericValue(shopItemPrice(item));
      if (price === null) return '-';
      return formatAmount(price * Math.max(1, Number(count) || 1));
    }
    function shopItemMaxCount(item) {
      const stock = numericValue(shopItemStock(item));
      if (stock === null || stock <= 0) return 999;
      return Math.max(1, Math.floor(stock));
    }
    function canBuyShopItem(item) {
      if (!item || !shopItemId(item)) return false;
      const stock = numericValue(shopItemStock(item));
      return stock === null || stock !== 0;
    }
    function npcShopType(npc = npcWindowState.npc || {}) {
      return String(firstValue(npc, ['npcType', 'npctype', 'type'], '') || '');
    }
    function resolveNpcContext(npcId) {
      const id = String(npcId || '');
      const candidates = [npcWindowState.npc, npcDialogState.npc, ...[...mapEntities.values()].filter(entity => entity?.type === 'npc')];
      return candidates.find(npc => {
        if (!npc || typeof npc !== 'object') return false;
        const currentId = String(firstValue(npc, ['id', 'npcId', 'npcid'], '') || '');
        return id && currentId === id;
      }) || npcWindowState.npc || npcDialogState.npc || {};
    }
    function normalizeNpcShopData(data, npc = npcWindowState.npc || {}) {
      const type = String(firstValue(data || {}, ['type'], '') || npcShopType(npc));
      return {
        ...(data || {}),
        type,
        ate: 1,
        shopList: asArray(firstValue(data || {}, ['shopList', 'goods', 'list'], [])),
      };
    }
    function normalizeEshopData(data) {
      return {
        ...(data || {}),
        ate: 0,
        eshops: asArray(firstValue(data || {}, ['eshops', 'goods', 'list'], [])),
      };
    }
    function buyShopItem(cd, ate = 1, nId = '', sum = 1) {
      if (!cd) return log('商店货物缺少 ID，无法购买', 'err');
      const parsedAte = Number(ate);
      const payload = { sum: Math.max(1, Number(sum) || 1), ate: Number.isFinite(parsedAte) ? parsedAte : 1, cd: String(cd) };
      if (nId !== '') payload.nId = Number(nId);
      shopState.lastPurchase = { ...payload, time: new Date().toLocaleTimeString() };
      log(`购买商店货物：${payload.cd} x${payload.sum}`);
      send(SHOP_BUY_ACTION, JSON.stringify(payload));
    }
    function confirmShopPurchase(item, cd, ate = 1, nId = '', sum = 1) {
      if (!canBuyShopItem(item)) return log('当前货物不可购买或缺少 ID', 'err');
      const count = Math.max(1, Math.min(shopItemMaxCount(item), Number(sum) || 1));
      const name = shopItemName(item);
      const total = shopItemTotal(item, count);
      const message = [
        `确认购买 ${name} x${count}？`,
        `单价：${formatAmount(shopItemPrice(item))}`,
        `合计：${total}`,
        '',
        '该操作会真实发送购买协议，可能消耗账号货币或积分。',
      ].join('\n');
      if (!confirm(message)) return;
      buyShopItem(cd, ate, nId, count);
      renderShopWindow();
    }
    async function handleShopProtocol(data) {
      if (typeof data === 'string') {
        const match = data.match(/^(\d+)\|(-?\d+)/);
        if (match) {
          const type = match[1];
          const balance = match[2];
          const local = normalizeNpcShopData(await loadNpcShopMetadata(type), { npcType: type });
          showShopWindow({ ...local, balance, Balance: balance, ate: 1 }, `NPC商店 ${type}`);
          return;
        }
      }
      showShopDetail(data, 'NPC商店');
    }
    function showTaskDetail(data = panelState.raw.task) {
      showTaskWindow(data);
    }
    function showTaskRawDetail(data = panelState.raw.task) {
      if (typeof data === 'string') {
        const tasks = parseTaskString(data);
        if (tasks.length) {
          const preferred = [['类型', ['kind']], ['ID', ['id']], ['状态', ['stateText']], ['剩余秒', ['timeout']], ['进度', ['progressText']], ['原文', ['raw']]];
          showDetail('任务数据', renderActionCards(tasks, ['title', 'id'], preferred, renderTaskActions));
          return;
        }
      }
      const list = Array.isArray(data) ? data : asArray(data?.tasks || data?.taskList || data?.list);
      if (list.length) {
        const preferred = [['任务ID', ['taskId', 'taskID', 'id']], ['名称', ['taskName', 'name']], ['状态', ['taskState', 'state']], ['进度', ['progress', 'taskProgress']]];
        showDetail('任务数据', renderActionCards(list, ['taskName', 'name', 'taskId', 'id'], preferred, renderTaskActions));
        return;
      }
      showRawPanel('任务数据', data);
    }
    function taskWindowOpen() {
      const modal = $('taskModal');
      return modal && !modal.classList.contains('hidden');
    }
    function closeTaskWindow() {
      hide('taskModal');
    }
    function taskEntries(data = panelState.raw.task) {
      if (typeof data === 'string') return parseTaskString(data);
      if (!data || typeof data !== 'object') return [];
      return (Array.isArray(data) ? data : asArray(data.tasks || data.taskList || data.list)).filter(item => item && typeof item === 'object');
    }
    function taskId(task) {
      return firstValue(task, ['id', 'taskId', 'taskID'], '');
    }
    function taskKey(task, index) {
      const id = taskId(task);
      return id ? `task:${id}` : `task:index:${index}`;
    }
    function taskTitle(task, index = 0) {
      return firstValue(task, ['title', 'taskName', 'name', 'taskId', 'id'], `任务${index + 1}`);
    }
    function taskStateText(task) {
      return firstValue(task, ['stateText', 'taskState', 'state'], '-');
    }
    function taskProgressText(task) {
      return firstValue(task, ['progressText', 'progress', 'taskProgress'], taskStateText(task));
    }
    function selectedTaskEntry(tasks = taskEntries()) {
      let index = tasks.findIndex((task, taskIndex) => taskKey(task, taskIndex) === taskWindowState.selectedKey || String(taskId(task)) === taskWindowState.selectedKey);
      if (index < 0 && tasks.length) index = 0;
      if (index >= 0) taskWindowState.selectedKey = taskKey(tasks[index], index);
      return { task: index >= 0 ? tasks[index] : null, index };
    }
    function showTaskWindow(data = panelState.raw.task) {
      if (data !== undefined && data !== null && data !== '') panelState.raw.task = data;
      selectedTaskEntry(taskEntries());
      renderTaskWindow();
      show('taskModal');
      playSfx('click');
    }
    function refreshTaskWindowIfOpen() {
      if (taskWindowOpen()) renderTaskWindow();
    }
    function selectTaskItem(key) {
      taskWindowState.selectedKey = String(key || '');
      renderTaskWindow();
    }
    function renderTaskWindow() {
      const list = $('taskList');
      const stats = $('taskWindowStats');
      if (!list || !stats) return;
      const tasks = taskEntries();
      const selected = selectedTaskEntry(tasks);
      stats.textContent = tasks.length ? `${tasks.length} 个任务` : '暂无任务数据';
      list.innerHTML = '';
      if (!tasks.length) {
        const empty = document.createElement('div');
        empty.className = 'task-empty';
        empty.textContent = '暂无任务数据，点击刷新向服务端拉取。';
        list.appendChild(empty);
      } else {
        tasks.forEach((task, index) => {
          const key = taskKey(task, index);
          const button = document.createElement('button');
          button.type = 'button';
          button.className = 'task-card';
          if (key === taskWindowState.selectedKey) button.classList.add('selected');
          button.onclick = () => selectTaskItem(key);
          const title = document.createElement('b');
          title.textContent = taskTitle(task, index);
          const meta = document.createElement('span');
          meta.textContent = `${firstValue(task, ['kind'], '任务')} · ${taskProgressText(task) || '-'}`;
          button.append(title, meta);
          list.appendChild(button);
        });
      }
      renderTaskDetail(selected.task, selected.index);
    }
    function renderTaskDetail(task, index) {
      const title = $('taskDetailTitle');
      const meta = $('taskDetailMeta');
      const rows = $('taskDetailRows');
      const actions = $('taskActions');
      if (!title || !meta || !rows || !actions) return;
      rows.innerHTML = '';
      actions.innerHTML = '';
      if (!task) {
        title.textContent = '请选择任务';
        meta.textContent = '左侧列表为空时，点击刷新向服务端拉取任务数据。';
        return;
      }
      title.textContent = taskTitle(task, index);
      meta.textContent = `${firstValue(task, ['kind'], '任务')} · ${taskStateText(task)}`;
      const preferred = [
        ['任务ID', taskId(task)],
        ['类型', firstValue(task, ['kind'], '')],
        ['状态', taskStateText(task)],
        ['进度', taskProgressText(task)],
        ['剩余秒', firstValue(task, ['timeout'], '')],
        ['原文', firstValue(task, ['raw'], '')],
      ];
      preferred.filter(([, value]) => value !== undefined && value !== null && value !== '').forEach(([label, value]) => {
        const row = document.createElement('div');
        row.className = 'inventory-row';
        const key = document.createElement('b');
        key.textContent = label;
        const val = document.createElement('span');
        val.textContent = summarizeValue(value);
        row.append(key, val);
        rows.appendChild(row);
      });
      renderTaskActionControls(actions, task, index);
    }
    function appendTaskButton(container, label, handler, className = '') {
      const button = document.createElement('button');
      button.type = 'button';
      button.textContent = label;
      if (className) button.className = className;
      button.onclick = handler;
      container.appendChild(button);
      return button;
    }
    function defaultTaskRewardPayload(task) {
      const id = String(taskId(task) || '');
      if (id === '2') return 'R2=0';
      if (id === '4') return 'R4=1';
      return '';
    }
    function renderTaskActionControls(container, task, index) {
      if (task.kind === '系列计数') {
        container.innerHTML = '<div class="inventory-action-empty">系列计数任务无需直接操作。</div>';
        return;
      }
      const id = String(taskId(task) || '');
      if (!id) {
        container.innerHTML = '<div class="inventory-action-empty">当前任务缺少 ID，暂不能操作。</div>';
        return;
      }
      const stateText = String(taskStateText(task) || '');
      appendActionNote(container, `当前状态：${stateText || '-'}；普通任务完成时服务端会直接发奖，R 领奖只用于活跃/成就类奖励。`);
      const claimButton = appendTaskButton(container, '领取', () => sendTaskAction(`L${id}`), 'primary');
      if (/已完成|已领取|进行中/.test(stateText)) claimButton.title = '当前任务看起来已经领取，重复领取可能由服务器拒绝';
      appendTaskButton(container, '取消', () => {
        if (confirm(`确认取消任务 ${taskTitle(task, index)}？`)) sendTaskAction(`E${id}`);
      });
      const npcInput = document.createElement('input');
      npcInput.placeholder = 'NPC/目标名';
      container.appendChild(npcInput);
      appendTaskButton(container, '问候完成', () => sendTaskAction(`W${id}|${npcInput.value.trim()}`));
      const itemSelect = appendItemSelect(container, 'taskItem');
      const itemCount = document.createElement('input');
      itemCount.type = 'number';
      itemCount.min = '1';
      itemCount.value = '1';
      itemCount.className = 'inventory-count-input';
      container.appendChild(itemCount);
      const submitButton = appendTaskButton(container, '提交物品', () => {
        if (!itemSelect?.value) return log('当前没有可提交的背包物品', 'err');
        if (!confirm(`确认提交选中的任务物品？`)) return;
        sendTaskAction(`G${id}|${itemSelect.value}|${Number(itemCount.value) || 1}`);
      });
      setButtonDisabled(submitButton, !itemSelect, '背包没有可提交物品');
      const rewardInput = document.createElement('input');
      rewardInput.placeholder = '活跃/成就奖励如 R2=0';
      rewardInput.value = defaultTaskRewardPayload(task);
      container.appendChild(rewardInput);
      appendTaskButton(container, '领奖', () => {
        const payload = rewardInput.value.trim();
        if (!payload) return log('请填写活跃/成就领奖参数，例如 R2=0', 'err');
        if (!/^R\d+(?:=\d+)?$/.test(payload)) return log('领奖参数格式应类似 R2=0 或 R4=1', 'err');
        if (confirm(`确认提交领奖参数：${payload}？`)) sendTaskAction(payload);
      }, /可领奖|奖励|完成/.test(stateText) ? 'primary' : '');
    }
    function renderTaskActions(task, index) {
      if (task.kind === '系列计数') return '';
      const taskId = escapeHtml(String(firstValue(task, ['id', 'taskId', 'taskID'], '')));
      if (!taskId) return '';
      const itemOptions = panelState.items.filter(itemRgid).map(item => `<option value="${escapeHtml(String(itemRgid(item)))}">${escapeHtml(firstValue(item, ['goodsname', 'goodName', 'name'], itemRgid(item)))}</option>`).join('');
      const rewardDefault = escapeHtml(defaultTaskRewardPayload(task));
      return `<div class="detail-actions">
        <button type="button" onclick="sendTaskAction('L${taskId}')">领取</button>
        <button type="button" onclick="sendTaskAction('E${taskId}')">取消</button>
        <input id="taskNpcName${index}" placeholder="NPC/目标名" style="width:110px;">
        <button type="button" onclick="sendTaskAction('W${taskId}|' + document.getElementById('taskNpcName${index}').value.trim())">问候完成</button>
        <select id="taskGood${index}" style="width:130px;">${itemOptions || '<option value="">无背包物品</option>'}</select>
        <input id="taskGoodSum${index}" type="number" min="1" value="1" style="width:64px;">
        <button type="button" onclick="sendTaskAction('G${taskId}|' + document.getElementById('taskGood${index}').value + '|' + (Number(document.getElementById('taskGoodSum${index}').value)||1))">提交物品</button>
        <input id="taskReward${index}" placeholder="活跃/成就如 R2=0" value="${rewardDefault}" style="width:120px;">
        <button type="button" onclick="if (document.getElementById('taskReward${index}').value.trim()) sendTaskAction(document.getElementById('taskReward${index}').value.trim())">领奖</button>
      </div>`;
    }
    function sendTaskAction(payload) {
      if (!payload) return log('任务操作缺少参数', 'err');
      log(`发送任务操作：${payload}`);
      send('taskN', payload);
    }
    function parseTaskString(text) {
      return String(text || '').split('|').filter(Boolean).map(part => {
        const pieces = part.split('=');
        const head = pieces[0] || '';
        const isCount = head.startsWith('C');
        const state = pieces[1] || '';
        const progress = pieces.filter(value => value.startsWith('P')).map(describeTaskProgress).join('；');
        const timeout = (pieces.find(value => value.startsWith('T')) || '').slice(1);
        return {
          title: isCount ? `任务系列 ${head.slice(1)}` : `任务 ${head}`,
          kind: isCount ? '系列计数' : '任务',
          id: isCount ? head.slice(1) : head,
          stateText: describeTaskState(state),
          timeout,
          progressText: progress || describeTaskState(state),
          raw: part,
        };
      });
    }
    function describeTaskState(state) {
      const map = { L: '可领取', R: '已领取计数', 0: '未开始', 1: '进行中', 2: '可领奖', 3: '已完成' };
      return map[state] || state || '-';
    }
    function describeTaskProgress(value) {
      const parts = String(value || '').split('_');
      const type = (parts[0] || '').slice(1);
      const chunks = [`类型${type}`];
      parts.slice(1).forEach(part => {
        if (part.startsWith('S')) chunks.push(`进度 ${part.slice(1).replace('-', '/')}`);
        else if (part.startsWith('M')) chunks.push(`地图 ${part.slice(1).replace(/-/g, ',')}`);
        else if (part.startsWith('D')) chunks.push(`目标 ${part.slice(1).replace('-', ' ')}`);
        else if (part.startsWith('G')) chunks.push(`物品 ${part.slice(1).replace('-', ' ')}`);
      });
      return chunks.join(' ');
    }
    function showRawPanel(title, data) {
      showDetail(title, `<pre style="white-space:pre-wrap;margin:0;color:#e9d3ad;font:12px/1.5 Consolas,monospace;">${escapeHtml(JSON.stringify(data || {}, null, 2))}</pre>`);
    }
    function protocolDefaultParams(item) {
      if (!item) return '';
      if (typeof item.template !== 'function') return '';
      try {
        const value = item.template();
        return typeof value === 'string' ? value : JSON.stringify(value);
      } catch {
        return '';
      }
    }
    function sendCatalogProtocol(action, inputId) {
      const item = protocolCatalogMap.get(action);
      if (!item) return log(`未知协议：${action}`, 'err');
      const input = inputId ? document.getElementById(inputId) : null;
      const params = input ? input.value : protocolDefaultParams(item);
      if (item.plain) sendUnencrypted(action, params);
      else send(action, params);
      log(`协议中心发送：${action}`);
    }
    function fillManualProtocol(action, inputId) {
      const item = protocolCatalogMap.get(action);
      $('manualAction').value = action;
      $('manualParams').value = protocolDefaultParams(item);
      const input = inputId ? document.getElementById(inputId) : null;
      if (input) input.value = $('manualParams').value;
    }
    function showProtocolCoverage() {
      const groups = new Map();
      protocolCatalog.forEach(item => {
        if (!groups.has(item.group)) groups.set(item.group, []);
        groups.get(item.group).push(item);
      });
      const total = protocolCatalog.length;
      const full = protocolCatalog.filter(item => item.status === '已对接').length;
      const templated = protocolCatalog.filter(item => item.status === '模板对接').length;
      const raw = protocolCatalog.filter(item => item.status === '原始对接').length;
      const html = [
        `<div class="detail-card"><div class="detail-card-title">服务端协议覆盖总览</div><div class="panel-line">共 ${total} 项；已对接 ${full}；模板对接 ${templated}；原始/记录 ${raw}；最近回包 ${panelState.protocolMessages.length}</div><div class="detail-actions"><button type="button" onclick="showRecentProtocolMessages()">查看最近回包</button></div></div>`,
        ...Array.from(groups.entries()).map(([group, items]) => `<div class="detail-card"><div class="detail-card-title">${escapeHtml(group)}（${items.length}）</div>${items.map((item, index) => {
          const inputId = `protocolParam${item.action.replace(/[^a-zA-Z0-9_-]/g, '_')}_${index}`;
          const disabled = item.dir === 'S->C' || item.dir === 'S->Account' || item.status === '记录';
          return `<div class="panel-line"><b>${escapeHtml(item.action)}</b> ${escapeHtml(item.title)} <span style="color:#b8a98f;">${escapeHtml(item.dir)} / ${escapeHtml(item.status)}${item.plain ? ' / plain' : ''}</span><div class="detail-actions"><input id="${inputId}" value="${escapeHtml(protocolDefaultParams(item))}" placeholder="params" style="min-width:220px;flex:1;" ${disabled ? 'disabled' : ''}><button type="button" onclick="fillManualProtocol('${escapeHtml(item.action)}','${inputId}')">填入手动</button><button type="button" onclick="sendCatalogProtocol('${escapeHtml(item.action)}','${inputId}')" ${disabled ? 'disabled' : ''}>发送</button><button type="button" onclick="showRawPanel('协议 ${escapeHtml(item.action)} 最近回包', panelState.raw['${escapeHtml(item.action)}'] || {})">回包</button></div></div>`;
        }).join('')}</div>`),
      ].join('');
      showDetail('全量协议功能完成进度表', `<div class="detail-card-list">${html}</div>`);
    }
    function showRecentProtocolMessages() {
      const list = panelState.protocolMessages.slice(0, 80).map(entry => `<div class="detail-card"><div class="detail-card-title">${escapeHtml(entry.time)} ${escapeHtml(entry.action)} - ${escapeHtml(entry.title)}</div><pre style="white-space:pre-wrap;margin:0;color:#e9d3ad;font:12px/1.5 Consolas,monospace;">${escapeHtml(JSON.stringify(entry.params, null, 2))}</pre></div>`).join('');
      showDetail('最近协议回包', list || '<div class="detail-empty">暂无回包</div>');
    }
    function catalogButtons(actions, prefix) {
      return actions.map((action, index) => {
        const item = protocolCatalogMap.get(action) || { action, title: action, dir: 'C->S' };
        const inputId = `${prefix}${index}`;
        const disabled = item.dir === 'S->C' || item.dir === 'S->Account' || item.status === '记录';
        return `<div class="panel-line"><b>${escapeHtml(item.title)}</b> <span style="color:#b8a98f;">${escapeHtml(action)} ${item.plain ? '[plain]' : ''}</span><div class="detail-actions"><input id="${inputId}" value="${escapeHtml(protocolDefaultParams(item))}" placeholder="params" style="min-width:220px;flex:1;" ${disabled ? 'disabled' : ''}><button type="button" onclick="sendCatalogProtocol('${escapeHtml(action)}','${inputId}')" ${disabled ? 'disabled' : ''}>发送</button><button type="button" onclick="showRawPanel('${escapeHtml(item.title)}回包', panelState.raw['${escapeHtml(action)}'] || {})">回包</button></div></div>`;
      }).join('');
    }
    function showProtocolModule(title, cards) {
      showDetail(title, `<div class="detail-card-list">${cards.map(card => `<div class="detail-card"><div class="detail-card-title">${escapeHtml(card.title)}</div>${card.body}</div>`).join('')}</div>`);
    }
    function showSocialPanel() {
      const friendRows = renderDetailCards(panelState.friends, ['rolename', 'name', 'friendName', 'role_id'], [['名称', ['rolename', 'name', 'friendName']], ['ID', ['role_id', 'roleId', 'id']], ['等级', ['grade', 'level']], ['在线', ['online', 'state']]]);
      showProtocolModule('社交 / 队伍 / 交易协议', [
        { title: '好友', body: `${friendRows}<div class="detail-actions"><input id="friendRoleId" placeholder="角色ID" style="width:160px;"><button type="button" onclick="sendFriendRefresh()">刷新好友</button><button type="button" onclick="sendFriendRelation('addfriend', document.getElementById('friendRoleId').value.trim())">添加</button><button type="button" onclick="sendFriendRelation('deletefriend', document.getElementById('friendRoleId').value.trim())">删除</button><button type="button" onclick="send('friendchat', JSON.stringify({ roleId: document.getElementById('friendRoleId').value.trim(), message: document.getElementById('chatInput').value.trim() }))">私聊</button></div>` },
        { title: '队伍', body: catalogButtons(['enlist', 'team1', 'team2', 'team4', 'team5', 'team6', 'team3', 'transalllist', 'stringTeamCaptain', 'groupApply', 'groupaccess', 'teamexist'], 'teamProtocol') },
        { title: '交易 / 摆摊', body: catalogButtons(['TransState', 'TransGood', 'stall', 'stallget', 'stallbuy'], 'tradeProtocol') },
        { title: '聊天查询', body: catalogButtons(['searcahChatRoleId', 'searcahChatRoleName', 'searchChatRecorde'], 'chatSearchProtocol') },
      ]);
      sendFriendRefresh();
    }
    function showGangPanel() {
      showProtocolModule('帮派 / 婚育协议', [
        { title: '帮派基础', body: catalogButtons(['ganglist', 'gangcreate', 'gangapply', 'intogang', 'gangretreat'], 'gangBaseProtocol') },
        { title: '帮派管理', body: catalogButtons(['gangshot', 'gangagree', 'gangrefuse', 'gangappoint', 'gangchange', 'givemoney'], 'gangAdminProtocol') },
        { title: '帮战', body: catalogButtons(['gangmonitor', 'gangbattle', 'gangstate'], 'gangBattleProtocol') },
        { title: '婚育', body: catalogButtons(['marry', 'unmarry', 'makelove', 'baby', 'babyborn', 'babycustoday', 'updababy'], 'familyProtocol') },
      ]);
      send('ganglist', '');
    }
    function showPetMountPanel() {
      const petRows = renderDetailCards(panelState.pets, ['summoningname', 'petName', 'name', 'skin'], [['名称', ['summoningname', 'petName', 'name']], ['ID', ['sid', 'summoningid', 'id']], ['等级', ['grade', 'level']], ['亲密', ['friendliness', 'friend']]]);
      const mountRows = renderDetailCards(panelState.mounts, ['mountname', 'mountName', 'name', 'skin'], [['名称', ['mountname', 'mountName', 'name']], ['ID', ['mid', 'mountid', 'id']], ['等级', ['mountlvl', 'level', 'grade']], ['熟练', ['proficiency', 'skill']]]);
      showProtocolModule('召唤兽 / 坐骑 / 孩子协议', [
        { title: '召唤兽数据', body: `${petRows}<div class="detail-actions"><button type="button" onclick="send('pet','')">刷新召唤兽</button><button type="button" onclick="send('petinfo', '${escapeHtml(String(firstValue(panelState.pets[0], ['sid', 'summoningid', 'id'], '')))}')">详情</button></div>` },
        { title: '召唤兽操作', body: catalogButtons(['petchange', 'petrelease', 'summonpet', 'Summonpet', 'petalchemy', 'userpet'], 'petProtocol') },
        { title: '坐骑数据', body: `${mountRows}<div class="detail-actions"><button type="button" onclick="send('mount','')">刷新坐骑</button></div>` },
        { title: '坐骑操作', body: catalogButtons(['mountget', 'mountcarry', 'mountrelease', 'addmountskill', 'missmountskill', 'changemountvalue', 'usermount'], 'mountProtocol') },
        { title: '孩子', body: catalogButtons(['baby', 'babyborn', 'babycustoday', 'updababy', 'userbaby'], 'babyProtocol') },
      ]);
      send('pet', '');
      send('mount', '');
    }
    function showMarketPanel() {
      showProtocolModule('交易市场 / 支付 / VIP 协议', [
        { title: 'NPC/商城购买', body: `<div class="detail-actions"><button type="button" onclick="openEshopWindow()">打开商城</button></div>${catalogButtons(['shop', 'shopGood', 'shopPrice', 'nbuy', 'eshop'], 'shopProtocol')}` },
        { title: '藏宝阁查询', body: catalogButtons(['CBGSearch1', 'CBGSearch2', 'CBGSearch3', 'CBGSearch4', 'CBGSearch5', 'CBGSearch6', 'CBGSearch7'], 'cbgSearchProtocol') },
        { title: '藏宝阁操作', body: catalogButtons(['CBGShelf', 'CBGGood', 'CBGCollect', 'CBGMes', 'CBGBuy', 'CBGBack'], 'cbgOpProtocol') },
        { title: '支付/VIP礼包', body: catalogButtons(['applypay', 'PAYRETURN', 'Getvipgradepack', 'Vipgradesure', 'Paydaygradepay', 'Paydaygradesure', 'Dayforweekgradeget', 'Dayforweekgradesure', 'Dayforoneget', 'Dayforonesure', 'chongjipackget', 'Chongjipacksure', 'Chongjipackopen'], 'payProtocol') },
      ]);
    }
    function showActivityPanel() {
      showProtocolModule('活动 / 排行 / 安全 / 外部接口协议', [
        { title: '活动与排行', body: catalogButtons(['pankinglist', 'vicon', 'hatchvalue', 'hatchadd', 'givegoods', 'getfivemsg', 'richm', 'oneArena', 'teamArena', 'labor', 'hjsl', 'lingxi'], 'activityProtocol') },
        { title: '灵宝/技能', body: catalogButtons(['skilllearn', 'skill', 'ling', 'updateling', 'equipmentLing', 'updatefa', 'userling'], 'lingProtocol') },
        { title: 'PK/确认/安全', body: catalogButtons(['bookofchalg', 'refusechalg', 'Monitor', 'confirm', 'PhoneBang', 'UnPhoneBang', 'PhoneNumberIsNoGet', 'PhoneNumber', 'bindingmobile', 'accountstop'], 'safeProtocol') },
        { title: '外部接口', body: catalogButtons(['salesGoodsChangeOrder_inter', 'saleGoodsStatues_inter', 'goodsBuy_inter'], 'externalProtocol') },
      ]);
    }
    function showProtocolHub() {
      showProtocolModule('服务端协议功能入口', [
        { title: '核心入口', body: `<div class="detail-actions"><button type="button" onclick="showProtocolCoverage()">全量协议进度表</button><button type="button" onclick="showRecentProtocolMessages()">最近回包</button><button type="button" onclick="showSocialPanel()">社交/队伍/交易</button><button type="button" onclick="showGangPanel()">帮派/婚育</button><button type="button" onclick="showPetMountPanel()">召唤兽/坐骑/孩子</button><button type="button" onclick="showMarketPanel()">交易市场/VIP</button><button type="button" onclick="showActivityPanel()">活动/灵宝/安全</button></div>` },
        { title: '说明', body: '<div class="detail-empty">已完成专属流程的协议会进入对应业务面板；其余服务端协议先通过模板参数发送和原始回包展示完成第一版 H5 可达性。</div>' },
      ]);
    }
    function showSystemPanel() {
      const devActions = isDeveloperModeEnabled()
        ? '<div class="detail-actions"><button type="button" onclick="showProtocolCoverage()">全量协议进度表</button><button type="button" onclick="showRecentProtocolMessages()">最近回包</button><button type="button" onclick="showProtocolHub()">协议中心</button></div>'
        : '<div class="panel-line">协议调试入口已收起到开发者模式。</div>';
      showDetail('系统 / 回归', `<div class="detail-card-list"><div class="detail-card"><div class="detail-card-title">回归清单</div><div class="detail-actions"><button type="button" onclick="showRegressionChecklist()">打开回归清单</button></div></div><div class="detail-card"><div class="detail-card-title">开发者入口</div>${devActions}</div></div>`);
    }
    function showRegressionChecklist() {
      const groups = [
        ['连接与登录', [`连接 ${defaultProxyUrl()} 成功并收到 version`, '登录或注册账号成功', 'GETAREA 返回区服并能进入角色列表', 'enterGame 后角色信息、地图 ID、坐标正常显示']],
        ['地图与场景', ['高清地图 tile 正常加载', '小地图显示规则/NPC/怪物/玩家点位', '点击地图能寻路并发送 move', '点击传送门能触发 changemap', 'NPC/怪物使用真实 TCP 站立或跑动帧']],
        ['NPC 与任务/商店', ['点击 NPC 能打开 npcdialog', '继续按钮能切换多句台词', '商店货物能展示并发起 nbuy', '领取/放弃任务回包可展示', '给予物品能选择背包物品并提交 give']],
        ['背包与属性', ['快捷栏属性/背包/召唤兽/坐骑/技能/好友可打开详情', '装备穿戴/卸下发送 packchange', '物品使用/userpet/回收入口可提交', '高级操作面板能打开宝石/强化/炼化/套装/转移入口', 'asset/addgood 回包能刷新摘要']],
        ['战斗', ['点击地图怪物能延迟发送 fig2 并进入 battleconnection', '普攻/防御/法术/逃跑/召唤/召回能提交 fig1', 'fig5 后能播放位移、光效、受击、飘字并发送 fig4', 'fig6 后战斗面板能清理']],
        ['稳定性', ['断线后自动重连不超过 5 次', 'Esc 能关闭弹窗，M 能切换规则层，T 能聚焦聊天', 'npm run smoke:http 在 Proxy 运行时全部 OK']],
      ];
      const html = groups.map(([title, items]) => `<div class="detail-card"><div class="detail-card-title">${escapeHtml(title)}</div>${items.map(item => `<label class="panel-line" style="display:block;"><input type="checkbox"> ${escapeHtml(item)}</label>`).join('')}</div>`).join('');
      showDetail('真实 UI 回归清单', `<div class="detail-card-list">${html}</div>`);
    }
    Object.assign(window, {
      acceptExtraAttrCandidate,
      discardItem,
      fillManualProtocol,
      learnRoleSkill,
      panelState,
      requestNpcGive,
      send,
      sendAdvancedItemOp,
      sendCatalogProtocol,
      sendFriendRefresh,
      sendFriendRelation,
      sendGiveItem,
      sendTransGood,
      sendTransState,
      sendSuitItemOp,
      openEshopWindow,
      currentStallPayload,
      showActivityPanel,
      showAdvancedItemOps,
      showGangPanel,
      showMarketPanel,
      showPetMountPanel,
      showProtocolCoverage,
      showRawPanel,
      showRecentProtocolMessages,
      showRegressionChecklist,
      showSocialPanel,
      showSuitItemOps,
      stallBuyPayload,
      tradeGoodPayload,
      toggleEquipItem,
      useItemOnPet,
      useRoleItem,
    });
    function collectRoleShows(data) {
      return [
        ...asArray(data.roleShows),
        ...asArray(data.roles),
        ...asArray(data.players),
        ...asArray(data.roleShowList),
      ];
    }
    function loadMapView(mapId) {
      const key = String(mapId || '');
      const meta = knownMaps[key] || null;
      resetHdMap();
      if (meta) {
        mapBounds = { width: meta.width, height: meta.height };
        $('mapBg').style.backgroundImage = '';
        setText('gameMap', `${mapId} ${meta.name}`);
        loadHdMap(key).catch(error => {
          if (meta.smallMap) $('mapBg').style.backgroundImage = `url("${meta.smallMap}")`;
          log(`高清地图加载失败：${error.message}`, 'err');
        });
      } else if (key) {
        setText('gameMap', mapId || '-');
        loadHdMap(key).then(() => {
          log(`地图 ${key} 动态加载成功`);
        }).catch(error => {
          log(`地图 ${key} 加载失败（Proxy 可能未配置此地图）：${error.message}`, 'err');
        });
      } else {
        setText('gameMap', '-');
      }
    }
    function updateMapBounds(role, roleShows = []) {
      const points = [role, ...roleShows].map(item => ({ x: Number(firstValue(item, ['x', 'X'], 0)), y: Number(firstValue(item, ['y', 'Y'], 0)) })).filter(p => p.x || p.y);
      mapBounds.width = Math.max(mapBounds.width, 800, ...points.map(p => p.x + 160));
      mapBounds.height = Math.max(mapBounds.height, 520, ...points.map(p => p.y + 160));
    }
    function positionAvatar(x, y) {
      const worldX = Number(x) || mapBounds.width / 2;
      const worldY = Number(y) || mapBounds.height / 2;
      if (hdMap.enabled) {
        centerCameraOn(worldX, worldY);
        drawHdMap();
      }
      const pos = mapToScreen(worldX, worldY);
      $('avatar').style.left = `${pos.x}px`;
      $('avatar').style.top = `${pos.y}px`;
      applyForegroundOcclusion($('avatar'), worldX, worldY);
      if (!$('moveMarker').classList.contains('hidden')) showMoveMarker(currentPosition.x, currentPosition.y);
      renderEntities();
    }
    function renderScene({ roleShows = [], monster = '', stallBeans = [], npcs = [] }) {
      mapEntities.clear();
      entityDomNodes.clear();
      $('entityLayer').innerHTML = '';
      roleShows.forEach(show => {
        const id = String(firstValue(show, ['role_id', 'roleId', 'id'], ''));
        if (!id || id === String(firstValue(currentRole, ['role_id', 'roleId'], ''))) return;
        const x = Number(firstValue(show, ['x', 'X'], 0));
        const y = Number(firstValue(show, ['y', 'Y'], 0));
        if (!x && !y) return;
        mapEntities.set(`player-${id}`, { type: 'player', name: firstValue(show, ['rolename', 'name'], '玩家'), x, y, skin: resolveRoleSkin(show), action: 'stand', direction: Number(firstValue(show, ['dir', 'direction'], 0)) });
      });
      asArray(stallBeans).forEach((stall, index) => {
        const x = Number(firstValue(stall, ['x', 'X'], 0));
        const y = Number(firstValue(stall, ['y', 'Y'], 0));
        if (x || y) mapEntities.set(`npc-stall-${index}`, { type: 'npc', npcId: firstValue(stall, ['npcId', 'npcid', 'id'], ''), name: firstValue(stall, ['role', 'rolename', 'name'], '摊位'), title: firstValue(stall, ['title'], ''), talks: asArray(stall.talks), x, y, skin: resolveEntitySkin(stall, DEFAULT_NPC_SKIN), action: 'stand', direction: Number(firstValue(stall, ['dir', 'direction'], 0)) });
      });
      asArray(npcs).forEach((npc, index) => {
        const x = Number(firstValue(npc, ['x', 'X'], 0));
        const y = Number(firstValue(npc, ['y', 'Y'], 0));
        if (x || y) mapEntities.set(`npc-${firstValue(npc, ['npcId', 'npcid', 'id'], index)}`, { type: 'npc', npcId: firstValue(npc, ['npcId', 'npcid', 'id'], ''), name: firstValue(npc, ['name', 'npcName'], 'NPC'), title: firstValue(npc, ['title'], ''), talks: asArray(npc.talks), x, y, skin: resolveEntitySkin(npc, DEFAULT_NPC_SKIN), action: 'stand', direction: Number(firstValue(npc, ['dir', 'direction'], 0)) });
      });
      parseMonsterEntities(monster).forEach((entity, index) => mapEntities.set(`monster-${entity.instanceId || index}`, entity));
      mapEntities.forEach((entity, key) => {
        if (entity.type === 'monster' && entity.path?.length) animateEntityAlongPath(key, entity.path);
      });
      renderEntities();
      updateEntitySummary();
      hydrateEntitySkins();
      loadMapNpcs(firstValue(currentRole, ['mapid', 'mapId'], ''));
    }
    function parseMonsterEntities(monster) {
      const data = safeJson(monster, null);
      if (data) {
        const list = Array.isArray(data) ? data : asArray(data?.monsters || data?.monsterList);
        return list.map(item => ({ type: 'monster', robotId: firstValue(item, ['robotid', 'robotId', 'id'], ''), name: firstValue(item, ['name', 'monstername', 'monsterName', 'robotname'], '怪'), x: Number(firstValue(item, ['x', 'X'], 0)), y: Number(firstValue(item, ['y', 'Y'], 0)), skin: resolveMonsterSkin(item), action: 'stand', direction: Number(firstValue(item, ['dir', 'direction'], 0)) })).filter(item => item.x || item.y);
      }
      return parseMonsterString(String(monster || ''));
    }
    function parseMonsterString(monster) {
      if (!monster) return [];
      const pathMap = new Map();
      if (monster.startsWith('M')) {
        const splitAt = monster.indexOf('|');
        if (splitAt === -1) return [];
        monster.slice(1, splitAt).split('#').forEach(value => {
          const parts = value.split('^');
          const points = [];
          for (let i = 1; i + 1 < parts.length; i += 2) points.push({ x: Number(parts[i]), y: Number(parts[i + 1]) });
          if (parts[0]) pathMap.set(parts[0], points.filter(point => Number.isFinite(point.x) && Number.isFinite(point.y)));
        });
        monster = monster.slice(splitAt + 1);
      }
      const entities = [];
      monster.split('|').forEach(group => {
        const parts = group.split('#');
        if (parts.length < 6) return;
        const robotId = parts[0];
        const name = parts[1].split('&')[0] || '怪';
        const skin = String(parts[2] || DEFAULT_MONSTER_SKIN).split('&')[0];
        for (let i = 5; i < parts.length; i += 1) {
          const fields = parts[i].split('^');
          if (fields.length < 3) continue;
          if (fields.some(field => field === 'S2')) continue;
          const entity = { type: 'monster', robotId, instanceId: fields[0], name, x: Number(fields[1]), y: Number(fields[2]), skin, action: 'stand', direction: 0 };
          const moveField = fields.find(field => field.startsWith('L'));
          if (moveField) {
            const [pathId, direction] = moveField.slice(1).split(',');
            entity.direction = Number(direction || 0);
            entity.path = pathMap.get(pathId) || [];
          }
          if (Number.isFinite(entity.x) && Number.isFinite(entity.y)) entities.push(entity);
        }
      });
      return entities;
    }
    function showMoveMarker(x, y) {
      const pos = mapToScreen(x, y);
      $('moveMarker').style.left = `${pos.x}px`;
      $('moveMarker').style.top = `${pos.y}px`;
      show('moveMarker');
    }
    function showNpcDialog(npc) {
      setText('npcDialogTitle', `${npc.title || npc.name || 'NPC'}${npc.npcType || npc.type ? ' [' + (npc.npcType || npc.type) + ']' : ''}`);
      npcDialogState = { npc, talks: asArray(npc.talks), index: 0, options: buildNpcOptions(npc) };
      renderNpcDialogText();
      renderNpcActions();
      show('npcDialog');
    }
    function renderNpcDialogText() {
      const talks = npcDialogState.talks;
      setText('npcDialogText', talks.length ? talks[npcDialogState.index % talks.length] : '少侠，有何贵干？');
      const npc = npcDialogState.npc || {};
      setText('npcDialogMeta', `ID:${npc.id || npc.npcId || '-'} 类型:${npc.npcType || npc.type || '-'} 坐标:${npc.x || '-'},${npc.y || '-'}`);
      $('npcDialogNext').disabled = talks.length <= 1;
    }
    function renderNpcActions() {
      const box = $('npcDialogActions');
      box.innerHTML = '';
      npcDialogState.options.forEach(option => {
        const btn = document.createElement('button');
        btn.type = 'button';
        btn.className = 'npc-action';
        btn.textContent = option.label;
        btn.onclick = event => { event.stopPropagation(); option.run(); };
        box.appendChild(btn);
      });
      const next = document.createElement('button');
      next.id = 'npcDialogNext';
      next.type = 'button';
      next.textContent = '继续';
      next.onclick = nextNpcDialogText;
      next.disabled = npcDialogState.talks.length <= 1;
      const close = document.createElement('button');
      close.id = 'npcDialogClose';
      close.type = 'button';
      close.textContent = '离开';
      close.onclick = closeNpcDialog;
      box.append(next, close);
    }
    function buildNpcOptions(npc) {
      const id = String(npc.id || npc.npcId || '');
      const type = String(npc.npcType || npc.type || npc.title || npc.name || '');
      const options = [
        { label: '交互面板', run: () => showNpcWindow(npc) },
        { label: '打开商店', run: () => requestNpcShop(id) },
        { label: '治疗召唤兽', run: () => requestNpcCure(id) },
        { label: '领取任务', run: () => requestNpcTask(id, 'get') },
        { label: '放弃任务', run: () => requestNpcTask(id, 'giveup') },
        { label: '给予物品', run: () => requestNpcGive(id) },
      ];
      if (/商店|杂货|药|装备|武器|兑换|积分|商人|店/i.test(type)) return options;
      if (/巫医|治疗|医/i.test(type)) return [options[0], options[2], options[3], options[4], options[5], options[1]];
      if (/任务|师门|帮派|使者|长老|道长/i.test(type)) return [options[0], options[3], options[4], options[1], options[2], options[5]];
      return options;
    }
    function npcWindowOpen() {
      const modal = $('npcModal');
      return modal && !modal.classList.contains('hidden');
    }
    function showNpcWindow(npc = npcDialogState.npc || npcWindowState.npc || {}) {
      if (!npc || typeof npc !== 'object') return log('当前没有 NPC 数据，无法打开交互面板', 'err');
      npcWindowState = { npc, talks: asArray(npc.talks), index: 0 };
      renderNpcWindow();
      show('npcModal');
      closeNpcDialog();
      playSfx('click');
    }
    function closeNpcWindow() {
      hide('npcModal');
    }
    function renderNpcWindow() {
      const npc = npcWindowState.npc || {};
      const id = npc.id || npc.npcId || '-';
      const type = npc.npcType || npc.type || '-';
      const name = npc.title || npc.name || 'NPC';
      setTextOptional('npcWindowTitle', name);
      setTextOptional('npcWindowStats', `ID ${id} / ${type}`);
      setTextOptional('npcWindowName', name);
      setTextOptional('npcWindowMeta', `ID:${id} 类型:${type} 坐标:${npc.x || '-'},${npc.y || '-'}`);
      setImageSource('npcWindowSprite', tcpFrameUrl('stand', Number(npc.direction || npc.dir || 0), 0, resolveEntitySkin(npc, DEFAULT_NPC_SKIN)), tcpFrameUrl('stand', 0, 0, DEFAULT_NPC_SKIN));
      renderNpcWindowTalk();
      renderNpcWindowRows();
      renderNpcWindowActions();
    }
    function renderNpcWindowTalk() {
      const talks = npcWindowState.talks;
      setTextOptional('npcWindowTalk', talks.length ? talks[npcWindowState.index % talks.length] : '少侠，有何贵干？');
      const next = $('npcWindowNext');
      if (next) next.disabled = talks.length <= 1;
    }
    function setNpcWindowFeedback(text) {
      const talk = $('npcWindowTalk');
      if (talk && text) talk.textContent = text;
    }
    function renderNpcWindowRows() {
      const rows = $('npcWindowRows');
      if (!rows) return;
      const npc = npcWindowState.npc || {};
      const dataRows = [
        ['NPC ID', npc.id || npc.npcId || ''],
        ['类型', npc.npcType || npc.type || ''],
        ['地图坐标', `${npc.x || '-'},${npc.y || '-'}`],
        ['标题', npc.title || ''],
      ];
      rows.innerHTML = '';
      dataRows.filter(([, value]) => value !== undefined && value !== null && value !== '').forEach(([label, value]) => {
        const row = document.createElement('div');
        row.className = 'inventory-row';
        const key = document.createElement('b');
        key.textContent = label;
        const val = document.createElement('span');
        val.textContent = summarizeValue(value);
        row.append(key, val);
        rows.appendChild(row);
      });
    }
    function renderNpcWindowActions() {
      const box = $('npcWindowActions');
      if (!box) return;
      const npc = npcWindowState.npc || {};
      const id = String(npc.id || npc.npcId || '');
      box.innerHTML = '';
      const add = (label, handler, className = '') => {
        const button = document.createElement('button');
        button.type = 'button';
        button.textContent = label;
        if (className) button.className = className;
        button.onclick = () => {
          [...box.querySelectorAll('button')].forEach(item => item.classList.remove('is-active'));
          button.classList.add('is-active');
          setNpcWindowFeedback(`正在处理：${label}`);
          handler();
        };
        box.appendChild(button);
      };
      add('打开商店', () => requestNpcShop(id), 'primary');
      add('治疗召唤兽', () => requestNpcCure(id));
      add('领取任务', () => requestNpcTask(id, 'get'));
      add('放弃任务', () => requestNpcTask(id, 'giveup'));
      add('给予物品', () => requestNpcGive(id));
      add('任务面板', () => { showTaskWindow(panelState.raw.task || ''); send('taskN', ''); });
      add('打开背包', () => { showInventoryWindow(); send('packchange', ''); });
      add('原始详情', () => showRawPanel('NPC详情', npc));
    }
    function nextNpcWindowText() {
      npcWindowState.index += 1;
      renderNpcWindowTalk();
    }
    function nextNpcDialogText() {
      npcDialogState.index += 1;
      renderNpcDialogText();
    }
    function closeNpcDialog() {
      npcDialogState = { npc: null, talks: [], index: 0, options: [] };
      hide('npcDialog');
    }
    async function requestNpcShop(npcId) {
      if (!npcId) return log('NPC 缺少 ID，无法请求商店', 'err');
      const npc = resolveNpcContext(npcId);
      const type = npcShopType(npc);
      if (!type) {
        log(`NPC ${npcId} 缺少商店类型，尝试请求服务端商店`, 'err');
        send('shop', String(npcId));
        return;
      }
      if (NPC_SHOP_BALANCE_TYPES.has(type)) {
        log(`请求 NPC 特殊商店余额：${type}`);
        send('shop', type);
        return;
      }
      const data = normalizeNpcShopData(await loadNpcShopMetadata(type), npc);
      if (!shopEntries(data).length) {
        log(`NPC 商店类型 ${type} 没有本地货物表，保留原始 NPC 面板`, 'err');
        showRawPanel('NPC商店', { npcId, npc, type, data });
        return;
      }
      log(`打开 NPC 商店：npc=${npcId}, type=${type}, goods=${shopEntries(data).length}`);
      showShopWindow(data, `NPC商店 ${type}`);
    }
    function requestNpcCure(npcId) {
      const pet = panelState.pets[0] || null;
      if (!pet) {
        log(`请求 NPC 治疗：${npcId}，当前没有可发送的召唤兽数据`, 'err');
        showDetail('NPC治疗', '<div class="detail-empty">当前未解析到召唤兽数据，先进入游戏或点击“召唤兽”刷新后再试。</div>');
        return;
      }
      const payload = { npcId, roleSummoning: pet };
      log(`请求 NPC 治疗：${npcId}`);
      send('npccure', JSON.stringify(payload));
    }
    function requestNpcTask(npcId, mode) {
      if (!npcId) return log('NPC 缺少 ID，无法请求任务', 'err');
      const action = mode === 'giveup' ? 'E' : 'L';
      log(`${mode === 'giveup' ? '放弃' : '领取'} NPC 任务：${npcId}`);
      send('taskN', `${action}${npcId}`);
    }
    function requestNpcGive(npcId) {
      if (!npcId) return log('NPC 缺少 ID，无法给予物品', 'err');
      const items = panelState.items.filter(item => itemRgid(item));
      showTradeWindow('give', npcId);
      if (!items.length) send('packchange', '');
    }
    function itemRgid(item) {
      return firstValue(item, ['rgid', 'Rgid', 'goodstableId', 'id'], '');
    }
    function itemByRgid(rgid) {
      return inventoryItems().find(item => String(itemRgid(item)) === String(rgid)) || null;
    }
    function roleIdValue() {
      return firstValue(currentRole || panelState.role || {}, ['role_id', 'roleId', 'id'], '');
    }
    function roleNameValue() {
      return firstValue(currentRole || panelState.role || {}, ['rolename', 'name'], '');
    }
    function friendRefreshPayload() {
      const roleid = String(roleIdValue() || '').trim();
      if (!roleid) {
        log('当前角色ID缺失，无法刷新好友列表', 'err');
        return '';
      }
      return roleid;
    }
    function sendFriendRefresh() {
      const payload = friendRefreshPayload();
      if (payload) send('friend', payload);
    }
    function friendRelationPayload(targetRoleId) {
      const roleid = String(roleIdValue() || '').trim();
      const friendid = String(targetRoleId || '').trim();
      if (!roleid) {
        log('当前角色ID缺失，无法操作好友', 'err');
        return '';
      }
      if (!/^\d+$/.test(friendid)) {
        log('好友操作需要目标角色ID', 'err');
        return '';
      }
      return JSON.stringify({ roleid, friendid });
    }
    function sendFriendRelation(action, targetRoleId) {
      const payload = friendRelationPayload(targetRoleId);
      if (payload) send(action, payload);
    }
    function sendPackChangeForItem(item, mode = 1) {
      if (!item || !itemRgid(item)) return;
      send('packchange', JSON.stringify({ I: Number(mode) || 1, list: [item] }));
    }
    function consumeLocalItem(item, count = 1) {
      const current = Math.max(0, inventoryItemCount(item));
      const next = Math.max(0, current - Math.max(1, Number(count) || 1));
      const stored = outboundUsetimeForItem(item, next);
      ['usetime', 'count', 'num', 'sum'].forEach(key => {
        if (!Object.prototype.hasOwnProperty.call(item, key)) return;
        item[key] = key === 'usetime' ? stored : next;
      });
      if (!Object.prototype.hasOwnProperty.call(item, 'usetime')) item.usetime = stored;
      return next;
    }
    function sendGiveItem(rgid, sum = 1, type = 1, otherName = '') {
      if (!rgid) return log('物品缺少 rgid，无法给予', 'err');
      const payload = { rgid: String(rgid), sum: Math.max(1, Number(sum) || 1), type: Number(type) || 1 };
      if (payload.type === 0) {
        if (!otherName) return log('给予玩家需要填写玩家名', 'err');
        payload.otherName = otherName;
      }
      log(`发送给予/回收：rgid=${payload.rgid} x${payload.sum} type=${payload.type}`);
      send('give', JSON.stringify(payload));
    }
    function tradeGoodPayload(rgid, sum = 1) {
      const item = itemByRgid(rgid);
      if (!item) return null;
      const count = Math.max(1, Math.min(inventoryItemCount(item), Number(sum) || 1));
      const goods = { ...item, usetime: outboundUsetimeForItem(item, count) };
      return { i: true, goods };
    }
    function sendTransState(code, target = '') {
      const nextCode = String(code);
      let payload = nextCode;
      if (nextCode === '0' || nextCode === '1') {
        const name = String(target || '').trim();
        if (!name) return log(nextCode === '0' ? '发起交易需要对方角色名' : '同意交易需要对方角色名', 'err');
        payload = `${nextCode}|${name}`;
      }
      send('TransState', payload);
    }
    function sendTransGood(rgid, sum = 1) {
      const payload = tradeGoodPayload(rgid, sum);
      if (!payload) return log('当前没有可交易物品', 'err');
      log(`提交交易物品：rgid=${rgid} x${payload.goods.usetime}`);
      send('TransGood', JSON.stringify(payload));
    }
    function stallCommodityForItem(rgid, price = 1, sum = 1) {
      const item = itemByRgid(rgid);
      if (!item) return null;
      const count = Math.max(1, Math.min(inventoryItemCount(item), Number(sum) || 1));
      return { good: { ...item, usetime: outboundUsetimeForItem(item, count) }, money: Math.max(1, Number(price) || 1), currency: 'D' };
    }
    function stallEntryCommodities(entry) {
      const goods = asArray(entry?.goodstables).filter(Boolean);
      const pets = asArray(entry?.pets).filter(Boolean);
      return goods.concat(pets);
    }
    function stallEntryBuyId(entry) {
      const direct = firstValue(entry || {}, ['buyid', 'rgid', 'Rgid', 'goodstableId'], '');
      if (direct) return direct;
      const commodity = stallEntryCommodities(entry).find(item => item?.good || item?.pet || item?.lingbao);
      return firstValue(commodity?.good || commodity?.pet || commodity?.lingbao || {}, ['rgid', 'Rgid', 'goodstableId', 'sid', 'baoid'], firstValue(entry || {}, ['goodsid'], ''));
    }
    function stallEntryStallId(entry) {
      return Number(firstValue(entry || {}, ['stallId', 'stallid', 'id'], 0)) || 0;
    }
    function currentStallPayload(itemRgidValue, price = 1, sum = 1, state = 0) {
      const goodstables = Array.from({ length: 24 }, () => null);
      const commodity = stallCommodityForItem(itemRgidValue, price, sum);
      if (commodity) goodstables[0] = commodity;
      return {
        id: Number(firstValue(panelState.raw.stall || {}, ['id'], 0)) || 1,
        mapid: Number(firstValue(currentRole || {}, ['mapid', 'mapId'], 0)) || 0,
        roleid: roleIdValue(),
        role: roleNameValue(),
        stall: `${roleNameValue() || '玩家'}的摊位`,
        state: Number(state),
        x: Number(firstValue(currentRole || {}, ['x', 'X'], 0)) || 0,
        y: Number(firstValue(currentRole || {}, ['y', 'Y'], 0)) || 0,
        goodstables,
        pets: Array.from({ length: 5 }, () => null),
      };
    }
    function stallBuyPayload(entry, buyId, sum = 1) {
      const stallId = stallEntryStallId(entry);
      const entryBuyId = String(stallEntryBuyId(entry) || '');
      const requestedBuyId = String(buyId || '').trim();
      return {
        id: stallId || Number(firstValue(entry || {}, ['id'], 0)) || 0,
        roleid: roleIdValue(),
        type: Number(firstValue(entry || {}, ['type', 'commodityType'], 0)) || 0,
        buyid: entryBuyId || requestedBuyId,
        sum: Math.max(1, Number(sum) || 1),
      };
    }
    function entryKey(item, index, keys, prefix) {
      const id = firstValue(item, keys, '');
      return id ? `${prefix}:${id}` : `${prefix}:index:${index}`;
    }
    function entryTitle(item, keys, fallback) {
      return firstValue(item, keys, fallback);
    }
    function selectedEntry(list, selectedKey, keys, prefix) {
      let index = list.findIndex((item, itemIndex) => entryKey(item, itemIndex, keys, prefix) === selectedKey);
      if (index < 0 && list.length) index = 0;
      return { item: index >= 0 ? list[index] : null, index, key: index >= 0 ? entryKey(list[index], index, keys, prefix) : '' };
    }
    function renderRows(container, rows) {
      container.innerHTML = '';
      rows.filter(([, value]) => value !== undefined && value !== null && value !== '').forEach(([label, value]) => {
        const row = document.createElement('div');
        row.className = 'inventory-row';
        const key = document.createElement('b');
        key.textContent = label;
        const val = document.createElement('span');
        val.textContent = summarizeValue(value);
        row.append(key, val);
        container.appendChild(row);
      });
    }
    function appendWindowButton(container, label, handler, className = '') {
      const button = document.createElement('button');
      button.type = 'button';
      button.textContent = label;
      if (className) button.className = className;
      button.onclick = handler;
      container.appendChild(button);
      return button;
    }
    function appendWindowInput(container, placeholder, value = '', type = 'text') {
      const input = document.createElement('input');
      input.type = type;
      input.placeholder = placeholder;
      input.value = value;
      if (type === 'number') {
        input.min = '1';
        input.className = 'inventory-count-input';
      }
      container.appendChild(input);
      return input;
    }
    function appendWindowSelect(container, options) {
      const select = document.createElement('select');
      options.forEach(([value, label]) => {
        const option = document.createElement('option');
        option.value = String(value);
        option.textContent = String(label);
        select.appendChild(option);
      });
      container.appendChild(select);
      return select;
    }
    function appendActionNote(container, text, className = '') {
      const note = document.createElement('div');
      note.className = `action-note${className ? ` ${className}` : ''}`;
      note.textContent = text;
      container.appendChild(note);
      return note;
    }
    function setButtonDisabled(button, disabled, title = '') {
      if (!button) return button;
      button.disabled = !!disabled;
      button.title = disabled ? title : '';
      return button;
    }
    function numericValue(value) {
      const number = Number(String(value ?? '').replace(/[^\d.-]/g, ''));
      return Number.isFinite(number) ? number : null;
    }
    function formatAmount(value) {
      const number = numericValue(value);
      return number === null ? (value === undefined || value === null || value === '' ? '-' : String(value)) : number.toLocaleString();
    }
    function setTabActive(ids, activeId) {
      ids.forEach(id => {
        const el = $(id);
        if (el) el.classList.toggle('active', id === activeId);
      });
    }
    function socialWindowOpen() {
      const modal = $('socialModal');
      return modal && !modal.classList.contains('hidden');
    }
    function normalizeSocialTab(tab) {
      return tab === 'friends' || tab === 'friend' ? 'friends' : 'team';
    }
    function socialEntries(tab = socialState.tab) {
      return normalizeSocialTab(tab) === 'friends' ? panelState.friends : (panelState.team || []);
    }
    function socialKeys(tab = socialState.tab) {
      return normalizeSocialTab(tab) === 'friends'
        ? ['role_id', 'roleId', 'friendId', 'id', 'name', 'rolename', 'friendName']
        : ['teamId', 'teamid', 'id', 'captainId', 'role_id', 'roleId', 'rolename', 'name'];
    }
    function socialSelectedKey(tab = socialState.tab) {
      return normalizeSocialTab(tab) === 'friends' ? socialState.selectedFriend : socialState.selectedTeam;
    }
    function setSocialSelectedKey(tab, key) {
      if (normalizeSocialTab(tab) === 'friends') socialState.selectedFriend = String(key || '');
      else socialState.selectedTeam = String(key || '');
    }
    function showSocialWindow(tab = 'team') {
      socialState.tab = normalizeSocialTab(tab);
      renderSocialWindow();
      show('socialModal');
      playSfx('click');
      if (socialState.tab === 'friends') sendFriendRefresh();
      else {
        send('team4', '');
        send('team6', '');
      }
    }
    function closeSocialWindow() {
      hide('socialModal');
    }
    function refreshSocialWindowIfOpen() {
      if (socialWindowOpen()) renderSocialWindow();
    }
    function selectSocialItem(key) {
      setSocialSelectedKey(socialState.tab, key);
      renderSocialWindow();
    }
    function renderSocialWindow() {
      const tab = normalizeSocialTab(socialState.tab);
      const list = $('socialList');
      if (!list) return;
      const entries = socialEntries(tab);
      const keys = socialKeys(tab);
      const selected = selectedEntry(entries, socialSelectedKey(tab), keys, tab);
      setSocialSelectedKey(tab, selected.key);
      setTabActive(['socialTeamTab', 'socialFriendTab'], tab === 'friends' ? 'socialFriendTab' : 'socialTeamTab');
      setTextOptional('socialWindowTitle', tab === 'friends' ? '好友' : '队伍');
      setTextOptional('socialWindowStats', tab === 'friends' ? `${entries.length} 个好友` : `${entries.length} 条队伍数据`);
      list.innerHTML = '';
      if (!entries.length) {
        const empty = document.createElement('div');
        empty.className = 'social-empty';
        empty.textContent = tab === 'friends' ? '暂无好友数据，点击刷新向服务端拉取。' : '暂无队伍数据，可创建队伍或刷新状态。';
        list.appendChild(empty);
      } else {
        entries.forEach((item, index) => {
          const key = entryKey(item, index, keys, tab);
          const button = document.createElement('button');
          button.type = 'button';
          button.className = 'social-card';
          if (key === selected.key) button.classList.add('selected');
          button.onclick = () => selectSocialItem(key);
          const title = document.createElement('b');
          title.textContent = tab === 'friends'
            ? entryTitle(item, ['rolename', 'name', 'friendName', 'role_id', 'roleId'], `好友${index + 1}`)
            : entryTitle(item, ['teamName', 'captainName', 'rolename', 'name', 'teamId', 'id'], `队伍${index + 1}`);
          const meta = document.createElement('span');
          meta.textContent = tab === 'friends'
            ? `ID ${firstValue(item, ['role_id', 'roleId', 'friendId', 'id'], '-')} / ${firstValue(item, ['online', 'state'], '状态未知')}`
            : `队长 ${firstValue(item, ['captainName', 'captain', 'rolename', 'name'], '-')} / ${firstValue(item, ['state', 'status', 'num', 'memberCount'], '状态未知')}`;
          button.append(title, meta);
          list.appendChild(button);
        });
      }
      renderSocialDetail(selected.item, selected.index, tab);
    }
    function renderSocialDetail(item, index, tab = socialState.tab) {
      const rows = $('socialDetailRows');
      const actions = $('socialActions');
      if (!rows || !actions) return;
      actions.innerHTML = '';
      if (normalizeSocialTab(tab) === 'friends') {
        setTextOptional('socialDetailTitle', item ? entryTitle(item, ['rolename', 'name', 'friendName'], `好友${index + 1}`) : '好友');
        setTextOptional('socialDetailMeta', item ? `ID ${firstValue(item, ['role_id', 'roleId', 'friendId', 'id'], '-')}` : '添加、删除、私聊和刷新');
        renderRows(rows, item ? objectRows(item, [['名称', ['rolename', 'name', 'friendName']], ['ID', ['role_id', 'roleId', 'friendId', 'id']], ['等级', ['grade', 'level']], ['在线', ['online', 'state']]]) : []);
        const target = appendWindowInput(actions, '角色ID/名称', item ? firstValue(item, ['role_id', 'roleId', 'friendId', 'id', 'rolename', 'name', 'friendName'], '') : '');
        appendWindowButton(actions, '刷新', () => sendFriendRefresh(), 'primary');
        appendWindowButton(actions, '添加', () => sendFriendRelation('addfriend', target.value.trim()));
        appendWindowButton(actions, '删除', () => sendFriendRelation('deletefriend', target.value.trim()), 'danger');
        const message = appendWindowInput(actions, '私聊内容', $('chatInput')?.value.trim() || '');
        appendWindowButton(actions, '私聊', () => send('friendchat', JSON.stringify({ roleId: target.value.trim(), message: message.value.trim() })));
        return;
      }
      setTextOptional('socialDetailTitle', item ? entryTitle(item, ['teamName', 'captainName', 'rolename', 'name', 'teamId', 'id'], `队伍${index + 1}`) : '队伍');
      setTextOptional('socialDetailMeta', item ? `队伍 ${firstValue(item, ['teamId', 'teamid', 'id'], '-')}` : '创建、申请、状态和申请列表');
      renderRows(rows, item ? objectRows(item, [['队伍ID', ['teamId', 'teamid', 'id']], ['队长', ['captainName', 'captain', 'rolename', 'name']], ['成员', ['memberCount', 'num', 'count']], ['状态', ['state', 'status']], ['等级', ['level', 'grade']]]) : []);
      appendWindowButton(actions, '创建队伍', () => send('team1', ''), 'primary');
      appendWindowButton(actions, '刷新状态', () => { send('team4', ''); send('team6', ''); });
      const applyTarget = appendWindowInput(actions, '队长/队伍ID', item ? firstValue(item, ['teamId', 'teamid', 'id', 'captainId', 'captainName'], '') : '');
      appendWindowButton(actions, '申请入队', () => send('team2', applyTarget.value.trim()));
      const opInput = appendWindowInput(actions, '队伍操作参数', applyTarget.value.trim());
      appendWindowButton(actions, '队伍操作', () => send('team5', opInput.value.trim()));
      const enlist = appendWindowInput(actions, '招募内容', '组队招募');
      appendWindowButton(actions, '发布招募', () => send('enlist', JSON.stringify({ content: enlist.value.trim(), level: Number(firstValue(currentRole, ['grade', 'level'], 0)) || 0 })));
    }
    function gangWindowOpen() {
      const modal = $('gangModal');
      return modal && !modal.classList.contains('hidden');
    }
    function showGangWindow() {
      renderGangWindow();
      show('gangModal');
      playSfx('click');
      send('ganglist', '');
    }
    function closeGangWindow() {
      hide('gangModal');
    }
    function refreshGangWindowIfOpen() {
      if (gangWindowOpen()) renderGangWindow();
    }
    function selectGangItem(key) {
      gangState.selectedKey = String(key || '');
      renderGangWindow();
    }
    function renderGangWindow() {
      const list = $('gangList');
      if (!list) return;
      const entries = panelState.gang || [];
      const keys = ['gangId', 'gangid', 'id', 'name', 'gangname'];
      const selected = selectedEntry(entries, gangState.selectedKey, keys, 'gang');
      gangState.selectedKey = selected.key;
      setTextOptional('gangWindowStats', `${entries.length} 条帮派数据`);
      list.innerHTML = '';
      if (!entries.length) {
        const empty = document.createElement('div');
        empty.className = 'social-empty';
        empty.textContent = '暂无帮派数据，点击刷新帮派列表。';
        list.appendChild(empty);
      } else {
        entries.forEach((item, index) => {
          const key = entryKey(item, index, keys, 'gang');
          const button = document.createElement('button');
          button.type = 'button';
          button.className = 'social-card';
          if (key === selected.key) button.classList.add('selected');
          button.onclick = () => selectGangItem(key);
          const title = document.createElement('b');
          title.textContent = entryTitle(item, ['gangname', 'name', 'gangName', 'gangId', 'id'], `帮派${index + 1}`);
          const meta = document.createElement('span');
          meta.textContent = `帮主 ${firstValue(item, ['leader', 'leaderName', 'gangbelong', 'rolename'], '-')} / ${firstValue(item, ['memberCount', 'num', 'level', 'grade'], '状态未知')}`;
          button.append(title, meta);
          list.appendChild(button);
        });
      }
      renderGangDetail(selected.item, selected.index);
    }
    function renderGangDetail(item, index) {
      const rows = $('gangDetailRows');
      const actions = $('gangActions');
      if (!rows || !actions) return;
      actions.innerHTML = '';
      setTextOptional('gangDetailTitle', item ? entryTitle(item, ['gangname', 'name', 'gangName'], `帮派${index + 1}`) : '帮派');
      setTextOptional('gangDetailMeta', item ? `ID ${firstValue(item, ['gangId', 'gangid', 'id'], '-')}` : '申请、创建、捐款和管理');
      renderRows(rows, item ? objectRows(item, [['帮派ID', ['gangId', 'gangid', 'id']], ['名称', ['gangname', 'name', 'gangName']], ['帮主', ['leader', 'leaderName', 'gangbelong', 'rolename']], ['等级', ['level', 'grade']], ['成员', ['memberCount', 'num', 'count']]]) : []);
      appendWindowButton(actions, '刷新帮派', () => send('ganglist', ''), 'primary');
      const target = appendWindowInput(actions, '帮派ID/角色名', item ? firstValue(item, ['gangId', 'gangid', 'id', 'name', 'gangname'], '') : '');
      appendWindowButton(actions, '申请入帮', () => send('gangapply', target.value.trim()));
      appendWindowButton(actions, '进入帮派', () => send('intogang', target.value.trim()));
      appendWindowButton(actions, '退出帮派', () => send('gangretreat', ''), 'danger');
      const createName = appendWindowInput(actions, '新帮派名称');
      appendWindowButton(actions, '创建帮派', () => send('gangcreate', JSON.stringify({ gangName: createName.value.trim(), announcement: '' })));
      const donate = appendWindowInput(actions, '捐款金额', '1000', 'number');
      appendWindowButton(actions, '捐款', () => send('givemoney', donate.value.trim()));
      appendWindowButton(actions, '同意', () => send('gangagree', target.value.trim()));
      appendWindowButton(actions, '拒绝', () => send('gangrefuse', target.value.trim()));
      appendWindowButton(actions, '任命', () => send('gangappoint', target.value.trim()));
    }
    function tradeWindowOpen() {
      const modal = $('tradeModal');
      return modal && !modal.classList.contains('hidden');
    }
    function normalizeTradeTab(tab) {
      if (tab === 'give') return 'give';
      if (tab === 'stall') return 'stall';
      return 'trade';
    }
    function tradeEntries(tab = tradeState.tab) {
      const normalized = normalizeTradeTab(tab);
      if (normalized === 'give') return inventoryItems().filter(item => itemRgid(item));
      return panelState.trade || [];
    }
    function tradeKeys(tab = tradeState.tab) {
      const normalized = normalizeTradeTab(tab);
      if (normalized === 'give') return ['rgid', 'Rgid', 'goodstableId', 'id'];
      if (normalized === 'stall') return ['stallId', 'stallid', 'goodsid', 'id', 'shopid'];
      return ['tradeId', 'transId', 'roleId', 'role_id', 'id', 'name'];
    }
    function tradeSelectedKey(tab = tradeState.tab) {
      const normalized = normalizeTradeTab(tab);
      if (normalized === 'give') return tradeState.selectedGive;
      if (normalized === 'stall') return tradeState.selectedStall;
      return tradeState.selectedTrade;
    }
    function setTradeSelectedKey(tab, key) {
      const normalized = normalizeTradeTab(tab);
      if (normalized === 'give') tradeState.selectedGive = String(key || '');
      else if (normalized === 'stall') tradeState.selectedStall = String(key || '');
      else tradeState.selectedTrade = String(key || '');
    }
    function showTradeWindow(tab = 'trade', npcId = '') {
      tradeState.tab = normalizeTradeTab(tab);
      if (npcId) tradeState.npcId = String(npcId);
      renderTradeWindow();
      show('tradeModal');
      playSfx('click');
      if (tradeState.tab === 'give' && !tradeEntries('give').length) send('packchange', '');
    }
    function closeTradeWindow() {
      hide('tradeModal');
    }
    function refreshTradeWindowIfOpen() {
      if (tradeWindowOpen()) renderTradeWindow();
    }
    function selectTradeItem(key) {
      setTradeSelectedKey(tradeState.tab, key);
      renderTradeWindow();
    }
    function selectTradeTab(tab) {
      tradeState.tab = normalizeTradeTab(tab);
      renderTradeWindow();
      if (tradeState.tab === 'give' && !tradeEntries('give').length) send('packchange', '');
    }
    function renderTradeWindow() {
      const tab = normalizeTradeTab(tradeState.tab);
      const list = $('tradeList');
      if (!list) return;
      const entries = tradeEntries(tab);
      const keys = tradeKeys(tab);
      const selected = selectedEntry(entries, tradeSelectedKey(tab), keys, tab);
      setTradeSelectedKey(tab, selected.key);
      setTabActive(['tradeMainTab', 'tradeGiveTab', 'tradeStallTab'], tab === 'give' ? 'tradeGiveTab' : tab === 'stall' ? 'tradeStallTab' : 'tradeMainTab');
      setTextOptional('tradeWindowTitle', tab === 'give' ? '给予' : tab === 'stall' ? '摆摊' : '交易');
      setTextOptional('tradeWindowStats', tab === 'give' ? `${entries.length} 个可给予物品` : `${entries.length} 条交易数据`);
      list.innerHTML = '';
      if (!entries.length) {
        const empty = document.createElement('div');
        empty.className = 'social-empty';
        empty.textContent = tab === 'give' ? '暂无可给予物品，点击刷新背包。' : '暂无交易回包数据，可直接使用右侧操作。';
        list.appendChild(empty);
      } else {
        entries.forEach((item, index) => {
          const key = entryKey(item, index, keys, tab);
          const button = document.createElement('button');
          button.type = 'button';
          button.className = 'social-card';
          if (key === selected.key) button.classList.add('selected');
          button.onclick = () => selectTradeItem(key);
          const title = document.createElement('b');
          title.textContent = tab === 'give'
            ? inventoryItemName(item)
            : entryTitle(item, ['name', 'rolename', 'goodsname', 'goodName', 'shopname', 'id'], `${tab === 'stall' ? '摊位' : '交易'}${index + 1}`);
          const meta = document.createElement('span');
          meta.textContent = tab === 'give'
            ? `数量 ${inventoryItemCount(item)} / ${itemRgid(item)}`
            : `ID ${firstValue(item, ['id', 'roleId', 'goodsid', 'stallId'], '-')} / ${firstValue(item, ['state', 'status', 'price'], '状态未知')}`;
          button.append(title, meta);
          list.appendChild(button);
        });
      }
      renderTradeDetail(selected.item, selected.index, tab);
    }
    function renderTradeDetail(item, index, tab = tradeState.tab) {
      const rows = $('tradeDetailRows');
      const actions = $('tradeActions');
      if (!rows || !actions) return;
      actions.innerHTML = '';
      if (tab === 'give') {
        setTextOptional('tradeDetailTitle', item ? inventoryItemName(item) : '给予物品');
        setTextOptional('tradeDetailMeta', item ? `数量 ${inventoryItemCount(item)} / ${itemRgid(item)}` : '选择背包物品后提交给予或回收');
        renderRows(rows, item ? objectRows(item, [['名称', ['goodsname', 'goodName', 'name']], ['数量', ['usetime', 'count', 'num', 'sum']], ['物品ID', ['rgid', 'Rgid', 'goodstableId', 'id']], ['类型', ['type', 'goodstype']]]) : []);
        appendWindowButton(actions, '刷新背包', () => send('packchange', ''), 'primary');
        if (!item) return;
        const count = appendWindowInput(actions, '数量', '1', 'number');
        const type = appendWindowSelect(actions, [['1', '金币回收'], ['2', '绑玉回收'], ['3', '限时回收'], ['0', '给予玩家']]);
        const target = appendWindowInput(actions, '玩家名');
        appendActionNote(actions, '类型为“给予玩家”时必须填写玩家名；回收类操作会真实消耗物品。');
        appendWindowButton(actions, '提交', () => {
          if (Number(type.value) === 0 && !target.value.trim()) return log('给予玩家需要填写玩家名或目标 ID', 'err');
          const message = Number(type.value) === 0
            ? `确认将 ${inventoryItemName(item)} x${Number(count.value) || 1} 给予 ${target.value.trim()}？`
            : `确认回收 ${inventoryItemName(item)} x${Number(count.value) || 1}？`;
          if (!confirm(message)) return;
          sendGiveItem(itemRgid(item), Number(count.value) || 1, Number(type.value) || 1, target.value.trim());
        }, 'primary');
        if (tradeState.npcId) appendWindowButton(actions, 'NPC 原始详情', () => showRawPanel('给予目标', { npcId: tradeState.npcId }));
        return;
      }
      if (tab === 'stall') {
        setTextOptional('tradeDetailTitle', item ? entryTitle(item, ['shopname', 'goodsname', 'goodName', 'name', 'id'], `摊位${index + 1}`) : '摆摊');
        setTextOptional('tradeDetailMeta', '上架、查询和购买摊位商品');
        renderRows(rows, item ? objectRows(item, [['摊位ID', ['stallId', 'stallid', 'id']], ['货物rgid', ['rgid', 'Rgid', 'buyid']], ['价格', ['price', 'money']], ['数量', ['num', 'count', 'sum']], ['状态', ['state', 'status']]]) : []);
        const itemSelect = appendItemSelect(actions, 'stallItem');
        const price = appendWindowInput(actions, '价格', '1', 'number');
        const count = appendWindowInput(actions, '数量', '1', 'number');
        appendActionNote(actions, '摆摊上架、更新和购买都可能改变物品或货币，提交前确认价格和数量。');
        appendWindowButton(actions, '上架/更新', () => {
          if (!itemSelect?.value) return log('当前没有可摆摊物品', 'err');
          if (!confirm(`确认上架/更新物品，价格 ${price.value}，数量 ${count.value}？`)) return;
          send('stall', JSON.stringify(currentStallPayload(itemSelect.value, Number(price.value) || 1, Number(count.value) || 1, 0)));
        }, 'primary');
        const stallId = appendWindowInput(actions, '摊位ID', item ? String(stallEntryStallId(item) || '') : '');
        const buyId = appendWindowInput(actions, '货物rgid', item ? String(stallEntryBuyId(item) || '') : '');
        appendWindowButton(actions, '查询摊位', () => send('stallget', stallId.value.trim()));
        appendWindowButton(actions, '购买', () => {
          if (!stallId.value.trim() || !buyId.value.trim()) return log('购买摊位货物需要摊位 ID 和货物 rgid', 'err');
          if (!confirm(`确认购买摊位 ${stallId.value.trim()} 的货物 ${buyId.value.trim()} x${Number(count.value) || 1}？`)) return;
          send('stallbuy', JSON.stringify(stallBuyPayload({ ...(item || {}), id: stallId.value.trim(), buyid: buyId.value.trim() }, buyId.value.trim(), Number(count.value) || 1)));
        });
        appendWindowButton(actions, '收摊', () => {
          if (confirm('确认收摊？')) send('stall', JSON.stringify(currentStallPayload('', 1, 1, 3)));
        }, 'danger');
        return;
      }
      setTextOptional('tradeDetailTitle', item ? entryTitle(item, ['name', 'rolename', 'roleName', 'id'], `交易${index + 1}`) : '交易');
      setTextOptional('tradeDetailMeta', item ? `状态 ${firstValue(item, ['state', 'status'], '-')}` : '发起、确认、取消交易和提交交易物品');
      renderRows(rows, item ? objectRows(item, [['交易ID', ['tradeId', 'transId', 'id']], ['对方', ['rolename', 'name', 'roleName']], ['状态', ['state', 'status']], ['物品', ['goods', 'items', 'list']]]) : []);
      const target = appendWindowInput(actions, '对方角色ID/名称', item ? firstValue(item, ['roleId', 'role_id', 'name', 'rolename'], '') : '');
      appendActionNote(actions, '交易协议会进入双方确认流程；没有对方 ID/名称时只发送状态查询。');
      appendWindowButton(actions, '发起交易', () => {
        if (!target.value.trim()) return log('发起交易需要对方角色 ID 或名称', 'err');
        sendTransState(0, target.value.trim());
      }, 'primary');
      appendWindowButton(actions, '同意交易', () => sendTransState(1, target.value.trim()));
      appendWindowButton(actions, '锁定', () => sendTransState(3));
      appendWindowButton(actions, '解锁', () => sendTransState(4));
      appendWindowButton(actions, '确认', () => sendTransState(5), 'primary');
      const itemSelect = appendItemSelect(actions, 'tradeItem');
      const count = appendWindowInput(actions, '数量', '1', 'number');
      appendWindowButton(actions, '提交物品', () => {
        if (!itemSelect?.value) return log('当前没有可交易物品', 'err');
        if (!confirm(`确认提交交易物品 x${Number(count.value) || 1}？`)) return;
        sendTransGood(itemSelect.value, Number(count.value) || 1);
      });
      appendWindowButton(actions, '取消交易', () => {
        if (confirm('确认取消当前交易？')) sendTransState(2);
      }, 'danger');
    }
    function shopWindowOpen() {
      const modal = $('shopModal');
      return modal && !modal.classList.contains('hidden');
    }
    function shopEntries(data = shopState.data || panelState.raw.shop || panelState.raw.shopGood) {
      const parsed = typeof data === 'string' ? safeJson(data, data) : data;
      const shopList = parsed?.shopList || parsed?.eshops || parsed?.goods || parsed?.goodsList || parsed?.shopGoods || parsed?.list || parsed?.items;
      return Array.isArray(parsed) ? parsed : asArray(shopList);
    }
    async function openEshopWindow() {
      const data = normalizeEshopData(await loadEshopMetadata());
      if (!shopEntries(data).length) {
        log('本地商城货物表为空，无法打开商城', 'err');
        showRawPanel('商城', data);
        return;
      }
      log(`打开商城：goods=${shopEntries(data).length}`);
      showShopWindow(data, '商城');
    }
    function showShopWindow(data = shopState.data, title = shopState.title || '商店') {
      shopState.data = data;
      shopState.title = title || '商店';
      panelState.shop = shopEntries(data);
      const selected = selectedEntry(panelState.shop, shopState.selectedKey, ['shopid', 'cd', 'eshopid', 'id', 'goodsid'], 'shop');
      shopState.selectedKey = selected.key;
      renderShopWindow();
      show('shopModal');
      playSfx('click');
    }
    function closeShopWindow() {
      hide('shopModal');
    }
    function refreshShopWindowIfOpen() {
      if (shopWindowOpen()) renderShopWindow();
    }
    function selectShopItem(key) {
      shopState.selectedKey = String(key || '');
      renderShopWindow();
    }
    function renderShopWindow() {
      const list = $('shopList');
      if (!list) return;
      const entries = shopEntries();
      panelState.shop = entries;
      const keys = ['shopid', 'cd', 'eshopid', 'id', 'goodsid'];
      const selected = selectedEntry(entries, shopState.selectedKey, keys, 'shop');
      shopState.selectedKey = selected.key;
      setTextOptional('shopWindowTitle', shopState.title || '商店');
      setTextOptional('shopWindowStats', `${entries.length} 件货物`);
      list.innerHTML = '';
      if (!entries.length) {
        const empty = document.createElement('div');
        empty.className = 'social-empty';
        empty.textContent = '暂无商店货物数据。';
        list.appendChild(empty);
      } else {
        entries.forEach((item, index) => {
          const key = entryKey(item, index, keys, 'shop');
          const button = document.createElement('button');
          button.type = 'button';
          button.className = 'social-card';
          if (key === selected.key) button.classList.add('selected');
          button.onclick = () => selectShopItem(key);
          const title = document.createElement('b');
          title.textContent = shopItemName(item, `货物${index + 1}`);
          const meta = document.createElement('span');
          meta.textContent = `价格 ${shopItemPrice(item)} / 数量 ${shopItemStock(item)}`;
          button.append(title, meta);
          list.appendChild(button);
        });
      }
      renderShopDetail(selected.item, selected.index);
    }
    function renderShopDetail(item, index) {
      const rows = $('shopDetailRows');
      const actions = $('shopActions');
      if (!rows || !actions) return;
      actions.innerHTML = '';
      setTextOptional('shopDetailTitle', item ? shopItemName(item, `货物${index + 1}`) : '商店货物');
      setTextOptional('shopDetailMeta', item ? `货物ID ${shopItemId(item) || '-'}` : '等待商店数据');
      renderRows(rows, item ? objectRows(item, [['名称', ['shopname', 'eshopname', 'goodsname', 'goodName', 'name']], ['价格', ['shopprice', 'eshopprice', 'price', 'money', 'value']], ['数量', ['num', 'count', 'sum', 'lNum', 'eshopnum']], ['货物ID', ['shopid', 'cd', 'eshopid', 'goodsid', 'id']], ['物品ID', ['shopiid', 'eshopiid', 'gid', 'rgid']], ['类型', ['shoptype', 'eshoptype', 'type', 'goodstype']]]) : []);
      appendWindowButton(actions, '刷新商店', () => {
        const npcId = firstValue(npcWindowState.npc || {}, ['id', 'npcId'], '');
        if (npcId) requestNpcShop(npcId);
        else openEshopWindow();
      }, 'primary');
      if (!item) {
        appendWindowButton(actions, '协议详情', () => showRawPanel(shopState.title || '商店', shopState.data || {}));
        return;
      }
      const count = appendWindowInput(actions, '数量', '1', 'number');
      count.max = String(shopItemMaxCount(item));
      const parsed = typeof shopState.data === 'string' ? safeJson(shopState.data, {}) : (shopState.data || {});
      const nId = firstValue(parsed, ['nId', 'nid'], '');
      const ate = Number(firstValue(parsed, ['ate'], (nId || parsed.type === 0) ? 3 : firstValue(item, ['ate'], 1)));
      const totalNote = appendActionNote(actions, '', 'shop-total');
      const updateTotalNote = () => {
        const value = Math.max(1, Math.min(shopItemMaxCount(item), Number(count.value) || 1));
        count.value = String(value);
        totalNote.textContent = `单价 ${formatAmount(shopItemPrice(item))}，合计 ${shopItemTotal(item, value)} ${shopItemCurrency(item)}`;
      };
      count.oninput = updateTotalNote;
      updateTotalNote();
      const buyButton = appendWindowButton(actions, '确认购买', () => confirmShopPurchase(item, shopItemId(item), ate, nId, Number(count.value) || 1), 'primary');
      setButtonDisabled(buyButton, !canBuyShopItem(item), '当前货物缺少 ID 或库存为 0');
      appendWindowButton(actions, '查价', () => send('shopPrice', `${ate === 0 ? 0 : 1}|${shopItemId(item) || ''}`));
      if (shopState.lastPurchase) {
        appendActionNote(actions, `最近提交：${shopState.lastPurchase.cd} x${shopState.lastPurchase.sum}，ate=${shopState.lastPurchase.ate}，${shopState.lastPurchase.time}`);
      }
      appendWindowButton(actions, '协议详情', () => showRawPanel(shopState.title || '商店', shopState.data || {}));
    }
    async function openNpcDialog(entity) {
      if (!entity?.npcId) return;
      send(PROTOCOL.NPC_DIALOG, String(entity.npcId));
      try {
        const res = await fetch(`${mapHttpBase()}/metadata/npc/${entity.npcId}`);
        if (res.ok) showNpcWindow({ ...entity, ...(await res.json()) });
        else showNpcWindow(entity);
      } catch {
        showNpcWindow(entity);
      }
    }
    function startMonsterBattle(entity) {
      const team = String(firstValue(currentRole, ['team', 'Team', 'TEAM', 'rolename', 'name'], ''));
      const robotId = String(entity?.robotId || '');
      const instanceId = Number(entity?.instanceId);
      if (robotId && /^\d+$/.test(robotId)) {
        const payload = { yidui: team, erdui: '', type: 1, Creepids: [robotId], alias: entity.name || '' };
        log(`发起战斗(Creepids)：${entity.name || '怪物'} robotId=${robotId}`);
        send(PROTOCOL.FIGHT_FORESEE, JSON.stringify(payload));
      } else if (Number.isFinite(instanceId) && instanceId > 0) {
        const payload = { yidui: team, erdui: '', type: 1, I: instanceId };
        log(`发起战斗(I)：${entity.name || '怪物'} #${instanceId}`);
        send(PROTOCOL.FIGHT_FORESEE, JSON.stringify(payload));
      } else {
        log(`怪物 ${entity?.name || ''} 缺少有效 ID，无法发起战斗`, 'err');
      }
    }
    function findEntityAtScreen(x, y) {
      let best = null;
      let bestDistance = Infinity;
      const mapRect = $('map').getBoundingClientRect();
      mapEntities.forEach((entity, key) => {
        if (!entity.npcId && entity.type !== 'monster') return;
        const node = entityDomNodes.get(key);
        if (node) {
          const rect = node.getBoundingClientRect();
          const left = rect.left - mapRect.left - 10;
          const right = rect.right - mapRect.left + 10;
          const top = rect.top - mapRect.top - 12;
          const bottom = rect.bottom - mapRect.top + 8;
          if (x >= left && x <= right && y >= top && y <= bottom) {
            const distance = Math.hypot((rect.left + rect.width / 2 - mapRect.left) - x, (rect.top + rect.height * .75 - mapRect.top) - y);
            if (distance < bestDistance) {
              best = entity;
              bestDistance = distance;
            }
            return;
          }
        }
        const pos = mapToScreen(entity.x, entity.y);
        const distance = Math.hypot(pos.x - x, pos.y - y);
        if (distance < 72 && distance < bestDistance) {
          best = entity;
          bestDistance = distance;
        }
      });
      return best;
    }
    async function loadMapNpcs(mapId) {
      if (!mapId) return;
      try {
        const res = await fetch(`${mapHttpBase()}/maps/${mapId}/npcs`);
        if (!res.ok) return;
        const data = await res.json();
        asArray(data.npcs).forEach(npc => {
          const key = `npc-${npc.id}`;
          if (mapEntities.has(key)) return;
          mapEntities.set(key, { type: 'npc', npcId: npc.id, name: npc.name || 'NPC', title: npc.title || '', npcType: npc.type || '', talks: asArray(npc.talks), x: Number(npc.x), y: Number(npc.y), skin: npc.skin || DEFAULT_NPC_SKIN, action: 'stand', direction: Number(npc.direction || 0) });
        });
        renderEntities();
        updateEntitySummary();
        hydrateEntitySkins();
      } catch {}
    }
    function resolveRoleSkin(role) {
      const skin = roleAppearance?.baseSkin?.(role, DEFAULT_ROLE_SKIN) || DEFAULT_ROLE_SKIN;
      if (/^(200|210|220|230)\d{3}$/.test(skin)) STATIC_TCP_SKINS.add(skin);
      return skin;
    }
    function resolveEntitySkin(entity, fallback) {
      const value = String(firstValue(entity, ['skin', 'robotskin', 'robotSkin', 'model', 'MODEL'], fallback));
      const match = value.match(/S(\d+)/i) || value.match(/^(\d+)/);
      return match ? match[1] : fallback;
    }
    function resolveMonsterSkin(monster) {
      return resolveEntitySkin(monster, DEFAULT_MONSTER_SKIN);
    }
    function findPetForBattleUnit(unit) {
      const name = String(firstValue(unit, ['manname', 'name'], '') || '').trim();
      const id = String(firstValue(unit, ['petid', 'petId', 'sid', 'summoningid'], '') || '').trim();
      return panelState.pets.find(pet => {
        const petName = String(firstValue(pet, ['summoningname', 'petName', 'name'], '') || '').trim();
        const petId = String(firstValue(pet, ['sid', 'summoningid', 'id'], '') || '').trim();
        return (id && petId && id === petId) || (name && petName && name === petName);
      }) || null;
    }
    function battleUnitKind(unit) {
      const pet = findPetForBattleUnit(unit);
      if (pet) return '召唤兽';
      const typeText = String(firstValue(unit, ['type', 'manType', 'roletype', 'kind'], '') || '').toLowerCase();
      if (typeText.includes('pet') || typeText.includes('summon') || typeText.includes('bb')) return '召唤兽';
      if (typeText.includes('pal') || typeText.includes('伙伴')) return '伙伴';
      if (typeText.includes('monster') || typeText.includes('robot') || firstValue(unit, ['robotid', 'robotId'], '')) return '怪物';
      const type = Number(firstValue(unit, ['type', 'manType', 'roletype'], 0));
      if (type === 2) return '怪物';
      const roleName = String(firstValue(currentRole, ['rolename', 'name'], '') || '');
      if (roleName && firstValue(unit, ['manname', 'name'], '') === roleName) return '角色';
      return Number(firstValue(unit, ['Camp', 'camp'], 0)) === 1 ? '角色/伙伴' : '怪物';
    }
    function battleRoleAppearanceSource(unit = {}) {
      const roleId = String(firstValue(currentRole, ['role_id', 'roleId', 'id'], ''));
      const unitRoleId = String(firstValue(unit, ['role_id', 'roleId', 'id'], ''));
      const roleName = String(firstValue(currentRole, ['rolename', 'name'], ''));
      const unitName = String(firstValue(unit, ['manname', 'name'], ''));
      const sameRole = (roleId && unitRoleId && roleId === unitRoleId) || (roleName && unitName && roleName === unitName);
      return sameRole ? { ...(unit || {}), ...(currentRole || {}) } : unit;
    }
    function resolveBattleSkin(unit) {
      const pet = findPetForBattleUnit(unit);
      if (pet) return resolveEntitySkin(pet, DEFAULT_MONSTER_SKIN);
      const kind = battleUnitKind(unit);
      if (kind.includes('角色') || kind.includes('伙伴')) return resolveRoleSkin(battleRoleAppearanceSource(unit));
      const skin = resolveEntitySkin(unit, '');
      if (skin) return skin;
      if (kind === '怪物' || kind === '召唤兽' || kind === '伙伴') return DEFAULT_MONSTER_SKIN;
      return resolveRoleSkin(battleRoleAppearanceSource(unit));
    }
    function hydrateEntitySkins() {
      mapEntities.forEach((entity, key) => {
        if (entity.type === 'npc') hydrateNpcSkin(key, entity);
        if (entity.type === 'monster') hydrateRobotSkin(key, entity);
      });
    }
    async function hydrateNpcSkin(key, entity) {
      const id = entity.npcId;
      if (!id || entity.skinResolved) return;
      entity.skinResolved = true;
      try {
        const res = await fetch(`${mapHttpBase()}/metadata/npc/${id}`);
        if (!res.ok) return;
        const data = await res.json();
        const current = mapEntities.get(key);
        if (!current) return;
        current.skin = data.skin || current.skin;
        current.direction = Number(data.direction || current.direction || 0);
        current.npcType = data.type || current.npcType || '';
        current.title = data.title || current.title || '';
        current.talks = asArray(data.talks).length ? asArray(data.talks) : current.talks;
        if (data.name) current.name = data.name;
        renderEntities();
        updateEntitySummary();
      } catch {}
    }
    async function hydrateRobotSkin(key, entity) {
      const id = entity.robotId;
      if (!id || entity.skinResolved) return;
      entity.skinResolved = true;
      try {
        const res = await fetch(`${mapHttpBase()}/metadata/robot/${id}`);
        if (!res.ok) return;
        const data = await res.json();
        const current = mapEntities.get(key);
        if (!current) return;
        current.skin = data.skin || current.skin;
        if (data.name) current.name = data.name;
        renderEntities();
        updateEntitySummary();
      } catch {}
    }
    function tcpAssetBase(skin) {
      return skin === DEFAULT_ROLE_SKIN ? `/assets/tcp/role/${skin}` : `/assets/tcp/skin/${skin}`;
    }
    function tcpAssetKey(skin, action) {
      return `${skin || DEFAULT_ROLE_SKIN}:${action || 'stand'}`;
    }
    function resolveTcpAssetRequest(skin = DEFAULT_ROLE_SKIN, action = 'stand') {
      const requestedSkin = String(skin || DEFAULT_ROLE_SKIN);
      const requestedAction = String(action || 'stand');
      if (/^(200|210|220|230)\d{2}$/.test(requestedSkin)) {
        const mappedSkin = `${requestedSkin}0`;
        STATIC_TCP_SKINS.add(mappedSkin);
        return resolveTcpAssetRequest(mappedSkin, requestedAction);
      }
      if (STATIC_TCP_SKINS.has(requestedSkin) && requestedAction !== 'stand') return { skin: requestedSkin, action: 'stand' };
      if (invalidTcpAssets.has(tcpAssetKey(requestedSkin, requestedAction))) {
        if (requestedAction !== 'stand' && !invalidTcpAssets.has(tcpAssetKey(requestedSkin, 'stand'))) {
          return { skin: requestedSkin, action: 'stand' };
        }
        if (requestedSkin !== DEFAULT_ROLE_SKIN) return resolveTcpAssetRequest(DEFAULT_ROLE_SKIN, requestedAction);
      }
      return { skin: requestedSkin, action: requestedAction };
    }
    function tcpMeta(action, skin = DEFAULT_ROLE_SKIN) {
      const resolved = resolveTcpAssetRequest(skin, action);
      return tcpSpriteState.meta.get(tcpAssetKey(resolved.skin, resolved.action)) || { animationCount: resolved.action === 'run' ? 4 : 8, frameCount: resolved.action === 'run' ? 8 : 10 };
    }
    function battleActionTcpAction(action) {
      const value = String(action || '');
      if (value === '普通攻击' || value === '攻击') return 'attack';
      if (value === '技能' || value === '复活') return 'magic';
      if (value === '防御') return 'defend';
      if (value === '保护') return 'guard';
      if (value === '受击' || value === '伤害' || value === '代价') return 'hit';
      if (value.startsWith('召唤') || value === '召回') return 'magic';
      return 'stand';
    }
    function setTemporaryEntityAction(entity, action, duration = 720) {
      if (!entity) return;
      const previousAction = entity.action || 'stand';
      entity.action = action;
      entity.frame = 0;
      ensureTcpSpriteMeta(entity.skin || DEFAULT_ROLE_SKIN, action);
      if (battleState.active) renderBattlePanel();
      else renderEntities();
      setTimeout(() => {
        if (entity.action === action) {
          entity.action = previousAction === action ? 'stand' : previousAction;
          entity.frame = 0;
          if (battleState.active) renderBattlePanel();
          else renderEntities();
        }
      }, duration);
    }
    function tcpFrameCount(action, skin = DEFAULT_ROLE_SKIN) {
      return tcpMeta(action, skin).frameCount || 1;
    }
    function tcpDirection(action, direction, skin = DEFAULT_ROLE_SKIN) {
      const count = tcpMeta(action, skin).animationCount || 1;
      if (count >= 8) return ((direction % 8) + 8) % 8;
      if (count === 4) return [0, 0, 0, 0, 2, 2, 2, 2][((direction % 8) + 8) % 8];
      if (count === 2) return direction >= 2 && direction <= 5 ? 1 : 0;
      return 0;
    }
    function tcpFrameUrl(action, direction, frame, skin = DEFAULT_ROLE_SKIN) {
      const resolved = resolveTcpAssetRequest(skin, action);
      ensureTcpSpriteMeta(resolved.skin, resolved.action);
      return `${tcpAssetBase(resolved.skin)}/${resolved.action}.tcp/${tcpDirection(resolved.action, direction, resolved.skin)}/${frame % tcpFrameCount(resolved.action, resolved.skin)}.png`;
    }
    async function ensureTcpSpriteMeta(skin = DEFAULT_ROLE_SKIN, action = 'stand') {
      const requestedSkin = String(skin || DEFAULT_ROLE_SKIN);
      const requestedAction = String(action || 'stand');
      const resolved = resolveTcpAssetRequest(requestedSkin, requestedAction);
      if (resolved.skin !== requestedSkin || resolved.action !== requestedAction) {
        return ensureTcpSpriteMeta(resolved.skin, resolved.action);
      }
      const key = tcpAssetKey(requestedSkin, requestedAction);
      if (tcpSpriteState.meta.has(key)) return tcpSpriteState.meta.get(key);
      tcpSpriteState.meta.set(key, tcpMeta(requestedAction, requestedSkin));
      try {
        const res = await fetch(`${tcpAssetBase(requestedSkin)}/${requestedAction}.tcp/meta`);
        if (!res.ok && requestedSkin === DEFAULT_ROLE_SKIN && requestedAction === 'stand') log(`TCP 资源不可用：${res.status}，请确认 Proxy 已重启到最新版本`, 'err');
        if (res.ok) {
          const meta = await res.json();
          tcpSpriteState.meta.set(key, meta);
          updateAvatarSprite();
          renderEntities();
          if (battleState.active) renderBattlePanel();
          return meta;
        }
        invalidTcpAssets.add(key);
        if (requestedAction !== 'stand') {
          return ensureTcpSpriteMeta(requestedSkin, 'stand');
        }
        if (requestedSkin !== DEFAULT_ROLE_SKIN) {
          return ensureTcpSpriteMeta(DEFAULT_ROLE_SKIN, requestedAction);
        }
      } catch {}
      return tcpSpriteState.meta.get(key);
    }
    async function loadTcpSpriteMeta() {
      await Promise.all(['stand', 'run'].map(action => ensureTcpSpriteMeta(DEFAULT_ROLE_SKIN, action)));
      updateAvatarSprite();
    }
    function updateAvatarSprite(action = tcpSpriteState.action, direction = tcpSpriteState.direction, frame = tcpSpriteState.frame) {
      const img = $('avatarSprite');
      if (!img) return;
      const url = tcpFrameUrl(action, direction, frame, resolveRoleSkin(currentRole || {}));
      img.onerror = () => {
        if (tcpSpriteState.action !== 'stand') img.src = tcpFrameUrl('stand', tcpSpriteState.direction, 0, resolveRoleSkin(currentRole || {}));
      };
      if (img.getAttribute('src') !== url) img.src = url;
    }
    function setAvatarAction(action, direction = tcpSpriteState.direction) {
      if (tcpSpriteState.action !== action || tcpSpriteState.direction !== direction) {
        tcpSpriteState.action = action;
        tcpSpriteState.direction = direction;
        tcpSpriteState.frame = 0;
        updateAvatarSprite();
      }
    }
    function tickTcpSprites(now = performance.now()) {
      if (!tcpSpriteState.lastTick) tcpSpriteState.lastTick = now;
      if (now - tcpSpriteState.lastTick >= tcpSpriteState.interval) {
        tcpSpriteState.lastTick = now;
        tcpSpriteState.frame = (tcpSpriteState.frame + 1) % tcpFrameCount(tcpSpriteState.action, resolveRoleSkin(currentRole || {}));
        mapEntities.forEach(entity => {
          if (!entity.skin) return;
          entity.frame = ((entity.frame || 0) + 1) % tcpFrameCount(entity.action || 'stand', entity.skin);
        });
        battleState.units.forEach(unit => {
          const action = firstValue(unit, ['viewAction', 'action'], 'stand');
          unit.viewFrame = ((unit.viewFrame || 0) + 1) % tcpFrameCount(action, resolveBattleSkin(unit));
        });
        updateAvatarSprite();
        renderEntities();
      }
      requestAnimationFrame(tickTcpSprites);
    }
    function directionFromPoints(from, to) {
      const dx = Number(to.x) - Number(from.x);
      const dy = Number(to.y) - Number(from.y);
      if (!dx && !dy) return tcpSpriteState.direction;
      const angle = Math.atan2(dy, dx);
      const octant = Math.round(angle / (Math.PI / 4));
      return ((octant + 8) % 8);
    }
    function renderEntities() {
      const layer = $('entityLayer');
      const activeKeys = new Set();
      mapEntities.forEach((entity, key) => {
        activeKeys.add(key);
        const pos = mapToScreen(entity.x, entity.y);
        let div = entityDomNodes.get(key);
        if (!div) {
          div = document.createElement('div');
          div.dataset.entityKey = key;
          entityDomNodes.set(key, div);
          layer.appendChild(div);
        }
        div.className = `entity ${entity.type}`;
        div.style.left = `${pos.x}px`;
        div.style.top = `${pos.y}px`;
        applyForegroundOcclusion(div, entity.x, entity.y);
        let img = div.querySelector('img.sprite-frame');
        if (entity.skin) {
          if (!img) {
            img = document.createElement('img');
            img.className = 'sprite-frame';
            div.appendChild(img);
          }
          const url = tcpFrameUrl(entity.action || 'stand', entity.direction || 0, entity.frame || 0, entity.skin);
          img.alt = entity.name;
          img.onerror = () => {
            if ((entity.action || 'stand') !== 'stand') img.src = tcpFrameUrl('stand', entity.direction || 0, 0, entity.skin);
            else img.remove();
          };
          if (img.dataset.src !== url) {
            img.dataset.src = url;
            img.src = url;
          }
        } else if (img) {
          img.remove();
        }
        let label = div.querySelector('.entity-label');
        if (!label) {
          label = document.createElement('span');
          label.className = 'entity-label';
          div.appendChild(label);
        }
        label.textContent = entity.name;
      });
      entityDomNodes.forEach((node, key) => {
        if (activeKeys.has(key)) return;
        node.remove();
        entityDomNodes.delete(key);
      });
    }
    function animateAvatarAlongPath(path) {
      if (avatarAnimation) cancelAnimationFrame(avatarAnimation);
      const firstTarget = asArray(path)[0];
      if (firstTarget) setAvatarAction('run', directionFromPoints(currentPosition, firstTarget));
      avatarAnimation = animatePath(currentPosition, path, point => {
        setAvatarAction('run', directionFromPoints(currentPosition, point));
        currentPosition = point;
        if (currentRole) { currentRole.x = point.x; currentRole.y = point.y; }
        positionAvatar(point.x, point.y);
        setText('gamePos', `${Math.round(point.x)}, ${Math.round(point.y)}`);
      }, destination => {
        currentPosition = destination;
        if (currentRole) { currentRole.x = destination.x; currentRole.y = destination.y; }
        positionAvatar(destination.x, destination.y);
        setText('gamePos', `${destination.x}, ${destination.y}`);
        setAvatarAction('stand');
        triggerDoorIfNeeded(destination);
        avatarAnimation = null;
      });
    }
    function animateEntityAlongPath(key, path) {
      const entity = mapEntities.get(key);
      if (!entity) return;
      const running = entityAnimations.get(key);
      if (running) cancelAnimationFrame(running);
      const firstTarget = asArray(path)[0];
      if (firstTarget) {
        entity.action = 'run';
        entity.direction = directionFromPoints(entity, firstTarget);
        entity.frame = 0;
      }
      const animation = animatePath({ x: entity.x, y: entity.y }, path, point => {
        const current = mapEntities.get(key);
        if (!current) return;
        current.action = 'run';
        current.direction = directionFromPoints(current, point);
        current.x = point.x;
        current.y = point.y;
        renderEntities();
      }, destination => {
        const current = mapEntities.get(key);
        if (current) {
          current.x = destination.x;
          current.y = destination.y;
          current.action = 'stand';
        }
        entityAnimations.delete(key);
        renderEntities();
        updateEntitySummary();
      });
      entityAnimations.set(key, animation);
    }
    function animatePath(startPoint, path, onFrame, onDone) {
      const points = [startPoint, ...path].map(point => ({ x: Number(point.x), y: Number(point.y) })).filter(point => Number.isFinite(point.x) && Number.isFinite(point.y));
      if (points.length < 2) {
        const destination = points[0] || startPoint;
        onDone({ x: Math.round(destination.x), y: Math.round(destination.y) });
        return null;
      }
      let segment = 0;
      let segmentStartTime = performance.now();
      const speed = 260;
      const step = now => {
        const from = points[segment];
        const to = points[segment + 1];
        const distance = Math.max(1, Math.hypot(to.x - from.x, to.y - from.y));
        const duration = Math.max(80, distance / speed * 1000);
        const progress = Math.min(1, (now - segmentStartTime) / duration);
        onFrame({ x: Math.round(from.x + (to.x - from.x) * progress), y: Math.round(from.y + (to.y - from.y) * progress) });
        if (progress >= 1) {
          segment += 1;
          segmentStartTime = now;
          if (segment >= points.length - 1) {
            onDone({ x: Math.round(to.x), y: Math.round(to.y) });
            return null;
          }
        }
        return requestAnimationFrame(step);
      };
      return requestAnimationFrame(step);
    }
    function updateEntitySummary() {
      const items = [...mapEntities.values()].map(entity => `${entity.type}：${entity.name} (${entity.x},${entity.y})`);
      clearAndFill('entitySummary', items, '当前场景暂无其他实体');
    }
    function onMove(params) {
      const data = safeJson(params, null);
      if (!data) return;
      const paths = asArray(data.Paths || data.paths);
      const target = paths[paths.length - 1];
      if (!target) return;
      const x = Number(firstValue(target, ['x', 'X'], 0));
      const y = Number(firstValue(target, ['y', 'Y'], 0));
      const roleName = String(firstValue(data, ['role', 'rolename', 'name'], ''));
      const myName = String(firstValue(currentRole, ['rolename', 'name'], ''));
      if (!roleName || roleName === myName) {
        animateAvatarAlongPath(paths);
        return;
      }
      const key = [...mapEntities.entries()].find(([, entity]) => entity.name === roleName)?.[0] || `player-${roleName}`;
      if (!mapEntities.has(key)) mapEntities.set(key, { type: 'player', name: roleName, x, y });
      updateMapBounds(currentRole, [...mapEntities.values(), ...paths]);
      animateEntityAlongPath(key, paths);
      updateEntitySummary();
    }
    function onBattleConnection(params) {
      const data = safeJson(params, {});
      const units = asArray(data.datas);
      battleState = {
        active: true,
        number: Number(firstValue(data, ['FightingNumber', 'fightingNumber'], 0)),
        round: Number(firstValue(data, ['Round', 'round'], 1)),
        units,
        self: findBattleSelf(units),
      };
      $('battleLog').innerHTML = '';
      show('battlePanel');
      appendBattleLog(`进入战斗，回合 ${battleState.round}`);
      renderBattlePanel();
    }
    function onFightRoundDeal(params) {
      const data = safeJson(params, {});
      const round = Number(firstValue(data, ['CurrentRound', 'currentRound'], battleState.round));
      battleState.round = round;
      asArray(data.Round || data.round).forEach((event, index) => {
        const origin = event.Originator || event.originator || null;
        const action = firstValue(origin, ['StartState', 'startState'], '');
        const skill = firstValue(origin, ['endState', 'EndState'], '');
        const targets = asArray(event.Accepterlist || event.accepterlist);
        if (origin && (action || skill)) {
          appendBattleLog(`${battleUnitName(origin)} 使用 ${action || '行动'}${skill ? `：${skill}` : ''}`);
          queueBattleActionEffect(origin, action, skill, index * 520, targets[0] || null);
        }
        targets.forEach(target => applyBattleTarget(target, index * 520 + 260));
      });
      renderBattlePanel();
      if (battleState.number) sendUnencrypted(PROTOCOL.FIGHT_ROUND_END || 'fig4', JSON.stringify({ CurrentRound: battleState.round, Fightingsum: battleState.number }));
    }
    function onFightEnd(params) {
      const data = safeJson(params, {});
      playSfx('end');
      appendBattleLog(firstValue(data, ['msg'], '战斗结束'));
      battleState.active = false;
      $('battleTarget').innerHTML = '';
      setTimeout(() => {
        hide('battlePanel');
        battleState = { active: false, number: 0, round: 0, units: [], self: null };
        renderBattlePanel();
      }, 1200);
    }
    function renderBattlePanel() {
      setText('battleTitle', `战斗 #${battleState.number || '-'} / 回合 ${battleState.round || '-'}`);
      const selfCamp = battleSelfCamp();
      const allies = battleState.units.filter(unit => Number(firstValue(unit, ['Camp', 'camp'], 0)) === selfCamp);
      const enemies = battleState.units.filter(unit => Number(firstValue(unit, ['Camp', 'camp'], 0)) !== selfCamp);
      setTextOptional('battleCampALabel', `我方 ${allies.length}`);
      setTextOptional('battleCampBLabel', `敌方 ${enemies.length}`);
      renderBattleCamp('battleCampA', allies, 'ally');
      renderBattleCamp('battleCampB', enemies, 'enemy');
      renderBattleTargets();
      renderBattlePets();
      renderBattleSkillOptions();
      const target = selectedBattleTarget();
      setTextOptional('battleTargetHint', target ? `当前目标：${battleUnitName(target)}，点击敌方单位可切换` : '点击敌方单位选择目标');
      setTextOptional('battlePhase', battleState.active ? (battleState.self ? '等待指令' : '等待战斗数据') : '未进入战斗');
      renderBattleCommandHint();
      updateBattleActions();
      updateBattleSummary();
    }
    function battleSelfCamp() {
      return Number(firstValue(battleState.self || {}, ['Camp', 'camp'], 1));
    }
    function battleSlotStyle(index, side) {
      const allySlots = [
        { left: 4, top: 98 },
        { left: 36, top: 66 },
        { left: 8, top: 12 },
        { left: 52, top: 6 },
        { left: 62, top: 118 },
      ];
      const enemySlots = [
        { left: 58, top: 16 },
        { left: 26, top: 48 },
        { left: 54, top: 104 },
        { left: 8, top: 112 },
        { left: 4, top: 0 },
      ];
      const slot = (side === 'enemy' ? enemySlots : allySlots)[index % 5];
      return `left:${slot.left}%;top:${slot.top}px;`;
    }
    function renderBattleCamp(id, units, side = 'ally') {
      const el = $(id);
      el.innerHTML = '';
      if (!units.length) {
        const empty = document.createElement('div');
        empty.className = 'battle-camp-empty';
        empty.textContent = '暂无单位';
        el.appendChild(empty);
        return;
      }
      units.slice().sort((a, b) => Number(firstValue(a, ['man'], 0)) - Number(firstValue(b, ['man'], 0))).forEach((unit, index) => {
        const hpTotal = Number(firstValue(unit, ['hp_Total', 'hpTotal'], 1)) || 1;
        const hpCurrent = Math.max(0, Number(firstValue(unit, ['hp_Current', 'hpCurrent'], 0)) || 0);
        const mpTotal = Number(firstValue(unit, ['mp_Total', 'mpTotal'], 1)) || 1;
        const mpCurrent = Math.max(0, Number(firstValue(unit, ['mp_Current', 'mpCurrent'], 0)) || 0);
        const key = battleUnitKey(unit);
        const div = document.createElement('div');
        div.className = `battle-unit${isBattleEnemy(unit) ? ' selectable' : ''}${$('battleTarget').value === key ? ' selected' : ''}${battleState.self && battleUnitKey(battleState.self) === key ? ' self' : ''}`;
        div.dataset.key = key;
        div.style.cssText = battleSlotStyle(index, side);
        if (isBattleEnemy(unit)) div.onclick = () => selectBattleTarget(key);
        const img = document.createElement('img');
        const action = firstValue(unit, ['viewAction', 'action'], 'stand');
        const skin = resolveBattleSkin(unit);
        img.className = 'battle-unit-sprite';
        img.src = tcpFrameUrl(action, Number(firstValue(unit, ['dir', 'direction'], 0)), Number(firstValue(unit, ['viewFrame', 'frame'], 0)), skin);
        img.onerror = () => {
          if (action !== 'stand') img.src = tcpFrameUrl('stand', Number(firstValue(unit, ['dir', 'direction'], 0)), 0, skin);
          else img.remove();
        };
        div.appendChild(img);
        const content = document.createElement('div');
        const unitName = escapeHtml(firstValue(unit, ['manname', 'name'], '单位'));
        const unitKind = escapeHtml(battleUnitKind(unit));
        content.innerHTML = `<div class="battle-unit-name" title="${unitName}">${unitName}<span class="battle-unit-tag">${unitKind}</span></div><div class="battle-unit-state"><span>HP</span><strong>${hpCurrent}/${hpTotal}</strong></div><div class="bar"><span style="width:${Math.min(100, hpCurrent / hpTotal * 100)}%"></span></div><div class="battle-unit-state"><span>MP</span><strong>${mpCurrent}/${mpTotal}</strong></div><div class="bar mp"><span style="width:${Math.min(100, mpCurrent / mpTotal * 100)}%"></span></div>`;
        div.appendChild(content);
        el.appendChild(div);
      });
    }
    function renderBattleTargets() {
      const select = $('battleTarget');
      const selected = select.value;
      select.innerHTML = '';
      battleState.units.filter(isBattleEnemy).forEach(unit => {
        const option = document.createElement('option');
        option.value = battleUnitKey(unit);
        option.textContent = firstValue(unit, ['manname', 'name'], `位置${firstValue(unit, ['man'], '-')}`);
        select.appendChild(option);
      });
      if ([...select.children].some(option => option.value === selected)) select.value = selected;
      else if (select.children[0]) select.value = select.children[0].value;
    }
    function selectBattleTarget(key) {
      $('battleTarget').value = key;
      renderBattlePanel();
    }
    function renderBattlePets() {
      const select = $('battlePetSelect');
      const selected = select.value;
      select.innerHTML = '';
      panelState.pets.forEach((pet, index) => {
        const name = String(firstValue(pet, ['summoningname', 'petName', 'name'], '') || '').trim();
        const option = document.createElement('option');
        option.value = name;
        option.textContent = name || firstValue(pet, ['sid', 'summoningid', 'id'], `召唤兽${index + 1}`);
        select.appendChild(option);
      });
      if ([...select.children].some(option => option.value === selected)) select.value = selected;
      else if (select.children[0]) select.value = select.children[0].value;
    }
    function selectedBattlePetName() {
      return String($('battlePetSelect').value || '').trim();
    }
    function skillNameFromEntry(skill) {
      if (typeof skill === 'string') return skill.trim();
      return String(firstValue(skill, ['skillname', 'skillName', 'name', 'SkillName', 'value'], '') || '').trim();
    }
    function battleSkillEntries() {
      const names = [];
      const seen = new Set();
      const add = skill => {
        const name = skillNameFromEntry(skill);
        if (!name || seen.has(name)) return;
        seen.add(name);
        names.push({ name, raw: skill });
      };
      panelState.skills.forEach(add);
      const selfSkills = firstValue(battleState.self || {}, ['skills', 'skillList', 'skill', 'jns', 'skillname'], null);
      if (Array.isArray(selfSkills)) selfSkills.forEach(add);
      else if (typeof selfSkills === 'string') selfSkills.split(/[|,，、]/).filter(Boolean).forEach(add);
      return names;
    }
    function battleCommandHintText() {
      if (!battleState.active) return '未进入战斗。';
      if (!battleState.self) return '等待服务器下发己方战斗单位。';
      const notes = [];
      if (!selectedBattleTarget()) notes.push('缺少可选目标');
      if (!battleSkillEntries().length) notes.push('未取到可用技能');
      if (!inventoryItems({ battleOnly: true }).length) notes.push('背包暂无可战斗药品');
      if (!panelState.pets.length) notes.push('暂无可召唤召唤兽');
      return notes.length ? notes.join(' / ') : '可选择目标后提交攻击、法术、药品、召唤或逃跑指令。';
    }
    function renderBattleCommandHint() {
      setTextOptional('battleCommandHint', battleCommandHintText());
    }
    function renderBattleSkillOptions() {
      const datalist = $('battleSkillOptions');
      if (!datalist) return;
      const entries = battleSkillEntries();
      datalist.innerHTML = '';
      entries.forEach(entry => {
        const option = document.createElement('option');
        option.value = entry.name;
        datalist.appendChild(option);
      });
      const input = $('battleSkillName');
      if (input && !input.value.trim() && entries[0]) input.value = entries[0].name;
      updateBattleActions();
    }
    function updateBattleActions() {
      const canAct = !!(battleState.active && battleState.number && battleState.self);
      const hasPet = !!selectedBattlePetName();
      $('battleTarget').disabled = !canAct;
      $('battleAttackBtn').disabled = !canAct || !selectedBattleTarget();
      $('battleDefendBtn').disabled = !canAct;
      $('battleSpellBtn').disabled = !canAct || !$('battleSkillName').value.trim();
      $('battleItemBtn').disabled = !canAct;
      $('battleEscapeBtn').disabled = !canAct;
      $('battleSkillName').disabled = !canAct;
      $('battlePetSelect').disabled = !canAct || !panelState.pets.length;
      $('battleSummonBtn').disabled = !canAct || !hasPet;
      $('battleRecallBtn').disabled = !canAct;
    }
    function updateBattleSummary() {
      setText('battleSummary', battleState.active ? `#${battleState.number || '-'} 回合 ${battleState.round || '-'} / ${battleState.units.length} 单位` : '未进入');
    }
    function findBattleSelf(units) {
      const roleId = String(firstValue(currentRole, ['role_id', 'roleId', 'id'], ''));
      const roleName = String(firstValue(currentRole, ['rolename', 'name'], ''));
      return units.find(unit => roleId && String(firstValue(unit, ['role_id', 'roleId', 'id'], '')) === roleId)
        || units.find(unit => roleName && firstValue(unit, ['manname', 'name'], '') === roleName)
        || units.find(unit => Number(firstValue(unit, ['Camp', 'camp'], 0)) === 1)
        || null;
    }
    function isBattleEnemy(unit) {
      if (!battleState.self) return Number(firstValue(unit, ['Camp', 'camp'], 0)) > 1;
      return Number(firstValue(unit, ['Camp', 'camp'], 0)) !== Number(firstValue(battleState.self, ['Camp', 'camp'], 0));
    }
    function battleUnitKey(unit) {
      return `${Number(firstValue(unit, ['Camp', 'camp'], 0))}:${Number(firstValue(unit, ['man'], 0))}`;
    }
    function battleUnitRef(unit) {
      return { Camp: Number(firstValue(unit, ['Camp', 'camp'], 0)), man: Number(firstValue(unit, ['man'], 0)) };
    }
    function selectedBattleTarget() {
      const value = $('battleTarget').value;
      return battleState.units.find(unit => battleUnitKey(unit) === value) || battleState.units.find(isBattleEnemy) || null;
    }
    function sendBattleAction(startState, endState = '', target = selectedBattleTarget()) {
      if (!battleState.active || !battleState.number || !battleState.self) {
        appendBattleLog('当前不在可操作战斗中');
        return;
      }
      const event = {
        Fightingsum: battleState.number,
        CurrentRound: battleState.round || 1,
        Originator: { ...battleUnitRef(battleState.self), StartState: startState, endState },
        Accepterlist: target ? [battleUnitRef(target)] : [],
      };
      sendUnencrypted(PROTOCOL.FIGHT_ACTION, JSON.stringify(event));
      appendBattleLog(`${battleUnitName(event.Originator)} 提交${startState}${target ? ` -> ${battleUnitName(target)}` : ''}`);
    }
    function useBattleItem(item) {
      if (!battleState.active || !battleState.number || !battleState.self) {
        appendBattleLog('当前不在可操作战斗中');
        return;
      }
      if (!isBattleUsableItem(item)) {
        appendBattleLog('该物品不是战斗可用药品');
        return;
      }
      const target = selectedBattleTarget();
      if (!target) {
        appendBattleLog('请先选择目标');
        return;
      }
      const effectValue = String(inventoryItemValue(item) || '').trim();
      sendBattleAction('药', effectValue, target);
      const remaining = consumeLocalItem(item, 1);
      sendPackChangeForItem(item, 1);
      const name = inventoryItemName(item);
      if (remaining <= 0) {
        panelState.items = panelState.items.filter(current => String(itemRgid(current)) !== String(itemRgid(item)));
      }
      renderInventoryWindow();
      renderItemSummary();
      appendBattleLog(`使用药品：${name} -> ${battleUnitName(target)}`);
    }
    function queueBattleActionEffect(origin, action, skill, delay = 0, primaryTarget = null) {
      const key = battleUnitKey(origin);
      setTimeout(() => {
        const unitEl = battleUnitElement(key);
        const battleUnit = battleState.units.find(item => battleUnitKey(item) === key);
        if (!unitEl || !battleUnit) return;
        const tcpAction = battleActionTcpAction(action);
        if (tcpAction !== 'stand') setTemporaryBattleUnitAction(battleUnit, tcpAction);
        if (action === '普通攻击' || action === '攻击') {
          playSfx('attack');
          const camp = Number(firstValue(origin, ['Camp', 'camp'], 0));
          const selfCamp = Number(firstValue(battleState.self || {}, ['Camp', 'camp'], 1));
          const cls = camp === selfCamp ? 'attack-left' : 'attack-right';
          unitEl.classList.add(cls);
          setTimeout(() => unitEl.classList.remove(cls), 460);
          if (primaryTarget) queueBattleProjectile(key, battleUnitKey(primaryTarget), 'physical', 120);
        } else if (action === '技能' || String(action).startsWith('召唤') || action === '召回' || action === '复活') {
          playSfx('magic');
          showBattleEffect(key, skill || action, 'cast');
          if (primaryTarget) queueBattleProjectile(key, battleUnitKey(primaryTarget), skill || action, 140);
        } else if (action === '药') {
          playSfx('magic');
          showBattleEffect(key, skill || action, 'cast');
          if (primaryTarget) queueBattleProjectile(key, battleUnitKey(primaryTarget), skill || action || '治疗', 120);
        } else if (action === '防御' || action === '保护') {
          playSfx('click');
        }
      }, delay);
    }
    function applyBattleTarget(target, delay = 0) {
      const unit = battleState.units.find(item => Number(firstValue(item, ['Camp', 'camp'], 0)) === Number(firstValue(target, ['Camp', 'camp'], -999)) && Number(firstValue(item, ['man'], 0)) === Number(firstValue(target, ['man'], -999)));
      if (!unit) return;
      const hpChange = Number(firstValue(target, ['hp_c', 'hpC'], 0)) || 0;
      const mpChange = Number(firstValue(target, ['mp_c', 'mpC'], 0)) || 0;
      unit.hp_Current = Math.max(0, Number(firstValue(unit, ['hp_Current', 'hpCurrent'], 0)) + hpChange);
      unit.mp_Current = Math.max(0, Number(firstValue(unit, ['mp_Current', 'mpCurrent'], 0)) + mpChange);
      if (hpChange < 0) {
        setTimeout(() => playSfx('hit'), delay);
        queueBattleHit(battleUnitKey(unit), delay);
        setTimeout(() => setTemporaryBattleUnitAction(unit, 'hit', 520), delay);
      } else if (hpChange > 0) {
        queueBattleEffect(battleUnitKey(unit), '治疗', delay, 'heal');
      }
      if (unit.hp_Current <= 0) queueBattleDeath(battleUnitKey(unit), delay + 400);
      const floatClass = hpChange < 0 ? 'damage' : hpChange > 0 ? 'heal' : mpChange ? 'mp' : '';
      queueBattleFloat(battleUnitKey(unit), [hpChange ? `HP ${hpChange}` : '', mpChange ? `MP ${mpChange}` : ''].filter(Boolean).join(' '), delay, floatClass);
      appendBattleLog(`${battleUnitName(target)} ${hpChange ? `HP ${hpChange}` : ''} ${mpChange ? `MP ${mpChange}` : ''} ${firstValue(target, ['proces', 'msg'], '')}`.trim());
    }
    function battleUnitElement(key) {
      return [...document.querySelectorAll('.battle-unit')].find(el => el.dataset.key === key);
    }
    function setTemporaryBattleUnitAction(unit, action, duration = 760) {
      if (!unit) return;
      const previous = firstValue(unit, ['viewAction', 'action'], 'stand');
      unit.viewAction = action;
      unit.viewFrame = 0;
      ensureTcpSpriteMeta(resolveBattleSkin(unit), action);
      renderBattlePanel();
      setTimeout(() => {
        if (unit.viewAction === action) {
          unit.viewAction = previous === action ? 'stand' : previous;
          unit.viewFrame = 0;
          if (battleState.active) renderBattlePanel();
        }
      }, duration);
    }
    function queueBattleHit(key, delay = 0) {
      setTimeout(() => {
        const unit = battleUnitElement(key);
        if (unit) {
          unit.classList.add('hit');
          showBattleHitEffect(unit);
          pulseBattleImpact();
          setTimeout(() => unit.classList.remove('hit'), 180);
        }
      }, delay);
    }
    function queueBattleDeath(key, delay = 400) {
      setTimeout(() => {
        const unit = battleUnitElement(key);
        if (unit) unit.classList.add('dead');
      }, delay);
    }
    function battleUnitName(state) {
      const unit = battleState.units.find(item => Number(firstValue(item, ['Camp', 'camp'], 0)) === Number(firstValue(state, ['Camp', 'camp'], -999)) && Number(firstValue(item, ['man'], 0)) === Number(firstValue(state, ['man'], -999)));
      const directName = firstValue(state, ['manname', 'name'], '');
      if (directName) return directName;
      if (unit) return firstValue(unit, ['manname', 'name'], `位置${firstValue(state, ['man'], '-')}`);
      return `位置${firstValue(state, ['man'], '-')}`;
    }
    function queueBattleFloat(key, text, delay = 0, className = '') {
      if (!text) return;
      setTimeout(() => showBattleFloat(key, text, className), delay);
    }
    function showBattleFloat(key, text, className = '') {
      const unit = battleUnitElement(key);
      if (!unit) return;
      const float = document.createElement('div');
      float.className = `battle-float${className ? ` ${className}` : ''}`;
      float.textContent = text;
      const rect = battleOverlayRect(unit);
      if (rect) {
        float.style.left = `${rect.left + rect.width / 2}px`;
        float.style.top = `${rect.top + 16}px`;
        $('battlePanel').appendChild(float);
      } else {
        unit.appendChild(float);
      }
      setTimeout(() => float.remove(), 850);
    }
    function queueBattleEffect(key, text, delay = 0, forcedClass = '') {
      setTimeout(() => showBattleEffect(key, text, '', forcedClass), delay);
    }
    function battleEffectClass(text) {
      const value = String(text || '');
      if (/火|焰|烧|炎/.test(value)) return 'fire';
      if (/冰|雪|寒|冻/.test(value)) return 'ice';
      if (/雷|电|闪/.test(value)) return 'thunder';
      if (/治|疗|回|血|复活/.test(value)) return 'heal';
      if (/召唤|召回|宠/.test(value)) return 'summon';
      return '';
    }
    function showBattleEffect(key, text, mode = '', forcedClass = '') {
      const unit = battleUnitElement(key);
      if (!unit) return;
      unit.classList.add('spell-cast');
      const effect = document.createElement('div');
      const effectClass = forcedClass || battleEffectClass(text);
      effect.className = `battle-effect${effectClass ? ` ${effectClass}` : ''}${mode ? ` ${mode}` : ''}`;
      const ring = document.createElement('span');
      ring.className = 'battle-effect-ring';
      effect.appendChild(ring);
      for (let i = 0; i < 10; i += 1) {
        const particle = document.createElement('i');
        particle.className = 'battle-effect-particle';
        particle.style.setProperty('--angle', `${i * 36}deg`);
        particle.style.setProperty('--delay', `${i * 18}ms`);
        effect.appendChild(particle);
      }
      attachBattleOverlay(effect, unit, 6);
      showBattleFloat(key, text, 'skill');
      setTimeout(() => unit.classList.remove('spell-cast'), 360);
      setTimeout(() => effect.remove(), 700);
    }
    function showBattleHitEffect(unit) {
      const effect = document.createElement('div');
      effect.className = 'battle-hit-effect';
      for (let i = 0; i < 6; i += 1) {
        const spark = document.createElement('i');
        spark.className = 'battle-hit-spark';
        spark.style.setProperty('--angle', `${-60 + i * 24}deg`);
        spark.style.setProperty('--delay', `${i * 18}ms`);
        effect.appendChild(spark);
      }
      attachBattleOverlay(effect, unit, 12);
      setTimeout(() => effect.remove(), 520);
    }
    function battleOverlayRect(unit) {
      const panel = $('battlePanel');
      if (!panel || !unit) return null;
      const panelRect = panel.getBoundingClientRect();
      const rect = unit.getBoundingClientRect();
      return {
        left: rect.left - panelRect.left,
        top: rect.top - panelRect.top,
        width: rect.width,
        height: rect.height,
      };
    }
    function attachBattleOverlay(node, unit, pad = 0) {
      const rect = battleOverlayRect(unit);
      const panel = $('battlePanel');
      if (!rect || !panel) {
        unit.appendChild(node);
        return;
      }
      node.style.inset = 'auto';
      node.style.left = `${rect.left + pad}px`;
      node.style.top = `${rect.top + pad}px`;
      node.style.width = `${Math.max(12, rect.width - pad * 2)}px`;
      node.style.height = `${Math.max(12, rect.height - pad * 2)}px`;
      panel.appendChild(node);
    }
    function pulseBattleImpact() {
      const panel = $('battlePanel');
      if (!panel) return;
      panel.classList.remove('battle-impact');
      void panel.offsetWidth;
      panel.classList.add('battle-impact');
      setTimeout(() => panel.classList.remove('battle-impact'), 220);
    }
    function queueBattleProjectile(fromKey, toKey, text, delay = 0) {
      if (!fromKey || !toKey) return;
      setTimeout(() => showBattleProjectile(fromKey, toKey, text), delay);
    }
    function showBattleProjectile(fromKey, toKey, text) {
      const from = battleUnitElement(fromKey);
      const to = battleUnitElement(toKey);
      const panel = $('battlePanel');
      if (!from || !to || !panel) return;
      const panelRect = panel.getBoundingClientRect();
      const fromRect = from.getBoundingClientRect();
      const toRect = to.getBoundingClientRect();
      const x1 = fromRect.left + fromRect.width / 2 - panelRect.left;
      const y1 = fromRect.top + 42 - panelRect.top;
      const x2 = toRect.left + toRect.width / 2 - panelRect.left;
      const y2 = toRect.top + 42 - panelRect.top;
      const dx = x2 - x1;
      const dy = y2 - y1;
      const distance = Math.max(24, Math.hypot(dx, dy));
      const angle = Math.atan2(dy, dx);
      const effectClass = text === 'physical' ? 'physical' : battleEffectClass(text) || 'magic';
      const projectile = document.createElement('div');
      projectile.className = `battle-projectile ${effectClass}`;
      projectile.style.left = `${x1}px`;
      projectile.style.top = `${y1}px`;
      projectile.style.width = `${distance}px`;
      projectile.style.transform = `rotate(${angle}rad)`;
      const head = document.createElement('span');
      head.className = 'battle-projectile-head';
      projectile.appendChild(head);
      panel.appendChild(projectile);
      setTimeout(() => projectile.remove(), 620);
    }
    function appendBattleLog(text) {
      if (!text) return;
      const div = document.createElement('div');
      div.textContent = text;
      $('battleLog').appendChild(div);
      while ($('battleLog').children.length > 80) $('battleLog').children[0].remove();
      $('battleLog').scrollTop = $('battleLog').scrollHeight;
    }
    function onUserRetreat(params) {
      const names = String(params || '').split('|').filter(Boolean);
      mapEntities.forEach((entity, key) => {
        if (entity.type === 'player' && names.includes(entity.name)) {
          const running = entityAnimations.get(key);
          if (running) cancelAnimationFrame(running);
          entityAnimations.delete(key);
          mapEntities.delete(key);
        }
      });
      renderEntities();
      updateEntitySummary();
    }
    function onMonsterRefresh(params) {
      parseMonsterEntities(params).forEach(entity => {
        const key = `monster-${entity.instanceId || `${entity.robotId}-${entity.x}-${entity.y}`}`;
        const current = mapEntities.get(key);
        const next = current ? { ...current, ...entity, name: entity.name || current.name, skin: entity.skin || current.skin, skinResolved: current.skinResolved } : entity;
        mapEntities.set(key, next);
        if (next.path?.length) animateEntityAlongPath(key, next.path);
      });
      renderEntities();
      updateEntitySummary();
      hydrateEntitySkins();
    }
    function onFightStatus(params) {
      String(params || '').split('|').forEach(item => {
        const text = item.startsWith('M') ? item.slice(1) : item;
        const [id, status] = text.split('^');
        if (!id) return;
        const key = `monster-${id}`;
        const entity = mapEntities.get(key);
        if (status === '2') {
          const running = entityAnimations.get(key);
          if (running) cancelAnimationFrame(running);
          entityAnimations.delete(key);
          mapEntities.delete(key);
          return;
        }
        if (entity) entity.fighting = status === '1';
      });
      renderEntities();
      updateEntitySummary();
    }
    const CHAT_CHANNELS = { 0: '当前', 1: '队伍', 2: '帮派', 3: '世界', 4: '传音', 5: '系统', 6: '消息', 8: '滚动' };
    function onChat(params) {
      log(params, 'sys');
      const data = safeJson(params, null);
      if (data && typeof data === 'object') {
        const channel = CHAT_CHANNELS[data.id] || '其他';
        const role = data.role || '';
        const msg = data.message || params;
        addChatLine(`[${channel}]${role ? role + '：' : ''}${msg}`, channel);
      } else {
        addChatLine(params);
      }
    }
    function sendChat() {
      const content = $('chatInput').value.trim();
      if (!content) return;
      const channelId = Number($('chatChannel').value) || 0;
      const chatBean = { id: channelId, message: content };
      send(PROTOCOL.CHAT, JSON.stringify(chatBean));
      $('chatInput').value = '';
    }
    async function onNpcDialog(npcId) {
      try {
        const res = await fetch(`${mapHttpBase()}/metadata/npc/${npcId}`);
        if (res.ok) showNpcWindow(await res.json());
      } catch {}
    }
    function clickMove(event) {
      const rect = $('map').getBoundingClientRect();
      const px = event.clientX - rect.left;
      const py = event.clientY - rect.top;
      const entity = findEntityAtScreen(px, py);
      if (entity) {
        if (entity.type === 'monster') startMonsterBattle(entity);
        else openNpcDialog(entity);
        return;
      }
      const clicked = screenToMap(px, py);
      const clickedDoor = findDoorAt(clicked.x, clicked.y);
      const clickedRule = getMapRule(clicked.x, clicked.y);
      if (clickedRule === 2) log(`点击遮挡区域：${clicked.x},${clicked.y}`);
      if (clickedRule === 3 || clickedDoor) log(`点击传送点区域：${clicked.x},${clicked.y}`);
      const target = clickedDoor ? clicked : nearestWalkablePoint(clicked);
      if (target.x !== clicked.x || target.y !== clicked.y) log(`目标不可行走，已修正到最近可走点：${target.x},${target.y}`);
      const path = buildMovePath(currentPosition, target);
      const destination = path[path.length - 1] || target;
      animateAvatarAlongPath(path);
      showMoveMarker(destination.x, destination.y);
      sendUnencrypted(PROTOCOL.MOVE, JSON.stringify({ Paths: path }));
      if (path.length > 1) log(`寻路路径点：${path.length}`);
    }
    function triggerDoorIfNeeded(position) {
      const door = findDoorAt(position.x, position.y);
      if (!door) return;
      if (!door.point || !door.doormap) {
        log(`传送点 ${door.doorid} 缺少目标地图或坐标`, 'err');
        return;
      }
      const payload = { mapid: String(door.doormap), mapx: Number(door.point.x), mapy: Number(door.point.y), type: 0 };
      const key = `${door.doorid}:${payload.mapid}:${payload.mapx}:${payload.mapy}`;
      const now = Date.now();
      if (lastDoorTrigger.key === key && now - lastDoorTrigger.time < 1500) return;
      lastDoorTrigger = { key, time: now };
      playSfx('door');
      log(`触发传送点 ${door.doorid} -> ${payload.mapid} (${payload.mapx},${payload.mapy})`);
      send(PROTOCOL.CHANGE_MAP, JSON.stringify(payload));
    }
    function activateLoginTab() {
      $('loginTab').classList.add('active'); $('registerTab').classList.remove('active');
      show('loginBox'); hide('registerBox');
      setFlowStep('auth', '输入账号密码');
    }
    function activateRegisterTab() {
      $('registerTab').classList.add('active'); $('loginTab').classList.remove('active');
      show('registerBox'); hide('loginBox');
      setFlowStep('auth', '创建账号后返回登录');
    }
    function toggleRuleOverlay() {
      hdMap.showRules = !hdMap.showRules;
      $('toggleRulesBtn').textContent = hdMap.showRules ? '隐藏规则层' : '显示规则层';
      drawHdMap();
      log(hdMap.showRules ? '规则层已显示：红=障碍，蓝=遮挡，黄=传送点' : '规则层已隐藏');
    }
    function applyPcQuickbarSprites() {
      Object.entries(PC_QUICKBAR_SPRITES).forEach(([id, sprite]) => {
        const el = $(id);
        if (!el) return;
        el.classList.add('sprite-icon');
        el.style.setProperty('--sprite', `url("${sprite}")`);
      });
    }
    function attachHudMinimap() {
      const hudMapCard = document.querySelector('.hud-map-card');
      const wrap = document.querySelector('.hud-map-mini-wrap');
      if (!hudMapCard || !wrap) return;
      if (wrap.parentElement !== hudMapCard) hudMapCard.appendChild(wrap);
    }
    window.addEventListener('resize', handleViewportResize);
    window.addEventListener('orientationchange', () => setTimeout(handleViewportResize, 80));
    window.visualViewport?.addEventListener('resize', handleViewportResize);

    syncResponsiveStage();
    applyPcQuickbarSprites();
    attachHudMinimap();
    installSyntheticTestHooks();
    developerTools = developerModeApi?.installDeveloperMode?.({
      toggleId: 'debugToggle',
      panelId: 'debugPanel',
      fallbackIds: DEVELOPER_FALLBACK_IDS,
    }) || null;
    document.addEventListener('pointerdown', unlockAudio, { once: true });
    $('connectBtn').onclick = () => { setFlowStep('server', '正在连接推荐服务器...'); connect(); };
    $('disconnectBtn').onclick = disconnect;
    $('loginBtn').onclick = login;
    $('registerBtn').onclick = register;
    $('loginTab').onclick = activateLoginTab;
    $('registerTab').onclick = activateRegisterTab;
    $('enterBtn').onclick = enterGame;
    $('showCreateBtn').onclick = showCreateRole;
    $('areaBackLoginBtn').onclick = () => {
      hide('areaView');
      hide('roleView');
      hide('createRoleView');
      show('connectView');
      show('authView');
      setFlowStep('auth');
    };
    $('roleBackAreaBtn').onclick = () => {
      hide('roleView');
      hide('createRoleView');
      show('areaView');
      renderAreas(localAreas);
      setFlowStep('area');
    };
    $('backRoleBtn').onclick = () => { hide('createRoleView'); show('roleView'); setFlowStep('role'); };
    $('createRoleBtn').onclick = createRole;
    $('chatBtn').onclick = sendChat;
    $('toggleRulesBtn').onclick = toggleRuleOverlay;
    $('npcDialogClose').onclick = closeNpcDialog;
    $('battleTarget').onchange = renderBattlePanel;
    $('battleAttackBtn').onclick = () => sendBattleAction('普通攻击');
    $('battleDefendBtn').onclick = () => sendBattleAction('防御', '', null);
    $('battleSpellBtn').onclick = () => {
      const skillName = $('battleSkillName').value.trim();
      if (skillName) sendBattleAction('技能', skillName);
    };
    $('battleItemBtn').onclick = () => {
      if (!battleState.active) return appendBattleLog('当前不在战斗中');
      appendBattleLog('打开战斗药品栏，选择后对当前目标使用');
      showInventoryWindow({ battleMode: true });
      if (!inventoryItems({ battleOnly: true }).length) send('packchange', '');
    };
    $('battleEscapeBtn').onclick = () => sendBattleAction('逃跑', '', null);
    $('battleSummonBtn').onclick = () => {
      const petName = selectedBattlePetName();
      if (petName) sendBattleAction(`召唤&${petName}`, '', null);
    };
    $('battleRecallBtn').onclick = () => sendBattleAction('召回', '', null);
    $('battleSkillName').oninput = updateBattleActions;
    $('battlePetSelect').onchange = updateBattleActions;
    $('manualSendBtn').onclick = () => send($('manualAction').value.trim(), $('manualParams').value);
    $('npcDialog').onclick = event => event.stopPropagation();
    $('npcDialogNext').onclick = nextNpcDialogText;
    $('battlePanel').onclick = event => event.stopPropagation();
    $('map').onclick = clickMove;
    $('detailClose').onclick = closeDetail;
    $('detailModal').onclick = event => { if (event.target.id === 'detailModal') closeDetail(); };
    $('inventoryClose').onclick = closeInventoryWindow;
    $('inventoryModal').onclick = event => { if (event.target.id === 'inventoryModal') closeInventoryWindow(); };
    $('inventoryRefresh').onclick = () => send('packchange', '');
    $('inventoryProtocolFallback').onclick = () => showItemDetail();
    $('roleClose').onclick = closeRoleWindow;
    $('roleModal').onclick = event => { if (event.target.id === 'roleModal') closeRoleWindow(); };
    $('roleRefresh').onclick = () => send('rolechange', '');
    $('roleProtocolFallback').onclick = () => showRoleRawDetail();
    $('companionClose').onclick = closeCompanionWindow;
    $('companionModal').onclick = event => { if (event.target.id === 'companionModal') closeCompanionWindow(); };
    $('companionPetTab').onclick = () => selectCompanionTab('pets');
    $('companionMountTab').onclick = () => selectCompanionTab('mounts');
    $('companionRefresh').onclick = () => {
      if (companionState.tab === 'mounts') send('mount', '');
      else send('pet', '');
    };
    $('companionProtocolFallback').onclick = () => showPetMountPanel();
    $('taskClose').onclick = closeTaskWindow;
    $('taskModal').onclick = event => { if (event.target.id === 'taskModal') closeTaskWindow(); };
    $('taskRefresh').onclick = () => send('taskN', '');
    $('taskProtocolFallback').onclick = () => showTaskRawDetail(panelState.raw.task || '');
    $('npcWindowClose').onclick = closeNpcWindow;
    $('npcModal').onclick = event => { if (event.target.id === 'npcModal') closeNpcWindow(); };
    $('npcWindowNext').onclick = nextNpcWindowText;
    $('npcWindowProtocolFallback').onclick = () => showRawPanel('NPC详情', npcWindowState.npc || {});
    $('socialClose').onclick = closeSocialWindow;
    $('socialModal').onclick = event => { if (event.target.id === 'socialModal') closeSocialWindow(); };
    $('socialTeamTab').onclick = () => { socialState.tab = 'team'; renderSocialWindow(); };
    $('socialFriendTab').onclick = () => { socialState.tab = 'friends'; renderSocialWindow(); sendFriendRefresh(); };
    $('socialRefresh').onclick = () => {
      if (socialState.tab === 'friends') sendFriendRefresh();
      else { send('team4', ''); send('team6', ''); }
    };
    $('socialProtocolFallback').onclick = () => showSocialPanel();
    $('gangClose').onclick = closeGangWindow;
    $('gangModal').onclick = event => { if (event.target.id === 'gangModal') closeGangWindow(); };
    $('gangRefresh').onclick = () => send('ganglist', '');
    $('gangProtocolFallback').onclick = () => showGangPanel();
    $('tradeClose').onclick = closeTradeWindow;
    $('tradeModal').onclick = event => { if (event.target.id === 'tradeModal') closeTradeWindow(); };
    $('tradeMainTab').onclick = () => selectTradeTab('trade');
    $('tradeGiveTab').onclick = () => selectTradeTab('give');
    $('tradeStallTab').onclick = () => selectTradeTab('stall');
    $('tradeRefresh').onclick = () => {
      if (tradeState.tab === 'give') send('packchange', '');
      else if (tradeState.tab === 'stall') send('stallget', '');
      else send('TransState', '');
    };
    $('tradeProtocolFallback').onclick = () => showProtocolModule('交易 / 给予 / 摆摊协议', [{ title: '交易', body: catalogButtons(['TransState', 'TransGood', 'stall', 'stallget', 'stallbuy', 'stallstate', 'give'], 'tradeProtocol') }]);
    $('shopClose').onclick = closeShopWindow;
    $('shopModal').onclick = event => { if (event.target.id === 'shopModal') closeShopWindow(); };
    $('shopRefresh').onclick = () => {
      const npcId = firstValue(npcWindowState.npc || {}, ['id', 'npcId'], '');
      if (npcId) requestNpcShop(npcId);
      else openEshopWindow();
    };
    $('shopProtocolFallback').onclick = () => showRawPanel(shopState.title || '商店', shopState.data || panelState.raw.shop || panelState.raw.shopGood || {});
    // Quick action bar
    $('qbBag').onclick = () => { showInventoryWindow(); send('packchange', ''); };
    $('qbAttr').onclick = () => { showRoleDetail(); send('rolechange', ''); };
    $('qbSkill').onclick = () => { showSkillDetail(); send('skilllearn', ''); };
    $('qbTeam').onclick = () => { showSocialWindow('team'); log('已打开队伍窗口', 'sys'); };
    $('qbFriend').onclick = () => { showSocialWindow('friends'); log('已打开好友窗口', 'sys'); };
    $('qbQuest').onclick = () => { showTaskWindow(panelState.raw.task || ''); send('taskN', ''); log('已打开任务面板', 'sys'); };
    $('qbPet').onclick = () => { showCompanionWindow('pets'); send('pet', ''); };
    $('qbMount').onclick = () => { showCompanionWindow('mounts'); send('mount', ''); };
    $('qbChild').onclick = () => {
      if (isDeveloperModeEnabled()) {
        showProtocolModule('孩子 / 婚育协议', [{ title: '孩子', body: catalogButtons(['baby', 'babyborn', 'babycustoday', 'updababy', 'userbaby'], 'babyProtocol') }]);
        send('baby', '');
      } else {
        showUnavailableFeature('孩子 / 婚育', '正式界面仍待补齐，已收起到开发者模式。');
      }
    };
    $('qbPk').onclick = () => {
      if (isDeveloperModeEnabled()) {
        showProtocolModule('切磋 / PK 协议', [{ title: 'PK', body: catalogButtons(['bookofchalg', 'refusechalg', 'oneArena', 'teamArena'], 'pkProtocol') }]);
      } else {
        showUnavailableFeature('切磋 / PK', '正式界面仍待补齐，已收起到开发者模式。');
      }
    };
    $('qbGive').onclick = () => showTradeWindow('give', '主界面');
    $('qbTrade').onclick = () => showTradeWindow('trade');
    $('qbMall').onclick = () => openEshopWindow();
    $('qbGang').onclick = () => { showGangWindow(); log('已打开帮派窗口', 'sys'); };
    $('qbRegression').onclick = () => showSystemPanel();
    $('mobileMapBtn').onclick = () => $('minimap').classList.toggle('hidden');
    $('mobileRoleBtn').onclick = () => { showRoleDetail(); send('rolechange', ''); };
    $('mobileBagBtn').onclick = () => { showInventoryWindow(); send('packchange', ''); };
    $('mobileTaskBtn').onclick = () => { showTaskWindow(panelState.raw.task || ''); send('taskN', ''); };
    $('mobileSocialBtn').onclick = () => showSocialWindow('team');
    $('mobileMenuBtn').onclick = showMobileActionMenu;
    document.querySelector('.role-card')?.addEventListener('click', () => { showRoleDetail(); send('rolechange', ''); });
    document.querySelector('.pet-card')?.addEventListener('click', () => { showCompanionWindow('pets'); send('pet', ''); });
    document.querySelectorAll('.hud-mini-action').forEach(button => {
      button.onclick = event => {
        event.stopPropagation();
        const panel = button.dataset.panel;
        if (panel === 'map') $('minimap').classList.toggle('hidden');
        else if (panel === 'activity') showActivityPanel();
        else if (panel === 'rank') { showActivityPanel(); send('pankinglist', ''); }
        else if (panel === 'partner') {
          if (isDeveloperModeEnabled()) showProtocolModule('伙伴协议', [{ title: '伙伴', body: catalogButtons(['vicon', 'teamArena', 'oneArena'], 'partnerProtocol') }]);
          else showUnavailableFeature('伙伴', '伙伴正式界面仍待补齐，协议入口只在开发者模式开放。');
        }
        else if (panel === 'guide') showRegressionChecklist();
      };
    });
    $('minimap').onclick = event => {
      event.stopPropagation();
      const rect = $('minimap').getBoundingClientRect();
      const rx = (event.clientX - rect.left) / rect.width;
      const ry = (event.clientY - rect.top) / rect.height;
      const targetX = Math.round(rx * mapBounds.width);
      const targetY = Math.round(ry * mapBounds.height);
      const path = buildMovePath(currentPosition, { x: targetX, y: targetY });
      const destination = path[path.length - 1] || { x: targetX, y: targetY };
      animateAvatarAlongPath(path);
      showMoveMarker(destination.x, destination.y);
      sendUnencrypted(PROTOCOL.MOVE, JSON.stringify({ Paths: path }));
    };
    $('speciesId').onchange = () => selectCreateSpecies($('speciesId').value);
    renderCreateRoleOptions();
    applyConnectionDefaults();
    setFlowStep('auth');
    setLauncherOnline(false);
    renderAreas(localAreas);
    loadTcpSpriteMeta();
    requestAnimationFrame(tickTcpSprites);

    // Keyboard shortcuts
    document.addEventListener('keydown', event => {
      // Don't intercept when typing in input fields
      if (event.target.tagName === 'INPUT' || event.target.tagName === 'TEXTAREA' || event.target.tagName === 'SELECT') {
        if (event.key === 'Enter' && event.target.id === 'chatInput') { sendChat(); event.preventDefault(); }
        if (event.key === 'Escape') event.target.blur();
        return;
      }
      switch (event.key) {
        case 'Escape':
          if (!$('shopModal').classList.contains('hidden')) closeShopWindow();
          else if (!$('tradeModal').classList.contains('hidden')) closeTradeWindow();
          else if (!$('gangModal').classList.contains('hidden')) closeGangWindow();
          else if (!$('socialModal').classList.contains('hidden')) closeSocialWindow();
          else if (!$('npcModal').classList.contains('hidden')) closeNpcWindow();
          else if (!$('taskModal').classList.contains('hidden')) closeTaskWindow();
          else if (!$('companionModal').classList.contains('hidden')) closeCompanionWindow();
          else if (!$('roleModal').classList.contains('hidden')) closeRoleWindow();
          else if (!$('inventoryModal').classList.contains('hidden')) closeInventoryWindow();
          else if (!$('detailModal').classList.contains('hidden')) closeDetail();
          else if (!$('npcDialog').classList.contains('hidden')) closeNpcDialog();
          else if (!$('battlePanel').classList.contains('hidden') && !battleState.active) hide('battlePanel');
          break;
        case ' ':
          if (!$('npcDialog').classList.contains('hidden')) { nextNpcDialogText(); event.preventDefault(); }
          break;
        case 'm': case 'M':
          toggleRuleOverlay();
          break;
        case 't': case 'T':
          $('chatInput').focus();
          event.preventDefault();
          break;
      }
    });

    log('页面已就绪。请先连接 Proxy 和游戏服务。快捷键：M=规则层 T=聊天 Esc=关闭 Space=NPC继续');
  
