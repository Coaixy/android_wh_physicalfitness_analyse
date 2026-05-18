package com.zjwh.android_wh_physicalfitness.entity;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ClassInfoBean {
    private int rootUnid;
    private String schoolName;
    private String semesterName;
    private int semesterid;
    private List<StuClassResModel> studentAndClass;

    public int getRootUnid() {
        return this.rootUnid;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public String getSemesterName() {
        return this.semesterName;
    }

    public int getSemesterid() {
        return this.semesterid;
    }

    public List<StuClassResModel> getStudentAndClass() {
        return this.studentAndClass;
    }

    public void setRootUnid(int rootUnid) {
        this.rootUnid = rootUnid;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public void setSemesterName(String semesterName) {
        this.semesterName = semesterName;
    }

    public void setSemesterid(int semesterid) {
        this.semesterid = semesterid;
    }

    public void setStudentAndClass(List<StuClassResModel> studentAndClass) {
        this.studentAndClass = studentAndClass;
    }

    public String toString() {
        return "ClassInfoBean{rootUnid=" + this.rootUnid + ", schoolName='" + this.schoolName + "', semesterid=" + this.semesterid + ", semesterName='" + this.semesterName + "', studentAndClass=" + this.studentAndClass + '}';
    }
}
