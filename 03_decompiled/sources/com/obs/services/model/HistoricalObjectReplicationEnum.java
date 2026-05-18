package com.obs.services.model;

import com.obs.services.internal.Constants;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum HistoricalObjectReplicationEnum {
    ENABLED("Enabled"),
    DISABLED(Constants.DISABLED);

    private String code;

    HistoricalObjectReplicationEnum(String str) {
        this.code = str;
    }

    public static HistoricalObjectReplicationEnum getValueFromCode(String str) {
        for (HistoricalObjectReplicationEnum historicalObjectReplicationEnum : values()) {
            if (historicalObjectReplicationEnum.code.equals(str)) {
                return historicalObjectReplicationEnum;
            }
        }
        return null;
    }

    public String getCode() {
        return this.code;
    }
}
