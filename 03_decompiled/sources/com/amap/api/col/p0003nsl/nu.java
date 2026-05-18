package com.amap.api.col.p0003nsl;

import com.amap.api.col.p0003nsl.pa;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class nu extends mm {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f3030a;
    private String b;

    public nu(byte[] bArr, String str) {
        this.b = "1";
        this.f3030a = (byte[]) bArr.clone();
        this.b = str;
        setDegradeAbility(pa.a.SINGLE);
        setHttpProtocol(pa.c.HTTP);
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final byte[] getEntityBytes() {
        return this.f3030a;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getParams() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getRequestHead() {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/zip");
        hashMap.put("Content-Length", String.valueOf(this.f3030a.length));
        return hashMap;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        String c = ms.c(ng.b);
        String str = this.b;
        byte[] a2 = ms.a(ng.f3013a);
        byte[] bArr = new byte[a2.length + 50];
        System.arraycopy(this.f3030a, 0, bArr, 0, 50);
        System.arraycopy(a2, 0, bArr, 50, a2.length);
        return String.format(c, "1", str, "1", "open", mn.a(bArr));
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final boolean isHostToIP() {
        return false;
    }
}
