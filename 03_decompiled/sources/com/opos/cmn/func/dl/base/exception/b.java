package com.opos.cmn.func.dl.base.exception;

import android.content.Context;
import com.opos.cmn.func.dl.base.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static volatile b f7464a;
    private static Context b;

    private b(Context context) {
        b = context;
    }

    public static b a(Context context) {
        if (f7464a == null) {
            synchronized (b.class) {
                try {
                    if (f7464a == null) {
                        f7464a = new b(context);
                    }
                } finally {
                }
            }
        }
        return f7464a;
    }

    public void a(String str, int i, String str2, long j, e eVar) {
    }
}
