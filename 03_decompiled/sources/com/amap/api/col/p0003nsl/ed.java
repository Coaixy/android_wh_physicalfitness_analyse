package com.amap.api.col.p0003nsl;

import android.util.Log;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ed implements eb {

    /* renamed from: a, reason: collision with root package name */
    private static Map<String, a> f2554a = new ConcurrentHashMap();

    public class a {

        /* renamed from: a, reason: collision with root package name */
        String f2555a;
        String b;
        int c;
        final AtomicInteger d = new AtomicInteger(0);

        public a(int i, String str, String str2) {
            this.f2555a = str;
            this.b = str2;
            this.c = i;
        }

        public final int a() {
            return this.d.incrementAndGet();
        }
    }

    private static String b(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        if (str == null) {
            str = "";
        }
        sb.append(str);
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        return sb.toString();
    }

    private static void c(int i, String str, String str2) {
        if (i == 0) {
            return;
        }
        Log.e("linklog", str + PPSLabelView.Code + str2);
    }

    @Override // com.amap.api.col.p0003nsl.eb
    public final void a(int i, String str, String str2) {
        try {
            String b = b(i, str, str2);
            a aVar = f2554a.get(b);
            if (aVar == null) {
                aVar = new a(i, str, str2);
                f2554a.put(b, aVar);
            }
            if (aVar.a() > 100) {
                a(aVar.c, aVar.f2555a, aVar.b, aVar.d.get());
                f2554a.remove(b);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.amap.api.col.p0003nsl.eb
    public final void a() {
        try {
            Iterator<Map.Entry<String, a>> it = f2554a.entrySet().iterator();
            while (it.hasNext()) {
                a value = it.next().getValue();
                if (value != null) {
                    a(value.c, value.f2555a, value.b, value.d.get());
                }
            }
            f2554a.clear();
            nc.a(dy.a()).a();
        } catch (Throwable unused) {
        }
    }

    private static void a(int i, String str, String str2, int i2) {
        if (i == 0) {
            nc.a(dy.a()).a(nb.a(str, str2 + " counter " + i2));
        } else {
            nc.a(dy.a()).a(nb.a(str, str2 + " counter " + i2));
        }
        if (dz.b) {
            c(i, str, str2 + " counter " + i2);
        }
    }
}
