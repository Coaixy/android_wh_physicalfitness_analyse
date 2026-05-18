package com.zjwh.android_wh_physicalfitness.entity;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RunRuleModel {
    public static final String SP_RUN_RULE = "sp_run_rule";
    public static final String SP_RUN_RULE_EXERCISE = "sp_run_rule_exercise";
    public static final int timeInterval_minValue = 10;
    private boolean bluetoothVerify;
    private int dayGoal;
    private boolean endRunCalculate;
    private boolean endRunCalculateSingle;
    private boolean faceVerify;
    private int freedomElectronicFence;
    private boolean freedomRunCalculateSingle;
    private int intervalStepModel;
    private int maxRunTime;
    private int minDistance;
    private int minRunTime;
    private int minSteps;
    private int runningPauseTime;
    private int sequenceRule;
    private int sequenceStrength;
    private double speedBottom;
    private int speedStandard;
    private double speedTop;
    private int stepBottom;
    private int stepTop;
    private int timeInterval;
    private int unqualifiedRate;
    private long updateTime;
    private List<ValidTime> validTime;
    private int weekCountGoal;

    public int getDayGoal() {
        return this.dayGoal;
    }

    public boolean getEndRunCalculateSingle() {
        return this.endRunCalculateSingle;
    }

    public int getFreedomElectronicFence() {
        return this.freedomElectronicFence;
    }

    public boolean getFreedomRunCalculateSingle() {
        return this.freedomRunCalculateSingle;
    }

    public int getIntervalStepModel() {
        return this.intervalStepModel;
    }

    public int getMaxRunTime() {
        return this.maxRunTime;
    }

    public int getMinDistance() {
        return this.minDistance;
    }

    public int getMinRunTime() {
        return this.minRunTime;
    }

    public int getMinSteps() {
        return this.minSteps;
    }

    public int getRunningPauseTime() {
        return this.runningPauseTime;
    }

    public int getSequenceRule() {
        return this.sequenceRule;
    }

    public int getSequenceStrength() {
        return this.sequenceStrength;
    }

    public double getSpeedBottom() {
        return this.speedBottom;
    }

    public int getSpeedStandard() {
        return this.speedStandard;
    }

    public double getSpeedTop() {
        return this.speedTop;
    }

    public int getStepBottom() {
        return this.stepBottom;
    }

    public int getStepTop() {
        return this.stepTop;
    }

    public int getTimeInterval() {
        return this.timeInterval;
    }

    public int getUnqualifiedRate() {
        return this.unqualifiedRate;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public List<ValidTime> getValidTime() {
        return this.validTime;
    }

    public int getWeekCountGoal() {
        return this.weekCountGoal;
    }

    public boolean isBluetoothVerify() {
        return this.bluetoothVerify;
    }

    public boolean isEndRunCalculate() {
        return this.endRunCalculate;
    }

    public boolean isFaceVerify() {
        return this.faceVerify;
    }

    public boolean isOpenTimeInterval() {
        return this.timeInterval >= 10;
    }

    public void setBluetoothVerify(boolean bluetoothVerify) {
        this.bluetoothVerify = bluetoothVerify;
    }

    public void setDayGoal(int dayGoal) {
        this.dayGoal = dayGoal;
    }

    public void setEndRunCalculate(boolean endRunCalculate) {
        this.endRunCalculate = endRunCalculate;
    }

    public void setFaceVerify(boolean faceVerify) {
        this.faceVerify = faceVerify;
    }

    public void setFreedomElectronicFence(int freedomElectronicFence) {
        this.freedomElectronicFence = freedomElectronicFence;
    }

    public void setFreedomRunCalculateSingle(boolean freedomRunCalculateSingle) {
        this.freedomRunCalculateSingle = freedomRunCalculateSingle;
    }

    public void setIntervalStepModel(int intervalStepModel) {
        this.intervalStepModel = intervalStepModel;
    }

    public void setMaxRunTime(int maxRunTime) {
        this.maxRunTime = maxRunTime;
    }

    public void setMinDistance(int minDistance) {
        this.minDistance = minDistance;
    }

    public void setMinRunTime(int minRunTime) {
        this.minRunTime = minRunTime;
    }

    public void setMinSteps(int minSteps) {
        this.minSteps = minSteps;
    }

    public void setRunningPauseTime(int runningPauseTime) {
        this.runningPauseTime = runningPauseTime;
    }

    public void setSequenceRule(int sequenceRule) {
        this.sequenceRule = sequenceRule;
    }

    public void setSequenceStrength(int sequenceStrength) {
        this.sequenceStrength = sequenceStrength;
    }

    public void setSpeedBottom(double speedBottom) {
        this.speedBottom = speedBottom;
    }

    public void setSpeedStandard(int speedStandard) {
        this.speedStandard = speedStandard;
    }

    public void setSpeedTop(double speedTop) {
        this.speedTop = speedTop;
    }

    public void setStepBottom(int stepBottom) {
        this.stepBottom = stepBottom;
    }

    public void setStepTop(int stepTop) {
        this.stepTop = stepTop;
    }

    public void setTimeInterval(int timeInterval) {
        this.timeInterval = timeInterval;
    }

    public void setUnqualifiedRate(int unqualifiedRate) {
        this.unqualifiedRate = unqualifiedRate;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setValidTime(List<ValidTime> validTime) {
        this.validTime = validTime;
    }

    public void setWeekCountGoal(int weekCountGoal) {
        this.weekCountGoal = weekCountGoal;
    }

    public String toString() {
        return "RunRuleModel{dayGoal=" + this.dayGoal + ", minDistance=" + this.minDistance + ", minRunTime=" + this.minRunTime + ", stepTop=" + this.stepTop + ", stepBottom=" + this.stepBottom + ", timeInterval=" + this.timeInterval + ", weekCountGoal=" + this.weekCountGoal + ", updateTime=" + this.updateTime + ", speedTop=" + this.speedTop + ", speedBottom=" + this.speedBottom + ", bluetoothVerify=" + this.bluetoothVerify + ", faceVerify=" + this.faceVerify + ", endRunCalculate=" + this.endRunCalculate + ", validTime=" + this.validTime + ", maxRunTime=" + this.maxRunTime + ", minSteps=" + this.minSteps + ", sequenceStrength=" + this.sequenceStrength + ", runningPauseTime=" + this.runningPauseTime + "intervalStepModel=" + this.intervalStepModel + "speedStandard" + this.speedStandard + '}';
    }
}
