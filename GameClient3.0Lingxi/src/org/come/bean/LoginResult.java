package org.come.bean;

import java.math.BigDecimal;
import java.util.LinkedHashMap;

import org.come.Frame.ZhuFrame;
import org.come.until.AnalysisString;
import org.come.until.JmSum;
import org.come.until.Util;

import com.tool.role.BaseMeridians;


/**
 * 登入返回角色实体类
 * 
 * @author 叶豪芳
 * @date : 2017年11月23日 下午2:58:19
 */
public class LoginResult {
    // 帮派守护主副抗性字段(抗性) 存储形式(主属性=值|副属性=值)
    private String resistance = "主-|副-";
    // 帮派名称
    private String gangname;
    // 角色ID
    private BigDecimal role_id;
    // 种族名称
    private String race_name;
    // 用户ID
    private BigDecimal user_id;
    // 种类ID
    private BigDecimal species_id;
    // 召唤兽ID
    private BigDecimal summoning_id;
    // 参战伙伴id
    private String pals;
    // 角色表里的帮派ID
    private BigDecimal gang_id;
    // 坐骑ID
    private Integer mount_id;
    // 飞行器ID
    private Integer feixing_id;//飞行器
    private Integer feixinglorder;//飞行器阶位
    private String flyskin;
    private Integer ranling;
    // 队伍ID
    private BigDecimal troop_id;
    // 种族ID
    private BigDecimal race_id;
    // 宝宝id
    private BigDecimal babyId;
    // 转生标识字段（0转为0，1转为1以此类推）
    private int TurnAround = 0;
    // 摆摊ID
    private BigDecimal booth_id;
    // 任务id 现在是徽章id
    private Integer skill_id;
    // 血量
    private BigDecimal hp;
    // 蓝量
    private BigDecimal mp;
    // 金币
    private BigDecimal gold;
    // 点卡
    private BigDecimal codecard;
    // 经验
    private BigDecimal experience;
    // 等级
    private Integer grade;
    // 声望
    private BigDecimal prestige;
    // 战绩
    private BigDecimal pkrecord;
    // 角色名字
    private String rolename;
    // 角色称谓
    private String title;
    // 角色本名
    private String localname;
    // 用户名
    private String userName;
    // 密码
    private String userPwd;
    // 性别
    private String sex;
    // 所在坐标
    private Long x;
    private Long y;
    // 所在地图
    private Long mapid;
    // 帮派职务
    private String gangpost;
    // 帮派成就
    private BigDecimal achievement;
    // 帮派贡献
    private BigDecimal contribution;
    // 根骨
    private Integer bone;
    // 灵性
    private Integer spir;
    // 力量
    private Integer power;
    // 敏捷
    private Integer speed;
    // 定力
    private Integer calm;
    // 修为点
    private Integer xiuwei;
    // 已兑换属性点
    private String extraPoint;
    // 判断是否在战斗中(1、战斗中)
    private Integer fighting;
    // 上线时间
    private String uptime;
    // 存款
    private BigDecimal savegold = new BigDecimal(0);
    // 背包密码
    private String password;
    // 宝宝数据，待产状态的时候就是用减，成长状态用来判断年龄
    private Integer havebaby = 0;
    // 宝宝状态
    private String babyState;
    // 结婚的对象
    private String marryObject;
    // 队伍信息（队长名字|队员一|队员二|.......）
    private String teamInfo;
    // 累计充值金额
    private Integer money = 0;
    // 坐牢标志 PK点数=身份标志=做天牢次数=每周坐牢次数
    private String taskDaily;
    // 脚色服务器区号
    private String serverMeString;
    // 记录积分
    private String Score;
    // 记录击杀记录
    private String Kill;
    // 记录帮派积分
    private Integer bangScore;
    // 水陆大会队伍标识
    private String matchTeam;
    // 额外皮肤
    private String skin;
    private BigDecimal Paysum;// 角色的总充值积分，
    private BigDecimal TempPaysum;// 累充金额奖励重置，
    private BigDecimal Daypaysum;// 角色的日累计充值
    private BigDecimal Dayandpayorno;// 连续充值标识 1-7
    private int Dayfirstinorno;// 是否最新叠加冲值标识 0 表示没 有叠加，1 表示今日已经叠加
    private BigDecimal Daygetorno;// 每日特惠领取与否 1 表示领取 2 表示没有
    private String Vipget;// 特权领取规则 1=1|2|3&&2=1|2|3其中1=表示vip特权,2=表示每日充 值领取等级包，1
                          // 表示 1 级，2 表示 2 级，以此类推。
    private int lowOrHihtpack;// 小资礼包/土豪礼包获取 权限 1 表示小资礼包，2 表示土豪礼包。
    private String meridians; //经脉
    
