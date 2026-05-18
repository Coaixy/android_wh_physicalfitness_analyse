package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.miui.deviceid.IdentifierManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class bj implements ax {
    @Override // com.umeng.analytics.pro.ax
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        boolean a2 = IdentifierManager.a();
        bl.a("getOAID", "isSupported", Boolean.valueOf(a2));
        if (a2) {
            return IdentifierManager.b(context);
        }
        return null;
    }
}
