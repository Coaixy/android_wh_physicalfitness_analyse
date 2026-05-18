package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.g;
import com.xiaomi.push.ax;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class s {
    public static AbstractPushManager a(Context context, d dVar) {
        return b(context, dVar);
    }

    private static AbstractPushManager b(Context context, d dVar) {
        g.a a2 = g.a(dVar);
        if (a2 == null || TextUtils.isEmpty(a2.f11820a) || TextUtils.isEmpty(a2.b)) {
            return null;
        }
        return (AbstractPushManager) ax.a(a2.f11820a, a2.b, context);
    }
}
