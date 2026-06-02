package org.come.model;

/** 伙伴 */
public class PalData {

    private int palId;// id
    private String name;// 名称
    private String skin;// 皮肤
    private int hp;// 基础hp
    private int mp;// 基础mp
    private int ap;// 基础ap
    private int sp;// 基础sp
    private String kx;// 抗性 抗性=初始抗性=每级添加
    private int[] jds;// 加点方案 H=1|M=1|A=1|S=1
    private String skill;// 法术 技能id|技能id
    private String xh;// 激活消耗 D15000 大话币15000 X15000 仙玉15000
    private String trait;// 特征

    public int getPalId() {
        return palId;
    }

    public void setPalId(int palId) {
        this.palId = palId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSkin() {
        return skin;
    }

    public void setSkin(String skin) {
        this.skin = skin;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMp() {
        return mp;
    }

    public void setMp(int mp) {
        this.mp = mp;
    }

    public int getAp() {
        return ap;
    }

    public void setAp(int ap) {
        this.ap = ap;
    }

    public int getSp() {
        return sp;
    }

    public void setSp(int sp) {
        this.sp = sp;
    }

    public String getKx() {
        return kx;
    }

    public void setKx(String kx) {
        this.kx = kx;
    }

    public int[] getJds() {
        return jds;
    }

    public void setJds(int[] jds) {
        this.jds = jds;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public String getXh() {
        return xh;
    }

    public void setXh(String xh) {
        this.xh = xh;
    }

    public String getTrait() {
        return trait;
    }

    public void setTrait(String trait) {
        this.trait = trait;
    }

}
