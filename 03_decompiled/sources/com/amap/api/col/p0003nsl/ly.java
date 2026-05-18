package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.efs.sdk.base.Constants;
import com.igexin.push.g.s;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class ly<T, V> extends lx<T, V> {
    public ly(Context context, T t) {
        super(context, t);
    }

    @Override // com.amap.api.col.p0003nsl.lx
    public abstract V a(String str) throws lw;

    @Override // com.amap.api.col.p0003nsl.lx
    public abstract String c();

    @Override // com.amap.api.col.p0003nsl.pa
    public byte[] getEntityBytes() {
        try {
            return c().getBytes(s.b);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.col.p0003nsl.dc, com.amap.api.col.p0003nsl.pa
    public Map<String, String> getParams() {
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.lx, com.amap.api.col.p0003nsl.pa
    public Map<String, String> getRequestHead() {
        HashMap hashMap = new HashMap(16);
        hashMap.put("Content-Type", " application/json");
        hashMap.put("Accept-Encoding", Constants.CP_GZIP);
        hashMap.put("User-Agent", "AMAP SDK Android Trace 10.0.700");
        hashMap.put("x-INFO", mi.b(((lx) this).c));
        hashMap.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", "10.0.700", "trace"));
        hashMap.put("logversion", "2.1");
        return hashMap;
    }
}
