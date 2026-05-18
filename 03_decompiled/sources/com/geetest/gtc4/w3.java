package com.geetest.gtc4;

import android.content.Context;
import android.webkit.URLUtil;
import com.geetest.gtc4.GeeGuard;
import com.geetest.gtc4.w3;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class w3 {

    /* renamed from: a, reason: collision with root package name */
    public String f4536a;
    public String b = "https://riskct.geetest.com/g2/api/v1/client_report";

    public final void a(final Context context, String str, String str2, final GeeGuard.CallbackHandler callbackHandler) {
        if (str != null && !str.isEmpty()) {
            this.f4536a = str;
        }
        if (str2 != null && !str2.isEmpty() && URLUtil.isValidUrl(str2)) {
            this.b = str2;
        }
        t3.a(context.getSharedPreferences("gt_core", 0));
        u3.a(context);
        if (callbackHandler == null) {
            return;
        }
        if (this.b.equals("https://riskct.geetest.com/g2/api/v1/client_report")) {
            new Thread(new Runnable() { // from class: iu1
                @Override // java.lang.Runnable
                public final void run() {
                    w3.this.b(context, callbackHandler);
                }
            }).start();
        } else {
            new Thread(new Runnable() { // from class: hu1
                @Override // java.lang.Runnable
                public final void run() {
                    w3.this.a(context, callbackHandler);
                }
            }).start();
        }
    }

    public final void b(Context context, GeeGuard.CallbackHandler callbackHandler) {
        v3.f4531a.b(context, null, 5000, callbackHandler);
    }

    public final void b(final Context context, final String str, final int i, final GeeGuard.CallbackHandler callbackHandler) {
        new Thread(new Runnable() { // from class: ju1
            @Override // java.lang.Runnable
            public final void run() {
                w3.this.a(context, str, i, callbackHandler);
            }
        }).start();
    }

    public final /* synthetic */ void a(Context context, GeeGuard.CallbackHandler callbackHandler) {
        b(context, null, 5000, callbackHandler);
    }

    public final GeeGuardReceipt a(Context context, String str) {
        String str2 = this.f4536a;
        if (str2 == null || str2.isEmpty()) {
            return null;
        }
        return r3.a(context, this.f4536a, str);
    }

    public final /* synthetic */ void a(Context context, String str, int i, GeeGuard.CallbackHandler callbackHandler) {
        r3.a(context, this.f4536a, str, i, this.b, callbackHandler);
    }
}
