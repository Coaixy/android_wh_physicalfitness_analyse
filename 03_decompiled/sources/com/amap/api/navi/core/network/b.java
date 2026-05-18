package com.amap.api.navi.core.network;

import com.amap.api.col.p0003nsl.me;
import com.amap.api.col.p0003nsl.ot;
import com.amap.api.col.p0003nsl.oz;
import com.amap.api.col.p0003nsl.pa;
import com.amap.api.col.p0003nsl.pb;
import com.amap.api.navi.enums.NetWorkingProtocol;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static int f3251a = 20000;
    public static int b = 20000;
    public static NetWorkingProtocol c = NetWorkingProtocol.HTTP;

    public static pb a(boolean z, pa paVar) throws me {
        paVar.setHttpProtocol(c == NetWorkingProtocol.HTTPS ? pa.c.HTTPS : pa.c.HTTP);
        paVar.setSoTimeout(f3251a);
        if (z) {
            oz.b();
            return ot.a(paVar);
        }
        oz.b();
        return oz.e(paVar);
    }

    public static void a() {
        oz.d();
    }
}
