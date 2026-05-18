package com.amap.api.services.nearby;

import com.amap.api.services.core.LatLonPoint;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class UploadInfo {

    /* renamed from: a, reason: collision with root package name */
    private int f3329a = 1;
    private String b;
    private LatLonPoint c;

    public int getCoordType() {
        return this.f3329a;
    }

    public LatLonPoint getPoint() {
        return this.c;
    }

    public String getUserID() {
        return this.b;
    }

    public void setCoordType(int i) {
        if (i == 0 || i == 1) {
            this.f3329a = i;
        } else {
            this.f3329a = 1;
        }
    }

    public void setPoint(LatLonPoint latLonPoint) {
        this.c = latLonPoint;
    }

    public void setUserID(String str) {
        this.b = str;
    }
}
