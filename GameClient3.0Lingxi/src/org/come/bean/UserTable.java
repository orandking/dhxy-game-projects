package org.come.bean;

import java.math.BigDecimal;
/**
 * 用户bean
 * @author 叶豪芳
 * @date : 2017年11月27日 上午10:08:18
 */
public class UserTable {
    private BigDecimal user_id;

    private String username;

    private String userpwd;

    private Short activity;

    private Long vip;

    private BigDecimal frient_id;

    private String safety;

    private Long idcard;
    //区域id
    private BigDecimal qid;
	/** HGC--2020-03-02 */
	/** 绑定的手机号 */
	private String phonenumber;
	/** 手机号码异动时间 */
	private String phonetime;
	// 推荐码
	private String tuiji;
   
	public BigDecimal getQid() {
		return qid;
	}

	public void setQid(BigDecimal qid) {
		this.qid = qid;
	}

	public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username == null ? null : username.trim();
    }

    public String getUserpwd() {
        return userpwd;
    }

    public void setUserpwd(String userpwd) {
        this.userpwd = userpwd == null ? null : userpwd.trim();
    }

    public Short getActivity() {
        return activity;
    }

    public void setActivity(Short activity) {
        this.activity = activity;
    }

    public Long getVip() {
        return vip;
    }

    public void setVip(Long vip) {
        this.vip = vip;
    }


    public BigDecimal getUser_id() {
		return user_id;
	}

	public void setUser_id(BigDecimal user_id) {
		this.user_id = user_id;
	}

	public BigDecimal getFrient_id() {
		return frient_id;
	}

	public void setFrient_id(BigDecimal frient_id) {
		this.frient_id = frient_id;
	}

	public String getSafety() {
        return safety;
    }

    public void setSafety(String safety) {
        this.safety = safety == null ? null : safety.trim();
    }

    public Long getIdcard() {
        return idcard;
    }

    public void setIdcard(Long idcard) {
        this.idcard = idcard;
    }

	public String getPhonenumber() {
		return phonenumber;
	}

	public void setPhonenumber(String phonenumber) {
		this.phonenumber = phonenumber;
	}

	public String getPhonetime() {
		return phonetime;
	}

	public void setPhonetime(String phonetime) {
		this.phonetime = phonetime;
	}

	public String getTuiji() {
		return tuiji;
	}

	public void setTuiji(String tuiji) {
		this.tuiji = tuiji;
	}

}