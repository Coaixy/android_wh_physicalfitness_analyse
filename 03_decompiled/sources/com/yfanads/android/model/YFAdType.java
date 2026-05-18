package com.yfanads.android.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public enum YFAdType {
    NONE(0),
    CUSTOM(-111),
    SPLASH(1),
    NATIV(2),
    INTR(3),
    BANNER(4),
    DRAW(5),
    FULL(6),
    REWARD(7),
    ROLL(8),
    MIXBANNER(9),
    TOPPUSH(10),
    SHOPMALL(11);

    private int type;

    YFAdType(int i) {
        setType(i);
    }

    public int getType() {
        return this.type;
    }

    public int getValue() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }
}
