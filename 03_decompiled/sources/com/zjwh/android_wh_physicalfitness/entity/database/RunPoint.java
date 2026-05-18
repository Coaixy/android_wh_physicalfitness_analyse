package com.zjwh.android_wh_physicalfitness.entity.database;

import com.huawei.openalliance.ad.constant.br;
import com.igexin.sdk.PushConsts;
import com.tencent.open.SocialConstants;
import com.umeng.analytics.pro.f;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "runPoint")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RunPoint {

    @Column(name = SocialConstants.PARAM_APP_DESC)
    private String desc;

    @Column(name = br.f.h)
    private String endTime;

    @Column(name = "fromTime")
    private String fromTime;

    @Column(name = "isFixed")
    private boolean isFixed;

    @Column(name = f.C)
    private double lat;

    @Column(name = "lon")
    private double lon;

    @Column(autoGen = false, isId = true, name = PushConsts.KEY_SERVICE_PIT)
    private int pid;

    @Column(name = "runMode")
    private int runMode;

    @Column(name = "serialNum")
    private int serialNum;

    @Column(name = "unid")
    private int unid;

    @Column(name = "gLng")
    private double gLng = -1.0d;

    @Column(name = "gLat")
    private double gLat = -1.0d;

    public String getDesc() {
        return this.desc;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getFromTime() {
        return this.fromTime;
    }

    public boolean getIsFixed() {
        return this.isFixed;
    }

    public double getLat() {
        return this.lat;
    }

    public double getLon() {
        return this.lon;
    }

    public int getPid() {
        return this.pid;
    }

    public int getRunMode() {
        return this.runMode;
    }

    public int getSerialNum() {
        return this.serialNum;
    }

    public int getUnid() {
        return this.unid;
    }

    public double getgLat() {
        return this.gLat;
    }

    public double getgLng() {
        return this.gLng;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setFromTime(String fromTime) {
        this.fromTime = fromTime;
    }

    public void setIsFixed(boolean isFixed) {
        this.isFixed = isFixed;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public void setLon(double lon) {
        this.lon = lon;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public void setRunMode(int runMode) {
        this.runMode = runMode;
    }

    public void setSerialNum(int serialNum) {
        this.serialNum = serialNum;
    }

    public void setUnid(int unid) {
        this.unid = unid;
    }

    public void setgLat(double gLat) {
        this.gLat = gLat;
    }

    public void setgLng(double gLng) {
        this.gLng = gLng;
    }

    public String toString() {
        return "RunPoint{desc='" + this.desc + "', pid=" + this.pid + ", unid=" + this.unid + ", lon=" + this.lon + ", lat=" + this.lat + ", isFixed=" + this.isFixed + ", fromTime='" + this.fromTime + "', endTime='" + this.endTime + "', runMode=" + this.runMode + ", serialNum=" + this.serialNum + '}';
    }
}
