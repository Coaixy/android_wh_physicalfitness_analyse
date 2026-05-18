package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.gj;
import com.xiaomi.push.gk;
import com.xiaomi.push.gq;
import com.xiaomi.push.hf;
import com.xiaomi.push.hq;
import java.text.SimpleDateFormat;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class az {

    /* renamed from: a, reason: collision with root package name */
    private static String f12377a;

    /* renamed from: a, reason: collision with other field name */
    private static SimpleDateFormat f998a;

    /* renamed from: a, reason: collision with other field name */
    private static AtomicLong f999a = new AtomicLong(0);

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        f998a = simpleDateFormat;
        f12377a = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
    }

    private static hf a(String str, String str2, gj gjVar) {
        return new hf("-1", false).d(str).b(str2).a(com.xiaomi.push.x.a(hq.a(gjVar))).c(gq.UploadTinyData.f569a);
    }

    public static synchronized String a() {
        String str;
        synchronized (az.class) {
            try {
                String format = f998a.format(Long.valueOf(System.currentTimeMillis()));
                if (!TextUtils.equals(f12377a, format)) {
                    f999a.set(0L);
                    f12377a = format;
                }
                str = format + "-" + f999a.incrementAndGet();
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList<com.xiaomi.push.hf> a(java.util.List<com.xiaomi.push.gk> r11, java.lang.String r12, java.lang.String r13, int r14) {
        /*
            r0 = 0
            if (r11 != 0) goto L9
            java.lang.String r11 = "requests can not be null in TinyDataHelper.transToThriftObj()."
        L5:
            com.xiaomi.channel.commonutils.logger.b.d(r11)
            return r0
        L9:
            int r1 = r11.size()
            if (r1 != 0) goto L12
            java.lang.String r11 = "requests.length is 0 in TinyDataHelper.transToThriftObj()."
            goto L5
        L12:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.xiaomi.push.gj r2 = new com.xiaomi.push.gj
            r2.<init>()
            r3 = 0
            r4 = r3
            r5 = r4
        L1f:
            int r6 = r11.size()
            if (r4 >= r6) goto La5
            java.lang.Object r6 = r11.get(r4)
            com.xiaomi.push.gk r6 = (com.xiaomi.push.gk) r6
            if (r6 == 0) goto La1
            java.util.Map r7 = r6.m546a()
            if (r7 == 0) goto L6c
            java.util.Map r7 = r6.m546a()
            java.lang.String r8 = "item_size"
            boolean r7 = r7.containsKey(r8)
            if (r7 == 0) goto L6c
            java.util.Map r7 = r6.m546a()
            java.lang.Object r7 = r7.get(r8)
            java.lang.String r7 = (java.lang.String) r7
            boolean r9 = android.text.TextUtils.isEmpty(r7)
            if (r9 != 0) goto L54
            int r7 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.Exception -> L54
            goto L55
        L54:
            r7 = r3
        L55:
            java.util.Map r9 = r6.m546a()
            int r9 = r9.size()
            r10 = 1
            if (r9 != r10) goto L64
            r6.a(r0)
            goto L6d
        L64:
            java.util.Map r9 = r6.m546a()
            r9.remove(r8)
            goto L6d
        L6c:
            r7 = r3
        L6d:
            if (r7 > 0) goto L74
            byte[] r7 = com.xiaomi.push.hq.a(r6)
            int r7 = r7.length
        L74:
            if (r7 <= r14) goto L8c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "TinyData is too big, ignore upload request item:"
            r7.<init>(r8)
            java.lang.String r6 = r6.d()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.xiaomi.channel.commonutils.logger.b.d(r6)
            goto La1
        L8c:
            int r8 = r5 + r7
            if (r8 <= r14) goto L9d
            com.xiaomi.push.hf r2 = a(r12, r13, r2)
            r1.add(r2)
            com.xiaomi.push.gj r2 = new com.xiaomi.push.gj
            r2.<init>()
            r5 = r3
        L9d:
            r2.a(r6)
            int r5 = r5 + r7
        La1:
            int r4 = r4 + 1
            goto L1f
        La5:
            int r11 = r2.a()
            if (r11 == 0) goto Lb2
            com.xiaomi.push.hf r11 = a(r12, r13, r2)
            r1.add(r11)
        Lb2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.az.a(java.util.List, java.lang.String, java.lang.String, int):java.util.ArrayList");
    }

    public static void a(Context context, String str, String str2, long j, String str3) {
        gk gkVar = new gk();
        gkVar.d(str);
        gkVar.c(str2);
        gkVar.a(j);
        gkVar.b(str3);
        gkVar.a("push_sdk_channel");
        gkVar.g(context.getPackageName());
        gkVar.e(context.getPackageName());
        gkVar.a(true);
        gkVar.b(System.currentTimeMillis());
        gkVar.f(a());
        ba.a(context, gkVar);
    }

    public static boolean a(gk gkVar, boolean z) {
        String str;
        if (gkVar == null) {
            str = "item is null, verfiy ClientUploadDataItem failed.";
        } else if (!z && TextUtils.isEmpty(gkVar.f541a)) {
            str = "item.channel is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (TextUtils.isEmpty(gkVar.f548d)) {
            str = "item.category is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (TextUtils.isEmpty(gkVar.f547c)) {
            str = "item.name is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (!com.xiaomi.push.bc.m260a(gkVar.f548d)) {
            str = "item.category can only contain ascii char, verfiy ClientUploadDataItem failed.";
        } else if (com.xiaomi.push.bc.m260a(gkVar.f547c)) {
            String str2 = gkVar.f546b;
            if (str2 == null || str2.length() <= 30720) {
                return false;
            }
            str = "item.data is too large(" + gkVar.f546b.length() + "), max size for data is 30720 , verfiy ClientUploadDataItem failed.";
        } else {
            str = "item.name can only contain ascii char, verfiy ClientUploadDataItem failed.";
        }
        com.xiaomi.channel.commonutils.logger.b.m131a(str);
        return true;
    }

    public static boolean a(String str) {
        return !com.xiaomi.push.s.m724b() || Constants.HYBRID_PACKAGE_NAME.equals(str);
    }
}
