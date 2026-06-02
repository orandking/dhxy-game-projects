package com.tool.ModerateTask;
import com.alibaba.fastjson.annotation.JSONField;
import com.tool.time.TimerUtil;

/**
 * 任务指引
 */
public class TaskGuide {
//{"2302":{"taskID":2302,"mapID":"1208","targetName":"新手历练","x":"900","y":"340","npcID":"300006"}}
    @JSONField(name = "任务id")
    private int taskID;
    @JSONField(name = "地图id")
    private String mapID;
    @JSONField(name = "指引目标名称")
    private String targetName;
    @JSONField(name = "坐标x")
    private String x;
    @JSONField(name = "坐标Y")
    private String y;
    @JSONField(name = "npcId")
    private String npcID;
    @JSONField(name = "等级限制")
    private  String level;
    @JSONField(name = "分类")
    private String classify;
    @JSONField(name = "任务名称")
    private String taskName;
    @JSONField(name = "任务setId")
    private int taskSetId;
    @JSONField(name = "描述")
    private  String text;
    @JSONField(name = "开放日期")
    private  String openTime;
    @JSONField(name = "种族 null 无限制, 仙族,人族,鬼族,魔族,龙族")
    private  String raceName;
    @JSONField(name = "是否显示指引,0 不显示,1显示")
    private  int isZhiyin;

    public int getIsZhiyin() {
        return isZhiyin;
    }

    public void setIsZhiyin(int isZhiyin) {
        this.isZhiyin = isZhiyin;
    }
    public String getRaceName() {
        return raceName;
    }

    public void setRaceName(String raceName) {
        this.raceName = raceName;
    }

    public String getOpenTime() {
        return openTime;
    }

    public void setOpenTime(String openTime) {
        this.openTime = openTime;
    }
    public String getClassify() {
        return classify;
    }

    public void setClassify(String classify) {
        this.classify = classify;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public int getTaskSetId() {
        return taskSetId;
    }

    public void setTaskSetId(int taskSetId) {
        this.taskSetId = taskSetId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }


    public int getTaskID() {
        return taskID;
    }

    public void setTaskID(int taskID) {
        this.taskID = taskID;
    }

    public String getMapID() {
        return mapID;
    }

    public void setMapID(String mapID) {
        this.mapID = mapID;
    }

    public String getTargetName() {
        return targetName;
    }

    public void setTargetName(String targetName) {
        this.targetName = targetName;
    }

    public String getX() {
        return x;
    }

    public void setX(String x) {
        this.x = x;
    }

    public String getY() {
        return y;
    }

    public void setY(String y) {
        this.y = y;
    }

    public String getNpcID() {
        return npcID;
    }

    public void setNpcID(String npcID) {
        this.npcID = npcID;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

}