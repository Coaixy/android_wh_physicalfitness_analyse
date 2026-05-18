package com.miui.zeus.mimo.sdk.click;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.b;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.CommonActionHandler;
import com.miui.zeus.mimo.sdk.click.RemoteInstallProxy;
import com.miui.zeus.mimo.sdk.f6;
import com.miui.zeus.mimo.sdk.i6;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.o8;
import com.miui.zeus.mimo.sdk.p3;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.q3;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.r6;
import com.miui.zeus.mimo.sdk.s3;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.w8;
import com.zjwh.android_wh_physicalfitness.common.BasePayActivity;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DeepLinkHandler extends p3 {
    public final Context b;
    public final r3 c;
    public final RemoteInstallProxy d = new RemoteInstallProxy(p8.a());

    public class a implements RemoteInstallProxy.b {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MimoAdInfo f6664a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ String c;

        public a(MimoAdInfo mimoAdInfo, boolean z, String str) {
            this.f6664a = mimoAdInfo;
            this.b = z;
            this.c = str;
        }

        @Override // com.miui.zeus.mimo.sdk.click.RemoteInstallProxy.b
        public void a(Exception exc) {
        }

        @Override // com.miui.zeus.mimo.sdk.click.RemoteInstallProxy.b
        public void a(boolean z) {
            DeepLinkHandler deepLinkHandler;
            AdEvent adEvent;
            MimoAdInfo mimoAdInfo;
            DeepLinkHandler deepLinkHandler2;
            AdEvent adEvent2;
            MimoAdInfo mimoAdInfo2;
            f6 a2;
            String d = s.d(new byte[]{115, 84, 1, Ascii.NAK, 40, 89, 15, 14, 122, 81, 89, 2, 91, 84, Ascii.SYN}, "71ded0");
            StringBuilder sb = new StringBuilder();
            sb.append(s.d(new byte[]{94, 89, 91, 7, 9, 92, 37, 0, 87, SignedBytes.MAX_POWER_OF_TWO, 91, 15, 88, 83, 99, 10, 4, 116, Ascii.DC2, 4, Ascii.DC2, 66, 82, Ascii.NAK, 67, 84, 65, 89, 69}, "685ce9"));
            sb.append(z ? s.d(new byte[]{67, 71, 2, 2, 4, 69, Ascii.DC2}, "02aaa6") : s.d(new byte[]{84, 5, 81, 13}, "2d8a64"));
            m.a(d, sb.toString());
            MimoAdInfo mimoAdInfo3 = this.f6664a;
            b.a(mimoAdInfo3.u, mimoAdInfo3.e0, z ? s.d(new byte[]{125, 116, 40, 112, 122, 116, 62, 40, 97, 113, 104, 53, 96, 118, 37, 113, 101, 98}, "55f461") : s.d(new byte[]{125, 34, 43, 33, 120, 112, 62, 40, 97, 113, 104, 32, 116, 42, 41}, "5cee45"), (String) null, System.currentTimeMillis(), (String) null);
            if (z) {
                if (this.b) {
                    deepLinkHandler = DeepLinkHandler.this;
                    adEvent = AdEvent.APP_LAUNCH_SUCCESS_DEEPLINK;
                    mimoAdInfo = this.f6664a;
                } else {
                    if (!b.h(this.f6664a.C)) {
                        return;
                    }
                    deepLinkHandler = DeepLinkHandler.this;
                    adEvent = AdEvent.APP_LAUNCH_SUCCESS_PACKAGENAME;
                    mimoAdInfo = this.f6664a;
                }
                deepLinkHandler.a(adEvent, mimoAdInfo);
                return;
            }
            if (!this.b) {
                if (b.h(this.f6664a.C)) {
                    deepLinkHandler2 = DeepLinkHandler.this;
                    adEvent2 = AdEvent.APP_LAUNCH_FAIL_PACKAGENAME;
                    mimoAdInfo2 = this.f6664a;
                    a2 = f6.a(BasePayActivity.PAY_STATUS_UNKNOWN, s.d(new byte[]{113, 10, 68, 85, SignedBytes.MAX_POWER_OF_TWO, 0, 4, Ascii.NAK, 70, 89, 88, 8, 16, 11, 7, 83, 77, 17, 19, 0, 86, 16, SignedBytes.MAX_POWER_OF_TWO, 14, 85, 10, 68, 67, 76, 2, 19, 17, 91, 94, 80, 70, 68, 12, 1, 16, 89, 19, 17, 69, 80, 73, Ascii.ETB, Ascii.SYN, 81, 7, 15, 81, 95, 6, 47, 4, 95, 85}, "0dd08c"));
                }
                DeepLinkHandler.this.c(this.f6664a, this.c);
            }
            deepLinkHandler2 = DeepLinkHandler.this;
            adEvent2 = AdEvent.APP_LAUNCH_FAIL_DEEPLINK;
            mimoAdInfo2 = this.f6664a;
            a2 = f6.a(-10001, s.d(new byte[]{113, 89, 16, 84, 65, 85, 4, Ascii.NAK, 70, 89, 88, 8, 16, 88, 83, 82, 76, 68, 19, 0, 86, 16, SignedBytes.MAX_POWER_OF_TWO, 14, 85, 89, 16, 66, 77, 87, 19, 17, 91, 94, 80, 70, 68, 95, 85, 17, 88, 70, 17, 69, 80, 73, Ascii.ETB, 2, 85, 82, SignedBytes.MAX_POWER_OF_TWO, 93, 80, 88, 10}, "070196"));
            deepLinkHandler2.getClass();
            b.a(adEvent2, mimoAdInfo2, (i6) null, a2);
            DeepLinkHandler.this.c(this.f6664a, this.c);
        }
    }

    public DeepLinkHandler(Context context, r3 r3Var) {
        this.b = context;
        this.c = r3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(com.miui.zeus.mimo.sdk.bean.MimoAdInfo r11, java.lang.String r12) {
        /*
            r10 = this;
            r0 = 9
            r1 = 29
            com.miui.zeus.mimo.sdk.track.info.AdEvent r2 = com.miui.zeus.mimo.sdk.track.info.AdEvent.APP_LAUNCH_START_DEEPLINK
            r10.a(r2, r11)
            com.miui.zeus.mimo.sdk.j4 r2 = new com.miui.zeus.mimo.sdk.j4
            r2.<init>()
            android.content.Context r3 = r10.b
            java.lang.String r4 = r11.C
            boolean r5 = android.text.TextUtils.isEmpty(r12)
            r6 = 0
            r7 = 0
            if (r5 != 0) goto L30
            android.content.Intent r1 = android.content.Intent.parseUri(r12, r6)     // Catch: java.net.URISyntaxException -> L1f
            goto L31
        L1f:
            r5 = move-exception
            java.lang.String r8 = com.miui.zeus.mimo.sdk.j4.f6763a
            byte[] r1 = new byte[r1]
            r1 = {x0096: FILL_ARRAY_DATA , data: [92, 22, 83, 95, 68, 0, 0, 17, 81, 88, 23, 51, 97, 47, 101, 72, 10, 23, 0, 29, 119, 72, 84, 3, 67, 18, 95, 94, 10} // fill-array
            java.lang.String r9 = "3f61dc"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r9)
            com.miui.zeus.mimo.sdk.m.b(r8, r1, r5)
        L30:
            r1 = r7
        L31:
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L4b
            boolean r5 = com.miui.zeus.mimo.sdk.w8.b(r3, r4)
            if (r5 == 0) goto L4b
            if (r1 != 0) goto L48
            android.content.pm.PackageManager r1 = r3.getPackageManager()
            android.content.Intent r1 = r1.getLaunchIntentForPackage(r4)
            goto L4b
        L48:
            r1.setPackage(r4)
        L4b:
            if (r1 == 0) goto L74
            boolean r4 = com.miui.zeus.mimo.sdk.b.h(r12)
            if (r4 == 0) goto L6b
            byte[] r0 = new byte[r0]
            r0 = {x00aa: FILL_ARRAY_DATA , data: [68, 80, 95, 70, 93, 89, 91, 74, 29} // fill-array
            java.lang.String r4 = "020687"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r4)
            boolean r12 = r12.startsWith(r0)
            if (r12 == 0) goto L6b
            r12 = 805339136(0x30008000, float:4.674803E-10)
            r1.setFlags(r12)
            goto L70
        L6b:
            r12 = 268435456(0x10000000, float:2.524355E-29)
            r1.addFlags(r12)
        L70:
            boolean r6 = r2.a(r3, r1)
        L74:
            if (r6 == 0) goto L7c
            com.miui.zeus.mimo.sdk.track.info.AdEvent r12 = com.miui.zeus.mimo.sdk.track.info.AdEvent.APP_LAUNCH_SUCCESS_DEEPLINK
            r10.a(r12, r11)
            goto L94
        L7c:
            com.miui.zeus.mimo.sdk.track.info.AdEvent r12 = com.miui.zeus.mimo.sdk.track.info.AdEvent.APP_LAUNCH_FAIL_DEEPLINK
            r0 = 55
            byte[] r0 = new byte[r0]
            r0 = {x00b4: FILL_ARRAY_DATA , data: [121, 15, 67, 1, 30, 2, 4, 21, 70, 89, 88, 8, 24, 14, 0, 7, 19, 19, 19, 0, 86, 16, 64, 14, 93, 15, 67, 23, 18, 0, 19, 17, 91, 94, 80, 70, 76, 9, 6, 68, 7, 17, 17, 69, 80, 73, 23, 2, 93, 4, 19, 8, 15, 15, 10} // fill-array
            java.lang.String r1 = "8acdfa"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r1)
            r1 = -10001(0xffffffffffffd8ef, float:NaN)
            com.miui.zeus.mimo.sdk.f6 r0 = com.miui.zeus.mimo.sdk.f6.a(r1, r0)
            com.miui.zeus.mimo.sdk.b.a(r12, r11, r7, r0)
        L94:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.click.DeepLinkHandler.a(com.miui.zeus.mimo.sdk.bean.MimoAdInfo, java.lang.String):boolean");
    }

    public final boolean b(MimoAdInfo mimoAdInfo, String str) {
        a(AdEvent.APP_LAUNCH_START_PACKAGENAME, mimoAdInfo);
        if (b.g(str)) {
            b.a(AdEvent.APP_LAUNCH_FAIL_PACKAGENAME, mimoAdInfo, (i6) null, f6.a(BasePayActivity.PAY_STATUS_UNKNOWN, s.d(new byte[]{120, 88, 17, 6, 72, 6, 4, Ascii.NAK, 70, 89, 88, 8, Ascii.EM, 89, 82, 0, 69, Ascii.ETB, 19, 0, 86, 16, SignedBytes.MAX_POWER_OF_TWO, 14, 92, 88, 17, 16, 68, 4, 19, 17, 91, 94, 80, 70, 77, 94, 84, 67, 81, Ascii.NAK, 17, 69, 80, 73, Ascii.ETB, Ascii.SYN, 88, 85, 90, 2, 87, 0, 15, 4, 95, 85}, "961c0e")));
            return false;
        }
        boolean c = w8.c(this.b, str);
        if (c) {
            a(AdEvent.APP_LAUNCH_SUCCESS_PACKAGENAME, mimoAdInfo);
        } else {
            b.a(AdEvent.APP_LAUNCH_FAIL_PACKAGENAME, mimoAdInfo, (i6) null, f6.a(BasePayActivity.PAY_STATUS_UNKNOWN, s.d(new byte[]{37, 15, Ascii.SYN, 80, 78, 80, 4, Ascii.NAK, 70, 89, 88, 8, 68, 14, 85, 86, 67, 65, 19, 0, 86, 16, SignedBytes.MAX_POWER_OF_TWO, 14, 1, 15, Ascii.SYN, 70, 66, 82, 19, 17, 91, 94, 80, 70, 16, 9, 83, Ascii.NAK, 87, 67, 17, 69, 80, 73, Ascii.ETB, Ascii.SYN, 5, 2, 93, 84, 81, 86, 15, 4, 95, 85}, "da6563")));
        }
        return c;
    }

    public final boolean c(MimoAdInfo mimoAdInfo, String str) {
        boolean a2 = a(mimoAdInfo, str);
        return !a2 ? b(mimoAdInfo, mimoAdInfo.C) : a2;
    }

    @Override // com.miui.zeus.mimo.sdk.p3
    public void a(MimoAdInfo mimoAdInfo, ClickAreaType clickAreaType, q3 q3Var, boolean z) {
        if (mimoAdInfo.o() && r6.a(this.b, mimoAdInfo)) {
            a(mimoAdInfo, mimoAdInfo.v, mimoAdInfo.q());
            ((CommonActionHandler.a) q3Var).a(ClickActionType.OPEN_APP, z);
            return;
        }
        boolean equals = TextUtils.equals(s.d(new byte[]{82, 66, 9, Ascii.DC2, 70, 86, 19}, "00fe53"), mimoAdInfo.D);
        ClickActionType clickActionType = ClickActionType.OPEN_APP;
        if (mimoAdInfo.o() && !r6.a(this.b, mimoAdInfo)) {
            String str = mimoAdInfo.w;
            if (!URLUtil.isNetworkUrl(str) || equals) {
                a(mimoAdInfo, str, mimoAdInfo.q());
            } else {
                a(mimoAdInfo);
                clickActionType = ClickActionType.OPEN_H5;
            }
            ((CommonActionHandler.a) q3Var).a(clickActionType, z);
            return;
        }
        if (!mimoAdInfo.o()) {
            String str2 = mimoAdInfo.v;
            if (!(b.h(str2) ? b.b(this.b, str2) : false)) {
                str2 = mimoAdInfo.w;
                if (URLUtil.isNetworkUrl(str2) && !equals) {
                    a(mimoAdInfo);
                    clickActionType = ClickActionType.OPEN_H5;
                }
            }
            a(mimoAdInfo, str2, mimoAdInfo.q());
        }
        ((CommonActionHandler.a) q3Var).a(clickActionType, z);
    }

    public final void a(MimoAdInfo mimoAdInfo, String str, boolean z) {
        if (z) {
            boolean b = b.b(this.b, str);
            if (b) {
                a(AdEvent.APP_LAUNCH_START_DEEPLINK, mimoAdInfo);
            } else if (b.h(mimoAdInfo.C)) {
                a(AdEvent.APP_LAUNCH_START_PACKAGENAME, mimoAdInfo);
            }
            RemoteInstallProxy remoteInstallProxy = this.d;
            String str2 = mimoAdInfo.k0;
            String str3 = mimoAdInfo.C;
            a aVar = new a(mimoAdInfo, b, str);
            remoteInstallProxy.getClass();
            o8.h.execute(new s3(remoteInstallProxy, str3, str2, str, aVar));
            return;
        }
        c(mimoAdInfo, str);
    }

    public final void a(MimoAdInfo mimoAdInfo) {
        a(AdEvent.APP_H5_LAUNCH_START, mimoAdInfo);
        if (this.c.openAdInfoWebView(mimoAdInfo.d)) {
            return;
        }
        b.a(AdEvent.APP_H5_LAUNCH_FAIL, mimoAdInfo, (i6) null, f6.a(-1007, s.d(new byte[]{114, 8, Ascii.ETB, 92, 76, 91, 4, Ascii.NAK, 70, 89, 88, 8, 19, 9, 84, 90, 65, 74, 19, 0, 86, 16, SignedBytes.MAX_POWER_OF_TWO, 14, 86, 8, Ascii.ETB, 74, SignedBytes.MAX_POWER_OF_TWO, 89, 19, 17, 91, 94, 80, 70, 71, 14, 82, Ascii.EM, 67, 93, 3, 19, 91, 85, SignedBytes.MAX_POWER_OF_TWO}, "3f7948")));
    }

    public final void a(AdEvent adEvent, MimoAdInfo mimoAdInfo) {
        b.a(adEvent, mimoAdInfo, (i6) null, (f6) null);
    }
}
