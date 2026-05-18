package com.amap.api.navi.core.network;

import android.content.Context;
import com.amap.api.col.p0003nsl.hx;
import com.amap.api.col.p0003nsl.ou;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class c extends ou {
    private String d;
    private byte[] e;
    private Context f;
    private Map<String, String> g;
    private Map<String, String> h;

    public c(Context context, String str, byte[] bArr, Map<String, String> map, Map<String, String> map2) {
        super(context, hx.a());
        this.f = context;
        this.d = str;
        this.e = bArr;
        this.h = map;
        this.g = map2;
    }

    @Override // com.amap.api.col.p0003nsl.ou
    public final byte[] c() {
        return this.e;
    }

    @Override // com.amap.api.col.p0003nsl.ou
    public final byte[] d() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.ou, com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getParams() {
        Map<String, String> map = this.g;
        return map != null ? map : super.getParams();
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getRequestHead() {
        return this.h;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return this.d;
    }
}
