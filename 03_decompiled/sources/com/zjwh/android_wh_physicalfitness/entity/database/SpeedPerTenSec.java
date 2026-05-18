package com.zjwh.android_wh_physicalfitness.entity.database;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.br;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "speed_record")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SpeedPerTenSec {

    @Column(name = "beginTime")
    private long beginTime;

    @Column(name = "distance")
    private double distance;

    @Column(name = br.f.h)
    private long endTime;

    @Column(name = "flag")
    private long flag;

    @Column(autoGen = true, isId = true, name = "id")
    private int id;

    @Column(name = "queueNum")
    private int queueNum;

    @Column(name = CommonConstant.ReqAccessTokenParam.STATE_LABEL)
    private int state;

    public SpeedPerTenSec() {
    }

    public long getBeginTime() {
        return this.beginTime;
    }

    public double getDistance() {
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

    public int getQueueNum() {
        return this.queueNum;
    }

    public int getState() {
        return this.state;
    }

    public void setBeginTime(long beginTime) {
        this.beginTime = beginTime;
    }

    public void setDistance(double distance) {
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

    public void setQueueNum(int queueNum) {
        this.queueNum = queueNum;
    }

    public void setState(int state) {
        this.state = state;
    }

    public String toString() {
        return "SpeedPerTenSec{id=" + this.id + ", distance=" + this.distance + ", beginTime=" + this.beginTime + ", endTime=" + this.endTime + ", flag=" + this.flag + ", state=" + this.state + ", queueNum=" + this.queueNum + '}';
    }

    public SpeedPerTenSec(double distance, long beginTime, long endTime, long flag, int state, int queueNum) {
        this.distance = distance;
        this.beginTime = beginTime;
        this.endTime = endTime;
        this.flag = flag;
        this.state = state;
        this.queueNum = queueNum;
    }
}
