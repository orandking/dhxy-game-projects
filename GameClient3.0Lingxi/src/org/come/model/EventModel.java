package org.come.model;

/**
 * 每日活动model
 * 
 * @author Administrator
 * 
 */
public class EventModel {

	private int gId; // 表ID
	private int taskBigType; // 大类
	private String taskName; // 小类
	private int taskId; // 任务ID

	public int getgId() {
		return gId;
	}

	public void setgId(int gId) {
		this.gId = gId;
	}

	public int getTaskBigType() {
		return taskBigType;
	}

	public void setTaskBigType(int taskBigType) {
		this.taskBigType = taskBigType;
	}

	public String getTaskName() {
		return taskName;
	}

	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}

	public int getTaskId() {
		return taskId;
	}

	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}

}
