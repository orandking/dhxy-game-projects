/**
 * 实体类型
 */
export enum EntityType {
  PLAYER = 'player',
  NPC = 'npc',
  MONSTER = 'monster',
  PET = 'pet',
}

/**
 * 实体基类
 */
export interface GameEntity {
  id: string;
  type: EntityType;
  name: string;
  x: number;
  y: number;
  mapId: string;
  direction?: number;
}

/**
 * 玩家实体
 */
export interface PlayerEntity extends GameEntity {
  type: EntityType.PLAYER;
  roleId: string;
  level: number;
  race: string;
  sex: string;
  title?: string;
  gangName?: string;
  showData?: string; // 外观数据
}

/**
 * NPC 实体
 */
export interface NPCEntity extends GameEntity {
  type: EntityType.NPC;
  npcId: string;
  npcType: number;
}

/**
 * 怪物实体
 */
export interface MonsterEntity extends GameEntity {
  type: EntityType.MONSTER;
  monsterId: string;
  level: number;
}

/**
 * 实体管理器 — 管理地图上所有实体
 */
export class EntityManager {
  private static instance: EntityManager;
  private entities = new Map<string, GameEntity>();
  private entityListeners: ((entity: GameEntity, action: 'add' | 'remove' | 'update') => void)[] = [];

  static getInstance(): EntityManager {
    if (!EntityManager.instance) {
      EntityManager.instance = new EntityManager();
    }
    return EntityManager.instance;
  }

  addEntity(entity: GameEntity) {
    this.entities.set(entity.id, entity);
    this.notifyListeners(entity, 'add');
  }

  removeEntity(id: string) {
    const entity = this.entities.get(id);
    if (entity) {
      this.entities.delete(id);
      this.notifyListeners(entity, 'remove');
    }
  }

  updateEntity(id: string, updates: Partial<GameEntity>) {
    const entity = this.entities.get(id);
    if (entity) {
      Object.assign(entity, updates);
      this.notifyListeners(entity, 'update');
    }
  }

  getEntity(id: string): GameEntity | undefined {
    return this.entities.get(id);
  }

  getAllEntities(): GameEntity[] {
    return Array.from(this.entities.values());
  }

  getEntitiesByType(type: EntityType): GameEntity[] {
    return this.getAllEntities().filter(e => e.type === type);
  }

  getPlayers(): PlayerEntity[] {
    return this.getEntitiesByType(EntityType.PLAYER) as PlayerEntity[];
  }

  getNPCs(): NPCEntity[] {
    return this.getEntitiesByType(EntityType.NPC) as NPCEntity[];
  }

  getMonsters(): MonsterEntity[] {
    return this.getEntitiesByType(EntityType.MONSTER) as MonsterEntity[];
  }

  clear() {
    const all = this.getAllEntities();
    this.entities.clear();
    for (const entity of all) {
      this.notifyListeners(entity, 'remove');
    }
  }

  onEntityChange(listener: (entity: GameEntity, action: 'add' | 'remove' | 'update') => void) {
    this.entityListeners.push(listener);
  }

  private notifyListeners(entity: GameEntity, action: 'add' | 'remove' | 'update') {
    for (const listener of this.entityListeners) {
      try { listener(entity, action); } catch (e) { console.error(e); }
    }
  }
}
