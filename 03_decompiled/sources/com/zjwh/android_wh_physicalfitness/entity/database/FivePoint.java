package com.zjwh.android_wh_physicalfitness.entity.database;

import androidx.annotation.NonNull;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.umeng.analytics.pro.f;
import java.io.Serializable;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "five_point")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class FivePoint implements Serializable, Comparable<FivePoint> {

    @Column(name = "flag")
    private long flag;

    @Column(isId = true, name = "id")
    private int id;

    @Column(name = "isFixed")
    private int isFixed;

    @Column(name = "isPass")
    private boolean isPass;

    @Column(name = f.C)
    private double lat;

    @Column(name = "lon")
    private double lon;

    @Column(name = "pointName")
    private String pointName;

    @Column(name = CommonConstant.ReqAccessTokenParam.STATE_LABEL)
    private int state;

    @Column(name = "glon")
    private double glon = -1.0d;

    @Column(name = "glat")
    private double glat = -1.0d;

    @Column(name = "position")
    private int position = 999;

    public FivePoint() {
    }

    public long getFlag() {
        return this.flag;
    }

    public double getGlat() {
        return this.glat;
    }

    public double getGlon() {
        return this.glon;
    }

    public int getId() {
        return this.id;
    }

    public int getIsFixed() {
        return this.isFixed;
    }

    public boolean getIsPass() {
        return this.isPass;
    }

    public double getLat() {
        return this.lat;
    }

    public double getLon() {
        return this.lon;
    }

    public String getPointName() {
        return this.pointName;
    }

    public int getPosition() {
        return this.position;
    }

    public int getState() {
        return this.state;
    }

    public void setFlag(long flag) {
        this.flag = flag;
    }

    public void setGlat(double glat) {
        this.glat = glat;
    }

    public void setGlon(double glon) {
        this.glon = glon;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIsFixed(int isFixed) {
        this.isFixed = isFixed;
    }

    public void setIsPass(boolean isPass) {
        this.isPass = isPass;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public void setLon(double lon) {
        this.lon = lon;
    }

    public void setPointName(String pointName) {
        this.pointName = pointName;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setState(int state) {
        this.state = state;
    }

    public String toString() {
        return "FivePoint{id=" + this.id + ", lat=" + this.lat + ", lon=" + this.lon + ", gLat=" + this.glat + ", gLng=" + this.glon + ", isFixed=" + this.isFixed + ", isPass=" + this.isPass + ", flag=" + this.flag + ", pointName='" + this.pointName + "', position=" + this.position + ", state=" + this.state + '}';
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull FivePoint o) {
        return getPosition() - o.getPosition();
    }

    public FivePoint(double lat, double lon, int isFixed) {
        this.lat = lat;
        this.lon = lon;
        this.isFixed = isFixed;
    }
}
