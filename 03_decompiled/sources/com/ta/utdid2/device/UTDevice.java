package com.ta.utdid2.device;

import android.content.Context;
import com.ta.utdid2.a.a.g;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class UTDevice {
    private static String d(Context context) {
        a b = b.b(context);
        return (b == null || g.m120a(b.f())) ? "ffffffffffffffffffffffff" : b.f();
    }

    private static String e(Context context) {
        String h = c.a(context).h();
        return (h == null || g.m120a(h)) ? "ffffffffffffffffffffffff" : h;
    }

    @Deprecated
    public static String getUtdid(Context context) {
        return d(context);
    }

    @Deprecated
    public static String getUtdidForUpdate(Context context) {
        return e(context);
    }
}
