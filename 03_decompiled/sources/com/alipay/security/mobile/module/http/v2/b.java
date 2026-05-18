package com.alipay.security.mobile.module.http.v2;

import android.content.Context;
import com.alipay.security.mobile.module.http.model.c;
import com.alipay.security.mobile.module.http.model.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class b implements a {

    /* renamed from: a, reason: collision with root package name */
    private static a f2443a;
    private static com.alipay.security.mobile.module.http.a b;

    @Override // com.alipay.security.mobile.module.http.v2.a
    public c a(d dVar) {
        return com.alipay.security.mobile.module.http.model.b.a(b.a(com.alipay.security.mobile.module.http.model.b.a(dVar)));
    }

    public static a a(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (f2443a == null) {
            b = com.alipay.security.mobile.module.http.d.a(context, str);
            f2443a = new b();
        }
        return f2443a;
    }

    @Override // com.alipay.security.mobile.module.http.v2.a
    public boolean a(String str) {
        return b.a(str);
    }
}
