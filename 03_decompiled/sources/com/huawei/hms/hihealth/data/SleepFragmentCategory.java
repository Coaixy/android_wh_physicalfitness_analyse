package com.huawei.hms.hihealth.data;

@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public enum SleepFragmentCategory {
    SLEEP_LIGHT(1),
    SLEEP_DREAM(2),
    SLEEP_DEEP(3),
    SLEEP_AWAKE(4),
    SLEEP_NAP(5);

    private int value;

    SleepFragmentCategory(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
