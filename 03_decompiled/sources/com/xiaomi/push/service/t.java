package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import com.xiaomi.push.fj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class t {

    /* renamed from: a, reason: collision with other field name */
    private static final Map<String, byte[]> f1046a = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private static ArrayList<Pair<String, byte[]>> f12408a = new ArrayList<>();

    public static void a(Context context, int i, String str) {
        Map<String, byte[]> map = f1046a;
        synchronized (map) {
            try {
                for (String str2 : map.keySet()) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("notify registration error. ".concat(String.valueOf(str2)));
                    a(context, str2, f1046a.get(str2), i, str);
                }
                f1046a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(String str, byte[] bArr) {
        synchronized (f12408a) {
            try {
                f12408a.add(new Pair<>(str, bArr));
                if (f12408a.size() > 50) {
                    f12408a.remove(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(Context context, String str, byte[] bArr, int i, String str2) {
        Intent intent = new Intent("com.xiaomi.mipush.ERROR");
        intent.setPackage(str);
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mipush_error_code", i);
        intent.putExtra("mipush_error_msg", str2);
        context.sendBroadcast(intent, w.a(str));
    }

    public static void a(XMPushService xMPushService) {
        ArrayList<Pair<String, byte[]>> arrayList;
        try {
            synchronized (f12408a) {
                arrayList = f12408a;
                f12408a = new ArrayList<>();
            }
            boolean a2 = com.xiaomi.push.t.a();
            Iterator<Pair<String, byte[]>> it = arrayList.iterator();
            while (it.hasNext()) {
                Pair<String, byte[]> next = it.next();
                w.a(xMPushService, (String) next.first, (byte[]) next.second);
                if (!a2) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        } catch (fj e) {
            com.xiaomi.channel.commonutils.logger.b.d("meet error when process pending message. ".concat(String.valueOf(e)));
            xMPushService.a(10, e);
        }
    }

    public static void a(XMPushService xMPushService, boolean z) {
        try {
            Map<String, byte[]> map = f1046a;
            synchronized (map) {
                for (String str : map.keySet()) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("processing pending registration request. ".concat(String.valueOf(str)));
                    w.a(xMPushService, str, f1046a.get(str));
                    if (z && !com.xiaomi.push.t.a()) {
                        try {
                            Thread.sleep(200L);
                        } catch (Exception unused) {
                        }
                    }
                }
                f1046a.clear();
            }
        } catch (fj e) {
            com.xiaomi.channel.commonutils.logger.b.d("fail to deal with pending register request. ".concat(String.valueOf(e)));
            xMPushService.a(10, e);
        }
    }

    public static void a(String str, byte[] bArr) {
        Map<String, byte[]> map = f1046a;
        synchronized (map) {
            com.xiaomi.channel.commonutils.logger.b.m131a("pending registration request. ".concat(String.valueOf(str)));
            map.put(str, bArr);
        }
    }
}
