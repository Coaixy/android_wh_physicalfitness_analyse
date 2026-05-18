package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TbsVideoUtils {

    /* renamed from: a, reason: collision with root package name */
    private static t f10157a;

    private static void a(Context context) {
        synchronized (TbsVideoUtils.class) {
            try {
                if (f10157a == null) {
                    g.a(true).a(context, false, false);
                    v a2 = g.a(true).a();
                    DexLoader b = a2 != null ? a2.b() : null;
                    if (b != null) {
                        f10157a = new t(b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void deleteVideoCache(Context context, String str) {
        a(context);
        t tVar = f10157a;
        if (tVar != null) {
            tVar.a(context, str);
        }
    }

    public static String getCurWDPDecodeType(Context context) {
        a(context);
        t tVar = f10157a;
        return tVar != null ? tVar.a(context) : "";
    }
}
