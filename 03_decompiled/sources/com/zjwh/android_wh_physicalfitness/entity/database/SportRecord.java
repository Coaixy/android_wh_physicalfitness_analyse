package com.zjwh.android_wh_physicalfitness.entity.database;

import androidx.annotation.Nullable;
import com.amap.api.navi.AmapRouteActivity;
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

@Table(name = "sport_record")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SportRecord {

    @Column(name = "abnormal")
    private int abnormal;

    @Column(name = a.G0)
    private String address;

    @Column(name = "createTime")
    private long createTime;

    @Column(name = "faceCheck")
    private int faceCheck;

    @Column(name = "freedomElectronicFence")
    private int freedomElectronicFence;

    @Nullable
    @Column(name = "geoFencesJson")
    private String geoFencesJson;

    @Column(name = "goalId")
    private Integer goalId;

    @Column(isId = true, name = "id")
    private int id;

    @Column(name = "isUpload")
    private boolean isUpload;

    @Column(name = bm.bw)
    private int policy = -1;

    @Column(name = MyKey.ROOM_ID)
    private int roomId;

    @Column(name = "runAreaId")
    private Integer runAreaId;

    @Column(name = "runFaceCheckConfigDTO")
    private String runFaceCheckConfigDTO;

    @Column(name = "selDistance")
    private int selDistance;

    @Column(name = "selMinRunTime")
    private int selMinRunTime;

    @Column(name = "speedBottom")
    private double speedBottom;

    @Column(name = "speedTop")
    private double speedTop;

    @Column(name = WebViewActivity.SPORT_TYPE)
    private int sportType;

    @Column(name = "startAlt")
    private double startAlt;

    @Column(name = "stepBottom")
    private double stepBottom;

    @Column(name = "stepTop")
    private double stepTop;

    @Column(name = "stopTime")
    private long stopTime;

    @Column(name = AmapRouteActivity.THEME_ID)
    private int themeId;

    @Column(name = "timeInterval")
    private int timeInterval;

    @Column(name = "timestamp")
    private long timestamp;

    @Column(name = "totalPauseTime")
    private long totalPauseTime;

    @Column(name = "uid")
    private int uid;

    @Column(name = "unauthorized")
    private int unauthorized;

    @Column(name = "unid")
    private int unid;

    @Column(name = "unqualifiedRate")
    private int unqualifiedRate;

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

    public int getFaceCheck() {
        return this.faceCheck;
    }

    public List<FivePoint> getFivePoint(DbManager db) throws DbException {
        return db.selector(FivePoint.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(this.timestamp)).orderBy("position", false).findAll();
    }

    public int getFreedomElectronicFence() {
        return this.freedomElectronicFence;
    }

    @Nullable
    public String getGeoFencesJson() {
        return this.geoFencesJson;
    }

    public Integer getGoalId() {
        return this.goalId;
    }

    public int getId() {
        return this.id;
    }

    public List<LapsBean> getLapsList(DbManager db) throws DbException {
        return db.selector(LapsBean.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(this.timestamp)).orderBy("id").findAll();
    }

    public List<MyLocation> getLocList(DbManager db) throws DbException {
        return db.selector(MyLocation.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(this.timestamp)).and(a.Q0, "!=", -999).orderBy("id").findAll();
    }

    public MyLocation getLocation(DbManager db, Integer type, boolean desc) throws DbException {
        Selector where = db.selector(MyLocation.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(this.timestamp));
        if (type != null) {
            where.and(WhereBuilder.b("type", "!=", type));
        }
        where.orderBy("id", desc);
        return (MyLocation) where.findFirst();
    }

    public int getPolicy() {
        return this.policy;
    }

    public int getRoomId() {
        return this.roomId;
    }

    public Integer getRunAreaId() {
        return this.runAreaId;
    }

    public String getRunFaceCheckConfigDTO() {
        return this.runFaceCheckConfigDTO;
    }

    public int getSelDistance() {
        return this.selDistance;
    }

    public int getSelMinRunTime() {
        return this.selMinRunTime;
    }

    public double getSpeedBottom() {
        return this.speedBottom;
    }

    public double getSpeedTop() {
        return this.speedTop;
    }

    public List<SpeedPerTenSec> getSpeeds(DbManager db) throws DbException {
        return db.selector(SpeedPerTenSec.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(this.timestamp)).orderBy("id").findAll();
    }

    public int getSportType() {
        return this.sportType;
    }

    public double getStartAlt() {
        return this.startAlt;
    }

    public double getStepBottom() {
        return this.stepBottom;
    }

    public double getStepTop() {
        return this.stepTop;
    }

    public List<StepsPerTenSec> getSteps(DbManager db) throws DbException {
        return db.selector(StepsPerTenSec.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(this.timestamp)).orderBy("id").findAll();
    }

    public long getStopTime() {
        return this.stopTime;
    }

    public int getThemeId() {
        return this.themeId;
    }

    public int getTimeInterval() {
        return this.timeInterval;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public long getTotalPauseTime() {
        return this.totalPauseTime;
    }

    public int getUid() {
        return this.uid;
    }

    public int getUnauthorized() {
        return this.unauthorized;
    }

    public int getUnid() {
        return this.unid;
    }

    public int getUnqualifiedRate() {
        return this.unqualifiedRate;
    }

    public String getUuid() {
        return this.uuid;
    }

    public boolean isOpenTimeInterval() {
        return this.timeInterval >= 10;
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

    public void setFaceCheck(int faceCheck) {
        this.faceCheck = faceCheck;
    }

    public void setFreedomElectronicFence(int freedomElectronicFence) {
        this.freedomElectronicFence = freedomElectronicFence;
    }

    public void setGeoFencesJson(@Nullable String geoFencesJson) {
        this.geoFencesJson = geoFencesJson;
    }

    public void setGoalId(Integer goalId) {
        this.goalId = goalId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPolicy(int policy) {
        this.policy = policy;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public void setRunAreaId(Integer runAreaId) {
        this.runAreaId = runAreaId;
    }

    public void setRunFaceCheckConfigDTO(String runFaceCheckConfigDTO) {
        this.runFaceCheckConfigDTO = runFaceCheckConfigDTO;
    }

    public void setSelDistance(int selDistance) {
        this.selDistance = selDistance;
    }

    public void setSelMinRunTime(int selMinRunTime) {
        this.selMinRunTime = selMinRunTime;
    }

    public void setSpeedBottom(double speedBottom) {
        this.speedBottom = speedBottom;
    }

    public void setSpeedTop(double speedTop) {
        this.speedTop = speedTop;
    }

    public void setSportType(int sportType) {
        this.sportType = sportType;
    }

    public void setStartAlt(double startAlt) {
        this.startAlt = startAlt;
    }

    public void setStepBottom(double stepBottom) {
        this.stepBottom = stepBottom;
    }

    public void setStepTop(double stepTop) {
        this.stepTop = stepTop;
    }

    public void setStopTime(long stopTime) {
        this.stopTime = stopTime;
    }

    public void setThemeId(int themeId) {
        this.themeId = themeId;
    }

    public void setTimeInterval(int timeInterval) {
        this.timeInterval = timeInterval;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public void setTotalPauseTime(long totalPauseTime) {
        this.totalPauseTime = totalPauseTime;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUnauthorized(int unauthorized) {
        this.unauthorized = unauthorized;
    }

    public void setUnid(int unid) {
        this.unid = unid;
    }

    public void setUnqualifiedRate(int unqualifiedRate) {
        this.unqualifiedRate = unqualifiedRate;
    }

    public void setUpload(boolean upload) {
        this.isUpload = upload;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String toString() {
        return "SportRecord{id=" + this.id + ", isUpload=" + this.isUpload + ", createTime=" + this.createTime + ", stopTime=" + this.stopTime + ", totalPauseTime=" + this.totalPauseTime + ", selDistance=" + this.selDistance + ", sportType=" + this.sportType + ", uid=" + this.uid + ", timestamp=" + this.timestamp + ", roomId=" + this.roomId + ", abnormal=" + this.abnormal + ", unid=" + this.unid + ", uuid='" + this.uuid + "', policy=" + this.policy + ", selMinRunTime=" + this.selMinRunTime + ", speedTop=" + this.speedTop + ", speedBottom=" + this.speedBottom + ", stepTop=" + this.stepTop + ", stepBottom=" + this.stepBottom + ", unqualifiedRate=" + this.unqualifiedRate + ", timeInterval=" + this.timeInterval + ", runAreaId=" + this.runAreaId + ", geoFencesJson='" + this.geoFencesJson + "', unauthorized=" + this.unauthorized + ", themeId=" + this.themeId + ", runFaceCheckConfigDTO='" + this.runFaceCheckConfigDTO + "', faceCheck=" + this.faceCheck + '}';
    }
}