    // 战绩
 	private Integer hjmax;
    
    //存放1-12经脉
    private LinkedHashMap<Integer,BaseMeridians> meridiansMap;
    //法门 313611232
    private int attachPack;
    private Integer fmsld;
    //法门 313611232  --2
    private String fmSkills;
    private String selectfm;

    private String xingpans; //星盘 313611232
    //天梯胜利次数
    private Integer ttFail;
    //天梯失败次数
    private Integer ttVictory;
    private BigDecimal ttRecord;//天梯战绩
    //抽奖天数
    private String QIANDAOCHOUJIANG;
    //签到天数
    private String QIANDAO;
    //双属性
    private String shuangsx;
    private Integer titlePlot;//称谓剧情记录 任务指引
    public Integer getTitlePlot() {
        return titlePlot;
    }

    public void setTitlePlot(Integer titlePlot) {
        this.titlePlot = titlePlot;
    }
    public String getScore() {
        return Score;
    }

    public BigDecimal getScoretype(String type) {
        if (Score == null || Score.equals(""))
            return new BigDecimal(0);
        String[] v = Score.split("\\|");
        for (int i = 0; i < v.length; i++) {
            String[] v2 = v[i].split("=");
            if (v2[0].equals(type))
                return new BigDecimal(v2[1]);
        }
        return new BigDecimal(0);
    }

    public void setScore(String score) {
        Score = score;
    }

    public String getKill() {
        return Kill;
    }

    public double getKilltype(String type) {
        if (Kill == null || Kill.equals(""))
            return 0;
        String[] v = Kill.split("\\|");
        for (int i = 0; i < v.length; i++) {
            String[] v2 = v[i].split("=");
            if (v2[0].equals(type))
                return Double.parseDouble(v2[1]);
        }
        return 0;
    }

    public int getAttachPack() {
        return attachPack;
    }

    public void setAttachPack(int attachPack) {
        this.attachPack = attachPack;
    }

    public Integer getFmsld() {
        if(fmsld==null){
            return Integer.valueOf(0);
        }
        return fmsld;
    }

    public String getFmSkills() {
        return fmSkills;
    }

    public void setFmSkills(String fmSkills) {
        this.fmSkills = fmSkills;
    }

    public String getSelectfm() {
        return selectfm;
    }

    public void setSelectfm(String selectfm) {
        this.selectfm = selectfm;
    }

    public void setFmsld(Integer fmsld) {
        this.fmsld = fmsld;
    }

    public void setKill(String kill) {
        Kill = kill;
    }

    public String getServerMeString() {
        return serverMeString;
    }

    public void setServerMeString(String serverMeString) {
        this.serverMeString = serverMeString;
    }

    public String getTeamInfo() {
        return teamInfo;
    }

    public void setTeamInfo(String teamInfo) {
        this.teamInfo = teamInfo;
    }

    public Integer getMoney() {
        return money;
    }

    public void setMoney(Integer money) {
        this.money = money;
    }

    public String getBabyState() {
        return babyState;
    }

    public void setBabyState(String babyState) {
        this.babyState = babyState;
    }

    public BigDecimal getRole_id() {
        return role_id;
    }

    public void setRole_id(BigDecimal role_id) {
        this.role_id = role_id;
    }

    public BigDecimal getUser_id() {
        return user_id;
    }

    public void setUser_id(BigDecimal user_id) {
        this.user_id = user_id;
    }

    public BigDecimal getSpecies_id() {
        return species_id;
    }

    public String getMarryObject() {
        return marryObject;
    }

    public void setMarryObject(String marryObject) {
        this.marryObject = marryObject;
    }

    public void setSpecies_id(BigDecimal species_id) {
        this.species_id = species_id;
    }

