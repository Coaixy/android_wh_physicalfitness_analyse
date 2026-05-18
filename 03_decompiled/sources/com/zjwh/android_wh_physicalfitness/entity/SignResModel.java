package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SignResModel implements Comparable<SignResModel> {
    public String campusId;
    public String name;
    public int status;
    public int uid;

    public SignResModel(int uid, String name, String campusId, int status) {
        this.uid = uid;
        this.name = name;
        this.campusId = campusId;
        this.status = status;
    }

    public String toString() {
        return "SignResModel{uid=" + this.uid + ", name='" + this.name + "', campusId='" + this.campusId + "', status=" + this.status + '}';
    }

    @Override // java.lang.Comparable
    public int compareTo(SignResModel another) {
        return this.campusId.compareTo(another.campusId);
    }

    public SignResModel() {
    }
}
