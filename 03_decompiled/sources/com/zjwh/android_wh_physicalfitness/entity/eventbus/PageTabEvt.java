package com.zjwh.android_wh_physicalfitness.entity.eventbus;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class PageTabEvt {
    public static final int EVT_POS_COMMUNITY = 2;
    public static final int EVT_POS_NEWS = 3;
    public static final int EVT_POS_SPORT = 1;
    private int position;
    private int useType;

    public PageTabEvt(int position, int useType) {
        this.position = position;
        this.useType = useType;
    }

    public int getPosition() {
        return this.position;
    }

    public int getUseType() {
        return this.useType;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setUseType(int useType) {
        this.useType = useType;
    }
}
