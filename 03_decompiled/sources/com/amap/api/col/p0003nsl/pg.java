package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.kwad.sdk.collector.AppStatusRules;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class pg {

    /* renamed from: a, reason: collision with root package name */
    static WeakReference<pe> f3087a;

    public static void a(final String str, final Context context) {
        nv.d().submit(new Runnable() { // from class: com.amap.api.col.3nsl.pg.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (pg.class) {
                    try {
                        String a2 = mn.a(ms.a(str));
                        pe a3 = pl.a(pg.f3087a);
                        pl.a(context, a3, nt.j, 50, AppStatusRules.UploadConfig.DEFAULT_FILE_MAX_SIZE, "10");
                        if (a3.e == null) {
                            a3.e = new ol(new oo(new on()));
                        }
                        pf.a(a2, ms.a(" \"timestamp\":\"" + ms.a(System.currentTimeMillis(), "yyyyMMdd HH:mm:ss") + "\",\"details\":" + str), a3);
                    } finally {
                    }
                }
            }
        });
    }
}
