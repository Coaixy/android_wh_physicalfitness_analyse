package com.amap.api.col.p0003nsl;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class nx {

    /* renamed from: a, reason: collision with root package name */
    private mr f3038a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static Map<String, nx> f3039a = new HashMap();
    }

    private nx(mr mrVar) {
        this.f3038a = mrVar;
    }

    public static nx a(mr mrVar) {
        if (a.f3039a.get(mrVar.a()) == null) {
            a.f3039a.put(mrVar.a(), new nx(mrVar));
        }
        return a.f3039a.get(mrVar.a());
    }

    public final boolean b(Context context) {
        try {
            return Boolean.parseBoolean(oa.a(context, this.f3038a, "scisf"));
        } catch (Throwable unused) {
            return true;
        }
    }

    public final void a(Context context, boolean z, boolean z2) {
        oa.a(context, this.f3038a, "sckey", String.valueOf(z));
        if (z) {
            oa.a(context, this.f3038a, "scisf", String.valueOf(z2));
        }
    }

    public final boolean a(Context context) {
        try {
            return Boolean.parseBoolean(oa.a(context, this.f3038a, "sckey"));
        } catch (Throwable unused) {
            return false;
        }
    }
}
