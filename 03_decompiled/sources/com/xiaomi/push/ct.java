package com.xiaomi.push;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ct {

    /* renamed from: com.xiaomi.push.ct$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12118a;

        static {
            int[] iArr = new int[gg.values().length];
            f12118a = iArr;
            try {
                iArr[gg.Registration.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12118a[gg.UnRegistration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12118a[gg.Subscription.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12118a[gg.UnSubscription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12118a[gg.SendMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12118a[gg.AckMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12118a[gg.SetConfig.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12118a[gg.ReportFeedback.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12118a[gg.MultiConnectionBroadcast.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12118a[gg.MultiConnectionResult.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f12118a[gg.Notification.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f12118a[gg.Command.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public static int a(Context context, int i) {
        int a2 = ga.a(context);
        if (-1 == a2) {
            return -1;
        }
        return (i * (a2 == 0 ? 13 : 11)) / 10;
    }

    public static int a(gg ggVar) {
        return dt.a(ggVar.a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        if (com.xiaomi.push.ee.a(r2) != (-1)) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        if (com.xiaomi.push.ee.a(r2) != (-1)) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(com.xiaomi.push.hr r2, com.xiaomi.push.gg r3) {
        /*
            int[] r0 = com.xiaomi.push.ct.AnonymousClass1.f12118a
            int r1 = r3.ordinal()
            r0 = r0[r1]
            r1 = -1
            switch(r0) {
                case 1: goto Lb2;
                case 2: goto Lb2;
                case 3: goto Lb2;
                case 4: goto Lb2;
                case 5: goto Lb2;
                case 6: goto Lb2;
                case 7: goto Lb2;
                case 8: goto Lb2;
                case 9: goto Lb2;
                case 10: goto Lb2;
                case 11: goto L53;
                case 12: goto Le;
                default: goto Lc;
            }
        Lc:
            goto Lba
        Le:
            int r3 = r3.a()
            int r3 = com.xiaomi.push.dt.a(r3)
            if (r2 == 0) goto L51
            boolean r0 = r2 instanceof com.xiaomi.push.hb     // Catch: java.lang.Exception -> L4c
            if (r0 == 0) goto L35
            com.xiaomi.push.hb r2 = (com.xiaomi.push.hb) r2     // Catch: java.lang.Exception -> L4c
            java.lang.String r2 = r2.b()     // Catch: java.lang.Exception -> L4c
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L4c
            if (r0 != 0) goto L51
            int r0 = com.xiaomi.push.ee.a(r2)     // Catch: java.lang.Exception -> L4c
            if (r0 == r1) goto L51
        L2e:
            int r2 = com.xiaomi.push.ee.a(r2)     // Catch: java.lang.Exception -> L4c
        L32:
            r1 = r2
            goto Lba
        L35:
            boolean r0 = r2 instanceof com.xiaomi.push.ha     // Catch: java.lang.Exception -> L4c
            if (r0 == 0) goto L51
            com.xiaomi.push.ha r2 = (com.xiaomi.push.ha) r2     // Catch: java.lang.Exception -> L4c
            java.lang.String r2 = r2.a()     // Catch: java.lang.Exception -> L4c
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L4c
            if (r0 != 0) goto L51
            int r0 = com.xiaomi.push.ee.a(r2)     // Catch: java.lang.Exception -> L4c
            if (r0 == r1) goto L51
            goto L2e
        L4c:
            java.lang.String r2 = "PERF_ERROR : parse Command type error"
            com.xiaomi.channel.commonutils.logger.b.d(r2)
        L51:
            r1 = r3
            goto Lba
        L53:
            int r3 = r3.a()
            int r3 = com.xiaomi.push.dt.a(r3)
            if (r2 == 0) goto L51
            boolean r0 = r2 instanceof com.xiaomi.push.gx     // Catch: java.lang.Exception -> Lab
            if (r0 == 0) goto L7e
            com.xiaomi.push.gx r2 = (com.xiaomi.push.gx) r2     // Catch: java.lang.Exception -> Lab
            java.lang.String r2 = r2.f654d     // Catch: java.lang.Exception -> Lab
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> Lab
            if (r0 != 0) goto L51
            com.xiaomi.push.gq r0 = com.xiaomi.push.dt.m439a(r2)     // Catch: java.lang.Exception -> Lab
            int r0 = com.xiaomi.push.dt.a(r0)     // Catch: java.lang.Exception -> Lab
            if (r0 == r1) goto L51
            com.xiaomi.push.gq r2 = com.xiaomi.push.dt.m439a(r2)     // Catch: java.lang.Exception -> Lab
            int r2 = com.xiaomi.push.dt.a(r2)     // Catch: java.lang.Exception -> Lab
            goto L32
        L7e:
            boolean r0 = r2 instanceof com.xiaomi.push.hf     // Catch: java.lang.Exception -> Lab
            if (r0 == 0) goto L51
            com.xiaomi.push.hf r2 = (com.xiaomi.push.hf) r2     // Catch: java.lang.Exception -> Lab
            java.lang.String r2 = r2.f713d     // Catch: java.lang.Exception -> Lab
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> Lab
            if (r0 != 0) goto L51
            com.xiaomi.push.gq r0 = com.xiaomi.push.dt.m439a(r2)     // Catch: java.lang.Exception -> Lab
            int r0 = com.xiaomi.push.dt.a(r0)     // Catch: java.lang.Exception -> Lab
            if (r0 == r1) goto L9e
            com.xiaomi.push.gq r0 = com.xiaomi.push.dt.m439a(r2)     // Catch: java.lang.Exception -> Lab
            int r3 = com.xiaomi.push.dt.a(r0)     // Catch: java.lang.Exception -> Lab
        L9e:
            com.xiaomi.push.gq r0 = com.xiaomi.push.gq.UploadTinyData     // Catch: java.lang.Exception -> Lab
            com.xiaomi.push.gq r2 = com.xiaomi.push.dt.m439a(r2)     // Catch: java.lang.Exception -> Lab
            boolean r2 = r0.equals(r2)     // Catch: java.lang.Exception -> Lab
            if (r2 == 0) goto L51
            goto Lba
        Lab:
            r1 = r3
            java.lang.String r2 = "PERF_ERROR : parse Notification type error"
            com.xiaomi.channel.commonutils.logger.b.d(r2)
            goto Lba
        Lb2:
            int r2 = r3.a()
            int r1 = com.xiaomi.push.dt.a(r2)
        Lba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.ct.a(com.xiaomi.push.hr, com.xiaomi.push.gg):int");
    }

    public static void a(String str, Context context, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        int a2 = a(context, i2);
        if (i != dt.a(gq.UploadTinyData)) {
            du.a(context.getApplicationContext()).a(str, i, 1L, a2);
        }
    }

    public static void a(String str, Context context, hc hcVar, int i) {
        gg a2;
        if (context == null || hcVar == null || (a2 = hcVar.a()) == null) {
            return;
        }
        int a3 = a(a2);
        if (i <= 0) {
            byte[] a4 = hq.a(hcVar);
            i = a4 != null ? a4.length : 0;
        }
        a(str, context, a3, i);
    }

    public static void a(String str, Context context, hr hrVar, gg ggVar, int i) {
        a(str, context, a(hrVar, ggVar), i);
    }

    public static void a(String str, Context context, byte[] bArr) {
        if (context == null || bArr == null || bArr.length <= 0) {
            return;
        }
        hc hcVar = new hc();
        try {
            hq.a(hcVar, bArr);
            a(str, context, hcVar, bArr.length);
        } catch (hv unused) {
            com.xiaomi.channel.commonutils.logger.b.m131a("fail to convert bytes to container");
        }
    }
}
