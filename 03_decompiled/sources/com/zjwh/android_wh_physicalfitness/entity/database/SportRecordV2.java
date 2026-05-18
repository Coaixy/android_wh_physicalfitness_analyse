package com.zjwh.android_wh_physicalfitness.entity.database;

import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.framework.common.ContainerUtils;
import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import java.util.List;
import org.xutils.DbManager;
import org.xutils.db.Selector;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.ex.DbException;

@Table(name = "sportRecordV2")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SportRecordV2 {

    @Column(name = "abnormal")
    private int abnormal;

    @Column(name = a.G0)
    private String address;

    @Column(name = "createTime")
    private long createTime;

    @Column(isId = true, name = "id")
    private int id;

    @Column(name = "isUpload")
    private boolean isUpload;

    @Column(name = "latitude")
    private double latitude;

    @Column(name = "limitStep")
    private int limitStep;

    @Column(name = "longitude")
    private double longitude;

    @Column(name = "maxRunTime")
    private int maxRunTime;

    @Column(name = bm.bw)
    private int policy = -1;

    @Column(name = MyKey.ROOM_ID)
    private int roomId;

    @Column(name = "runec")
    private String runec;

    @Column(name = "runef")
    private String runef;

    @Column(name = "runes")
    private String runes;

    @Column(name = "selDistance")
    private int selDistance;

    @Column(name = "selMinRunTime")
    private int selMinRunTime;

    @Column(name = WebViewActivity.SPORT_TYPE)
    private int sportType;

    @Column(name = "stopTime")
    private long stopTime;

    @Column(name = "timestamp")
    private long timestamp;

    @Column(name = "totalPauseTime")
    private long totalPauseTime;

    @Column(name = "totalStep")
    private int totalStep;

    @Column(name = "totalTime")
    private long totalTime;

    @Column(name = "uid")
    private int uid;

    @Column(name = "unid")
    private int unid;

    @Column(name = Constant.MAP_KEY_UUID)
    private String uuid;

    public int getAbnormal() {
        return this.abnormal;
    }

    public String getAddress() {
        return this.address;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public List<FivePoint> getFivePoint(DbManager db) throws DbException {
        return db.selector(FivePoint.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(this.timestamp)).orderBy("position", false).findAll();
    }

    public int getId() {
        return this.id;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public int getLimitStep() {
        return this.limitStep;
    }

    public List<MyLocation> getLocList(DbManager db) throws DbException {
        return db.selector(MyLocation.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(this.timestamp)).orderBy("id").findAll();
    }

    public MyLocation getLocation(DbManager db, Integer type, boolean desc) throws DbException {
        Selector where = db.selector(MyLocation.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(this.timestamp));
        if (type != null) {
            where.and(WhereBuilder.b("type", "!=", type));
        }
        where.orderBy("id", desc);
        return (MyLocation) where.findFirst();
    }

    public double getLongitude() {
        return this.longitude;
    }

    public int getMaxRunTime() {
        return this.maxRunTime;
    }

    public int getPolicy() {
        return this.policy;
    }

    public int getRoomId() {
        return this.roomId;
    }

    public String getRunec() {
        return this.runec;
    }

    public String getRunef() {
        return this.runef;
    }

    public String getRunes() {
        return this.runes;
    }

    public int getSelDistance() {
        return this.selDistance;
    }

    public int getSelMinRunTime() {
        return this.selMinRunTime;
    }

    public List<SpeedPerTenSec> getSpeeds(DbManager db) throws DbException {
        return db.selector(SpeedPerTenSec.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(this.timestamp)).orderBy("id").findAll();
    }

    public int getSportType() {
        return this.sportType;
    }

    public List<StepsPerTenSec> getSteps(DbManager db) throws DbException {
        return db.selector(StepsPerTenSec.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(this.timestamp)).orderBy("id").findAll();
    }

    public long getStopTime() {
        return this.stopTime;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public long getTotalPauseTime() {
        return this.totalPauseTime;
    }

    public int getTotalStep() {
        return this.totalStep;
    }

    public long getTotalTime() {
        return this.totalTime;
    }

    public int getUid() {
        return this.uid;
    }

    public int getUnid() {
        return this.unid;
    }

    public String getUuid() {
        return this.uuid;
    }

    public boolean isUpload() {
        return this.isUpload;
    }

    public void setAbnormal(int abnormal) {
        this.abnormal = abnormal;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setLimitStep(int limitStep) {
        this.limitStep = limitStep;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public void setMaxRunTime(int maxRunTime) {
        this.maxRunTime = maxRunTime;
    }

    public void setPolicy(int policy) {
        this.policy = policy;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public void setRunec(String runec) {
        this.runec = runec;
    }

    public void setRunef(String runef) {
        this.runef = runef;
    }

    public void setRunes(String runes) {
        this.runes = runes;
    }

    public void setSelDistance(int selDistance) {
        this.selDistance = selDistance;
    }

    public void setSelMinRunTime(int selMinRunTime) {
        this.selMinRunTime = selMinRunTime;
    }

    public void setSportType(int sportType) {
        this.sportType = sportType;
    }

    public void setStopTime(long stopTime) {
        this.stopTime = stopTime;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public void setTotalPauseTime(long totalPauseTime) {
        this.totalPauseTime = totalPauseTime;
    }

    public void setTotalStep(int totalStep) {
        this.totalStep = totalStep;
    }

    public void setTotalTime(long totalTime) {
        this.totalTime = totalTime;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUnid(int unid) {
        this.unid = unid;
    }

    public void setUpload(boolean upload) {
        this.isUpload = upload;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String toString() {
        return "SportRecordV2{id=" + this.id + ", isUpload=" + this.isUpload + ", createTime=" + this.createTime + ", stopTime=" + this.stopTime + ", totalPauseTime=" + this.totalPauseTime + ", selDistance=" + this.selDistance + ", sportType=" + this.sportType + ", uid=" + this.uid + ", timestamp=" + this.timestamp + ", roomId=" + this.roomId + ", abnormal=" + this.abnormal + ", unid=" + this.unid + ", uuid='" + this.uuid + "', runes='" + this.runes + "', runef='" + this.runef + "', runec='" + this.runec + "', policy=" + this.policy + ", selMinRunTime=" + this.selMinRunTime + ", maxRunTime=" + this.maxRunTime + ", limitStep=" + this.limitStep + ", totalStep=" + this.totalStep + ", totalTime=" + this.totalTime + ", address='" + this.address + "', latitude=" + this.latitude + ", longitude=" + this.longitude + '}';
    }
}
