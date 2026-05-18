package com.zjwh.android_wh_physicalfitness.entity.database;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.br;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "steps_record")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class StepsPerTenSec {

    @Column(name = "avgDiff")
    private float avgDiff;

    @Column(name = "beginTime")
    private long beginTime;

    @Column(name = br.f.h)
    private long endTime;

    @Column(name = "flag")
    private long flag;

    @Column(autoGen = true, isId = true, name = "id")
    private int id;

    @Column(name = "maxDiff")
    private float maxDiff;

    @Column(name = "minDiff")
    private float minDiff;

    @Column(name = "queueNum")
    private int queueNum;

    @Column(name = CommonConstant.ReqAccessTokenParam.STATE_LABEL)
    private int state;

    @Column(name = "stepsNum")
    private int stepsNum;

    public StepsPerTenSec() {
    }

    public float getAvgDiff() {
        return this.avgDiff;
    }

    public long getBeginTime() {
        return this.beginTime;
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

    public float getMaxDiff() {
        return this.maxDiff;
    }

    public float getMinDiff() {
        return this.minDiff;
    }

    public int getQueueNum() {
        return this.queueNum;
    }

    public int getState() {
        return this.state;
    }

    public int getStepsNum() {
        return this.stepsNum;
    }

    public void setAvgDiff(float avgDiff) {
        this.avgDiff = avgDiff;
    }

    public void setBeginTime(long beginTime) {
        this.beginTime = beginTime;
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

    public void setMaxDiff(float maxDiff) {
        this.maxDiff = maxDiff;
    }

    public void setMinDiff(float minDiff) {
        this.minDiff = minDiff;
    }

    public void setQueueNum(int queueNum) {
        this.queueNum = queueNum;
    }

    public void setState(int state) {
        this.state = state;
    }

    public void setStepsNum(int stepsNum) {
        this.stepsNum = stepsNum;
    }

    public String toString() {
        return "StepsPerTenSec{id=" + this.id + ", stepsNum=" + this.stepsNum + ", beginTime=" + this.beginTime + ", endTime=" + this.endTime + ", flag=" + this.flag + ", maxDiff=" + this.maxDiff + ", minDiff=" + this.minDiff + ", avgDiff=" + this.avgDiff + ", state=" + this.state + ", queueNum=" + this.queueNum + '}';
    }

    public StepsPerTenSec(int stepsNum, long beginTime, long endTime, long flag, float maxDiff, float minDiff, float avgDiff, int state, int queueNum) {
        this.stepsNum = stepsNum;
        this.beginTime = beginTime;
        this.endTime = endTime;
        this.flag = flag;
        this.maxDiff = maxDiff;
        this.minDiff = minDiff;
        this.avgDiff = avgDiff;
        this.state = 0;
        this.queueNum = queueNum;
    }
}
