package com.amap.api.navi.enums;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public enum MapStyle {
    AUTO(0),
    DAY(1),
    NIGHT(2),
    CUSTOM(3);

    private int value;

    MapStyle(int i) {
        this.value = i;
    }

    public static MapStyle getEnum(int i) {
        return i == 0 ? AUTO : 1 == i ? DAY : 2 == i ? NIGHT : 3 == i ? CUSTOM : DAY;
    }

    public final int getValue() {
        return this.value;
    }
}
