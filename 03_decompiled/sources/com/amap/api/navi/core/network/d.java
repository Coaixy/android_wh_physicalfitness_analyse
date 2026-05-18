package com.amap.api.navi.core.network;

import com.amap.api.col.p0003nsl.pa;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class d extends pa {

    /* renamed from: a, reason: collision with root package name */
    private String f3252a;
    private byte[] b;
    private Map<String, String> c;
    private Map<String, String> d;

    public d(String str, byte[] bArr, Map<String, String> map, Map<String, String> map2) {
        this.f3252a = str;
        this.b = bArr;
        this.c = map;
        this.d = map2;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final byte[] getEntityBytes() {
        return this.b;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getParams() {
        return this.d;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getRequestHead() {
        return this.c;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return this.f3252a;
    }
}
