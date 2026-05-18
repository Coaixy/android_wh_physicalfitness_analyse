package com.zjwh.android_wh_physicalfitness.entity.eventbus;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ChooseClassEvt {
    private int classId;
    private String className;
    private int departId;
    private String department;

    public ChooseClassEvt() {
    }

    public int getClassId() {
        return this.classId;
    }

    public String getClassName() {
        return this.className;
    }

    public int getDepartId() {
        return this.departId;
    }

    public String getDepartment() {
        return this.department;
    }

    public ChooseClassEvt(int departId, String department, int classId, String className) {
        this.departId = departId;
        this.department = department;
        this.classId = classId;
        this.className = className;
    }
}
