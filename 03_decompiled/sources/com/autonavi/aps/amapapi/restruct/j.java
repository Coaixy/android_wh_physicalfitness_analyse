package com.autonavi.aps.amapapi.restruct;

import android.net.wifi.WifiInfo;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private WifiInfo f3478a;
    private String b;
    private String c;
    private int d = -1;

    public j(WifiInfo wifiInfo) {
        this.f3478a = wifiInfo;
    }

    public final String a() {
        if (this.c == null) {
            this.c = h.a(this.f3478a);
        }
        return this.c;
    }

    public final String b() {
        if (this.b == null) {
            this.b = h.b(this.f3478a);
        }
        return this.b;
    }

    public final int c() {
        if (this.d == -1) {
            this.d = h.c(this.f3478a);
        }
        return this.d;
    }

    public final boolean d() {
        return (this.f3478a == null || TextUtils.isEmpty(b()) || !com.autonavi.aps.amapapi.utils.j.a(a())) ? false : true;
    }
}
