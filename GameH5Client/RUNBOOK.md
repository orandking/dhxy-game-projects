# GameH5Client 运行与回归说明

## 启动 H5 Proxy

推荐双击项目根目录：

```bat
start-h5-proxy.bat
```

或命令行执行：

```bash
cd E:/dhxy/GameH5Client/proxy
npm run check
npm start
```

浏览器打开：

```text
http://localhost:9000
```

## 依赖服务

启动 H5 前需确认：

- Redis：`6379`
- GameServer TCP：`7100`
- Tomcat HTTP：`8083`
- H5 Proxy：`9000`

如 `7100` 无协议响应，优先检查是否被 VMware NAT 等进程占用。

## 自动化检查

```bash
cd E:/dhxy/GameH5Client/proxy
npm run check
```

覆盖：

- H5 外部脚本语法检查：`client/assets/scripts/main.js`
- Proxy TypeScript 构建

## HTTP 冒烟

```bash
npm run smoke:http
```

检查：

- `/assets/scripts/main.js`
- `/assets/styles/main.css`
- `/maps/1296/meta`
- `/maps/1296/rules.bin`
- `/assets/tcp/role/400507/stand.tcp/meta`
- `/assets/tcp/role/400507/stand.tcp/0/0.png`
- `/metadata/npc/300001`

如果 JS/CSS 路由 404，说明当前 `9000` 仍是旧 Proxy，需要重启。

## 一键回归

```bash
npm run regression
```

包含：

1. `npm run check`
2. `npm run smoke:http`
3. `probe-door.js`
4. `probe-battle.js`

后两项依赖真实服务和账号状态，失败时按可选探针处理。

## 战斗探针

```bash
DHXY_USER=x313611232 DHXY_PASS=313611232 node probe-battle.js
```

常用变量：

- `DHXY_CREEP_IDS=1003`
- `DHXY_TIMEOUT_MS=300000`
- `DHXY_ROUND_DELAY_MS=1500`
- `DHXY_FIG2_DELAY_MS=2000`
- `DHXY_START_STATE=普通攻击`
- `DHXY_SKILL_NAME=技能名`
- `DHXY_MAX_ROUNDS=0`

## 传送探针

```bash
DHXY_USER=x313611232 DHXY_PASS=313611232 node probe-door.js
```

流程：登录、进入当前地图、读取 `/maps/{mapId}/doors`、移动到门点、发送 `changemap`、等待 `intogame.ismap=1`。

## 浏览器 UI 回归清单

H5 内置“回归”按钮可打开人工检查清单。重点检查：

- 登录、选区、选角、进入游戏
- 地图切片、规则层、小地图、寻路和传送门
- NPC 对话、任务、商店、给予物品
- 背包、属性、召唤兽、坐骑、技能、好友详情
- 战斗进入、普攻、法术、防御、逃跑、召唤/召回、`fig6` 清理
- 自动重连、快捷键和弹窗关闭
