package com.zjwh.android_wh_physicalfitness.entity.homepage;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TodayRunnerModel {
    private List<String> avatarUrls;
    private int number;

    public List<String> getAvatarUrls() {
        return this.avatarUrls;
    }

    public int getNumber() {
        return this.number;
    }

    public void setAvatarUrls(List<String> avatarUrls) {
        this.avatarUrls = avatarUrls;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String toString() {
        return "TodayRunnerModel{number=" + this.number + ", avatarUrls=" + this.avatarUrls + '}';
    }
}
