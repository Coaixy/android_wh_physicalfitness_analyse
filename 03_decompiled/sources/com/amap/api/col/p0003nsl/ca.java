package com.amap.api.col.p0003nsl;

import java.util.Hashtable;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ca extends dc {

    /* renamed from: a, reason: collision with root package name */
    private String f2505a;

    public ca(String str) {
        this.f2505a = str;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getIPV6URL() {
        return getURL();
    }

    @Override // com.amap.api.col.p0003nsl.dc, com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getParams() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getRequestHead() {
        Hashtable hashtable = new Hashtable(32);
        hashtable.put("User-Agent", "MAC=channel:amapapi");
        return hashtable;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return this.f2505a;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final boolean isSupportIPV6() {
        return false;
    }
}
