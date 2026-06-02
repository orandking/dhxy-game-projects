package org.come.bean;

import java.math.BigDecimal;
import java.util.List;

import org.come.entity.TeamRole;

public class TeamBean {

	//队伍id
	private BigDecimal teamId;
	//队伍内的玩家
	private List<TeamRole> teams;
	private String eTeam;//招募队伍类型
	private String eTask;//招募活动类型	
	private String eMsg;//招募补充
	public boolean upTeamRole(TeamRole role,int type){
		if (type==0) {
			for (int i = 0,length=teams.size();i<length;i++) {
				TeamRole teamRole=teams.get(i);
				if (teamRole.getRoleId().compareTo(role.getRoleId())==0) {
					int os=teamRole.getState();
					teamRole.upTeamRole(role);
					return os!=teamRole.getState();
				}
			}
			teams.add(role);
			return true;
		}else if (type==1) {//删除
			for (int i = 0,length=teams.size();i<length;i++) {
				TeamRole teamRole=teams.get(i);
				if (teamRole.getRoleId().compareTo(role.getRoleId())==0) {
					teams.remove(i);
					return true;
				}
			}
			return false;
		}else if (type==2) {//跟换队长
			TeamRole captain=teams.get(0);
			TeamRole nCaptain=null;
			int index=-1;
			for (int i=1,length=teams.size();i<length;i++) {
				TeamRole teamRole=teams.get(i);
				if (teamRole.getRoleId().compareTo(role.getRoleId())==0) {
					index=i;
					nCaptain=teamRole;
					break;
				}
			}
			if (nCaptain!=null) {
				nCaptain.upTeamRole(role);
				captain.setState(0);
				teams.set(0,   nCaptain);
				teams.set(index,captain);
				return true;
			}
		}
		return false;
	}
	public BigDecimal getTeamId() {
		return teamId;
	}
	public void setTeamId(BigDecimal teamId) {
		this.teamId = teamId;
	}
	public List<TeamRole> getTeams() {
		return teams;
	}
	public void setTeams(List<TeamRole> teams) {
		this.teams = teams;
	}
	public String geteTeam() {
		return eTeam;
	}
	public void seteTeam(String eTeam) {
		this.eTeam = eTeam;
	}
	public String geteTask() {
		return eTask;
	}
	public void seteTask(String eTask) {
		this.eTask = eTask;
	}
	public String geteMsg() {
		return eMsg;
	}
	public void seteMsg(String eMsg) {
		this.eMsg = eMsg;
	}
}
