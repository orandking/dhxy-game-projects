import { WebSocketClient } from './WebSocketClient';
import { Protocol } from './Protocol';

/**
 * 协议管理器 — 统一管理所有协议的发送和接收
 */
export class ProtocolManager {
  private static instance: ProtocolManager;
  private client: WebSocketClient;
  private proxyUrl: string = 'ws://192.168.0.102:9000';

  private constructor() {
    this.client = new WebSocketClient();
  }

  static getInstance(): ProtocolManager {
    if (!ProtocolManager.instance) {
      ProtocolManager.instance = new ProtocolManager();
    }
    return ProtocolManager.instance;
  }

  /**
   * 连接到 Proxy，然后连接到游戏服务器
   */
  async connect(proxyUrl?: string, gameHost?: string, gamePort?: number): Promise<boolean> {
    if (proxyUrl) this.proxyUrl = proxyUrl;

    // Connect to WebSocket proxy
    const wsOk = await this.client.connect(this.proxyUrl);
    if (!wsOk) {
      console.error('[PM] Failed to connect to proxy');
      return false;
    }

    // Connect to game server through proxy
    const gameOk = await this.client.connectToGame(gameHost, gamePort);
    if (!gameOk) {
      console.error('[PM] Failed to connect to game server');
      return false;
    }

    console.log('[PM] Connected to game server');
    return true;
  }

  /**
   * 注册消息处理器
   */
  on(action: string, handler: (action: string, params: string) => void) {
    this.client.on(action, handler);
  }

  off(action: string, handler: (action: string, params: string) => void) {
    this.client.off(action, handler);
  }

  /**
   * 注册全局消息处理器
   */
  onAny(handler: (action: string, params: string) => void) {
    this.client.onAny(handler);
  }

  // ==================== 发送协议 ====================

  /**
   * 发送加密协议
   */
  send(action: string, params: string = '') {
    if (Protocol.UNENCRYPTED.has(action)) {
      this.client.sendUnencrypted(action, params);
    } else {
      this.client.sendProtocol(action, params);
    }
  }

  // ==================== 登录注册 ====================

  login(username: string, password: string) {
    // Server expects JSON: {"username":"xxx","password":"xxx"}
    this.send(Protocol.LOGIN, JSON.stringify({ username, password }));
  }

  register(username: string, password: string, safety: string = '123456', tuiji: string = '') {
    // Server expects JSON: {"username":"xxx","userpwd":"xxx","safety":"xxx","tuiji":"xxx"}
    this.send(Protocol.REGISTER, JSON.stringify({ username, userpwd: password, safety, tuiji }));
  }

  createRole(name: string, race: string, sex: string) {
    this.send(Protocol.CREATE_ROLE, `${name}@+@${race}@+@${sex}`);
  }

  getArea(userId: string) {
    this.send(Protocol.GET_AREA, JSON.stringify({ userId }));
  }

  getRolesByArea(uid: string, qid: string) {
    this.send(Protocol.UID_AND_QID_FOR_ROLE, JSON.stringify({ uid, qid }));
  }

  enterGame(roleId: string) {
    this.send(Protocol.ENTER_GAME, roleId);
  }

  // ==================== 移动 ====================

  move(x: number, y: number) {
    this.client.sendUnencrypted(Protocol.MOVE, `${x},${y}`);
  }

  changeMap(mapId: string) {
    this.send(Protocol.CHANGE_MAP, mapId);
  }

  findWay(mapId: string, x: number, y: number) {
    this.send(Protocol.FIND_WAY, `${mapId}|${x}|${y}`);
  }

  // ==================== 聊天 ====================

  chat(channel: string, content: string, target?: string) {
    let params = `${channel}#${content}`;
    if (target) params += `#${target}`;
    this.send(Protocol.CHAT, params);
  }

  addFriend(roleName: string) {
    this.send(Protocol.ADD_FRIEND, roleName);
  }

  deleteFriend(roleId: string) {
    this.send(Protocol.DELETE_FRIEND, roleId);
  }

  getFriendList() {
    this.send(Protocol.FRIEND);
  }

  // ==================== 战斗 ====================

  fightRound(data: string) {
    this.client.sendUnencrypted(Protocol.FIGHT_ROUND, data);
  }

  fightRoundEnd(data: string) {
    this.client.sendUnencrypted(Protocol.FIGHT_ROUND_END, data);
  }

  battleState(data: string) {
    this.client.sendUnencrypted(Protocol.BATTLE_STATE, data);
  }

  // ==================== 背包/物品 ====================

  packChange(data: string) {
    this.send(Protocol.PACK_CHANGE, data);
  }

  useItem(itemId: string) {
    this.send(Protocol.USER, itemId);
  }

  give(targetName: string, itemId: string) {
    this.send(Protocol.GIVE, `${targetName}@+@${itemId}`);
  }

  // ==================== 召唤兽 ====================

  getPetInfo() {
    this.send(Protocol.PET_INFO);
  }

  petChange(data: string) {
    this.send(Protocol.PET_CHANGE, data);
  }

  // ==================== 坐骑 ====================

  getMount() {
    this.send(Protocol.MOUNT);
  }

  mountCarry(mountId: string) {
    this.send(Protocol.MOUNT_CARRY, mountId);
  }

  // ==================== 帮派 ====================

  gangList() {
    this.send(Protocol.GANG_LIST);
  }

  gangCreate(name: string) {
    this.send(Protocol.GANG_CREATE, name);
  }

  gangApply(gangId: string) {
    this.send(Protocol.GANG_APPLY, gangId);
  }

  gangRetreat() {
    this.send(Protocol.GANG_RETREAT);
  }

  // ==================== NPC/商店 ====================

  npcDialog(npcId: string) {
    this.send(Protocol.NPC_DIALOG, npcId);
  }

  npcShop(npcId: string) {
    this.send(Protocol.SHOP, npcId);
  }

  buyItem(itemId: string, count: string) {
    this.send(Protocol.NBUY, `${itemId}@+@${count}`);
  }

  // ==================== 任务 ====================

  getTask(taskId: string) {
    this.send(Protocol.GET_THE_TASK, taskId);
  }

  giveUpTask(taskId: string) {
    this.send(Protocol.GIVE_UP_TASK, taskId);
  }

  // ==================== 排行榜 ====================

  getRankingList(type: string) {
    this.send(Protocol.RANKING_LIST, type);
  }

  // ==================== 系统 ====================

  saveSystem(data: string) {
    this.send(Protocol.ROLE_SYSTEM, data);
  }

  disconnect() {
    this.client.disconnect();
  }

  isConnected(): boolean {
    return this.client.isConnected();
  }
}
