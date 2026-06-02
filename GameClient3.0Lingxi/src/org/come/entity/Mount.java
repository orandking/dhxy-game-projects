package org.come.entity;

import java.math.BigDecimal;
import java.util.List;
/**
 * 坐骑表
 * @author 叶豪芳
 * @date 2017年11月27日 下午7:28:40
 * 
 */ 
public class Mount {
	// 表ID
	private BigDecimal mid;
	// 坐骑ID
	private Integer mountid;
	// 坐骑名称
	private String mountname;
	// 坐骑等级
	private Integer mountlvl;
	// 体力
	private Integer live;
	// 灵性
	private Integer spri;
	// 力量
	private Integer power;
	// 根骨
	private Integer bone;
	// 经验
	private Integer exp;
	// 角色ID
	private BigDecimal roleid;
	// 管制的召唤兽
	private BigDecimal sid;
	// 管制的召唤兽  
	private BigDecimal othrersid;
	// 升级所需经验
//	private Integer gradeexp;
	// 坐骑技能
	List<MountSkill> mountskill;
	//使用筋骨提气丹的次数
	private Integer useNumber;
	//熟练度
	private Integer Proficiency;
	// 管制的召唤兽
	private BigDecimal sid3;
	// 管制的召唤兽
	private BigDecimal sid4;//坐骑管制313611232
	// 管制的召唤兽
	private BigDecimal sid5;
	// 管制的召唤兽
	private BigDecimal sid6;
	// 管制的召唤兽
	private BigDecimal sid7;
	// 管制的召唤兽
	private BigDecimal sid8;
	// 管制的召唤兽
	private BigDecimal sid9;
	// 管制的召唤兽
	private BigDecimal sid10;
	// 管制的召唤兽
	private BigDecimal sid11;
	// 管制的召唤兽
	private BigDecimal sid12;
	// 管制的召唤兽
	private BigDecimal sid13;
	// 管制的召唤兽
	private BigDecimal sid14;
	// 管制的召唤兽
	private BigDecimal sid15;


	/**判断是否是管制的坐骑*/
	public boolean isID(BigDecimal ID){
		if (ID==null) {return false;}
		if (sid!=null&&sid.compareTo(ID)==0) {return true;}
		if (othrersid!=null&&othrersid.compareTo(ID)==0) {return true;}
		if (sid3!=null&&sid3.compareTo(ID)==0) {return true;}
		if (sid4!=null&&sid4.compareTo(ID)==0) {return true;}
		if (sid5!=null&&sid5.compareTo(ID)==0) {return true;}
		if (sid6!=null&&sid6.compareTo(ID)==0) {return true;}
		if (sid7!=null&&sid7.compareTo(ID)==0) {return true;}
		if (sid8!=null&&sid8.compareTo(ID)==0) {return true;}
		if (sid9!=null&&sid9.compareTo(ID)==0) {return true;}
		if (sid10!=null&&sid10.compareTo(ID)==0) {return true;}
		if (sid11!=null&&sid11.compareTo(ID)==0) {return true;}
		if (sid12!=null&&sid12.compareTo(ID)==0) {return true;}
		if (sid13!=null&&sid13.compareTo(ID)==0) {return true;}
		if (sid14!=null&&sid14.compareTo(ID)==0) {return true;}
		if (sid15!=null&&sid15.compareTo(ID)==0) {return true;}
		return false;	
	}
	public BigDecimal getMid() {
		return mid;
	}
	public void setMid(BigDecimal mid) {
		this.mid = mid;
	}
	public Integer getMountid() {
		return mountid;
	}
	public void setMountid(Integer mountid) {
		this.mountid = mountid;
	}
	public String getMountname() {
		return mountname;
	}
	public void setMountname(String mountname) {
		this.mountname = mountname;
	}
	public Integer getMountlvl() {
		return mountlvl;
	}
	public String getMountlvlString() {
		if (mountlvl<=100) {
			 return mountlvl+"级";
		}
	    return "点化"+(mountlvl-100)+"级";
    }
	public void setMountlvl(Integer mountlvl) {
		this.mountlvl = mountlvl;
	}
	public Integer getLive() {
		return live;
	}
	public void setLive(Integer live) {
		this.live = live;
	}
	public Integer getSpri() {
		return spri;
	}
	public void setSpri(Integer spri) {
		this.spri = spri;
	}
	public Integer getPower() {
		return power;
	}
	public void setPower(Integer power) {
		this.power = power;
	}
	public Integer getBone() {
		return bone;
	}
	public void setBone(Integer bone) {
		this.bone = bone;
	}
	public Integer getExp() {
		return exp;
	}
	public void setExp(Integer exp) {
		this.exp = exp;
	}
	public BigDecimal getRoleid() {
		return roleid;
	}
	public void setRoleid(BigDecimal roleid) {
		this.roleid = roleid;
	}

