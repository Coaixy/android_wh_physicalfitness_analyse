package com.vivo.push.g;

import android.content.Context;
import com.vivo.push.util.ContextDelegate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class b {
    private static volatile b c;

    /* renamed from: a, reason: collision with root package name */
    private a f11650a;
    private Context b;

    private b() {
    }

    public final synchronized a a(Context context) {
        try {
            a aVar = this.f11650a;
            if (aVar != null) {
                return aVar;
            }
            if (context == null) {
                return null;
            }
            if (aVar == null) {
                Context context2 = ContextDelegate.getContext(context.getApplicationContext());
                this.b = context2;
                this.f11650a = new c(context2);
            }
            return this.f11650a;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized b a() {
        b bVar;
        synchronized (b.class) {
            try {
                if (c == null) {
                    c = new b();
                }
                bVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }
}
