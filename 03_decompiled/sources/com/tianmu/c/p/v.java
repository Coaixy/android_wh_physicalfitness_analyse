package com.tianmu.c.p;

import android.text.TextUtils;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.model.IAzListener;
import com.tianmu.ad.model.IInteractionListener;
import com.tianmu.biz.dr.IUnifiedAd;
import com.tianmu.biz.listener.IAzCallbacks;
import com.tianmu.biz.listener.IAzViewLifecycleCallbacks;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    private static v f10779a;

    private v() {
    }

    public int a(com.tianmu.biz.widget.q.a aVar) {
        IUnifiedAd a2 = u.b().a();
        if (a2 == null) {
            return 0;
        }
        return a2.getRefreshState(aVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
    
        r0 = r19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View a(java.lang.String r15, java.lang.String r16, java.lang.String r17, int r18, android.view.View r19, boolean r20, int r21, java.lang.String r22, double r23, com.tianmu.ad.model.IInteractionListener r25) {
        /*
            r14 = this;
            r12 = r17
            java.lang.String r13 = "splash"
            com.tianmu.c.p.u r0 = com.tianmu.c.p.u.b()     // Catch: java.lang.Throwable -> L36
            com.tianmu.biz.dr.IUnifiedAd r0 = r0.a()     // Catch: java.lang.Throwable -> L36
            if (r0 != 0) goto L1e
            if (r12 != r13) goto L46
            android.widget.FrameLayout r0 = new android.widget.FrameLayout     // Catch: java.lang.Throwable -> L36
            com.tianmu.TianmuSDK r1 = com.tianmu.TianmuSDK.getInstance()     // Catch: java.lang.Throwable -> L36
            android.content.Context r1 = r1.getContext()     // Catch: java.lang.Throwable -> L36
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L36
            goto L48
        L1e:
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r11 = r25
            android.view.View r0 = r0.registerAdListener(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11)     // Catch: java.lang.Throwable -> L36
            goto L48
        L36:
            if (r12 != r13) goto L46
            android.widget.FrameLayout r0 = new android.widget.FrameLayout
            com.tianmu.TianmuSDK r1 = com.tianmu.TianmuSDK.getInstance()
            android.content.Context r1 = r1.getContext()
            r0.<init>(r1)
            goto L48
        L46:
            r0 = r19
        L48:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.c.p.v.a(java.lang.String, java.lang.String, java.lang.String, int, android.view.View, boolean, int, java.lang.String, double, com.tianmu.ad.model.IInteractionListener):android.view.View");
    }

    public IAzCallbacks a(String str, String str2, String str3, int i, IAzListener iAzListener) {
        try {
            return u.b().a().registerAzShowListener(str, str2, str3, i, iAzListener);
        } catch (Throwable unused) {
            return null;
        }
    }

    public IAzViewLifecycleCallbacks a(String str, String str2, String str3, int i, boolean z, int i2, String str4, double d, Map<String, Integer> map, Map<String, Integer> map2, IInteractionListener iInteractionListener) {
        try {
            return u.b().a().registerAzClickListener(str, str2, str3, i, z, i2, str4, d, map, map2, iInteractionListener);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static v a() {
        if (f10779a == null) {
            synchronized (v.class) {
                try {
                    if (f10779a == null) {
                        f10779a = new v();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10779a;
    }

    public void a(com.tianmu.c.j.m mVar) {
        if (mVar == null || TextUtils.isEmpty(mVar.b())) {
            return;
        }
        u.b().a(TianmuSDK.getInstance().getContext(), mVar.b(), "com.tianmu.complicance.plugin.UnifiedAd");
    }
}
