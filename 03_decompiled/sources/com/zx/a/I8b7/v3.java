package com.zx.a.I8b7;

import android.os.Handler;
import android.os.Looper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class v3 {

    /* renamed from: a, reason: collision with root package name */
    public static final Handler f12720a = new Handler(Looper.getMainLooper());

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final v3 f12721a = new v3();
    }

    public boolean a() {
        return (x3.u == 1 && x3.v == 1 && x3.t == 1) || (x3.u == 0 && x3.t == 1);
    }

    public boolean b() {
        return x3.u == 1 && x3.v == -1 && x3.t == 1;
    }
}
