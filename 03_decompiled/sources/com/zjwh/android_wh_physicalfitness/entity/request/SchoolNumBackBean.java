package com.zjwh.android_wh_physicalfitness.entity.request;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SchoolNumBackBean {
    private String campus;
    private String campusId;
    private List<String> imageUrls;
    private String name;
    private String phone;
    private int unid;

    public SchoolNumBackBean() {
    }

    public String getCampus() {
        return this.campus;
    }

    public String getCampusId() {
        return this.campusId;
    }

    public List<String> getImageUrls() {
        return this.imageUrls;
    }

    public String getName() {
        return this.name;
    }

    public String getPhone() {
        return this.phone;
    }

    public int getUnid() {
        return this.unid;
    }

    public void setCampus(String campus) {
        this.campus = campus;
    }

    public void setCampusId(String campusId) {
        this.campusId = campusId;
    }

    public void setImageUrls(List<String> imageUrls) {
        this.imageUrls = imageUrls;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setUnid(int unid) {
        this.unid = unid;
    }

    public String toString() {
        return "SchoolNumBackBean{campus='" + this.campus + "', campusId='" + this.campusId + "', imageUrls=" + this.imageUrls + ", name='" + this.name + "', phone='" + this.phone + "', unid=" + this.unid + '}';
    }

    public SchoolNumBackBean(String campus, String campusId, List<String> imageUrls, String name, String phone, int unid) {
        this.campus = campus;
        this.campusId = campusId;
        this.imageUrls = imageUrls;
        this.name = name;
        this.phone = phone;
        this.unid = unid;
    }
}
