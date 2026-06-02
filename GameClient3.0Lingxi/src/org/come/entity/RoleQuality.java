package org.come.entity;

import java.math.BigDecimal;

public class RoleQuality implements Cloneable {
	// 角色ID
	private BigDecimal roleid;
	
	//抗物理
	private String rolekwl="0";

	//抗震慑
	private String rolekzs="0";

	//抗风
	private String rolekff="0";

	//抗雷
	private String roleklf="0";

	//抗水
	private String roleksf="0";

	//抗火
	private String rolekhf="0";

	//抗混乱
	private String rolekhl="0";

	//抗昏睡
	private String rolekhs="0";

	//抗封印
	private String rolekfy="0";

	//抗中毒
	private String rolekzd="0";

	//抗遗忘
	private String rolekyw="0";

	//抗鬼火
	private String rolekgh="0";

	//抗三尸
	private String roleksc="0";

	//忽视防御程度
	private String rolehsfyv="0";

	//忽视防御几率
	private String rolehsfyl="0";

	//忽视风法
	private String rolehsff="0";

	//忽视雷法
	private String rolehslf="0";

	//忽视水法
	private String rolehssf="0";

	//忽视火法
	private String rolehshf="0";

	//忽视混乱
	private String rolehshl="0";

	//忽视昏睡
	private String rolehshs="0";

	//忽视封印
	private String rolehsfy="0";

	//忽视中毒
	private String rolehszd="0";

	//强风法
	private String roleqff="0";

	//强雷法
	private String roleqlf="0";

	//强水法
	private String roleqsf="0";

	//强火法
	private String roleqhf="0";

	//强混乱
	private String roleqhl="0";

	//强昏睡
	private String roleqhs="0";
	//强震慑
	private String roleqzs="0";
	//强封印
	private String roleqfy="0";

	//强中毒
	private String roleqzd="0";

	//躲闪率	
	private String rolefdsl="0";

	//反击率
	private String roleffjl="0";

	//反击次数
	private String roleffjv="0";

	//连击率
	private String rolefljl="0";

	//连击次数	
	private String rolefljv="0";

	//命中率
	private String rolefmzl="0";
    //致命率
	private String rolefzml="0";
	//狂暴率
	private String rolefkbl="0";

	//反震率
	private String roleffzl="0";

	//反震程度
	private String roleffzcd="0";

	//中毒率
	private String rolefzdl="0";

	//金
	private String rolewxj="0";

	//木
	private String rolewxm="0";

	//土
	private String rolewxt="0";	

	//水	
	private String rolewxs="0";	

	//火
	private String rolewxh="0";	

	//强力克金
	private String rolewxqkj="0";

	//强力克木
	private String rolewxqkm="0";

	//强力克土
	private String rolewxqkt="0";

	//强力克水
	private String rolewxqks="0";

	//强力克火
	private String rolewxqkh="0";

	//无属性伤害
	private String rolewsxsh="0";

	//风法伤害
	private String roleffsh="0";

	//雷法伤害	
	private String rolelfsh="0";

	//水法伤害
	private String rolesfsh="0";

	//火法伤害
	private String rolehfsh="0";
	
	//雷法狂暴
	private String rolelfkb="0";
	
	//风法狂暴
	private String roleffkb="0";
	
	//水法狂暴
	private String rolesfkb="0";
	
	//火法狂暴
	private String rolehfkb="0";
	
	//毒伤害
	private String rolezdsh="0";

	//鬼火伤害
	private String roleghsh="0";

	//三尸伤害
	private String rolesssh="0";
	
    //强鬼火
	private String rolegstronghostfire="0";
	
	//强遗忘
	private String rolestrongforget="0";
	
	//强三尸血
	private String rolestrongbodyblood="0";
	
	//强三尸血回血程度
	private String rolestrongbodyblooddeep="0";
	
	//忽视鬼火
	private String rolehsgh="0";

	//忽视遗忘
	private String rolehsyw="0";
	
    //鬼火狂暴
    private String roleghkb="0";

    //三尸虫狂暴
    private String rolesskb="0";
    
  //忽视躲闪
    private String rolehsds="0";
  //忽视反击
    private String rolehsfj="0";
  //仙法连击率
    private String rolexfljl="0";
  //仙法连击次数
    private String rolexfljs="0";
  //忽视仙法抗性率
    private String rolehsxfkl="0";
  //忽视仙法抗性程度
    private String rolehsxfcd="0";
	
	public RoleQuality() {
		// TODO Auto-generated constructor stub
		
	}
	
