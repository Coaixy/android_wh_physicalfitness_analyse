package com.autonavi.aps.amapapi.trans;

import android.text.TextUtils;
import com.amap.api.col.p0003nsl.mm;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class b extends mm {

    /* renamed from: a, reason: collision with root package name */
    Map<String, String> f3486a = null;
    Map<String, String> b = null;
    String c = "";
    byte[] d = null;
    private String e = null;

    public final void a(Map<String, String> map) {
        this.f3486a = map;
    }

    public final void b(Map<String, String> map) {
        this.b = map;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final byte[] getEntityBytes() {
        return this.d;
    }

    @Override // com.amap.api.col.p0003nsl.mm, com.amap.api.col.p0003nsl.pa
    public final String getIPV6URL() {
        return !TextUtils.isEmpty(this.e) ? this.e : super.getIPV6URL();
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getParams() {
        return this.b;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getRequestHead() {
        return this.f3486a;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return this.c;
    }

    public final void a(String str) {
        this.c = str;
    }

    public final void b(String str) {
        this.e = str;
    }

    public final void a(byte[] bArr) {
        this.d = bArr;
    }
}
