package com.zjwh.android_wh_physicalfitness.entity.database;

import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "homepage_info")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class HomePageInfoCache {

    @Column(name = "homepage_info")
    private String homepageInfoJson;

    @Column(autoGen = false, isId = true, name = "uid")
    private int uid;

    public HomePageInfoCache() {
    }

    public String getHomepageInfoJson() {
        return this.homepageInfoJson;
    }

    public int getUid() {
        return this.uid;
    }

    public void setHomepageInfoJson(String homepageInfoJson) {
        this.homepageInfoJson = homepageInfoJson;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public String toString() {
        return "HomePageInfoCache{uid=" + this.uid + ", homepageInfoJson='" + this.homepageInfoJson + "'}";
    }

    public HomePageInfoCache(int uid, String homepageInfoJson) {
        this.uid = uid;
        this.homepageInfoJson = homepageInfoJson;
    }
}