	public String getRolegstronghostfire() {
		return rolegstronghostfire;
	}

	public void setRolegstronghostfire(String rolegstronghostfire) {
		this.rolegstronghostfire = rolegstronghostfire;
	}

	public String getRolestrongforget() {
		return rolestrongforget;
	}

	public void setRolestrongforget(String rolestrongforget) {
		this.rolestrongforget = rolestrongforget;
	}

	public String getRolestrongbodyblood() {
		return rolestrongbodyblood;
	}

	public void setRolestrongbodyblood(String rolestrongbodyblood) {
		this.rolestrongbodyblood = rolestrongbodyblood;
	}

	public String getRolestrongbodyblooddeep() {
		return rolestrongbodyblooddeep;
	}

	public void setRolestrongbodyblooddeep(String rolestrongbodyblooddeep) {
		this.rolestrongbodyblooddeep = rolestrongbodyblooddeep;
	}

	public String getRolekwl() {
		return rolekwl;
	}

	public void setRolekwl(String rolekwl) {
		this.rolekwl = rolekwl;
	}

	public String getRolekzs() {
		return rolekzs;
	}

	public void setRolekzs(String rolekzs) {
		this.rolekzs = rolekzs;
	}

	public String getRolekff() {
		return rolekff;
	}

	public void setRolekff(String rolekff) {
		this.rolekff = rolekff;
	}

	public String getRoleklf() {
		return roleklf;
	}

	public void setRoleklf(String roleklf) {
		this.roleklf = roleklf;
	}

	public String getRoleksf() {
		return roleksf;
	}

	public void setRoleksf(String roleksf) {
		this.roleksf = roleksf;
	}

	public String getRolekhf() {
		return rolekhf;
	}

	public void setRolekhf(String rolekhf) {
		this.rolekhf = rolekhf;
	}

	public String getRolekhl() {
		return rolekhl;
	}

	public void setRolekhl(String rolekhl) {
		this.rolekhl = rolekhl;
	}

	public String getRolekhs() {
		return rolekhs;
	}

	public void setRolekhs(String rolekhs) {
		this.rolekhs = rolekhs;
	}

	public String getRolekfy() {
		return rolekfy;
	}

	public void setRolekfy(String rolekfy) {
		this.rolekfy = rolekfy;
	}

	public String getRolekzd() {
		return rolekzd;
	}

	public void setRolekzd(String rolekzd) {
		this.rolekzd = rolekzd;
	}

	public String getRolekyw() {
		return rolekyw;
	}

	public void setRolekyw(String rolekyw) {
		this.rolekyw = rolekyw;
	}

	public String getRolekgh() {
		return rolekgh;
	}

	public void setRolekgh(String rolekgh) {
		this.rolekgh = rolekgh;
	}

	public String getRoleksc() {
		return roleksc;
	}

	public void setRoleksc(String roleksc) {
		this.roleksc = roleksc;
	}

	public String getRolehsfyv() {
		return rolehsfyv;
	}

	public void setRolehsfyv(String rolehsfyv) {
		this.rolehsfyv = rolehsfyv;
	}

	public String getRolehsfyl() {
		return rolehsfyl;
	}

	public void setRolehsfyl(String rolehsfyl) {
		this.rolehsfyl = rolehsfyl;
	}

	public String getRolehsff() {
		return rolehsff;
	}

	public void setRolehsff(String rolehsff) {
		this.rolehsff = rolehsff;
	}

	public String getRolehslf() {
		return rolehslf;
	}

	public void setRolehslf(String rolehslf) {
		this.rolehslf = rolehslf;
	}

	public String getRolehssf() {
		return rolehssf;
	}

	public void setRolehssf(String rolehssf) {
		this.rolehssf = rolehssf;
	}

	public String getRolehshf() {
		return rolehshf;
	}

	public void setRolehshf(String rolehshf) {
		this.rolehshf = rolehshf;
	}

	public String getRolehshl() {
		return rolehshl;
	}

	public void setRolehshl(String rolehshl) {
		this.rolehshl = rolehshl;
	}

	public String getRolehshs() {
		return rolehshs;
	}

	public void setRolehshs(String rolehshs) {
		this.rolehshs = rolehshs;
	}

	public String getRolehsfy() {
		return rolehsfy;
	}

	public void setRolehsfy(String rolehsfy) {
		this.rolehsfy = rolehsfy;
	}

	public String getRolehszd() {
		return rolehszd;
	}

	public void setRolehszd(String rolehszd) {
		this.rolehszd = rolehszd;
	}

	public String getRoleqff() {
		return roleqff;
	}