    public BigDecimal getSummoning_id() {
        return summoning_id;
    }

    public void setSummoning_id(BigDecimal summoning_id) {
        this.summoning_id = summoning_id;
    }

    public BigDecimal getGang_id() {
        return gang_id;
    }

    public void setGang_id(BigDecimal gang_id) {
        this.gang_id = gang_id;
    }

    public Integer getMount_id() {
        if (mount_id == null)
            mount_id = 0;
        return mount_id;
    }

    public void setMount_id(Integer mount_id) {
        this.mount_id = mount_id;
    }

//    public Integer getFly_id() {
//        if (this.fly_id == null) {
//            this.fly_id = 0;
//        }
//
//        return this.fly_id;
//    }

//    public void setFly_id(Integer fly_id) {
//        this.fly_id = fly_id;
//    }

    public Integer getFeixing_id() {
        if (this.feixing_id == null) {
            this.feixing_id = 0;
        }

        return this.feixing_id;
    }

    public void setFeixing_id(Integer feixing_id) {
        this.feixing_id = feixing_id;
    }

    public Integer getFeixinglorder() {
        return feixinglorder;
    }

    public void setFeixinglorder(Integer feixinglorder) {
        this.feixinglorder = feixinglorder;
    }

    public BigDecimal getTroop_id() {
        return troop_id;
    }

    public void setTroop_id(BigDecimal troop_id) {
        this.troop_id = troop_id;
    }

    public BigDecimal getRace_id() {
        return race_id;
    }

    public void setRace_id(BigDecimal race_id) {
        this.race_id = race_id;
    }

    public BigDecimal getBooth_id() {
        return booth_id;
    }

    public void setBooth_id(BigDecimal booth_id) {
        this.booth_id = booth_id;
    }

    public BigDecimal getHp() {
        return hp;
    }

    public void setHp(BigDecimal hp) {
        this.hp = hp;
    }

    public BigDecimal getMp() {
        return mp;
    }

    public void setMp(BigDecimal mp) {
        this.mp = mp;
    }

    public BigDecimal getGold() {
        if (gold == null) {
            return gold;
        }
        return new BigDecimal(JmSum.MZ(gold.longValue()));
    }

    public void setGold(BigDecimal gold) {
        if (gold.compareTo(Util.GoldUP) > 0) {
            ZhuFrame.getZhuJpanel().addPrompt2("金币上限99.99亿,多余的金币丢弃");
            gold = Util.GoldUP;
        }
        this.gold = new BigDecimal(JmSum.ZM(gold.longValue()));
    }

    public BigDecimal getCodecard() {
        if (codecard == null) {
            return codecard;
        }
        return new BigDecimal(JmSum.MZ(codecard.longValue()));
    }

    public void setCodecard(BigDecimal codecard) {
        this.codecard = new BigDecimal(JmSum.ZM(codecard.longValue()));
    }

    public BigDecimal getExperience() {
        if (experience == null) {
            return experience;
        }
        return new BigDecimal(JmSum.MZ(experience.longValue()));
    }

    public void setExperience(BigDecimal experience) {
        this.experience = new BigDecimal(JmSum.ZM(experience.longValue()));
    }

    public Integer getGrade() {
        if (grade == null) {
            return grade;
        }
        return (int) JmSum.MZ(grade.longValue());
        // return grade;
    }

    public void setGrade(Integer grade) {
        this.grade = (int) JmSum.ZM(grade.longValue());
        // this.grade = grade;
    }

    public BigDecimal getPrestige() {
        return prestige;
    }

    public void setPrestige(BigDecimal prestige) {
        this.prestige = prestige;
    }

    public BigDecimal getPkrecord() {
        return pkrecord;
    }

    public void setPkrecord(BigDecimal pkrecord) {
        this.pkrecord = pkrecord;
    }

    public BigDecimal getTtRecord() {
        return ttRecord;
    }

    public void setTtRecord(BigDecimal ttRecord) {
        this.ttRecord = ttRecord;
    }

    public String getRolename() {
        return rolename;
    }

    public void setRolename(String rolename) {
        this.rolename = rolename == null ? null : rolename.trim();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title == null ? null : title.trim();
    }

    public String getLocalname() {
        return localname;
    }

