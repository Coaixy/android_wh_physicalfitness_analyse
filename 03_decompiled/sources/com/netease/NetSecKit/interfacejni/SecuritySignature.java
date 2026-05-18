package com.netease.NetSecKit.interfacejni;

import android.content.Context;
import com.netease.NetSecKit.a.a.b;
import com.netease.NetSecKit.a.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SecuritySignature {

    /* renamed from: a, reason: collision with root package name */
    c f7095a;
    b b;

    public SecuritySignature(Context context) {
        this.f7095a = null;
        this.b = null;
        c a2 = c.a(context);
        this.f7095a = a2;
        if (a2 != null) {
            this.b = a2.b();
        }
    }

    public String securitySign(String str) {
        String h;
        synchronized (SecruityInfo.class) {
            h = this.b.h(str);
        }
        return h;
    }

    public String whiteBoxSign(String str) {
        String g;
        synchronized (SecruityInfo.class) {
            g = this.b.g(str);
        }
        return g;
    }
}
