package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.text.SimpleDateFormat;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ca {

    /* renamed from: a, reason: collision with root package name */
    private static String f12098a;

    /* renamed from: a, reason: collision with other field name */
    private static SimpleDateFormat f217a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        f217a = simpleDateFormat;
        f12098a = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
    }

    public static gk a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        gk gkVar = new gk();
        gkVar.d("category_push_stat");
        gkVar.a("push_sdk_stat_channel");
        gkVar.a(1L);
        gkVar.b(str);
        gkVar.a(true);
        gkVar.b(System.currentTimeMillis());
        gkVar.g(bo.a(context).m274a());
        gkVar.e("com.xiaomi.xmsf");
        gkVar.f("");
        gkVar.c("push_stat");
        return gkVar;
    }
}
