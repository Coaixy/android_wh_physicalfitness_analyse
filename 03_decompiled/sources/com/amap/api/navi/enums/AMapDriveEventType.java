package com.amap.api.navi.enums;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public enum AMapDriveEventType {
    EventType_None(0),
    EventType_LeftTurn(1),
    EventType_RightTurn(2),
    EventType_LeftLaneChange(3),
    EventType_RightLaneChange(4),
    EventType_Accelerate(5),
    EventType_Break(6);

    private int value;

    AMapDriveEventType(int i) {
        this.value = i;
    }

    public static AMapDriveEventType getEnum(int i) {
        return i == 0 ? EventType_None : 1 == i ? EventType_LeftTurn : 2 == i ? EventType_RightTurn : 3 == i ? EventType_LeftLaneChange : 4 == i ? EventType_RightLaneChange : 5 == i ? EventType_Accelerate : 6 == i ? EventType_Break : EventType_None;
    }

    public final int getValue() {
        return this.value;
    }
}
