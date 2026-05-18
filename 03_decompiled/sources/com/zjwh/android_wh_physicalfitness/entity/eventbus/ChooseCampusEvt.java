package com.zjwh.android_wh_physicalfitness.entity.eventbus;

import com.zjwh.android_wh_physicalfitness.entity.MyDepartBean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ChooseCampusEvt {
    private MyDepartBean mCampusBean;

    public ChooseCampusEvt(MyDepartBean mCampusBean) {
        this.mCampusBean = mCampusBean;
    }

    public MyDepartBean getMyDepartBean() {
        return this.mCampusBean;
    }
}
