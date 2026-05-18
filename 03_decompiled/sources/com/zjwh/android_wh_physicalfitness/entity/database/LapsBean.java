package com.zjwh.android_wh_physicalfitness.entity.database;

import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "laps_data")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class LapsBean {

    @Column(name = "avg_cadence")
    private double avgCadence;

    @Column(name = "avg_pace")
    private double avgPace;

    @Column(name = "avg_stride")
    private double avgStride;

    @Column(name = "cumulative_duration")
    private long cumulativeDuration;

    @Column(name = "distance")
    private double distance;

    @Column(name = "duration")
    private long duration;

    @Column(name = "elevation_gain")
    private double elevationGain;

    @Column(name = "end_alt_abs")
    private double endAltAbs;

    @Column(name = "end_alt_rel")
    private double endAltRel;

    @Column(name = "flag")
    private Long flag;

    @Column(autoGen = true, isId = true, name = "id")
    private Long id;

    @Column(name = "is_full_lap")
    private boolean isFullLap;

    @Column(name = "lap_index")
    private int lapIndex;

    @Column(name = "step")
    private int step;

    public double getAvgCadence() {
        return this.avgCadence;
    }

    public double getAvgPace() {
        return this.avgPace;
    }

    public double getAvgStride() {
        return this.avgStride;
    }

    public long getCumulativeDuration() {
        return this.cumulativeDuration;
    }

    public double getDistance() {
        return this.distance;
    }

    public long getDuration() {
        return this.duration;
    }

    public double getElevationGain() {
        return this.elevationGain;
    }

    public double getEndAltAbs() {
        return this.endAltAbs;
    }

    public double getEndAltRel() {
        return this.endAltRel;
    }

    public Long getFlag() {
        return this.flag;
    }

    public Long getId() {
        return this.id;
    }

    public int getLapIndex() {
        return this.lapIndex;
    }

    public int getStep() {
        return this.step;
    }

    public boolean isFullLap() {
        return this.isFullLap;
    }

    public void setAvgCadence(double avgCadence) {
        this.avgCadence = avgCadence;
    }

    public void setAvgPace(double avgPace) {
        this.avgPace = avgPace;
    }

    public void setAvgStride(double avgStride) {
        this.avgStride = avgStride;
    }

    public void setCumulativeDuration(long cumulativeDuration) {
        this.cumulativeDuration = cumulativeDuration;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void setElevationGain(double elevationGain) {
        this.elevationGain = elevationGain;
    }

    public void setEndAltAbs(double endAltAbs) {
        this.endAltAbs = endAltAbs;
    }

    public void setEndAltRel(double endAltRel) {
        this.endAltRel = endAltRel;
    }

    public void setFlag(Long flag) {
        this.flag = flag;
    }

    public void setFullLap(boolean fullLap) {
        this.isFullLap = fullLap;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setLapIndex(int lapIndex) {
        this.lapIndex = lapIndex;
    }

    public void setStep(int step) {
        this.step = step;
    }

    public String toString() {
        return "LapsBean{id=" + this.id + ", flag=" + this.flag + ", lapIndex=" + this.lapIndex + ", distance=" + this.distance + ", duration=" + this.duration + ", cumulativeDuration=" + this.cumulativeDuration + ", avgPace=" + this.avgPace + ", avgCadence=" + this.avgCadence + ", avgStride=" + this.avgStride + ", endAltAbs=" + this.endAltAbs + ", endAltRel=" + this.endAltRel + ", elevationGain=" + this.elevationGain + ", isFullLap=" + this.isFullLap + '}';
    }
}
