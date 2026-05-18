package com.amap.api.col.p0003nsl;

import com.amap.api.col.p0003nsl.pa;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class os extends pa {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f3061a;
    private Map<String, String> b;

    public os(byte[] bArr, Map<String, String> map) {
        this.f3061a = bArr;
        this.b = map;
        setDegradeAbility(pa.a.SINGLE);
        setHttpProtocol(pa.c.HTTPS);
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final byte[] getEntityBytes() {
        return this.f3061a;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getParams() {
        return this.b;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getRequestHead() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return "https://adiu.amap.com/ws/device/adius";
    }
}
