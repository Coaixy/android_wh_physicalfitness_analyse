package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.view.MimoWebViewActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class u6 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6901a = ijiami_1011.s.s.s.d(new byte[]{69, 82}, "0da619");

    public static boolean a(Context context, String str) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    m.d(f6901a, ijiami_1011.s.s.s.d(new byte[]{75, 68, 5, 74, 16, 54, 4, 7, 115, 83, 67, 15, 78, 89, 16, 65}, "80d8da"));
                    a(context, str, null, null, null, null);
                    return true;
                }
            } catch (Exception e) {
                m.b(f6901a, ijiami_1011.s.s.s.d(new byte[]{75, 89, 13, 69, 110, 1, 3, 36, 81, 68, 94, 16, 81, 69, Ascii.ESC}, "81b29d"), e);
            }
        }
        return false;
    }

    public static void a(Context context, String str, String str2, MimoAdInfo mimoAdInfo, String str3, m3 m3Var) {
        Intent intent = new Intent(context, (Class<?>) MimoWebViewActivity.class);
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra(ijiami_1011.s.s.s.d(new byte[]{9, 93, 5, 5, 108, 19, 19, 9}, "e2da3f"), str);
        }
        if (!TextUtils.isEmpty(str2) && mimoAdInfo != null) {
            z3.a(str2, mimoAdInfo);
            intent.putExtra(ijiami_1011.s.s.s.d(new byte[]{13, 80, 84, 86, 17, 12, 7, Ascii.FS, 123, 84}, "d418ee"), str2);
        }
        if (!TextUtils.isEmpty(str3) && m3Var != null) {
            a4 a2 = a4.a();
            a2.getClass();
            if (!TextUtils.isEmpty(str3)) {
                a2.f6545a.put(str3, m3Var);
            }
            intent.putExtra(ijiami_1011.s.s.s.d(new byte[]{87, 88, 70, 95, 14, 91, 0, 1, 123, 84}, "3711b4"), str3);
        }
        intent.putExtra(ijiami_1011.s.s.s.d(new byte[]{7, 92, 93, 83, 89, 84}, "d33503"), ijiami_1011.s.s.s.d(new byte[]{95, 89, 95, 91, 71, 0, 10, 58, 83, 84, 81, 3, 87, 84, 80, 85, 87, 15}, "20244d"));
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        context.startActivity(intent);
    }
}
