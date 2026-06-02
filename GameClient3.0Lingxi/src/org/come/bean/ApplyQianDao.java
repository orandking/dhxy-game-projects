package org.come.bean;

import org.come.entity.Goodstable;

import java.util.List;
import java.util.Map;

public class ApplyQianDao {
     private int type;
     private int dayri;
     private Map<Integer, List<Goodstable>>  choujianBean;
     private String Qiandaoday;
     private String chpujiangjihe;

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public int getDayri() {
        return dayri;
    }

    public void setDayri(int dayri) {
        this.dayri = dayri;
    }

    public Map<Integer, List<Goodstable>> getChoujianBean() {
        return choujianBean;
    }

    public void setChoujianBean(Map<Integer, List<Goodstable>> choujianBean) {
        this.choujianBean = choujianBean;
    }

    public String getQiandaoday() {
        return Qiandaoday;
    }

    public void setQiandaoday(String qiandaoday) {
        Qiandaoday = qiandaoday;
    }

    public String getChpujiangjihe() {
        return chpujiangjihe;
    }

    public void setChpujiangjihe(String chpujiangjihe) {
        this.chpujiangjihe = chpujiangjihe;
    }
}

