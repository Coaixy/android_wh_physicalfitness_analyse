package com.zjwh.android_wh_physicalfitness.entity.homepage;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SchoolInfoModel {
    private String name;
    private List<String> schoolPicUrls;

    public String getName() {
        return this.name;
    }

    public List<String> getSchoolPicUrls() {
        return this.schoolPicUrls;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSchoolPicUrls(List<String> schoolPicUrls) {
        this.schoolPicUrls = schoolPicUrls;
    }

    public String toString() {
        return "SchoolInfoModel{name='" + this.name + "', schoolPicUrls=" + this.schoolPicUrls + '}';
    }
}
