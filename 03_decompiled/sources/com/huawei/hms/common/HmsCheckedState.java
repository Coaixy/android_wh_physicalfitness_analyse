package com.huawei.hms.common;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public enum HmsCheckedState {
    UNCHECKED(0),
    NOT_NEED_UPDATE(1),
    NEED_UPDATE(2);


    /* renamed from: a, reason: collision with root package name */
    private final int f5484a;

    HmsCheckedState(int i) {
        this.f5484a = i;
    }

    public int getState() {
        return this.f5484a;
    }
}
