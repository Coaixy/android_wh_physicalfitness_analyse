package com.zjwh.android_wh_physicalfitness.entity.database;

import java.util.List;
import org.xutils.DbManager;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;
import org.xutils.ex.DbException;

@Table(name = "nearby_school")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class NearBySchoolBean {

    @Column(name = "campusName")
    private String campusName;

    @Column(autoGen = true, isId = true, name = "id")
    private int id;

    @Column(name = "unid")
    private int unid;
    private int viewType = 2;

    public NearBySchoolBean() {
    }

    public String getCampusName() {
        return this.campusName;
    }

    public int getId() {
        return this.id;
    }

    public List<NearBySchoolBean> getLeftCampusInfo(DbManager db) throws DbException {
        return db.selector(NearBySchoolBean.class).limit(3).findAll();
    }

    public int getUnid() {
        return this.unid;
    }

    public int getViewType() {
        return this.viewType;
    }

    public void setCampusName(String campusName) {
        this.campusName = campusName;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUnid(int unid) {
        this.unid = unid;
    }

    public void setViewType(int viewType) {
        this.viewType = viewType;
    }

    public String toString() {
        return "NearBySchoolBean{id=" + this.id + ", unid=" + this.unid + ", campusName='" + this.campusName + "', viewType=" + this.viewType + '}';
    }

    public NearBySchoolBean(int unid, String campusName) {
        this.unid = unid;
        this.campusName = campusName;
    }
}
