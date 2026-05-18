package com.huawei.hms.ads.jsb.inner.data;

import com.huawei.openalliance.ad.annotations.DataKeep;

@DataKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class DeviceInfo {
    private String i18n;
    private boolean isChina;
    private String language;

    public void Code(String str) {
        this.language = str;
    }

    public String I() {
        return this.i18n;
    }

    public String V() {
        return this.language;
    }

    public void Code(boolean z) {
        this.isChina = z;
    }

    public void V(String str) {
        this.i18n = str;
    }

    public boolean Code() {
        return this.isChina;
    }
}
