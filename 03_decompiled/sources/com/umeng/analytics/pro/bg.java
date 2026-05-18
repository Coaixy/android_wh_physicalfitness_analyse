package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.heytap.openid.sdk.OpenIDSDK;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bg implements ax {

    /* renamed from: a, reason: collision with root package name */
    private boolean f11225a = false;

    @Override // com.umeng.analytics.pro.ax
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f11225a) {
            OpenIDSDK.a(context);
            this.f11225a = true;
        }
        boolean a2 = OpenIDSDK.a();
        bl.a("getOAID", "isSupported", Boolean.valueOf(a2));
        if (a2) {
            return OpenIDSDK.c(context);
        }
        return null;
    }
}