    public void setLocalname(String localname) {
        this.localname = localname;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserPwd() {
        return userPwd;
    }

    public void setUserPwd(String userPwd) {
        this.userPwd = userPwd;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getRace_name() {
        return race_name;
    }

    public void setRace_name(String race_name) {
        this.race_name = race_name;
    }

    public Long getX() {
        return x;
    }

    public void setX(Long x) {
        this.x = x;
    }

    public Long getY() {
        return y;
    }

    public void setY(Long y) {
        this.y = y;
    }

    public Long getMapid() {
        return mapid;
    }

    public void setMapid(Long mapid) {
        this.mapid = mapid;
    }

    public String getGangpost() {
        return gangpost;
    }

    public void setGangpost(String gangpost) {
        this.gangpost = gangpost;
    }

    public BigDecimal getAchievement() {
        return achievement;
    }

    public void setAchievement(BigDecimal achievement) {
        this.achievement = achievement;
    }

    public BigDecimal getContribution() {
        return contribution;
    }

    public void setContribution(BigDecimal contribution) {
        this.contribution = contribution;
    }

    public String getGangname() {
        return gangname;
    }

    public void setGangname(String gangname) {
        this.gangname = gangname;
    }

    public Integer getBone() {
        return (int) JmSum.MZ(bone.longValue());
    }

    public void setBone(Integer bone) {
        this.bone = (int) JmSum.ZM(bone.longValue());
    }

    public Integer getSpir() {
        return (int) JmSum.MZ(spir.longValue());
    }

    public void setSpir(Integer spir) {
        this.spir = (int) JmSum.ZM(spir.longValue());
    }

    public Integer getPower() {
        return (int) JmSum.MZ(power.longValue());
    }

    public void setPower(Integer power) {
        this.power = (int) JmSum.ZM(power.longValue());
    }

    public Integer getSpeed() {
        return (int) JmSum.MZ(speed.longValue());
    }

    public void setSpeed(Integer speed) {
        this.speed = (int) JmSum.ZM(speed.longValue());
    }

    public Integer getCanpoint() {
        int lvl = getGrade();
        int Turn = AnalysisString.lvltrue(lvl);
        lvl = AnalysisString.lvlint(lvl);
        int canpoint = lvl * 8;
        canpoint += getExtraPointInt();
        if (Turn < 4) {
            canpoint += Turn * 60;
        } else {
            canpoint += 180 + lvl;
        }

        int v = getBone();
        canpoint -= v;
        if (v < lvl) {
            JmSum.xiugaiqi();
        }
        v = getSpir();
        canpoint -= v;
        if (v < lvl) {
            JmSum.xiugaiqi();
        }
        v = getPower();
        canpoint -= v;
        if (v < lvl) {
            JmSum.xiugaiqi();
        }
        v = getSpeed();
        canpoint -= v;
        if (v < lvl) {
            JmSum.xiugaiqi();
        }
        v = getCalm();
        canpoint -= v;
        if (v < 0 || (Turn >= 4 && v < lvl)) {
            JmSum.xiugaiqi();
        }
        if (canpoint < 0) {
            JmSum.xiugaiqi();
        }
        return canpoint;
    }

    //双属性
    public Integer getCanpoint1() {
        int lvl = getGrade().intValue();
        int Turn = AnalysisString.lvltrue(lvl);
        lvl = AnalysisString.lvlint(lvl);
        int canpoint = lvl * 4;
        canpoint += getExtraPointInt();
        if(Turn < 4)
            canpoint += Turn * 60;
        else
            canpoint += 180;
        if(shuangsx != null) {
            if(shuangsx.startsWith("S")){
                shuangsx=shuangsx.substring(1);
            }
            String vs[] = shuangsx.split("\\|");
            String vs1[] = vs[0].split("=");
            int v = Integer.parseInt(vs1[0]);
            canpoint -= v;
            v = Integer.parseInt(vs1[1]);
            canpoint -= v;
            v = Integer.parseInt(vs1[2]);
            canpoint -= v;
            v = Integer.parseInt(vs1[3]);
            canpoint -= v;
            v = Integer.parseInt(vs1[4]);
            canpoint -= v;
        }
        if(canpoint < 0) {
            JmSum.xiugaiqi();
        }
        return Integer.valueOf(canpoint);
    }
    //双属性
    public Integer getCanpoint2()
    {
        int lvl = getGrade().intValue();
        int Turn = AnalysisString.lvltrue(lvl);
        lvl = AnalysisString.lvlint(lvl);
        int canpoint = lvl * 4;
        canpoint += getExtraPointInt();
        if(Turn < 4) {
            canpoint += Turn * 60;
        }else {
            canpoint += 180;
        }
        if(shuangsx != null) {
            if(shuangsx.startsWith("S")){
                shuangsx=shuangsx.substring(1);
            }
            String vs[] = shuangsx.split("\\|");
            String vs1[] = vs[1].split("=");
            int v = Integer.parseInt(vs1[0]);
            canpoint -= v;
            v = Integer.parseInt(vs1[1]);
            canpoint -= v;
            v = Integer.parseInt(vs1[2]);
            canpoint -= v;
            v = Integer.parseInt(vs1[3]);
            canpoint -= v;
            v = Integer.parseInt(vs1[4]);
            canpoint -= v;
        }
        if(canpoint < 0) {
            JmSum.xiugaiqi();
        }
        return Integer.valueOf(canpoint);
    }

    public String getShuangsx() {
        return shuangsx;
    }

    public void setShuangsx(String shuangsx) {
        this.shuangsx = shuangsx;
    }

    public String getUptime() {
        return uptime;
    }

    public void setUptime(String uptime) {
        this.uptime = uptime;
    }

    public BigDecimal getSavegold() {
        return savegold;
    }

    public void setSavegold(BigDecimal savegold) {
        this.savegold = savegold;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getHavebaby() {
        return havebaby;
    }

    public void setHavebaby(Integer havebaby) {
        this.havebaby = havebaby;
    }

    public Integer getFighting() {
        if (fighting == null)
            fighting = 0;
        return fighting;
    }

    public void setFighting(Integer fighting) {
        this.fighting = fighting;
    }

    public BigDecimal getBabyId() {
        return babyId;
    }

    public void setBabyId(BigDecimal babyId) {
        this.babyId = babyId;
    }

    public int getTurnAround() {
        return TurnAround;
    }

    public void setTurnAround(int turnAround) {
        TurnAround = turnAround;
    }

    public String getTaskDaily() {
        return taskDaily;
    }

    public void setTaskDaily(String taskDaily) {
        this.taskDaily = taskDaily;
    }

    public String getResistance() {
        if (resistance == null || resistance.equals("")) {
            resistance = "主-|副-";
        }
        return resistance;
    }

    public void setResistance(String resistance) {
        this.resistance = resistance;
    }

    // 获取队伍
    public String getTeam() {
        if (teamInfo == null || teamInfo.equals("") || teamInfo.equals("|")) {
            return rolename;
        } else {
            return teamInfo;
        }
    }

    public Integer getSkill_id() {
        return skill_id;
    }

    public void setSkill_id(Integer skill_id) {
        this.skill_id = skill_id;
    }

    public Integer getBangScore() {
        return bangScore;
    }

    public void setBangScore(Integer bangScore) {
        this.bangScore = bangScore;
    }

    public String getMatchTeam() {
        return matchTeam;
    }

    public void setMatchTeam(String matchTeam) {
        this.matchTeam = matchTeam;
    }

    public Integer getCalm() {
        if (calm == null) {
            return 0;
        }
        return (int) JmSum.MZ(calm.longValue());
    }

    public void setCalm(Integer calm) {
        this.calm = (int) JmSum.ZM(calm.longValue());
    }

    public Integer getXiuwei() {
        if (xiuwei == null) {
            return 0;
        }
        return (int) JmSum.MZ(xiuwei.longValue());
    }

    public void setXiuwei(Integer xiuwei) {
        this.xiuwei = (int) JmSum.ZM(xiuwei.longValue());
    }

    public String getExtraPoint() {
        return extraPoint;
    }

    public void setExtraPoint(String extraPoint) {
        this.extraPoint = extraPoint;
    }

    public String[] getResistance(String type) {
    	if (resistance == null || resistance.equals("")) {
            return null;
        }
        String[] vs = resistance.split("\\|");
        for (int i = 0; i < vs.length; i++) {
            if (vs[i].startsWith(type)) {
                String[] v = vs[i].split("#");
                v[0] = v[0].substring(1);
                return v;
            }
        }
        return null;
    }

    public int getExtraPointInt(String type) {
    	if (extraPoint == null || extraPoint.equals("")) {
            return 0;
        }
        String[] vs = extraPoint.split("\\|");
        for (int i = 0; i < vs.length; i++) {
            if (vs[i].startsWith(type)) {
                return Integer.parseInt(vs[i].substring(1));
            }
        }
        return 0;
    }

    public int getExtraPointInt() {
        if (extraPoint == null || extraPoint.equals("")) {
            return 0;
        }
        String[] vs = extraPoint.split("\\|");
        int p = 0;
        for (int i = 0; i < vs.length; i++) {
            if (vs[i].startsWith("F")) {
                p += Integer.parseInt(vs[i].substring(1));
            }
        }
        return p;
    }

    public void setExtraPoint(String type, int p) {
        type = type.substring(0, 1);
        if (extraPoint == null || extraPoint.equals("")) {
            this.extraPoint = type + p;
        }
        String[] vs = extraPoint.split("\\|");
        for (int i = 0; i < vs.length; i++) {
            if (vs[i].startsWith(type)) {
                vs[i] = type + (Integer.parseInt(vs[i].substring(1)) + p);
                StringBuffer buffer = new StringBuffer();
                for (int j = 0; j < vs.length; j++) {
                    if (buffer.length() != 0) {
                        buffer.append("|");
                    }
                    buffer.append(vs[j]);
                }
                this.extraPoint = buffer.toString();
                return;
            }
        }
        StringBuffer buffer = new StringBuffer();
        for (int j = 0; j < vs.length; j++) {
            if (buffer.length() != 0) {
                buffer.append("|");
            }
            buffer.append(vs[j]);
        }
        if (buffer.length() != 0) {
            buffer.append("|");
        }
        buffer.append(type);
        buffer.append(p);
        this.extraPoint = buffer.toString();
    }
    public void setFGExtraPoint(String type,int p) {
		type=type.substring(0, 1);
		if (extraPoint==null||extraPoint.equals("")) {
			this.extraPoint=type+p;
		}
		String[] vs=extraPoint.split("\\|");
		for (int i = 0; i < vs.length; i++) {
			if (vs[i].startsWith(type)) {
				vs[i]=type+p;
				StringBuffer buffer=new StringBuffer();
				for (int j = 0; j < vs.length; j++) {
					if (buffer.length()!=0) {buffer.append("|");}
					buffer.append(vs[j]);
				}
				this.extraPoint=buffer.toString();
				return;
			}
		}
		StringBuffer buffer=new StringBuffer();
		for (int j = 0; j < vs.length; j++) {
			if (buffer.length()!=0) {buffer.append("|");}
			buffer.append(vs[j]);
		}
		if (buffer.length()!=0) {buffer.append("|");}
		buffer.append(type);
		buffer.append(p);
		this.extraPoint=buffer.toString();
	}
    public String getSkin() {
        return skin;
    }

    public void setSkin(String skin) {
        this.skin = skin;
    }

    public BigDecimal getPaysum() {
        return Paysum;
    }

    public void setPaysum(BigDecimal paysum) {
        Paysum = paysum;
    }

    public BigDecimal getTempPaysum() {
        return TempPaysum;
    }

    public void setTempPaysum(BigDecimal tempPaysum) {
        TempPaysum = tempPaysum;
    }

    public BigDecimal getDaypaysum() {
        return Daypaysum;
    }

    public void setDaypaysum(BigDecimal daypaysum) {
        Daypaysum = daypaysum;
    }

    public BigDecimal getDayandpayorno() {
        return Dayandpayorno;
    }

    public void setDayandpayorno(BigDecimal dayandpayorno) {
        Dayandpayorno = dayandpayorno;
    }

    public int getDayfirstinorno() {
        return Dayfirstinorno;
    }

    public void setDayfirstinorno(int dayfirstinorno) {
        Dayfirstinorno = dayfirstinorno;
    }

    public BigDecimal getDaygetorno() {
        return Daygetorno;
    }

    public void setDaygetorno(BigDecimal daygetorno) {
        Daygetorno = daygetorno;
    }

    public String getVipget() {
        return Vipget;
    }

    public void setVipget(String vipget) {
        Vipget = vipget;
    }

    public int getLowOrHihtpack() {
        return lowOrHihtpack;
    }

    public void setLowOrHihtpack(int lowOrHihtpack) {
        this.lowOrHihtpack = lowOrHihtpack;
    }

    public String getPals() {
        return pals;
    }

    public void setPals(String pals) {
        this.pals = pals;
    }

    public String getMeridians() {
        return meridians;
    }
    
    /**
     * 返回某一条经脉的值
     * @param key
     * @return
     */
    public double getMeridiansValue(String key) {
    	if (meridiansMap == null) {
    		return 0;
    	}
    	double v = 0;
    	for (BaseMeridians meridian : meridiansMap.values()) {
 	    	if (meridian.getKey().equals(key)) {
 	    		v += meridian.getKeyValue();
 	    	}
 	    }
        return v;
    }
    
    public void setMeridians(String meridians) {
		this.meridians = meridians;
		upMeridians(meridians);
	}
	
	public void setMeridians(BaseMeridians meridians) {
		if (meridiansMap == null) {
    		meridiansMap = new LinkedHashMap<>();
    	}
		meridiansMap.put(meridians.getBh(),meridians);
		StringBuilder temp = new StringBuilder();
	    for (BaseMeridians meridian : meridiansMap.values()) {
	    	if (temp.length() > 0) {
	    		temp.append("|");
	    	}
	    	temp.append(meridian.toString());
	    }
	    this.meridians = temp.toString();
	}
	
	public BaseMeridians getMeridians(int num) {
		if (meridiansMap == null) {
    		meridiansMap = new LinkedHashMap<>();
    	}
		return meridiansMap.get(num);
	}
	
    public void upMeridians(String meridians){
    	if (meridiansMap == null) {
    		meridiansMap = new LinkedHashMap<>();
    	}
        if (meridians==null||meridians.equals("")) {
        	return;
        }
        BaseMeridians baseMeridiansR=null;
        String[] vs=meridians.split("\\|");
        for (int i = 0; i < vs.length; i++) {
            String[] vss=vs[i].split("_");
            if (vss.length!=5) {
            	continue;
            }
            int bh=Integer.parseInt(vss[0]);
            baseMeridiansR=new BaseMeridians(bh, 
                    Integer.parseInt(vss[1]), Integer.parseInt(vss[2]), 
                    vss[3], Double.parseDouble(vss[4]));
            meridiansMap.put(bh, baseMeridiansR);
        }
    }

	public Integer getHjmax() {
		return hjmax;
	}

	public void setHjmax(Integer hjmax) {
		this.hjmax = hjmax;
	}

    public String getXingpans() {
        return xingpans;
    }

    public void setXingpans(String xingpans) {
        this.xingpans = xingpans;
    }

    public LinkedHashMap<Integer, BaseMeridians> getMeridiansMap() {
        return meridiansMap;
    }

    public void setMeridiansMap(LinkedHashMap<Integer, BaseMeridians> meridiansMap) {
        this.meridiansMap = meridiansMap;
    }

    public Integer getTtFail() {
        return ttFail;
    }

    public void setTtFail(Integer ttFail) {
        this.ttFail = ttFail;
    }

    public Integer getTtVictory() {
        return ttVictory;
    }

    public void setTtVictory(Integer ttVictory) {
        this.ttVictory = ttVictory;
    }

    public String getQIANDAOCHOUJIANG() {
        return QIANDAOCHOUJIANG;
    }

    public void setQIANDAOCHOUJIANG(String QIANDAOCHOUJIANG) {
        this.QIANDAOCHOUJIANG = QIANDAOCHOUJIANG;
    }

    public String getQIANDAO() {
        return QIANDAO;
    }

    public void setQIANDAO(String QIANDAO) {
        this.QIANDAO = QIANDAO;
    }

    public String getFlyskin() {
        return flyskin;
    }

    public void setFlyskin(String flyskin) {
        this.flyskin = flyskin;
    }

    public Integer getRanling() {
        return ranling;
    }

    public void setRanling(Integer ranling) {
        this.ranling = ranling;
    }
}
