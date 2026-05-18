package com.zjwh.android_wh_physicalfitness.entity.database;

import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.util.List;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;
import org.xutils.ex.DbException;

@Table(name = "analysisState")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AnalysisStateDB {

    @Column(name = WebViewActivity.AVG_SPEED)
    private Double avgSpeed;

    @Column(name = "avgStep")
    private int avgStep;

    @Column(name = "distance")
    private Double distance;

    @Column(name = br.f.h)
    private long endTime;

    @Column(name = "flag")
    private long flag;

    @Column(isId = true, name = "id")
    private int id;

    @Column(name = "intervalStepModel")
    private int intervalStepModel;

    @Column(name = "originAvgStep")
    private int originAvgStep;

    @Column(name = "speedStandard")
    private int speedStandard;

    @Column(name = "startTime")
    private long startTime;

    @Column(name = CommonConstant.ReqAccessTokenParam.STATE_LABEL)
    private int state;

    public static List<AnalysisStateDB> getAnalysisList(long flag) throws DbException {
        return Utils.getDb().selector(AnalysisStateDB.class).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(flag)).orderBy("id", false).findAll();
    }

    public Double getAvgSpeed() {
        return this.avgSpeed;
    }

    public int getAvgStep() {
        return this.avgStep;
    }

    public Double getDistance() {
        return this.distance;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public long getFlag() {
        return this.flag;
    }

    public int getId() {
        return this.id;
    }

    public int getIntervalStepModel() {
        return this.intervalStepModel;
    }

    public int getOriginAvgStep() {
        return this.originAvgStep;
    }

    public int getSpeedStandard() {
        return this.speedStandard;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public int getState() {
        return this.state;
    }

    public boolean is131017() {
        return this.state == 131072;
    }

    public boolean is256() {
        return this.state == 256;
    }

    public boolean is512() {
        return this.state == 512;
    }

    public boolean is65536() {
        return this.state == 65536;
    }

    public boolean isSpeedInValid() {
        return this.state != 0;
    }

    public boolean isValid() {
        return this.state == 0;
    }

    public void setAvgSpeed(Double avgSpeed) {
        this.avgSpeed = avgSpeed;
    }

    public void setAvgStep(int avgStep) {
        this.avgStep = avgStep;
    }

    public void setDistance(Double distance) {
        this.distance = distance;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public void setFlag(long flag) {
        this.flag = flag;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIntervalStepModel(int intervalStepModel) {
        this.intervalStepModel = intervalStepModel;
    }

    public void setOriginAvgStep(int originAvgStep) {
        this.originAvgStep = originAvgStep;
    }

    public void setSpeedStandard(int speedStandard) {
        this.speedStandard = speedStandard;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void setState(int state) {
        this.state = state;
    }

    public String toString() {
        return "AnalysisStateDB{id=" + this.id + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", distance=" + this.distance + ", avgSpeed=" + this.avgSpeed + ", originAvgStep=" + this.originAvgStep + ", avgStep=" + this.avgStep + ", state=" + this.state + ", flag=" + this.flag + '}';
    }
}
