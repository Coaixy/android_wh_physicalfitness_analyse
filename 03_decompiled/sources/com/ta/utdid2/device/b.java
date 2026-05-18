package com.ta.utdid2.device;

import android.content.Context;
import com.ta.utdid2.a.a.g;
import java.util.zip.Adler32;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static a f9854a;
    static final Object d = new Object();

    public static long a(a aVar) {
        if (aVar == null) {
            return 0L;
        }
        String format = String.format("%s%s%s%s%s", aVar.f(), aVar.getDeviceId(), Long.valueOf(aVar.a()), aVar.getImsi(), aVar.e());
        if (g.m120a(format)) {
            return 0L;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(format.getBytes());
        return adler32.getValue();
    }

    public static synchronized a b(Context context) {
        synchronized (b.class) {
            a aVar = f9854a;
            if (aVar != null) {
                return aVar;
            }
            if (context == null) {
                return null;
            }
            a a2 = a(context);
            f9854a = a2;
            return a2;
        }
    }

    private static a a(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (d) {
            try {
                String value = c.a(context).getValue();
                if (g.m120a(value)) {
                    return null;
                }
                if (value.endsWith("\n")) {
                    value = value.substring(0, value.length() - 1);
                }
                a aVar = new a();
                long currentTimeMillis = System.currentTimeMillis();
                String a2 = com.ta.utdid2.a.a.e.a(context);
                String c = com.ta.utdid2.a.a.e.c(context);
                aVar.d(a2);
                aVar.b(a2);
                aVar.b(currentTimeMillis);
                aVar.c(c);
                aVar.e(value);
                aVar.a(a(aVar));
                return aVar;
            } finally {
            }
        }
    }
}
