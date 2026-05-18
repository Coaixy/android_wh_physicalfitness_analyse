package com.amap.api.navi.enums;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public enum NetWorkingProtocol {
    HTTP(0),
    HTTPS(1);

    private int value;

    NetWorkingProtocol(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
