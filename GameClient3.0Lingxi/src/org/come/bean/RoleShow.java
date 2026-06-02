package org.come.bean;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class RoleShow {
	// 所在坐标
	private int x;
	private int y;
	// 所在地图
	private Long mapid;
	private List<PathPoint> Player_Paths;
	
	// 角色ID
	private BigDecimal role_id;
    //角色表里的帮派ID
	private BigDecimal gang_id;
	// 帮派名称
	private String gangname;
	// 种类ID
	private BigDecimal species_id;
	// 摆摊ID
	private BigDecimal booth_id;
    //任务id 现在是徽章id
    private Integer skill_id;
    //转生标识字段（0转为0，1转为1以此类推）
	private int TurnAround=0;
	// 等级
	private Integer grade;
	// 角色名字
	private String rolename;
	// 角色称谓
	private String title;	
	//判断是否在战斗中(1、战斗中)
	private int fighting;
	// 坐骑ID
	private int mount_id;
	// 飞行器ID
	private int feixinglorder;
	private int feixing_id;

	//队伍ID
	private BigDecimal troop_id;	
    //队伍信息（队长名字|队员一|队员二|.......）
    private String teamInfo;
	//皮肤
  	private String skin;
  	//是否为队长（0、不是    1、是）
	private transient int captian;
	//法门不知道是啥,好像是技能书
	private int attachPack;
	public RoleShow(LoginResult loginResult) {
		super();
		init(loginResult);
	}
	public void init(LoginResult loginResult){
		if (Player_Paths==null) {
			Player_Paths=new ArrayList<>();
		}else {
			Player_Paths.clear();
		}
		this.x = loginResult.getX().intValue();
		this.y = loginResult.getY().intValue();
		this.mapid = loginResult.getMapid();
		this.role_id = loginResult.getRole_id();
		this.gang_id = loginResult.getGang_id();
		this.gangname = loginResult.getGangname();
		this.species_id = loginResult.getSpecies_id();
		this.booth_id = loginResult.getBooth_id();
		this.skill_id = loginResult.getSkill_id();
		this.TurnAround = loginResult.getTurnAround();
		this.grade = loginResult.getGrade();
		this.rolename = loginResult.getRolename();
		this.title    = loginResult.getTitle();
		this.fighting = loginResult.getFighting();
		this.mount_id = loginResult.getMount_id();
		this.feixing_id = loginResult.getFeixing_id();
		if(loginResult.getFeixinglorder()!=null){
			this.feixinglorder = loginResult.getFeixinglorder();
		}
		this.troop_id = loginResult.getTroop_id();
		this.teamInfo = loginResult.getTeamInfo();
		this.skin = loginResult.getSkin();
		this.attachPack = loginResult.getAttachPack();
	}
	public List<PathPoint> getPlayer_Paths() {
		return Player_Paths;
	}
	public void setPlayer_Paths(List<PathPoint> player_Paths) {
		Player_Paths = player_Paths;
	}
	public BigDecimal getRole_id() {
		return role_id;
	}
	public void setRole_id(BigDecimal role_id) {
		this.role_id = role_id;
	}
	public BigDecimal getGang_id() {
		return gang_id;
	}
	public void setGang_id(BigDecimal gang_id) {
		this.gang_id = gang_id;
	}
	public String getGangname() {
		return gangname;
	}
	public void setGangname(String gangname) {
		this.gangname = gangname;
	}
	public BigDecimal getSpecies_id() {
		return species_id;
	}
	public void setSpecies_id(BigDecimal species_id) {
		this.species_id = species_id;
	}
	public BigDecimal getTroop_id() {
		return troop_id;
	}
	public void setTroop_id(BigDecimal troop_id) {
		this.troop_id = troop_id;
	}
	public BigDecimal getBooth_id() {
		return booth_id;
	}
	public void setBooth_id(BigDecimal booth_id) {
		this.booth_id = booth_id;
	}
	public Integer getSkill_id() {
		return skill_id;
	}
	public void setSkill_id(Integer skill_id) {
		this.skill_id = skill_id;
	}
	public int getTurnAround() {
		return TurnAround;
	}
	public void setTurnAround(int turnAround) {
		TurnAround = turnAround;
	}
	public Integer getGrade() {
		return grade;
	}
	public void setGrade(Integer grade) {
		this.grade = grade;
	}
	public String getRolename() {
		return rolename;
	}
	public void setRolename(String rolename) {
		this.rolename = rolename;
	}
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	public Long getMapid() {
		return mapid;
	}
	public void setMapid(Long mapid) {
		this.mapid = mapid;
	}
	public int getCaptian() {
		return captian;
	}
	public void setCaptian(int captian) {
		this.captian = captian;
	}
	public String getTeamInfo() {
		return teamInfo;
	}
	public void setTeamInfo(String teamInfo) {
		this.teamInfo = teamInfo;
	}
	public int getFighting() {
		return fighting;
	}
	public void setFighting(int fighting) {
		this.fighting = fighting;
	}
	public String getSkin() {
		return skin;
	}
	public void setSkin(String skin) {
		this.skin = skin;
	}
	public int getMount_id() {
		return mount_id;
	}
	public void setMount_id(int mount_id) {
		this.mount_id = mount_id;
	}

	public int getFeixing_id() {
		return feixing_id;
	}

	public void setFeixing_id(int feixing_id) {
		this.feixing_id = feixing_id;
	}

	public int getFeixinglorder() {
		return feixinglorder;
	}

	public void setFeixinglorder(int feixinglorder) {
		this.feixinglorder = feixinglorder;
	}

	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	//获取队伍
	public String getTeam() {
		if (teamInfo == null || teamInfo.equals("") || teamInfo.equals("|")) {
			return rolename;
		} else {
			return teamInfo;
		}
	}
}
