package com.huawei.hms.support.api.client;

import android.os.Bundle;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class BundleResult {

    /* renamed from: a, reason: collision with root package name */
    private int f5687a;
    private Bundle b;

    public BundleResult(int i, Bundle bundle) {
        this.f5687a = i;
        this.b = bundle;
    }

    public int getResultCode() {
        return this.f5687a;
    }

    public Bundle getRspBody() {
        return this.b;
    }

    public void setResultCode(int i) {
        this.f5687a = i;
    }

    public void setRspBody(Bundle bundle) {
        this.b = bundle;
    }
}
