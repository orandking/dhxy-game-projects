import { ProtocolManager } from '../net/ProtocolManager';
import { Protocol } from '../net/Protocol';

/**
 * 游戏状态枚举
 */
export enum GameState {
  DISCONNECTED = 'disconnected',
  CONNECTING = 'connecting',
  LOGIN = 'login',
  SELECT_ROLE = 'select_role',
  IN_GAME = 'in_game',
  BATTLE = 'battle',
}

/**
 * 角色信息
 */
export interface RoleInfo {
  roleId: string;
  name: string;
  level: number;
  race: string;
  sex: string;
  mapId: string;
  hp: number;
  maxHp: number;
  mp: number;
  maxMp: number;
}

/**
 * 游戏管理器 — 管理游戏全局状态
 */
export class GameManager {
  private static instance: GameManager;
  private pm: ProtocolManager;
  private state: GameState = GameState.DISCONNECTED;
  private roleInfo: RoleInfo | null = null;
  private stateListeners: ((state: GameState) => void)[] = [];

  private constructor() {
    this.pm = ProtocolManager.getInstance();
    this.registerHandlers();
  }

  static getInstance(): GameManager {
    if (!GameManager.instance) {
      GameManager.instance = new GameManager();
    }
    return GameManager.instance;
  }

  private registerHandlers() {
    // Login responses
    this.pm.on(Protocol.LOGIN_SUCCESS, (action, params) => {
      console.log('[GM] Login success:', params);
      this.setState(GameState.SELECT_ROLE);
      this.parseRoleList(params);
    });

    this.pm.on(Protocol.LOGIN_ERROR, () => {
      console.error('[GM] Login failed');
      this.emit('loginError', '用户名或密码错误');
    });

    this.pm.on(Protocol.LOGIN_INLINE, () => {
      console.warn('[GM] Account already online');
      this.emit('loginError', '账号已在线');
    });

    // Create role responses
    this.pm.on(Protocol.CREATE_SUCCESS, (action, params) => {
      console.log('[GM] Role created:', params);
      this.parseRoleList(params);
    });

    this.pm.on(Protocol.CREATE_ERROR, () => {
      this.emit('createError', '创建角色失败');
    });

    // Enter game
    this.pm.on(Protocol.ENTER_GAME, (action, params) => {
      console.log('[GM] Entered game');
      this.setState(GameState.IN_GAME);
      this.parseRoleData(params);
    });

    // Chat
    this.pm.on(Protocol.CHAT, (action, params) => {
      this.emit('chat', params);
    });

    // Prompt/tip
    this.pm.on(Protocol.PROMPT, (action, params) => {
      this.emit('prompt', params);
    });

    this.pm.on(Protocol.TIP, (action, params) => {
      this.emit('tip', params);
    });

    // Middle (broadcast data)
    this.pm.on(Protocol.MIDDLE, (action, params) => {
      this.emit('middle', params);
    });

    // Move
    this.pm.on(Protocol.MOVE, (action, params) => {
      this.emit('move', params);
    });

    // Role change
    this.pm.on(Protocol.ROLE_CHANGE, (action, params) => {
      this.emit('roleChange', params);
    });

    // Level up
    this.pm.on(Protocol.ROLE_LEVEL_UP, (action, params) => {
      this.emit('levelUp', params);
    });

    // Change map
    this.pm.on(Protocol.CHANGE_MAP, (action, params) => {
      this.emit('changeMap', params);
    });

    // Battle
    this.pm.on(Protocol.BATTLE_STATE, (action, params) => {
      this.setState(GameState.BATTLE);
      this.emit('battleState', params);
    });

    this.pm.on(Protocol.FIGHT_FORESEE, (action, params) => {
      this.emit('fightForesee', params);
    });

    this.pm.on(Protocol.FIGHT_ROUND_DEAL, (action, params) => {
      this.emit('fightRoundEnd', params);
    });

    this.pm.on(Protocol.FIGHT_END, (action, params) => {
      this.setState(GameState.IN_GAME);
      this.emit('fightEnd', params);
    });

    // Disconnected
    this.pm.on('disconnected', () => {
      this.setState(GameState.DISCONNECTED);
    });
  }

  // ==================== Public API ====================

  async connect(proxyUrl?: string): Promise<boolean> {
    this.setState(GameState.CONNECTING);
    const ok = await this.pm.connect(proxyUrl);
    if (!ok) {
      this.setState(GameState.DISCONNECTED);
    }
    return ok;
  }

  login(username: string, password: string) {
    this.setState(GameState.LOGIN);
    this.pm.login(username, password);
  }

  register(username: string, password: string) {
    this.pm.register(username, password);
  }

  createRole(name: string, race: string, sex: string) {
    this.pm.createRole(name, race, sex);
  }

  enterGame(roleId: string) {
    this.pm.enterGame(roleId);
  }

  move(x: number, y: number) {
    this.pm.move(x, y);
  }

  chat(channel: string, content: string) {
    this.pm.chat(channel, content);
  }

  getState(): GameState {
    return this.state;
  }

  getRoleInfo(): RoleInfo | null {
    return this.roleInfo;
  }

  // ==================== State Management ====================

  private setState(newState: GameState) {
    if (this.state !== newState) {
      this.state = newState;
      console.log('[GM] State:', newState);
      for (const listener of this.stateListeners) {
        listener(newState);
      }
    }
  }

  onStateChange(listener: (state: GameState) => void) {
    this.stateListeners.push(listener);
  }

  // ==================== Event System ====================

  private eventListeners = new Map<string, ((data: string) => void)[]>();

  on(event: string, listener: (data: string) => void) {
    if (!this.eventListeners.has(event)) {
      this.eventListeners.set(event, []);
    }
    this.eventListeners.get(event)!.push(listener);
  }

  off(event: string, listener: (data: string) => void) {
    const list = this.eventListeners.get(event);
    if (list) {
      const index = list.indexOf(listener);
      if (index >= 0) list.splice(index, 1);
    }
  }

  private emit(event: string, data: string) {
    const list = this.eventListeners.get(event);
    if (list) {
      for (const listener of list) {
        try { listener(data); } catch (e) { console.error(e); }
      }
    }
  }

  // ==================== Data Parsing ====================

  private parseRoleList(params: string) {
    // Role list is typically JSON, parse and store
    console.log('[GM] Role list:', params.substring(0, 200));
    this.emit('roleList', params);
  }

  private parseRoleData(params: string) {
    // Parse role data from enter game response
    console.log('[GM] Role data:', params.substring(0, 200));
    this.emit('roleData', params);
  }
}
