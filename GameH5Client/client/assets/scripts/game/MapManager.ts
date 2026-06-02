import { ProtocolManager } from '../net/ProtocolManager';
import { Protocol } from '../net/Protocol';

export interface MapInfo {
  mapId: string;
  name: string;
  width: number;
  height: number;
  tileSize: number;
  npcs: MapNPC[];
  portals: MapPortal[];
}

export interface MapNPC {
  npcId: string;
  name: string;
  x: number;
  y: number;
  type: number;
}

export interface MapPortal {
  x: number;
  y: number;
  targetMapId: string;
  targetX: number;
  targetY: number;
}

export interface PlayerPosition {
  roleId: string;
  name: string;
  x: number;
  y: number;
  direction: number;
}

/**
 * 地图管理器
 */
export class MapManager {
  private static instance: MapManager;
  private currentMap: MapInfo | null = null;
  private playerPositions = new Map<string, PlayerPosition>();
  private myPosition: PlayerPosition | null = null;
  private listeners: ((event: string, data: any) => void)[] = [];

  static getInstance(): MapManager {
    if (!MapManager.instance) {
      MapManager.instance = new MapManager();
    }
    return MapManager.instance;
  }

  init() {
    const pm = ProtocolManager.getInstance();

    // Change map response
    pm.on(Protocol.CHANGE_MAP, (action, params) => {
      this.handleMapChange(params);
    });

    // Move response (other players moving)
    pm.on(Protocol.MOVE, (action, params) => {
      this.handleMove(params);
    });

    // Middle broadcasts (entity updates, etc.)
    pm.on(Protocol.MIDDLE, (action, params) => {
      this.handleMiddle(params);
    });
  }

  private handleMapChange(params: string) {
    console.log('[Map] Map change:', params.substring(0, 200));
    // Parse map data from server
    // Format varies - typically includes map ID, NPC list, player list
    this.emit('mapChange', params);
  }

  private handleMove(params: string) {
    // Format: roleId,x,y,direction or similar
    const parts = params.split(',');
    if (parts.length >= 3) {
      const pos: PlayerPosition = {
        roleId: parts[0],
        name: '',
        x: parseInt(parts[1]),
        y: parseInt(parts[2]),
        direction: parts.length > 3 ? parseInt(parts[3]) : 0,
      };
      this.playerPositions.set(pos.roleId, pos);
      this.emit('playerMove', pos);
    }
  }

  private handleMiddle(params: string) {
    // Middle protocol carries various broadcast data
    // Need to parse based on the actual server implementation
    this.emit('middle', params);
  }

  getCurrentMap(): MapInfo | null {
    return this.currentMap;
  }

  getMyPosition(): PlayerPosition | null {
    return this.myPosition;
  }

  getPlayerPositions(): PlayerPosition[] {
    return Array.from(this.playerPositions.values());
  }

  requestMove(x: number, y: number) {
    const pm = ProtocolManager.getInstance();
    pm.move(x, y);
    if (this.myPosition) {
      this.myPosition.x = x;
      this.myPosition.y = y;
      this.emit('myMove', this.myPosition);
    }
  }

  requestMapChange(mapId: string) {
    const pm = ProtocolManager.getInstance();
    pm.changeMap(mapId);
  }

  onEvent(listener: (event: string, data: any) => void) {
    this.listeners.push(listener);
  }

  private emit(event: string, data: any) {
    for (const listener of this.listeners) {
      try { listener(event, data); } catch (e) { console.error(e); }
    }
  }
}
