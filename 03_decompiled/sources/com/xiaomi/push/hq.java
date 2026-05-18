package com.xiaomi.push;

import android.app.NotificationChannel;
import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.hx;
import com.xiaomi.push.ih;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hq {
    private static int a(Context context, String str, String str2) {
        com.xiaomi.push.service.af a2;
        NotificationChannel m765a;
        if (context == null || TextUtils.isEmpty(str) || (a2 = com.xiaomi.push.service.af.a(context, str)) == null || (m765a = a2.m765a(a2.m768a(str2))) == null) {
            return 0;
        }
        return m765a.getImportance() != 0 ? 32 : 64;
    }

    public static short a(Context context, hc hcVar) {
        gt m611a = hcVar.m611a();
        return m678a(context, hcVar.f696b, (m611a == null || m611a.m578a() == null) ? null : m611a.m578a().get("channel_id"));
    }

    public static short a(Context context, String str) {
        return m678a(context, str, (String) null);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static short m678a(Context context, String str, String str2) {
        return (short) (g.a(context, str, false).a() + (ae.b(context) ? 4 : 0) + (ae.a(context) ? 8 : 0) + (com.xiaomi.push.service.af.m763a(context) ? 16 : 0) + a(context, str, str2));
    }

    public static <T extends hr<T, ?>> void a(T t, byte[] bArr) {
        if (bArr == null) {
            throw new hv("the message byte is empty.");
        }
        new hu(new ih.a(true, true, bArr.length)).a(t, bArr);
    }

    public static <T extends hr<T, ?>> byte[] a(T t) {
        if (t == null) {
            return null;
        }
        try {
            return new hw(new hx.a()).a(t);
        } catch (hv e) {
            com.xiaomi.channel.commonutils.logger.b.a("convertThriftObjectToBytes catch TException.", e);
            return null;
        }
    }
}
