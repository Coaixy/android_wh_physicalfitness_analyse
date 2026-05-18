package com.zjwh.android_wh_physicalfitness.mvi.sport;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface IRunInfo {
    void runPause(boolean pause);

    void setAvgStep(long avgStep, int speedState);

    void setDistance(String distance);

    void setGps(int textRes, int imgRes);

    void setSpeed(String speed);

    void setSpeed(String speed, int speedState);

    void setTime(String time);
}
