package com.obs.services.model;

import com.obs.services.internal.Constants;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum RuleStatusEnum {
    ENABLED("Enabled"),
    DISABLED(Constants.DISABLED);

    private String code;

    RuleStatusEnum(String str) {
        this.code = str;
    }

    public static RuleStatusEnum getValueFromCode(String str) {
        for (RuleStatusEnum ruleStatusEnum : values()) {
            if (ruleStatusEnum.code.equals(str)) {
                return ruleStatusEnum;
            }
        }
        return null;
    }

    public String getCode() {
        return this.code;
    }
}
