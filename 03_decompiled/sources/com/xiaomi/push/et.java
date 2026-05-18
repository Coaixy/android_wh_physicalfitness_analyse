package com.xiaomi.push;

import android.util.Log;
import com.xiaomi.push.ew;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class et {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f12187a = Log.isLoggable("BCompressed", 3);

    public static byte[] a(es esVar, byte[] bArr) {
        try {
            byte[] a2 = ew.a.a(bArr);
            if (f12187a) {
                com.xiaomi.channel.commonutils.logger.b.m132a("BCompressed", "decompress " + bArr.length + " to " + a2.length + " for " + esVar);
                if (esVar.f434a == 1) {
                    com.xiaomi.channel.commonutils.logger.b.m132a("BCompressed", "decompress not support upStream");
                }
            }
            return a2;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m132a("BCompressed", "decompress error ".concat(String.valueOf(e)));
            return bArr;
        }
    }
}
