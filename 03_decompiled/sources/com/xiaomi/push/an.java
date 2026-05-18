package com.xiaomi.push;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class an {

    /* renamed from: a, reason: collision with root package name */
    static int f12049a;

    public static aj a(Context context) {
        if (j.m707a()) {
            f12049a = 1;
            return new am(context);
        }
        if (ai.a(context)) {
            f12049a = 2;
            return new ai(context);
        }
        if (ap.a(context)) {
            f12049a = 4;
            return new ap(context);
        }
        if (ar.a(context)) {
            f12049a = 5;
            return new ar(context);
        }
        if (al.a(context)) {
            f12049a = 3;
            return new ak(context);
        }
        f12049a = 0;
        return new aq();
    }
}
