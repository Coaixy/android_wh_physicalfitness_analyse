package com.zjwh.android_wh_physicalfitness.entity;

import java.io.Serializable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class School implements Serializable {
    private String firstLetter;
    private String imgFileUrl;
    private String name;
    private int unid;

    public School() {
    }

    public String getFirstLetter() {
        return this.firstLetter;
    }

    public String getImgFileUrl() {
        return this.imgFileUrl;
    }

    public String getName() {
        return this.name;
    }

    public int getUnid() {
        return this.unid;
    }

    public void setFirstLetter(String firstLetter) {
        this.firstLetter = firstLetter;
    }

    public void setImgFileUrl(String imgFileUrl) {
        this.imgFileUrl = imgFileUrl;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUnid(int unid) {
        this.unid = unid;
    }

    public String toString() {
        return getName();
    }

    public School(String firstLetter) {
        this.firstLetter = firstLetter;
    }
}
