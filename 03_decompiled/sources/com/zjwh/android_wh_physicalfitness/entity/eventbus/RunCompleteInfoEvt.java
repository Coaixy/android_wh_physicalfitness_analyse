package com.zjwh.android_wh_physicalfitness.entity.eventbus;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RunCompleteInfoEvt {
    private long rrid;

    public RunCompleteInfoEvt(long rrid) {
        this.rrid = rrid;
    }

    public long getRrid() {
        return this.rrid;
    }

    public void setRrid(long rrid) {
        this.rrid = rrid;
    }
}
