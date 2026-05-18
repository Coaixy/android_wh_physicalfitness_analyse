package com.amap.api.navi.core.network;

import android.content.Context;
import com.amap.api.col.p0003nsl.mm;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class a extends mm {

    /* renamed from: a, reason: collision with root package name */
    private Context f3250a;
    private String b;
    private byte[] c;
    private Map<String, String> d;
    private Map<String, String> e;

    public a(Context context, String str, byte[] bArr, Map<String, String> map, Map<String, String> map2) {
        this.f3250a = context;
        this.b = str;
        this.c = bArr;
        this.d = map;
        this.e = map2;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final byte[] getEntityBytes() {
        return this.c;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getParams() {
        return this.e;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getRequestHead() {
        return this.d;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return this.b;
    }
}