	public void setRoleqff(String roleqff) {
		this.roleqff = roleqff;
	}

	public String getRoleqlf() {
		return roleqlf;
	}

	public void setRoleqlf(String roleqlf) {
		this.roleqlf = roleqlf;
	}

	public String getRoleqsf() {
		return roleqsf;
	}

	public void setRoleqsf(String roleqsf) {
		this.roleqsf = roleqsf;
	}

	public String getRoleqhf() {
		return roleqhf;
	}

	public void setRoleqhf(String roleqhf) {
		this.roleqhf = roleqhf;
	}

	public String getRoleqhl() {
		return roleqhl;
	}

	public void setRoleqhl(String roleqhl) {
		this.roleqhl = roleqhl;
	}

	public String getRoleqhs() {
		return roleqhs;
	}

	public void setRoleqhs(String roleqhs) {
		this.roleqhs = roleqhs;
	}

	public String getRoleqfy() {
		return roleqfy;
	}

	public void setRoleqfy(String roleqfy) {
		this.roleqfy = roleqfy;
	}

	public String getRoleqzd() {
		return roleqzd;
	}

	public void setRoleqzd(String roleqzd) {
		this.roleqzd = roleqzd;
	}

	public String getRolefdsl() {
		return rolefdsl;
	}

	public void setRolefdsl(String rolefdsl) {
		this.rolefdsl = rolefdsl;
	}

	public String getRoleffjl() {
		return roleffjl;
	}

	public void setRoleffjl(String roleffjl) {
		this.roleffjl = roleffjl;
	}

	public String getRoleffjv() {
		return roleffjv;
	}

	public void setRoleffjv(String roleffjv) {
		this.roleffjv = roleffjv;
	}

	public String getRolefljl() {
		return rolefljl;
	}

	public void setRolefljl(String rolefljl) {
		this.rolefljl = rolefljl;
	}

	public String getRolefljv() {
		return rolefljv;
	}

	public void setRolefljv(String rolefljv) {
		this.rolefljv = rolefljv;
	}

	public String getRolefmzl() {
		return rolefmzl;
	}

	public void setRolefmzl(String rolefmzl) {
		this.rolefmzl = rolefmzl;
	}

	public String getRolefkbl() {
		return rolefkbl;
	}

	public void setRolefkbl(String rolefkbl) {
		this.rolefkbl = rolefkbl;
	}

	public String getRoleffzl() {
		return roleffzl;
	}

	public void setRoleffzl(String roleffzl) {
		this.roleffzl = roleffzl;
	}

	public String getRoleffzcd() {
		return roleffzcd;
	}

	public void setRoleffzcd(String roleffzcd) {
		this.roleffzcd = roleffzcd;
	}

	public String getRolefzdl() {
		return rolefzdl;
	}

	public void setRolefzdl(String rolefzdl) {
		this.rolefzdl = rolefzdl;
	}

	public String getRolewxj() {
		return rolewxj;
	}

	public void setRolewxj(String rolewxj) {
		this.rolewxj = rolewxj;
	}

	public String getRolewxm() {
		return rolewxm;
	}

	public void setRolewxm(String rolewxm) {
		this.rolewxm = rolewxm;
	}

	public String getRolewxt() {
		return rolewxt;
	}

	public void setRolewxt(String rolewxt) {
		this.rolewxt = rolewxt;
	}

	public String getRolewxs() {
		return rolewxs;
	}

	public void setRolewxs(String rolewxs) {
		this.rolewxs = rolewxs;
	}

	public String getRolewxh() {
		return rolewxh;
	}

	public void setRolewxh(String rolewxh) {
		this.rolewxh = rolewxh;
	}

	public String getRolewxqkj() {
		return rolewxqkj;
	}

	public void setRolewxqkj(String rolewxqkj) {
		this.rolewxqkj = rolewxqkj;
	}

	public String getRolewxqkm() {
		return rolewxqkm;
	}

	public void setRolewxqkm(String rolewxqkm) {
		this.rolewxqkm = rolewxqkm;
	}

	public String getRolewxqkt() {
		return rolewxqkt;
	}

	public void setRolewxqkt(String rolewxqkt) {
		this.rolewxqkt = rolewxqkt;
	}

	public String getRolewxqks() {
		return rolewxqks;
	}

	public void setRolewxqks(String rolewxqks) {
		this.rolewxqks = rolewxqks;
	}

	public String getRolewxqkh() {
		return rolewxqkh;
	}

	public void setRolewxqkh(String rolewxqkh) {
		this.rolewxqkh = rolewxqkh;
	}

