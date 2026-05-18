package com.zjwh.android_wh_physicalfitness.entity.rollcall;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RollCallRankInfoBean {
    private List<RollCallRankBean> list;
    private RollCallRankBean myself;

    public List<RollCallRankBean> getList() {
        return this.list;
    }

    public RollCallRankBean getMyself() {
        return this.myself;
    }

    public void setList(List<RollCallRankBean> list) {
        this.list = list;
    }

    public void setMyself(RollCallRankBean myself) {
        this.myself = myself;
    }

    public String toString() {
        return "RollCallRankInfoBean{myself=" + this.myself + ", list=" + this.list + '}';
    }
}
