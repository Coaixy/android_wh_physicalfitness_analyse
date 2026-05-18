package com.amap.api.col.p0003nsl;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class cu extends lx<String, a> {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public byte[] f2517a;
        public int b = -1;
    }

    public cu(Context context, String str) {
        super(context, str);
        ((lx) this).d = "/map/styles";
    }

    @Override // com.amap.api.col.p0003nsl.lx
    public final /* bridge */ /* synthetic */ a a(String str) throws lw {
        return null;
    }

    public final void b(String str) {
        ((lx) this).d = str;
    }

    @Override // com.amap.api.col.p0003nsl.lx
    public final String c() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getIPV6URL() {
        return dy.a(getURL());
    }

    @Override // com.amap.api.col.p0003nsl.dc, com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getParams() {
        HashMap hashMap = new HashMap(16);
        hashMap.put("key", mf.f(((lx) this).c));
        hashMap.put("output", "bin");
        String a2 = mi.a();
        String a3 = mi.a(((lx) this).c, a2, ms.b(hashMap));
        hashMap.put("ts", a2);
        hashMap.put("scode", a3);
        return hashMap;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return ((lx) this).d;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final boolean isSupportIPV6() {
        return true;
    }

    private static a b(byte[] bArr) throws lw {
        a aVar = new a();
        aVar.f2517a = bArr;
        return aVar;
    }

    @Override // com.amap.api.col.p0003nsl.lx
    public final /* synthetic */ a a(byte[] bArr) throws lw {
        return b(bArr);
    }
}
