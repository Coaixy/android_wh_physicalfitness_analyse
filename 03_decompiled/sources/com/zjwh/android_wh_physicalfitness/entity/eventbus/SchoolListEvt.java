package com.zjwh.android_wh_physicalfitness.entity.eventbus;

import com.zjwh.android_wh_physicalfitness.entity.School;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SchoolListEvt {
    private ArrayList<School> schools;

    public SchoolListEvt(ArrayList<School> list) {
        this.schools = list;
    }

    public ArrayList<School> getList() {
        return this.schools;
    }
}
