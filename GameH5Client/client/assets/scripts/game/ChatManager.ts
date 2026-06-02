import { ProtocolManager } from '../net/ProtocolManager';
import { Protocol } from '../net/Protocol';

export interface ChatMessage {
  channel: string;     // 综合, 世界, 私聊, 帮派, 队伍
  sender: string;
  content: string;
  timestamp: number;
  target?: string;     // 私聊目标
}

/**
 * 聊天管理器
 */
export class ChatManager {
  private static instance: ChatManager;
  private messages: ChatMessage[] = [];
  private maxMessages: number = 200;
  private listeners: ((msg: ChatMessage) => void)[] = [];

  static getInstance(): ChatManager {
    if (!ChatManager.instance) {
      ChatManager.instance = new ChatManager();
    }
    return ChatManager.instance;
  }

  init() {
    const pm = ProtocolManager.getInstance();
    pm.on(Protocol.CHAT, (action, params) => {
      this.handleChatMessage(params);
    });

    pm.on(Protocol.FRIEND_CHAT, (action, params) => {
      this.handleFriendChat(params);
    });
  }

  private handleChatMessage(params: string) {
    // Format: channel#sender#content (varies by implementation)
    const parts = params.split('#');
    if (parts.length >= 3) {
      const msg: ChatMessage = {
        channel: parts[0],
        sender: parts[1],
        content: parts.slice(2).join('#'),
        timestamp: Date.now(),
      };
      this.addMessage(msg);
    }
  }

  private handleFriendChat(params: string) {
    const parts = params.split('#');
    if (parts.length >= 2) {
      const msg: ChatMessage = {
        channel: '私聊',
        sender: parts[0],
        content: parts.slice(1).join('#'),
        timestamp: Date.now(),
      };
      this.addMessage(msg);
    }
  }

  sendChat(channel: string, content: string, target?: string) {
    const pm = ProtocolManager.getInstance();
    pm.chat(channel, content, target);
  }

  private addMessage(msg: ChatMessage) {
    this.messages.push(msg);
    if (this.messages.length > this.maxMessages) {
      this.messages.shift();
    }
    for (const listener of this.listeners) {
      try { listener(msg); } catch (e) { console.error(e); }
    }
  }

  getMessages(channel?: string): ChatMessage[] {
    if (!channel || channel === '综合') return this.messages;
    return this.messages.filter(m => m.channel === channel);
  }

  onMessage(listener: (msg: ChatMessage) => void) {
    this.listeners.push(listener);
  }

  clear() {
    this.messages = [];
  }
}
