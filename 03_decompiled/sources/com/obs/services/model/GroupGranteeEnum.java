package com.obs.services.model;

import com.obs.services.internal.Constants;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum GroupGranteeEnum {
    ALL_USERS,
    AUTHENTICATED_USERS,
    LOG_DELIVERY;

    public static GroupGranteeEnum getValueFromCode(String str) {
        if ("Everyone".equals(str) || Constants.ALL_USERS_URI.equals(str)) {
            return ALL_USERS;
        }
        if (Constants.AUTHENTICATED_USERS_URI.equals(str)) {
            return AUTHENTICATED_USERS;
        }
        if (Constants.LOG_DELIVERY_URI.equals(str)) {
            return LOG_DELIVERY;
        }
        return null;
    }

    public String getCode() {
        return name();
    }
}
