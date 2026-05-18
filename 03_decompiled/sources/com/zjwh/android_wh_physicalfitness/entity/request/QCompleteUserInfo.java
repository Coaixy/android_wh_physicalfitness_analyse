package com.zjwh.android_wh_physicalfitness.entity.request;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class QCompleteUserInfo {
    private String campusId;
    private String campusName;
    private int classId;
    private String depart;
    private int departmentId;
    private int enrollmentYear;
    private int gender;
    private String gradeClass;
    private String name;
    private int type;
    private long unid;

    public QCompleteUserInfo() {
    }

    public String getCampusId() {
        return this.campusId;
    }

    public String getCampusName() {
        return this.campusName;
    }

    public String getDepart() {
        return this.depart;
    }

    public int getDepartmentId() {
        return this.departmentId;
    }

    public int getEnrollmentYear() {
        return this.enrollmentYear;
    }

    public int getGender() {
        return this.gender;
    }

    public String getGradeClass() {
        return this.gradeClass;
    }

    public String getName() {
        return this.name;
    }

    public int getType() {
        return this.type;
    }

    public long getUnid() {
        return this.unid;
    }

    public void setCampusId(String campusId) {
        this.campusId = campusId;
    }

    public void setCampusName(String campusName) {
        this.campusName = campusName;
    }

    public void setDepart(String depart) {
        this.depart = depart;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public void setEnrollmentYear(int enrollmentYear) {
        this.enrollmentYear = enrollmentYear;
    }

    public void setGender(int gender) {
        this.gender = gender;
    }

    public void setGradeClass(String gradeClass) {
        this.gradeClass = gradeClass;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUnid(long unid) {
        this.unid = unid;
    }

    public QCompleteUserInfo(long unid, String campusId, String name, String depart, String campusName, String gradeClass, int classId, int gender, int enrollmentYear, int departmentId, int type) {
        this.unid = unid;
        this.campusId = campusId;
        this.name = name;
        this.depart = depart;
        this.campusName = campusName;
        this.gradeClass = gradeClass;
        this.classId = classId;
        this.gender = gender;
        this.enrollmentYear = enrollmentYear;
        this.departmentId = departmentId;
        this.type = type;
    }
}