	public BigDecimal getOthrersid() {
		return othrersid;
	}
	public void setOthrersid(BigDecimal othrersid) {
		this.othrersid = othrersid;
	}
//	public Integer getGradeexp() {
//		return gradeexp;
//	}
//	public void setGradeexp(Integer gradeexp) {
//		this.gradeexp = gradeexp;
//	}
	public List<MountSkill> getMountskill() {
		return mountskill;
	}
	public void setMountskill(List<MountSkill> mountskill) {
		this.mountskill = mountskill;
	}
	public BigDecimal getSid() {
		return sid;
	}
	public void setSid(BigDecimal sid) {
		this.sid = sid;
	}
	public Integer getUseNumber() {
		return useNumber;
	}
	public void setUseNumber(Integer useNumber) {
		this.useNumber = useNumber;
	}
	public Integer getProficiency() {
		return Proficiency;
	}
	public void setProficiency(Integer proficiency) {
		Proficiency = proficiency;
	}
	public BigDecimal getSid3() {
		return sid3;
	}
	public void setSid3(BigDecimal sid3) {
		this.sid3 = sid3;
	}

	public BigDecimal getSid4() {
		return sid4;
	}

	public void setSid4(BigDecimal sid4) {
		this.sid4 = sid4;
	}

	public BigDecimal getSid5() {
		return sid5;
	}

	public void setSid5(BigDecimal sid5) {
		this.sid5 = sid5;
	}

	public BigDecimal getSid6() {
		return sid6;
	}

	public void setSid6(BigDecimal sid6) {
		this.sid6 = sid6;
	}

	public BigDecimal getSid7() {
		return sid7;
	}

	public void setSid7(BigDecimal sid7) {
		this.sid7 = sid7;
	}

	public BigDecimal getSid8() {
		return sid8;
	}

	public void setSid8(BigDecimal sid8) {
		this.sid8 = sid8;
	}

	public BigDecimal getSid9() {
		return sid9;
	}

	public void setSid9(BigDecimal sid9) {
		this.sid9 = sid9;
	}

	public BigDecimal getSid10() {
		return sid10;
	}

	public void setSid10(BigDecimal sid10) {
		this.sid10 = sid10;
	}

	public BigDecimal getSid11() {
		return sid11;
	}

	public void setSid11(BigDecimal sid11) {
		this.sid11 = sid11;
	}

	public BigDecimal getSid12() {
		return sid12;
	}

	public void setSid12(BigDecimal sid12) {
		this.sid12 = sid12;
	}

	public BigDecimal getSid13() {
		return sid13;
	}

	public void setSid13(BigDecimal sid13) {
		this.sid13 = sid13;
	}

	public BigDecimal getSid14() {
		return sid14;
	}

	public void setSid14(BigDecimal sid14) {
		this.sid14 = sid14;
	}

	public BigDecimal getSid15() {
		return sid15;
	}

	public void setSid15(BigDecimal sid15) {
		this.sid15 = sid15;
	}
}