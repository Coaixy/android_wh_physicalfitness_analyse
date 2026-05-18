package com.zjwh.android_wh_physicalfitness.entity.eventbus;

import com.zjwh.android_wh_physicalfitness.entity.database.NearBySchoolBean;
import com.zjwh.android_wh_physicalfitness.entity.homepage.RunModeModel;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class GetCampusEvt {
    private NearBySchoolBean mNearBySchoolBean;
    private RunModeModel mRunModeModel;

    public GetCampusEvt() {
    }

    public NearBySchoolBean getNearBySchoolBean() {
        return this.mNearBySchoolBean;
    }

    public RunModeModel getRunModeModel() {
        return this.mRunModeModel;
    }

    public void setRunModeModel(RunModeModel mRunModeModel) {
        this.mRunModeModel = mRunModeModel;
    }

    public GetCampusEvt(NearBySchoolBean bean, RunModeModel modeModel) {
        this.mNearBySchoolBean = bean;
        this.mRunModeModel = modeModel;
    }
}
