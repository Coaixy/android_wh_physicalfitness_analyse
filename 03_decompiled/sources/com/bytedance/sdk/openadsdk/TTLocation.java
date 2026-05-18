package com.bytedance.sdk.openadsdk;

import com.byazt.od.st;

@st(st = {0, 86, 87, 88, 2406})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTLocation implements LocationProvider {
    private double ix;
    private double st;

    public TTLocation(double d, double d2) {
        this.st = d;
        this.ix = d2;
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLatitude() {
        return this.st;
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLongitude() {
        return this.ix;
    }

    public void setLatitude(double d) {
        this.st = d;
    }

    public void setLongitude(double d) {
        this.ix = d;
    }
}
