/**
 * WebSocket 客户端 — 连接 WS-TCP Proxy
 */
export type MessageHandler = (action: string, params: string) => void;

export class WebSocketClient {
  private ws: WebSocket | null = null;
  private handlers = new Map<string, MessageHandler[]>();
  private globalHandlers: MessageHandler[] = [];
  private url: string = '';
  private sessionId: string = '';
  private reconnectTimer: any = null;
  private autoReconnect: boolean = true;

  /**
   * Connect to the WS-TCP Proxy
   */
  connect(url: string = 'ws://192.168.0.102:9000'): Promise<boolean> {
    this.url = url;
    return new Promise((resolve) => {
      this.ws = new WebSocket(url);

      this.ws.onopen = () => {
        console.log('[WS] Connected to proxy');
        if (this.reconnectTimer) {
          clearTimeout(this.reconnectTimer);
          this.reconnectTimer = null;
        }
      };

      this.ws.onmessage = (event: MessageEvent) => {
        this.handleMessage(event.data);
      };

      this.ws.onclose = () => {
        console.log('[WS] Disconnected from proxy');
        this.emit('disconnected', '');
        if (this.autoReconnect) {
          this.scheduleReconnect();
        }
      };

      this.ws.onerror = (error) => {
        console.error('[WS] Error:', error);
        resolve(false);
      };

      // Wait for connected message
      const checkConnected = (action: string, params: string) => {
        if (action === '__connected') {
          this.off('__connected', checkConnected);
          resolve(true);
        }
      };
      this.on('__connected', checkConnected);

      setTimeout(() => resolve(false), 5000);
    });
  }

  private handleMessage(data: string) {
    let msg: any;
    try {
      msg = JSON.parse(data);
    } catch {
      console.warn('[WS] Invalid JSON:', data.substring(0, 100));
      return;
    }

    switch (msg.type) {
      case 'connected':
        this.sessionId = msg.sessionId;
        this.emit('__connected', '');
        break;

      case 'message':
        // Decrypted message from game server
        this.emit(msg.action, msg.params);
        break;

      case 'connectResult':
        this.emit('__connectResult', JSON.stringify(msg));
        break;

      case 'disconnected':
        this.emit('disconnected', '');
        break;

      case 'error':
        console.error('[WS] Server error:', msg.message);
        this.emit('__error', msg.message);
        break;
    }
  }

  /**
   * Connect to game server through proxy
   */
  connectToGame(host?: string, port?: number): Promise<boolean> {
    return new Promise((resolve) => {
      const handler = (action: string, params: string) => {
        if (action === '__connectResult') {
          this.off('__connectResult', handler);
          const result = JSON.parse(params);
          resolve(result.success);
        }
      };
      this.on('__connectResult', handler);
      this.send({ type: 'connect', host, port });
    });
  }

  /**
   * Send protocol message (encrypted by proxy)
   */
  sendProtocol(action: string, params: string = '') {
    this.send({ type: 'send', action, params });
  }

  /**
   * Send unencrypted protocol (battle/move)
   */
  sendUnencrypted(action: string, params: string = '') {
    this.send({ type: 'sendUnencrypted', action, params });
  }

  private send(msg: any) {
    if (this.ws && this.ws.readyState === WebSocket.OPEN) {
      this.ws.send(JSON.stringify(msg));
    } else {
      console.error('[WS] Not connected');
    }
  }

  /**
   * Register message handler
   */
  on(action: string, handler: MessageHandler) {
    if (!this.handlers.has(action)) {
      this.handlers.set(action, []);
    }
    this.handlers.get(action)!.push(handler);
  }

  /**
   * Remove message handler
   */
  off(action: string, handler: MessageHandler) {
    const list = this.handlers.get(action);
    if (list) {
      const index = list.indexOf(handler);
      if (index >= 0) list.splice(index, 1);
    }
  }

  /**
   * Register global handler (receives all messages)
   */
  onAny(handler: MessageHandler) {
    this.globalHandlers.push(handler);
  }

  private emit(action: string, params: string) {
    // Global handlers
    for (const h of this.globalHandlers) {
      try { h(action, params); } catch (e) { console.error(e); }
    }
    // Specific handlers
    const list = this.handlers.get(action);
    if (list) {
      for (const h of list) {
        try { h(action, params); } catch (e) { console.error(e); }
      }
    }
  }

  private scheduleReconnect() {
    if (this.reconnectTimer) return;
    this.reconnectTimer = setTimeout(() => {
      console.log('[WS] Attempting reconnect...');
      this.connect(this.url);
    }, 3000);
  }

  disconnect() {
    this.autoReconnect = false;
    if (this.reconnectTimer) {
      clearTimeout(this.reconnectTimer);
      this.reconnectTimer = null;
    }
    if (this.ws) {
      this.ws.close();
      this.ws = null;
    }
  }

  isConnected(): boolean {
    return this.ws?.readyState === WebSocket.OPEN;
  }
}
