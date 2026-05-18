package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class oa {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap<String, String> f3044a = new HashMap<>();

    public static void a(Context context, mr mrVar, String str, String str2) {
        if (mrVar == null || TextUtils.isEmpty(mrVar.a())) {
            return;
        }
        String str3 = str + mrVar.a();
        f3044a.put(mrVar.a() + str, str2);
        if (context == null || TextUtils.isEmpty(str3) || TextUtils.isEmpty("d7afbc6a38848a6801f6e449f3ec8e53") || TextUtils.isEmpty(str2)) {
            return;
        }
        String g = ms.g(md.a(ms.a(str2)));
        SharedPreferences.Editor edit = context.getSharedPreferences("d7afbc6a38848a6801f6e449f3ec8e53", 0).edit();
        edit.putString(str3, g);
        edit.commit();
    }

    public static String a(Context context, mr mrVar, String str) {
        if (mrVar == null || TextUtils.isEmpty(mrVar.a())) {
            return null;
        }
        String str2 = f3044a.get(mrVar.a() + str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String str3 = str + mrVar.a();
        return (context == null || TextUtils.isEmpty(str3)) ? "" : ms.a(md.b(ms.d(context.getSharedPreferences("d7afbc6a38848a6801f6e449f3ec8e53", 0).getString(str3, ""))));
    }
}