	public String getRolewsxsh() {
		return rolewsxsh;
	}

	public void setRolewsxsh(String rolewsxsh) {
		this.rolewsxsh = rolewsxsh;
	}

	public String getRoleffsh() {
		return roleffsh;
	}

	public void setRoleffsh(String roleffsh) {
		this.roleffsh = roleffsh;
	}

	public String getRolelfsh() {
		return rolelfsh;
	}

	public void setRolelfsh(String rolelfsh) {
		this.rolelfsh = rolelfsh;
	}

	public String getRolesfsh() {
		return rolesfsh;
	}

	public void setRolesfsh(String rolesfsh) {
		this.rolesfsh = rolesfsh;
	}

	public String getRolehfsh() {
		return rolehfsh;
	}

	public void setRolehfsh(String rolehfsh) {
		this.rolehfsh = rolehfsh;
	}

	public String getRolezdsh() {
		return rolezdsh;
	}

	public void setRolezdsh(String rolezdsh) {
		this.rolezdsh = rolezdsh;
	}

	public String getRoleghsh() {
		return roleghsh;
	}

	public void setRoleghsh(String roleghsh) {
		this.roleghsh = roleghsh;
	}

	public String getRolesssh() {
		return rolesssh;
	}

	public void setRolesssh(String rolesssh) {
		this.rolesssh = rolesssh;
	}

	public BigDecimal getRoleid() {
		return roleid;
	}

	public void setRoleid(BigDecimal roleid) {
		this.roleid = roleid;
	}

	public String getRolelfkb() {
		return rolelfkb;
	}

	public void setRolelfkb(String rolelfkb) {
		this.rolelfkb = rolelfkb;
	}

	public String getRoleffkb() {
		return roleffkb;
	}

	public void setRoleffkb(String roleffkb) {
		this.roleffkb = roleffkb;
	}

	public String getRolesfkb() {
		return rolesfkb;
	}

	public void setRolesfkb(String rolesfkb) {
		this.rolesfkb = rolesfkb;
	}

	public String getRolehfkb() {
		return rolehfkb;
	}

	public void setRolehfkb(String rolehfkb) {
		this.rolehfkb = rolehfkb;
	}

	public String getRoleqzs() {
		return roleqzs;
	}

	public void setRoleqzs(String roleqzs) {
		this.roleqzs = roleqzs;
	}

	public String getRolefzml() {
		return rolefzml;
	}

	public void setRolefzml(String rolefzml) {
		this.rolefzml = rolefzml;
	}	
	 @Override  
	    public Object clone() {  
	        RoleQuality roleQuality = null;  
	        try{  
	        	roleQuality = (RoleQuality)super.clone();  
	        }catch(CloneNotSupportedException e) {  
	            e.printStackTrace();  
	        }  
	        return roleQuality;  
	    }

	public String getRolehsgh() {
		return rolehsgh;
	}

	public void setRolehsgh(String rolehsgh) {
		this.rolehsgh = rolehsgh;
	}

	public String getRolehsyw() {
		return rolehsyw;
	}

	public void setRolehsyw(String rolehsyw) {
		this.rolehsyw = rolehsyw;
	}

	public String getRoleghkb() {
		return roleghkb;
	}

	public void setRoleghkb(String roleghkb) {
		this.roleghkb = roleghkb;
	}

	public String getRolesskb() {
		return rolesskb;
	}

	public void setRolesskb(String rolesskb) {
		this.rolesskb = rolesskb;
	}

	public String getRolehsds() {
		return rolehsds;
	}

	public void setRolehsds(String rolehsds) {
		this.rolehsds = rolehsds;
	}

	public String getRolehsfj() {
		return rolehsfj;
	}

	public void setRolehsfj(String rolehsfj) {
		this.rolehsfj = rolehsfj;
	}

	public String getRolexfljl() {
		return rolexfljl;
	}

	public void setRolexfljl(String rolexfljl) {
		this.rolexfljl = rolexfljl;
	}

	public String getRolexfljs() {
		return rolexfljs;
	}

	public void setRolexfljs(String rolexfljs) {
		this.rolexfljs = rolexfljs;
	}

	public String getRolehsxfkl() {
		return rolehsxfkl;
	}

	public void setRolehsxfkl(String rolehsxfkl) {
		this.rolehsxfkl = rolehsxfkl;
	}

	public String getRolehsxfcd() {
		return rolehsxfcd;
	}

	public void setRolehsxfcd(String rolehsxfcd) {
		this.rolehsxfcd = rolehsxfcd;
	} 
	

	
}
