package org.come.bean;

import org.come.model.ActiveAward;
import org.come.model.ActiveBase;

/**
 * @author HGC<br>
 * @time 2020年3月2日 下午1:17:15<br>
 * @class 类名:AllActive<br>
 */
public class AllActive {
    private ActiveAward[] awards;// 活跃奖励
    private ActiveBase[] bases;// 获取活跃选项

    public ActiveAward[] getAwards() {
        return awards;
    }

    public void setAwards(ActiveAward[] awards) {
        this.awards = awards;
    }

    public ActiveBase[] getBases() {
        return bases;
    }

    public void setBases(ActiveBase[] bases) {
        this.bases = bases;
    }

}
