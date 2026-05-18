package com.huawei.hms.ads;

import com.alipay.sdk.widget.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public enum ku {
    BACK(d.l),
    FORWARD("forward"),
    SAVE_PAGE("savePage"),
    REFRESH(d.n),
    ADD_TO("addTo"),
    FIND_IN_PAGE("findInPage"),
    TRANSLATE("translate"),
    OPEN_IN_BROWSER("openInBrowser"),
    NONE("none");

    private String L;

    ku(String str) {
        this.L = str;
    }

    public String Code() {
        return this.L;
    }
}
